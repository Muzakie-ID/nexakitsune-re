package id.nexasafe.core

import com.google.gson.JsonArray
import com.google.gson.JsonObject

/**
 * Applies parts of an Alight Motion [AlightMotion.Scene] to a CapCut draft.
 *
 * Unlike the analysed app, effects are not built from CapCut resource ids
 * baked into the program. They are copied from a "library" draft: a CapCut
 * draft in which the user once added the effects they want, so every effect
 * written is one CapCut itself created on this phone.
 */
object AmImport {

    /** AM effect id (short form) to CapCut effect name; edited by the user. */
    val DEFAULT_EFFECT_MAP = linkedMapOf(
        "shake" to "Shake",
        "shake2" to "Shake",
        "dblur" to "Blur",
        "swing" to "Swing",
        "pulsate" to "Pulse",
        "wavewarp2" to "Wave",
        "stretch2" to "Pixel Stretch",
        "tile" to "Tile",
    )

    fun parseEffectMap(text: String): Map<String, String> = text.lineSequence()
        .map { it.trim() }.filter { it.isNotEmpty() && !it.startsWith("#") && it.contains('=') }
        .associate { it.substringBefore('=').trim().removePrefix("com.alightcreative.effects.") to it.substringAfter('=').trim() }

    fun formatEffectMap(map: Map<String, String>) = map.entries.joinToString("\n") { "${it.key}=${it.value}" }

    // ---------------------------------------------------------------- beats

    /**
     * Writes the AM bookmarks as CapCut beat markers on the first audio
     * segment that covers them. [offsetMs] moves AM time 0 on the timeline.
     * Returns the number of beats written.
     */
    fun applyBookmarks(draft: Draft, scene: AlightMotion.Scene, offsetMs: Long = 0, replace: Boolean = true): Int {
        if (scene.bookmarksMs.isEmpty()) throw DraftException("Proyek AM ini tidak punya bookmark.")
        val audio = draft.segmentsOfType(Draft.TYPE_AUDIO).firstOrNull()
            ?: throw DraftException("Draft belum punya lagu/audio. Tambahkan lagu di CapCut dulu.")
        val seg = audio.segment
        val src = seg.obj("source_timerange")
        val srcStart = src?.long("start") ?: 0L
        val speed = (seg.double("speed") ?: 1.0).takeIf { it > 0 } ?: 1.0

        val values = scene.bookmarksMs.map { (it + offsetMs) * 1000 }
            .filter { it >= audio.start && it <= audio.end }
            .map { srcStart + Math.round((it - audio.start) * speed) }
        if (values.isEmpty()) throw DraftException("Tidak ada bookmark yang jatuh di dalam rentang audio.")

        val beats = beatsMaterialFor(draft, seg)
        val list = beats.getOrCreateArray("user_beats")
        val merged = (if (replace) emptyList() else list.mapNotNull { it.asLongOrNull() }) + values
        val out = JsonArray()
        merged.distinct().sorted().forEach { out.add(it) }
        beats.add("user_beats", out)
        return values.size
    }

    private fun com.google.gson.JsonElement.asLongOrNull() =
        if (isJsonPrimitive && asJsonPrimitive.isNumber) Math.round(asDouble) else null

    private fun beatsMaterialFor(draft: Draft, seg: JsonObject): JsonObject {
        for (id in draft.referencedIds(seg)) {
            draft.findMaterial(id)?.takeIf { it.category == "beats" }?.let { return it.material }
        }
        val m = JsonObject().apply {
            add("ai_beats", JsonObject().apply {
                add("beat_speed_infos", JsonArray()); addProperty("beats_path", ""); addProperty("beats_url", "")
                addProperty("melody_path", ""); add("melody_percents", JsonArray()); addProperty("melody_url", "")
            })
            addProperty("enable_ai_beats", false)
            addProperty("gear", 404)
            addProperty("gear_count", 0)
            addProperty("id", Ids.newId())
            addProperty("mode", 404)
            addProperty("type", "beats")
            add("user_beats", JsonArray())
            add("user_delete_ai_beats", com.google.gson.JsonNull.INSTANCE)
        }
        draft.materials.getOrCreateArray("beats").add(m)
        seg.getOrCreateArray("extra_material_refs").add(m.str("id"))
        return m
    }

    // --------------------------------------------------------------- motion

    data class MotionResult(val keyframes: Int, val properties: List<String>, val warnings: List<String>)

    /**
     * Turns the transform keyframes of [layer] into keyframes on the clip
     * [clipId]. The layer's start lands on the clip start; with [stretch] the
     * layer's length is fitted to the clip.
     *
     * Units: AM position is in pixels from the top-left of the scene, CapCut
     * position in half-canvas units from the centre with y up. Scale is taken
     * relative to the layer's first value and multiplied onto the clip's
     * current scale, so the clip keeps its framing. Opacity maps to alpha.
     */
    fun applyMotion(
        draft: Draft, scene: AlightMotion.Scene, layer: AlightMotion.Layer, clipId: String, stretch: Boolean,
    ): MotionResult {
        val clip = draft.findSegment(clipId) ?: throw DraftException("Klip tujuan tidak ada.")
        if (clip.trackType != Draft.TYPE_VIDEO) throw DraftException("Gerakan hanya bisa dipasang ke klip video/foto.")
        val layerLenUs = maxOf(1L, (layer.endMs - layer.startMs) * 1000)
        val scale = if (stretch) clip.duration.toDouble() / layerLenUs else 1.0
        val warnings = mutableListOf<String>()
        val props = mutableListOf<String>()
        var count = 0
        val halfW = scene.width / 2
        val halfH = scene.height / 2
        val base = KeyframeEditor.params(draft, clip).associate { it.id to it.base }

        fun write(param: String, keys: List<AlightMotion.Keyframe>, conv: (DoubleArray) -> Double?) {
            KeyframeEditor.clearKeys(clip, param)
            var written = 0
            for ((i, k) in keys.withIndex()) {
                val off = Math.round(k.t * 1000 * scale)
                if (off < 0 || off > clip.duration) continue
                val v = conv(k.value) ?: continue
                KeyframeEditor.putKey(draft, clip, param, off, v)
                if (k.easing != null && i < keys.size - 1) KeyframeEditor.setCurve(draft, clip, param, off, k.easing)
                written++
            }
            if (written > 0) { count += written; props += param }
        }

        val loc = layer.tracks["location"]
        if (loc != null && loc.animated) {
            write("KFTypePositionX", loc.keys) { v -> (v[0] - halfW) / halfW }
            write("KFTypePositionY", loc.keys) { v -> v.getOrNull(1)?.let { (halfH - it) / halfH } }
        }
        val sc = layer.tracks["scale"]
        if (sc != null && sc.animated) {
            val x0 = sc.keys.first().value[0].takeIf { it != 0.0 } ?: 1.0
            val y0 = (sc.keys.first().value.getOrNull(1) ?: x0).takeIf { it != 0.0 } ?: 1.0
            write("KFTypeScaleX", sc.keys) { v -> base.getValue("KFTypeScaleX") * v[0] / x0 }
            write("KFTypeScaleY", sc.keys) { v -> base.getValue("KFTypeScaleY") * (v.getOrNull(1) ?: v[0]) / y0 }
        }
        layer.tracks["rotation"]?.takeIf { it.animated }?.let { r -> write("KFTypeRotation", r.keys) { v -> v[0] } }
        layer.tracks["opacity"]?.takeIf { it.animated }?.let { o ->
            write("KFTypeAlpha", o.keys) { v -> v[0].let { if (it > 1.0) it / 100.0 else it }.coerceIn(0.0, 1.0) }
        }
        if (count == 0) throw DraftException("Layer \"${layer.label}\" tidak punya keyframe posisi/skala/rotasi/opasitas.")
        if (!stretch && layerLenUs > clip.duration) warnings += "Layer lebih panjang dari klip; keyframe di luar klip dilewati."
        return MotionResult(count, props, warnings)
    }

    // -------------------------------------------------------------- effects

    data class EffectResult(val added: Int, val missing: List<String>, val warnings: List<String>)

    /**
     * Adds, for every AM effect on the chosen layers, the mapped CapCut
     * effect copied from [library], over the layer's time range. AM time 0 is
     * placed at [offsetUs] on the draft timeline.
     */
    fun applyEffects(
        draft: Draft, library: Draft, layers: List<AlightMotion.Layer>,
        map: Map<String, String>, offsetUs: Long = 0,
    ): EffectResult {
        val libEffects = library.segmentsOfType(Draft.TYPE_EFFECT).mapNotNull { ref ->
            val name = ref.materialId?.let { library.findMaterial(it) }?.material?.str("name") ?: return@mapNotNull null
            name.lowercase() to ref
        }.toMap()
        val cloner = SegmentCloner(draft, { library.findGraph(it) }) { library.findMaterial(it) }
        val missing = sortedSetOf<String>()
        // CapCut does not allow overlapping segments on one track.
        val tracks = mutableListOf<Pair<JsonObject, MutableList<LongRange>>>()
        var added = 0
        val end = draft.timelineEnd().takeIf { it > 0 }

        for (layer in layers) for (fx in layer.effects) {
            val target = map[fx.shortId] ?: map[fx.id]
            if (target == null) { missing += "${fx.shortId} (tidak ada di tabel)"; continue }
            val src = libEffects[target.lowercase()]
            if (src == null) { missing += "$target (tidak ada di draft pustaka)"; continue }
            val start = offsetUs + layer.startMs * 1000
            val len = maxOf(SegmentCloner.MIN_DURATION_US, (layer.endMs - layer.startMs) * 1000)
            val scaleT = len.toDouble() / maxOf(1L, src.duration)
            val c = cloner.clone(src.segment, TimeMap.linear(src.start, start, scaleT), 0L, end) ?: continue
            if (library.binding(src.segment) != null) draft.setBinding(c, "")
            val r = c.obj("target_timerange")!!
            val range = r.long("start")!! until r.long("start")!! + r.long("duration")!!
            val slot = tracks.firstOrNull { (_, used) -> used.none { it.first < range.last && range.first < it.last } }
                ?: (newTrackLike(src.track, "Nexa Safe: efek AM") to mutableListOf<LongRange>()).also {
                    draft.root.getAsJsonArray("tracks").add(it.first)
                    tracks += it
                }
            slot.first.getAsJsonArray("segments").add(c)
            slot.second += range
            added++
        }
        if (added == 0 && missing.isEmpty()) throw DraftException("Layer yang dipilih tidak punya efek.")
        return EffectResult(added, missing.toList(), cloner.warnings)
    }
}

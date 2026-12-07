package id.nexasafe.core

import com.google.gson.JsonObject

/** A track segment together with the track that holds it. */
data class SegmentRef(val track: JsonObject, val trackIndex: Int, val segment: JsonObject) {
    val id: String? get() = segment.str("id")
    val trackType: String get() = track.str("type") ?: ""
    val start: Long get() = segment.obj("target_timerange")?.long("start") ?: 0L
    val duration: Long get() = segment.obj("target_timerange")?.long("duration") ?: 0L
    val end: Long get() = start + duration
    val materialId: String? get() = segment.str("material_id")
}

/** A material object and the `materials` array it lives in (e.g. "videos"). */
data class MaterialRef(val category: String, val material: JsonObject)

/**
 * One CapCut draft timeline (`<draft_id>/<draft_id>.json`).
 *
 * Times are microseconds, as in the draft. Only fields this app understands
 * are touched; everything else is written back unchanged.
 */
class Draft(val root: JsonObject) {

    companion object {
        fun parse(text: String): Draft {
            val root = Json.parseObject(text)
            if (root.arr("tracks") == null || root.obj("materials") == null) {
                throw DraftException("Ini bukan file draft CapCut (tidak ada \"tracks\" / \"materials\").")
            }
            return Draft(root)
        }

        const val TYPE_VIDEO = "video"
        const val TYPE_AUDIO = "audio"
        const val TYPE_EFFECT = "effect"
    }

    fun toJson(pretty: Boolean = false): String = Json.write(root, pretty)

    val id: String? get() = root.str("id")

    val tracks: List<JsonObject> get() = root.getOrCreateArray("tracks").objects()

    val materials: JsonObject
        get() = root.obj("materials") ?: JsonObject().also { root.add("materials", it) }

    var duration: Long
        get() = root.long("duration") ?: 0L
        set(value) = root.add("duration", longPrim(value))

    fun segments(): List<SegmentRef> = tracks.flatMapIndexed { i, t ->
        (t.arr("segments")?.objects() ?: emptyList()).map { SegmentRef(t, i, it) }
    }

    fun segmentsOfType(type: String): List<SegmentRef> = segments().filter { it.trackType == type }

    fun findSegment(id: String): SegmentRef? = segments().firstOrNull { it.id == id }

    fun timelineEnd(): Long = segments().maxOfOrNull { it.end } ?: 0L

    /** The first video track is CapCut's main track; the others are overlays. */
    fun videoTracks(): List<JsonObject> = tracks.filter { it.str("type") == TYPE_VIDEO }

    fun overlayTracks(): List<JsonObject> = videoTracks().drop(1)

    fun materialCategories(): List<String> =
        materials.entrySet().filter { it.value.isJsonArray }.map { it.key }

    fun findMaterial(id: String): MaterialRef? {
        for ((cat, value) in materials.entrySet()) {
            if (!value.isJsonArray) continue
            for (m in value.asJsonArray.objects()) {
                if (m.str("id") == id) return MaterialRef(cat, m)
            }
        }
        return null
    }

    /**
     * The clip an effect is bound to. CapCut keeps it on the effect material
     * (`video_effects[].bind_segment_id`); older drafts may have it on the
     * segment. Empty means "applies to the whole frame".
     */
    fun binding(segment: JsonObject): String? {
        segment.str("bind_segment_id")?.takeIf { it.isNotEmpty() }?.let { return it }
        val mid = segment.str("material_id") ?: return null
        return findMaterial(mid)?.material?.str("bind_segment_id")?.takeIf { it.isNotEmpty() }
    }

    /** Sets the binding wherever this draft keeps it (segment and/or material). */
    fun setBinding(segment: JsonObject, clipId: String) {
        val material = segment.str("material_id")?.let { findMaterial(it)?.material }
        var done = false
        if (segment.has("bind_segment_id")) { segment.addProperty("bind_segment_id", clipId); done = true }
        if (material != null && material.has("bind_segment_id")) { material.addProperty("bind_segment_id", clipId); done = true }
        if (!done) {
            if (material != null) material.addProperty("bind_segment_id", clipId)
            else segment.addProperty("bind_segment_id", clipId)
        }
    }

    /** Curve graphs (`keyframe_graph_list`) by id. */
    fun findGraph(id: String): JsonObject? =
        root.arr("keyframe_graph_list")?.objects()?.firstOrNull { it.str("id") == id }

    /** Material ids a segment points at: material_id plus extra_material_refs. */
    fun referencedIds(segment: JsonObject): List<String> {
        val out = mutableListOf<String>()
        segment.str("material_id")?.let { out += it }
        segment.arr("extra_material_refs")?.forEach { if (it.isJsonPrimitive) out += it.asString }
        return out
    }

    /**
     * The manual beat markers ("Titik Kuning") on the timeline, in timeline
     * microseconds, sorted and de-duplicated.
     *
     * CapCut stores them on a `beats` material that an audio segment
     * references; the values are positions inside the audio source, so they
     * are shifted by the segment's position and divided by its speed. If no
     * audio segment references a beats material, the raw values are used.
     */
    fun userBeats(): List<Long> {
        val beatsMaterials = materials.arr("beats")?.objects().orEmpty()
        if (beatsMaterials.isEmpty()) return emptyList()
        val byId = beatsMaterials.associateBy { it.str("id") }
        val out = sortedSetOf<Long>()
        var mapped = false

        for (seg in segmentsOfType(TYPE_AUDIO)) {
            val src = seg.segment.obj("source_timerange")
            val srcStart = src?.long("start") ?: 0L
            val srcDur = src?.long("duration") ?: seg.duration
            val speed = (seg.segment.double("speed") ?: 1.0).takeIf { it > 0 } ?: 1.0
            for (ref in referencedIds(seg.segment)) {
                val bm = byId[ref] ?: continue
                mapped = true
                for (b in rawBeats(bm, srcStart + srcDur)) {
                    if (b < srcStart || b > srcStart + srcDur) continue
                    out += seg.start + Math.round((b - srcStart) / speed)
                }
            }
        }
        if (!mapped) {
            for (bm in beatsMaterials) out += rawBeats(bm, null)
        }
        return out.toList()
    }

    /**
     * Beat values of one beats material in microseconds. Drafts store them in
     * microseconds; a list whose values are all far smaller than the audio
     * length is taken to be milliseconds and scaled.
     */
    private fun rawBeats(beats: JsonObject, sourceEndUs: Long?): List<Long> {
        val values = beats.arr("user_beats")?.mapNotNull {
            if (it.isJsonPrimitive && it.asJsonPrimitive.isNumber) Math.round(it.asDouble) else null
        }.orEmpty()
        if (values.isEmpty()) return values
        val max = values.max()
        val looksLikeMs = sourceEndUs != null && sourceEndUs > 0 && max * 100 < sourceEndUs
        return if (looksLikeMs) values.map { it * 1000 } else values
    }
}

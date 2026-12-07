package id.nexasafe.core

import com.google.gson.JsonArray
import com.google.gson.JsonObject

/**
 * Copy and paste of the effects that belong to one clip ("wadah").
 *
 * A bundle is self-contained JSON: the effect segments with times relative to
 * the clip, every material they reference, and the clip's beat markers. It can
 * be pasted on a clip of the same draft or of another draft.
 */
class EffectBundle private constructor(val root: JsonObject) {

    enum class Selection {
        /** Effects whose bind_segment_id is the clip. */
        BOUND,
        /** Effects that start inside the clip's time range, bound or not. */
        OVERLAPPING,
    }

    enum class PasteMode {
        /** Scale the bundle to the length of the new clip. */
        STRETCH,
        /** Keep the original timing; cut what does not fit. */
        KEEP,
        /** Map the bundle's beat markers onto the new clip's beat markers. */
        BEATS,
    }

    data class PasteResult(val segments: Int, val modeUsed: PasteMode, val warnings: List<String>)

    val effectCount: Int get() = root.arr("items")?.size() ?: 0
    val anchorDuration: Long get() = root.long("anchor_duration") ?: 0L

    fun toJson(): String = Json.write(root)

    companion object {
        const val FORMAT = "nexa-safe-bundle/1"
        const val TRACK_NAME = "Nexa Safe: tempel efek"

        fun parse(text: String): EffectBundle {
            val root = Json.parseObject(text)
            if (root.str("format") != FORMAT) throw DraftException("Clipboard bukan bundle efek Nexa Safe.")
            return EffectBundle(root)
        }

        fun copy(draft: Draft, clipSegmentId: String, selection: Selection = Selection.BOUND): EffectBundle {
            val anchor = draft.findSegment(clipSegmentId)
                ?: throw DraftException("Segmen $clipSegmentId tidak ada di draft.")
            if (anchor.duration <= 0) throw DraftException("Segmen wadah tidak punya durasi.")

            val picked = draft.segmentsOfType(Draft.TYPE_EFFECT).filter { ref ->
                val bound = draft.binding(ref.segment)
                when (selection) {
                    Selection.BOUND -> bound == clipSegmentId
                    Selection.OVERLAPPING -> ref.start >= anchor.start && ref.start < anchor.end
                }
            }
            if (picked.isEmpty()) {
                throw DraftException(
                    if (selection == Selection.BOUND)
                        "Wadah ini tidak punya efek yang terikat (bind_segment_id). Coba mode \"efek di rentang klip\"."
                    else "Tidak ada efek yang dimulai di dalam rentang klip ini."
                )
            }

            val items = JsonArray()
            val materials = JsonObject()
            for (ref in picked) {
                val seg = ref.segment.deepCopy()
                val r = seg.obj("target_timerange")!!
                r.add("start", longPrim(ref.start - anchor.start))
                val track = newTrackLike(ref.track, TRACK_NAME)
                items.add(JsonObject().apply {
                    add("segment", seg)
                    add("track", track)
                    addProperty("bound", draft.binding(ref.segment) != null)
                })
                for (id in draft.referencedIds(ref.segment)) {
                    if (materials.has(id)) continue
                    draft.findMaterial(id)?.let { m ->
                        materials.add(id, JsonObject().apply {
                            addProperty("category", m.category)
                            add("material", m.material.deepCopy())
                        })
                    }
                }
            }

            val beats = JsonArray()
            draft.userBeats().filter { it >= anchor.start && it <= anchor.end }
                .forEach { beats.add(it - anchor.start) }

            val root = JsonObject().apply {
                addProperty("format", FORMAT)
                add("anchor_duration", longPrim(anchor.duration))
                add("source_beats", beats)
                add("items", items)
                add("materials", materials)
                add("graphs", draft.root.arr("keyframe_graph_list")?.deepCopy() ?: JsonArray())
            }
            return EffectBundle(root)
        }
    }

    fun paste(draft: Draft, clipSegmentId: String, mode: PasteMode = PasteMode.STRETCH): PasteResult {
        val target = draft.findSegment(clipSegmentId)
            ?: throw DraftException("Segmen tujuan $clipSegmentId tidak ada di draft.")
        if (target.duration <= 0) throw DraftException("Segmen tujuan tidak punya durasi.")
        val warnings = mutableListOf<String>()

        var used = mode
        val map: TimeMap = when (mode) {
            PasteMode.KEEP -> TimeMap.linear(0L, target.start)
            PasteMode.STRETCH -> stretch(target)
            PasteMode.BEATS -> {
                val src = root.arr("source_beats")?.map { it.asLong }.orEmpty()
                val dst = draft.userBeats().filter { it >= target.start && it <= target.end }
                val n = minOf(src.size, dst.size)
                if (n == 0) {
                    warnings += "Tidak ada Titik Kuning di wadah sumber atau tujuan; memakai mode regang."
                    used = PasteMode.STRETCH
                    stretch(target)
                } else {
                    if (src.size != dst.size) {
                        warnings += "Jumlah Titik Kuning berbeda (${src.size} vs ${dst.size}); hanya $n yang dipakai."
                    }
                    BeatMap(src.subList(0, n), dst.subList(0, n))
                }
            }
        }

        val stored = root.obj("materials") ?: JsonObject()
        val graphs = root.arr("graphs")?.objects().orEmpty().associateBy { it.str("id") }
        val cloner = SegmentCloner(draft, { graphs[it] }) { id ->
            stored.obj(id)?.let { e -> MaterialRef(e.str("category") ?: "effects", e.obj("material")!!) }
        }

        val tracksByType = LinkedHashMap<String, JsonObject>()
        var count = 0
        for (item in root.arr("items")?.objects().orEmpty()) {
            val seg = item.obj("segment") ?: continue
            val trackTemplate = item.obj("track") ?: continue
            val c = cloner.clone(seg, map, target.start, target.end) ?: continue
            if (item.get("bound")?.asBoolean == true) draft.setBinding(c, clipSegmentId)
            val key = trackTemplate.str("type") ?: Draft.TYPE_EFFECT
            val track = tracksByType.getOrPut(key) { newTrackLike(trackTemplate, TRACK_NAME) }
            track.getAsJsonArray("segments").add(c)
            count++
        }
        if (count == 0) throw DraftException("Tidak ada efek yang muat di segmen tujuan.")
        tracksByType.values.forEach { draft.root.getAsJsonArray("tracks").add(it) }
        warnings += cloner.warnings
        return PasteResult(count, used, warnings)
    }

    private fun stretch(target: SegmentRef): TimeMap {
        val anchor = anchorDuration.takeIf { it > 0 } ?: target.duration
        return TimeMap.linear(0L, target.start, target.duration.toDouble() / anchor)
    }
}

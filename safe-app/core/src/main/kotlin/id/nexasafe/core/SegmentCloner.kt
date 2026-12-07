package id.nexasafe.core

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonPrimitive

/**
 * Copies segments into [dst] with fresh ids, re-timed through a [TimeMap].
 *
 * Every material a copied segment references (material_id and
 * extra_material_refs) is copied too, once, under a new id, into the same
 * `materials` category of [dst]. Curve graphs (`keyframe_graph_list`) the
 * copies mention are added to [dst] if it lacks them. References that cannot
 * be resolved are dropped rather than left dangling.
 */
internal class SegmentCloner(
    private val dst: Draft,
    private val lookupGraph: (String) -> JsonObject? = { null },
    private val lookupMaterial: (String) -> MaterialRef?,
) {
    private val idMap = HashMap<String, String>()
    val warnings = mutableListOf<String>()

    companion object {
        /** Shortest segment we will write (CapCut rejects zero-length segments). */
        const val MIN_DURATION_US = 33_333L
        private val MEDIA_CATEGORIES = setOf("videos", "audios")
    }

    /**
     * Clone [segment] and re-time it. [clipStart]/[clipEnd] bound the result on
     * the destination timeline; a segment that falls fully outside is skipped
     * and null is returned.
     */
    fun clone(segment: JsonObject, map: TimeMap, clipStart: Long = 0L, clipEnd: Long? = null): JsonObject? {
        val range0 = segment.obj("target_timerange") ?: return null
        val oldStart = range0.long("start") ?: 0L
        val oldDur = range0.long("duration") ?: 0L

        var newStart = map.map(oldStart)
        var newEnd = map.map(oldStart + oldDur)
        if (newStart < clipStart) newStart = clipStart
        if (clipEnd != null) {
            if (newStart >= clipEnd) return null
            if (newEnd > clipEnd) newEnd = clipEnd
        }
        if (clipStart > 0 && newEnd <= clipStart) return null

        val copy = segment.deepCopy()
        copy.addProperty("id", Ids.newId())
        val mediaRef = copy.str("material_id")?.let(lookupMaterial)
        val newDur = fixSourceRange(copy, mediaRef, maxOf(MIN_DURATION_US, newEnd - newStart))
        copy.obj("target_timerange")!!.apply {
            add("start", longPrim(newStart))
            add("duration", longPrim(newDur))
        }

        val kfIds = HashMap<String, String>()
        retimeKeyframes(copy, map, oldStart, newStart, newDur, kfIds)

        copy.str("material_id")?.let { mid ->
            val fresh = !idMap.containsKey(mid)
            val newId = remap(mid)
            copy.addProperty("material_id", newId ?: "")
            // An effect material can carry its own keyframes, timed like the segment.
            if (fresh && newId != null) {
                dst.findMaterial(newId)?.let { retimeKeyframes(it.material, map, oldStart, newStart, newDur, kfIds) }
            }
        }
        copy.arr("extra_material_refs")?.let { refs ->
            val remapped = JsonArray()
            refs.forEach { r -> if (r.isJsonPrimitive) remap(r.asString)?.let { remapped.add(it) } }
            copy.add("extra_material_refs", remapped)
        }
        copy.arr("keyframe_refs")?.let { refs ->
            val remapped = JsonArray()
            refs.forEach { r -> if (r.isJsonPrimitive) remapped.add(kfIds[r.asString] ?: r.asString) }
            copy.add("keyframe_refs", remapped)
        }

        copyGraphs(copy)
        return copy
    }

    /** Fresh id in [dst] for a source material id, copying the material once. */
    fun remap(oldId: String): String? {
        idMap[oldId]?.let { return it }
        val ref = lookupMaterial(oldId) ?: run {
            warnings += "Material $oldId tidak ditemukan, referensinya dibuang."
            return null
        }
        val copy = ref.material.deepCopy()
        val newId = Ids.newId()
        copy.addProperty("id", newId)
        dst.materials.getOrCreateArray(ref.category).add(copy)
        idMap[oldId] = newId
        copyGraphs(copy)
        return newId
    }

    /**
     * Keep source_timerange consistent with the new length. For video and
     * audio the source cannot run past the end of the media, so the segment
     * is shortened instead. Returns the (possibly shortened) duration.
     */
    private fun fixSourceRange(seg: JsonObject, media: MaterialRef?, newDur: Long): Long {
        val src = seg.obj("source_timerange") ?: return newDur
        val speed = (seg.double("speed") ?: 1.0).takeIf { it > 0 } ?: 1.0
        val srcStart = src.long("start") ?: 0L
        var srcDur = Math.round(newDur * speed)
        var dur = newDur

        val isMedia = media != null && media.category in MEDIA_CATEGORIES && media.material.str("type") != "photo"
        if (isMedia) {
            val mediaLen = media!!.material.long("duration")
            if (mediaLen != null && mediaLen > 0 && srcStart + srcDur > mediaLen) {
                srcDur = maxOf(0L, mediaLen - srcStart)
                dur = maxOf(MIN_DURATION_US, Math.round(srcDur / speed))
                warnings += "Segmen ${seg.str("id")} dipendekkan karena media sumbernya tidak cukup panjang."
            }
        }
        src.add("duration", longPrim(srcDur))
        return dur
    }

    private fun retimeKeyframes(
        holder: JsonObject, map: TimeMap, oldStart: Long, newStart: Long, newDur: Long,
        kfIds: MutableMap<String, String>,
    ) {
        for (g in holder.arr("common_keyframes")?.objects().orEmpty()) {
            if (g.has("id")) g.addProperty("id", Ids.newId())
            for (kf in g.arr("keyframe_list")?.objects().orEmpty()) {
                kf.str("id")?.let { old -> Ids.newId().also { kfIds[old] = it; kf.addProperty("id", it) } }
                val off = kf.long("time_offset") ?: continue
                val mapped = map.map(oldStart + off) - newStart
                kf.add("time_offset", JsonPrimitive(mapped.coerceIn(0L, newDur)))
            }
        }
    }

    /** Adds to [dst] every curve graph that [el] mentions and [dst] does not have yet. */
    private fun copyGraphs(el: JsonElement) {
        val strings = mutableSetOf<String>()
        collectStrings(el, strings)
        for (s in strings) {
            if (dst.findGraph(s) != null) continue
            val g = lookupGraph(s) ?: continue
            dst.root.getOrCreateArray("keyframe_graph_list").add(g.deepCopy())
        }
    }

    private fun collectStrings(el: JsonElement, out: MutableSet<String>) {
        when {
            el.isJsonObject -> el.asJsonObject.entrySet().forEach { collectStrings(it.value, out) }
            el.isJsonArray -> el.asJsonArray.forEach { collectStrings(it, out) }
            el.isJsonPrimitive && el.asJsonPrimitive.isString -> el.asString.takeIf { it.length in 8..64 }?.let(out::add)
        }
    }
}

/** A new, empty track shaped like [template] (same type, flags and attributes). */
internal fun newTrackLike(template: JsonObject, name: String): JsonObject {
    val t = template.deepCopy()
    t.addProperty("id", Ids.newId())
    t.add("segments", JsonArray())
    t.addProperty("name", name)
    if (t.has("is_default_name")) t.addProperty("is_default_name", false)
    return t
}

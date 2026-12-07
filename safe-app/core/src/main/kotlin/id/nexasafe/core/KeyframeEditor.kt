package id.nexasafe.core

import com.google.gson.JsonArray
import com.google.gson.JsonObject
import java.util.UUID

/** A cubic-bezier easing in CSS form: control points (x1, y1) and (x2, y2). */
data class Bezier(val x1: Double, val y1: Double, val x2: Double, val y2: Double) {

    /** Eased progress for linear progress [x] in 0..1. */
    fun ease(x: Double): Double {
        if (x <= 0.0) return 0.0
        if (x >= 1.0) return 1.0
        var lo = 0.0
        var hi = 1.0
        var t = x
        repeat(40) {
            t = (lo + hi) / 2
            if (cubic(t, x1, x2) < x) lo = t else hi = t
        }
        return cubic(t, y1, y2)
    }

    fun format(): String = String.format(java.util.Locale.US, "%.2f,%.2f,%.2f,%.2f", x1, y1, x2, y2)

    companion object {
        private fun cubic(t: Double, p1: Double, p2: Double): Double {
            val u = 1 - t
            return 3 * u * u * t * p1 + 3 * u * t * t * p2 + t * t * t
        }

        fun parse(text: String): Bezier {
            val n = text.split(',', ' ').filter { it.isNotBlank() }.map { it.trim().toDouble() }
            if (n.size != 4) throw DraftException("Kurva harus 4 angka: x1,y1,x2,y2")
            if (n[0] !in 0.0..1.0 || n[2] !in 0.0..1.0) throw DraftException("x1 dan x2 harus di antara 0 dan 1.")
            return Bezier(n[0], n[1], n[2], n[3])
        }

        /** Ready-made easings (label to curve; null = straight line). */
        val PRESETS: List<Pair<String, Bezier?>> = listOf(
            "Garis lurus" to null,
            "Ease out halus" to Bezier(0.0, 0.0, 0.27, 1.0),
            "Ease out" to Bezier(0.0, 0.0, 0.37, 1.0),
            "Ease in-out" to Bezier(0.42, 0.0, 0.58, 1.0),
            "Ease in" to Bezier(0.73, 0.0, 1.0, 1.0),
            "Ease in tajam" to Bezier(0.81, 0.0, 1.0, 1.0),
        )
    }
}

/**
 * Reads and edits the animatable values of one segment.
 *
 * - Effect segments: the effect material's `adjust_params` (e.g.
 *   effects_adjust_intensity). Keyframes use the param name as property_type.
 * - Video segments: the clip transform (KFTypePositionX/Y, KFTypeScaleX/Y,
 *   KFTypeRotation, KFTypeAlpha), stored in `segment.clip`.
 *
 * Keyframes live in `segment.common_keyframes[].keyframe_list[]`, with
 * time_offset relative to the segment start. A custom curve from one
 * keyframe to the next is a `keyframe_graph_list` entry referenced by the
 * keyframe's graphID.
 */
object KeyframeEditor {

    data class Param(val id: String, val label: String, val base: Double)

    /** [curve] eases the way to the next keyframe; [customCurve] marks a multi-point graph we can only keep. */
    data class Key(val offset: Long, val value: Double, val curve: Bezier?, val customCurve: Boolean = false)

    val CLIP_PARAMS = listOf(
        "KFTypePositionX" to "Posisi X",
        "KFTypePositionY" to "Posisi Y",
        "KFTypeScaleX" to "Skala X",
        "KFTypeScaleY" to "Skala Y",
        "KFTypeRotation" to "Rotasi",
        "KFTypeAlpha" to "Opasitas",
    )

    /** CapCut's resource for a user-drawn curve, as seen in real drafts. */
    private const val CURVE_RESOURCE_ID = "7002055543216935426"
    private const val CURVE_RESOURCE_NAME = "Garis lurus"

    /** Segments this editor can work on: effects and video clips. */
    fun editable(draft: Draft): List<SegmentRef> = draft.segments().filter {
        it.trackType == Draft.TYPE_VIDEO || (it.trackType == Draft.TYPE_EFFECT && effectMaterial(draft, it) != null)
    }

    fun isClip(seg: SegmentRef) = seg.trackType == Draft.TYPE_VIDEO

    fun effectMaterial(draft: Draft, seg: SegmentRef): JsonObject? =
        seg.materialId?.let { draft.findMaterial(it) }?.material?.takeIf { it.arr("adjust_params") != null }

    fun label(draft: Draft, seg: SegmentRef): String =
        if (isClip(seg)) "Klip" else effectMaterial(draft, seg)?.str("name") ?: "Efek"

    fun params(draft: Draft, seg: SegmentRef): List<Param> {
        if (isClip(seg)) {
            return CLIP_PARAMS.map { (id, label) -> Param(id, label, clipValue(seg.segment, id)) }
        }
        val m = effectMaterial(draft, seg) ?: return emptyList()
        return m.arr("adjust_params")!!.objects().mapNotNull { p ->
            val name = p.str("name") ?: return@mapNotNull null
            Param(name, prettify(name), p.double("value") ?: p.double("default_value") ?: 0.0)
        }
    }

    fun keys(draft: Draft, seg: SegmentRef, paramId: String): List<Key> {
        val group = group(seg.segment, paramId, create = false) ?: return emptyList()
        return group.arr("keyframe_list")?.objects().orEmpty().mapNotNull { kf ->
            val off = kf.long("time_offset") ?: return@mapNotNull null
            val v = kf.arr("values")?.firstOrNull()?.takeIf { it.isJsonPrimitive }?.asDouble ?: return@mapNotNull null
            val (curve, custom) = curveOf(draft, kf)
            Key(off, v, curve, custom)
        }.sortedBy { it.offset }
    }

    fun setBase(draft: Draft, seg: SegmentRef, paramId: String, value: Double) {
        if (isClip(seg)) {
            setClipValue(seg.segment, paramId, value)
            return
        }
        val p = effectMaterial(draft, seg)?.arr("adjust_params")?.objects()?.firstOrNull { it.str("name") == paramId }
            ?: throw DraftException("Parameter $paramId tidak ada.")
        p.addProperty("value", value)
    }

    /** Adds a keyframe, or changes the value of the one already at [offset]. */
    fun putKey(draft: Draft, seg: SegmentRef, paramId: String, offset: Long, value: Double) {
        if (offset < 0 || offset > seg.duration) throw DraftException("Waktu keyframe di luar segmen.")
        val list = group(seg.segment, paramId, create = true)!!.getAsJsonArray("keyframe_list")
        val existing = list.objects().firstOrNull { it.long("time_offset") == offset }
        if (existing != null) {
            existing.add("values", JsonArray().apply { add(value) })
            return
        }
        val kf = JsonObject().apply {
            addProperty("curveType", "Line")
            addProperty("graphID", "")
            addProperty("id", Ids.newId())
            add("left_control", JsonObject().apply { addProperty("x", 0); addProperty("y", 0) })
            add("right_control", JsonObject().apply { addProperty("x", 0); addProperty("y", 0) })
            addProperty("string_value", "")
            add("time_offset", longPrim(offset))
            add("values", JsonArray().apply { add(value) })
        }
        val sorted = (list.objects() + kf).sortedBy { it.long("time_offset") ?: 0L }
        while (list.size() > 0) list.remove(0)
        sorted.forEach(list::add)
    }

    /** Removes every keyframe of [paramId]. */
    fun clearKeys(seg: SegmentRef, paramId: String) {
        val groups = seg.segment.arr("common_keyframes") ?: return
        groups.objects().filter { it.str("property_type") == paramId }.forEach { groups.remove(it) }
    }

    fun deleteKey(seg: SegmentRef, paramId: String, offset: Long): Boolean {
        val group = group(seg.segment, paramId, create = false) ?: return false
        val list = group.getAsJsonArray("keyframe_list")
        val idx = list.objects().indexOfFirst { it.long("time_offset") == offset }
        if (idx < 0) return false
        list.remove(idx)
        if (list.size() == 0) seg.segment.getAsJsonArray("common_keyframes").remove(group)
        return true
    }

    /** Sets (or with null clears) the curve from the keyframe at [offset] to the next one. */
    fun setCurve(draft: Draft, seg: SegmentRef, paramId: String, offset: Long, curve: Bezier?) {
        val kf = group(seg.segment, paramId, create = false)?.arr("keyframe_list")?.objects()
            ?.firstOrNull { it.long("time_offset") == offset }
            ?: throw DraftException("Tidak ada keyframe di ${offset / 1000} ms.")
        if (curve == null) {
            kf.addProperty("graphID", "")
            return
        }
        val reuse = draft.root.arr("keyframe_graph_list")?.objects()?.firstOrNull { g ->
            g.str("resource_id") == CURVE_RESOURCE_ID && curveOfGraph(g) == curve
        }
        if (reuse != null) {
            kf.addProperty("curveType", "Line")
            kf.addProperty("graphID", reuse.str("id"))
            return
        }
        val id = UUID.randomUUID().toString().replace("-", "")
        val graph = JsonObject().apply {
            add("graph_points", JsonArray().apply {
                add(point(0.0, 0.0, 0)); add(point(curve.x1, curve.y1, 1))
                add(point(curve.x2, curve.y2, 1)); add(point(1.0, 1.0, 0))
            })
            addProperty("id", id)
            addProperty("resource_id", CURVE_RESOURCE_ID)
            addProperty("resource_name", CURVE_RESOURCE_NAME)
            addProperty("source_platform", 0)
        }
        draft.root.getOrCreateArray("keyframe_graph_list").add(graph)
        kf.addProperty("curveType", "Line")
        kf.addProperty("graphID", id)
    }

    /** The value CapCut would show at [offset] (for previews). */
    fun valueAt(draft: Draft, seg: SegmentRef, paramId: String, offset: Long): Double {
        val ks = keys(draft, seg, paramId)
        if (ks.isEmpty()) return params(draft, seg).firstOrNull { it.id == paramId }?.base ?: 0.0
        if (offset <= ks.first().offset) return ks.first().value
        if (offset >= ks.last().offset) return ks.last().value
        val i = ks.indexOfLast { it.offset <= offset }
        val a = ks[i]
        val b = ks[i + 1]
        val x = (offset - a.offset).toDouble() / (b.offset - a.offset)
        val e = a.curve?.ease(x) ?: x
        return a.value + (b.value - a.value) * e
    }

    // ---- internals ----

    private fun prettify(name: String) =
        name.removePrefix("effects_adjust_").replace('_', ' ').replaceFirstChar { it.uppercase() }

    private fun point(x: Double, y: Double, type: Int) = JsonObject().apply {
        add("point", JsonObject().apply { addProperty("x", x); addProperty("y", y) })
        addProperty("type", type)
    }

    private fun curveOf(draft: Draft, kf: JsonObject): Pair<Bezier?, Boolean> {
        val gid = kf.str("graphID")?.takeIf { it.isNotEmpty() } ?: return null to false
        val g = draft.findGraph(gid) ?: return null to false
        val b = curveOfGraph(g)
        return b to (b == null)
    }

    /** The bezier of a single-segment graph (4 points), or null for anything else. */
    private fun curveOfGraph(g: JsonObject): Bezier? {
        val pts = g.arr("graph_points")?.objects()?.mapNotNull { it.obj("point") } ?: return null
        if (pts.size != 4) return null
        return Bezier(
            pts[1].double("x") ?: 0.0, pts[1].double("y") ?: 0.0,
            pts[2].double("x") ?: 1.0, pts[2].double("y") ?: 1.0,
        )
    }

    private fun group(seg: JsonObject, paramId: String, create: Boolean): JsonObject? {
        val groups = if (create) seg.getOrCreateArray("common_keyframes") else seg.arr("common_keyframes") ?: return null
        groups.objects().firstOrNull { it.str("property_type") == paramId }?.let { return it }
        if (!create) return null
        return JsonObject().apply {
            addProperty("id", Ids.newId())
            add("keyframe_list", JsonArray())
            addProperty("material_id", "")
            addProperty("property_type", paramId)
        }.also(groups::add)
    }

    private fun clip(seg: JsonObject): JsonObject = seg.obj("clip") ?: JsonObject().apply {
        addProperty("alpha", 1.0)
        add("flip", JsonObject().apply { addProperty("horizontal", false); addProperty("vertical", false) })
        addProperty("rotation", 0.0)
        add("scale", JsonObject().apply { addProperty("x", 1.0); addProperty("y", 1.0) })
        add("transform", JsonObject().apply { addProperty("x", 0.0); addProperty("y", 0.0) })
    }.also { seg.add("clip", it) }

    private fun clipValue(seg: JsonObject, id: String): Double {
        val c = seg.obj("clip")
        return when (id) {
            "KFTypePositionX" -> c?.obj("transform")?.double("x") ?: 0.0
            "KFTypePositionY" -> c?.obj("transform")?.double("y") ?: 0.0
            "KFTypeScaleX" -> c?.obj("scale")?.double("x") ?: 1.0
            "KFTypeScaleY" -> c?.obj("scale")?.double("y") ?: 1.0
            "KFTypeRotation" -> c?.double("rotation") ?: 0.0
            "KFTypeAlpha" -> c?.double("alpha") ?: 1.0
            else -> throw DraftException("Parameter klip tidak dikenal: $id")
        }
    }

    private fun sub(c: JsonObject, key: String, dx: Double, dy: Double): JsonObject =
        c.obj(key) ?: JsonObject().apply { addProperty("x", dx); addProperty("y", dy) }.also { c.add(key, it) }

    private fun setClipValue(seg: JsonObject, id: String, v: Double) {
        val c = clip(seg)
        when (id) {
            "KFTypePositionX" -> sub(c, "transform", 0.0, 0.0).addProperty("x", v)
            "KFTypePositionY" -> sub(c, "transform", 0.0, 0.0).addProperty("y", v)
            "KFTypeScaleX" -> sub(c, "scale", 1.0, 1.0).addProperty("x", v)
            "KFTypeScaleY" -> sub(c, "scale", 1.0, 1.0).addProperty("y", v)
            "KFTypeRotation" -> c.addProperty("rotation", v)
            "KFTypeAlpha" -> c.addProperty("alpha", v.coerceIn(0.0, 1.0))
            else -> throw DraftException("Parameter klip tidak dikenal: $id")
        }
    }
}

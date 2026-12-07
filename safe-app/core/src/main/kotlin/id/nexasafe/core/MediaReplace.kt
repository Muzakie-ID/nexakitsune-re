package id.nexasafe.core

import com.google.gson.JsonObject

/** Lists and swaps the media files (`materials.videos`) of a draft. */
object MediaReplace {

    data class MediaItem(
        val id: String,
        val path: String,
        val type: String,
        val width: Int,
        val height: Int,
        val durationUs: Long,
        val usedBySegments: Int,
    ) {
        val fileName: String get() = path.substringAfterLast('/')
    }

    data class NewMedia(
        /** Absolute path CapCut will open, e.g. /storage/emulated/0/DCIM/x.jpg */
        val path: String,
        val isPhoto: Boolean,
        val width: Int,
        val height: Int,
        /** Length of a video in microseconds; ignored for photos. */
        val durationUs: Long? = null,
    )

    /** CapCut uses this length (3 hours) for still images. */
    const val PHOTO_DURATION_US = 10_800_000_000L

    fun list(draft: Draft): List<MediaItem> {
        val usage = draft.segments().groupingBy { it.materialId }.eachCount()
        return draft.materials.arr("videos")?.objects().orEmpty().mapNotNull { m ->
            val id = m.str("id") ?: return@mapNotNull null
            MediaItem(
                id = id,
                path = m.str("path") ?: "",
                type = m.str("type") ?: "video",
                width = (m.long("width") ?: 0L).toInt(),
                height = (m.long("height") ?: 0L).toInt(),
                durationUs = m.long("duration") ?: 0L,
                usedBySegments = usage[id] ?: 0,
            )
        }
    }

    /** Returns warnings; throws [DraftException] when nothing was changed. */
    fun replace(draft: Draft, materialId: String, media: NewMedia): List<String> {
        validatePath(media.path)
        if (media.width <= 0 || media.height <= 0) throw DraftException("Ukuran media tidak diketahui.")
        val m = draft.materials.arr("videos")?.objects()?.firstOrNull { it.str("id") == materialId }
            ?: throw DraftException("Media $materialId tidak ada di draft.")
        val warnings = mutableListOf<String>()

        m.addProperty("path", media.path)
        m.addProperty("material_name", media.path.substringAfterLast('/'))
        m.addProperty("type", if (media.isPhoto) "photo" else "video")
        m.addProperty("width", media.width)
        m.addProperty("height", media.height)
        resetCrop(m)

        val newLen = if (media.isPhoto) PHOTO_DURATION_US else media.durationUs
        if (newLen != null && newLen > 0) {
            m.add("duration", longPrim(newLen))
            if (!media.isPhoto) warnings += clampSources(draft, materialId, newLen)
        } else if (!media.isPhoto) {
            warnings += "Durasi video baru tidak diketahui; pastikan videonya cukup panjang."
        }
        return warnings
    }

    private fun resetCrop(m: JsonObject) {
        m.add("crop", JsonObject().apply {
            addProperty("lower_left_x", 0.0); addProperty("lower_left_y", 1.0)
            addProperty("lower_right_x", 1.0); addProperty("lower_right_y", 1.0)
            addProperty("upper_left_x", 0.0); addProperty("upper_left_y", 0.0)
            addProperty("upper_right_x", 1.0); addProperty("upper_right_y", 0.0)
        })
        m.addProperty("crop_ratio", "free")
        m.addProperty("crop_scale", 1.0)
    }

    /** A shorter video cannot feed the old source ranges; shorten them. */
    private fun clampSources(draft: Draft, materialId: String, lengthUs: Long): List<String> {
        val out = mutableListOf<String>()
        for (ref in draft.segments().filter { it.materialId == materialId }) {
            val src = ref.segment.obj("source_timerange") ?: continue
            val start = src.long("start") ?: 0L
            val dur = src.long("duration") ?: 0L
            if (start + dur <= lengthUs) continue
            val speed = (ref.segment.double("speed") ?: 1.0).takeIf { it > 0 } ?: 1.0
            val newStart = if (start >= lengthUs) 0L else start
            val newSrcDur = maxOf(0L, minOf(dur, lengthUs - newStart))
            src.add("start", longPrim(newStart))
            src.add("duration", longPrim(newSrcDur))
            ref.segment.obj("target_timerange")?.add(
                "duration", longPrim(maxOf(SegmentCloner.MIN_DURATION_US, Math.round(newSrcDur / speed)))
            )
            out += "Segmen ${ref.id} dipendekkan karena video baru lebih pendek."
        }
        return out
    }

    /**
     * The path is stored as data and never passed to a shell, but reject
     * anything that cannot be a real file path so a broken value never
     * reaches the draft.
     */
    fun validatePath(path: String) {
        if (!path.startsWith("/")) throw DraftException("Path media harus absolut (diawali /).")
        if (path.any { it == '\u0000' || it == '\n' || it == '\r' }) throw DraftException("Path media berisi karakter tidak sah.")
        if (path.split('/').any { it == ".." }) throw DraftException("Path media tidak boleh berisi \"..\".")
    }
}

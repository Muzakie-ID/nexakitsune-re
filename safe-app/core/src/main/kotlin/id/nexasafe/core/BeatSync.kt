package id.nexasafe.core

import com.google.gson.JsonObject

/**
 * Beat sync ("auto jedag-jedug"): copy the effect and overlay segments of a
 * master draft onto a target draft that uses another song, re-timed so that
 * the master's n-th beat marker lands on the target's n-th beat marker.
 *
 * The target draft is changed in memory only; writing it back (with a
 * backup) is the caller's job.
 */
object BeatSync {

    data class Options(
        val copyEffects: Boolean = true,
        val copyOverlays: Boolean = true,
        /** Drop or shorten segments that would run past the end of the target. */
        val trimToTarget: Boolean = true,
    )

    data class Result(
        val effectSegments: Int,
        val overlaySegments: Int,
        val beatsUsed: Int,
        val skipped: Int,
        val warnings: List<String>,
    )

    const val TRACK_NAME_EFFECTS = "Nexa Safe: efek"
    const val TRACK_NAME_OVERLAY = "Nexa Safe: overlay"

    fun run(master: Draft, target: Draft, options: Options = Options()): Result {
        val m = master.userBeats()
        val t = target.userBeats()
        if (m.isEmpty()) throw DraftException("Proyek master tidak memiliki Titik Kuning (beat manual).")
        if (t.isEmpty()) throw DraftException("Proyek baru belum diberi Titik Kuning (beat manual).")
        if (t.size < m.size) {
            throw DraftException("Titik Kuning lagu baru kurang: master punya ${m.size}, proyek baru hanya ${t.size}.")
        }
        if (!options.copyEffects && !options.copyOverlays) throw DraftException("Pilih minimal efek atau overlay.")

        val map = BeatMap(m, t.subList(0, m.size))
        val cloner = SegmentCloner(target, { master.findGraph(it) }) { id -> master.findMaterial(id) }
        val clipEnd = if (options.trimToTarget) target.timelineEnd().takeIf { it > 0 } else null
        val warnings = mutableListOf<String>()
        if (map.anchorCount < m.size) {
            warnings += "${m.size - map.anchorCount} Titik Kuning diabaikan karena urutannya tidak maju."
        }

        val sources = buildList {
            if (options.copyEffects) master.tracks.filter { it.str("type") == Draft.TYPE_EFFECT }
                .forEach { add(it to TRACK_NAME_EFFECTS) }
            if (options.copyOverlays) master.overlayTracks().forEach { add(it to TRACK_NAME_OVERLAY) }
        }

        var effects = 0
        var overlays = 0
        var skipped = 0
        val mainTrack = target.videoTracks().firstOrNull()

        for ((track, name) in sources) {
            val segs = track.arr("segments")?.objects().orEmpty()
            if (segs.isEmpty()) continue
            val newTrack = newTrackLike(track, name)
            val out = newTrack.getAsJsonArray("segments")
            for (seg in segs) {
                val c = cloner.clone(seg, map, 0L, clipEnd)
                if (c == null) { skipped++; continue }
                if (master.binding(seg) != null) rebind(target, c, mainTrack, warnings)
                out.add(c)
                if (track.str("type") == Draft.TYPE_EFFECT) effects++ else overlays++
            }
            if (out.size() > 0) target.root.getAsJsonArray("tracks").add(newTrack)
        }

        if (effects + overlays == 0) {
            throw DraftException("Tidak ada segmen efek/overlay di proyek master yang bisa disalin.")
        }
        if (!options.trimToTarget) {
            target.duration = maxOf(target.duration, target.timelineEnd())
        }
        warnings += cloner.warnings
        if (skipped > 0) warnings += "$skipped segmen dilewati karena jatuh setelah akhir proyek baru."
        return Result(effects, overlays, m.size, skipped, warnings)
    }

    /**
     * An effect bound to a clip of the master points at a segment id that does
     * not exist in the target. Bind it to the target's main-track clip under
     * its start instead, or make it global.
     */
    private fun rebind(target: Draft, seg: JsonObject, mainTrack: JsonObject?, warnings: MutableList<String>) {
        val start = seg.obj("target_timerange")?.long("start") ?: 0L
        val clip = mainTrack?.arr("segments")?.objects()?.firstOrNull {
            val r = it.obj("target_timerange")
            val s = r?.long("start") ?: 0L
            start >= s && start < s + (r?.long("duration") ?: 0L)
        }
        val clipId = clip?.str("id")
        if (clipId != null) {
            target.setBinding(seg, clipId)
        } else {
            target.setBinding(seg, "")
            warnings += "Efek ${seg.str("id")} tidak menemukan klip di bawahnya, ikatannya dilepas."
        }
    }
}

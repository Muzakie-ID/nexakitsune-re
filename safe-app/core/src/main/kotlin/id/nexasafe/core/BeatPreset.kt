package id.nexasafe.core

import com.google.gson.Gson

/**
 * A rule that writes keyframes for one parameter on the beat markers that
 * fall inside a segment.
 *
 *  - PULSE:     B on the beat, back to A after [holdPercent] of the gap to
 *               the next used beat.
 *  - ALTERNATE: A, B, A, B ... one value per used beat.
 *  - RAMP:      A on the beat, sliding to B just before the next used beat.
 *
 * [everyN] and [startAt] pick the beats (every 2nd beat starting at the 1st,
 * ...). [offsetPercent] shifts all keys by a share of the beat gap
 * (negative = earlier). [curve] eases each step; null is a straight line.
 */
data class BeatPreset(
    val name: String,
    val pattern: Pattern,
    val valueA: Double,
    val valueB: Double,
    val everyN: Int = 1,
    val startAt: Int = 1,
    val holdPercent: Double = 50.0,
    val offsetPercent: Double = 0.0,
    val curve: Bezier? = null,
    /** Parameter this preset is meant for; the user may apply it to another. */
    val suggestedParam: String? = null,
) {
    enum class Pattern { PULSE, ALTERNATE, RAMP }

    fun toJson(): String = gson.toJson(this)

    companion object {
        private val gson = Gson()
        private const val FRAME_US = 33_333L

        fun fromJson(text: String): BeatPreset = try {
            gson.fromJson(text, BeatPreset::class.java).also { it.validate() }
        } catch (e: DraftException) {
            throw e
        } catch (e: Exception) {
            throw DraftException("Preset tidak terbaca: ${e.message}")
        }

        val BUILT_IN = listOf(
            BeatPreset("Geser horizontal", Pattern.ALTERNATE, 0.4, 0.6, curve = Bezier(0.42, 0.0, 0.58, 1.0),
                suggestedParam = "effects_adjust_horizontal_shift"),
            BeatPreset("Geser vertikal", Pattern.ALTERNATE, 0.4, 0.6, curve = Bezier(0.42, 0.0, 0.58, 1.0),
                suggestedParam = "effects_adjust_vertical_shift"),
            BeatPreset("Vertikal naik pelan", Pattern.RAMP, 0.5, 0.7, curve = Bezier(0.0, 0.0, 0.37, 1.0),
                suggestedParam = "effects_adjust_vertical_shift"),
            BeatPreset("Vertikal turun tajam", Pattern.PULSE, 0.5, 0.3, holdPercent = 35.0,
                curve = Bezier(0.81, 0.0, 1.0, 1.0), suggestedParam = "effects_adjust_vertical_shift"),
            BeatPreset("Denyut intensitas", Pattern.PULSE, 0.0, 1.0, holdPercent = 40.0,
                curve = Bezier(0.0, 0.0, 0.27, 1.0), suggestedParam = "effects_adjust_intensity"),
            BeatPreset("Zoom ketukan", Pattern.PULSE, 1.0, 1.15, holdPercent = 45.0,
                curve = Bezier(0.0, 0.0, 0.37, 1.0), suggestedParam = "KFTypeScaleX"),
        )
    }

    fun validate() {
        if (everyN < 1) throw DraftException("\"Setiap N beat\" minimal 1.")
        if (startAt < 1) throw DraftException("\"Mulai dari beat ke\" minimal 1.")
        if (holdPercent !in 1.0..100.0) throw DraftException("Persen tahan harus 1–100.")
        if (offsetPercent !in -100.0..100.0) throw DraftException("Persen geser harus -100–100.")
    }

    /**
     * Writes the keyframes; existing keyframes of the parameter are replaced
     * when [replace] is set. Returns how many keyframes were written.
     */
    fun apply(
        draft: Draft, seg: SegmentRef, paramId: String,
        beats: List<Long> = draft.userBeats(), replace: Boolean = true,
    ): Int {
        validate()
        val inside = beats.filter { it >= seg.start && it < seg.end }.map { it - seg.start }
        val used = inside.filterIndexed { i, _ -> i >= startAt - 1 && (i - (startAt - 1)) % everyN == 0 }
        if (used.isEmpty()) throw DraftException("Tidak ada Titik Kuning yang terpakai di dalam segmen ini.")

        val keys = ArrayList<Pair<Long, Double>>()
        for ((i, b) in used.withIndex()) {
            val next = used.getOrNull(i + 1) ?: seg.duration
            val gap = maxOf(FRAME_US, next - b)
            val shift = Math.round(gap * offsetPercent / 100.0)
            val at = b + shift
            when (pattern) {
                Pattern.PULSE -> {
                    keys += at to valueB
                    keys += at + maxOf(FRAME_US, Math.round(gap * holdPercent / 100.0)) to valueA
                }
                Pattern.ALTERNATE -> keys += at to (if (i % 2 == 0) valueA else valueB)
                Pattern.RAMP -> {
                    keys += at to valueA
                    keys += at + maxOf(FRAME_US, gap - FRAME_US) to valueB
                }
            }
        }

        if (replace) KeyframeEditor.clearKeys(seg, paramId)
        val clamped = keys.map { (t, v) -> t.coerceIn(0L, seg.duration) to v }
            .associate { it } // later key wins on equal time
            .toSortedMap()
        for ((t, v) in clamped) KeyframeEditor.putKey(draft, seg, paramId, t, v)
        if (curve != null) {
            val times = clamped.keys.toList()
            for (t in times.dropLast(1)) KeyframeEditor.setCurve(draft, seg, paramId, t, curve)
        }
        return clamped.size
    }
}

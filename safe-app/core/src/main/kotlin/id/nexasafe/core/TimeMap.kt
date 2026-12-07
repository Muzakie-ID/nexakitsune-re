package id.nexasafe.core

/** Maps a time on one axis (microseconds) to a time on another. */
fun interface TimeMap {
    fun map(t: Long): Long

    companion object {
        /** t -> toStart + (t - fromStart) * scale. */
        fun linear(fromStart: Long, toStart: Long, scale: Double = 1.0) =
            TimeMap { t -> toStart + Math.round((t - fromStart) * scale) }
    }
}

/**
 * Piecewise linear map anchored at pairs of points (from[i] -> to[i]).
 *
 * Between two anchors time is stretched linearly. Before the first anchor and
 * after the last one it is only shifted, so nothing is stretched by a ratio
 * that no beat supports. Anchors that do not move forward on both axes are
 * dropped, so the map is always monotonic.
 */
class BeatMap(from: List<Long>, to: List<Long>) : TimeMap {
    private val a: LongArray
    private val b: LongArray

    init {
        require(from.isNotEmpty() && from.size == to.size) { "anchor lists must be non-empty and of equal size" }
        val xs = ArrayList<Long>()
        val ys = ArrayList<Long>()
        for (i in from.indices) {
            if (xs.isEmpty() || (from[i] > xs.last() && to[i] > ys.last())) {
                xs += from[i]; ys += to[i]
            }
        }
        a = xs.toLongArray()
        b = ys.toLongArray()
    }

    val anchorCount: Int get() = a.size

    override fun map(t: Long): Long {
        if (t <= a[0]) return t + (b[0] - a[0])
        val last = a.size - 1
        if (t >= a[last]) return t + (b[last] - a[last])
        var lo = 0
        var hi = last
        while (hi - lo > 1) {
            val mid = (lo + hi) ushr 1
            if (a[mid] <= t) lo = mid else hi = mid
        }
        val f = (t - a[lo]).toDouble() / (a[hi] - a[lo]).toDouble()
        return b[lo] + Math.round(f * (b[hi] - b[lo]))
    }
}

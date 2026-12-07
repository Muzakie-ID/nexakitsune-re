package id.nexasafe.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.MotionEvent
import android.view.View
import id.nexasafe.core.Draft
import id.nexasafe.core.SegmentRef

/**
 * Small read-only picture of a draft: one row per track, segments as bars,
 * beat markers as yellow lines, keyframes of the selected parameter as
 * ticks. Tapping a bar selects that segment.
 */
class TimelineView(context: Context) : View(context) {

    var onSelect: (SegmentRef) -> Unit = {}

    private var draft: Draft? = null
    private var rows: List<List<SegmentRef>> = emptyList()
    private var beats: List<Long> = emptyList()
    private var end = 1L
    private var selected: SegmentRef? = null
    private var keyTimes: List<Long> = emptyList()

    private val density = resources.displayMetrics.density
    private val rowH = 22 * density
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val line = Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeWidth = 1.5f * density }

    fun show(d: Draft) {
        draft = d
        rows = d.tracks.map { t -> d.segments().filter { it.track === t } }.filter { it.isNotEmpty() }
        beats = d.userBeats()
        end = maxOf(1L, d.timelineEnd())
        requestLayout(); invalidate()
    }

    fun select(seg: SegmentRef?, keyframeOffsets: List<Long> = emptyList()) {
        selected = seg
        keyTimes = keyframeOffsets
        invalidate()
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val h = (maxOf(1, rows.size) * rowH + 8 * density).toInt()
        setMeasuredDimension(MeasureSpec.getSize(widthMeasureSpec), h)
    }

    private fun x(t: Long) = paddingLeft + (width - paddingLeft - paddingRight) * (t.toFloat() / end)

    override fun onDraw(c: Canvas) {
        c.drawColor(Color.rgb(30, 30, 34))
        rows.forEachIndexed { r, segs ->
            val top = 4 * density + r * rowH
            for (s in segs) {
                fill.color = when {
                    s.id == selected?.id -> Color.rgb(232, 116, 59)
                    s.trackType == Draft.TYPE_EFFECT -> Color.rgb(120, 90, 200)
                    s.trackType == Draft.TYPE_AUDIO -> Color.rgb(60, 150, 110)
                    s.trackType == Draft.TYPE_VIDEO -> Color.rgb(70, 120, 200)
                    else -> Color.GRAY
                }
                c.drawRoundRect(x(s.start), top + 2, maxOf(x(s.end), x(s.start) + 3), top + rowH - 2, 4f, 4f, fill)
            }
        }
        line.color = Color.YELLOW
        for (b in beats) c.drawLine(x(b), 0f, x(b), height.toFloat(), line)
        val sel = selected ?: return
        line.color = Color.WHITE
        for (k in keyTimes) {
            val kx = x(sel.start + k)
            c.drawLine(kx, height - 10 * density, kx, height.toFloat(), line)
        }
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        if (e.action != MotionEvent.ACTION_UP) return true
        val r = ((e.y - 4 * density) / rowH).toInt()
        val t = ((e.x - paddingLeft) / (width - paddingLeft - paddingRight) * end).toLong()
        rows.getOrNull(r)?.firstOrNull { t >= it.start && t <= it.end }?.let(onSelect)
        performClick()
        return true
    }

    override fun performClick(): Boolean = super.performClick()
}

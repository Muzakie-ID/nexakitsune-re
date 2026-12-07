package id.nexasafe.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.view.MotionEvent
import android.view.View
import id.nexasafe.core.Bezier

/** Cubic-bezier editor: drag the two orange handles. */
class CurveView(context: Context) : View(context) {

    var curve = Bezier(0.42, 0.0, 0.58, 1.0)
        set(v) { field = v; invalidate() }
    var onChange: (Bezier) -> Unit = {}

    private val d = resources.displayMetrics.density
    private val pad = 24 * d
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = 2.5f * d }
    private val dot = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(232, 116, 59) }
    private var dragging = 0

    // y range shown: -0.5 .. 1.5 so overshoot fits
    private fun px(x: Double) = (pad + (width - 2 * pad) * x).toFloat()
    private fun py(y: Double) = (height - pad - (height - 2 * pad) * (y + 0.5) / 2.0).toFloat()
    private fun vx(p: Float) = ((p - pad) / (width - 2 * pad)).toDouble().coerceIn(0.0, 1.0)
    private fun vy(p: Float) = ((height - pad - p) / (height - 2 * pad) * 2.0 - 0.5).coerceIn(-0.5, 1.5)

    override fun onMeasure(w: Int, h: Int) {
        val width = MeasureSpec.getSize(w)
        setMeasuredDimension(width, (width * 0.9f).toInt())
    }

    override fun onDraw(c: Canvas) {
        c.drawColor(Color.rgb(30, 30, 34))
        stroke.color = Color.DKGRAY
        c.drawRect(px(0.0), py(1.0), px(1.0), py(0.0), stroke)
        stroke.color = Color.GRAY
        c.drawLine(px(0.0), py(0.0), px(curve.x1), py(curve.y1), stroke)
        c.drawLine(px(1.0), py(1.0), px(curve.x2), py(curve.y2), stroke)
        stroke.color = Color.WHITE
        val path = Path().apply {
            moveTo(px(0.0), py(0.0))
            cubicTo(px(curve.x1), py(curve.y1), px(curve.x2), py(curve.y2), px(1.0), py(1.0))
        }
        c.drawPath(path, stroke)
        c.drawCircle(px(curve.x1), py(curve.y1), 9 * d, dot)
        c.drawCircle(px(curve.x2), py(curve.y2), 9 * d, dot)
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        when (e.action) {
            MotionEvent.ACTION_DOWN -> {
                parent?.requestDisallowInterceptTouchEvent(true)
                val d1 = Math.hypot((e.x - px(curve.x1)).toDouble(), (e.y - py(curve.y1)).toDouble())
                val d2 = Math.hypot((e.x - px(curve.x2)).toDouble(), (e.y - py(curve.y2)).toDouble())
                dragging = if (d1 <= d2) 1 else 2
            }
            MotionEvent.ACTION_MOVE -> {
                curve = if (dragging == 1) curve.copy(x1 = vx(e.x), y1 = vy(e.y)) else curve.copy(x2 = vx(e.x), y2 = vy(e.y))
                onChange(curve)
            }
            MotionEvent.ACTION_UP -> { dragging = 0; performClick() }
        }
        return true
    }

    override fun performClick(): Boolean = super.performClick()
}

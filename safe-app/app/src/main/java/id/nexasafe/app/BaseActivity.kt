package id.nexasafe.app

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import id.nexasafe.core.DraftException
import id.nexasafe.core.SegmentRef
import java.util.Locale
import java.util.concurrent.Executors

/** Small programmatic UI kit shared by the screens, plus background work. */
abstract class BaseActivity : Activity() {

    protected val store by lazy { DraftStore(this) }
    protected lateinit var column: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val p = dp(16)
            setPadding(p, p, p, p)
        }
        setContentView(ScrollView(this).apply { addView(column) })
    }

    protected fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    protected fun heading(text: String) = TextView(this).apply {
        this.text = text
        textSize = 18f
        setTypeface(typeface, Typeface.BOLD)
        setPadding(0, dp(12), 0, dp(4))
    }.also(column::addView)

    protected fun text(text: String) = TextView(this).apply {
        this.text = text
        setPadding(0, dp(2), 0, dp(6))
    }.also(column::addView)

    protected fun button(text: String, onClick: () -> Unit) = Button(this).apply {
        this.text = text
        setOnClickListener { onClick() }
    }.also(column::addView)

    protected fun check(text: String, checked: Boolean) = CheckBox(this).apply {
        this.text = text
        isChecked = checked
    }.also(column::addView)

    protected fun <T> spinner(items: List<T> = emptyList()) = Spinner(this).apply {
        adapter = ArrayAdapter(this@BaseActivity, android.R.layout.simple_spinner_dropdown_item, items)
    }.also(column::addView)

    protected fun <T> Spinner.setItems(items: List<T>) {
        adapter = ArrayAdapter(this@BaseActivity, android.R.layout.simple_spinner_dropdown_item, items)
    }

    protected fun Spinner.onSelect(action: (Int) -> Unit) {
        onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: android.widget.AdapterView<*>?, v: View?, pos: Int, id: Long) = action(pos)
            override fun onNothingSelected(p: android.widget.AdapterView<*>?) {}
        }
    }

    @Suppress("UNCHECKED_CAST")
    protected fun <T> Spinner.selected(): T? = selectedItem as T?

    protected fun <E : Enum<E>> radios(
        options: List<Pair<E, String>>, initial: E, onChange: (E) -> Unit = {},
    ): () -> E {
        val group = RadioGroup(this)
        val ids = HashMap<Int, E>()
        for ((value, label) in options) {
            val rb = RadioButton(this).apply { this.text = label; id = View.generateViewId() }
            ids[rb.id] = value
            group.addView(rb)
            if (value == initial) rb.isChecked = true
        }
        column.addView(group)
        group.setOnCheckedChangeListener { _, id -> ids[id]?.let(onChange) }
        return { ids[group.checkedRadioButtonId] ?: initial }
    }

    /** Runs [task] off the main thread with a progress dialog; errors are shown, not thrown. */
    protected fun <T> background(task: () -> T, done: (T) -> Unit) {
        val dialog = AlertDialog.Builder(this)
            .setView(ProgressBar(this).apply { setPadding(dp(24), dp(24), dp(24), dp(24)) })
            .setCancelable(false)
            .show()
        worker.execute {
            val result = runCatching(task)
            runOnUiThread {
                if (isFinishing || isDestroyed) return@runOnUiThread
                dialog.dismiss()
                result.fold(done) { e -> showError(e) }
            }
        }
    }

    protected fun showError(e: Throwable) {
        val msg = if (e is DraftException) e.message else "${e.javaClass.simpleName}: ${e.message}"
        info("Gagal", msg ?: "Kesalahan tidak diketahui.")
    }

    protected fun info(title: String, message: String) {
        AlertDialog.Builder(this).setTitle(title).setMessage(message).setPositiveButton("OK", null).show()
    }

    protected fun confirm(title: String, message: String, yes: String = "Simpan", onYes: () -> Unit) {
        AlertDialog.Builder(this).setTitle(title).setMessage(message)
            .setPositiveButton(yes) { _, _ -> onYes() }
            .setNegativeButton("Batal", null)
            .show()
    }

    protected fun warningsText(warnings: List<String>) =
        if (warnings.isEmpty()) "" else "\n\nCatatan:\n" + warnings.distinct().joinToString("\n") { "• $it" }

    companion object {
        private val worker = Executors.newSingleThreadExecutor()

        fun seconds(us: Long) = String.format(Locale.US, "%.2fs", us / 1_000_000.0)
    }
}

/** Spinner label for a clip on the timeline. */
class SegmentItem(val ref: SegmentRef, private val label: String) {
    override fun toString() = label

    companion object {
        fun clipsOf(draft: id.nexasafe.core.Draft): List<SegmentItem> {
            val out = mutableListOf<SegmentItem>()
            draft.videoTracks().forEachIndexed { t, track ->
                val trackName = if (t == 0) "Utama" else "Overlay $t"
                draft.segments().filter { it.track === track }.forEachIndexed { i, s ->
                    out += SegmentItem(
                        s,
                        "$trackName #${i + 1}  ${BaseActivity.seconds(s.start)}–${BaseActivity.seconds(s.end)}"
                    )
                }
            }
            return out
        }
    }
}

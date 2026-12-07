package id.nexasafe.app

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import id.nexasafe.core.BeatPreset
import id.nexasafe.core.Bezier
import id.nexasafe.core.Draft
import id.nexasafe.core.DraftException
import id.nexasafe.core.KeyframeEditor
import id.nexasafe.core.SegmentRef
import java.util.Locale

/**
 * Timeline, effect/clip parameter editor, keyframes, curves and beat
 * presets. Edits stay in memory until "Simpan ke CapCut".
 */
class EditorActivity : BaseActivity() {

    private class SegItem(val ref: SegmentRef, val label: String) { override fun toString() = label }
    private class ParamItem(val p: KeyframeEditor.Param) { override fun toString() = p.label }

    private var drafts: List<DraftEntry> = emptyList()
    private var entry: DraftEntry? = null
    private var draft: Draft? = null
    private var dirty = false

    private lateinit var draftSpinner: Spinner
    private lateinit var timeline: TimelineView
    private lateinit var segSpinner: Spinner
    private lateinit var paramSpinner: Spinner
    private lateinit var baseLabel: TextView
    private lateinit var keyList: LinearLayout
    private lateinit var status: TextView
    private var segItems: List<SegItem> = emptyList()

    private val prefs by lazy { getSharedPreferences("nexa_safe_presets", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Timeline & editor efek"
        heading("Draft")
        draftSpinner = spinner<DraftEntry>()
        timeline = TimelineView(this).also { column.addView(it) }
        text("Kuning = Titik Kuning. Ketuk batang untuk memilih segmen.")

        heading("Segmen dan parameter")
        segSpinner = spinner<SegItem>()
        paramSpinner = spinner<ParamItem>()
        baseLabel = text("")
        button("Ubah nilai dasar…") { editBase() }

        heading("Keyframe")
        keyList = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }.also { column.addView(it) }
        button("Tambah keyframe…") { addKey() }
        button("Terapkan preset beat…") { pickPreset() }

        heading("Simpan")
        status = text("")
        val mini = check("Paksa CapCut memuat ulang draft (pindahkan mini_draft.json ke backup)", true)
        button("Simpan ke CapCut") { save(mini.isChecked) }

        draftSpinner.onSelect { pos -> loadDraft(pos) }
        segSpinner.onSelect { refreshParams() }
        paramSpinner.onSelect { refreshKeys() }
        timeline.onSelect = { ref -> segItems.indexOfFirst { it.ref.id == ref.id }.takeIf { it >= 0 }?.let(segSpinner::setSelection) }
        background({ store.listDrafts() }) { list -> drafts = list; draftSpinner.setItems(list) }
    }

    // ------------------------------------------------------------ loading

    private fun loadDraft(pos: Int) {
        val e = drafts.getOrNull(pos) ?: return
        if (dirty && e.name != entry?.name) {
            confirm("Buang perubahan?", "Perubahan pada ${entry?.name} belum disimpan.", yes = "Buang") { doLoad(e) }
            return
        }
        doLoad(e)
    }

    private fun doLoad(e: DraftEntry) {
        background({ store.read(e) }) { d ->
            entry = e; draft = d; dirty = false
            timeline.show(d)
            var clip = 0
            segItems = KeyframeEditor.editable(d).map { s ->
                val what = if (KeyframeEditor.isClip(s)) "Klip ${++clip}" else KeyframeEditor.label(d, s)
                SegItem(s, "$what  ${seconds(s.start)}–${seconds(s.end)}")
            }
            segSpinner.setItems(segItems)
            refreshParams()
        }
    }

    private fun seg() = segSpinner.selected<SegItem>()?.ref
    private fun param() = paramSpinner.selected<ParamItem>()?.p

    private fun refreshParams() {
        val d = draft ?: return
        val s = seg() ?: return
        val keep = param()?.id
        val items = KeyframeEditor.params(d, s).map(::ParamItem)
        paramSpinner.setItems(items)
        items.indexOfFirst { it.p.id == keep }.takeIf { it >= 0 }?.let(paramSpinner::setSelection)
        refreshKeys()
    }

    private fun refreshKeys() {
        val d = draft ?: return
        val s = seg() ?: return
        val p = param()
        status.text = if (dirty) "Ada perubahan yang belum disimpan." else "Tidak ada perubahan."
        keyList.removeAllViews()
        if (p == null) { timeline.select(s); baseLabel.text = ""; return }
        val base = KeyframeEditor.params(d, s).first { it.id == p.id }.base
        baseLabel.text = String.format(Locale.US, "Nilai dasar: %.4f", base)
        val keys = KeyframeEditor.keys(d, s, p.id)
        timeline.select(s, keys.map { it.offset })
        if (keys.isEmpty()) keyList.addView(TextView(this).apply { text = getString(R.string.editor_no_keys) })
        for (k in keys) {
            val kc = k.curve
            val curve = when {
                k.customCurve -> "kurva khusus"
                kc == null -> "garis lurus"
                else -> Bezier.PRESETS.firstOrNull { it.second == kc }?.first ?: kc.format()
            }
            keyList.addView(Button(this).apply {
                isAllCaps = false
                text = String.format(Locale.US, "%s  →  %.4f   (%s)", seconds(k.offset), k.value, curve)
                setOnClickListener { keyMenu(k) }
            })
        }
    }

    private fun changed() {
        dirty = true
        draft?.let(timeline::show)
        refreshKeys()
    }

    // ------------------------------------------------------------- edits

    private fun guarded(block: () -> Unit) = runCatching(block).onSuccess { changed() }.onFailure(::showError)

    private fun editBase() {
        val d = draft ?: return; val s = seg() ?: return; val p = param() ?: return
        val cur = KeyframeEditor.params(d, s).first { it.id == p.id }.base
        askNumbers("Nilai dasar ${p.label}", listOf("Nilai" to cur)) { (v) -> guarded { KeyframeEditor.setBase(d, s, p.id, v) } }
    }

    private fun addKey() {
        val d = draft ?: return; val s = seg() ?: return; val p = param() ?: return
        askNumbers(
            "Keyframe ${p.label}",
            listOf("Waktu dalam segmen (detik)" to 0.0, "Nilai" to KeyframeEditor.valueAt(d, s, p.id, 0)),
        ) { (t, v) -> guarded { KeyframeEditor.putKey(d, s, p.id, Math.round(t * 1_000_000), v) } }
    }

    private fun keyMenu(k: KeyframeEditor.Key) {
        val d = draft ?: return; val s = seg() ?: return; val p = param() ?: return
        AlertDialog.Builder(this).setTitle("Keyframe ${seconds(k.offset)}")
            .setItems(arrayOf("Ubah nilai", "Ubah kurva ke keyframe berikutnya", "Hapus")) { _, which ->
                when (which) {
                    0 -> askNumbers("Nilai", listOf("Nilai" to k.value)) { (v) -> guarded { KeyframeEditor.putKey(d, s, p.id, k.offset, v) } }
                    1 -> editCurve(k.curve) { c -> guarded { KeyframeEditor.setCurve(d, s, p.id, k.offset, c) } }
                    2 -> guarded { KeyframeEditor.deleteKey(s, p.id, k.offset) }
                }
            }.show()
    }

    private fun editCurve(current: Bezier?, done: (Bezier?) -> Unit) {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(16), dp(8), dp(16), 0) }
        val view = CurveView(this).apply { curve = current ?: Bezier(0.42, 0.0, 0.58, 1.0) }
        val field = EditText(this).apply { setText(view.curve.format()) }
        var linear = current == null
        view.onChange = { linear = false; field.setText(it.format()) }
        val presets = Spinner(this).apply {
            adapter = ArrayAdapter(this@EditorActivity, android.R.layout.simple_spinner_dropdown_item, Bezier.PRESETS.map { it.first })
            setSelection(if (current == null) 0 else Bezier.PRESETS.indexOfFirst { it.second == current }.coerceAtLeast(0), false)
        }
        var initial = true // Spinner reports its initial selection once; ignore it.
        presets.onSelect { i ->
            if (initial) { initial = false; return@onSelect }
            val c = Bezier.PRESETS[i].second
            if (c == null) linear = true else { linear = false; view.curve = c; field.setText(c.format()) }
        }
        box.addView(presets); box.addView(view); box.addView(field)
        AlertDialog.Builder(this).setTitle("Kurva").setView(box)
            .setPositiveButton("Pakai") { _, _ ->
                if (linear) done(null)
                else runCatching { Bezier.parse(field.text.toString()) }.onSuccess(done).onFailure(::showError)
            }
            .setNegativeButton("Batal", null).show()
    }

    // ----------------------------------------------------------- presets

    private fun savedPresets(): List<BeatPreset> =
        prefs.getStringSet("presets", emptySet()).orEmpty().mapNotNull { runCatching { BeatPreset.fromJson(it) }.getOrNull() }
            .sortedBy { it.name }

    private fun pickPreset() {
        if (seg() == null || param() == null) return info("Belum lengkap", "Pilih segmen dan parameter dulu.")
        val all = BeatPreset.BUILT_IN + savedPresets()
        val labels = all.map { p -> p.name + (p.suggestedParam?.let { " • $it" } ?: "") } + "Preset baru…"
        AlertDialog.Builder(this).setTitle("Preset beat")
            .setItems(labels.toTypedArray()) { _, i -> presetForm(all.getOrNull(i)) }
            .show()
    }

    private fun presetForm(start: BeatPreset?) {
        val d = draft ?: return; val s = seg() ?: return; val p = param() ?: return
        val init = start ?: BeatPreset("Preset saya", BeatPreset.Pattern.ALTERNATE, 0.4, 0.6)
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(16), dp(8), dp(16), 0) }
        fun field(label: String, v: String, numeric: Boolean = true): EditText {
            box.addView(TextView(this).apply { text = label })
            return EditText(this).apply {
                setText(v)
                if (numeric) inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL or InputType.TYPE_NUMBER_FLAG_SIGNED
            }.also(box::addView)
        }
        val name = field("Nama", init.name, numeric = false)
        val group = RadioGroup(this)
        val patternIds = BeatPreset.Pattern.entries.associateBy { android.view.View.generateViewId() }
        val patternLabel = mapOf(
            BeatPreset.Pattern.PULSE to "Denyut (B di beat, kembali ke A)",
            BeatPreset.Pattern.ALTERNATE to "Bergantian A / B",
            BeatPreset.Pattern.RAMP to "Naik bertahap A → B",
        )
        for ((id, pat) in patternIds) group.addView(RadioButton(this).apply {
            this.id = id; text = patternLabel[pat]; isChecked = pat == init.pattern
        })
        box.addView(group)
        val a = field("Nilai A", init.valueA.toString())
        val b = field("Nilai B", init.valueB.toString())
        val every = field("Setiap N beat", init.everyN.toString())
        val from = field("Mulai dari beat ke", init.startAt.toString())
        val hold = field("Tahan % (denyut)", init.holdPercent.toString())
        val off = field("Geser % (negatif = lebih awal)", init.offsetPercent.toString())
        box.addView(TextView(this).apply { text = getString(R.string.editor_curve) })
        val curve = Spinner(this).apply {
            adapter = ArrayAdapter(this@EditorActivity, android.R.layout.simple_spinner_dropdown_item, Bezier.PRESETS.map { it.first })
            setSelection(Bezier.PRESETS.indexOfFirst { it.second == init.curve }.coerceAtLeast(0))
        }.also(box::addView)
        val keep = CheckBox(this).apply { text = getString(R.string.editor_save_preset) }.also(box::addView)

        AlertDialog.Builder(this).setTitle("Preset untuk ${p.label}")
            .setView(android.widget.ScrollView(this).apply { addView(box) })
            .setPositiveButton("Terapkan") { _, _ ->
                runCatching {
                    BeatPreset(
                        name.text.toString().ifBlank { "Preset" },
                        patternIds[group.checkedRadioButtonId] ?: init.pattern,
                        a.num(), b.num(), every.num().toInt(), from.num().toInt(), hold.num(), off.num(),
                        Bezier.PRESETS[curve.selectedItemPosition].second, p.id,
                    )
                }.onFailure(::showError).onSuccess { preset ->
                    guarded {
                        val n = preset.apply(d, s, p.id)
                        if (keep.isChecked) {
                            val set = prefs.getStringSet("presets", emptySet()).orEmpty()
                                .filterNot { runCatching { BeatPreset.fromJson(it).name }.getOrNull() == preset.name }.toSet()
                            prefs.edit().putStringSet("presets", set + preset.toJson()).apply()
                        }
                        info("Preset diterapkan", "$n keyframe ditulis.")
                    }
                }
            }
            .setNegativeButton("Batal", null).show()
    }

    // -------------------------------------------------------------- save

    private fun save(resetMini: Boolean) {
        val e = entry ?: return; val d = draft ?: return
        if (!dirty) return info("Tidak ada perubahan", "Belum ada yang diubah.")
        confirm("Simpan ke ${e.name}?", "Timeline lama dibackup dulu.") {
            background({ store.write(e, d, resetMini) }) { backup ->
                dirty = false
                refreshKeys()
                info("Selesai", "Draft disimpan. Backup: $backup")
            }
        }
    }

    // ------------------------------------------------------------ helpers

    private fun EditText.num(): Double =
        text.toString().trim().replace(',', '.').toDoubleOrNull() ?: throw DraftException("Angka tidak sah: \"$text\"")

    private fun askNumbers(title: String, fields: List<Pair<String, Double>>, done: (List<Double>) -> Unit) {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(16), dp(8), dp(16), 0) }
        val edits = fields.map { (label, v) ->
            box.addView(TextView(this).apply { text = label })
            EditText(this).apply {
                setText(String.format(Locale.US, "%.4f", v))
                inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL or InputType.TYPE_NUMBER_FLAG_SIGNED
            }.also(box::addView)
        }
        AlertDialog.Builder(this).setTitle(title).setView(box)
            .setPositiveButton("OK") { _, _ -> runCatching { edits.map { it.num() } }.onSuccess(done).onFailure(::showError) }
            .setNegativeButton("Batal", null).show()
    }
}

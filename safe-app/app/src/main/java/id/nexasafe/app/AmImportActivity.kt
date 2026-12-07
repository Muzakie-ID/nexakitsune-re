package id.nexasafe.app

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.app.AlertDialog
import id.nexasafe.core.AlightMotion
import id.nexasafe.core.AmImport
import id.nexasafe.core.AmRootCommands
import java.text.DateFormat
import java.util.Date
import id.nexasafe.core.Draft
import id.nexasafe.core.DraftException

/**
 * Alight Motion import, offline: the user picks a project XML or a shared
 * package (.zip) from their own storage. Nothing is downloaded.
 */
class AmImportActivity : BaseActivity() {

    private var scene: AlightMotion.Scene? = null
    private var drafts: List<DraftEntry> = emptyList()

    private lateinit var summary: TextView
    private lateinit var target: Spinner
    private lateinit var layerSpinner: Spinner
    private lateinit var clipSpinner: Spinner
    private lateinit var library: Spinner
    private lateinit var mapField: EditText
    private lateinit var offsetField: EditText

    private val prefs by lazy { getSharedPreferences("nexa_safe_am", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Import Alight Motion"
        text(
            "Pilih file proyek Alight Motion (.xml) atau paket bagikan (.zip) yang ada di HP. " +
                "Tidak ada yang diunduh; file hanya dibaca."
        )
        button("Pilih file AM…") {
            startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE); type = "*/*"
            }, REQ_FILE)
        }
        button("Ambil dari Alight Motion (root)…") { pickFromAm() }
        summary = text("Belum ada file.")

        heading("Draft tujuan")
        target = spinner<DraftEntry>()
        text("Waktu 0 di AM ditaruh di detik ke (timeline CapCut):")
        offsetField = EditText(this).apply {
            setText(prefs.getString("offset", "0"))
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }.also(column::addView)
        val mini = check("Paksa CapCut memuat ulang draft (pindahkan mini_draft.json ke backup)", true)

        heading("1. Bookmark → Titik Kuning")
        val replace = check("Ganti Titik Kuning yang sudah ada", true)
        button("Pasang bookmark sebagai Titik Kuning") {
            val off = try { offsetMs() } catch (e: DraftException) { return@button showError(e) }
            run(mini.isChecked, "bookmark") { d, s ->
                val n = AmImport.applyBookmarks(d, s, off, replace.isChecked)
                "$n Titik Kuning dipasang di lagu pertama."
            }
        }

        heading("2. Gerakan layer → keyframe klip")
        layerSpinner = spinner<AlightMotion.Layer>()
        clipSpinner = spinner<SegmentItem>()
        val stretch = check("Regangkan panjang layer ke panjang klip", false)
        button("Pasang gerakan") {
            val layer = layerSpinner.selected<AlightMotion.Layer>() ?: return@button info("Belum lengkap", "Pilih layer.")
            val clip = clipSpinner.selected<SegmentItem>() ?: return@button info("Belum lengkap", "Pilih klip.")
            run(mini.isChecked, "gerakan") { d, s ->
                val r = AmImport.applyMotion(d, s, layer, clip.ref.id!!, stretch.isChecked)
                "${r.keyframes} keyframe (${r.properties.joinToString()})." + warningsText(r.warnings)
            }
        }

        heading("3. Efek AM → efek CapCut")
        text(
            "Efek diambil dari \"draft pustaka\": draft CapCut tempat Anda sudah menambahkan efek yang ingin dipakai. " +
                "Tabel di bawah: id efek AM = nama efek CapCut."
        )
        library = spinner<DraftEntry>()
        mapField = EditText(this).apply {
            setText(prefs.getString("map", null) ?: AmImport.formatEffectMap(AmImport.DEFAULT_EFFECT_MAP))
            minLines = 4
        }.also(column::addView)
        button("Tambah efek dari semua layer") {
            val lib = library.selected<DraftEntry>() ?: return@button info("Belum lengkap", "Pilih draft pustaka.")
            val off = try { offsetMs() } catch (e: DraftException) { return@button showError(e) }
            val map = AmImport.parseEffectMap(mapField.text.toString())
            prefs.edit().putString("map", mapField.text.toString()).apply()
            run(mini.isChecked, "efek") { d, s ->
                val libDraft = store.read(lib)
                val r = AmImport.applyEffects(d, libDraft, s.layers, map, off * 1000)
                "${r.added} efek ditambahkan." +
                    (if (r.missing.isEmpty()) "" else "\n\nTidak dipasang:\n" + r.missing.joinToString("\n") { "• $it" }) +
                    warningsText(r.warnings)
            }
        }

        target.onSelect { pos -> loadClips(pos) }
        background({ store.listDrafts() }) { list ->
            drafts = list
            target.setItems(list)
            library.setItems(list)
        }
    }

    private fun offsetMs(): Long {
        val t = offsetField.text.toString().replace(',', '.').toDoubleOrNull()
            ?: throw DraftException("Offset waktu tidak sah.")
        prefs.edit().putString("offset", offsetField.text.toString()).apply()
        return Math.round(t * 1000)
    }

    private fun loadClips(pos: Int) {
        val e = drafts.getOrNull(pos) ?: return
        background({ SegmentItem.clipsOf(store.read(e)) }) { clipSpinner.setItems(it) }
    }

    /** Read target fresh, apply, show what changed, then save with backup. */
    private fun run(resetMini: Boolean, what: String, op: (Draft, AlightMotion.Scene) -> String) {
        val s = scene ?: return info("Belum ada file", "Pilih file Alight Motion dulu.")
        val e = target.selected<DraftEntry>() ?: return info("Belum lengkap", "Pilih draft tujuan.")
        background({
            val d = store.read(e)
            d to op(d, s)
        }) { (d, msg) ->
            confirm("Simpan $what ke ${e.name}?", msg) {
                background({ store.write(e, d, resetMini) }) { backup ->
                    info("Selesai", "Draft disimpan. Backup: $backup")
                    loadClips(drafts.indexOf(e))
                }
            }
        }
    }

    @Deprecated("Platform Activity API; fine for a single picker.")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        val uri = data?.data ?: return
        if (requestCode != REQ_FILE || resultCode != RESULT_OK) return
        background({
            val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: throw DraftException("File tidak bisa dibuka.")
            AlightMotion.load(bytes)
        }) { s -> show(s) }
    }

    /**
     * Lists project files inside Alight Motion's own storage (read-only, via
     * root) so a project imported into AM from a share link can be used
     * without copying it by hand.
     */
    private fun pickFromAm() {
        val rc = AmRootCommands()
        background({
            val r = RootShell.run(rc.listProjects(), timeoutSec = 120)
            if (r.code != 0 && r.out.isEmpty()) throw DraftException(
                "Tidak bisa membaca ${rc.filesDir}. Pastikan izin root diberikan dan Alight Motion terpasang." +
                    if (r.err.isNotEmpty()) "\n\n${r.err.take(200)}" else ""
            )
            rc.parseListing(r.text)
        }) { list ->
            if (list.isEmpty()) return@background info(
                "Tidak ada proyek",
                "Tidak ada file proyek di ${rc.filesDir}. Buka link share di Alight Motion dan tekan Import dulu.",
            )
            val fmt = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
            val labels = list.map { "${it.relative}\n${fmt.format(Date(it.mtime * 1000))} • ${it.size / 1024} KB" }
            AlertDialog.Builder(this).setTitle("Proyek Alight Motion (terbaru di atas)")
                .setItems(labels.toTypedArray()) { _, i ->
                    val item = list[i]
                    background({
                        AlightMotion.load(RootShell.check(rc.read(item.path), what = "Membaca ${item.relative}").out)
                    }) { s -> show(s) }
                }
                .setNegativeButton("Batal", null).show()
        }
    }

    private fun show(s: AlightMotion.Scene) {
        scene = s
        val animated = s.layers.filter { l -> l.tracks.values.any { it.animated } }
        val fx = s.layers.sumOf { it.effects.size }
        summary.text = getString(
            R.string.am_summary, s.title, s.width.toInt(), s.height.toInt(), s.totalMs / 1000.0,
            s.layers.size, animated.size, fx, s.bookmarksMs.size,
        )
        layerSpinner.setItems(animated)
    }

    companion object {
        private const val REQ_FILE = 3
    }
}

package id.nexasafe.app

import android.os.Bundle
import android.widget.Spinner
import android.widget.TextView
import id.nexasafe.core.EffectBundle
import java.io.File

class EffectBundleActivity : BaseActivity() {

    private val clipboardFile by lazy { File(filesDir, "effect_clipboard.json") }
    private var drafts: List<DraftEntry> = emptyList()

    private lateinit var srcDraft: Spinner
    private lateinit var srcClip: Spinner
    private lateinit var dstDraft: Spinner
    private lateinit var dstClip: Spinner
    private lateinit var clipboardLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Bundle efek"

        heading("Salin dari klip (wadah)")
        srcDraft = spinner<DraftEntry>()
        srcClip = spinner<SegmentItem>()
        val selection = radios(
            listOf(
                EffectBundle.Selection.BOUND to "Efek yang terikat ke klip",
                EffectBundle.Selection.OVERLAPPING to "Semua efek yang mulai di rentang klip",
            ),
            EffectBundle.Selection.BOUND,
        )
        button("Salin ke clipboard") {
            val d = srcDraft.selected<DraftEntry>() ?: return@button
            val clip = srcClip.selected<SegmentItem>() ?: return@button info("Belum lengkap", "Pilih klip sumber.")
            background({
                val bundle = EffectBundle.copy(store.read(d), clip.ref.id!!, selection())
                clipboardFile.writeText(bundle.toJson())
                bundle
            }) { b ->
                refreshClipboard()
                info("Disalin", "${b.effectCount} efek disalin dari klip ${seconds(b.anchorDuration)}.")
            }
        }
        clipboardLabel = text("")

        heading("Tempel ke klip")
        dstDraft = spinner<DraftEntry>()
        dstClip = spinner<SegmentItem>()
        val mode = radios(
            listOf(
                EffectBundle.PasteMode.STRETCH to "Regangkan ke panjang klip",
                EffectBundle.PasteMode.KEEP to "Timing asli (potong yang tidak muat)",
                EffectBundle.PasteMode.BEATS to "Ikuti Titik Kuning di klip tujuan",
            ),
            EffectBundle.PasteMode.STRETCH,
        )
        val resetMini = check("Paksa CapCut memuat ulang draft (pindahkan mini_draft.json ke backup)", true)
        button("Tempel") {
            val d = dstDraft.selected<DraftEntry>() ?: return@button
            val clip = dstClip.selected<SegmentItem>() ?: return@button info("Belum lengkap", "Pilih klip tujuan.")
            if (!clipboardFile.exists()) return@button info("Clipboard kosong", "Salin efek dari sebuah klip dulu.")
            background({
                val draft = store.read(d)
                val bundle = EffectBundle.parse(clipboardFile.readText())
                draft to bundle.paste(draft, clip.ref.id!!, mode())
            }) { (draft, r) ->
                confirm(
                    "Simpan ke ${d.name}?",
                    "${r.segments} efek akan ditempel (mode ${r.modeUsed.name.lowercase()})." + warningsText(r.warnings)
                ) {
                    background({ store.write(d, draft, resetMini.isChecked) }) { backup ->
                        info("Selesai", "Draft disimpan. Backup: $backup")
                    }
                }
            }
        }

        srcDraft.onSelect { pos -> loadClips(pos, srcClip) }
        dstDraft.onSelect { pos -> loadClips(pos, dstClip) }
        refreshClipboard()
        background({ store.listDrafts() }) { list ->
            drafts = list
            srcDraft.setItems(list)
            dstDraft.setItems(list)
        }
    }

    private fun loadClips(pos: Int, into: Spinner) {
        val entry = drafts.getOrNull(pos) ?: return
        background({ SegmentItem.clipsOf(store.read(entry)) }) { into.setItems(it) }
    }

    private fun refreshClipboard() {
        clipboardLabel.text = if (!clipboardFile.exists()) "Clipboard: kosong" else runCatching {
            val b = EffectBundle.parse(clipboardFile.readText())
            "Clipboard: ${b.effectCount} efek dari klip ${seconds(b.anchorDuration)}"
        }.getOrElse { "Clipboard: tidak terbaca" }
    }

}

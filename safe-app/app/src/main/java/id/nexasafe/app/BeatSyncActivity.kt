package id.nexasafe.app

import android.os.Bundle
import android.widget.Spinner
import id.nexasafe.core.BeatSync
import id.nexasafe.core.DraftException

class BeatSyncActivity : BaseActivity() {

    private lateinit var master: Spinner
    private lateinit var target: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Beat sync"
        text(
            "Menyalin efek dan overlay dari draft master ke draft baru. Titik Kuning ke-n di master " +
                "dipetakan ke Titik Kuning ke-n di draft baru, jadi efeknya ikut ketukan lagu baru. " +
                "Draft master tidak diubah."
        )
        heading("Draft master (sumber efek)")
        master = spinner<DraftEntry>()
        heading("Draft baru (tujuan)")
        target = spinner<DraftEntry>()

        heading("Opsi")
        val effects = check("Salin efek", true)
        val overlays = check("Salin overlay", true)
        val trim = check("Potong yang melewati akhir draft baru", true)
        val resetMini = check("Paksa CapCut memuat ulang draft (pindahkan mini_draft.json ke backup)", true)

        button("Jalankan") {
            val m = master.selected<DraftEntry>()
            val t = target.selected<DraftEntry>()
            if (m == null || t == null) return@button info("Belum lengkap", "Pilih draft master dan draft baru.")
            if (m.name == t.name) return@button info("Draft sama", "Master dan tujuan harus draft yang berbeda.")
            val options = BeatSync.Options(effects.isChecked, overlays.isChecked, trim.isChecked)

            background({
                val md = store.read(m)
                val td = store.read(t)
                td to BeatSync.run(md, td, options)
            }) { (td, r) ->
                confirm(
                    "Simpan ke ${t.name}?",
                    "Akan ditambahkan ${r.effectSegments} efek dan ${r.overlaySegments} overlay " +
                        "memakai ${r.beatsUsed} Titik Kuning." + warningsText(r.warnings)
                ) {
                    background({ store.write(t, td, resetMini.isChecked) }) { backup ->
                        info("Selesai", "Draft disimpan. Backup: $backup")
                    }
                }
            }
        }
        load()
    }

    private fun load() {
        background({ store.listDrafts() }) { drafts ->
            if (drafts.size < 2) showError(DraftException("Butuh minimal dua draft di folder ini."))
            master.setItems(drafts)
            target.setItems(drafts)
        }
    }
}

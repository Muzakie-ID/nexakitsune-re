package id.nexasafe.app

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView

class MainActivity : BaseActivity() {

    private lateinit var sourceLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        heading("Nexa Safe")
        text(
            "Pengolah draft CapCut versi aman. Tanpa izin internet, tanpa lisensi online, tanpa " +
                "pengiriman log. Mode root hanya menjalankan perintah tetap yang argumennya di-quote, " +
                "tidak pernah rm -rf atau chmod. Setiap perubahan didahului backup."
        )

        heading("1. Sumber draft")
        sourceLabel = text("")
        radios(
            listOf(
                DraftStore.Mode.ROOT to "Root: langsung ke folder CapCut",
                DraftStore.Mode.FOLDER to "Folder pilihan (tanpa root)",
            ),
            store.mode,
        ) { store.mode = it; refresh() }
        button("Cek akses root") {
            background({ RootShell.isRoot() }) { ok ->
                info(
                    "Akses root",
                    if (ok) "Root tersedia." else "Root tidak tersedia atau izin ditolak. Buka Magisk/KernelSU dan izinkan Nexa Safe."
                )
            }
        }
        button("Paket CapCut…") { editPackage() }
        val stop = check("Hentikan CapCut sebelum menyimpan (mode root)", store.stopCapcut)
        stop.setOnCheckedChangeListener { _, v -> store.stopCapcut = v }
        button("Pilih folder (mode tanpa root)…") {
            startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT_TREE), REQ_TREE)
        }

        heading("2. Alat")
        button("Beat sync (Auto JJ)") { open(BeatSyncActivity::class.java) }
        button("Timeline, editor efek, kurva & preset beat") { open(EditorActivity::class.java) }
        button("Salin / tempel bundle efek") { open(EffectBundleActivity::class.java) }
        button("Ganti media") { open(MediaActivity::class.java) }
        button("Import Alight Motion (XML/zip)") { open(AmImportActivity::class.java) }
        button("Periksa draft rusak") { open(CleanerActivity::class.java) }

        heading("3. Keamanan")
        button("Pulihkan dari backup") { open(RestoreActivity::class.java) }
        button("Log perintah root") {
            val log = RootShell.log()
            info("Perintah root (sesi ini)", if (log.isEmpty()) "Belum ada." else log.joinToString("\n\n"))
        }
        refresh()
    }

    private fun editPackage() {
        val field = EditText(this).apply { setText(store.capcutPackage) }
        AlertDialog.Builder(this).setTitle("Nama paket CapCut").setView(field)
            .setPositiveButton("Simpan") { _, _ ->
                runCatching { store.capcutPackage = field.text.toString().trim() }.onFailure(::showError)
                refresh()
            }
            .setNegativeButton("Batal", null).show()
    }

    private fun open(cls: Class<*>) {
        if (!store.isConfigured()) {
            info("Folder belum dipilih", "Pilih folder draft dulu, atau pakai mode root.")
            return
        }
        startActivity(Intent(this, cls))
    }

    private fun refresh() {
        sourceLabel.text = store.label
    }

    @Deprecated("Platform Activity API; fine for a single picker.")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        val uri = data?.data
        if (requestCode == REQ_TREE && resultCode == RESULT_OK && uri != null) {
            runCatching { store.setTree(uri) }.onFailure(::showError)
            refresh()
        }
    }

    companion object {
        private const val REQ_TREE = 1
    }
}

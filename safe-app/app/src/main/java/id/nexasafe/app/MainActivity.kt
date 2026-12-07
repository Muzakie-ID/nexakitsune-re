package id.nexasafe.app

import android.content.Intent
import android.os.Bundle
import android.widget.TextView

class MainActivity : BaseActivity() {

    private lateinit var folderLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        heading("Nexa Safe")
        text(
            "Pengolah draft CapCut versi aman. Aplikasi ini tidak punya izin internet, " +
                "tidak memakai root atau shell, tidak punya lisensi online, dan tidak mengirim log ke mana pun. " +
                "Setiap perubahan didahului backup ke folder _nexa_safe_backups, dan tidak ada yang dihapus permanen."
        )

        heading("1. Folder draft")
        folderLabel = text("")
        button("Pilih folder draft…") {
            startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT_TREE), REQ_TREE)
        }
        text(
            "Pilih folder yang berisi folder-folder draft (masing-masing berisi <id>/<id>.json). " +
                "Penyimpanan internal CapCut tidak bisa dibuka tanpa root; salin dulu folder newdrafts " +
                "ke penyimpanan bersama, olah di sini, lalu salin kembali."
        )

        heading("2. Alat")
        button("Beat sync (Auto JJ)") { open(BeatSyncActivity::class.java) }
        button("Salin / tempel bundle efek") { open(EffectBundleActivity::class.java) }
        button("Ganti media") { open(MediaActivity::class.java) }
        button("Periksa draft rusak") { open(CleanerActivity::class.java) }
        refresh()
    }

    private fun open(cls: Class<*>) {
        if (store.treeUri == null) {
            info("Folder belum dipilih", "Pilih folder draft dulu.")
            return
        }
        startActivity(Intent(this, cls))
    }

    private fun refresh() {
        folderLabel.text = "Folder: ${store.rootLabel()}"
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

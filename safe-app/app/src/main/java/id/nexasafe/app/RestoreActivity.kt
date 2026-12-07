package id.nexasafe.app

import android.os.Bundle
import android.widget.Spinner

/** Puts a backed-up timeline back. The current one is backed up first. */
class RestoreActivity : BaseActivity() {

    private lateinit var list: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Pulihkan backup"
        text(
            "Backup disimpan di penyimpanan privat aplikasi setiap kali draft diubah. " +
                "Memulihkan juga membuat backup dari isi saat ini, jadi bisa dibatalkan."
        )
        list = spinner<BackupStore.Backup>()
        val mini = check("Paksa CapCut memuat ulang draft (pindahkan mini_draft.json ke backup)", true)
        button("Pulihkan") {
            val b = list.selected<BackupStore.Backup>() ?: return@button info("Kosong", "Belum ada backup.")
            confirm("Pulihkan ${b.draft}?", "Timeline ${b.draft} diganti dengan backup ${b.stamp}.", yes = "Pulihkan") {
                background({
                    val entry = store.listDrafts().firstOrNull { it.name == b.draft && it.timeline == b.file.name }
                        ?: throw id.nexasafe.core.DraftException("Draft ${b.draft} tidak ada lagi di sumber yang aktif.")
                    store.writeBytes(entry, b.file.readBytes(), mini.isChecked)
                }) { backup ->
                    info("Selesai", "Dipulihkan. Isi sebelumnya disimpan di: $backup")
                    load()
                }
            }
        }
        load()
    }

    private fun load() {
        background({ store.backups.list() }) { list.setItems(it) }
    }
}

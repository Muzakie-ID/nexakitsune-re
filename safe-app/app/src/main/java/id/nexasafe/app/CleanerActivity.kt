package id.nexasafe.app

import android.os.Bundle
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import id.nexasafe.core.DraftScan

/**
 * Lists draft folders without a timeline file. The original app deleted
 * them as root (rm -rf) after every operation, without asking. This only runs
 * on request, shows the list first and moves the selected folders into a
 * trash folder that can be restored by hand.
 */
class CleanerActivity : BaseActivity() {

    private lateinit var list: LinearLayout
    private val boxes = mutableListOf<Pair<CheckBox, BrokenFolder>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Periksa draft rusak"
        text(
            "Mencari folder draft yang tidak punya file timeline (<id>.json / draft_content.json). " +
                "Folder yang dipilih dipindahkan ke ${DraftScan.TRASH_DIR}, tidak dihapus. " +
                "Folder tersembunyi dan folder milik aplikasi ini tidak pernah disentuh."
        )
        button("Pindai ulang") { scan() }
        list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        column.addView(list)
        button("Pindahkan yang dicentang ke trash") { moveSelected() }
        scan()
    }

    private fun scan() {
        background({ store.scanBroken() }) { found ->
            list.removeAllViews()
            boxes.clear()
            if (found.isEmpty()) {
                list.addView(TextView(this).apply { text = getString(R.string.cleaner_none) })
                return@background
            }
            for (c in found) {
                val content = if (c.files.isEmpty()) "kosong" else c.files.take(4).joinToString(", ") +
                    if (c.files.size > 4) ", …" else ""
                val box = CheckBox(this).apply { text = getString(R.string.cleaner_item, c.name, content) }
                list.addView(box)
                boxes += box to c
            }
        }
    }

    private fun moveSelected() {
        val picked = boxes.filter { it.first.isChecked }.map { it.second }
        if (picked.isEmpty()) return info("Tidak ada yang dipilih", "Centang folder yang ingin dipindahkan.")
        confirm(
            "Pindahkan ${picked.size} folder?",
            picked.joinToString("\n") { "• ${it.name}" } + "\n\nFolder dipindahkan ke ${DraftScan.TRASH_DIR}, tidak dihapus.",
            yes = "Pindahkan",
        ) {
            background({ picked.map { store.moveToTrash(it.name) } }) { moved ->
                info("Selesai", "Dipindahkan:\n" + moved.joinToString("\n"))
                scan()
            }
        }
    }
}

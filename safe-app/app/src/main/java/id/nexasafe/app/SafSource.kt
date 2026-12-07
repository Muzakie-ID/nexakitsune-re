package id.nexasafe.app

import android.content.Context
import android.net.Uri
import android.provider.DocumentsContract
import androidx.documentfile.provider.DocumentFile
import id.nexasafe.core.DraftException
import id.nexasafe.core.DraftScan
import java.io.File

/**
 * Folder mode: works on a folder the user granted with the system picker
 * (for example a copy of newdrafts on shared storage). No root needed.
 */
class SafSource(
    private val context: Context,
    private val treeUri: Uri,
    private val backups: BackupStore,
) : DraftSource {

    private fun root(): DocumentFile {
        val doc = DocumentFile.fromTreeUri(context, treeUri)
        if (doc == null || !doc.canRead()) throw DraftException("Folder draft tidak bisa dibaca lagi. Pilih ulang foldernya.")
        return doc
    }

    override val label get() = "Folder: ${DocumentFile.fromTreeUri(context, treeUri)?.name ?: "?"}"

    override fun listDrafts(): List<DraftEntry> = root().listFiles()
        .filter { it.isDirectory && !DraftScan.isIgnored(it.name ?: ".") }
        .mapNotNull { dir ->
            val name = dir.name ?: return@mapNotNull null
            val tl = DraftScan.timelineNames(name).firstNotNullOfOrNull { dir.findFile(it) } ?: return@mapNotNull null
            Triple(name, tl.name ?: return@mapNotNull null, tl.lastModified())
        }
        .sortedByDescending { it.third }
        .map { DraftEntry(it.first, it.second) }

    private fun file(entry: DraftEntry): DocumentFile =
        root().findFile(entry.name)?.findFile(entry.timeline)
            ?: throw DraftException("File ${entry.name}/${entry.timeline} tidak ditemukan.")

    override fun readBytes(entry: DraftEntry): ByteArray =
        context.contentResolver.openInputStream(file(entry).uri)?.use { it.readBytes() }
            ?: throw DraftException("Gagal membaca ${entry.timeline}.")

    override fun writeBytes(entry: DraftEntry, bytes: ByteArray, resetMiniDraft: Boolean): String {
        val f = file(entry)
        val slot = backups.newSlot(entry.name)
        File(slot, entry.timeline).writeBytes(readBytes(entry))

        context.contentResolver.openOutputStream(f.uri, "wt")?.use { it.write(bytes) }
            ?: throw DraftException("Gagal menulis ${entry.timeline}.")

        if (resetMiniDraft) {
            val mini = root().findFile(entry.name)?.findFile("attachment")?.findFile("patch")?.findFile("mini_draft.json")
            if (mini != null) {
                context.contentResolver.openInputStream(mini.uri)?.use { File(slot, "mini_draft.json").writeBytes(it.readBytes()) }
                mini.delete()
            }
        }
        return "${entry.name}/${slot.name} (penyimpanan aplikasi)"
    }

    override fun scanBroken(): List<BrokenFolder> = root().listFiles().filter { it.isDirectory }.mapNotNull { dir ->
        val name = dir.name ?: return@mapNotNull null
        val files = dir.listFiles().mapNotNull { it.name }
        if (DraftScan.classify(name, files) == DraftScan.Status.NO_TIMELINE) BrokenFolder(name, files) else null
    }

    override fun moveToTrash(name: String): String {
        val root = root()
        val dir = root.findFile(name) ?: throw DraftException("Folder $name tidak ditemukan.")
        val trash = root.findFile(DraftScan.TRASH_DIR) ?: root.createDirectory(DraftScan.TRASH_DIR)
            ?: throw DraftException("Tidak bisa membuat folder ${DraftScan.TRASH_DIR}.")
        val moved = runCatching {
            DocumentsContract.moveDocument(context.contentResolver, dir.uri, root.uri, trash.uri)
        }.getOrNull()
        if (moved != null) return "${DraftScan.TRASH_DIR}/$name"
        val newName = "${DraftScan.TRASH_DIR}-${BackupStore.timestamp()}-$name"
        if (!dir.renameTo(newName)) throw DraftException("Gagal memindahkan $name ke trash.")
        return newName
    }
}

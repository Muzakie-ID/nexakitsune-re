package id.nexasafe.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.DocumentsContract
import androidx.documentfile.provider.DocumentFile
import id.nexasafe.core.Draft
import id.nexasafe.core.DraftException
import id.nexasafe.core.DraftScan
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** One draft folder and its timeline file. */
class DraftEntry(val name: String, val dir: DocumentFile, val timeline: DocumentFile?) {
    override fun toString() = name
}

/**
 * All file access of the app. It only reaches the drafts folder the user
 * granted through the system folder picker. There is no shell, no root and
 * no network: every read and write goes through the content resolver.
 *
 * Every write first copies the old file into `_nexa_safe_backups/` inside
 * that folder, and nothing is ever deleted outright: removals are moves into
 * `_nexa_safe_trash/`.
 */
class DraftStore(private val context: Context) {

    private val prefs = context.getSharedPreferences("nexa_safe", Context.MODE_PRIVATE)

    var treeUri: Uri?
        get() = prefs.getString(KEY_TREE, null)?.let(Uri::parse)
        private set(value) = prefs.edit().putString(KEY_TREE, value?.toString()).apply()

    fun setTree(uri: Uri) {
        val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
        context.contentResolver.takePersistableUriPermission(uri, flags)
        treeUri?.takeIf { it != uri }?.let { old ->
            runCatching { context.contentResolver.releasePersistableUriPermission(old, flags) }
        }
        treeUri = uri
    }

    fun root(): DocumentFile {
        val uri = treeUri ?: throw DraftException("Pilih folder draft dulu di layar utama.")
        val doc = DocumentFile.fromTreeUri(context, uri)
        if (doc == null || !doc.canRead()) throw DraftException("Folder draft tidak bisa dibaca lagi. Pilih ulang foldernya.")
        return doc
    }

    fun rootLabel(): String = treeUri?.let { DocumentFile.fromTreeUri(context, it)?.name } ?: "(belum dipilih)"

    /** Draft folders that have a timeline file, newest first. */
    fun listDrafts(): List<DraftEntry> = root().listFiles()
        .filter { it.isDirectory && !DraftScan.isIgnored(it.name ?: ".") }
        .mapNotNull { dir ->
            val name = dir.name ?: return@mapNotNull null
            val tl = DraftScan.timelineNames(name).firstNotNullOfOrNull { dir.findFile(it) }
            if (tl == null) null else DraftEntry(name, dir, tl)
        }
        .sortedByDescending { it.timeline?.lastModified() ?: 0L }

    fun read(entry: DraftEntry): Draft {
        val file = entry.timeline ?: throw DraftException("Draft ${entry.name} tidak punya file timeline.")
        val text = context.contentResolver.openInputStream(file.uri)?.use { it.readBytes().toString(Charsets.UTF_8) }
            ?: throw DraftException("Gagal membaca ${file.name}.")
        return Draft.parse(text)
    }

    /**
     * Backs up the current timeline, then writes [draft] over it. If
     * [resetMiniDraft] is set, CapCut's cached copy
     * (attachment/patch/mini_draft.json) is moved into the backup too, so
     * CapCut rebuilds it from the edited timeline.
     *
     * Returns the backup file name.
     */
    fun write(entry: DraftEntry, draft: Draft, resetMiniDraft: Boolean): String {
        val file = entry.timeline ?: throw DraftException("Draft ${entry.name} tidak punya file timeline.")
        val stamp = timestamp()
        val backupDir = backupDir(entry.name, stamp)
        val backupName = copyInto(file, backupDir, file.name ?: "timeline.json")

        val bytes = draft.toJson().toByteArray(Charsets.UTF_8)
        context.contentResolver.openOutputStream(file.uri, "wt")?.use { it.write(bytes) }
            ?: throw DraftException("Gagal menulis ${file.name}.")

        if (resetMiniDraft) {
            val mini = entry.dir.findFile("attachment")?.findFile("patch")?.findFile("mini_draft.json")
            if (mini != null) {
                copyInto(mini, backupDir, "mini_draft.json")
                mini.delete()
            }
        }
        return "${DraftScan.BACKUP_DIR}/${entry.name}/$stamp/$backupName"
    }

    /**
     * Moves a folder into `_nexa_safe_trash/`. Falls back to renaming it in
     * place with a trash prefix when the provider cannot move documents.
     */
    fun moveToTrash(dir: DocumentFile): String {
        val root = root()
        val trash = root.findFile(DraftScan.TRASH_DIR) ?: root.createDirectory(DraftScan.TRASH_DIR)
            ?: throw DraftException("Tidak bisa membuat folder ${DraftScan.TRASH_DIR}.")
        val name = dir.name ?: "folder"
        val moved = runCatching {
            DocumentsContract.moveDocument(context.contentResolver, dir.uri, root.uri, trash.uri)
        }.getOrNull()
        if (moved != null) return "${DraftScan.TRASH_DIR}/$name"
        val newName = "${DraftScan.TRASH_DIR}-${timestamp()}-$name"
        if (!dir.renameTo(newName)) throw DraftException("Gagal memindahkan $name ke trash.")
        return newName
    }

    private fun backupDir(draftName: String, stamp: String): DocumentFile {
        val root = root()
        val base = root.findFile(DraftScan.BACKUP_DIR) ?: root.createDirectory(DraftScan.BACKUP_DIR)
        val perDraft = base?.let { it.findFile(draftName) ?: it.createDirectory(draftName) }
        val dir = perDraft?.let { it.findFile(stamp) ?: it.createDirectory(stamp) }
        return dir ?: throw DraftException("Tidak bisa membuat folder backup; draft tidak diubah.")
    }

    private fun copyInto(src: DocumentFile, dir: DocumentFile, name: String): String {
        val out = dir.createFile("application/octet-stream", name)
            ?: throw DraftException("Gagal membuat backup $name; draft tidak diubah.")
        val r = context.contentResolver
        r.openInputStream(src.uri).use { input ->
            r.openOutputStream(out.uri).use { output ->
                if (input == null || output == null) throw DraftException("Gagal menyalin backup $name; draft tidak diubah.")
                input.copyTo(output)
            }
        }
        return out.name ?: name
    }

    private fun timestamp(): String = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())

    companion object {
        private const val KEY_TREE = "tree_uri"
    }
}

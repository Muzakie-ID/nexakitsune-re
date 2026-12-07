package id.nexasafe.app

import android.content.Context
import id.nexasafe.core.Draft
import id.nexasafe.core.DraftException
import id.nexasafe.core.RootCommands
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** One draft folder and the name of its timeline file. */
class DraftEntry(val name: String, val timeline: String) {
    override fun toString() = name
}

/** A draft folder without a timeline file, with the names it contains. */
class BrokenFolder(val name: String, val files: List<String>)

/** Where drafts are read from and written to: root (CapCut's own folder) or a SAF folder. */
interface DraftSource {
    val label: String
    fun listDrafts(): List<DraftEntry>
    fun readBytes(entry: DraftEntry): ByteArray

    /**
     * Writes [bytes] over the timeline after backing the old one up. With
     * [resetMiniDraft], CapCut's cached mini_draft.json is backed up and then
     * removed so CapCut rebuilds it. Returns a description of the backup.
     */
    fun writeBytes(entry: DraftEntry, bytes: ByteArray, resetMiniDraft: Boolean): String
    fun scanBroken(): List<BrokenFolder>
    fun moveToTrash(name: String): String

    fun read(entry: DraftEntry): Draft = Draft.parse(readBytes(entry).toString(Charsets.UTF_8))
    fun write(entry: DraftEntry, draft: Draft, resetMiniDraft: Boolean): String =
        writeBytes(entry, draft.toJson().toByteArray(Charsets.UTF_8), resetMiniDraft)
}

/**
 * Backups live in the app's private storage (files/backups/<draft>/<stamp>/),
 * for both modes, so the Restore screen can list them. They are lost if the
 * app is uninstalled.
 */
class BackupStore(context: Context) {
    val root = File(context.filesDir, "backups")

    class Backup(val draft: String, val stamp: String, val file: File) {
        override fun toString() = "$draft  •  $stamp  •  ${file.name}  (${file.length() / 1024} KB)"
    }

    fun newSlot(draft: String): File {
        RootCommands.checkName(draft)
        val dir = File(File(root, draft), timestamp())
        if (!dir.mkdirs() && !dir.isDirectory) throw DraftException("Tidak bisa membuat folder backup; draft tidak diubah.")
        return dir
    }

    fun list(): List<Backup> = root.listFiles().orEmpty().filter { it.isDirectory }.flatMap { d ->
        d.listFiles().orEmpty().filter { it.isDirectory }.flatMap { s ->
            s.listFiles().orEmpty().filter { it.isFile && it.name != "mini_draft.json" }
                .map { Backup(d.name, s.name, it) }
        }
    }.sortedByDescending { it.stamp }

    companion object {
        fun timestamp(): String = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())
    }
}

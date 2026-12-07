package id.nexasafe.core

/**
 * Decides which folders of a CapCut drafts directory look broken.
 *
 * The original app deleted (rm -rf, as root) every folder without
 * `<name>/<name>.json`, automatically, after every operation. Here the scan
 * only reports; the app moves what the user confirms into a trash folder and
 * never deletes anything.
 */
object DraftScan {

    enum class Status {
        /** Has a timeline file. */
        OK,
        /** No timeline file found: candidate for the trash, after confirmation. */
        NO_TIMELINE,
        /** Hidden, ours, or otherwise not a draft folder: never touched. */
        IGNORED,
    }

    const val TRASH_DIR = "_nexa_safe_trash"
    const val BACKUP_DIR = "_nexa_safe_backups"

    /** Timeline file names CapCut versions are known to use. */
    fun timelineNames(folder: String) = listOf("$folder.json", "draft_content.json", "draft_info.json")

    /** Hidden folders and the folders this app creates are never treated as drafts. */
    fun isIgnored(folderName: String) = folderName.startsWith(".") || folderName.startsWith("_nexa_safe")

    fun classify(folderName: String, fileNames: Collection<String>): Status {
        if (isIgnored(folderName)) return Status.IGNORED
        if (fileNames.isEmpty()) return Status.NO_TIMELINE
        return if (timelineNames(folderName).any { it in fileNames }) Status.OK else Status.NO_TIMELINE
    }

    /** Name for a backup copy, e.g. `ABC.json.20261207-101530.bak`. */
    fun backupName(fileName: String, timestamp: String) = "$fileName.$timestamp.bak"
}

package id.nexasafe.app

import id.nexasafe.core.DraftException
import id.nexasafe.core.DraftScan
import id.nexasafe.core.RootCommands
import java.io.File

/**
 * Root mode: works directly in /data/data/<capcut>/files/newdrafts.
 *
 * Writes overwrite the existing file in place (owner, mode and SELinux label
 * stay CapCut's), are read back and compared, and are rolled back from the
 * backup if the comparison fails.
 */
class RootSource(
    private val rc: RootCommands,
    private val backups: BackupStore,
    private val stopCapcut: Boolean,
) : DraftSource {

    override val label get() = "Root: ${rc.draftsDir}"

    override fun listDrafts(): List<DraftEntry> {
        val r = RootShell.run(rc.listTimelineFiles())
        if (r.code != 0 && r.out.isEmpty()) {
            throw DraftException(
                "Tidak bisa membaca ${rc.draftsDir}. Pastikan izin root diberikan dan CapCut " +
                    "(${rc.capcutPackage}) terpasang serta pernah dibuka.${if (r.err.isNotEmpty()) "\n\n${r.err.take(200)}" else ""}"
            )
        }
        return rc.parseTimelineListing(r.text).map { DraftEntry(it.draft, it.timeline) }
    }

    override fun readBytes(entry: DraftEntry): ByteArray =
        RootShell.check(rc.read(rc.draftFile(entry.name, entry.timeline)), what = "Membaca ${entry.name}").out

    override fun writeBytes(entry: DraftEntry, bytes: ByteArray, resetMiniDraft: Boolean): String {
        val path = rc.draftFile(entry.name, entry.timeline)
        if (stopCapcut) RootShell.run(rc.forceStop())

        val slot = backups.newSlot(entry.name)
        val old = readBytes(entry)
        File(slot, entry.timeline).writeBytes(old)

        RootShell.check(rc.overwrite(path), bytes, "Menulis ${entry.timeline}")
        val back = readBytes(entry)
        if (!back.contentEquals(bytes)) {
            RootShell.run(rc.overwrite(path), old)
            throw DraftException("Isi file setelah ditulis tidak sama; draft dikembalikan dari backup.")
        }

        if (resetMiniDraft) {
            val mini = rc.miniDraft(entry.name)
            if (RootShell.run(rc.exists(mini)).code == 0) {
                File(slot, "mini_draft.json").writeBytes(RootShell.check(rc.read(mini), what = "Membaca mini_draft.json").out)
                RootShell.check(rc.removeFile(mini), what = "Menghapus mini_draft.json")
            }
        }
        return "${entry.name}/${slot.name} (penyimpanan aplikasi)"
    }

    override fun scanBroken(): List<BrokenFolder> {
        val r = RootShell.check(rc.listTree(), what = "Memindai ${rc.draftsDir}")
        return rc.parseTree(r.text)
            .filter { (name, files) -> DraftScan.classify(name, files) == DraftScan.Status.NO_TIMELINE }
            .map { (name, files) -> BrokenFolder(name, files) }
    }

    override fun moveToTrash(name: String): String {
        val stamp = BackupStore.timestamp()
        RootShell.check(rc.moveToTrash(name, stamp), what = "Memindahkan $name")
        return "${rc.trashDir}/$stamp/$name"
    }
}

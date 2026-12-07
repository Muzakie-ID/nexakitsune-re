package id.nexasafe.core

/**
 * Builds every shell command the root mode runs.
 *
 * The original app glued draft paths into `su -mm -c "..."` strings inside
 * double quotes, so a folder name with `"`, `$()` or a backtick ran as root,
 * and it deleted folders with `rm -rf` in a loop. Here:
 *
 *  - every argument is single-quoted with [quote], so the shell never
 *    expands it;
 *  - every path is built from a fixed CapCut root plus names checked by
 *    [checkName], so no command can reach outside
 *    `/data/data/<package>/files/`;
 *  - file contents never appear in a command: they go through stdin/stdout;
 *  - writes only overwrite a file that already exists (`[ -f ]`), which keeps
 *    its owner, mode and SELinux label: no chmod 666, no root-owned files;
 *  - there is no `rm -rf`. Folders are moved into a trash folder, and the
 *    only file ever removed is mini_draft.json after it has been backed up.
 */
class RootCommands internal constructor(
    val capcutPackage: String,
    /** Tests only: run against a temp folder instead of /data/data. */
    filesDirForTest: String?,
) {
    constructor(capcutPackage: String = DEFAULT_PACKAGE) : this(capcutPackage, null)


    companion object {
        const val DEFAULT_PACKAGE = "com.lemon.lvoverseas"
        private val PACKAGE_RE = Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z][A-Za-z0-9_]*)+$")

        /** Wraps [s] in single quotes so `sh` takes it literally. */
        fun quote(s: String): String = "'" + s.replace("'", "'\\''") + "'"

        /** A single path component: no separators, no control characters, not "." or "..". */
        fun checkName(name: String): String {
            if (name.isEmpty() || name == "." || name == ".." || name.length > 255 ||
                name.any { it == '/' || it == '\u0000' || it == '\n' || it == '\r' }
            ) throw DraftException("Nama folder/file tidak sah: ${name.take(40)}")
            return name
        }
    }

    init {
        if (!PACKAGE_RE.matches(capcutPackage)) throw DraftException("Nama paket CapCut tidak sah: $capcutPackage")
    }

    val filesDir = filesDirForTest ?: "/data/data/$capcutPackage/files"
    val draftsDir = "$filesDir/newdrafts"
    val trashDir = "$filesDir/${DraftScan.TRASH_DIR}"

    fun draftDir(draft: String) = "$draftsDir/${checkName(draft)}"
    fun draftFile(draft: String, file: String) = "${draftDir(draft)}/${checkName(file)}"
    fun miniDraft(draft: String) = "${draftDir(draft)}/attachment/patch/mini_draft.json"

    /** Prints "0" when the shell really is root. */
    fun whoami() = "id -u"

    /** `<mtime> <path>` per line for every JSON file directly inside a draft folder. */
    fun listTimelineFiles() =
        "find ${quote(draftsDir)} -mindepth 2 -maxdepth 2 -type f -name '*.json' -exec stat -c '%Y %n' {} +"

    /** NUL-separated paths of everything one or two levels below newdrafts (for the draft check). */
    fun listTree() = "find ${quote(draftsDir)} -mindepth 1 -maxdepth 2 -print0"

    /** File content goes to stdout. */
    fun read(path: String) = "cat ${quote(requireInside(path))}"

    /** Replaces the content of an existing file with stdin; fails if the file is missing. */
    fun overwrite(path: String): String {
        val p = quote(requireInside(path))
        return "[ -f $p ] && cat > $p"
    }

    /** Removes exactly one file (used only for mini_draft.json after backing it up). */
    fun removeFile(path: String): String {
        val p = quote(requireInside(path))
        return "[ -f $p ] && rm -f -- $p"
    }

    fun exists(path: String) = "[ -e ${quote(requireInside(path))} ]"

    /** Moves one draft folder into trash/<stamp>/. Never deletes. */
    fun moveToTrash(draft: String, stamp: String): String {
        val dest = "$trashDir/${checkName(stamp)}"
        return "mkdir -p ${quote(dest)} && mv -n -- ${quote(draftDir(draft))} ${quote(dest)}/"
    }

    fun forceStop() = "am force-stop ${quote(capcutPackage)}"

    /** A draft folder found under newdrafts and the timeline file it uses. */
    data class Listing(val draft: String, val timeline: String, val mtime: Long)

    /** Parses [listTimelineFiles] output into one entry per draft, newest first. */
    fun parseTimelineListing(output: String): List<Listing> {
        val byDraft = HashMap<String, MutableMap<String, Long>>()
        for (line in output.lineSequence()) {
            val sp = line.indexOf(' ')
            if (sp <= 0) continue
            val mtime = line.substring(0, sp).toLongOrNull() ?: continue
            val path = line.substring(sp + 1)
            if (!path.startsWith("$draftsDir/")) continue
            val rest = path.removePrefix("$draftsDir/").split('/')
            if (rest.size != 2) continue
            val (draft, file) = rest
            if (DraftScan.isIgnored(draft) || runCatching { checkName(draft); checkName(file) }.isFailure) continue
            byDraft.getOrPut(draft) { HashMap() }[file] = mtime
        }
        return byDraft.mapNotNull { (draft, files) ->
            val tl = DraftScan.timelineNames(draft).firstOrNull { it in files } ?: return@mapNotNull null
            Listing(draft, tl, files.getValue(tl))
        }.sortedByDescending { it.mtime }
    }

    /** Parses [listTree] output into draft folder -> names of its entries. */
    fun parseTree(output: String): Map<String, List<String>> {
        val out = LinkedHashMap<String, MutableList<String>>()
        for (path in output.split('\u0000')) {
            if (!path.startsWith("$draftsDir/")) continue
            val rest = path.removePrefix("$draftsDir/").split('/')
            when (rest.size) {
                1 -> out.getOrPut(rest[0]) { mutableListOf() }
                2 -> out.getOrPut(rest[0]) { mutableListOf() }.add(rest[1])
            }
        }
        return out
    }

    /** Paths handed to a command must stay inside CapCut's files dir. */
    private fun requireInside(path: String): String {
        if (!path.startsWith("$filesDir/") || path.split('/').any { it == ".." || it == "." } ||
            path.any { it == '\u0000' || it == '\n' || it == '\r' }
        ) throw DraftException("Path di luar folder CapCut ditolak: ${path.take(80)}")
        return path
    }
}

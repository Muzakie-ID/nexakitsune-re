package id.nexasafe.core

/**
 * Read-only root access to Alight Motion's own storage, so a project the
 * user imported into AM (for example from a share link) can be opened
 * without copying files by hand.
 *
 * Same rules as [RootCommands]: single-quoted arguments, paths locked inside
 * `/data/data/<am package>/files/`, contents only through stdout. There is
 * no command here that writes, moves or deletes anything in AM's folder.
 */
class AmRootCommands internal constructor(
    val amPackage: String,
    /** Tests only: run against a temp folder instead of /data/data. */
    filesDirForTest: String?,
) {
    constructor(amPackage: String = DEFAULT_PACKAGE) : this(amPackage, null)

    companion object {
        const val DEFAULT_PACKAGE = "com.alightcreative.motion"
        private val PACKAGE_RE = Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z][A-Za-z0-9_]*)+$")

        /** Project files are small; media is skipped by size. */
        const val MAX_KB = 20 * 1024
    }

    init {
        if (!PACKAGE_RE.matches(amPackage)) throw DraftException("Nama paket Alight Motion tidak sah: $amPackage")
    }

    val filesDir = filesDirForTest ?: "/data/data/$amPackage/files"

    /**
     * `<mtime> <size> <path>` per line for every file under AM's files dir
     * that looks like a project: an .xml/.zip/.amp file, or any file up to
     * [MAX_KB] whose text contains `<scene`.
     */
    fun listProjects(): String {
        val q = RootCommands.quote(filesDir)
        return "find $q -type f -size -${MAX_KB}k " +
            "\\( -name '*.xml' -o -name '*.zip' -o -name '*.amp' -o -exec grep -q -s -F '<scene' {} \\; \\) " +
            "-exec stat -c '%Y %s %n' {} +"
    }

    /** File content goes to stdout. */
    fun read(path: String) = "cat ${RootCommands.quote(requireInside(path))}"

    data class Listing(val path: String, val relative: String, val mtime: Long, val size: Long)

    /** Parses [listProjects] output, newest first. */
    fun parseListing(output: String): List<Listing> = output.lineSequence().mapNotNull { line ->
        val a = line.indexOf(' ').takeIf { it > 0 } ?: return@mapNotNull null
        val b = line.indexOf(' ', a + 1).takeIf { it > 0 } ?: return@mapNotNull null
        val mtime = line.substring(0, a).toLongOrNull() ?: return@mapNotNull null
        val size = line.substring(a + 1, b).toLongOrNull() ?: return@mapNotNull null
        val path = line.substring(b + 1)
        if (runCatching { requireInside(path) }.isFailure) return@mapNotNull null
        Listing(path, path.removePrefix("$filesDir/"), mtime, size)
    }.sortedByDescending { it.mtime }.toList()

    private fun requireInside(path: String): String {
        if (!path.startsWith("$filesDir/") || path.split('/').any { it == ".." || it == "." } ||
            path.any { it == '\u0000' || it == '\n' || it == '\r' }
        ) throw DraftException("Path di luar folder Alight Motion ditolak: ${path.take(80)}")
        return path
    }
}

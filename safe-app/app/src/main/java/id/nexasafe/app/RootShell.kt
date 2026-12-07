package id.nexasafe.app

import id.nexasafe.core.DraftException
import java.util.concurrent.TimeUnit

/**
 * Runs one command per `su -c` call. Commands come only from
 * [id.nexasafe.core.RootCommands]; data goes through stdin/stdout, never
 * into the command line. The last commands run are kept for the log screen.
 */
object RootShell {

    class Result(val code: Int, val out: ByteArray, val err: String) {
        val text: String get() = out.toString(Charsets.UTF_8)
    }

    private val history = ArrayDeque<String>()

    fun log(): List<String> = synchronized(history) { history.toList() }

    fun run(command: String, stdin: ByteArray? = null, timeoutSec: Long = 60): Result {
        synchronized(history) {
            history.addLast(command)
            while (history.size > 200) history.removeFirst()
        }
        val p = try {
            ProcessBuilder("su", "-c", command).start()
        } catch (e: Exception) {
            throw DraftException("Tidak bisa menjalankan su. Apakah HP sudah root dan aplikasi ini diberi izin root?")
        }
        var err = ""
        val errThread = Thread { err = p.errorStream.readBytes().toString(Charsets.UTF_8) }.apply { start() }
        var out = ByteArray(0)
        val outThread = Thread { out = p.inputStream.readBytes() }.apply { start() }
        p.outputStream.use { os -> if (stdin != null) os.write(stdin) }
        if (!p.waitFor(timeoutSec, TimeUnit.SECONDS)) {
            p.destroyForcibly()
            throw DraftException("Perintah root tidak selesai dalam $timeoutSec detik.")
        }
        outThread.join(); errThread.join()
        return Result(p.exitValue(), out, err.trim())
    }

    /** Runs and throws a readable error on a non-zero exit code. */
    fun check(command: String, stdin: ByteArray? = null, what: String): Result {
        val r = run(command, stdin)
        if (r.code != 0) throw DraftException("$what gagal (kode ${r.code})${if (r.err.isNotEmpty()) ": ${r.err.take(200)}" else "."}")
        return r
    }

    fun isRoot(): Boolean = runCatching { run("id -u", timeoutSec = 20).text.trim() == "0" }.getOrDefault(false)
}

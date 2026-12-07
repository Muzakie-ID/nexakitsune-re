package id.nexasafe.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.GZIPOutputStream

/** Runs the Alight Motion listing/read commands with `sh` on a fake AM files dir. */
class AmRootCommandsTest {
    @get:Rule val tmp = TemporaryFolder()

    private fun sh(cmd: String): Pair<Int, ByteArray> {
        val p = ProcessBuilder("sh", "-c", cmd).directory(tmp.root).start()
        p.outputStream.close()
        val out = p.inputStream.readBytes()
        p.waitFor()
        return p.exitValue() to out
    }

    private val xml = """<scene title="T" exportWidth="1080" exportHeight="1920" totalTime="2000"><bookmark t="500"/></scene>"""

    @Test fun listsAndReadsProjects() {
        val files = File(tmp.root, "files")
        val rc = AmRootCommands("com.alightcreative.motion", files.path)
        val evil = "p \$(touch PWN) \"x\" 'y'"
        File(files, "projects/$evil").mkdirs()
        File(files, "projects/$evil/project").writeText(xml)        // no extension, found by content
        File(files, "projects/a.xml").writeText("<x/>")
        File(files, "media").mkdirs()
        File(files, "media/clip.mp4").writeBytes(ByteArray(1000))     // not a project

        val list = rc.parseListing(String(sh(rc.listProjects()).second))
        assertEquals(setOf("projects/$evil/project", "projects/a.xml"), list.map { it.relative }.toSet())
        assertFalse(File(tmp.root, "PWN").exists())

        val bytes = sh(rc.read(list.first { it.relative.endsWith("project") }.path)).second
        val scene = AlightMotion.load(bytes)
        assertEquals("T", scene.title)
        assertEquals(listOf(500L), scene.bookmarksMs)
        assertFalse(File(tmp.root, "PWN").exists())
    }

    @Test fun refusesPathsOutside() {
        val rc = AmRootCommands()
        assertThrows(DraftException::class.java) { rc.read("/data/data/com.lemon.lvoverseas/files/x") }
        assertThrows(DraftException::class.java) { rc.read("/data/data/com.alightcreative.motion/files/../shared_prefs/a.xml") }
        assertThrows(DraftException::class.java) { AmRootCommands("x; rm -rf /") }
        assertTrue(rc.parseListing("1 2 /data/data/com.alightcreative.motion/shared_prefs/a.xml").isEmpty())
    }

    @Test fun loadsGzip() {
        val bos = ByteArrayOutputStream()
        GZIPOutputStream(bos).use { it.write(xml.toByteArray()) }
        assertEquals("T", AlightMotion.load(bos.toByteArray()).title)
    }
}

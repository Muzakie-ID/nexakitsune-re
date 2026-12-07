package id.nexasafe.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.File

class RootCommandsTest {
    private val rc = RootCommands()

    private fun sh(cmd: String): String {
        val p = ProcessBuilder("sh", "-c", cmd).redirectErrorStream(true).start()
        return p.inputStream.readBytes().toString(Charsets.UTF_8).also { p.waitFor() }
    }

    @Test fun quotingSurvivesHostileNamesInARealShell() {
        val marker = File.createTempFile("pwned", "").apply { delete() }
        val evil = listOf(
            "a'b", "\"; touch ${marker.path}; \"", "\$(touch ${marker.path})", "`touch ${marker.path}`",
            "x' ; touch ${marker.path} ; '", "sp ace\ttab", "*", "-rf",
        )
        for (s in evil) {
            assertEquals(s, sh("printf %s ${RootCommands.quote(s)}"))
        }
        assertFalse("command injection ran", marker.exists())
    }

    @Test fun rejectsTraversalAndControlCharacters() {
        for (bad in listOf("", ".", "..", "a/b", "a\nb", "a\u0000b")) {
            try { rc.draftDir(bad); fail(bad) } catch (e: DraftException) { }
        }
        try { rc.read("/data/data/other.app/files/x"); fail() } catch (e: DraftException) { }
        try { rc.read("${rc.filesDir}/../../other/x"); fail() } catch (e: DraftException) { }
        try { RootCommands("com.x; rm -rf /"); fail() } catch (e: DraftException) { }
    }

    @Test fun commandsQuoteEveryPath() {
        val cmd = rc.moveToTrash("my 'draft'", "20261207-101010")
        assertTrue(cmd.contains("'/data/data/com.lemon.lvoverseas/files/newdrafts/my '\\''draft'\\'''"))
        assertTrue(rc.overwrite(rc.draftFile("A", "A.json")).startsWith("[ -f '"))
        assertFalse(listOf(cmd, rc.overwrite(rc.draftFile("A", "A.json"))).any { it.contains("rm -rf") || it.contains("chmod") })
    }

    @Test fun parsesListing() {
        val d = rc.draftsDir
        val out = """
            100 $d/A/A.json
            100 $d/A/other.json
            300 $d/B/draft_content.json
            200 $d/C/cover.json
            50 $d/_nexa_safe_trash/x.json
            garbage line
        """.trimIndent()
        val l = rc.parseTimelineListing(out)
        assertEquals(listOf("B", "A"), l.map { it.draft })
        assertEquals("draft_content.json", l[0].timeline)
    }

    @Test fun parsesTree() {
        val d = rc.draftsDir
        val t = rc.parseTree("$d/A\u0000$d/A/A.json\u0000$d/B\u0000$d/B/cover.jpg\u0000$d/C\u0000")
        assertEquals(listOf("A.json"), t["A"])
        assertEquals(emptyList<String>(), t["C"])
        assertEquals(DraftScan.Status.NO_TIMELINE, DraftScan.classify("B", t["B"]!!))
    }
}

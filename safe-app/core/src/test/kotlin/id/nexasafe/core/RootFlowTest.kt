package id.nexasafe.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/** Runs the root-mode command sequence with plain `sh` against a fake CapCut files dir. */
class RootFlowTest {
    @get:Rule val tmp = TemporaryFolder()

    private fun sh(cmd: String, stdin: ByteArray? = null): Pair<Int, String> {
        val p = ProcessBuilder("sh", "-c", cmd).directory(tmp.root).start()
        p.outputStream.use { if (stdin != null) it.write(stdin) }
        val out = p.inputStream.readBytes().toString(Charsets.UTF_8)
        p.waitFor()
        return p.exitValue() to out
    }

    @Test fun fullFlow() {
        val rc = RootCommands("com.lemon.lvoverseas", File(tmp.root, "files").path)
        val d = File(rc.draftsDir)
        val evil = "B \$(touch PWN) \"x\" 'y'"
        File(d, "A/attachment/patch").mkdirs()
        File(d, "A/A.json").writeText("{\"old\":1}")
        File(d, "A/attachment/patch/mini_draft.json").writeText("m")
        File(d, "$evil").mkdirs(); File(d, "$evil/cover.jpg").writeText("x")
        File(d, "C").mkdirs()

        assertEquals(listOf("A"), rc.parseTimelineListing(sh(rc.listTimelineFiles()).second).map { it.draft })
        assertEquals("{\"old\":1}", sh(rc.read(rc.draftFile("A", "A.json"))).second)

        assertEquals(0, sh(rc.overwrite(rc.draftFile("A", "A.json")), "{\"new\":2}".toByteArray()).first)
        assertEquals("{\"new\":2}", File(d, "A/A.json").readText())
        // overwrite never creates files
        assertNotEquals(0, sh(rc.overwrite(rc.draftFile("A", "nope.json")), "x".toByteArray()).first)
        assertFalse(File(d, "A/nope.json").exists())

        assertEquals(0, sh(rc.exists(rc.miniDraft("A"))).first)
        assertEquals(0, sh(rc.removeFile(rc.miniDraft("A"))).first)
        assertFalse(File(d, "A/attachment/patch/mini_draft.json").exists())
        assertTrue("draft folder itself untouched", File(d, "A/A.json").exists())

        val tree = rc.parseTree(sh(rc.listTree()).second)
        val broken = tree.filter { DraftScan.classify(it.key, it.value) == DraftScan.Status.NO_TIMELINE }.keys
        assertEquals(setOf(evil, "C"), broken)
        for (b in broken) assertEquals(0, sh(rc.moveToTrash(b, "20261207-000000")).first)
        assertTrue(File(rc.trashDir, "20261207-000000/$evil/cover.jpg").exists())
        assertFalse("folder name was executed", File(tmp.root, "PWN").exists() || File(d, "PWN").exists())
    }
}

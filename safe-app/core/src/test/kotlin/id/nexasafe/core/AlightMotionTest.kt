package id.nexasafe.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class AlightMotionTest {

    private val xml = """
        <?xml version="1.0" encoding="utf-8"?>
        <scene title="Tes" width="1080" height="1920" exportWidth="1080" exportHeight="1920" totalTime="4000">
          <bookmark t="1000"/><bookmark t="500"/><bookmark t="3000"/>
          <shape id="1" label="Kotak" startTime="0" endTime="2000">
            <transform>
              <location><kf t="0" v="540,960,0" e="cubicBezier 0.42 0 0.58 1"/><kf t="1" v="1080,480,0"/></location>
              <scale value="1,1"/>
              <opacity><kf t="0" v="0"/><kf t="0.5" v="100"/></opacity>
            </transform>
            <effect id="com.alightcreative.effects.shake2"><property name="frequency" value="2"/></effect>
            <effect id="com.alightcreative.effects.unknownfx"/>
          </shape>
          <embedScene id="2" label="Grup" startTime="1000" endTime="3000">
            <scene><shape id="3" label="Dalam" startTime="500" endTime="1500"/></scene>
          </embedScene>
        </scene>
    """.trimIndent()

    @Test fun parsesSceneLayersAndKeyframes() {
        val s = AlightMotion.parse(xml)
        assertEquals(listOf(500L, 1000L, 3000L), s.bookmarksMs)
        assertEquals(listOf("Kotak", "Grup", "Dalam"), s.layers.map { it.label })
        val inner = s.layers[2]
        assertEquals(1500L to 2500L, inner.startMs to inner.endMs)
        val loc = s.layers[0].tracks["location"]!!
        assertEquals(listOf(0.0, 2000.0), loc.keys.map { it.t }) // fractions -> ms
        assertEquals(Bezier(0.42, 0.0, 0.58, 1.0), loc.keys[0].easing)
        assertEquals("shake2", s.layers[0].effects[0].shortId)
    }

    @Test fun readsXmlFromZip() {
        val bos = ByteArrayOutputStream()
        ZipOutputStream(bos).use { z ->
            z.putNextEntry(ZipEntry("../../evil.txt")); z.write("x".toByteArray()); z.closeEntry()
            z.putNextEntry(ZipEntry("manifest.xml")); z.write("<other/>".toByteArray()); z.closeEntry()
            z.putNextEntry(ZipEntry("proj/project.xml")); z.write(xml.toByteArray()); z.closeEntry()
        }
        assertEquals("Tes", AlightMotion.load(bos.toByteArray()).title)
    }

    @Test fun rejectsDoctypeAndEntities() {
        val evil = """<?xml version="1.0"?><!DOCTYPE s [<!ENTITY x SYSTEM "file:///etc/passwd">]><scene title="&x;"/>"""
        try { AlightMotion.parse(evil); fail() } catch (e: DraftException) { assertTrue(e.message!!.contains("DOCTYPE")) }
    }

    @Test fun bookmarksBecomeBeats() {
        val d = Fixtures.target("[]")
        val n = AmImport.applyBookmarks(d, AlightMotion.parse(xml))
        assertEquals(3, n)
        assertEquals(listOf(500_000L, 1_000_000L, 3_000_000L), d.userBeats())
    }

    @Test fun bookmarksCreateBeatsMaterialWhenMissing() {
        val d = Draft.parse(
            """{"tracks":[{"type":"audio","segments":[{"id":"a","material_id":"m","extra_material_refs":[],
               "target_timerange":{"start":0,"duration":5000000},"source_timerange":{"start":0,"duration":5000000}}]}],
               "materials":{"audios":[{"id":"m"}]}}"""
        )
        AmImport.applyBookmarks(d, AlightMotion.parse(xml))
        assertEquals(3, d.userBeats().size)
    }

    @Test fun motionBecomesClipKeyframes() {
        val d = Fixtures.target()
        val scene = AlightMotion.parse(xml)
        val r = AmImport.applyMotion(d, scene, scene.layers[0], "main2-1", stretch = false)
        val clip = d.findSegment("main2-1")!!
        val xs = KeyframeEditor.keys(d, clip, "KFTypePositionX")
        assertEquals(listOf(0L, 2_000_000L), xs.map { it.offset })
        assertEquals(listOf(0.0, 1.0), xs.map { it.value })
        assertEquals(listOf(0.0, 0.5), KeyframeEditor.keys(d, clip, "KFTypePositionY").map { it.value })
        assertEquals(Bezier(0.42, 0.0, 0.58, 1.0), xs[0].curve)
        assertEquals(listOf(0.0, 1.0), KeyframeEditor.keys(d, clip, "KFTypeAlpha").map { it.value })
        assertTrue("KFTypeScaleX" !in r.properties) // static scale is not animated
    }

    @Test fun effectsCopiedFromLibraryDraft() {
        val d = Fixtures.target()
        val library = Fixtures.master() // has effects named "Shake" and "Blur"
        val scene = AlightMotion.parse(xml)
        val r = AmImport.applyEffects(d, library, scene.layers, AmImport.DEFAULT_EFFECT_MAP)
        assertEquals(1, r.added)
        assertEquals(1, r.missing.size)
        val fx = d.segmentsOfType(Draft.TYPE_EFFECT).single()
        assertEquals(0L, fx.start)
        assertEquals(2_000_000L, fx.duration)
        assertEquals("Shake", d.findMaterial(fx.materialId!!)!!.material.str("name"))
        assertEquals(mapOf("shake2" to "Shake"), AmImport.parseEffectMap("# c\ncom.alightcreative.effects.shake2 = Shake\n"))
    }
}

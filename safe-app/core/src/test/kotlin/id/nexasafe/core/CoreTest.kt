package id.nexasafe.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class TimeMapTest {
    @Test fun interpolatesBetweenAnchors() {
        val m = BeatMap(listOf(1_000, 2_000, 3_000), listOf(2_000, 4_000, 5_000))
        assertEquals(2_000, m.map(1_000))
        assertEquals(3_000, m.map(1_500))
        assertEquals(4_500, m.map(2_500))
    }

    @Test fun shiftsOutsideAnchors() {
        val m = BeatMap(listOf(1_000, 2_000), listOf(2_000, 4_000))
        assertEquals(1_500, m.map(500))
        assertEquals(5_000, m.map(3_000))
    }

    @Test fun dropsAnchorsThatGoBackwards() {
        val m = BeatMap(listOf(1_000, 2_000, 1_500, 3_000), listOf(1_000, 2_000, 2_500, 3_000))
        assertEquals(3, m.anchorCount)
    }
}

class DraftTest {
    @Test fun beatsAreShiftedByAudioPosition() {
        val d = Draft.parse(
            """{"tracks":[{"type":"audio","segments":[{"id":"a","material_id":"m","extra_material_refs":["b"],
               "target_timerange":{"start":500000,"duration":3000000},
               "source_timerange":{"start":1000000,"duration":3000000}}]}],
               "materials":{"beats":[{"id":"b","user_beats":[500000,1500000,2500000,9000000]}]}}"""
        )
        // 500000 is before the source range and 9000000 after it: both dropped.
        assertEquals(listOf(1_000_000L, 2_000_000L), d.userBeats())
    }

    @Test fun millisecondBeatsAreScaled() {
        val d = Draft.parse(
            """{"tracks":[{"type":"audio","segments":[{"id":"a","material_id":"m","extra_material_refs":["b"],
               "target_timerange":{"start":0,"duration":10000000},
               "source_timerange":{"start":0,"duration":10000000}}]}],
               "materials":{"beats":[{"id":"b","user_beats":[1000,2000]}]}}"""
        )
        assertEquals(listOf(1_000_000L, 2_000_000L), d.userBeats())
    }

    @Test fun untouchedFieldsSurviveRoundTrip() {
        val text = """{"id":"X","tracks":[],"materials":{},"f":1.0,"big":10800000000,"s":"<&>"}"""
        assertEquals(text, Draft.parse(text).toJson())
    }

    @Test fun rejectsNonDraft() {
        try { Draft.parse("""{"hello":1}"""); fail() } catch (e: DraftException) { }
        try { Draft.parse("not json"); fail() } catch (e: DraftException) { }
    }
}

class BeatSyncTest {
    @Test fun retimesEffectsAndOverlaysOntoTargetBeats() {
        val master = Fixtures.master()
        val masterBefore = master.toJson()
        val target = Fixtures.target()
        val r = BeatSync.run(master, target)

        assertEquals(2, r.effectSegments)
        assertEquals(1, r.overlaySegments)
        assertEquals(3, r.beatsUsed)
        assertEquals("master must not change", masterBefore, master.toJson())

        val fx = target.tracks.single { it.str("name") == BeatSync.TRACK_NAME_EFFECTS }
        val segs = fx.arr("segments")!!.objects()
        val fx1 = segs[0]
        assertEquals(2_000_000L, fx1.obj("target_timerange")!!.long("start"))
        assertEquals(2_000_000L, fx1.obj("target_timerange")!!.long("duration"))
        val kfs = fx1.arr("common_keyframes")!!.objects()[0].arr("keyframe_list")!!.objects()
        assertEquals(listOf(0L, 2_000_000L), kfs.map { it.long("time_offset") })
        assertNotEquals("kf-1", kfs[0].str("id"))

        // fx-2 was bound to the master's main clip; now bound to the target clip under it.
        val fx2 = segs[1]
        assertEquals(4_000_000L, fx2.obj("target_timerange")!!.long("start"))
        assertEquals(1_000_000L, fx2.obj("target_timerange")!!.long("duration"))
        assertEquals("main2-1", fx2.str("bind_segment_id"))

        // Materials copied under new ids and referenced correctly.
        val newMat = target.findMaterial(fx1.str("material_id")!!)!!
        assertEquals("video_effects", newMat.category)
        assertEquals("Shake", newMat.material.str("name"))
        assertNull(target.findMaterial("vfx-1"))

        val ovl = target.tracks.single { it.str("name") == BeatSync.TRACK_NAME_OVERLAY }
            .arr("segments")!!.objects().single()
        assertEquals(2_000_000L, ovl.obj("target_timerange")!!.long("start"))
        assertEquals(2_000_000L, ovl.obj("source_timerange")!!.long("duration"))
        val spd = ovl.arr("extra_material_refs")!!.single().asString
        assertEquals("speeds", target.findMaterial(spd)!!.category)
    }

    @Test fun failsWhenTargetHasTooFewBeats() {
        try {
            BeatSync.run(Fixtures.master(), Fixtures.target("[2000000,4000000]"))
            fail()
        } catch (e: DraftException) {
            assertTrue(e.message!!.contains("kurang"))
        }
    }

    @Test fun trimsSegmentsPastTargetEnd() {
        val target = Fixtures.target("[9000000,11000000,11500000]")
        val r = BeatSync.run(Fixtures.master(), target)
        val ends = target.segmentsOfType(Draft.TYPE_EFFECT).map { it.end }
        assertTrue(ends.all { it <= 12_000_000L })
        assertTrue(r.warnings.isEmpty() || r.skipped >= 0)
    }
}

class EffectBundleTest {
    @Test fun copiesOnlyBoundEffects() {
        val b = EffectBundle.copy(Fixtures.master(), "main-1", EffectBundle.Selection.BOUND)
        assertEquals(1, b.effectCount)
    }

    @Test fun copyAndPasteStretchAcrossDrafts() {
        val bundle = EffectBundle.parse(
            EffectBundle.copy(Fixtures.master(), "main-1", EffectBundle.Selection.OVERLAPPING).toJson()
        )
        assertEquals(2, bundle.effectCount)

        val target = Fixtures.target()
        val r = bundle.paste(target, "main2-2", EffectBundle.PasteMode.STRETCH)
        assertEquals(2, r.segments)
        val pasted = target.segmentsOfType(Draft.TYPE_EFFECT)
        // anchor 10 s -> clip of 7 s starting at 5 s: scale 0.7
        assertEquals(listOf(5_700_000L, 6_400_000L), pasted.map { it.start })
        assertEquals("main2-2", pasted[1].segment.str("bind_segment_id"))
        assertTrue(pasted.all { target.findMaterial(it.materialId!!) != null })
    }

    @Test fun beatModeFallsBackToStretchWithoutBeats() {
        val bundle = EffectBundle.copy(Fixtures.master(), "main-1", EffectBundle.Selection.OVERLAPPING)
        val target = Fixtures.target("[]")
        val r = bundle.paste(target, "main2-2", EffectBundle.PasteMode.BEATS)
        assertEquals(EffectBundle.PasteMode.STRETCH, r.modeUsed)
    }

    @Test fun rejectsForeignClipboard() {
        try { EffectBundle.parse("""{"format":"x"}"""); fail() } catch (e: DraftException) { }
    }
}

class MediaReplaceTest {
    @Test fun replacesPathResetsCropAndClampsSegments() {
        val d = Fixtures.master()
        val w = MediaReplace.replace(
            d, "vid-1",
            MediaReplace.NewMedia("/storage/emulated/0/DCIM/new.mp4", false, 720, 1280, 4_000_000)
        )
        val m = d.findMaterial("vid-1")!!.material
        assertEquals("/storage/emulated/0/DCIM/new.mp4", m.str("path"))
        assertEquals(720L, m.long("width"))
        assertEquals("free", m.str("crop_ratio"))
        assertEquals(0.0, m.obj("crop")!!.double("upper_left_x")!!, 0.0)
        assertEquals(4_000_000L, d.findSegment("main-1")!!.duration)
        assertEquals(1, w.size)
    }

    @Test fun listsMedia() {
        val items = MediaReplace.list(Fixtures.master())
        assertEquals(listOf("vid-1", "photo-1"), items.map { it.id })
        assertEquals(1, items[0].usedBySegments)
    }

    @Test fun rejectsBadPaths() {
        for (p in listOf("relative.mp4", "/a/../b.mp4", "/a\nb.mp4")) {
            try { MediaReplace.validatePath(p); fail(p) } catch (e: DraftException) { }
        }
        MediaReplace.validatePath("/storage/emulated/0/my \"clip\" \$(x).mp4")
    }
}

class DraftScanTest {
    @Test fun classifies() {
        assertEquals(DraftScan.Status.OK, DraftScan.classify("A1", listOf("A1.json", "attachment")))
        assertEquals(DraftScan.Status.OK, DraftScan.classify("A1", listOf("draft_content.json")))
        assertEquals(DraftScan.Status.NO_TIMELINE, DraftScan.classify("A1", listOf("cover.jpg")))
        assertEquals(DraftScan.Status.NO_TIMELINE, DraftScan.classify("A1", emptyList()))
        assertEquals(DraftScan.Status.IGNORED, DraftScan.classify(".cache", emptyList()))
        assertEquals(DraftScan.Status.IGNORED, DraftScan.classify(DraftScan.TRASH_DIR, emptyList()))
        assertFalse(DraftScan.classify("A1", listOf("a1.json")) == DraftScan.Status.OK)
    }
}

package id.nexasafe.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class EditorTest {

    private fun draftWithEffect() = Draft.parse(
        """
        {"tracks":[
          {"id":"tm","type":"video","segments":[{"id":"clip","material_id":"v","extra_material_refs":[],
            "target_timerange":{"start":0,"duration":4000000}}]},
          {"id":"ta","type":"audio","segments":[{"id":"a","material_id":"am","extra_material_refs":["b"],
            "target_timerange":{"start":0,"duration":4000000},"source_timerange":{"start":0,"duration":4000000}}]},
          {"id":"tf","type":"effect","segments":[{"id":"fx","material_id":"vfx","extra_material_refs":[],
            "target_timerange":{"start":1000000,"duration":2000000},"common_keyframes":[]}]}],
         "materials":{"videos":[{"id":"v","duration":4000000}],"audios":[{"id":"am","duration":4000000}],
           "beats":[{"id":"b","user_beats":[1000000,1500000,2000000,2500000,3500000]}],
           "video_effects":[{"id":"vfx","name":"Pixel Stretch","adjust_params":[
             {"name":"effects_adjust_horizontal_shift","value":0.5,"default_value":0.5},
             {"name":"effects_adjust_intensity","value":0.0,"default_value":0.3}]}]}}
        """.trimIndent()
    )

    @Test fun bezierEasing() {
        val b = Bezier(0.42, 0.0, 0.58, 1.0)
        assertEquals(0.5, b.ease(0.5), 1e-6)
        assertTrue(b.ease(0.25) < 0.25)
        assertEquals(b, Bezier.parse(b.format()))
        try { Bezier.parse("1.5,0,0,1"); fail() } catch (e: DraftException) { }
    }

    @Test fun effectParamsAndKeyframes() {
        val d = draftWithEffect()
        val fx = d.findSegment("fx")!!
        assertEquals(2, KeyframeEditor.editable(d).size)
        val params = KeyframeEditor.params(d, fx)
        assertEquals(listOf("Horizontal shift", "Intensity"), params.map { it.label })

        val p = "effects_adjust_intensity"
        KeyframeEditor.putKey(d, fx, p, 1_000_000, 1.0)
        KeyframeEditor.putKey(d, fx, p, 0, 0.0)
        KeyframeEditor.putKey(d, fx, p, 1_000_000, 0.8) // update, not duplicate
        val ks = KeyframeEditor.keys(d, fx, p)
        assertEquals(listOf(0L, 1_000_000L), ks.map { it.offset })
        assertEquals(0.8, ks[1].value, 0.0)
        assertEquals(0.4, KeyframeEditor.valueAt(d, fx, p, 500_000), 1e-9)

        KeyframeEditor.setCurve(d, fx, p, 0, Bezier(0.42, 0.0, 0.58, 1.0))
        assertEquals(Bezier(0.42, 0.0, 0.58, 1.0), KeyframeEditor.keys(d, fx, p)[0].curve)
        assertTrue(KeyframeEditor.valueAt(d, fx, p, 250_000) < 0.2)
        KeyframeEditor.setCurve(d, fx, p, 1_000_000, Bezier(0.42, 0.0, 0.58, 1.0))
        assertEquals("same curve reuses one graph", 1, d.root.arr("keyframe_graph_list")!!.size())

        KeyframeEditor.setBase(d, fx, "effects_adjust_horizontal_shift", 0.7)
        assertEquals(0.7, KeyframeEditor.params(d, fx)[0].base, 0.0)

        assertTrue(KeyframeEditor.deleteKey(fx, p, 0))
        KeyframeEditor.setCurve(d, fx, p, 1_000_000, null)
        assertNull(KeyframeEditor.keys(d, fx, p)[0].curve)
        try { KeyframeEditor.putKey(d, fx, p, 5_000_000, 1.0); fail() } catch (e: DraftException) { }
    }

    @Test fun clipParamsCreateClipObject() {
        val d = draftWithEffect()
        val clip = d.findSegment("clip")!!
        assertEquals(1.0, KeyframeEditor.params(d, clip).first { it.id == "KFTypeScaleX" }.base, 0.0)
        KeyframeEditor.setBase(d, clip, "KFTypeScaleX", 1.5)
        KeyframeEditor.setBase(d, clip, "KFTypeAlpha", 3.0)
        val c = clip.segment.obj("clip")!!
        assertEquals(1.5, c.obj("scale")!!.double("x")!!, 0.0)
        assertEquals(1.0, c.double("alpha")!!, 0.0)
    }

    @Test fun presetsOnBeats() {
        val d = draftWithEffect()
        val fx = d.findSegment("fx")!! // 1.0 s .. 3.0 s, beats inside: 1.0, 1.5, 2.0, 2.5
        val p = "effects_adjust_horizontal_shift"

        val alt = BeatPreset("t", BeatPreset.Pattern.ALTERNATE, 0.4, 0.6, curve = Bezier(0.42, 0.0, 0.58, 1.0))
        assertEquals(4, alt.apply(d, fx, p))
        val ks = KeyframeEditor.keys(d, fx, p)
        assertEquals(listOf(0L, 500_000L, 1_000_000L, 1_500_000L), ks.map { it.offset })
        assertEquals(listOf(0.4, 0.6, 0.4, 0.6), ks.map { it.value })
        assertTrue(ks.dropLast(1).all { it.curve != null })

        val pulse = BeatPreset("p", BeatPreset.Pattern.PULSE, 0.0, 1.0, everyN = 2, holdPercent = 50.0)
        pulse.apply(d, fx, "effects_adjust_intensity")
        val pk = KeyframeEditor.keys(d, fx, "effects_adjust_intensity")
        // used beats 0 and 1.0 s; gaps 1.0 s each -> back to A at +0.5 s
        assertEquals(listOf(0L, 500_000L, 1_000_000L, 1_500_000L), pk.map { it.offset })
        assertEquals(listOf(1.0, 0.0, 1.0, 0.0), pk.map { it.value })

        val round = BeatPreset.fromJson(alt.toJson())
        assertEquals(alt, round)
        try { alt.copy(everyN = 0).apply(d, fx, p); fail() } catch (e: DraftException) { }
    }
}

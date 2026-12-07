package id.nexasafe.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import java.io.File

/** Behaviour that depends on where newer CapCut drafts keep things. */
class SchemaTest {

    private fun masterWithMaterialBinding() = Draft.parse(
        """
        {"tracks":[
           {"id":"tm","type":"video","segments":[{"id":"clip-A","material_id":"v","extra_material_refs":[],
             "target_timerange":{"start":0,"duration":4000000}}]},
           {"id":"ta","type":"audio","segments":[{"id":"a","material_id":"am","extra_material_refs":["b"],
             "target_timerange":{"start":0,"duration":4000000},"source_timerange":{"start":0,"duration":4000000}}]},
           {"id":"tf","type":"effect","segments":[{"id":"fx","material_id":"vfx","extra_material_refs":[],
             "keyframe_refs":["k1"],
             "target_timerange":{"start":1000000,"duration":1000000},"source_timerange":null}]}],
         "keyframe_graph_list":[{"id":"64c50f49cf8f49f4a427d91f8345ac2a","resource_name":"Garis lurus"}],
         "materials":{
           "videos":[{"id":"v","type":"video","duration":4000000}],
           "audios":[{"id":"am","duration":4000000}],
           "beats":[{"id":"b","user_beats":[1000000,2000000]}],
           "video_effects":[{"id":"vfx","name":"Shake","bind_segment_id":"clip-A","apply_target_type":1,
             "common_keyframes":[{"id":"g","keyframe_list":[
                {"id":"k1","time_offset":1000000,"curveType":"64c50f49cf8f49f4a427d91f8345ac2a"}]}]}]}}
        """.trimIndent()
    )

    @Test fun bindingOnMaterialIsFollowedAndGraphsCopied() {
        val master = masterWithMaterialBinding()
        assertEquals("clip-A", master.binding(master.findSegment("fx")!!.segment))

        val bundle = EffectBundle.copy(master, "clip-A", EffectBundle.Selection.BOUND)
        val target = Fixtures.target()
        bundle.paste(target, "main2-2", EffectBundle.PasteMode.STRETCH)

        val pasted = target.segmentsOfType(Draft.TYPE_EFFECT).single()
        val mat = target.findMaterial(pasted.materialId!!)!!.material
        assertEquals("main2-2", mat.str("bind_segment_id"))
        assertNotNull("graph copied", target.findGraph("64c50f49cf8f49f4a427d91f8345ac2a"))

        // stretch 4 s -> 7 s: material keyframe at 1 s of a 1 s effect becomes 1.75 s of 1.75 s
        val kf = mat.arr("common_keyframes")!!.objects()[0].arr("keyframe_list")!!.objects()[0]
        assertEquals(1_750_000L, kf.long("time_offset"))
        assertEquals(kf.str("id"), pasted.segment.arr("keyframe_refs")!![0].asString)
    }

    @Test fun beatSyncRebindsMaterialBinding() {
        val master = masterWithMaterialBinding()
        val target = Fixtures.target()
        BeatSync.run(master, target, BeatSync.Options(copyOverlays = false))
        val fx = target.segmentsOfType(Draft.TYPE_EFFECT).single()
        assertEquals(2_000_000L, fx.start)
        assertEquals("main2-1", target.binding(fx.segment))
    }

    /**
     * Smoke test on real CapCut-format JSON shipped inside the analysed APK
     * (not copied into this project). Skipped when the file is not there.
     */
    @Test fun realTemplateFromAnalysedApk() {
        val f = File("../../res/assets/assets_wave_templates/kotak_1.json")
        assumeTrue(f.exists())
        val text = f.readText()
        val d = Draft.parse(text)
        assertEquals(text.length, d.toJson().length)
        assertEquals(listOf(0L, 1_035_802L, 2_974_559L), d.userBeats())

        val target = Fixtures.target()
        val r = BeatSync.run(d, target)
        assertEquals(d.segmentsOfType(Draft.TYPE_EFFECT).size, r.effectSegments)
        val ids = target.segments().map { it.id }
        assertEquals("segment ids unique", ids.size, ids.toSet().size)
        assertTrue(target.segmentsOfType(Draft.TYPE_EFFECT).all { target.findMaterial(it.materialId!!) != null })
    }
}

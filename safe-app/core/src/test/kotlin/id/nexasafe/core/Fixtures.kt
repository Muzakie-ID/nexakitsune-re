package id.nexasafe.core

/** Small hand-written drafts in the CapCut schema. Times in microseconds. */
object Fixtures {

    private fun audio(beatsId: String, start: Long = 0, srcStart: Long = 0, dur: Long = 10_000_000) = """
        {"id":"aud-seg","material_id":"aud-mat","extra_material_refs":["$beatsId"],
         "speed":1.0,
         "target_timerange":{"start":$start,"duration":$dur},
         "source_timerange":{"start":$srcStart,"duration":$dur}}
    """

    fun master() = Draft.parse(
        """
        {"id":"MASTER","duration":10000000,
         "canvas_config":{"width":1080,"height":1920},
         "tracks":[
           {"id":"t-main","type":"video","attribute":0,"flag":0,"segments":[
             {"id":"main-1","material_id":"vid-1","extra_material_refs":[],
              "target_timerange":{"start":0,"duration":10000000},
              "source_timerange":{"start":0,"duration":10000000}}]},
           {"id":"t-ovl","type":"video","attribute":0,"flag":0,"segments":[
             {"id":"ovl-1","material_id":"photo-1","extra_material_refs":["spd-1"],
              "speed":1.0,
              "target_timerange":{"start":1000000,"duration":1000000},
              "source_timerange":{"start":0,"duration":1000000}}]},
           {"id":"t-aud","type":"audio","segments":[${audio("beats-m")}]},
           {"id":"t-fx","type":"effect","attribute":0,"flag":0,"is_default_name":true,"segments":[
             {"id":"fx-1","material_id":"vfx-1","extra_material_refs":[],
              "target_timerange":{"start":1000000,"duration":1000000},
              "common_keyframes":[{"id":"kg-1","property_type":"KFTypeAlpha","keyframe_list":[
                 {"id":"kf-1","time_offset":0,"values":[0.0]},
                 {"id":"kf-2","time_offset":1000000,"values":[1.0]}]}]},
             {"id":"fx-2","material_id":"vfx-2","extra_material_refs":[],"bind_segment_id":"main-1",
              "target_timerange":{"start":2000000,"duration":500000}}]}
         ],
         "materials":{
           "videos":[
             {"id":"vid-1","type":"video","path":"/sdcard/a.mp4","width":1080,"height":1920,"duration":10000000,
              "crop":{"upper_left_x":0.1},"crop_ratio":"9:16","crop_scale":1.5},
             {"id":"photo-1","type":"photo","path":"/sdcard/p.png","width":500,"height":500,"duration":10800000000}],
           "audios":[{"id":"aud-mat","type":"extract_music","duration":10000000}],
           "beats":[{"id":"beats-m","type":"beats","user_beats":[1000000,2000000,3000000]}],
           "speeds":[{"id":"spd-1","type":"speed","speed":1.0}],
           "video_effects":[
             {"id":"vfx-1","type":"video_effect","name":"Shake","effect_id":"111"},
             {"id":"vfx-2","type":"video_effect","name":"Blur","effect_id":"222"}]
         }}
        """.trimIndent()
    )

    /** Same structure, other song: beats twice as far apart. */
    fun target(beats: String = "[2000000,4000000,6000000,8000000]") = Draft.parse(
        """
        {"id":"TARGET","duration":12000000,
         "tracks":[
           {"id":"t2-main","type":"video","segments":[
             {"id":"main2-1","material_id":"vid-9","extra_material_refs":[],
              "target_timerange":{"start":0,"duration":5000000},
              "source_timerange":{"start":0,"duration":5000000}},
             {"id":"main2-2","material_id":"vid-9","extra_material_refs":[],
              "target_timerange":{"start":5000000,"duration":7000000},
              "source_timerange":{"start":0,"duration":7000000}}]},
           {"id":"t2-aud","type":"audio","segments":[${audio("beats-t", dur = 12_000_000)}]}
         ],
         "materials":{
           "videos":[{"id":"vid-9","type":"video","path":"/sdcard/b.mp4","width":720,"height":1280,"duration":12000000}],
           "audios":[{"id":"aud-mat","type":"extract_music","duration":12000000}],
           "beats":[{"id":"beats-t","type":"beats","user_beats":$beats}]
         }}
        """.trimIndent()
    )
}

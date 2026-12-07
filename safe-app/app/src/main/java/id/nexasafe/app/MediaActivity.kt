package id.nexasafe.app

import android.app.AlertDialog
import android.content.Intent
import android.graphics.BitmapFactory
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.Bundle
import android.provider.DocumentsContract
import android.provider.OpenableColumns
import android.widget.EditText
import android.widget.Spinner
import id.nexasafe.core.MediaReplace

class MediaActivity : BaseActivity() {

    private class MediaChoice(val item: MediaReplace.MediaItem) {
        override fun toString() =
            "${item.type} • ${item.fileName.ifEmpty { "(tanpa path)" }} • dipakai ${item.usedBySegments}×"
    }

    private var drafts: List<DraftEntry> = emptyList()
    private lateinit var draftSpinner: Spinner
    private lateinit var mediaSpinner: Spinner
    private var resetMini = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Ganti media"
        text(
            "Mengganti file video/foto yang dipakai draft. Crop di-reset, ukuran diperbarui, dan " +
                "segmen dipendekkan bila video baru lebih pendek. File media tidak disalin atau diubah; " +
                "draft hanya diarahkan ke path file baru."
        )
        heading("Draft")
        draftSpinner = spinner<DraftEntry>()
        heading("Media di draft")
        mediaSpinner = spinner<MediaChoice>()
        val mini = check("Paksa CapCut memuat ulang draft (pindahkan mini_draft.json ke backup)", true)
        button("Pilih file pengganti…") {
            resetMini = mini.isChecked
            if (mediaSpinner.selected<MediaChoice>() == null) return@button info("Belum lengkap", "Pilih media yang akan diganti.")
            val pick = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
                putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "video/*"))
            }
            startActivityForResult(pick, REQ_MEDIA)
        }

        draftSpinner.onSelect { pos -> loadMedia(pos) }
        background({ store.listDrafts() }) { list ->
            drafts = list
            draftSpinner.setItems(list)
        }
    }

    private fun loadMedia(pos: Int) {
        val entry = drafts.getOrNull(pos) ?: return
        background({ MediaReplace.list(store.read(entry)).map(::MediaChoice) }) { mediaSpinner.setItems(it) }
    }

    @Deprecated("Platform Activity API; fine for a single picker.")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        val uri = data?.data ?: return
        if (requestCode != REQ_MEDIA || resultCode != RESULT_OK) return
        val entry = draftSpinner.selected<DraftEntry>() ?: return
        val choice = mediaSpinner.selected<MediaChoice>() ?: return

        background({ probe(uri) }) { probed ->
            val field = EditText(this).apply { setText(probed.path) }
            AlertDialog.Builder(this)
                .setTitle("Path untuk CapCut")
                .setMessage(
                    "CapCut membuka media lewat path file. Periksa path di bawah " +
                        "(${probed.width}×${probed.height}, ${if (probed.isPhoto) "foto" else "video"})."
                )
                .setView(field)
                .setPositiveButton("Lanjut") { _, _ ->
                    apply(entry, choice, probed.copy(path = field.text.toString().trim()))
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    private fun apply(entry: DraftEntry, choice: MediaChoice, media: MediaReplace.NewMedia) {
        background({
            val draft = store.read(entry)
            draft to MediaReplace.replace(draft, choice.item.id, media)
        }) { (draft, warnings) ->
            confirm("Simpan ke ${entry.name}?", "${choice.item.fileName} → ${media.path}" + warningsText(warnings)) {
                background({ store.write(entry, draft, resetMini) }) { backup ->
                    info("Selesai", "Draft disimpan. Backup: $backup")
                    loadMedia(drafts.indexOf(entry))
                }
            }
        }
    }

    /** Reads size, kind and length of the picked file and guesses its file path. */
    private fun probe(uri: Uri): MediaReplace.NewMedia {
        val mime = contentResolver.getType(uri) ?: ""
        val isPhoto = mime.startsWith("image/")
        var w = 0
        var h = 0
        var durUs: Long? = null
        if (isPhoto) {
            val o = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, o) }
            w = o.outWidth; h = o.outHeight
        } else {
            val r = MediaMetadataRetriever()
            try {
                r.setDataSource(this, uri)
                w = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)?.toIntOrNull() ?: 0
                h = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)?.toIntOrNull() ?: 0
                val rot = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION)?.toIntOrNull() ?: 0
                if (rot == 90 || rot == 270) { val t = w; w = h; h = t }
                durUs = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull()?.times(1000)
            } finally {
                r.release()
            }
        }
        return MediaReplace.NewMedia(guessPath(uri), isPhoto, w, h, durUs)
    }

    /**
     * Files picked from the "internal storage" root carry their path in the
     * document id ("primary:DCIM/x.jpg"). For other providers only the file
     * name is known, so the user is asked to complete the path.
     */
    private fun guessPath(uri: Uri): String {
        if (DocumentsContract.isDocumentUri(this, uri) && uri.authority == "com.android.externalstorage.documents") {
            val id = DocumentsContract.getDocumentId(uri)
            val volume = id.substringBefore(':')
            val rel = id.substringAfter(':', "")
            return if (volume == "primary") "/storage/emulated/0/$rel" else "/storage/$volume/$rel"
        }
        val name = contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
            if (it.moveToFirst()) it.getString(0) else null
        } ?: "file"
        return "/storage/emulated/0/DCIM/Camera/$name"
    }

    companion object {
        private const val REQ_MEDIA = 2
    }
}

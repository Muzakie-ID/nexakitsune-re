package id.nexasafe.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import id.nexasafe.core.DraftException
import id.nexasafe.core.RootCommands

/** Settings plus the active [DraftSource]; every screen goes through this. */
class DraftStore(private val context: Context) : DraftSource {

    enum class Mode { ROOT, FOLDER }

    private val prefs = context.getSharedPreferences("nexa_safe", Context.MODE_PRIVATE)
    val backups = BackupStore(context)

    var mode: Mode
        get() = runCatching { Mode.valueOf(prefs.getString(KEY_MODE, null) ?: "") }.getOrDefault(Mode.ROOT)
        set(v) = prefs.edit().putString(KEY_MODE, v.name).apply()

    var capcutPackage: String
        get() = prefs.getString(KEY_PKG, null) ?: RootCommands.DEFAULT_PACKAGE
        set(v) {
            RootCommands(v) // validates
            prefs.edit().putString(KEY_PKG, v).apply()
        }

    var stopCapcut: Boolean
        get() = prefs.getBoolean(KEY_STOP, true)
        set(v) = prefs.edit().putBoolean(KEY_STOP, v).apply()

    val treeUri: Uri? get() = prefs.getString(KEY_TREE, null)?.let(Uri::parse)

    fun setTree(uri: Uri) {
        val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
        context.contentResolver.takePersistableUriPermission(uri, flags)
        treeUri?.takeIf { it != uri }?.let { old ->
            runCatching { context.contentResolver.releasePersistableUriPermission(old, flags) }
        }
        prefs.edit().putString(KEY_TREE, uri.toString()).apply()
    }

    fun isConfigured() = mode == Mode.ROOT || treeUri != null

    private fun active(): DraftSource = when (mode) {
        Mode.ROOT -> RootSource(RootCommands(capcutPackage), backups, stopCapcut)
        Mode.FOLDER -> SafSource(context, treeUri ?: throw DraftException("Pilih folder draft dulu di layar utama."), backups)
    }

    override val label: String get() = runCatching { active().label }.getOrDefault("(belum diatur)")
    override fun listDrafts() = active().listDrafts()
    override fun readBytes(entry: DraftEntry) = active().readBytes(entry)
    override fun writeBytes(entry: DraftEntry, bytes: ByteArray, resetMiniDraft: Boolean) =
        active().writeBytes(entry, bytes, resetMiniDraft)
    override fun scanBroken() = active().scanBroken()
    override fun moveToTrash(name: String) = active().moveToTrash(name)

    companion object {
        private const val KEY_TREE = "tree_uri"
        private const val KEY_MODE = "mode"
        private const val KEY_PKG = "capcut_package"
        private const val KEY_STOP = "stop_capcut"
    }
}

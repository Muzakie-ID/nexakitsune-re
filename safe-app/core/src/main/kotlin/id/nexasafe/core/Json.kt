package id.nexasafe.core

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.google.gson.JsonPrimitive

/**
 * Thin helpers over Gson's mutable tree.
 *
 * Gson keeps key order and keeps the original text of numbers it does not
 * touch, so a draft that goes through parse -> edit -> write only changes in
 * the fields we edit.
 */
internal object Json {
    private val compact: Gson = GsonBuilder().disableHtmlEscaping().serializeNulls().create()
    private val pretty: Gson = GsonBuilder().disableHtmlEscaping().serializeNulls().setPrettyPrinting().create()

    fun parseObject(text: String): JsonObject {
        val el = try {
            JsonParser.parseString(text)
        } catch (e: Exception) {
            throw DraftException("File bukan JSON yang valid: ${e.message}")
        }
        if (!el.isJsonObject) throw DraftException("Isi JSON bukan objek.")
        return el.asJsonObject
    }

    fun write(el: JsonElement, prettyPrint: Boolean = false): String =
        (if (prettyPrint) pretty else compact).toJson(el)
}

internal fun JsonObject.obj(key: String): JsonObject? =
    get(key)?.takeIf { it.isJsonObject }?.asJsonObject

internal fun JsonObject.arr(key: String): JsonArray? =
    get(key)?.takeIf { it.isJsonArray }?.asJsonArray

internal fun JsonObject.str(key: String): String? =
    get(key)?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isString }?.asString

internal fun JsonObject.long(key: String): Long? {
    val p = get(key)?.takeIf { it.isJsonPrimitive }?.asJsonPrimitive ?: return null
    return when {
        p.isNumber -> p.asNumber.toDouble().let { if (it.isFinite()) Math.round(it) else null }
        p.isString -> p.asString.toLongOrNull()
        else -> null
    }
}

internal fun JsonObject.double(key: String): Double? {
    val p = get(key)?.takeIf { it.isJsonPrimitive }?.asJsonPrimitive ?: return null
    return if (p.isNumber) p.asDouble else p.asString.toDoubleOrNull()
}

internal fun JsonObject.getOrCreateArray(key: String): JsonArray =
    arr(key) ?: JsonArray().also { add(key, it) }

internal fun JsonArray.objects(): List<JsonObject> =
    mapNotNull { if (it.isJsonObject) it.asJsonObject else null }

internal fun longPrim(v: Long) = JsonPrimitive(v)

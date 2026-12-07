package id.nexasafe.core

import org.w3c.dom.Element
import java.io.ByteArrayInputStream
import java.util.zip.ZipInputStream
import javax.xml.XMLConstants
import javax.xml.parsers.DocumentBuilderFactory

/**
 * Offline reader for Alight Motion projects: a project XML or a shared
 * package (zip holding the XML). Nothing is downloaded and nothing from the
 * zip is written to disk; only XML entries are read, within size limits.
 *
 * The XML format is not documented. What is read here (scene size and
 * bookmarks, layers with start/end times, transform tracks with keyframes,
 * effects with their id) follows the element and attribute names the
 * analysed app's importer uses (scene, exportWidth, shape, embedScene,
 * bookmark t=, effect id=, property name=, cubicBezier, linear). The parser
 * is tolerant: unknown elements are ignored.
 */
object AlightMotion {

    data class Keyframe(val t: Double, val value: DoubleArray, val easing: Bezier?)

    /** A static value or keyframes. Keyframe t is in ms from the layer start. */
    class Track(val static: DoubleArray?, val keys: List<Keyframe>) {
        val animated get() = keys.size >= 2
    }

    data class Effect(val id: String, val properties: Map<String, String>) {
        val shortId get() = id.removePrefix("com.alightcreative.effects.")
    }

    class Layer(
        val id: String,
        val label: String,
        val kind: String,
        val startMs: Long,
        val endMs: Long,
        val tracks: Map<String, Track>,
        val effects: List<Effect>,
    ) {
        override fun toString() = "$label ($kind, ${startMs}–${endMs} ms)"
    }

    class Scene(
        val title: String,
        val width: Double,
        val height: Double,
        val totalMs: Long,
        val bookmarksMs: List<Long>,
        val layers: List<Layer>,
    )

    private const val MAX_ZIP_ENTRIES = 5_000
    private const val MAX_XML_BYTES = 20L * 1024 * 1024

    val TRANSFORM_TRACKS = listOf("location", "scale", "rotation", "opacity")

    /** Reads a project from file bytes (XML, gzip-compressed XML or zip). */
    fun load(bytes: ByteArray): Scene {
        val xml = if (bytes.size > 2 && bytes[0] == 'P'.code.toByte() && bytes[1] == 'K'.code.toByte()) {
            xmlFromZip(bytes)
        } else if (bytes.size > 2 && bytes[0] == 0x1f.toByte() && bytes[1] == 0x8b.toByte()) {
            java.util.zip.GZIPInputStream(ByteArrayInputStream(bytes)).use { gz ->
                val out = java.io.ByteArrayOutputStream()
                val buf = ByteArray(64 * 1024)
                while (true) {
                    val n = gz.read(buf); if (n < 0) break
                    out.write(buf, 0, n)
                    if (out.size() > MAX_XML_BYTES) throw DraftException("File XML terlalu besar.")
                }
                out.toByteArray().toString(Charsets.UTF_8)
            }
        } else {
            if (bytes.size > MAX_XML_BYTES) throw DraftException("File XML terlalu besar.")
            bytes.toString(Charsets.UTF_8)
        }
        return parse(xml)
    }

    private fun xmlFromZip(bytes: ByteArray): String {
        var count = 0
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val e = zip.nextEntry ?: break
                if (++count > MAX_ZIP_ENTRIES) throw DraftException("Zip berisi terlalu banyak file.")
                if (e.isDirectory || !e.name.lowercase().endsWith(".xml")) continue
                val data = readLimited(zip)
                val text = data.toString(Charsets.UTF_8)
                if (text.contains("<scene")) return text
            }
        }
        throw DraftException("Tidak ada XML proyek Alight Motion di dalam zip.")
    }

    private fun readLimited(zip: ZipInputStream): ByteArray {
        val out = java.io.ByteArrayOutputStream()
        val buf = ByteArray(64 * 1024)
        while (true) {
            val n = zip.read(buf)
            if (n < 0) break
            out.write(buf, 0, n)
            if (out.size() > MAX_XML_BYTES) throw DraftException("XML di dalam zip terlalu besar.")
        }
        return out.toByteArray()
    }

    fun parse(xmlText: String): Scene {
        val xml = xmlText.removePrefix("﻿")
        // No DTDs at all: rules out entity expansion and external entities
        // on every parser, including Android's, which ignores some features.
        if (xml.contains("<!DOCTYPE", ignoreCase = true) || xml.contains("<!ENTITY", ignoreCase = true)) {
            throw DraftException("XML berisi DOCTYPE/ENTITY dan ditolak demi keamanan.")
        }
        val f = DocumentBuilderFactory.newInstance()
        for ((feature, on) in listOf(
            "http://apache.org/xml/features/disallow-doctype-decl" to true,
            "http://xml.org/sax/features/external-general-entities" to false,
            "http://xml.org/sax/features/external-parameter-entities" to false,
            XMLConstants.FEATURE_SECURE_PROCESSING to true,
        )) runCatching { f.setFeature(feature, on) }
        runCatching { f.isXIncludeAware = false }
        f.isExpandEntityReferences = false
        f.isNamespaceAware = false

        val doc = try {
            f.newDocumentBuilder().parse(ByteArrayInputStream(xml.toByteArray(Charsets.UTF_8)))
        } catch (e: Exception) {
            throw DraftException("XML Alight Motion tidak bisa dibaca: ${e.message}")
        }
        val root = doc.documentElement
        val scene = if (root.tagName == "scene") root else
            root.getElementsByTagName("scene").item(0) as? Element
                ?: throw DraftException("Tidak ada elemen <scene> di XML.")

        val width = num(scene, "exportWidth") ?: num(scene, "width") ?: 1080.0
        val height = num(scene, "exportHeight") ?: num(scene, "height") ?: 1920.0
        val bookmarks = scene.getElementsByTagName("bookmark").let { nl ->
            (0 until nl.length).mapNotNull { (nl.item(it) as Element).getAttribute("t").toDoubleOrNull()?.toLong() }
        }.sorted().distinct()

        val layers = mutableListOf<Layer>()
        collectLayers(scene, 0L, layers)
        val total = num(scene, "totalTime")?.toLong() ?: layers.maxOfOrNull { it.endMs } ?: 0L
        return Scene(scene.getAttribute("title").ifEmpty { "Proyek AM" }, width, height, total, bookmarks, layers)
    }

    /** Direct layer children; an embedScene's layers are flattened with its start offset. */
    private fun collectLayers(parent: Element, offsetMs: Long, out: MutableList<Layer>) {
        for (child in children(parent)) {
            when (child.tagName) {
                "embedScene" -> {
                    val start = num(child, "startTime")?.toLong() ?: 0L
                    out += layer(child, offsetMs)
                    val inner = children(child).firstOrNull { it.tagName == "scene" } ?: child
                    collectLayers(inner, offsetMs + start, out)
                }
                "transform", "effect", "bookmark", "property" -> Unit
                else -> if (child.hasAttribute("startTime") || child.hasAttribute("endTime")) out += layer(child, offsetMs)
            }
        }
    }

    private fun layer(e: Element, offsetMs: Long): Layer {
        val start = offsetMs + (num(e, "startTime")?.toLong() ?: 0L)
        val end = offsetMs + (num(e, "endTime")?.toLong() ?: start)
        val tracks = HashMap<String, Track>()
        children(e).firstOrNull { it.tagName == "transform" }?.let { t ->
            for (tr in children(t)) {
                if (tr.tagName in TRANSFORM_TRACKS) tracks[tr.tagName] = track(tr, end - start)
            }
        }
        val effects = children(e).filter { it.tagName == "effect" }.mapNotNull { ef ->
            val id = ef.getAttribute("id").ifEmpty { return@mapNotNull null }
            Effect(id, children(ef).filter { it.tagName == "property" }
                .associate { it.getAttribute("name") to it.getAttribute("value") })
        }
        return Layer(
            e.getAttribute("id"), e.getAttribute("label").ifEmpty { e.tagName }, e.tagName, start, end, tracks, effects,
        )
    }

    private fun track(e: Element, durationMs: Long): Track {
        val kfs = children(e).filter { it.tagName == "kf" || it.tagName == "keyframe" }
        if (kfs.isEmpty()) return Track(vec(e.getAttribute("value")), emptyList())
        val raw = kfs.mapNotNull { k ->
            val t = k.getAttribute("t").toDoubleOrNull() ?: return@mapNotNull null
            val v = vec(k.getAttribute("v").ifEmpty { k.getAttribute("value") }) ?: return@mapNotNull null
            Triple(t, v, easing(k.getAttribute("e").ifEmpty { k.getAttribute("easing") }))
        }
        // Keyframe times are either a 0..1 share of the layer or milliseconds.
        val fractional = raw.all { it.first in 0.0..1.0 } && durationMs > 1
        return Track(null, raw.map { (t, v, ez) -> Keyframe(if (fractional) t * durationMs else t, v, ez) }.sortedBy { it.t })
    }

    /** "cubicBezier 0.42 0 0.58 1" or "cubicBezier(…)"; "linear" and unknown give null; "hold" steps. */
    fun easing(s: String): Bezier? {
        val l = s.trim().lowercase()
        if (l.startsWith("hold")) return Bezier(1.0, 0.0, 1.0, 0.0)
        if (!l.startsWith("cubicbezier")) return null
        val n = Regex("-?\\d+(\\.\\d+)?").findAll(l).map { it.value.toDouble() }.toList()
        if (n.size < 4) return null
        return Bezier(n[0].coerceIn(0.0, 1.0), n[1], n[2].coerceIn(0.0, 1.0), n[3])
    }

    private fun vec(s: String): DoubleArray? {
        if (s.isBlank()) return null
        val parts = s.split(',', ' ').filter { it.isNotBlank() }.map { it.toDoubleOrNull() ?: return null }
        return parts.toDoubleArray().takeIf { it.isNotEmpty() }
    }

    private fun num(e: Element, attr: String) = e.getAttribute(attr).toDoubleOrNull()

    private fun children(e: Element): List<Element> =
        (0 until e.childNodes.length).mapNotNull { e.childNodes.item(it) as? Element }
}

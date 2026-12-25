package com.example.data.encyclopedia

import android.content.Context
import coil.request.ImageRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.zip.GZIPInputStream

data class EncyclopediaSection(
    val heading: String,
    val body: String
)

data class KnownSacredArtwork(
    val id: String,
    val title: String,
    val artistAndDate: String,
    val description: String,
    val imageUrl: String,
    val sourcePageUrl: String
)

data class FullEncyclopediaArticle(
    val title: String,
    val leadSummary: String,
    val sections: List<EncyclopediaSection>,
    val primaryImageUrl: String?,
    val wikipediaUrl: String,
    val isFromOfflineCache: Boolean,
    val isFullLiveArticle: Boolean
)

/**
 * Provides full, Wikipedia-grade historical articles & known artwork/portraits for every
 * Saint, Martyr, Apparition, Bible Story, and Kids Story in Sacred Light:
 * 1. Instant 100% offline verified artwork URLs (495+ saints & apparitions) and offline
 *    encyclopedic introductions (524+ EN / 269+ ES) bundled inside `assets/encyclopedia/`.
 * 2. Live full multi-section Wikipedia article retrieval (`prop=extracts|pageimages&explaintext=1`)
 *    saved automatically to persistent device cache (`filesDir/encyclopedia_cache/`) so once loaded,
 *    every full multi-thousand-word historical article remains readable 100% offline forever.
 * 3. Real known artwork & portrait discovery via Wikimedia Commons Search API (paintings, icons,
 *    statues, stained glass, and archival portraits) with Wikimedia-compliant User-Agent headers.
 */
object SacredEncyclopediaService {

    const val WIKI_USER_AGENT = "SacredLightAndroidApp/13.0 (contact: chovetito12@gmail.com)"
    private const val TIMEOUT_MS = 12_000

    @Volatile
    private var verifiedMediaMap: Map<String, String>? = null

    @Volatile
    private var offlineExtractsEn: Map<String, String>? = null

    @Volatile
    private var offlineExtractsEs: Map<String, String>? = null

    private val memoryArticles = LinkedHashMap<String, FullEncyclopediaArticle>(24, 0.75f, true)
    private val memoryArtworks = LinkedHashMap<String, List<KnownSacredArtwork>>(24, 0.75f, true)
    private val lock = Any()

    /**
     * Builds a Coil ImageRequest supporting both instant offline `file:///android_asset/...`
     * bundled artworks and remote Wikimedia Commons HTTPS URLs with compliant User-Agent headers.
     */
    fun buildWikimediaImageRequest(context: Context, imageUrl: String): ImageRequest {
        return com.example.data.offline.OfflineBundledArtResolver.buildSacredImageRequest(context, imageUrl)
    }

    /**
     * Returns the real historical painting/portrait URI for a saint or apparition ID —
     * preferring the 491+ bundled 100% offline JPEGs in `assets/offline_art/saints/` first,
     * falling back to verified remote Wikimedia URLs when online.
     */
    fun verifiedArtworkUrl(context: Context, entryId: String): String? {
        com.example.data.offline.OfflineBundledArtResolver.saintAssetUri(context, entryId)?.let { return it }
        val map = ensureVerifiedMediaLoaded(context)
        return map[entryId]
    }

    /**
     * Returns the bundled 100% offline encyclopedia lead biography for a saint or apparition ID.
     */
    fun offlineExtract(context: Context, entryId: String, isEs: Boolean): String? {
        return if (isEs) {
            ensureExtractsEsLoaded(context)[entryId] ?: ensureExtractsEnLoaded(context)[entryId]
        } else {
            ensureExtractsEnLoaded(context)[entryId]
        }
    }

    fun verifiedArtworkCount(context: Context): Int = ensureVerifiedMediaLoaded(context).size

    fun offlineExtractCount(context: Context): Int = ensureExtractsEnLoaded(context).size

    private fun ensureVerifiedMediaLoaded(context: Context): Map<String, String> {
        verifiedMediaMap?.let { return it }
        return synchronized(lock) {
            verifiedMediaMap?.let { return@synchronized it }
            val parsed = runCatching {
                val jsonText = context.assets.open("encyclopedia/verified_saint_media.json").use {
                    BufferedReader(InputStreamReader(it, Charsets.UTF_8)).readText()
                }
                val obj = JSONObject(jsonText)
                val out = HashMap<String, String>(obj.length())
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    val v = obj.optString(k, "")
                    if (v.startsWith("https://")) out[k] = v
                }
                out
            }.getOrDefault(emptyMap())
            verifiedMediaMap = parsed
            parsed
        }
    }

    private fun ensureExtractsEnLoaded(context: Context): Map<String, String> {
        offlineExtractsEn?.let { return it }
        return synchronized(lock) {
            offlineExtractsEn?.let { return@synchronized it }
            val parsed = loadGzipMapAsset(context, "encyclopedia/offline_encyclopedia_extracts.json.gz")
            offlineExtractsEn = parsed
            parsed
        }
    }

    private fun ensureExtractsEsLoaded(context: Context): Map<String, String> {
        offlineExtractsEs?.let { return it }
        return synchronized(lock) {
            offlineExtractsEs?.let { return@synchronized it }
            val parsed = loadGzipMapAsset(context, "encyclopedia/offline_encyclopedia_extracts_es.json.gz")
            offlineExtractsEs = parsed
            parsed
        }
    }

    private fun loadGzipMapAsset(context: Context, assetPath: String): Map<String, String> {
        return runCatching {
            val jsonText = context.assets.open(assetPath).use { raw ->
                GZIPInputStream(raw).use { gz ->
                    BufferedReader(InputStreamReader(gz, Charsets.UTF_8)).readText()
                }
            }
            val obj = JSONObject(jsonText)
            val out = HashMap<String, String>(obj.length())
            val keys = obj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val v = obj.optString(k, "")
                if (v.isNotBlank()) out[k] = v
            }
            out
        }.getOrDefault(emptyMap())
    }

    /**
     * Loads the complete, multi-section Wikipedia article for any saint, martyr, apparition,
     * or Bible story. Reads instant memory/disk cache first, fetches the full article online
     * if available, caches it permanently on disk, and falls back gracefully to the bundled
     * offline encyclopedia extract when in airplane mode.
     */
    suspend fun loadFullArticle(
        context: Context,
        cacheKey: String,
        wikiSlugEn: String,
        wikiSlugEs: String,
        fallbackTitle: String,
        isEs: Boolean,
        entryIdForOfflineAsset: String? = null,
        forceRefresh: Boolean = false
    ): FullEncyclopediaArticle = withContext(Dispatchers.IO) {
        val langCode = if (isEs) "es" else "en"
        val fullKey = "${cacheKey}_$langCode"

        if (!forceRefresh) {
            synchronized(lock) {
                memoryArticles[fullKey]?.let { return@withContext it }
            }
            readDiskCachedArticle(context, fullKey)?.let { cached ->
                synchronized(lock) { memoryArticles[fullKey] = cached }
                return@withContext cached
            }
        }

        val primarySlug = if (isEs && wikiSlugEs.isNotBlank()) wikiSlugEs else wikiSlugEn
        val fetched = runCatching {
            fetchWikipediaFullArticle(langCode, primarySlug)
        }.getOrNull() ?: if (isEs && wikiSlugEn.isNotBlank()) {
            runCatching { fetchWikipediaFullArticle("en", wikiSlugEn) }.getOrNull()
        } else {
            null
        }

        if (fetched != null) {
            writeDiskCachedArticle(context, fullKey, fetched)
            synchronized(lock) {
                memoryArticles[fullKey] = fetched
                if (memoryArticles.size > 30) {
                    val eldest = memoryArticles.keys.firstOrNull { it != fullKey }
                    if (eldest != null) memoryArticles.remove(eldest)
                }
            }
            return@withContext fetched
        }

        // Graceful 100% offline fallback using bundled verified extracts & artwork
        val offlineText = entryIdForOfflineAsset?.let { offlineExtract(context, it, isEs) }.orEmpty()
        val offlineImg = entryIdForOfflineAsset?.let { verifiedArtworkUrl(context, it) }
        val wikiUrl = "https://$langCode.wikipedia.org/wiki/${primarySlug.replace(" ", "_")}"
        FullEncyclopediaArticle(
            title = fallbackTitle,
            leadSummary = offlineText,
            sections = emptyList(),
            primaryImageUrl = offlineImg,
            wikipediaUrl = wikiUrl,
            isFromOfflineCache = true,
            isFullLiveArticle = false
        )
    }

    /**
     * Fetches real known paintings, icons, statues, and archival portraits for a saint, martyr,
     * apparition, or biblical event from Wikimedia Commons, with persistent disk caching.
     */
    suspend fun loadKnownArtworks(
        context: Context,
        cacheKey: String,
        searchSubjectEn: String,
        primaryImageUrl: String? = null
    ): List<KnownSacredArtwork> = withContext(Dispatchers.IO) {
        val artKey = "art_$cacheKey"
        synchronized(lock) {
            memoryArtworks[artKey]?.let { return@withContext it }
        }
        readDiskCachedArtworks(context, artKey)?.let { cached ->
            if (cached.isNotEmpty()) {
                synchronized(lock) { memoryArtworks[artKey] = cached }
                return@withContext cached
            }
        }

        val collected = mutableListOf<KnownSacredArtwork>()
        if (!primaryImageUrl.isNullOrBlank()) {
            collected.add(
                KnownSacredArtwork(
                    id = "${cacheKey}_primary",
                    title = searchSubjectEn,
                    artistAndDate = "Primary Historical Portrait / Painting",
                    description = "Verified archival artwork or portrait from Wikimedia Commons & Wikipedia.",
                    imageUrl = primaryImageUrl,
                    sourcePageUrl = "https://commons.wikimedia.org/w/index.php?search=${URLEncoder.encode(searchSubjectEn, "UTF-8")}"
                )
            )
        }

        val liveResults = runCatching {
            fetchWikimediaSubjectArtworks(searchSubjectEn, limit = 12)
        }.getOrDefault(emptyList())

        collected.addAll(liveResults)
        val deduped = collected.distinctBy { it.imageUrl }
        if (deduped.size > 1) {
            writeDiskCachedArtworks(context, artKey, deduped)
        }
        synchronized(lock) {
            memoryArtworks[artKey] = deduped
            if (memoryArtworks.size > 30) {
                val eldest = memoryArtworks.keys.firstOrNull { it != artKey }
                if (eldest != null) memoryArtworks.remove(eldest)
            }
        }
        deduped
    }

    private fun fetchWikipediaFullArticle(lang: String, rawSlug: String): FullEncyclopediaArticle? {
        val cleanTitle = rawSlug.substringBefore('#').replace('_', ' ').trim()
        if (cleanTitle.isBlank()) return null

        val encoded = URLEncoder.encode(cleanTitle, "UTF-8")
        val endpoint = "https://$lang.wikipedia.org/w/api.php" +
            "?action=query&format=json&redirects=1" +
            "&prop=extracts|pageimages&explaintext=1&piprop=thumbnail&pithumbsize=500" +
            "&titles=$encoded"

        val root = JSONObject(httpGet(endpoint))
        val pages = root.optJSONObject("query")?.optJSONObject("pages") ?: return null
        val keys = pages.keys()
        if (!keys.hasNext()) return null
        val pageObj = pages.optJSONObject(keys.next()) ?: return null
        if (pageObj.has("missing")) return null

        val resolvedTitle = pageObj.optString("title", cleanTitle)
        val rawExtract = pageObj.optString("extract", "").trim()
        if (rawExtract.length < 80) return null

        val thumbUrl = pageObj.optJSONObject("thumbnail")?.optString("source")
            ?.takeIf { isPhotoOrPaintingUrl(it) }

        val (lead, sections) = parseWikiPlaintextSections(rawExtract)
        val wikiUrl = "https://$lang.wikipedia.org/wiki/${URLEncoder.encode(resolvedTitle.replace(' ', '_'), "UTF-8")}"
        return FullEncyclopediaArticle(
            title = resolvedTitle,
            leadSummary = lead,
            sections = sections,
            primaryImageUrl = thumbUrl,
            wikipediaUrl = wikiUrl,
            isFromOfflineCache = false,
            isFullLiveArticle = true
        )
    }

    /**
     * Parses MediaWiki `explaintext=1` output into a lead overview + clean historical sections
     * (filtering out empty trailing reference/external-link boilerplate sections).
     */
    internal fun parseWikiPlaintextSections(rawText: String): Pair<String, List<EncyclopediaSection>> {
        val headingRegex = Regex("""(?m)^(={2,4})\s*([^=\n]+?)\s*\1\s*$""")
        val matches = headingRegex.findAll(rawText).toList()
        if (matches.isEmpty()) {
            return rawText.trim() to emptyList()
        }

        val lead = rawText.substring(0, matches.first().range.first).trim()
        val skipHeadings = setOf(
            "references", "external links", "see also", "notes", "bibliography",
            "further reading", "sources", "citations", "footnotes",
            "referencias", "enlaces externos", "véase también", "notas", "bibliografía", "fuentes"
        )
        val sections = mutableListOf<EncyclopediaSection>()
        for (i in matches.indices) {
            val heading = matches[i].groupValues[2].trim()
            val bodyStart = matches[i].range.last + 1
            val bodyEnd = if (i + 1 < matches.size) matches[i + 1].range.first else rawText.length
            val body = rawText.substring(bodyStart, bodyEnd).trim()
            if (heading.lowercase() in skipHeadings) continue
            if (body.length < 35) continue
            sections.add(EncyclopediaSection(heading = heading, body = body))
            if (sections.size >= 14) break
        }
        return lead to sections
    }

    private fun fetchWikimediaSubjectArtworks(subject: String, limit: Int): List<KnownSacredArtwork> {
        val cleanSubject = subject.replace("_", " ").trim()
        val query = "$cleanSubject painting OR statue OR icon OR portrait OR fresco"
        val encoded = URLEncoder.encode(query, "UTF-8")
        val endpoint = "https://commons.wikimedia.org/w/api.php" +
            "?action=query&format=json&generator=search" +
            "&gsrnamespace=6&gsrsearch=$encoded&gsrlimit=$limit" +
            "&prop=imageinfo&iiprop=url|extmetadata&iiurlwidth=500"

        val root = JSONObject(httpGet(endpoint))
        val pages = root.optJSONObject("query")?.optJSONObject("pages") ?: return emptyList()
        val results = mutableListOf<KnownSacredArtwork>()
        val keys = pages.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            val p = pages.optJSONObject(key) ?: continue
            val rawTitle = p.optString("title", "")
            val info = p.optJSONArray("imageinfo")?.optJSONObject(0) ?: continue
            val thumb = info.optString("thumburl", "").ifBlank { info.optString("url", "") }
            if (!isPhotoOrPaintingUrl(thumb)) continue
            val descUrl = info.optString("descriptionurl", thumb)
            val meta = info.optJSONObject("extmetadata")
            val artist = stripHtml(meta?.optJSONObject("Artist")?.optString("value").orEmpty()).take(80)
            val date = stripHtml(meta?.optJSONObject("DateTimeOriginal")?.optString("value").orEmpty()).take(40)
            val desc = stripHtml(meta?.optJSONObject("ImageDescription")?.optString("value").orEmpty()).take(220)
            val prettyTitle = rawTitle.removePrefix("File:").substringBeforeLast('.').replace('_', ' ').trim()
            val byline = listOf(artist, date).filter { it.isNotBlank() }.joinToString(" • ")
                .ifBlank { "Wikimedia Commons Historic Collection" }

            results.add(
                KnownSacredArtwork(
                    id = "art_${key}_${prettyTitle.hashCode()}",
                    title = prettyTitle.ifBlank { cleanSubject },
                    artistAndDate = byline,
                    description = desc.ifBlank { "Known historical sacred artwork depicting $cleanSubject." },
                    imageUrl = thumb,
                    sourcePageUrl = descUrl
                )
            )
        }
        return results
    }

    private fun cacheDir(context: Context): File {
        val dir = File(context.filesDir, "encyclopedia_cache")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    private fun safeFileName(key: String): String =
        key.replace(Regex("[^a-zA-Z0-9_-]"), "_").take(80) + ".json"

    private fun readDiskCachedArticle(context: Context, key: String): FullEncyclopediaArticle? {
        return runCatching {
            val file = File(cacheDir(context), safeFileName(key))
            if (!file.exists()) return null
            val obj = JSONObject(file.readText(Charsets.UTF_8))
            val secArr = obj.optJSONArray("sections") ?: JSONArray()
            val sections = mutableListOf<EncyclopediaSection>()
            for (i in 0 until secArr.length()) {
                val s = secArr.optJSONObject(i) ?: continue
                sections.add(EncyclopediaSection(s.optString("h"), s.optString("b")))
            }
            FullEncyclopediaArticle(
                title = obj.optString("title"),
                leadSummary = obj.optString("lead"),
                sections = sections,
                primaryImageUrl = obj.optString("img", "").takeIf { it.isNotBlank() },
                wikipediaUrl = obj.optString("url"),
                isFromOfflineCache = true,
                isFullLiveArticle = obj.optBoolean("full", true)
            )
        }.getOrNull()
    }

    private fun writeDiskCachedArticle(context: Context, key: String, article: FullEncyclopediaArticle) {
        runCatching {
            val secArr = JSONArray()
            article.sections.forEach { s ->
                secArr.put(JSONObject().put("h", s.heading).put("b", s.body))
            }
            val obj = JSONObject()
                .put("title", article.title)
                .put("lead", article.leadSummary)
                .put("sections", secArr)
                .put("img", article.primaryImageUrl.orEmpty())
                .put("url", article.wikipediaUrl)
                .put("full", article.isFullLiveArticle)
            File(cacheDir(context), safeFileName(key)).writeText(obj.toString(), Charsets.UTF_8)
        }
    }

    private fun readDiskCachedArtworks(context: Context, key: String): List<KnownSacredArtwork>? {
        return runCatching {
            val file = File(cacheDir(context), safeFileName(key))
            if (!file.exists()) return null
            val arr = JSONArray(file.readText(Charsets.UTF_8))
            val list = mutableListOf<KnownSacredArtwork>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                list.add(
                    KnownSacredArtwork(
                        id = o.optString("id"),
                        title = o.optString("t"),
                        artistAndDate = o.optString("a"),
                        description = o.optString("d"),
                        imageUrl = o.optString("u"),
                        sourcePageUrl = o.optString("s")
                    )
                )
            }
            list
        }.getOrNull()
    }

    private fun writeDiskCachedArtworks(context: Context, key: String, list: List<KnownSacredArtwork>) {
        runCatching {
            val arr = JSONArray()
            list.forEach { art ->
                arr.put(
                    JSONObject()
                        .put("id", art.id)
                        .put("t", art.title)
                        .put("a", art.artistAndDate)
                        .put("d", art.description)
                        .put("u", art.imageUrl)
                        .put("s", art.sourcePageUrl)
                )
            }
            File(cacheDir(context), safeFileName(key)).writeText(arr.toString(), Charsets.UTF_8)
        }
    }

    private fun httpGet(urlString: String): String {
        val conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = TIMEOUT_MS
            readTimeout = TIMEOUT_MS
            setRequestProperty("User-Agent", WIKI_USER_AGENT)
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            if (stream == null) throw IllegalStateException("HTTP $code")
            BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }

    private fun isPhotoOrPaintingUrl(url: String): Boolean {
        if (!url.startsWith("https://")) return false
        val low = url.lowercase()
        if (low.endsWith(".svg") || low.endsWith(".svg.png") || low.endsWith(".ogg") ||
            low.endsWith(".ogv") || low.endsWith(".webm") || low.endsWith(".pdf") ||
            low.endsWith(".djvu") || low.endsWith(".mp4") || low.endsWith(".wav") ||
            "flag_of" in low || "coat_of_arms" in low || "commons-logo" in low
        ) {
            return false
        }
        return true
    }

    private fun stripHtml(input: String): String {
        if (input.isBlank()) return ""
        return input
            .replace(Regex("<[^>]*>"), " ")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#039;", "'")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}

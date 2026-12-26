package com.example.data.news

import android.content.Context
import android.content.Intent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import androidx.annotation.DrawableRes
import com.example.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class NewsDesk(val labelEn: String, val labelEs: String) {
    EARTH_SCIENCE_SPACE("Earth, Science & Space", "Tierra, Ciencia y Espacio"),
    RELIGIOUS_PERSPECTIVES("Religious & Faith Perspectives", "Perspectivas Religiosas y Fe")
}

enum class NewsPerspective(val desk: NewsDesk, val labelEn: String, val labelEs: String) {
    // Earth, Science, Energy, Medicine, Wildlife & Space
    ENVIRONMENT_CLIMATE(NewsDesk.EARTH_SCIENCE_SPACE, "Environment & Climate", "Ambiente y Clima"),
    WILDLIFE_NATURE(NewsDesk.EARTH_SCIENCE_SPACE, "Wildlife & Conservation", "Fauna y Conservación"),
    SCIENCE_MEDICINE_ENERGY(NewsDesk.EARTH_SCIENCE_SPACE, "Science, Medicine & Energy", "Ciencia, Medicina y Energía"),
    SPACE_TECH(NewsDesk.EARTH_SCIENCE_SPACE, "Space & Earth Tech", "Espacio y Tecnología"),

    // Multi-Perspective Faith News
    CATHOLIC(NewsDesk.RELIGIOUS_PERSPECTIVES, "Catholic & Vatican", "Católica y Vaticano"),
    ORTHODOX(NewsDesk.RELIGIOUS_PERSPECTIVES, "Orthodox & Eastern", "Ortodoxa y Oriental"),
    PROTESTANT(NewsDesk.RELIGIOUS_PERSPECTIVES, "Protestant & Evangelical", "Protestante y Evangélica"),
    LATTER_DAY_SAINT(NewsDesk.RELIGIOUS_PERSPECTIVES, "Latter-day Saint", "Santos de los Últimos Días"),
    JEHOVAHS_WITNESS(NewsDesk.RELIGIOUS_PERSPECTIVES, "Jehovah's Witnesses", "Testigos de Jehová"),
    INTERFAITH_PEACE(NewsDesk.RELIGIOUS_PERSPECTIVES, "Interfaith & World Faiths", "Interreligioso y Paz")
}

data class NewsArticle(
    val id: String,
    val title: String,
    val summary: String,
    val fullBody: String,
    val sourceName: String,
    val sourceUrl: String,
    val publishedDate: String,
    val desk: NewsDesk,
    val perspective: NewsPerspective,
    val fetchedEpochMs: Long = System.currentTimeMillis(),
    val isLiveFetched: Boolean = true,
    val imageUrl: String? = null
)

data class NewsHistoryEntry(
    val id: String,
    val title: String,
    val snippet: String,
    val sourceName: String,
    val sourceUrl: String,
    val publishedDate: String,
    val desk: NewsDesk,
    val perspective: NewsPerspective,
    val firstSeenEpochMs: Long,
    val imageUrl: String? = null
)

data class NewsFeedSource(
    val name: String,
    val url: String,
    val desk: NewsDesk,
    val perspective: NewsPerspective,
    val spanishOnly: Boolean = false
)

data class SacredNewsState(
    val cachedArticles: List<NewsArticle> = emptyList(),
    val savedArticles: List<NewsArticle> = emptyList(),
    val historyEntries: List<NewsHistoryEntry> = emptyList(),
    val autoDownloadCache: Boolean = true,
    val lastRefreshDate: String = "",
    val cacheBytes: Long = 0L,
    val isRefreshing: Boolean = false,
    val statusMessage: String? = null
)

/**
 * Pure-JVM & Android-compatible public RSS/Atom XML parser plus local caching,
 * permanent phone-saved favorites, cache-clearing, and persistent history manager.
 */
object SacredNewsRepository {

    private const val PREFS_NAME = "sacred_news_prefs_v1"
    private const val KEY_AUTO_CACHE = "auto_download_cache"
    private const val KEY_LAST_REFRESH_DAY = "last_refresh_day"

    private const val CACHE_FILE_NAME = "sacred_news_cache.json"
    private const val SAVED_FILE_NAME = "sacred_news_saved.json"
    private const val HISTORY_FILE_NAME = "sacred_news_history.json"

    val trustedFeeds: List<NewsFeedSource> = listOf(
        // === EARTH, ENVIRONMENT, SCIENCE, WILDLIFE, ENERGY & SPACE ===
        NewsFeedSource(
            name = "NASA Breaking News",
            url = "https://www.nasa.gov/rss/dyn/breaking_news.rss",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.SPACE_TECH
        ),
        NewsFeedSource(
            name = "NASA Earth Observatory",
            url = "https://earthobservatory.nasa.gov/feeds/earth-observatory.rss",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.SPACE_TECH
        ),
        NewsFeedSource(
            name = "UN News • Climate & Environment",
            url = "https://news.un.org/feed/subscribe/en/news/topic/climate-change/feed/rss.xml",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.ENVIRONMENT_CLIMATE
        ),
        NewsFeedSource(
            name = "Mongabay Conservation News",
            url = "https://news.mongabay.com/feed/",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.WILDLIFE_NATURE
        ),
        NewsFeedSource(
            name = "ScienceDaily • Earth & Climate",
            url = "https://www.sciencedaily.com/rss/earth_climate.xml",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.SCIENCE_MEDICINE_ENERGY
        ),
        NewsFeedSource(
            name = "Phys.org • Earth & Green Science",
            url = "https://phys.org/rss-feed/earth-news/",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.SCIENCE_MEDICINE_ENERGY
        ),
        // === MULTI-PERSPECTIVE FAITH & RELIGIOUS NEWS ===
        NewsFeedSource(
            name = "Vatican News (English)",
            url = "https://www.vaticannews.va/en.rss.xml",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.CATHOLIC
        ),
        NewsFeedSource(
            name = "Vatican News (Español)",
            url = "https://www.vaticannews.va/es.rss.xml",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.CATHOLIC,
            spanishOnly = true
        ),
        NewsFeedSource(
            name = "Catholic News Agency",
            url = "https://www.catholicnewsagency.com/rss/news.xml",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.CATHOLIC
        ),
        NewsFeedSource(
            name = "Greek Orthodox Archdiocese News",
            url = "https://www.goarch.org/rss/news",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.ORTHODOX
        ),
        NewsFeedSource(
            name = "Christianity Today",
            url = "https://www.christianitytoday.com/feed/",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.PROTESTANT
        ),
        NewsFeedSource(
            name = "Church of Jesus Christ Newsroom",
            url = "https://newsroom.churchofjesuschrist.org/rss",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.LATTER_DAY_SAINT
        ),
        NewsFeedSource(
            name = "JW.org Official Newsroom",
            url = "https://www.jw.org/en/news/rss/FullNewsRSS/feed.xml",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.JEHOVAHS_WITNESS
        ),
        NewsFeedSource(
            name = "Religion News Service (Interfaith)",
            url = "https://religionnews.com/feed/",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.INTERFAITH_PEACE
        ),
        NewsFeedSource(
            name = "World Council of Churches",
            url = "https://www.oikoumene.org/rss.xml",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.INTERFAITH_PEACE
        )
    )

    fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    fun loadLocalState(context: Context): SacredNewsState {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val autoCache = prefs.getBoolean(KEY_AUTO_CACHE, true)
        val lastDay = prefs.getString(KEY_LAST_REFRESH_DAY, "") ?: ""
        val cacheFile = File(context.cacheDir, CACHE_FILE_NAME)
        val savedFile = File(context.filesDir, SAVED_FILE_NAME)
        val historyFile = File(context.filesDir, HISTORY_FILE_NAME)

        val cached = readArticleList(cacheFile).ifEmpty { curatedOfflineFallbackArticles() }
        val saved = readArticleList(savedFile)
        val history = readHistoryList(historyFile)
        val cacheBytes = if (cacheFile.exists()) cacheFile.length() else 0L

        return SacredNewsState(
            cachedArticles = cached,
            savedArticles = saved,
            historyEntries = history,
            autoDownloadCache = autoCache,
            lastRefreshDate = lastDay,
            cacheBytes = cacheBytes
        )
    }

    fun setAutoDownloadCache(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_AUTO_CACHE, enabled)
            .apply()
    }

    fun clearArticleCache(context: Context): SacredNewsState {
        val cacheFile = File(context.cacheDir, CACHE_FILE_NAME)
        if (cacheFile.exists()) {
            cacheFile.delete()
        }
        return loadLocalState(context).copy(
            cachedArticles = emptyList(),
            cacheBytes = 0L
        )
    }

    fun toggleSaveArticleToPhone(context: Context, article: NewsArticle): SacredNewsState {
        val savedFile = File(context.filesDir, SAVED_FILE_NAME)
        val current = readArticleList(savedFile).toMutableList()
        val existingIdx = current.indexOfFirst { it.id == article.id }
        if (existingIdx >= 0) {
            current.removeAt(existingIdx)
        } else {
            current.add(0, article)
        }
        writeArticleList(savedFile, current)
        recordInHistory(context, listOf(article))
        return loadLocalState(context)
    }

    fun downloadSingleArticleToCache(context: Context, article: NewsArticle): SacredNewsState {
        val cacheFile = File(context.cacheDir, CACHE_FILE_NAME)
        val current = readArticleList(cacheFile).toMutableList()
        val idx = current.indexOfFirst { it.id == article.id }
        if (idx >= 0) {
            current[idx] = article
        } else {
            current.add(0, article)
        }
        writeArticleList(cacheFile, current)
        recordInHistory(context, listOf(article))
        return loadLocalState(context)
    }

    fun shareOrExportArticle(context: Context, article: NewsArticle) {
        val exportText = buildString {
            appendLine(article.title)
            appendLine("${article.sourceName} • ${article.publishedDate}")
            appendLine("${article.desk.labelEn} — ${article.perspective.labelEn}")
            appendLine()
            appendLine(article.fullBody.ifBlank { article.summary })
            appendLine()
            appendLine("Source: ${article.sourceUrl}")
            appendLine("Saved from Sacred Light")
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, article.title)
            putExtra(Intent.EXTRA_TEXT, exportText)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val chooser = Intent.createChooser(intent, "Save or Share Article").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(chooser) }
    }

    suspend fun refreshDailyFeeds(
        context: Context,
        isEs: Boolean
    ): SacredNewsState = withContext(Dispatchers.IO) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val autoCache = prefs.getBoolean(KEY_AUTO_CACHE, true)
        val fetched = mutableListOf<NewsArticle>()

        val feedsToQuery = trustedFeeds.filter { feed ->
            if (feed.spanishOnly) isEs else true
        }

        for (source in feedsToQuery) {
            val xml = fetchUrlText(source.url) ?: continue
            val parsed = parseRssOrAtomXml(
                xml = xml,
                sourceName = source.name,
                desk = source.desk,
                perspective = source.perspective,
                maxItems = 5
            )
            fetched.addAll(parsed)
        }

        val finalArticles = if (fetched.isNotEmpty()) {
            // Interleave by desk/perspective so revolving stories show diverse sources at the top
            val distinct = fetched.distinctBy { it.id }.toMutableList()
            // Fast OpenGraph og:image enrichment for up to 10 live items that omitted RSS images
            var ogLookups = 0
            for (i in distinct.indices) {
                if (ogLookups >= 10) break
                val item = distinct[i]
                if (item.imageUrl.isNullOrBlank() && item.sourceUrl.startsWith("http")) {
                    ogLookups++
                    val ogImg = fetchOpenGraphImageUrl(item.sourceUrl)
                    if (!ogImg.isNullOrBlank()) {
                        distinct[i] = item.copy(imageUrl = ogImg)
                    }
                }
            }
            distinct
        } else {
            curatedOfflineFallbackArticles()
        }

        recordInHistory(context, finalArticles)

        if (autoCache) {
            val cacheFile = File(context.cacheDir, CACHE_FILE_NAME)
            writeArticleList(cacheFile, finalArticles)
        }

        val today = todayKey()
        prefs.edit().putString(KEY_LAST_REFRESH_DAY, today).apply()

        val loaded = loadLocalState(context)
        loaded.copy(
            cachedArticles = finalArticles,
            lastRefreshDate = today,
            statusMessage = if (fetched.isNotEmpty()) {
                if (isEs) "Actualizado hoy (${finalArticles.size} noticias de fuentes públicas confiables)"
                else "Updated today (${finalArticles.size} stories from trusted public sources)"
            } else {
                if (isEs) "Modo sin conexión: mostrando resúmenes curados offline"
                else "Offline mode: showing curated offline news briefs"
            }
        )
    }

    suspend fun downloadHistoryEntryByUrl(
        context: Context,
        entry: NewsHistoryEntry,
        savePermanently: Boolean
    ): SacredNewsState = withContext(Dispatchers.IO) {
        val fetchedText = fetchReadableExcerpt(entry.sourceUrl)
        val body = fetchedText?.takeIf { it.length > entry.snippet.length } ?: entry.snippet
        val article = NewsArticle(
            id = entry.id,
            title = entry.title,
            summary = entry.snippet,
            fullBody = body,
            sourceName = entry.sourceName,
            sourceUrl = entry.sourceUrl,
            publishedDate = entry.publishedDate,
            desk = entry.desk,
            perspective = entry.perspective,
            fetchedEpochMs = System.currentTimeMillis(),
            isLiveFetched = fetchedText != null,
            imageUrl = entry.imageUrl
        )
        if (savePermanently) {
            toggleSaveArticleToPhone(context, article)
        } else {
            downloadSingleArticleToCache(context, article)
        }
    }

    private fun recordInHistory(context: Context, articles: List<NewsArticle>) {
        if (articles.isEmpty()) return
        val historyFile = File(context.filesDir, HISTORY_FILE_NAME)
        val existing = readHistoryList(historyFile).associateBy { it.id }.toMutableMap()
        val now = System.currentTimeMillis()
        for (a in articles) {
            if (!existing.containsKey(a.id)) {
                existing[a.id] = NewsHistoryEntry(
                    id = a.id,
                    title = a.title,
                    snippet = a.summary.take(280),
                    sourceName = a.sourceName,
                    sourceUrl = a.sourceUrl,
                    publishedDate = a.publishedDate,
                    desk = a.desk,
                    perspective = a.perspective,
                    firstSeenEpochMs = now,
                    imageUrl = a.imageUrl
                )
            }
        }
        val merged = existing.values
            .sortedByDescending { it.firstSeenEpochMs }
            .take(300)
        runCatching {
            val arr = JSONArray()
            merged.forEach { e ->
                arr.put(
                    JSONObject().apply {
                        put("id", e.id)
                        put("title", e.title)
                        put("snippet", e.snippet)
                        put("sourceName", e.sourceName)
                        put("sourceUrl", e.sourceUrl)
                        put("publishedDate", e.publishedDate)
                        put("desk", e.desk.name)
                        put("perspective", e.perspective.name)
                        put("firstSeenEpochMs", e.firstSeenEpochMs)
                        if (!e.imageUrl.isNullOrBlank()) put("imageUrl", e.imageUrl)
                    }
                )
            }
            historyFile.writeText(arr.toString())
        }
    }

    private fun readArticleList(file: File): List<NewsArticle> {
        if (!file.exists()) return emptyList()
        return runCatching {
            val arr = JSONArray(file.readText())
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val desk = runCatching { NewsDesk.valueOf(o.optString("desk")) }
                        .getOrDefault(NewsDesk.EARTH_SCIENCE_SPACE)
                    val perspective = runCatching { NewsPerspective.valueOf(o.optString("perspective")) }
                        .getOrDefault(NewsPerspective.ENVIRONMENT_CLIMATE)
                    add(
                        NewsArticle(
                            id = o.optString("id"),
                            title = o.optString("title"),
                            summary = o.optString("summary"),
                            fullBody = o.optString("fullBody"),
                            sourceName = o.optString("sourceName"),
                            sourceUrl = o.optString("sourceUrl"),
                            publishedDate = o.optString("publishedDate"),
                            desk = desk,
                            perspective = perspective,
                            fetchedEpochMs = o.optLong("fetchedEpochMs", 0L),
                            isLiveFetched = o.optBoolean("isLiveFetched", true),
                            imageUrl = o.optString("imageUrl", "").takeIf { it.isNotBlank() }
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun writeArticleList(file: File, articles: List<NewsArticle>) {
        runCatching {
            val arr = JSONArray()
            articles.forEach { a ->
                arr.put(
                    JSONObject().apply {
                        put("id", a.id)
                        put("title", a.title)
                        put("summary", a.summary)
                        put("fullBody", a.fullBody)
                        put("sourceName", a.sourceName)
                        put("sourceUrl", a.sourceUrl)
                        put("publishedDate", a.publishedDate)
                        put("desk", a.desk.name)
                        put("perspective", a.perspective.name)
                        put("fetchedEpochMs", a.fetchedEpochMs)
                        put("isLiveFetched", a.isLiveFetched)
                        if (!a.imageUrl.isNullOrBlank()) put("imageUrl", a.imageUrl)
                    }
                )
            }
            file.writeText(arr.toString())
        }
    }

    private fun readHistoryList(file: File): List<NewsHistoryEntry> {
        if (!file.exists()) return emptyList()
        return runCatching {
            val arr = JSONArray(file.readText())
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val desk = runCatching { NewsDesk.valueOf(o.optString("desk")) }
                        .getOrDefault(NewsDesk.EARTH_SCIENCE_SPACE)
                    val perspective = runCatching { NewsPerspective.valueOf(o.optString("perspective")) }
                        .getOrDefault(NewsPerspective.ENVIRONMENT_CLIMATE)
                    add(
                        NewsHistoryEntry(
                            id = o.optString("id"),
                            title = o.optString("title"),
                            snippet = o.optString("snippet"),
                            sourceName = o.optString("sourceName"),
                            sourceUrl = o.optString("sourceUrl"),
                            publishedDate = o.optString("publishedDate"),
                            desk = desk,
                            perspective = perspective,
                            firstSeenEpochMs = o.optLong("firstSeenEpochMs", 0L),
                            imageUrl = o.optString("imageUrl", "").takeIf { it.isNotBlank() }
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun fetchUrlText(urlString: String): String? {
        return runCatching {
            val conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
                connectTimeout = 5000
                readTimeout = 6000
                instanceFollowRedirects = true
                setRequestProperty("User-Agent", "SacredLightAndroid/16.0 (PublicRSSReader)")
                setRequestProperty("Accept", "application/rss+xml, application/atom+xml, application/xml, text/xml")
            }
            try {
                if (conn.responseCode in 200..299) {
                    conn.inputStream.bufferedReader(Charsets.UTF_8).use { reader ->
                        val sb = StringBuilder()
                        var count = 0
                        val buf = CharArray(4096)
                        while (count < 250_000) {
                            val n = reader.read(buf)
                            if (n <= 0) break
                            sb.append(buf, 0, n)
                            count += n
                        }
                        sb.toString()
                    }
                } else {
                    null
                }
            } finally {
                conn.disconnect()
            }
        }.getOrNull()
    }

    private fun fetchReadableExcerpt(urlString: String): String? {
        val raw = fetchUrlText(urlString) ?: return null
        val paragraphs = Regex("<p[^>]*>(.*?)</p>", setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
            .findAll(raw)
            .map { stripHtml(it.groupValues[1]) }
            .filter { it.length >= 60 }
            .take(6)
            .toList()
        return if (paragraphs.isNotEmpty()) paragraphs.joinToString("\n\n") else null
    }

    /**
     * Parses standard RSS 2.0 `<item>` and Atom `<entry>` XML feeds safely on both
     * Android runtime and pure JVM unit tests.
     */
    fun parseRssOrAtomXml(
        xml: String,
        sourceName: String,
        desk: NewsDesk,
        perspective: NewsPerspective,
        maxItems: Int = 5
    ): List<NewsArticle> {
        if (xml.isBlank()) return emptyList()
        val itemPattern = Regex("<(item|entry)(?:\\s[^>]*)?>(.*?)</\\1>", setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
        val results = mutableListOf<NewsArticle>()

        for (match in itemPattern.findAll(xml)) {
            if (results.size >= maxItems) break
            val block = match.groupValues[2]
            val title = stripHtml(extractTag(block, "title")).trim()
            if (title.isBlank()) continue

            val link = extractAtomOrRssLink(block).trim()
            val rawDesc = extractTag(block, "content:encoded")
                .ifBlank { extractTag(block, "content") }
                .ifBlank { extractTag(block, "description") }
                .ifBlank { extractTag(block, "summary") }
            val cleanBody = stripHtml(rawDesc).trim()
            val summary = if (cleanBody.length > 260) cleanBody.take(257).trimEnd() + "…" else cleanBody
            val pubDate = stripHtml(
                extractTag(block, "pubDate")
                    .ifBlank { extractTag(block, "updated") }
                    .ifBlank { extractTag(block, "published") }
                    .ifBlank { extractTag(block, "dc:date") }
            ).take(32).ifBlank { todayKey() }

            val imageUrl = extractImageUrl(block, rawDesc)
            val stableId = "news_${perspective.name.lowercase()}_${(link.ifBlank { title }).hashCode().toUInt()}"
            results.add(
                NewsArticle(
                    id = stableId,
                    title = title,
                    summary = summary.ifBlank { title },
                    fullBody = cleanBody.ifBlank { summary.ifBlank { title } },
                    sourceName = sourceName,
                    sourceUrl = link.ifBlank { "https://www.nasa.gov/" },
                    publishedDate = pubDate,
                    desk = desk,
                    perspective = perspective,
                    isLiveFetched = true,
                    imageUrl = imageUrl
                )
            )
        }
        return results
    }

    private fun fetchOpenGraphImageUrl(articleUrl: String): String? {
        return runCatching {
            val conn = (URL(articleUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 2400
                readTimeout = 2800
                instanceFollowRedirects = true
                setRequestProperty("User-Agent", "SacredLightAndroid/21.0 (PublicRSSReader)")
                setRequestProperty("Accept", "text/html")
            }
            try {
                if (conn.responseCode in 200..299) {
                    conn.inputStream.bufferedReader(Charsets.UTF_8).use { reader ->
                        val sb = StringBuilder()
                        var count = 0
                        val buf = CharArray(4096)
                        while (count < 36_000) {
                            val n = reader.read(buf)
                            if (n <= 0) break
                            sb.append(buf, 0, n)
                            count += n
                            if (sb.contains("</head>", ignoreCase = true)) break
                        }
                        extractMetaImageUrl(sb.toString())
                    }
                } else null
            } finally {
                conn.disconnect()
            }
        }.getOrNull()
    }

    /**
     * Extracts OpenGraph (`og:image`) or Twitter Card (`twitter:image`) preview photo URLs from article HTML.
     */
    fun extractMetaImageUrl(htmlHead: String): String? {
        val patterns = listOf(
            Regex("<meta[^>]+(?:property|name)=[\"'](?:og:image|og:image:secure_url|twitter:image|twitter:image:src)[\"'][^>]+content=[\"']([^\"']+)[\"'][^>]*>", RegexOption.IGNORE_CASE),
            Regex("<meta[^>]+content=[\"']([^\"']+)[\"'][^>]+(?:property|name)=[\"'](?:og:image|og:image:secure_url|twitter:image|twitter:image:src)[\"'][^>]*>", RegexOption.IGNORE_CASE)
        )
        for (p in patterns) {
            val url = p.find(htmlHead)?.groupValues?.getOrNull(1)?.trim()?.replace("&amp;", "&")
            if (!url.isNullOrBlank() && (url.startsWith("https://") || url.startsWith("http://"))) {
                return url
            }
        }
        return null
    }

    private fun extractImageUrl(block: String, rawDesc: String): String? {
        val candidates = listOf(
            Regex("<media:thumbnail[^>]*url=[\"']([^\"']+)[\"'][^>]*>", RegexOption.IGNORE_CASE),
            Regex("<media:content[^>]*url=[\"']([^\"']+)[\"'][^>]*>", RegexOption.IGNORE_CASE),
            Regex("<enclosure[^>]*type=[\"']image/[^\"']*[\"'][^>]*url=[\"']([^\"']+)[\"'][^>]*>", RegexOption.IGNORE_CASE),
            Regex("<enclosure[^>]*url=[\"']([^\"']+)[\"'][^>]*type=[\"']image/[^\"']*[\"'][^>]*>", RegexOption.IGNORE_CASE),
            Regex("<link[^>]*rel=[\"']enclosure[\"'][^>]*href=[\"']([^\"']+)[\"'][^>]*>", RegexOption.IGNORE_CASE),
            Regex("<img[^>]*(?:src|data-src|data-lazy-src)=[\"']([^\"']+)[\"'][^>]*>", RegexOption.IGNORE_CASE)
        )
        val combined = "$block\n$rawDesc"
        for (pattern in candidates) {
            val url = pattern.find(combined)?.groupValues?.getOrNull(1)?.trim()
                ?.replace("&amp;", "&")
            if (!url.isNullOrBlank() && (url.startsWith("https://") || url.startsWith("http://"))) {
                return url
            }
        }
        return null
    }

    @DrawableRes
    fun fallbackArtworkResFor(perspective: NewsPerspective): Int = when (perspective) {
        NewsPerspective.ENVIRONMENT_CLIMATE -> R.drawable.img_earth_garden_1798035484558
        NewsPerspective.WILDLIFE_NATURE -> R.drawable.img_story_creation_garden_1798067957974
        NewsPerspective.SCIENCE_MEDICINE_ENERGY -> R.drawable.img_homeschool_earth_care
        NewsPerspective.SPACE_TECH -> R.drawable.img_kids_angels_chorus_1798052168993
        NewsPerspective.CATHOLIC -> R.drawable.img_avatar_mary_guadalupe_1798069984540
        NewsPerspective.ORTHODOX -> R.drawable.img_classical_holy_mass_1798052168275
        NewsPerspective.PROTESTANT -> R.drawable.img_ancient_bibles_codex
        NewsPerspective.LATTER_DAY_SAINT -> R.drawable.img_hero_sanctuary_1798035482719
        NewsPerspective.JEHOVAHS_WITNESS -> R.drawable.img_classical_good_shepherd_1798037955611
        NewsPerspective.INTERFAITH_PEACE -> R.drawable.img_sacred_hearth_1798035481162
    }

    private fun extractTag(block: String, tagName: String): String {
        val escaped = Regex.escape(tagName)
        val regex = Regex("<$escaped(?:\\s[^>]*)?>(.*?)</$escaped>", setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
        val raw = regex.find(block)?.groupValues?.get(1) ?: return ""
        return unwrapCdata(raw)
    }

    private fun extractAtomOrRssLink(block: String): String {
        val textLink = extractTag(block, "link").trim()
        if (textLink.startsWith("http")) return textLink
        val hrefRegex = Regex("<link[^>]*href=[\"']([^\"']+)[\"'][^>]*>", RegexOption.IGNORE_CASE)
        return hrefRegex.find(block)?.groupValues?.get(1)?.trim().orEmpty()
    }

    private fun unwrapCdata(text: String): String {
        return text.trim()
            .removePrefix("<![CDATA[")
            .removeSuffix("]]>")
            .trim()
    }

    fun stripHtml(input: String): String {
        if (input.isBlank()) return ""
        return input
            .replace(Regex("<!\\[CDATA\\[(.*?)\\]\\]>", RegexOption.DOT_MATCHES_ALL), "$1")
            .replace(Regex("<script[^>]*>.*?</script>", setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE)), " ")
            .replace(Regex("<style[^>]*>.*?</style>", setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE)), " ")
            .replace(Regex("<[^>]+>"), " ")
            .replace("&amp;", "&")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&apos;", "'")
            .replace("&nbsp;", " ")
            .replace("&#8217;", "’")
            .replace("&#8216;", "‘")
            .replace("&#8220;", "“")
            .replace("&#8221;", "”")
            .replace("&#8211;", "–")
            .replace("&#8212;", "—")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    fun formatBytes(bytes: Long): String {
        if (bytes <= 0L) return "0 KB"
        val kb = bytes / 1024.0
        return if (kb < 1024.0) {
            String.format(Locale.US, "%.1f KB", kb.coerceAtLeast(0.1))
        } else {
            String.format(Locale.US, "%.2f MB", kb / 1024.0)
        }
    }

    /**
     * Built-in starter briefs so the News Hub is immediately helpful even before
     * the first online refresh or while traveling offline.
     */
    fun curatedOfflineFallbackArticles(): List<NewsArticle> = listOf(
        NewsArticle(
            id = "offline_earth_nasa_obs",
            title = "NASA Earth Observatory: Tracking Global Forests, Oceans & Clean Air from Space",
            summary = "Earth-observing satellites monitor reforestation, ocean phytoplankton oxygen production, and wildfire recovery daily to help communities protect our shared planet.",
            fullBody = "NASA Earth Observatory and partner space agencies publish daily open-access satellite observations showing how forests, rivers, glaciers, and coral reefs change over time. Scientists, farmers, and local conservation groups use this free public data to protect watersheds, track pollinator habitat, and respond rapidly to droughts and storms.",
            sourceName = "NASA Earth Observatory",
            sourceUrl = "https://earthobservatory.nasa.gov/",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.SPACE_TECH,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_earth_conservation",
            title = "Global Conservation Spotlight: Community-Led Wildlife & Pollinator Recovery",
            summary = "From monarch butterfly waystations to coral nursery restoration, local communities around the world are proving that endangered habitats rebound when protected.",
            fullBody = "Conservation biologists report encouraging local recoveries where Indigenous stewardship, native plant corridors, and sustainable ocean sanctuaries work together. Tap 'Refresh Daily' while online to load today's latest dispatches from Mongabay, UN News, ScienceDaily, and Phys.org.",
            sourceName = "Mongabay & UN Environment",
            sourceUrl = "https://news.mongabay.com/",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.WILDLIFE_NATURE,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_earth_clean_energy",
            title = "Clean Energy & One Health: How Solar Microgrids & Green Medicine Aid Communities",
            summary = "Renewable solar microgrids now power rural medical clinics while ecological researchers protect rainforest biodiversity that supplies vital medicines.",
            fullBody = "Environmental medicine and renewable engineering increasingly work together: clean electricity powers vaccine refrigeration in remote clinics without diesel fumes, improving lung health for children while preserving surrounding ecosystems.",
            sourceName = "ScienceDaily & Phys.org",
            sourceUrl = "https://www.sciencedaily.com/news/earth_climate/",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = NewsPerspective.SCIENCE_MEDICINE_ENERGY,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_faith_catholic",
            title = "Vatican News & Global Catholic Community: Peace, Charity & Care for Creation",
            summary = "Daily dispatches from Vatican News and Catholic News Agency covering humanitarian outreach, Laudato Si' ecological initiatives, and papal reflections on peace.",
            fullBody = "Vatican News provides multilingual public-access reporting on charitable missions, interreligious peace dialogues, saints' feast days, and parish ecological initiatives around the globe. Tap 'Refresh Daily' while connected to download today's newest stories.",
            sourceName = "Vatican News",
            sourceUrl = "https://www.vaticannews.va/en.html",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.CATHOLIC,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_faith_orthodox",
            title = "Orthodox Christian News: Liturgical Heritage, Charity & Green Patriarchate",
            summary = "Updates from Eastern Orthodox communities worldwide, including long-standing Orthodox leadership in prayer for the protection of the environment.",
            fullBody = "The Ecumenical Patriarchate pioneered the World Day of Prayer for the Care of Creation in 1989. Connect online and tap Refresh to read current Orthodox community updates from the Greek Orthodox Archdiocese and global parishes.",
            sourceName = "Greek Orthodox Archdiocese",
            sourceUrl = "https://www.goarch.org/news",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.ORTHODOX,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_faith_protestant",
            title = "Protestant & Evangelical Dispatch: Global Church, Scripture & Relief Work",
            summary = "Reporting from trusted Protestant sources on global humanitarian relief, Bible translation, community ministries, and Christian unity.",
            fullBody = "Tap Refresh while connected to retrieve today's newest headlines from Christianity Today covering global church service, peacemaking, and scripture study across diverse Protestant traditions.",
            sourceName = "Christianity Today",
            sourceUrl = "https://www.christianitytoday.com/",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.PROTESTANT,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_faith_lds",
            title = "Latter-day Saint Newsroom: Humanitarian Aid, Family Service & Global Outreach",
            summary = "Public newsroom updates highlighting disaster relief, clean-water grants, food-bank partnerships, and faith community initiatives worldwide.",
            fullBody = "Tap Refresh while online to download today's public releases from the Church of Jesus Christ Newsroom covering global humanitarian aid, disaster recovery, and interfaith service projects.",
            sourceName = "Church Newsroom",
            sourceUrl = "https://newsroom.churchofjesuschrist.org/",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.LATTER_DAY_SAINT,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_faith_jw",
            title = "Jehovah's Witnesses Newsroom: Global Bible Education, Relief & Religious Freedom",
            summary = "Updates on multilingual Bible translation into 1,000+ languages, disaster-relief rebuilding, international conventions, and peaceful Christian community life.",
            fullBody = "Jehovah's Witnesses honor God's personal name Jehovah (YHWH, Psalm 83:18), study the Scriptures daily, look to Christ Jesus as reigning King of God's Kingdom, practice peaceful Christian neutrality, and share the Bible's hope of a restored Paradise Earth (Psalm 37:29; Revelation 21:3–4). Tap Refresh while online to load the latest public updates from JW.org Newsroom.",
            sourceName = "JW.org Newsroom",
            sourceUrl = "https://www.jw.org/en/news/",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.JEHOVAHS_WITNESS,
            isLiveFetched = false
        ),
        NewsArticle(
            id = "offline_faith_interfaith",
            title = "Interfaith & World Peace Desk: Bridges of Respect Across All Traditions",
            summary = "Coverage from Religion News Service and the World Council of Churches on interfaith harmony, religious freedom, and joint care for refugees and the Earth.",
            fullBody = "Across Catholic, Orthodox, Protestant, Jewish, Muslim, Hindu, Buddhist, and Indigenous communities, neighbors are uniting in shared compassion to feed the hungry, welcome strangers, and heal our planet. Tap Refresh to load today's latest stories.",
            sourceName = "Religion News Service & WCC",
            sourceUrl = "https://religionnews.com/",
            publishedDate = "Daily Public Feed",
            desk = NewsDesk.RELIGIOUS_PERSPECTIVES,
            perspective = NewsPerspective.INTERFAITH_PEACE,
            isLiveFetched = false
        )
    )
}

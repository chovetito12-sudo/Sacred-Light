package com.example.data.network

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.util.Log
import com.example.data.model.DownloadableAsset
import com.example.data.model.PublicDomainItem
import com.example.data.model.ResearchSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

private const val TAG = "PublicDomainResearch"

/**
 * Live search across free public-domain libraries:
 * - Internet Archive (archive.org) -> PDF, EPUB, TXT, Cover Pictures
 * - Wikipedia & Wikimedia Commons (en/es.wikipedia.org) -> Summaries, Classical Artwork Images
 * - Project Gutenberg via Gutendex (gutendex.com) -> EPUB, TXT, HTML Ebooks & Covers
 */
object PublicDomainResearchService {

    suspend fun searchAll(
        query: String,
        isSpanish: Boolean,
        sourceFilter: ResearchSource? = null
    ): List<PublicDomainItem> = withContext(Dispatchers.IO) {
        val cleanQuery = query.trim()
        if (cleanQuery.isBlank()) return@withContext emptyList()

        coroutineScope {
            val archiveDeferred = if (sourceFilter == null || sourceFilter == ResearchSource.INTERNET_ARCHIVE) {
                async { runCatching { searchInternetArchive(cleanQuery) }.getOrDefault(emptyList()) }
            } else null

            val wikiDeferred = if (sourceFilter == null || sourceFilter == ResearchSource.WIKIPEDIA) {
                async { runCatching { searchWikipediaAndCommons(cleanQuery, isSpanish) }.getOrDefault(emptyList()) }
            } else null

            val gutenbergDeferred = if (sourceFilter == null || sourceFilter == ResearchSource.PROJECT_GUTENBERG) {
                async { runCatching { searchProjectGutenberg(cleanQuery) }.getOrDefault(emptyList()) }
            } else null

            val results = mutableListOf<PublicDomainItem>()
            wikiDeferred?.await()?.let { results.addAll(it) }
            archiveDeferred?.await()?.let { results.addAll(it) }
            gutenbergDeferred?.await()?.let { results.addAll(it) }
            results
        }
    }

    private fun searchInternetArchive(query: String): List<PublicDomainItem> {
        val encoded = URLEncoder.encode(query, "UTF-8")
        val url = "https://archive.org/advancedsearch.php?q=($encoded)+AND+mediatype:(texts+OR+image)" +
            "&fl[]=identifier&fl[]=title&fl[]=creator&fl[]=description&fl[]=mediatype" +
            "&sort[]=downloads+desc&rows=8&page=1&output=json"
        val raw = httpGet(url) ?: return emptyList()
        val docs = JSONObject(raw).optJSONObject("response")?.optJSONArray("docs") ?: return emptyList()
        val out = mutableListOf<PublicDomainItem>()

        for (i in 0 until docs.length()) {
            val doc = docs.optJSONObject(i) ?: continue
            val identifier = doc.optString("identifier").takeIf { it.isNotBlank() } ?: continue
            val title = extractJsonString(doc.opt("title")).ifBlank { identifier }
            val creator = extractJsonString(doc.opt("creator")).ifBlank { "Internet Archive Public Collection" }
            val description = stripHtml(extractJsonString(doc.opt("description")))
                .ifBlank { "Free public-access edition hosted on Internet Archive (archive.org)." }
                .take(260)
            val mediaType = doc.optString("mediatype", "texts")
            val thumb = "https://archive.org/services/img/$identifier"
            val pageUrl = "https://archive.org/details/$identifier"

            val downloads = buildList {
                if (mediaType == "image") {
                    add(DownloadableAsset("Image (JPG)", "JPG", thumb))
                    add(DownloadableAsset("All Files", "WEB", "https://archive.org/download/$identifier"))
                } else {
                    add(DownloadableAsset("PDF", "PDF", "https://archive.org/download/$identifier/$identifier.pdf"))
                    add(DownloadableAsset("TXT", "TXT", "https://archive.org/download/$identifier/${identifier}_djvu.txt"))
                    add(DownloadableAsset("EPUB", "EPUB", "https://archive.org/download/$identifier/$identifier.epub"))
                    add(DownloadableAsset("Cover", "JPG", thumb))
                }
            }

            out.add(
                PublicDomainItem(
                    id = "ia_$identifier",
                    source = ResearchSource.INTERNET_ARCHIVE,
                    title = title,
                    creator = creator,
                    summary = description,
                    pageUrl = pageUrl,
                    thumbnailUrl = thumb,
                    downloads = downloads
                )
            )
        }
        return out
    }

    private fun searchWikipediaAndCommons(query: String, isSpanish: Boolean): List<PublicDomainItem> {
        val lang = if (isSpanish) "es" else "en"
        val encoded = URLEncoder.encode(query, "UTF-8")
        val url = "https://$lang.wikipedia.org/w/api.php?action=query&generator=search" +
            "&gsrsearch=$encoded&gsrlimit=6&prop=extracts|pageimages|info&inprop=url" +
            "&exintro=1&explaintext=1&pithumbsize=640&format=json"
        val raw = httpGet(url) ?: return emptyList()
        val pagesObj = JSONObject(raw).optJSONObject("query")?.optJSONObject("pages") ?: return emptyList()
        val out = mutableListOf<PublicDomainItem>()

        val keys = pagesObj.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            val page = pagesObj.optJSONObject(key) ?: continue
            val title = page.optString("title").takeIf { it.isNotBlank() } ?: continue
            val extract = page.optString("extract").trim().take(280)
                .ifBlank { "Open encyclopedia entry from Wikipedia." }
            val fullUrl = page.optString("fullurl")
                .ifBlank { "https://$lang.wikipedia.org/wiki/${URLEncoder.encode(title.replace(' ', '_'), "UTF-8")}" }
            val thumbUrl = page.optJSONObject("thumbnail")?.optString("source")?.takeIf { it.isNotBlank() }
            val safeTitleSlug = URLEncoder.encode(title.replace(' ', '_'), "UTF-8")

            val downloads = buildList {
                add(
                    DownloadableAsset(
                        label = "Article PDF",
                        format = "PDF",
                        url = "https://$lang.wikipedia.org/api/rest_v1/page/pdf/$safeTitleSlug"
                    )
                )
                if (thumbUrl != null) {
                    add(
                        DownloadableAsset(
                            label = "Artwork JPG",
                            format = "JPG",
                            url = thumbUrl
                        )
                    )
                }
            }

            out.add(
                PublicDomainItem(
                    id = "wiki_${lang}_$key",
                    source = ResearchSource.WIKIPEDIA,
                    title = title,
                    creator = if (isSpanish) "Wikipedia y Wikimedia Commons" else "Wikipedia & Wikimedia Commons",
                    summary = extract,
                    pageUrl = fullUrl,
                    thumbnailUrl = thumbUrl,
                    downloads = downloads
                )
            )
        }
        return out
    }

    private fun searchProjectGutenberg(query: String): List<PublicDomainItem> {
        val encoded = URLEncoder.encode(query, "UTF-8")
        val url = "https://gutendex.com/books/?search=$encoded"
        val raw = httpGet(url) ?: return emptyList()
        val results = JSONObject(raw).optJSONArray("results") ?: return emptyList()
        val out = mutableListOf<PublicDomainItem>()

        val count = minOf(results.length(), 8)
        for (i in 0 until count) {
            val book = results.optJSONObject(i) ?: continue
            val id = book.optInt("id", -1)
            if (id <= 0) continue
            val title = book.optString("title").takeIf { it.isNotBlank() } ?: continue
            val authorsArr = book.optJSONArray("authors")
            val creator = if (authorsArr != null && authorsArr.length() > 0) {
                authorsArr.optJSONObject(0)?.optString("name").orEmpty()
            } else {
                ""
            }.ifBlank { "Project Gutenberg Public Domain" }

            val subjectsArr = book.optJSONArray("subjects")
            val subjects = buildList {
                if (subjectsArr != null) {
                    for (j in 0 until minOf(subjectsArr.length(), 3)) {
                        add(subjectsArr.optString(j))
                    }
                }
            }.joinToString(" • ").ifBlank { "Free public-domain ebook from Project Gutenberg." }

            val formats = book.optJSONObject("formats") ?: JSONObject()
            val epubUrl = formats.optString("application/epub+zip").takeIf { it.startsWith("http") }
            val txtUrl = (formats.optString("text/plain; charset=utf-8")
                .ifBlank { formats.optString("text/plain; charset=us-ascii") }
                .ifBlank { formats.optString("text/plain") })
                .takeIf { it.startsWith("http") }
            val htmlUrl = (formats.optString("text/html")
                .ifBlank { formats.optString("text/html; charset=utf-8") })
                .takeIf { it.startsWith("http") }
            val coverUrl = formats.optString("image/jpeg").takeIf { it.startsWith("http") }

            val downloads = buildList {
                if (epubUrl != null) add(DownloadableAsset("EPUB Ebook", "EPUB", epubUrl))
                if (txtUrl != null) add(DownloadableAsset("TXT Doc", "TXT", txtUrl))
                if (coverUrl != null) add(DownloadableAsset("Cover JPG", "JPG", coverUrl))
                if (htmlUrl != null) add(DownloadableAsset("Read Online", "HTML", htmlUrl))
            }

            out.add(
                PublicDomainItem(
                    id = "pg_$id",
                    source = ResearchSource.PROJECT_GUTENBERG,
                    title = title,
                    creator = creator,
                    summary = subjects.take(240),
                    pageUrl = "https://www.gutenberg.org/ebooks/$id",
                    thumbnailUrl = coverUrl,
                    downloads = downloads
                )
            )
        }
        return out
    }

    private fun httpGet(urlString: String): String? {
        var conn: HttpURLConnection? = null
        return try {
            conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 9000
                readTimeout = 11000
                setRequestProperty("User-Agent", "SacredLightAndroidApp/1.0 (Educational Public Domain Reader)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn.responseCode in 200..299) {
                BufferedReader(InputStreamReader(conn.inputStream)).use { reader ->
                    reader.readText()
                }
            } else {
                Log.w(TAG, "HTTP ${conn.responseCode} for $urlString")
                null
            }
        } catch (e: Exception) {
            Log.w(TAG, "Network query skipped/failed: ${e.message}")
            null
        } finally {
            conn?.disconnect()
        }
    }

    private fun extractJsonString(value: Any?): String = when (value) {
        is String -> value
        is JSONArray -> (0 until value.length()).mapNotNull { value.optString(it).takeIf { s -> s.isNotBlank() } }
            .joinToString(", ")
        else -> ""
    }

    private fun stripHtml(input: String): String =
        input.replace(Regex("<[^>]*>"), " ").replace(Regex("\\s+"), " ").trim()
}

/**
 * Play-policy compliant zero-permission downloader using Android's system DownloadManager
 * (writes directly to the standard public Downloads folder on API 29+ without storage permissions,
 * with graceful fallback to opening the download URL in the system browser).
 */
object PublicDomainDownloader {

    fun downloadAsset(
        context: Context,
        title: String,
        asset: DownloadableAsset,
        isSpanish: Boolean
    ): String {
        val uri = runCatching { Uri.parse(asset.url) }.getOrNull()
            ?: return if (isSpanish) "Enlace no disponible." else "Link unavailable."

        if (asset.format.equals("WEB", ignoreCase = true) || asset.format.equals("HTML", ignoreCase = true)) {
            openInBrowser(context, asset.url)
            return if (isSpanish) "Abriendo recurso en el navegador..." else "Opening resource in browser..."
        }

        val ext = asset.format.lowercase().takeIf { it in setOf("pdf", "txt", "epub", "jpg", "jpeg", "png") } ?: "bin"
        val safeBase = title
            .replace(Regex("[^A-Za-z0-9._ -]"), "")
            .trim()
            .replace(Regex("\\s+"), "_")
            .take(48)
            .ifBlank { "sacred_light_resource" }
        val fileName = "${safeBase}.$ext"
        val mimeType = when (ext) {
            "pdf" -> "application/pdf"
            "txt" -> "text/plain"
            "epub" -> "application/epub+zip"
            "jpg", "jpeg" -> "image/jpeg"
            "png" -> "image/png"
            else -> "*/*"
        }

        return try {
            val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as? DownloadManager
            if (dm != null) {
                val request = DownloadManager.Request(uri).apply {
                    setTitle("$title (${asset.format})")
                    setDescription(if (isSpanish) "Descarga gratuita de dominio público" else "Free public-domain download")
                    setMimeType(mimeType)
                    setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)
                    addRequestHeader("User-Agent", "SacredLightAndroidApp/1.0")
                }
                dm.enqueue(request)
                if (isSpanish) {
                    "Descargando $fileName en tu carpeta de Descargas..."
                } else {
                    "Downloading $fileName to your Downloads folder..."
                }
            } else {
                openInBrowser(context, asset.url)
                if (isSpanish) "Abriendo descarga en el navegador..." else "Opening download in browser..."
            }
        } catch (e: Exception) {
            Log.w(TAG, "DownloadManager fallback to browser: ${e.message}")
            openInBrowser(context, asset.url)
            if (isSpanish) {
                "Abriendo descarga en el navegador..."
            } else {
                "Opening download in browser..."
            }
        }
    }

    fun openInBrowser(context: Context, url: String) {
        runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }
}

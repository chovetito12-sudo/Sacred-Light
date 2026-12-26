package com.example.data.network

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.util.Log
import com.example.data.model.DownloadableAsset
import com.example.data.model.PublicDomainItem
import com.example.data.model.ResearchSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileInputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.zip.ZipInputStream

private const val EBOOK_TAG = "InAppEbookRepo"
private const val SAVED_EBOOKS_DIR = "saved_ebooks"
private const val SAVED_INDEX_FILE = "saved_ebooks_index_v1.json"
private const val DISCOVERED_CATALOG_FILE = "discovered_christian_books_v1.json"

data class SavedInAppEbook(
    val id: String,
    val title: String,
    val creator: String,
    val sourceLabel: String,
    val format: String, // "EPUB", "TXT", "PDF", "HTML"
    val localFileName: String,
    val thumbnailUrl: String?,
    val sourcePageUrl: String,
    val savedEpochMs: Long,
    val sizeBytes: Long,
    val lastChapterIndex: Int = 0
)

data class EbookChapter(
    val title: String,
    val body: String
)

sealed interface LoadedEbookContent {
    data class TextBook(
        val format: String,
        val chapters: List<EbookChapter>,
        val savedRecord: SavedInAppEbook?
    ) : LoadedEbookContent

    data class PdfBook(
        val file: File,
        val pageCount: Int,
        val savedRecord: SavedInAppEbook?
    ) : LoadedEbookContent

    data class Error(val message: String) : LoadedEbookContent
}

/**
 * Dedicated in-app Ebook Reader & Offline Storage engine for Gutenberg.org & Archive.org:
 *  - Curated & auto-growing Christian & Catholic public-domain library (English & Spanish) with real cover thumbnails
 *  - Downloads & stores EPUB, TXT, PDF, or HTML directly inside app-private storage (`filesDir/saved_ebooks/`)
 *    with ZERO broad storage permissions!
 *  - Built-in EPUB ZIP chapter parser, TXT/HTML formatter, and native Android `PdfRenderer` PDF page viewer
 */
object InAppEbookRepository {

    val curatedChristianCatholicBooks: List<PublicDomainItem> = listOf(
        gutenbergBook(
            gutenbergId = 3296,
            title = "The Confessions of Saint Augustine",
            creator = "Saint Augustine of Hippo (354–430)",
            summary = "The timeless spiritual autobiography of St. Augustine—his journey from restless youth to deep conversion, mercy, and loving union with God."
        ),
        gutenbergBook(
            gutenbergId = 1653,
            title = "The Imitation of Christ",
            creator = "Thomas à Kempis (c. 1380–1471)",
            summary = "One of the most read Christian devotionals in history: four practical books on humility, interior peace, Holy Communion, and following Jesus daily."
        ),
        gutenbergBook(
            gutenbergId = 17611,
            title = "Summa Theologiae (Part I — Prima Pars)",
            creator = "Saint Thomas Aquinas (1225–1274)",
            summary = "The Angelic Doctor's landmark synthesis of Christian faith and reason on God, creation, angels, human dignity, and divine providence."
        ),
        gutenbergBook(
            gutenbergId = 130,
            title = "Orthodoxy",
            creator = "G. K. Chesterton (1874–1936)",
            summary = "Joyful, witty, and deeply philosophical defense of historic Christian faith, wonder, gratitude, and the adventure of the Apostles' Creed."
        ),
        gutenbergBook(
            gutenbergId = 1695,
            title = "The Everlasting Man & St. Francis of Assisi",
            creator = "G. K. Chesterton (1874–1936)",
            summary = "Luminous biography and Christian reflection celebrating St. Francis's joyous poverty, love of creation, and Gospel simplicity."
        ),
        gutenbergBook(
            gutenbergId = 16772,
            title = "The Story of a Soul (Autobiography of St. Thérèse)",
            creator = "Saint Thérèse of Lisieux (1873–1897)",
            summary = "Doctor of the Church St. Thérèse shares her 'Little Way' of childlike trust, everyday charity, and doing small things with extraordinary love."
        ),
        gutenbergBook(
            gutenbergId = 45791,
            title = "The Interior Castle (El Castillo Interior)",
            creator = "Saint Teresa of Ávila (1515–1582)",
            summary = "Seven spiritual mansions guiding the soul from initial prayer to transforming union with Christ—one of Christian mysticism's greatest treasures."
        ),
        gutenbergBook(
            gutenbergId = 8120,
            title = "The Life of St. Teresa of Jesus",
            creator = "Saint Teresa of Ávila (1515–1582)",
            summary = "St. Teresa's candid, warm, and encouraging autobiography on perseverance in prayer, friendship with Jesus, and reforming Carmelite life."
        ),
        gutenbergBook(
            gutenbergId = 5436,
            title = "Introduction to the Devout Life",
            creator = "Saint Francis de Sales (1567–1622)",
            summary = "Gentle, practical manual showing how laypeople, parents, workers, and families can grow in holiness right in the middle of everyday life."
        ),
        gutenbergBook(
            gutenbergId = 17897,
            title = "The Little Flowers of Saint Francis (Fioretti)",
            creator = "14th-Century Franciscan Chroniclers",
            summary = "Beloved stories of St. Francis of Assisi preaching to the birds, taming the wolf of Gubbio, and discovering perfect joy with Brother Leo."
        ),
        gutenbergBook(
            gutenbergId = 43456,
            title = "Dark Night of the Soul (La Noche Oscura)",
            creator = "Saint John of the Cross (1542–1591)",
            summary = "Poetic spiritual classic teaching steadfast hope and pure love of God even when prayer feels dry or life passes through trials."
        ),
        gutenbergBook(
            gutenbergId = 10940,
            title = "The Practice of the Presence of God",
            creator = "Brother Lawrence of the Resurrection (1614–1691)",
            summary = "Simple, radiant conversations and letters from a humble monastery kitchen brother who turned washing dishes into joyful prayer."
        ),
        gutenbergBook(
            gutenbergId = 52958,
            title = "Revelations of Divine Love",
            creator = "Julian of Norwich (1343–c. 1416)",
            summary = "Comforting contemplations on God's boundless tenderness—'All shall be well, and all shall be well, and all manner of thing shall be well.'"
        ),
        gutenbergBook(
            gutenbergId = 26415,
            title = "The Rule of Saint Benedict",
            creator = "Saint Benedict of Nursia (480–547)",
            summary = "Foundational Christian guide to balanced prayer, honest manual work (Ora et Labora), hospitality to every guest, and peaceful community."
        ),
        gutenbergBook(
            gutenbergId = 22092,
            title = "The Spiritual Exercises of St. Ignatius of Loyola",
            creator = "Saint Ignatius of Loyola (1491–1556)",
            summary = "Classic retreat meditations on discernment of spirits, praying with the Gospels, and finding God in all things."
        ),
        gutenbergBook(
            gutenbergId = 1581,
            title = "The Holy Bible — Douay-Rheims Catholic Edition",
            creator = "Translated from the Latin Vulgate (Challoner Revision)",
            summary = "Complete historic Catholic English Bible including all 73 Old & New Testament books—ready to read inside Sacred Light or save offline."
        ),
        gutenbergBook(
            gutenbergId = 10,
            title = "The King James Bible (Complete Public Domain Text)",
            creator = "1611 Authorized Translation",
            summary = "Complete Old and New Testament literary classic formatted for fast in-app reading and offline storage."
        ),
        gutenbergBook(
            gutenbergId = 18269,
            title = "Pensées (Thoughts on Christian Faith)",
            creator = "Blaise Pascal (1623–1662)",
            summary = "Mathematician and devout Catholic Blaise Pascal reflects on human wonder, reason, humility, and the loving heart of Jesus Christ."
        ),
        gutenbergBook(
            gutenbergId = 22088,
            title = "Apologia Pro Vita Sua",
            creator = "Saint John Henry Newman (1801–1890)",
            summary = "Cardinal Newman's eloquent spiritual defense of conscience, Church history, and truth—written with luminous clarity and charity."
        ),
        gutenbergBook(
            gutenbergId = 14820,
            title = "The Dialogue of Saint Catherine of Siena",
            creator = "Saint Catherine of Siena (1347–1380)",
            summary = "Doctor of the Church St. Catherine shares profound conversations with God the Father on mercy, truth, and serving neighbors."
        ),
        gutenbergBook(
            gutenbergId = 29728,
            title = "La Santa Biblia — Reina-Valera Clásica (Español)",
            creator = "Casiodoro de Reina y Cipriano de Valera",
            summary = "Edición histórica completa de la Biblia en Español de dominio público en Project Gutenberg con lectura directa dentro de la app."
        ),
        gutenbergBook(
            gutenbergId = 16625,
            title = "Las Moradas (El Castillo Interior — Español)",
            creator = "Santa Teresa de Jesús (1515–1582)",
            summary = "Obra maestra en Español original de Santa Teresa de Ávila sobre el camino interior de la oración y la amistad con Dios."
        ),
        archiveBook(
            identifier = "truedevotiontobl00grig",
            title = "True Devotion to the Blessed Virgin Mary",
            creator = "Saint Louis-Marie Grignion de Montfort (1673–1716)",
            summary = "Classic Marian spiritual treatise teaching total consecration to Jesus Christ through the tender maternal care of Holy Mother Mary."
        ),
        archiveBook(
            identifier = "gloriesofmary00liguuoft",
            title = "The Glories of Mary (Las Glorias de María)",
            creator = "Saint Alphonsus Maria de Liguori (1696–1787)",
            summary = "Doctor of the Church St. Alphonsus meditates phrase-by-phrase on the Salve Regina, Marian feasts, and Christian mercy."
        ),
        archiveBook(
            identifier = "catechismofcounc00cathuoft",
            title = "The Catechism of the Council of Trent",
            creator = "Roman Catechism (1566 Public Domain Edition)",
            summary = "Clear, comprehensive exposition of the Apostles' Creed, the Seven Sacraments, the Ten Commandments, and the Lord's Prayer."
        ),
        archiveBook(
            identifier = "livesofsaints01butl",
            title = "Butler's Lives of the Saints (Classic Compendium)",
            creator = "Rev. Alban Butler (1710–1773)",
            summary = "Treasury of historical saint biographies organized across the liturgical calendar with historical notes and reflections."
        ),
        archiveBook(
            identifier = "dolorouspassiono00emme",
            title = "The Dolorous Passion of Our Lord Jesus Christ",
            creator = "Blessed Anne Catherine Emmerich (1774–1824)",
            summary = "Moving Lenten meditations on the love and sacrifice of Jesus Christ, recorded from the contemplations of Blessed Anne Catherine Emmerich."
        ),
        archiveBook(
            identifier = "earlychristianwr00stan",
            title = "Writings of the Apostolic & Early Church Fathers",
            creator = "St. Clement, St. Ignatius of Antioch, St. Polycarp & Didache",
            summary = "First- and second-century Christian letters, prayers, and the Didache showing the living faith of the early Church."
        ),
        archiveBook(
            identifier = "secretsofrosary00grig",
            title = "The Secret of the Rosary (El Secreto del Rosario)",
            creator = "Saint Louis de Montfort (1673–1716)",
            summary = "Fifty inspiring roses on praying the Holy Rosary attentively with Scripture, peace, and devotion."
        ),
        archiveBook(
            identifier = "baltimorecatechi00cath",
            title = "The Baltimore Catechism (Illustrated Family Edition)",
            creator = "Third Plenary Council of Baltimore (Public Domain)",
            summary = "Clear question-and-answer Catholic faith lessons cherished by families and homeschoolers for generations."
        )
    )

    private fun gutenbergBook(
        gutenbergId: Int,
        title: String,
        creator: String,
        summary: String
    ): PublicDomainItem {
        val cover = "https://www.gutenberg.org/cache/epub/$gutenbergId/pg$gutenbergId.cover.medium.jpg"
        return PublicDomainItem(
            id = "pg_$gutenbergId",
            source = ResearchSource.PROJECT_GUTENBERG,
            title = title,
            creator = creator,
            summary = summary,
            pageUrl = "https://www.gutenberg.org/ebooks/$gutenbergId",
            thumbnailUrl = cover,
            downloads = listOf(
                DownloadableAsset("EPUB", "EPUB", "https://www.gutenberg.org/ebooks/$gutenbergId.epub3.images"),
                DownloadableAsset("TXT", "TXT", "https://www.gutenberg.org/cache/epub/$gutenbergId/pg$gutenbergId.txt"),
                DownloadableAsset("HTML", "HTML", "https://www.gutenberg.org/cache/epub/$gutenbergId/pg$gutenbergId-images.html")
            )
        )
    }

    private fun archiveBook(
        identifier: String,
        title: String,
        creator: String,
        summary: String
    ): PublicDomainItem {
        val cover = "https://archive.org/services/img/$identifier"
        return PublicDomainItem(
            id = "ia_$identifier",
            source = ResearchSource.INTERNET_ARCHIVE,
            title = title,
            creator = creator,
            summary = summary,
            pageUrl = "https://archive.org/details/$identifier",
            thumbnailUrl = cover,
            downloads = listOf(
                DownloadableAsset("TXT", "TXT", "https://archive.org/download/$identifier/${identifier}_djvu.txt"),
                DownloadableAsset("EPUB", "EPUB", "https://archive.org/download/$identifier/$identifier.epub"),
                DownloadableAsset("PDF", "PDF", "https://archive.org/download/$identifier/$identifier.pdf")
            )
        )
    }

    fun loadAllCuratedAndDiscoveredBooks(context: Context): List<PublicDomainItem> {
        val discovered = loadDiscoveredCatalog(context)
        val seen = linkedMapOf<String, PublicDomainItem>()
        // Keep newest discovered Christian/Catholic books + all curated classics
        discovered.forEach { seen[it.id] = it }
        curatedChristianCatholicBooks.forEach { seen.putIfAbsent(it.id, it) }
        return seen.values.toList()
    }

    /**
     * Fetches newly discovered Christian & Catholic books from Gutenberg.org & Archive.org
     * (rotating topics each time / week) and appends them permanently to the user's catalog!
     */
    suspend fun discoverMoreChristianCatholicBooks(
        context: Context,
        isSpanish: Boolean
    ): List<PublicDomainItem> = withContext(Dispatchers.IO) {
        val rotatingQueries = if (isSpanish) {
            listOf(
                "catolico santos",
                "cristianismo teologia",
                "virgen maria rosario",
                "biblia evangelio",
                "san agustin santo tomas"
            )
        } else {
            listOf(
                "catholic saints devotion",
                "christian classics theology",
                "blessed virgin mary rosary",
                "church fathers gospel",
                "mystical theology prayer"
            )
        }
        val existing = loadDiscoveredCatalog(context)
        val pick = rotatingQueries[(existing.size / 4) % rotatingQueries.size]
        val gutenbergHits = runCatching {
            PublicDomainResearchService.searchAll(pick, isSpanish, ResearchSource.PROJECT_GUTENBERG)
        }.getOrDefault(emptyList())
        val archiveHits = runCatching {
            PublicDomainResearchService.searchAll(pick, isSpanish, ResearchSource.INTERNET_ARCHIVE)
        }.getOrDefault(emptyList())

        val combined = linkedMapOf<String, PublicDomainItem>()
        (gutenbergHits.take(4) + archiveHits.take(4) + existing).forEach { item ->
            combined.putIfAbsent(item.id, item)
        }
        val updatedDiscovered = combined.values.take(60)
        saveDiscoveredCatalog(context, updatedDiscovered)
        loadAllCuratedAndDiscoveredBooks(context)
    }

    private fun loadDiscoveredCatalog(context: Context): List<PublicDomainItem> {
        val file = File(context.filesDir, DISCOVERED_CATALOG_FILE)
        if (!file.exists()) return emptyList()
        return runCatching {
            val arr = JSONArray(file.readText(Charsets.UTF_8))
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val dArr = o.optJSONArray("downloads") ?: JSONArray()
                    val downloads = buildList {
                        for (j in 0 until dArr.length()) {
                            val d = dArr.optJSONObject(j) ?: continue
                            add(DownloadableAsset(d.optString("label"), d.optString("format"), d.optString("url")))
                        }
                    }
                    val src = runCatching { ResearchSource.valueOf(o.optString("source")) }
                        .getOrDefault(ResearchSource.PROJECT_GUTENBERG)
                    add(
                        PublicDomainItem(
                            id = o.optString("id"),
                            source = src,
                            title = o.optString("title"),
                            creator = o.optString("creator"),
                            summary = o.optString("summary"),
                            pageUrl = o.optString("pageUrl"),
                            thumbnailUrl = o.optString("thumbnailUrl").takeIf { it.isNotBlank() },
                            downloads = downloads
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun saveDiscoveredCatalog(context: Context, items: List<PublicDomainItem>) {
        runCatching {
            val arr = JSONArray()
            items.forEach { item ->
                val dArr = JSONArray()
                item.downloads.forEach { d ->
                    dArr.put(JSONObject().apply {
                        put("label", d.label)
                        put("format", d.format)
                        put("url", d.url)
                    })
                }
                arr.put(JSONObject().apply {
                    put("id", item.id)
                    put("source", item.source.name)
                    put("title", item.title)
                    put("creator", item.creator)
                    put("summary", item.summary)
                    put("pageUrl", item.pageUrl)
                    put("thumbnailUrl", item.thumbnailUrl ?: "")
                    put("downloads", dArr)
                })
            }
            File(context.filesDir, DISCOVERED_CATALOG_FILE).writeText(arr.toString(), Charsets.UTF_8)
        }
    }

    // ==================== IN-APP SAVED OFFLINE EBOOK LIBRARY ====================

    fun loadSavedEbooks(context: Context): List<SavedInAppEbook> {
        val file = File(context.filesDir, SAVED_INDEX_FILE)
        if (!file.exists()) return emptyList()
        return runCatching {
            parseSavedIndexJson(file.readText(Charsets.UTF_8))
                .filter { File(ebooksDir(context), it.localFileName).exists() }
        }.getOrDefault(emptyList())
    }

    private fun ebooksDir(context: Context): File =
        File(context.filesDir, SAVED_EBOOKS_DIR).apply { mkdirs() }

    private fun persistSavedIndex(context: Context, records: List<SavedInAppEbook>) {
        runCatching {
            File(context.filesDir, SAVED_INDEX_FILE)
                .writeText(serializeSavedIndexJson(records), Charsets.UTF_8)
        }
    }

    fun deleteSavedEbook(context: Context, bookId: String): List<SavedInAppEbook> {
        val existing = loadSavedEbooks(context)
        val target = existing.firstOrNull { it.id == bookId }
        if (target != null) {
            runCatching { File(ebooksDir(context), target.localFileName).delete() }
        }
        val updated = existing.filterNot { it.id == bookId }
        persistSavedIndex(context, updated)
        return updated
    }

    fun updateLastChapter(context: Context, bookId: String, chapterIndex: Int) {
        val existing = loadSavedEbooks(context)
        if (existing.none { it.id == bookId }) return
        val updated = existing.map {
            if (it.id == bookId) it.copy(lastChapterIndex = chapterIndex) else it
        }
        persistSavedIndex(context, updated)
    }

    fun savedFileFor(context: Context, record: SavedInAppEbook): File =
        File(ebooksDir(context), record.localFileName)

    /**
     * Picks the best in-app viewable ebook asset (preferring TXT -> EPUB -> HTML -> PDF for crisp
     * reflowable reading, or honoring an explicitly requested asset!).
     */
    fun pickBestReadableAsset(item: PublicDomainItem, preferredFormat: String? = null): DownloadableAsset? {
        if (preferredFormat != null) {
            item.downloads.firstOrNull { it.format.equals(preferredFormat, ignoreCase = true) }?.let { return it }
        }
        val order = listOf("TXT", "EPUB", "HTML", "PDF")
        for (fmt in order) {
            item.downloads.firstOrNull { it.format.equals(fmt, ignoreCase = true) }?.let { return it }
        }
        return item.downloads.firstOrNull()
    }

    /**
     * Downloads an ebook directly into app-private storage (`filesDir/saved_ebooks/`) so the user
     * can read it 100% offline anytime inside Sacred Light's dedicated viewer.
     */
    suspend fun downloadAndStoreBookInApp(
        context: Context,
        item: PublicDomainItem,
        preferredAsset: DownloadableAsset? = null
    ): Result<SavedInAppEbook> = withContext(Dispatchers.IO) {
        runCatching {
            val candidates = buildList {
                if (preferredAsset != null) add(preferredAsset)
                item.downloads.filter {
                    it.format.uppercase() in setOf("TXT", "EPUB", "PDF", "HTML") && it != preferredAsset
                }.forEach { add(it) }
            }
            if (candidates.isEmpty()) error("No downloadable ebook format available for this title.")

            var downloadedBytes: ByteArray? = null
            var chosenFormat = "TXT"
            for (asset in candidates) {
                val bytes = downloadBytesWithRedirects(asset.url)
                if (bytes != null && bytes.size > 256) {
                    downloadedBytes = bytes
                    chosenFormat = asset.format.uppercase()
                    break
                }
            }
            val finalBytes = downloadedBytes
                ?: error("Could not reach ${item.source.labelEn} right now. Check your connection or try another format.")

            val ext = chosenFormat.lowercase()
            val safeId = item.id.replace(Regex("[^A-Za-z0-9_-]"), "_").take(48)
            val fileName = "${safeId}.$ext"
            val targetFile = File(ebooksDir(context), fileName)
            targetFile.writeBytes(finalBytes)

            val record = SavedInAppEbook(
                id = item.id,
                title = item.title,
                creator = item.creator,
                sourceLabel = item.source.labelEn,
                format = chosenFormat,
                localFileName = fileName,
                thumbnailUrl = item.thumbnailUrl,
                sourcePageUrl = item.pageUrl,
                savedEpochMs = System.currentTimeMillis(),
                sizeBytes = finalBytes.size.toLong()
            )
            val existing = loadSavedEbooks(context).filterNot { it.id == item.id }
            persistSavedIndex(context, listOf(record) + existing)
            record
        }
    }

    /**
     * Loads a book for the dedicated in-app viewer:
     *  - If already saved inside the app, opens instantly 100% offline!
     *  - Otherwise streams/downloads to a temporary cache file (and user can tap "Save in App" anytime inside the viewer!).
     */
    suspend fun loadBookForViewer(
        context: Context,
        item: PublicDomainItem,
        preferredAsset: DownloadableAsset? = null
    ): LoadedEbookContent = withContext(Dispatchers.IO) {
        val existingSaved = loadSavedEbooks(context).firstOrNull { it.id == item.id }
        if (existingSaved != null && (preferredAsset == null || existingSaved.format.equals(preferredAsset.format, ignoreCase = true))) {
            val file = savedFileFor(context, existingSaved)
            if (file.exists()) {
                return@withContext decodeLocalFile(file, existingSaved.format, existingSaved)
            }
        }

        // Stream/fetch into temporary viewer cache
        val candidates = buildList {
            if (preferredAsset != null) add(preferredAsset)
            item.downloads.filter {
                it.format.uppercase() in setOf("TXT", "EPUB", "PDF", "HTML") && it != preferredAsset
            }.forEach { add(it) }
        }
        for (asset in candidates) {
            val bytes = downloadBytesWithRedirects(asset.url) ?: continue
            if (bytes.size < 256) continue
            val fmt = asset.format.uppercase()
            val tempFile = File(context.cacheDir, "viewer_tmp_${item.id.hashCode()}.${fmt.lowercase()}")
            tempFile.writeBytes(bytes)
            val decoded = decodeLocalFile(tempFile, fmt, existingSaved)
            if (decoded !is LoadedEbookContent.Error) {
                return@withContext decoded
            }
        }

        // Offline graceful fallback summary chapter so user can still read details even offline!
        LoadedEbookContent.TextBook(
            format = "OFFLINE SUMMARY",
            chapters = listOf(
                EbookChapter(
                    title = item.title,
                    body = "${item.title}\nBy ${item.creator}\nSource: ${item.source.labelEn}\n\n${item.summary}\n\nConnect to the internet and tap “Save in App (Offline)” to store the complete EPUB, TXT, HTML, or PDF inside Sacred Light for permanent offline reading."
                )
            ),
            savedRecord = existingSaved
        )
    }

    fun loadSavedBookForViewer(context: Context, record: SavedInAppEbook): LoadedEbookContent {
        val file = savedFileFor(context, record)
        if (!file.exists()) {
            return LoadedEbookContent.Error("Saved ebook file not found on device.")
        }
        return decodeLocalFile(file, record.format, record)
    }

    private fun decodeLocalFile(
        file: File,
        format: String,
        savedRecord: SavedInAppEbook?
    ): LoadedEbookContent {
        return runCatching {
            when (format.uppercase()) {
                "PDF" -> {
                    val pfd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
                    val count = PdfRenderer(pfd).use { it.pageCount }
                    pfd.close()
                    if (count <= 0) {
                        LoadedEbookContent.Error("This PDF has no renderable pages.")
                    } else {
                        LoadedEbookContent.PdfBook(file = file, pageCount = count, savedRecord = savedRecord)
                    }
                }
                "EPUB" -> {
                    val chapters = parseEpubChapters(file)
                    if (chapters.isEmpty()) {
                        LoadedEbookContent.Error("Could not extract readable chapters from this EPUB.")
                    } else {
                        LoadedEbookContent.TextBook("EPUB", chapters, savedRecord)
                    }
                }
                "HTML" -> {
                    val prose = stripHtmlToReadableProse(file.readText(Charsets.UTF_8))
                    val chapters = splitLongTextIntoChapters(prose, file.nameWithoutExtension)
                    LoadedEbookContent.TextBook("HTML", chapters, savedRecord)
                }
                else -> {
                    val text = file.readText(Charsets.UTF_8)
                    val chapters = splitLongTextIntoChapters(text, file.nameWithoutExtension)
                    LoadedEbookContent.TextBook("TXT", chapters, savedRecord)
                }
            }
        }.getOrElse { e ->
            Log.w(EBOOK_TAG, "Decode failed for $format: ${e.message}")
            LoadedEbookContent.Error("Unable to open $format file: ${e.localizedMessage ?: "unsupported structure"}")
        }
    }

    /**
     * Native zero-dependency EPUB reader: walks the EPUB ZIP archive, extracts XHTML/HTML content
     * documents in reading order, strips markup & decodes HTML entities cleanly into readable chapters!
     */
    fun parseEpubChapters(file: File): List<EbookChapter> {
        val entries = mutableListOf<Pair<String, String>>()
        ZipInputStream(FileInputStream(file)).use { zis ->
            var entry = zis.nextEntry
            while (entry != null) {
                val lower = entry.name.lowercase()
                if (!entry.isDirectory &&
                    (lower.endsWith(".xhtml") || lower.endsWith(".html") || lower.endsWith(".htm")) &&
                    !lower.contains("toc") && !lower.contains("nav")
                ) {
                    val raw = zis.bufferedReader(Charsets.UTF_8).readText()
                    val clean = stripHtmlToReadableProse(raw)
                    if (clean.length > 80) {
                        val titleMatch = Regex("<(?:h1|h2|title)[^>]*>(.*?)</(?:h1|h2|title)>", setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL))
                            .find(raw)?.groupValues?.getOrNull(1)
                            ?.let { stripHtmlToReadableProse(it).take(72) }
                            ?.takeIf { it.isNotBlank() }
                            ?: "Section ${entries.size + 1}"
                        entries.add(titleMatch to clean)
                    }
                }
                zis.closeEntry()
                entry = zis.nextEntry
            }
        }
        return entries.sortedBy { it.first.startsWith("Section").toString() }
            .mapIndexed { idx, (title, body) ->
                EbookChapter(
                    title = title.ifBlank { "Chapter ${idx + 1}" },
                    body = body
                )
            }
    }

    fun stripHtmlToReadableProse(html: String): String {
        return html
            .replace(Regex("(?is)<(script|style|head)[^>]*>.*?</(script|style|head)>"), " ")
            .replace(Regex("(?i)<(?:p|div|br|h1|h2|h3|h4|li|tr)[^>]*>"), "\n\n")
            .replace(Regex("<[^>]+>"), "")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&apos;", "'")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&mdash;", "—")
            .replace("&ndash;", "–")
            .replace(Regex("[ \\t]+"), " ")
            .replace(Regex("\\n{3,}"), "\n\n")
            .trim()
    }

    fun splitLongTextIntoChapters(rawText: String, fallbackTitle: String): List<EbookChapter> {
        val cleaned = rawText
            .replace("\r\n", "\n")
            .replace(Regex("\\n{3,}"), "\n\n")
            .trim()
        if (cleaned.isBlank()) return emptyList()

        // Split into comfortable ~3,800-character reading pages/chapters on paragraph boundaries
        val paragraphs = cleaned.split("\n\n")
        val chapters = mutableListOf<EbookChapter>()
        val buf = StringBuilder()
        var pageNum = 1
        for (para in paragraphs) {
            if (buf.length + para.length > 3800 && buf.isNotEmpty()) {
                chapters.add(EbookChapter("Part $pageNum", buf.toString().trim()))
                buf.clear()
                pageNum++
            }
            buf.append(para).append("\n\n")
        }
        if (buf.isNotBlank()) {
            chapters.add(
                EbookChapter(
                    title = if (chapters.isEmpty()) fallbackTitle else "Part $pageNum",
                    body = buf.toString().trim()
                )
            )
        }
        return chapters
    }

    suspend fun renderPdfPageBitmap(file: File, pageIndex: Int, targetWidthPx: Int = 1100): Bitmap? =
        withContext(Dispatchers.IO) {
            runCatching {
                ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
                    PdfRenderer(pfd).use { renderer ->
                        if (pageIndex !in 0 until renderer.pageCount) return@withContext null
                        renderer.openPage(pageIndex).use { page ->
                            val scale = targetWidthPx.toFloat() / page.width.coerceAtLeast(1).toFloat()
                            val w = targetWidthPx.coerceIn(400, 1600)
                            val h = (page.height * scale).toInt().coerceIn(400, 2400)
                            val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                            bmp.eraseColor(Color.WHITE)
                            page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                            bmp
                        }
                    }
                }
            }.getOrNull()
        }

    private fun downloadBytesWithRedirects(startUrl: String, maxHops: Int = 4): ByteArray? {
        var currentUrl = startUrl
        repeat(maxHops) {
            var conn: HttpURLConnection? = null
            try {
                conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                    instanceFollowRedirects = true
                    connectTimeout = 10_000
                    readTimeout = 18_000
                    setRequestProperty("User-Agent", "SacredLightAndroidApp/24.0 (Educational Ebook Reader)")
                }
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location") ?: return null
                    currentUrl = URL(URL(currentUrl), loc).toString()
                } else if (code in 200..299) {
                    return conn.inputStream.use { input ->
                        // Cap single ebook file at 25 MB for smooth mobile memory safety
                        val out = java.io.ByteArrayOutputStream()
                        val buf = ByteArray(16384)
                        var total = 0
                        var n = input.read(buf)
                        while (n >= 0 && total < 25 * 1024 * 1024) {
                            out.write(buf, 0, n)
                            total += n
                            n = input.read(buf)
                        }
                        out.toByteArray()
                    }
                } else {
                    return null
                }
            } catch (e: Exception) {
                Log.w(EBOOK_TAG, "Download error for $currentUrl: ${e.message}")
                return null
            } finally {
                conn?.disconnect()
            }
        }
        return null
    }

    fun serializeSavedIndexJson(records: List<SavedInAppEbook>): String {
        val arr = JSONArray()
        records.forEach { r ->
            arr.put(JSONObject().apply {
                put("id", r.id)
                put("title", r.title)
                put("creator", r.creator)
                put("sourceLabel", r.sourceLabel)
                put("format", r.format)
                put("localFileName", r.localFileName)
                put("thumbnailUrl", r.thumbnailUrl ?: "")
                put("sourcePageUrl", r.sourcePageUrl)
                put("savedEpochMs", r.savedEpochMs)
                put("sizeBytes", r.sizeBytes)
                put("lastChapterIndex", r.lastChapterIndex)
            })
        }
        return arr.toString()
    }

    fun parseSavedIndexJson(raw: String): List<SavedInAppEbook> {
        if (raw.isBlank()) return emptyList()
        val arr = JSONArray(raw)
        return buildList {
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                add(
                    SavedInAppEbook(
                        id = o.optString("id"),
                        title = o.optString("title"),
                        creator = o.optString("creator"),
                        sourceLabel = o.optString("sourceLabel"),
                        format = o.optString("format", "TXT"),
                        localFileName = o.optString("localFileName"),
                        thumbnailUrl = o.optString("thumbnailUrl").takeIf { it.isNotBlank() },
                        sourcePageUrl = o.optString("sourcePageUrl"),
                        savedEpochMs = o.optLong("savedEpochMs", 0L),
                        sizeBytes = o.optLong("sizeBytes", 0L),
                        lastChapterIndex = o.optInt("lastChapterIndex", 0)
                    )
                )
            }
        }
    }

    fun formatFileSize(bytes: Long): String = when {
        bytes < 1024 -> "$bytes B"
        bytes < 1024 * 1024 -> "${bytes / 1024} KB"
        else -> String.format(java.util.Locale.US, "%.1f MB", bytes / (1024.0 * 1024.0))
    }
}

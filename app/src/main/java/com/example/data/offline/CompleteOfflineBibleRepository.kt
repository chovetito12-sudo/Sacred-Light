package com.example.data.offline

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.zip.GZIPInputStream

/**
 * Catalog descriptor for each 100% complete offline Bible / sacred volume bundled in
 * `assets/bibles/` (gzipped JSON). Every edition below contains ALL books, ALL chapters,
 * and ALL verses offline with zero network dependency.
 */
data class CompleteOfflineBibleEdition(
    val id: String,
    val assetFile: String,
    val code: String,
    val titleEn: String,
    val titleEs: String,
    val languageLabel: String,
    val bookCount: Int,
    val chapterCount: Int,
    val verseCount: Int,
    val traditionNoteEn: String,
    val traditionNoteEs: String
)

data class OfflineBibleBook(
    val index: Int,
    val name: String,
    val chapters: List<List<String>>
) {
    val chapterCount: Int get() = chapters.size
}

data class CompleteOfflineBible(
    val edition: CompleteOfflineBibleEdition,
    val books: List<OfflineBibleBook>
) {
    val totalChapters: Int get() = books.sumOf { it.chapters.size }
    val totalVerses: Int get() = books.sumOf { b -> b.chapters.sumOf { it.size } }
}

data class OfflineBibleSearchHit(
    val bookIndex: Int,
    val bookName: String,
    val chapterNumber: Int,
    val verseNumber: Int,
    val verseText: String
) {
    val reference: String get() = "$bookName $chapterNumber:$verseNumber"
}

object CompleteOfflineBibleRepository {

    val editions: List<CompleteOfflineBibleEdition> = listOf(
        CompleteOfflineBibleEdition(
            id = "bsb",
            assetFile = "bibles/bsb.json.gz",
            code = "BSB",
            titleEn = "Berean Standard Bible (Modern English)",
            titleEs = "Biblia Estándar Bereana (Inglés Moderno)",
            languageLabel = "English",
            bookCount = 66,
            chapterCount = 1189,
            verseCount = 31086,
            traditionNoteEn = "Complete 66-book modern clear English Bible (CC0 Public Domain).",
            traditionNoteEs = "Biblia completa de 66 libros en inglés moderno claro (Dominio Público)."
        ),
        CompleteOfflineBibleEdition(
            id = "cpdv",
            assetFile = "bibles/cpdv.json.gz",
            code = "CPDV",
            titleEn = "Catholic Public Domain Version (73 Books)",
            titleEs = "Biblia Católica Moderna en Inglés (73 Libros)",
            languageLabel = "English (Catholic)",
            bookCount = 73,
            chapterCount = 1334,
            verseCount = 35812,
            traditionNoteEn = "Complete 73-book Catholic canon including Tobit, Judith, Wisdom, Sirach, Baruch, 1 & 2 Maccabees.",
            traditionNoteEs = "Canon católico completo de 73 libros incluyendo Tobías, Judit, Sabiduría, Eclesiástico, Baruc y Macabeos."
        ),
        CompleteOfflineBibleEdition(
            id = "kjv",
            assetFile = "bibles/kjv.json.gz",
            code = "KJV",
            titleEn = "King James Version (Classic 1769)",
            titleEs = "King James Version (Clásica Inglés)",
            languageLabel = "English",
            bookCount = 66,
            chapterCount = 1189,
            verseCount = 31102,
            traditionNoteEn = "Complete classic 66-book English Bible beloved for centuries of poetry and devotion.",
            traditionNoteEs = "Biblia clásica completa de 66 libros en inglés tradicional."
        ),
        CompleteOfflineBibleEdition(
            id = "drc",
            assetFile = "bibles/drc.json.gz",
            code = "DRA",
            titleEn = "Douay-Rheims Catholic Bible (73 Books)",
            titleEs = "Biblia Católica Douay-Rheims (73 Libros)",
            languageLabel = "English (Catholic)",
            bookCount = 73,
            chapterCount = 1334,
            verseCount = 35805,
            traditionNoteEn = "Historic 73-book English Catholic translation from the Latin Vulgate.",
            traditionNoteEs = "Traducción católica histórica de 73 libros desde la Vulgata Latina."
        ),
        CompleteOfflineBibleEdition(
            id = "asv",
            assetFile = "bibles/asv.json.gz",
            code = "ASV",
            titleEn = "American Standard Version (Literal)",
            titleEs = "American Standard Version (Literal)",
            languageLabel = "English",
            bookCount = 66,
            chapterCount = 1189,
            verseCount = 31086,
            traditionNoteEn = "Complete 66-book word-for-word study Bible in English.",
            traditionNoteEs = "Biblia completa de 66 libros de traducción literal para estudio."
        ),
        CompleteOfflineBibleEdition(
            id = "bbe",
            assetFile = "bibles/bbe.json.gz",
            code = "BBE",
            titleEn = "Bible in Basic English (Easy Reading)",
            titleEs = "Biblia en Inglés Sencillo (Fácil Lectura)",
            languageLabel = "English (Simple)",
            bookCount = 66,
            chapterCount = 1189,
            verseCount = 31086,
            traditionNoteEn = "Complete 66-book Bible written in clear, gentle everyday vocabulary ideal for families & youth.",
            traditionNoteEs = "Biblia completa de 66 libros en vocabulario claro, ideal para familias y jóvenes."
        ),
        CompleteOfflineBibleEdition(
            id = "spaplatense",
            assetFile = "bibles/spaplatense.json.gz",
            code = "BPL",
            titleEn = "Biblia Platense Católica (73 Books Spanish)",
            titleEs = "Biblia Platense Católica (73 Libros Completa)",
            languageLabel = "Español (Católica)",
            bookCount = 73,
            chapterCount = 1334,
            verseCount = 35791,
            traditionNoteEn = "Complete 73-book Catholic Spanish Bible translated by Msgr. Juan Straubinger.",
            traditionNoteEs = "Biblia católica completa de 73 libros en español (Mons. Juan Straubinger), 100% offline."
        ),
        CompleteOfflineBibleEdition(
            id = "sparv",
            assetFile = "bibles/sparv.json.gz",
            code = "RVR",
            titleEn = "Reina-Valera 1909 (Complete Spanish)",
            titleEs = "Reina-Valera 1909 (66 Libros Completa)",
            languageLabel = "Español",
            bookCount = 66,
            chapterCount = 1189,
            verseCount = 31084,
            traditionNoteEn = "Complete 66-book classic Spanish Bible treasured across the Hispanic world.",
            traditionNoteEs = "Biblia clásica completa de 66 libros en español, disponible al 100% sin internet."
        ),
        CompleteOfflineBibleEdition(
            id = "vulgate",
            assetFile = "bibles/vulgate.json.gz",
            code = "VUL",
            titleEn = "Clementine Latin Vulgate (73 Books)",
            titleEs = "Vulgata Latina Clementina (73 Libros)",
            languageLabel = "Latina",
            bookCount = 73,
            chapterCount = 1334,
            verseCount = 35809,
            traditionNoteEn = "Complete 73-book historic Latin Bible of St. Jerome used in liturgy and scholarship for 1,600 years.",
            traditionNoteEs = "Biblia completa de 73 libros en latín de San Jerónimo, tesoro litúrgico de 1,600 años."
        ),
        CompleteOfflineBibleEdition(
            id = "greek_byz",
            assetFile = "bibles/greek_byz.json.gz",
            code = "GNT",
            titleEn = "Koine Greek New Testament (27 Books)",
            titleEs = "Nuevo Testamento Griego Koiné (27 Libros)",
            languageLabel = "Ελληνικά (Greek)",
            bookCount = 27,
            chapterCount = 260,
            verseCount = 7949,
            traditionNoteEn = "Complete original-language Koine Greek New Testament (Byzantine Majority Text).",
            traditionNoteEs = "Nuevo Testamento completo en griego koiné original (Texto Bizantino)."
        ),
        CompleteOfflineBibleEdition(
            id = "peshitta",
            assetFile = "bibles/peshitta.json.gz",
            code = "PES",
            titleEn = "Aramaic Peshitta New Testament (27 Books)",
            titleEs = "Peshitta Aramea Nuevo Testamento (27 Libros)",
            languageLabel = "ܣܘܪܝܝܐ (Aramaic)",
            bookCount = 27,
            chapterCount = 260,
            verseCount = 7956,
            traditionNoteEn = "Complete ancient Syriac-Aramaic New Testament closely related to the tongue spoken by Jesus.",
            traditionNoteEs = "Nuevo Testamento completo en arameo siríaco antiguo, lengua cercana a la que habló Jesús."
        ),
        CompleteOfflineBibleEdition(
            id = "bom",
            assetFile = "bibles/bom.json.gz",
            code = "BOM",
            titleEn = "The Book of Mormon (Complete 15 Books)",
            titleEs = "El Libro de Mormón (15 Libros Completo)",
            languageLabel = "English (LDS)",
            bookCount = 15,
            chapterCount = 239,
            verseCount = 6604,
            traditionNoteEn = "Complete 15-book public-domain text of The Book of Mormon (1 Nephi through Moroni).",
            traditionNoteEs = "Texto completo de los 15 libros del Libro de Mormón (1 Nefi hasta Moroni)."
        )
    )

    // Keep up to 2 parsed full Bibles in memory for instant chapter flips without bloating RAM
    private val cacheLock = Any()
    private val parsedCache = LinkedHashMap<String, CompleteOfflineBible>(4, 0.75f, true)

    fun editionById(id: String): CompleteOfflineBibleEdition =
        editions.firstOrNull { it.id == id } ?: editions.first()

    /**
     * Maps any of the 120 World Bible edition IDs to its closest complete bundled offline Bible.
     */
    fun closestCompleteIdFor(worldEditionId: String, isEs: Boolean): String {
        val lower = worldEditionId.lowercase()
        return when {
            "bom" in lower || "mormon" in lower || "lds" in lower -> "bom"
            "peshitta" in lower || "aramaic" in lower || lower.startsWith("ar_") -> "peshitta"
            "greek" in lower || "lxx" in lower || lower.startsWith("gr_") -> "greek_byz"
            "vulgate" in lower || "latin" in lower || lower.startsWith("la_") -> "vulgate"
            "straubinger" in lower || "platense" in lower || "jerusalen" in lower || "latinoamericana" in lower || "nacar" in lower -> "spaplatense"
            lower.startsWith("es_") -> "sparv"
            "dra" in lower || "douay" in lower || "challoner" in lower -> "drc"
            "cpdv" in lower || "nab" in lower || "rsvce" in lower || "nrsvce" in lower || "catholic" in lower -> "cpdv"
            "kjv" in lower -> "kjv"
            "asv" in lower || "nasb" in lower || "esv" in lower -> "asv"
            "bbe" in lower || "cev" in lower || "nirv" in lower || "gnt" in lower -> "bbe"
            isEs -> "spaplatense"
            else -> "bsb"
        }
    }

    suspend fun loadBible(context: Context, editionId: String): CompleteOfflineBible =
        withContext(Dispatchers.IO) {
            synchronized(cacheLock) {
                parsedCache[editionId]?.let { return@withContext it }
            }
            val edition = editionById(editionId)
            val jsonText = context.assets.open(edition.assetFile).use { raw ->
                GZIPInputStream(raw).use { gz ->
                    BufferedReader(InputStreamReader(gz, Charsets.UTF_8)).use { it.readText() }
                }
            }
            val root = JSONObject(jsonText)
            val booksArr = root.getJSONArray("books")
            val books = ArrayList<OfflineBibleBook>(booksArr.length())
            for (bIdx in 0 until booksArr.length()) {
                val bObj = booksArr.getJSONObject(bIdx)
                val bName = bObj.getString("n")
                val cArr = bObj.getJSONArray("c")
                val chapters = ArrayList<List<String>>(cArr.length())
                for (cIdx in 0 until cArr.length()) {
                    val vArr = cArr.getJSONArray(cIdx)
                    val verses = ArrayList<String>(vArr.length())
                    for (vIdx in 0 until vArr.length()) {
                        verses.add(vArr.getString(vIdx))
                    }
                    chapters.add(verses)
                }
                books.add(OfflineBibleBook(index = bIdx, name = bName, chapters = chapters))
            }
            val bible = CompleteOfflineBible(edition = edition, books = books)
            synchronized(cacheLock) {
                parsedCache[edition.id] = bible
                if (parsedCache.size > 2) {
                    val eldestKey = parsedCache.keys.firstOrNull { it != edition.id }
                    if (eldestKey != null) parsedCache.remove(eldestKey)
                }
            }
            bible
        }

    suspend fun searchBible(
        bible: CompleteOfflineBible,
        query: String,
        maxResults: Int = 60
    ): List<OfflineBibleSearchHit> = withContext(Dispatchers.Default) {
        val q = query.trim()
        if (q.length < 2) return@withContext emptyList()
        val hits = ArrayList<OfflineBibleSearchHit>(minOf(maxResults, 32))
        for (book in bible.books) {
            for ((cIdx, chapter) in book.chapters.withIndex()) {
                for ((vIdx, verse) in chapter.withIndex()) {
                    if (verse.contains(q, ignoreCase = true)) {
                        hits.add(
                            OfflineBibleSearchHit(
                                bookIndex = book.index,
                                bookName = book.name,
                                chapterNumber = cIdx + 1,
                                verseNumber = vIdx + 1,
                                verseText = verse
                            )
                        )
                        if (hits.size >= maxResults) return@withContext hits
                    }
                }
            }
        }
        hits
    }
}

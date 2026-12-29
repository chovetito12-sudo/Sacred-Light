package com.example.data.offline

import android.content.Context
import com.example.R
import com.example.data.model.ApparitionStatus
import com.example.data.model.CanonizationStatus
import com.example.data.model.ClassicalAnimatedStory
import com.example.data.model.ClassicalStoryScene
import com.example.data.model.CompendiumApparition
import com.example.data.model.CompendiumSaint
import com.example.data.model.NovenaGuide
import com.example.data.model.PanDirection
import com.example.data.model.PrayerCategory
import com.example.data.model.SacredPrayer
import com.example.data.model.SaintCategory
import com.example.data.museum.ManuscriptFolioPage
import com.example.data.museum.MuseumArtCategory
import com.example.ui.components.SacredNameOfGod
import java.io.File

// ==================== KIDS WEB APP EXPANSION MODELS ====================

data class KidsWebAppStory(
    val id: String,
    val testament: String,
    val badgeEmoji: String,
    val titleEn: String,
    val titleEs: String,
    val scripture: String,
    val summaryEn: String,
    val summaryEs: String,
    val storyEn: String,
    val storyEs: String,
    val memoryVerseEn: String,
    val memoryVerseEs: String,
    val kidPrayerEn: String,
    val kidPrayerEs: String
)

data class KidsWebAppAngel(
    val id: String,
    val group: String,
    val badgeEmoji: String,
    val nameEn: String,
    val nameEs: String,
    val meaningEn: String,
    val meaningEs: String,
    val scripture: String,
    val summaryEn: String,
    val summaryEs: String,
    val storyEn: String,
    val storyEs: String,
    val funFactEn: String,
    val funFactEs: String,
    val kidPrayerEn: String,
    val kidPrayerEs: String
)

data class KidsMegaQuizItem(
    val category: String,
    val questionEn: String,
    val questionEs: String,
    val optionsEn: List<String>,
    val optionsEs: List<String>,
    val answerIndex: Int,
    val factEn: String,
    val factEs: String
)

data class KidsMemoryCardItem(
    val id: String,
    val emoji: String,
    val labelEn: String,
    val labelEs: String
)

data class KidsMemoryDeck(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val cards: List<KidsMemoryCardItem>
)

data class KidsCreationDayItem(
    val day: Int,
    val icon: String,
    val labelEn: String,
    val labelEs: String
)

data class KidsScrambleWordItem(
    val word: String,
    val scrambled: String,
    val hintEn: String,
    val hintEs: String
)

data class KidsWordSearchPuzzle(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val words: List<String>,
    val grid: List<String>
)

data class KidsRiddleItem(
    val id: String,
    val clue1En: String,
    val clue1Es: String,
    val clue2En: String,
    val clue2Es: String,
    val optionsEn: List<String>,
    val optionsEs: List<String>,
    val answerIndex: Int
)

data class KidsVerseBuilderItem(
    val id: String,
    val ref: String,
    val beforeEn: String,
    val beforeEs: String,
    val missingEn: String,
    val missingEs: String,
    val afterEn: String,
    val afterEs: String,
    val choicesEn: List<String>,
    val choicesEs: List<String>
)

data class KidsStorySequencerItem(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val stepsEn: List<String>,
    val stepsEs: List<String>
)

data class KidsMazePuzzle(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val heroEmoji: String,
    val goalEmoji: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val grid: List<String>
)

data class KidsSymbolMatchItem(
    val id: String,
    val emoji: String,
    val personEn: String,
    val personEs: String,
    val symbolEn: String,
    val symbolEs: String
)

data class KidsKindnessTaskItem(
    val id: String,
    val labelEn: String,
    val labelEs: String
)

data class KidsWebAppPack(
    val stories: List<KidsWebAppStory> = emptyList(),
    val angels: List<KidsWebAppAngel> = emptyList(),
    val quiz: List<KidsMegaQuizItem> = emptyList(),
    val memoryDecks: List<KidsMemoryDeck> = emptyList(),
    val creationDays: List<KidsCreationDayItem> = emptyList(),
    val wordScramble: List<KidsScrambleWordItem> = emptyList(),
    val wordSearches: List<KidsWordSearchPuzzle> = emptyList(),
    val riddles: List<KidsRiddleItem> = emptyList(),
    val verseBuilders: List<KidsVerseBuilderItem> = emptyList(),
    val storySequencers: List<KidsStorySequencerItem> = emptyList(),
    val mazes: List<KidsMazePuzzle> = emptyList(),
    val symbolMatches: List<KidsSymbolMatchItem> = emptyList(),
    val kindnessTasks: List<KidsKindnessTaskItem> = emptyList()
)

/**
 * Loads all additive offline JSON catalogs synchronized from https://sacred-light.ai.studio/
 * bundled in `assets/offline_data/webapp_sync/`.
 *
 * Uses a zero-dependency pure-Kotlin JSON parser so it runs identically on Android devices
 * (via [AssetManager] after [init]) and inside pure JVM unit tests (via direct file fallback).
 */
object WebAppCatalogSyncLoader {

    private const val ASSET_DIR = "offline_data/webapp_sync"

    @Volatile
    private var appContext: Context? = null

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    private fun readAssetText(fileName: String): String? {
        appContext?.let { ctx ->
            runCatching {
                return ctx.assets.open("$ASSET_DIR/$fileName").bufferedReader(Charsets.UTF_8).use { it.readText() }
            }
        }
        val candidates = listOf(
            File("src/main/assets/$ASSET_DIR/$fileName"),
            File("app/src/main/assets/$ASSET_DIR/$fileName")
        )
        for (file in candidates) {
            if (file.exists() && file.isFile) {
                return runCatching { file.readText(Charsets.UTF_8) }.getOrNull()
            }
        }
        return null
    }

    internal fun readJsonArray(fileName: String): List<Any?> {
        val raw = readAssetText(fileName) ?: return emptyList()
        return runCatching {
            @Suppress("UNCHECKED_CAST")
            (SimpleJsonParser(raw).parseValue() as? List<Any?>) ?: emptyList()
        }.getOrDefault(emptyList())
    }

    internal fun readJsonObject(fileName: String): Map<String, Any?> {
        val raw = readAssetText(fileName) ?: return emptyMap()
        return runCatching {
            @Suppress("UNCHECKED_CAST")
            (SimpleJsonParser(raw).parseValue() as? Map<String, Any?>) ?: emptyMap()
        }.getOrDefault(emptyMap())
    }

    // ==================== ADDITIVE CATALOG LOADERS ====================

    val saintsDelta: List<CompendiumSaint> by lazy {
        readJsonArray("saints_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val nameEn = m.str("nameEn").ifBlank { return@mapNotNull null }
            val nameEs = m.str("nameEs").ifBlank { nameEn }
            val isMartyr = m.bool("isMartyr")
            val isFemale = m.bool("isFemale")
            val status = when (m.str("canonizationStatus").uppercase()) {
                "BEATIFIED", "BLESSED" -> CanonizationStatus.BEATIFIED
                "NON_CANONIZED", "VENERABLE", "SERVANT_OF_GOD" -> CanonizationStatus.NON_CANONIZED
                else -> CanonizationStatus.CANONIZED
            }
            val category = when (m.str("category").uppercase()) {
                "MARTYRS" -> SaintCategory.MARTYRS
                "APOSTLES_EARLY" -> SaintCategory.APOSTLES_EARLY
                "DOCTORS_MYSTICS" -> SaintCategory.DOCTORS_MYSTICS
                "AMERICAS_GLOBAL" -> SaintCategory.AMERICAS_GLOBAL
                "YOUTH_FAMILY" -> SaintCategory.YOUTH_FAMILY
                "MARIAN_VISIONARIES" -> SaintCategory.MARIAN_VISIONARIES
                else -> if (isMartyr) SaintCategory.MARTYRS else SaintCategory.AMERICAS_GLOBAL
            }
            val bioEn = m.str("bioEn")
            val bioEs = m.str("bioEs").ifBlank { bioEn }
            val titleEn = m.str("titleEn").ifBlank { "Witness of Faith" }
            val titleEs = m.str("titleEs").ifBlank { titleEn }
            val eraEn = m.str("eraPlaceEn").ifBlank { "Universal Church" }
            val eraEs = m.str("eraPlaceEs").ifBlank { eraEn }
            val slug = m.str("wikiSlug").ifBlank { nameEn.replace(" ", "_") }
            val artRes = when {
                isMartyr -> R.drawable.img_saint_martyrs_crown
                isFemale -> R.drawable.img_saint_therese_roses
                category == SaintCategory.APOSTLES_EARLY -> R.drawable.img_saint_peter_paul
                category == SaintCategory.DOCTORS_MYSTICS -> R.drawable.img_saint_patrick_bishop
                else -> R.drawable.img_saint_francis_assisi
            }
            CompendiumSaint(
                id = id,
                nameEn = nameEn,
                nameEs = nameEs,
                titleEn = titleEn,
                titleEs = titleEs,
                month = m.int("month", 1).coerceIn(1, 12),
                day = m.int("day", 1).coerceIn(1, 31),
                yearDied = m.int("yearDied", 0),
                eraPlaceEn = eraEn,
                eraPlaceEs = eraEs,
                isMartyr = isMartyr,
                isFemale = isFemale,
                category = category,
                patronageEn = m.str("patronageEn").ifBlank { "Faithful disciples & families" },
                patronageEs = m.str("patronageEs").ifBlank { "Fieles y familias" },
                bioEn = bioEn,
                bioEs = bioEs,
                animatedSceneEn = bioEn.take(220),
                animatedSceneEs = bioEs.take(220),
                quoteEn = m.str("quoteEn").ifBlank { "Walk in the light of Christ with courage and mercy." },
                quoteEs = m.str("quoteEs").ifBlank { "Camina en la luz de Cristo con valentía y misericordia." },
                artworkRes = artRes,
                wikiSlugEn = slug,
                wikiSlugEs = slug,
                canonizationStatus = status,
                artworkUrl = m.strOrNull("artworkUrl")
            )
        }
    }

    val apparitionsDelta: List<CompendiumApparition> by lazy {
        val artPool = listOf(
            R.drawable.img_classical_guadalupe_roses_1798052163654,
            R.drawable.img_classical_lourdes_grotto_1798052167724,
            R.drawable.img_classical_annunciation_1798037954451,
            R.drawable.img_classical_saints_communion_1798052165971,
            R.drawable.img_classical_good_shepherd_1798037955611
        )
        readJsonArray("apparitions_delta.json").mapIndexedNotNull { idx, item ->
            val m = item.asObj() ?: return@mapIndexedNotNull null
            val id = m.str("id").ifBlank { return@mapIndexedNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapIndexedNotNull null }
            val titleEs = m.str("titleEs").ifBlank { titleEn }
            val statusStr = m.str("status").uppercase()
            val status = if (statusStr.contains("APPROVED") || statusStr.contains("OFFICIAL")) {
                ApparitionStatus.OFFICIAL_APPROVED
            } else {
                ApparitionStatus.REPORTED_UNDER_DISCERNMENT
            }
            val slug = m.str("wikiSlug").ifBlank { titleEn.replace(" ", "_") }
            CompendiumApparition(
                id = id,
                titleEn = titleEn,
                titleEs = titleEs,
                locationEn = m.str("locationEn").ifBlank { "Global Shrine" },
                locationEs = m.str("locationEs").ifBlank { m.str("locationEn").ifBlank { "Santuario Global" } },
                year = m.int("year", 0),
                status = status,
                visionaryEn = m.str("visionaryEn").ifBlank { "Faithful witnesses" },
                visionaryEs = m.str("visionaryEs").ifBlank { m.str("visionaryEn").ifBlank { "Testigos fieles" } },
                summaryEn = m.str("summaryEn"),
                summaryEs = m.str("summaryEs").ifBlank { m.str("summaryEn") },
                messageEn = m.str("messageEn").ifBlank { "Pray with humility, hope, and compassion for the world." },
                messageEs = m.str("messageEs").ifBlank { "Ora con humildad, esperanza y compasión por el mundo." },
                quoteEn = m.str("quoteEn").ifBlank { "Peace and grace be with all who trust in God." },
                quoteEs = m.str("quoteEs").ifBlank { "La paz y la gracia acompañen a quienes confían en Dios." },
                artworkRes = artPool[idx % artPool.size],
                wikiSlugEn = slug,
                wikiSlugEs = slug
            )
        }
    }

    val angelsDelta: List<AngelCompendiumEntry> by lazy {
        val verifiedAngelArtPool = listOf(
            "https://commons.wikimedia.org/wiki/Special:FilePath/Six-winged_angel_%28Seraphim%29_with_two_rapids%2C_GRACANICA_6_080A0988.jpg?width=900",
            "https://commons.wikimedia.org/wiki/Special:FilePath/Raffaels_Angels.jpg?width=900",
            "https://commons.wikimedia.org/wiki/Special:FilePath/Paradiso_Canto_31.jpg?width=900",
            "https://commons.wikimedia.org/wiki/Special:FilePath/La_Anunciaci%C3%B3n%2C_de_Fra_Angelico.jpg?width=900",
            "https://commons.wikimedia.org/wiki/Special:FilePath/GuidoReni_MichaelDefeatsSatan.jpg?width=900"
        )
        readJsonArray("angels_delta.json").mapIndexedNotNull { idx, item ->
            val m = item.asObj() ?: return@mapIndexedNotNull null
            val id = m.str("id").ifBlank { return@mapIndexedNotNull null }
            val nameEn = m.str("nameEn").ifBlank { return@mapIndexedNotNull null }
            val group = when (m.str("group").uppercase()) {
                "NINE_CHOIRS" -> AngelEntryGroup.NINE_CHOIRS
                "UNNAMED_BIBLICAL" -> AngelEntryGroup.UNNAMED_BIBLICAL
                "ARTWORK_GALLERY" -> AngelEntryGroup.ARTWORK_GALLERY
                else -> AngelEntryGroup.KNOWN_NAMED
            }
            val artRes = when (group) {
                AngelEntryGroup.NINE_CHOIRS -> R.drawable.img_angel_cherubim_thrones
                AngelEntryGroup.UNNAMED_BIBLICAL -> R.drawable.img_angel_elijah_furnace
                else -> R.drawable.img_avatar_angel_celestial_liaison
            }
            val rawRemoteUrl = m.strOrNull("remoteArtUrl")
            val verifiedUrl = if (rawRemoteUrl != null && rawRemoteUrl.startsWith("https://commons.wikimedia.org/wiki/Special:FilePath/")) {
                rawRemoteUrl
            } else {
                verifiedAngelArtPool[idx % verifiedAngelArtPool.size]
            }
            AngelCompendiumEntry(
                id = id,
                group = group,
                nameEn = nameEn,
                nameEs = m.str("nameEs").ifBlank { nameEn },
                subtitleEn = m.str("subtitleEn").ifBlank { "Heavenly Messenger" },
                subtitleEs = m.str("subtitleEs").ifBlank { "Mensajero Celestial" },
                meaningOrRankEn = m.str("meaningOrRankEn").ifBlank { "Messenger of Divine Light" },
                meaningOrRankEs = m.str("meaningOrRankEs").ifBlank { "Mensajero de Luz Divina" },
                scriptureAndTraditionRefs = m.str("scriptureAndTraditionRefs").ifBlank { "Sacred Tradition & Scripture" },
                descriptionEn = m.str("descriptionEn"),
                descriptionEs = m.str("descriptionEs").ifBlank { m.str("descriptionEn") },
                fullStoryEn = m.str("fullStoryEn").ifBlank { m.str("descriptionEn") },
                fullStoryEs = m.str("fullStoryEs").ifBlank { m.str("descriptionEs") },
                prayerOrReflectionEn = m.str("prayerOrReflectionEn").ifBlank { "Heavenly messenger, guide our hearts in God's peace." },
                prayerOrReflectionEs = m.str("prayerOrReflectionEs").ifBlank { "Mensajero celestial, guía nuestro corazón en la paz de Dios." },
                localArtRes = artRes,
                remoteArtUrl = verifiedUrl,
                artCreditEn = m.str("artCreditEn").ifBlank { "Sacred Light Celestial Gallery" },
                artCreditEs = m.str("artCreditEs").ifBlank { "Galería Celestial Luz Sagrada" }
            )
        }
    }

    val museumArtworksDelta: List<CuratedSacredArtwork> by lazy {
        readJsonArray("museum_artworks_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val catRaw = m.str("category").uppercase()
            val category = when {
                "RELIC" in catRaw -> MuseumArtCategory.RELICS
                "MARY" in catRaw || "MARIAN" in catRaw -> MuseumArtCategory.HOLY_MOTHER_MARY
                "JESUS" in catRaw || "CHRIST" in catRaw -> MuseumArtCategory.JESUS_CHRIST
                "FATHER" in catRaw -> MuseumArtCategory.GOD_THE_FATHER
                "SPIRIT" in catRaw -> MuseumArtCategory.THE_HOLY_SPIRIT
                "STATUE" in catRaw || "SCULPT" in catRaw -> MuseumArtCategory.STATUES
                "ICON" in catRaw || "GLASS" in catRaw -> MuseumArtCategory.ICONS_GLASS
                "CATHEDRAL" in catRaw || "ALTAR" in catRaw -> MuseumArtCategory.CATHEDRALS
                "EARTH" in catRaw || "CREATION" in catRaw -> MuseumArtCategory.EARTH_CREATION
                "SAINT" in catRaw -> MuseumArtCategory.THE_SAINTS
                else -> MuseumArtCategory.PAINTINGS
            }
            val fallbackRes = when (category) {
                MuseumArtCategory.RELICS -> R.drawable.img_classical_holy_mass_1798052168275
                MuseumArtCategory.HOLY_MOTHER_MARY -> R.drawable.img_classical_annunciation_1798037954451
                MuseumArtCategory.JESUS_CHRIST -> R.drawable.img_classical_good_shepherd_1798037955611
                MuseumArtCategory.ICONS_GLASS, MuseumArtCategory.CATHEDRALS -> R.drawable.img_museum_stained_glass_cathedral
                else -> R.drawable.img_sacred_library_banner
            }
            val remoteUrl = m.str("remoteHdUrl").ifBlank {
                m.str("artworkAsset").ifBlank {
                    "https://commons.wikimedia.org/wiki/Special:FilePath/Fra_Angelico_-_The_Annunciation_-_WGA00555.jpg?width=800"
                }
            }
            CuratedSacredArtwork(
                id = id,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                artistAndYear = m.str("artistAndYear").ifBlank { "Sacred Heritage Archive" },
                locationEn = m.str("locationEn").ifBlank { "World Sacred Treasury" },
                locationEs = m.str("locationEs").ifBlank { m.str("locationEn").ifBlank { "Tesoro Sagrado Mundial" } },
                descriptionEn = m.str("descriptionEn"),
                descriptionEs = m.str("descriptionEs").ifBlank { m.str("descriptionEn") },
                category = category,
                fallbackDrawableRes = fallbackRes,
                remoteHdUrl = remoteUrl,
                sourcePageUrl = m.str("sourcePageUrl").ifBlank { "https://sacred-light.ai.studio/" }
            )
        }
    }

    val manuscriptsDelta: List<HistoricalManuscriptCodex> by lazy {
        readJsonArray("manuscripts_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val titleEs = m.str("titleEs").ifBlank { titleEn }
            val imgUrl = m.str("remoteHdUrl").ifBlank { m.str("imageUrl") }
            val captionEn = m.str("sampleFolioCaptionEn").ifBlank { m.str("descriptionEn") }
            val captionEs = m.str("sampleFolioCaptionEs").ifBlank { m.str("descriptionEs").ifBlank { captionEn } }
            val folio = ManuscriptFolioPage(
                id = "${id}_folio_1",
                folioTitle = titleEn,
                captionEn = captionEn,
                captionEs = captionEs,
                imageUrl = imgUrl,
                sourcePageUrl = "https://commons.wikimedia.org/wiki/Special:Search?search=${titleEn.replace(" ", "+")}",
                fallbackDrawableRes = R.drawable.img_ancient_bibles_codex
            )
            HistoricalManuscriptCodex(
                id = id,
                titleEn = titleEn,
                titleEs = titleEs,
                dateAndOriginEn = m.str("centuryAndOriginEn").ifBlank { m.str("eraAndScript") },
                dateAndOriginEs = m.str("centuryAndOriginEs").ifBlank { m.str("eraAndScript") },
                calligraphyStyleEn = m.str("eraAndScript").ifBlank { "Ancient Sacred Manuscript" },
                calligraphyStyleEs = m.str("eraAndScript").ifBlank { "Manuscrito Sagrado Antiguo" },
                libraryEn = m.str("repositoryEn").ifBlank { "Historic Manuscript Library" },
                libraryEs = m.str("repositoryEs").ifBlank { m.str("repositoryEn").ifBlank { "Biblioteca Histórica" } },
                summaryEn = m.str("descriptionEn"),
                summaryEs = m.str("descriptionEs").ifBlank { m.str("descriptionEn") },
                officialArchiveUrl = "https://sacred-light.ai.studio/",
                commonsCategory = "Category:Illuminated_manuscripts",
                coverDrawableRes = R.drawable.img_ancient_bibles_codex,
                curatedFolios = listOf(folio)
            )
        }
    }

    val mapsDelta: List<HistoricalBiblicalMapItem> by lazy {
        readJsonArray("maps_delta.json").mapIndexedNotNull { idx, item ->
            val m = item.asObj() ?: return@mapIndexedNotNull null
            val id = m.str("id").ifBlank { return@mapIndexedNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapIndexedNotNull null }
            val eraText = m.str("eraAndCartographer").lowercase()
            val era = when {
                "paul" in eraText || "gospel" in eraText || "galilee" in eraText -> HistoricalMapEra.GOSPEL_APOSTLES
                "exodus" in eraText || "tribe" in eraText || "old" in eraText -> HistoricalMapEra.OLD_TESTAMENT
                "shrine" in eraText || "jerusalem" in eraText || "rome" in eraText -> HistoricalMapEra.PILGRIMAGE_SHRINES
                else -> HistoricalMapEra.MEDIEVAL_CARTOGRAPHY
            }
            val descEn = m.str("descriptionEn")
            val descEs = m.str("descriptionEs").ifBlank { descEn }
            val creator = m.str("eraAndCartographer").ifBlank { m.str("yearAndOrigin") }
            HistoricalBiblicalMapItem(
                id = id,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                creatorAndYearEn = creator,
                creatorAndYearEs = creator,
                era = era,
                mediumAndOriginEn = m.str("yearAndOrigin").ifBlank { "Historic Sacred Cartography" },
                mediumAndOriginEs = m.str("yearAndOrigin").ifBlank { "Cartografía Sagrada Histórica" },
                keyLocationsEn = "Jerusalem, Galilee, Mediterranean & Sacred Lands",
                keyLocationsEs = "Jerusalén, Galilea, Mediterráneo y Tierras Sagradas",
                descriptionEn = descEn,
                descriptionEs = descEs,
                scriptureAndHistoryEn = "Preserved in Sacred Light Historical Cartography Atlas (synced from Web App).",
                scriptureAndHistoryEs = "Preservado en el Atlas Cartográfico Histórico de Luz Sagrada.",
                fallbackDrawableRes = if (idx % 2 == 0) R.drawable.img_museum_stained_glass_cathedral else R.drawable.img_ancient_bibles_codex
            )
        }
    }

    val biblesDelta: List<WorldBibleEdition> by lazy {
        readJsonArray("bibles_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val name = m.str("name").ifBlank { m.str("nameEn").ifBlank { m.str("title") } }
                .ifBlank { return@mapNotNull null }
            val isAncient = m.bool("isAncient")
            val grpRaw = m.str("group").ifBlank { m.str("tradition") }.uppercase()
            val langRaw = m.str("languageLabel").ifBlank { m.str("language") }.lowercase()
            val group = when {
                "SPANISH" in grpRaw || "español" in langRaw || "spanish" in langRaw -> WorldBibleGroup.SPANISH
                "ARAMAIC" in grpRaw || "syriac" in langRaw || "aramaic" in langRaw || "hebrew" in langRaw -> WorldBibleGroup.ARAMAIC
                "GREEK" in grpRaw || "greek" in langRaw -> WorldBibleGroup.GREEK
                "LATIN" in grpRaw || "latin" in langRaw -> WorldBibleGroup.LATIN
                "ETHIOPIAN" in grpRaw || "ge'ez" in langRaw || "ethiopic" in langRaw -> WorldBibleGroup.ETHIOPIAN
                "MORMON" in grpRaw || "LDS" in grpRaw -> WorldBibleGroup.BOOK_OF_MORMON
                "ENGLISH" in grpRaw || "english" in langRaw -> WorldBibleGroup.ENGLISH
                isAncient -> WorldBibleGroup.GREEK
                else -> WorldBibleGroup.GLOBAL_LANGUAGES
            }
            val styleRaw = m.str("style").ifBlank { m.str("tradition") }.lowercase()
            val style = when {
                group == WorldBibleGroup.ETHIOPIAN -> TranslationStyleKind.ETHIOPIAN
                group == WorldBibleGroup.BOOK_OF_MORMON -> TranslationStyleKind.LDS
                isAncient || group == WorldBibleGroup.ARAMAIC || group == WorldBibleGroup.GREEK || group == WorldBibleGroup.LATIN -> TranslationStyleKind.ANCIENT
                "catholic" in grpRaw.lowercase() || "catholic" in name.lowercase() || "católica" in name.lowercase() -> TranslationStyleKind.CATHOLIC
                "literal" in styleRaw || "formal" in styleRaw -> TranslationStyleKind.LITERAL
                "easy" in styleRaw || "simple" in styleRaw || "kids" in styleRaw -> TranslationStyleKind.EASY
                "classic" in styleRaw || "historic" in styleRaw -> TranslationStyleKind.CLASSIC
                else -> TranslationStyleKind.BALANCED
            }
            val ps23 = m.str("psalm23Sample").ifBlank { "The Lord is my shepherd; I shall not want." }
            val noteEn = m.str("traditionNoteEn").ifBlank { m.str("descriptionEn") }
                .ifBlank { "Historic Bible edition synced from Sacred Light Web Library." }
            val noteEs = m.str("traditionNoteEs").ifBlank { m.str("descriptionEs") }
                .ifBlank { "Edición bíblica histórica sincronizada con la Biblioteca Luz Sagrada." }
            WorldBibleEdition(
                id = "web_$id",
                code = m.str("shortCode").ifBlank { m.str("readerCode").ifBlank { id.uppercase().take(8) } },
                name = name,
                year = m.str("year").ifBlank { "Heritage" },
                group = group,
                style = style,
                noteEn = noteEn,
                noteEs = noteEs,
                beatitudesSample = "Blessed are the peacemakers, for they shall be called children of God. (Matthew 5:9)",
                psalm23Sample = ps23,
                john1Sample = "In the beginning was the Word, and the Word was with God. (John 1:1)",
                lordsPrayerSample = "Our Father in heaven, hallowed be Your name. (Matthew 6:9)"
            )
        }
    }

    val prayersDelta: List<SacredPrayer> by lazy {
        readJsonArray("prayers_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val catEn = m.str("categoryEn").lowercase()
            val category = when {
                "family" in catEn || "meal" in catEn || "home" in catEn -> PrayerCategory.FAMILY_MEALS
                "peace" in catEn || "earth" in catEn || "creation" in catEn -> PrayerCategory.PEACE_ALL_FAITHS
                "marian" in catEn || "catholic" in catEn || "litany" in catEn || "rosary" in catEn || "sacred" in catEn -> PrayerCategory.CATHOLIC_TRADITIONAL
                else -> PrayerCategory.CHRISTIAN_CLASSIC
            }
            val bodyEn = m.str("bodyEn").ifBlank { m.str("textEn") }
            val bodyEs = m.str("bodyEs").ifBlank { m.str("textEs").ifBlank { bodyEn } }
            SacredPrayer(
                id = id,
                category = category,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                originEn = m.str("categoryEn").ifBlank { "Sacred Prayer Tradition" },
                originEs = m.str("categoryEs").ifBlank { "Tradición de Oración Sagrada" },
                bodyEn = bodyEn,
                bodyEs = bodyEs
            )
        }
    }

    val novenasDelta: List<NovenaGuide> by lazy {
        readJsonArray("novenas_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val daysEn = m.strList("daysEn")
            val daysEs = m.strList("daysEs").ifEmpty { daysEn }
            NovenaGuide(
                id = id,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                patronEn = m.str("intentionEn").ifBlank { "Special Intentions" },
                patronEs = m.str("intentionEs").ifBlank { "Intenciones Especiales" },
                overviewEn = m.str("intentionEn").ifBlank { "Nine-day novena of hopeful prayer and trust in God." },
                overviewEs = m.str("intentionEs").ifBlank { "Novena de nueve días de oración y confianza en Dios." },
                dailyIntentionsEn = if (daysEn.isNotEmpty()) daysEn else List(9) { "Day ${it + 1}: Walk in Christ's peace and trust." },
                dailyIntentionsEs = if (daysEs.isNotEmpty()) daysEs else List(9) { "Día ${it + 1}: Camina en la paz y confianza de Cristo." },
                closingPrayerEn = "Lord Jesus Christ, hear our nine-day prayer and fill our family with peace, courage, and love. Amen.",
                closingPrayerEs = "Señor Jesucristo, escucha nuestra novena y llena a nuestra familia de paz, valentía y amor. Amén.",
                artworkRes = R.drawable.img_classical_saints_communion_1798052165971
            )
        }
    }

    val booksDelta: List<SacredClassicBook> by lazy {
        readJsonArray("books_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val catRaw = m.str("category").uppercase()
            val category = when {
                "FATHER" in catRaw || "EARLY" in catRaw -> SacredLiteratureCategory.CHURCH_FATHERS
                "MARIAN" in catRaw || "GUADALUPE" in catRaw -> SacredLiteratureCategory.MARIAN_GUADALUPE
                "ETHIOPIAN" in catRaw || "LDS" in catRaw || "ANCIENT" in catRaw -> SacredLiteratureCategory.ANCIENT_TRADITIONS
                "MYSTIC" in catRaw || "CONTEMPLATION" in catRaw || "SAINT" in catRaw -> SacredLiteratureCategory.SAINTS_MYSTICS
                else -> SacredLiteratureCategory.DEVOTIONAL_CLASSICS
            }
            val chEn = m.strList("offlineChaptersEn")
            val chEs = m.strList("offlineChaptersEs").ifEmpty { chEn }
            SacredClassicBook(
                id = id,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                authorEn = m.str("authorEn").ifBlank { "Sacred Author" },
                authorEs = m.str("authorEs").ifBlank { m.str("authorEn").ifBlank { "Autor Sagrado" } },
                year = m.str("year").ifBlank { "Classic" },
                category = category,
                summaryEn = m.str("summaryEn"),
                summaryEs = m.str("summaryEs").ifBlank { m.str("summaryEn") },
                offlineChaptersEn = chEn.ifEmpty { listOf(m.str("summaryEn")) },
                offlineChaptersEs = chEs.ifEmpty { listOf(m.str("summaryEs").ifBlank { m.str("summaryEn") }) },
                freeEbookUrl = m.str("freeEbookUrl").ifBlank { "https://sacred-light.ai.studio/" },
                freeFormatsLabel = m.str("freeFormatsLabel").ifBlank { "Offline Reader • Public Domain" }
            )
        }
    }

    val classicalStoriesDelta: List<ClassicalAnimatedStory> by lazy {
        val artPool = listOf(
            R.drawable.img_classical_annunciation_1798037954451,
            R.drawable.img_classical_good_shepherd_1798037955611,
            R.drawable.img_classical_holy_mass_1798052168275,
            R.drawable.img_classical_saints_communion_1798052165971,
            R.drawable.img_classical_lourdes_grotto_1798052167724
        )
        readJsonArray("classical_stories_delta.json").mapIndexedNotNull { idx, item ->
            val m = item.asObj() ?: return@mapIndexedNotNull null
            val id = m.str("id").ifBlank { return@mapIndexedNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapIndexedNotNull null }
            val rawScenes = m.arr("scenes")
            val scenes = rawScenes.mapIndexedNotNull { sIdx, sc ->
                val sm = sc.asObj() ?: return@mapIndexedNotNull null
                val pan = when (sIdx % 4) {
                    0 -> PanDirection.ZOOM_IN_CENTER
                    1 -> PanDirection.PAN_LEFT_TO_RIGHT
                    2 -> PanDirection.PAN_RIGHT_TO_LEFT
                    else -> PanDirection.PAN_UP_TO_LIGHT
                }
                ClassicalStoryScene(
                    headingEn = sm.str("headingEn").ifBlank { "Scene ${sIdx + 1}" },
                    headingEs = sm.str("headingEs").ifBlank { sm.str("headingEn").ifBlank { "Escena ${sIdx + 1}" } },
                    narrationEn = sm.str("narrationEn").ifBlank { sm.str("textEn") },
                    narrationEs = sm.str("narrationEs").ifBlank { sm.str("textEs").ifBlank { sm.str("narrationEn") } },
                    scriptureRef = sm.str("scriptureRef").ifBlank { "Holy Scripture" },
                    speakerHint = sm.str("speakerHint").ifBlank { "NARRATOR" },
                    panDirection = pan
                )
            }
            if (scenes.isEmpty()) return@mapIndexedNotNull null
            ClassicalAnimatedStory(
                id = id,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                subtitleEn = m.str("subtitleEn").ifBlank { "Classical Sacred Story" },
                subtitleEs = m.str("subtitleEs").ifBlank { m.str("subtitleEn").ifBlank { "Historia Sagrada Clásica" } },
                artworkRes = artPool[idx % artPool.size],
                classicalReferenceEn = m.str("classicalReferenceEn").ifBlank { m.str("artistCredit").ifBlank { "Classical Sacred Art Tradition" } },
                classicalReferenceEs = m.str("classicalReferenceEs").ifBlank { m.str("artistCredit").ifBlank { "Tradición de Arte Sagrado Clásico" } },
                museumUrl = "https://sacred-light.ai.studio/",
                museumLabelEn = "Explore in Sacred Light Gallery",
                museumLabelEs = "Explorar en la Galería Luz Sagrada",
                scenes = scenes
            )
        }
    }

    val homeschoolDelta: List<HomeschoolLesson> by lazy {
        readJsonArray("homeschool_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val grade = when (m.str("grade").uppercase()) {
                "KINDERGARTEN", "K" -> HomeschoolGrade.KINDERGARTEN
                "GRADE_1", "1" -> HomeschoolGrade.GRADE_1
                "GRADE_2", "2" -> HomeschoolGrade.GRADE_2
                "GRADE_3", "3" -> HomeschoolGrade.GRADE_3
                "GRADE_4", "4" -> HomeschoolGrade.GRADE_4
                "GRADE_5", "5" -> HomeschoolGrade.GRADE_5
                "GRADE_6", "6" -> HomeschoolGrade.GRADE_6
                else -> HomeschoolGrade.KINDERGARTEN
            }
            val subject = when (m.str("subject").uppercase()) {
                "BIBLE_FAITH" -> HomeschoolSubject.BIBLE_FAITH
                "READING_LITERATURE" -> HomeschoolSubject.READING_LITERATURE
                "MATHEMATICS" -> HomeschoolSubject.MATHEMATICS
                "CREATION_SCIENCE" -> HomeschoolSubject.CREATION_SCIENCE
                "HISTORY_GEOGRAPHY" -> HomeschoolSubject.HISTORY_GEOGRAPHY
                "SACRED_ART_MUSIC" -> HomeschoolSubject.SACRED_ART_MUSIC
                "COMPASSION_EARTH_SKILLS" -> HomeschoolSubject.COMPASSION_EARTH_SKILLS
                else -> HomeschoolSubject.BIBLE_FAITH
            }
            val qBadgeEn = m.str("weeksLabelEn").takeIf { it.isNotBlank() }?.let { "[$it] " } ?: ""
            val qBadgeEs = m.str("weeksLabelEs").takeIf { it.isNotBlank() }?.let { "[$it] " } ?: ""
            val optsEn = m.strList("quizOptionsEn").ifEmpty { listOf("Love God & neighbor", "Ignore others", "Give up") }
            val optsEs = m.strList("quizOptionsEs").ifEmpty { optsEn }
            val lessonBodyEn = buildString {
                append(m.str("lessonTextEn"))
                val ws = m.str("worksheetEn")
                if (ws.isNotBlank()) append("\n\nWorksheet Activity: ").append(ws)
                val parent = m.str("parentGuideEn")
                if (parent.isNotBlank()) append("\n\nParent Guide: ").append(parent)
            }
            val lessonBodyEs = buildString {
                append(m.str("lessonTextEs").ifBlank { m.str("lessonTextEn") })
                val ws = m.str("worksheetEs")
                if (ws.isNotBlank()) append("\n\nHoja de Trabajo: ").append(ws)
                val parent = m.str("parentGuideEs")
                if (parent.isNotBlank()) append("\n\nGuía para Padres: ").append(parent)
            }
            HomeschoolLesson(
                id = id,
                grade = grade,
                subject = subject,
                titleEn = "$qBadgeEn$titleEn",
                titleEs = "$qBadgeEs${m.str("titleEs").ifBlank { titleEn }}",
                objectiveEn = m.str("objectiveEn"),
                objectiveEs = m.str("objectiveEs").ifBlank { m.str("objectiveEn") },
                keyScriptureRef = m.str("keyScriptureRef").ifBlank { "Proverbs 1:7" },
                keyScriptureEn = m.str("keyScriptureEn"),
                keyScriptureEs = m.str("keyScriptureEs").ifBlank { m.str("keyScriptureEn") },
                lessonTextEn = lessonBodyEn,
                lessonTextEs = lessonBodyEs,
                handsOnProjectEn = m.str("handsOnProjectEn"),
                handsOnProjectEs = m.str("handsOnProjectEs").ifBlank { m.str("handsOnProjectEn") },
                quizQuestionEn = m.str("quizQuestionEn"),
                quizQuestionEs = m.str("quizQuestionEs").ifBlank { m.str("quizQuestionEn") },
                quizOptionsEn = optsEn,
                quizOptionsEs = optsEs,
                correctOptionIndex = m.int("correctOptionIndex", 0).coerceIn(0, (optsEn.size - 1).coerceAtLeast(0)),
                encouragementEn = m.str("encouragementEn").ifBlank { "Wonderful work, young scholar of light!" },
                encouragementEs = m.str("encouragementEs").ifBlank { "¡Excelente trabajo, joven estudiante de luz!" },
                artRes = subject.defaultArtRes
            )
        }
    }

    val namesOfGodAll: List<SacredNameOfGod> by lazy {
        readJsonArray("names_of_god_all.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val nameEn = m.str("nameEn").ifBlank { return@mapNotNull null }
            SacredNameOfGod(
                id = id,
                nameEn = nameEn,
                nameEs = m.str("nameEs").ifBlank { nameEn },
                originalScript = m.str("originalScript"),
                meaningEn = m.str("meaningEn"),
                meaningEs = m.str("meaningEs").ifBlank { m.str("meaningEn") },
                explanationEn = m.str("explanationEn"),
                explanationEs = m.str("explanationEs").ifBlank { m.str("explanationEn") },
                scriptureRef = m.str("scriptureRef"),
                prayerEn = m.str("prayerEn"),
                prayerEs = m.str("prayerEs").ifBlank { m.str("prayerEn") }
            )
        }
    }

    val kidsWebAppPack: KidsWebAppPack by lazy {
        val root = readJsonObject("kids_webapp_pack.json")
        if (root.isEmpty()) return@lazy KidsWebAppPack()

        val stories = root.arr("stories").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsWebAppStory(
                id = m.str("id"),
                testament = m.str("testament").ifBlank { "OT" },
                badgeEmoji = m.str("badgeEmoji").ifBlank { "✨" },
                titleEn = m.bilingual("title", "en"),
                titleEs = m.bilingual("title", "es"),
                scripture = m.str("scripture"),
                summaryEn = m.bilingual("summary", "en"),
                summaryEs = m.bilingual("summary", "es"),
                storyEn = m.bilingual("story", "en"),
                storyEs = m.bilingual("story", "es"),
                memoryVerseEn = m.bilingual("memoryVerse", "en"),
                memoryVerseEs = m.bilingual("memoryVerse", "es"),
                kidPrayerEn = m.bilingual("kidPrayer", "en"),
                kidPrayerEs = m.bilingual("kidPrayer", "es")
            )
        }

        val angels = root.arr("angels").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsWebAppAngel(
                id = m.str("id"),
                group = m.str("group").ifBlank { "archangel" },
                badgeEmoji = m.str("badgeEmoji").ifBlank { "🪽" },
                nameEn = m.bilingual("name", "en"),
                nameEs = m.bilingual("name", "es"),
                meaningEn = m.bilingual("meaning", "en"),
                meaningEs = m.bilingual("meaning", "es"),
                scripture = m.str("scripture"),
                summaryEn = m.bilingual("summary", "en"),
                summaryEs = m.bilingual("summary", "es"),
                storyEn = m.bilingual("story", "en"),
                storyEs = m.bilingual("story", "es"),
                funFactEn = m.bilingual("funFact", "en"),
                funFactEs = m.bilingual("funFact", "es"),
                kidPrayerEn = m.bilingual("kidPrayer", "en"),
                kidPrayerEs = m.bilingual("kidPrayer", "es")
            )
        }

        val quiz = root.arr("quiz").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val optsObj = m["options"].asObj()
            val optsEn = optsObj?.strList("en") ?: emptyList()
            val optsEs = optsObj?.strList("es")?.ifEmpty { optsEn } ?: optsEn
            KidsMegaQuizItem(
                category = m.str("category").ifBlank { "OT" },
                questionEn = m.bilingual("q", "en"),
                questionEs = m.bilingual("q", "es"),
                optionsEn = optsEn,
                optionsEs = optsEs,
                answerIndex = m.int("answer", 0).coerceIn(0, (optsEn.size - 1).coerceAtLeast(0)),
                factEn = m.bilingual("fact", "en"),
                factEs = m.bilingual("fact", "es")
            )
        }

        val memoryDecks = root.arr("memoryDecks").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val cards = m.arr("cards").mapNotNull { c ->
                val cm = c.asObj() ?: return@mapNotNull null
                KidsMemoryCardItem(
                    id = cm.str("id"),
                    emoji = cm.str("emoji").ifBlank { "⭐" },
                    labelEn = cm.str("en"),
                    labelEs = cm.str("es").ifBlank { cm.str("en") }
                )
            }
            KidsMemoryDeck(
                id = m.str("id"),
                titleEn = m.bilingual("title", "en"),
                titleEs = m.bilingual("title", "es"),
                cards = cards
            )
        }

        val creationDays = root.arr("creationDays").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsCreationDayItem(
                day = m.int("day", 1),
                icon = m.str("icon").ifBlank { "☀️" },
                labelEn = m.str("en"),
                labelEs = m.str("es").ifBlank { m.str("en") }
            )
        }

        val wordScramble = root.arr("wordScramble").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsScrambleWordItem(
                word = m.str("word"),
                scrambled = m.str("scrambled"),
                hintEn = m.str("hintEn"),
                hintEs = m.str("hintEs").ifBlank { m.str("hintEn") }
            )
        }

        val wordSearches = root.arr("wordSearches").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsWordSearchPuzzle(
                id = m.str("id"),
                titleEn = m.bilingual("title", "en"),
                titleEs = m.bilingual("title", "es"),
                words = m.strList("words"),
                grid = m.strList("grid")
            )
        }

        val riddles = root.arr("riddles").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val optsObj = m["options"].asObj()
            val optsEn = optsObj?.strList("en") ?: emptyList()
            val optsEs = optsObj?.strList("es")?.ifEmpty { optsEn } ?: optsEn
            KidsRiddleItem(
                id = m.str("id"),
                clue1En = m.bilingual("clue1", "en"),
                clue1Es = m.bilingual("clue1", "es"),
                clue2En = m.bilingual("clue2", "en"),
                clue2Es = m.bilingual("clue2", "es"),
                optionsEn = optsEn,
                optionsEs = optsEs,
                answerIndex = m.int("answer", 0).coerceIn(0, (optsEn.size - 1).coerceAtLeast(0))
            )
        }

        val verseBuilders = root.arr("verseBuilders").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val chObj = m["choices"].asObj()
            val chEn = chObj?.strList("en") ?: emptyList()
            val chEs = chObj?.strList("es")?.ifEmpty { chEn } ?: chEn
            KidsVerseBuilderItem(
                id = m.str("id"),
                ref = m.str("ref"),
                beforeEn = m.bilingual("before", "en"),
                beforeEs = m.bilingual("before", "es"),
                missingEn = m.bilingual("missing", "en"),
                missingEs = m.bilingual("missing", "es"),
                afterEn = m.bilingual("after", "en"),
                afterEs = m.bilingual("after", "es"),
                choicesEn = chEn,
                choicesEs = chEs
            )
        }

        val storySequencers = root.arr("storySequencers").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val stepsObj = m["steps"].asObj()
            val stepsEn = stepsObj?.strList("en") ?: emptyList()
            val stepsEs = stepsObj?.strList("es")?.ifEmpty { stepsEn } ?: stepsEn
            KidsStorySequencerItem(
                id = m.str("id"),
                titleEn = m.bilingual("title", "en"),
                titleEs = m.bilingual("title", "es"),
                stepsEn = stepsEn,
                stepsEs = stepsEs
            )
        }

        val mazes = root.arr("mazes").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsMazePuzzle(
                id = m.str("id"),
                titleEn = m.bilingual("title", "en"),
                titleEs = m.bilingual("title", "es"),
                heroEmoji = m.str("heroEmoji").ifBlank { "🐑" },
                goalEmoji = m.str("goalEmoji").ifBlank { "⭐" },
                subtitleEn = m.bilingual("subtitle", "en"),
                subtitleEs = m.bilingual("subtitle", "es"),
                grid = m.strList("grid")
            )
        }

        val symbolMatches = root.arr("symbolMatches").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsSymbolMatchItem(
                id = m.str("id"),
                emoji = m.str("emoji").ifBlank { "✨" },
                personEn = m.bilingual("person", "en"),
                personEs = m.bilingual("person", "es"),
                symbolEn = m.bilingual("symbol", "en"),
                symbolEs = m.bilingual("symbol", "es")
            )
        }

        val kindnessTasks = root.arr("kindnessTasks").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            KidsKindnessTaskItem(
                id = m.str("id"),
                labelEn = m.str("en"),
                labelEs = m.str("es").ifBlank { m.str("en") }
            )
        }

        KidsWebAppPack(
            stories = stories,
            angels = angels,
            quiz = quiz,
            memoryDecks = memoryDecks,
            creationDays = creationDays,
            wordScramble = wordScramble,
            wordSearches = wordSearches,
            riddles = riddles,
            verseBuilders = verseBuilders,
            storySequencers = storySequencers,
            mazes = mazes,
            symbolMatches = symbolMatches,
            kindnessTasks = kindnessTasks
        )
    }

    // ==================== SAFE MAP HELPERS ====================

    @Suppress("UNCHECKED_CAST")
    private fun Any?.asObj(): Map<String, Any?>? = this as? Map<String, Any?>

    private fun Map<String, Any?>.str(key: String): String =
        (this[key] as? String)?.trim() ?: ""

    private fun Map<String, Any?>.strOrNull(key: String): String? =
        (this[key] as? String)?.trim()?.takeIf { it.isNotEmpty() }

    private fun Map<String, Any?>.bilingual(key: String, lang: String): String {
        val raw = this[key] ?: return ""
        if (raw is String) return raw.trim()
        val obj = raw.asObj() ?: return ""
        return obj.str(lang).ifBlank { obj.str("en") }
    }

    private fun Map<String, Any?>.int(key: String, fallback: Int): Int {
        return when (val v = this[key]) {
            is Number -> v.toInt()
            is String -> v.trim().toIntOrNull() ?: fallback
            else -> fallback
        }
    }

    private fun Map<String, Any?>.bool(key: String): Boolean {
        return when (val v = this[key]) {
            is Boolean -> v
            is String -> v.equals("true", ignoreCase = true)
            is Number -> v.toInt() != 0
            else -> false
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun Map<String, Any?>.arr(key: String): List<Any?> =
        (this[key] as? List<Any?>) ?: emptyList()

    private fun Map<String, Any?>.strList(key: String): List<String> =
        arr(key).mapNotNull { it as? String }
}

/**
 * Compact, zero-dependency RFC-8259 JSON parser for Android + pure JVM tests.
 */
internal class SimpleJsonParser(private val src: String) {
    private var pos = 0
    private val len = src.length

    fun parseValue(): Any? {
        skipWs()
        if (pos >= len) return null
        return when (src[pos]) {
            '{' -> parseObject()
            '[' -> parseArray()
            '"' -> parseString()
            't' -> { pos += 4; true }
            'f' -> { pos += 5; false }
            'n' -> { pos += 4; null }
            else -> parseNumber()
        }
    }

    private fun parseObject(): Map<String, Any?> {
        val map = LinkedHashMap<String, Any?>()
        pos++ // '{'
        skipWs()
        if (pos < len && src[pos] == '}') { pos++; return map }
        while (pos < len) {
            skipWs()
            val key = parseString()
            skipWs()
            if (pos < len && src[pos] == ':') pos++
            val value = parseValue()
            map[key] = value
            skipWs()
            if (pos < len && src[pos] == ',') {
                pos++
            } else if (pos < len && src[pos] == '}') {
                pos++
                break
            } else {
                break
            }
        }
        return map
    }

    private fun parseArray(): List<Any?> {
        val list = ArrayList<Any?>()
        pos++ // '['
        skipWs()
        if (pos < len && src[pos] == ']') { pos++; return list }
        while (pos < len) {
            list.add(parseValue())
            skipWs()
            if (pos < len && src[pos] == ',') {
                pos++
            } else if (pos < len && src[pos] == ']') {
                pos++
                break
            } else {
                break
            }
        }
        return list
    }

    private fun parseString(): String {
        val sb = StringBuilder()
        if (pos < len && src[pos] == '"') pos++
        while (pos < len) {
            val c = src[pos++]
            when (c) {
                '"' -> return sb.toString()
                '\\' -> {
                    if (pos >= len) break
                    when (val esc = src[pos++]) {
                        '"' -> sb.append('"')
                        '\\' -> sb.append('\\')
                        '/' -> sb.append('/')
                        'b' -> sb.append('\b')
                        'f' -> sb.append('\u000C')
                        'n' -> sb.append('\n')
                        'r' -> sb.append('\r')
                        't' -> sb.append('\t')
                        'u' -> {
                            if (pos + 4 <= len) {
                                val hex = src.substring(pos, pos + 4)
                                sb.append(hex.toInt(16).toChar())
                                pos += 4
                            }
                        }
                        else -> sb.append(esc)
                    }
                }
                else -> sb.append(c)
            }
        }
        return sb.toString()
    }

    private fun parseNumber(): Number {
        val start = pos
        if (pos < len && src[pos] == '-') pos++
        while (pos < len && src[pos] in '0'..'9') pos++
        var isFloat = false
        if (pos < len && src[pos] == '.') {
            isFloat = true
            pos++
            while (pos < len && src[pos] in '0'..'9') pos++
        }
        if (pos < len && (src[pos] == 'e' || src[pos] == 'E')) {
            isFloat = true
            pos++
            if (pos < len && (src[pos] == '+' || src[pos] == '-')) pos++
            while (pos < len && src[pos] in '0'..'9') pos++
        }
        val token = src.substring(start, pos)
        return if (isFloat) token.toDoubleOrNull() ?: 0.0 else token.toLongOrNull() ?: 0L
    }

    private fun skipWs() {
        while (pos < len && src[pos] <= ' ') pos++
    }
}

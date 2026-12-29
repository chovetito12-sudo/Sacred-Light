package com.example.data.offline

import com.example.R
import com.example.data.model.DownloadableAsset
import com.example.data.model.QuizQuestion
import com.example.data.model.ResearchSource

// ==================== ALL FAITHS & TRADITIONS HUB MODELS (10 TRADITIONS) ====================

data class FaithTraditionTutorial(
    val titleEn: String,
    val titleEs: String,
    val stepsEn: List<String>,
    val stepsEs: List<String>
)

data class FaithTraditionEbook(
    val titleEn: String,
    val titleEs: String,
    val url: String,
    val excerptEn: String,
    val excerptEs: String
)

data class FaithTraditionMediaGuide(
    val titleEn: String,
    val titleEs: String,
    val detailEn: String,
    val detailEs: String
)

data class FaithTraditionGalleryItem(
    val titleEn: String,
    val titleEs: String,
    val artworkUrl: String
)

data class FaithTraditionGuide(
    val id: String,
    val faithScopeId: String,
    val nameEn: String,
    val nameEs: String,
    val canonEn: String,
    val canonEs: String,
    val overviewEn: String,
    val overviewEs: String,
    val historyStoryEn: String,
    val historyStoryEs: String,
    val calendarHighlightsEn: String,
    val calendarHighlightsEs: String,
    val heroArtworkUrl: String,
    val tutorials: List<FaithTraditionTutorial>,
    val ebooks: List<FaithTraditionEbook>,
    val mediaGuides: List<FaithTraditionMediaGuide>,
    val gallery: List<FaithTraditionGalleryItem>
)

// ==================== DEEP SCRIPTURE STUDY SUITE MODELS ====================

data class BibleBookStudyGuide(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val testament: String, // "OT" or "NT"
    val section: String,
    val chapters: Int,
    val era: String,
    val themeEn: String,
    val themeEs: String,
    val keyVerseRef: String,
    val keyVerseEn: String,
    val keyVerseEs: String,
    val fulfillmentEn: String,
    val fulfillmentEs: String
)

data class BiblicalLexiconEntry(
    val term: String,
    val original: String,
    val langTag: String,
    val meaningEn: String,
    val meaningEs: String,
    val refs: String
)

data class BiblicalCovenantEntry(
    val num: Int,
    val nameEn: String,
    val nameEs: String,
    val ref: String,
    val signEn: String,
    val signEs: String,
    val summaryEn: String,
    val summaryEs: String
)

data class ScriptureStudyPack(
    val books73: List<BibleBookStudyGuide>,
    val lexicon: List<BiblicalLexiconEntry>,
    val covenants: List<BiblicalCovenantEntry>
)

/**
 * Loads all v32.0 Web App features & expanded catalogs bundled offline in
 * `assets/offline_data/webapp_sync/`:
 * - 10 Multi-Faith Traditions Hub (`multi_faith_traditions.json`)
 * - 73 Books Study, Hebrew & Greek Lexicon & 7 Covenants (`scripture_study_pack.json`)
 * - Additive deltas for Intercessors (+130), Earth & Herbal Medicine (+50),
 *   Home Guides (+12), Home Handbooks (+50), Catechism Sections (+10),
 *   Catechism Quiz (+12), Stigmata (+20), Consecrations (+6), and Full Rosaries (+7).
 */
object WebAppExpandedFeaturesLoader {

    @Suppress("UNCHECKED_CAST")
    private fun Any?.asObj(): Map<String, Any?>? = this as? Map<String, Any?>

    @Suppress("UNCHECKED_CAST")
    private fun Any?.asArr(): List<Any?> = (this as? List<Any?>) ?: emptyList()

    private fun Map<String, Any?>.str(key: String): String =
        (this[key] as? String)?.trim() ?: ""

    private fun Map<String, Any?>.strOrNull(key: String): String? =
        (this[key] as? String)?.trim()?.takeIf { it.isNotEmpty() }

    private fun Map<String, Any?>.int(key: String, default: Int = 0): Int =
        (this[key] as? Number)?.toInt() ?: default

    private fun Map<String, Any?>.strList(key: String): List<String> =
        this[key].asArr().mapNotNull { (it as? String)?.trim()?.takeIf { s -> s.isNotEmpty() } }

    private fun Map<String, Any?>.biStr(key: String, lang: String): String {
        val m = this[key].asObj() ?: return ""
        return m.str(lang).ifBlank { m.str("en") }
    }

    // ==================== 1. MULTI-FAITH TRADITIONS HUB (10) ====================

    val multiFaithTraditions: List<FaithTraditionGuide> by lazy {
        val root = WebAppCatalogSyncLoader.readJsonObject("multi_faith_traditions.json")
        root["traditions"].asArr().mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val nameEn = m.str("nameEn").ifBlank { return@mapNotNull null }
            val tutorials = m["tutorials"].asArr().mapNotNull { tItem ->
                val tm = tItem.asObj() ?: return@mapNotNull null
                val tEn = tm.str("titleEn").ifBlank { return@mapNotNull null }
                val stepsEn = tm.strList("stepsEn")
                val stepsEs = tm.strList("stepsEs").ifEmpty { stepsEn }
                FaithTraditionTutorial(
                    titleEn = tEn,
                    titleEs = tm.str("titleEs").ifBlank { tEn },
                    stepsEn = stepsEn,
                    stepsEs = stepsEs
                )
            }
            val ebooks = m["ebooks"].asArr().mapNotNull { eItem ->
                val em = eItem.asObj() ?: return@mapNotNull null
                val eEn = em.str("titleEn").ifBlank { return@mapNotNull null }
                FaithTraditionEbook(
                    titleEn = eEn,
                    titleEs = em.str("titleEs").ifBlank { eEn },
                    url = em.str("url"),
                    excerptEn = em.str("excerptEn"),
                    excerptEs = em.str("excerptEs").ifBlank { em.str("excerptEn") }
                )
            }
            val mediaGuides = m["mediaGuides"].asArr().mapNotNull { gItem ->
                val gm = gItem.asObj() ?: return@mapNotNull null
                val gEn = gm.str("titleEn").ifBlank { return@mapNotNull null }
                FaithTraditionMediaGuide(
                    titleEn = gEn,
                    titleEs = gm.str("titleEs").ifBlank { gEn },
                    detailEn = gm.str("detailEn"),
                    detailEs = gm.str("detailEs").ifBlank { gm.str("detailEn") }
                )
            }
            val gallery = m["gallery"].asArr().mapNotNull { aItem ->
                val am = aItem.asObj() ?: return@mapNotNull null
                val aEn = am.str("titleEn").ifBlank { return@mapNotNull null }
                val url = am.str("artworkUrl").ifBlank { return@mapNotNull null }
                FaithTraditionGalleryItem(
                    titleEn = aEn,
                    titleEs = am.str("titleEs").ifBlank { aEn },
                    artworkUrl = url
                )
            }
            FaithTraditionGuide(
                id = id,
                faithScopeId = m.str("faithScopeId").ifBlank { id },
                nameEn = nameEn,
                nameEs = m.str("nameEs").ifBlank { nameEn },
                canonEn = m.str("canonEn"),
                canonEs = m.str("canonEs").ifBlank { m.str("canonEn") },
                overviewEn = m.str("overviewEn"),
                overviewEs = m.str("overviewEs").ifBlank { m.str("overviewEn") },
                historyStoryEn = m.str("historyStoryEn"),
                historyStoryEs = m.str("historyStoryEs").ifBlank { m.str("historyStoryEn") },
                calendarHighlightsEn = m.str("calendarHighlightsEn"),
                calendarHighlightsEs = m.str("calendarHighlightsEs").ifBlank { m.str("calendarHighlightsEn") },
                heroArtworkUrl = m.str("heroArtworkUrl"),
                tutorials = tutorials,
                ebooks = ebooks,
                mediaGuides = mediaGuides,
                gallery = gallery
            )
        }
    }

    // ==================== 2. DEEP SCRIPTURE STUDY PACK (73 BOOKS, LEXICON, 7 COVENANTS) ====================

    val scriptureStudyPack: ScriptureStudyPack by lazy {
        val root = WebAppCatalogSyncLoader.readJsonObject("scripture_study_pack.json")
        val books73 = root["books73"].asArr().mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val nameEn = m.str("nameEn").ifBlank { return@mapNotNull null }
            BibleBookStudyGuide(
                id = id,
                nameEn = nameEn,
                nameEs = m.str("nameEs").ifBlank { nameEn },
                testament = m.str("testament").ifBlank { "OT" },
                section = m.str("section").ifBlank { "Scripture" },
                chapters = m.int("chapters", 1).coerceAtLeast(1),
                era = m.str("era"),
                themeEn = m.str("themeEn"),
                themeEs = m.str("themeEs").ifBlank { m.str("themeEn") },
                keyVerseRef = m.str("keyVerseRef"),
                keyVerseEn = m.str("keyVerseEn"),
                keyVerseEs = m.str("keyVerseEs").ifBlank { m.str("keyVerseEn") },
                fulfillmentEn = m.str("fulfillmentEn"),
                fulfillmentEs = m.str("fulfillmentEs").ifBlank { m.str("fulfillmentEn") }
            )
        }
        val lexicon = root["lexicon"].asArr().mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val term = m.str("term").ifBlank { return@mapNotNull null }
            BiblicalLexiconEntry(
                term = term,
                original = m.str("original"),
                langTag = m.str("langTag").ifBlank { "Hebrew / Greek" },
                meaningEn = m.str("meaningEn"),
                meaningEs = m.str("meaningEs").ifBlank { m.str("meaningEn") },
                refs = m.str("refs")
            )
        }
        val covenants = root["covenants"].asArr().mapIndexedNotNull { idx, item ->
            val m = item.asObj() ?: return@mapIndexedNotNull null
            val nameEn = m.biStr("name", "en").ifBlank { return@mapIndexedNotNull null }
            BiblicalCovenantEntry(
                num = m.int("num", idx + 1),
                nameEn = nameEn,
                nameEs = m.biStr("name", "es").ifBlank { nameEn },
                ref = m.str("ref"),
                signEn = m.biStr("sign", "en"),
                signEs = m.biStr("sign", "es").ifBlank { m.biStr("sign", "en") },
                summaryEn = m.biStr("summary", "en"),
                summaryEs = m.biStr("summary", "es").ifBlank { m.biStr("summary", "en") }
            )
        }
        ScriptureStudyPack(books73 = books73, lexicon = lexicon, covenants = covenants)
    }

    // ==================== 3. ADDITIVE CATALOG DELTAS ====================

    val intercessorsDelta: List<IntercessionPetitionEntry> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("intercessors_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("needTitleEn").ifBlank { return@mapNotNull null }
            val catRaw = m.str("category").uppercase()
            val cat = when {
                "HEAL" in catRaw || "HEALTH" in catRaw -> IntercessionNeedCategory.HEALING_HEALTH
                "FAMIL" in catRaw || "LOVE" in catRaw || "MARRI" in catRaw -> IntercessionNeedCategory.FAMILY_LOVE
                "WORK" in catRaw || "FINANC" in catRaw || "HOME" in catRaw -> IntercessionNeedCategory.WORK_FINANCES
                "PEACE" in catRaw || "EMOT" in catRaw || "GRIEF" in catRaw -> IntercessionNeedCategory.PEACE_EMOTIONS
                "PROTECT" in catRaw || "GUID" in catRaw -> IntercessionNeedCategory.PROTECTION_GUIDANCE
                "CREAT" in catRaw || "EARTH" in catRaw || "JUSTIC" in catRaw -> IntercessionNeedCategory.CREATION_SERVICE
                else -> IntercessionNeedCategory.FAITH_VOCATION
            }
            IntercessionPetitionEntry(
                id = id,
                needTitleEn = titleEn,
                needTitleEs = m.str("needTitleEs").ifBlank { titleEn },
                category = cat,
                patronSaintsEn = m.str("patronSaintsEn").ifBlank { "All Holy Saints" },
                patronSaintsEs = m.str("patronSaintsEs").ifBlank { m.str("patronSaintsEn").ifBlank { "Todos los Santos" } },
                feastDay = m.str("feastDay").ifBlank { "November 1" },
                patronageSummaryEn = m.str("patronageSummaryEn"),
                patronageSummaryEs = m.str("patronageSummaryEs").ifBlank { m.str("patronageSummaryEn") },
                whyGoToThemEn = m.str("whyGoToThemEn").ifBlank { m.str("storyEn") },
                whyGoToThemEs = m.str("whyGoToThemEs").ifBlank { m.str("storyEs").ifBlank { m.str("whyGoToThemEn") } },
                howToPrayInstructionsEn = m.str("howToPrayInstructionsEn").ifBlank { "Pause quietly, entrust this intention to God, and ask these saints to pray with you." },
                howToPrayInstructionsEs = m.str("howToPrayInstructionsEs").ifBlank { "Pausa en silencio, confía esta intención a Dios y pide la oración de estos santos." },
                scriptureRef = m.str("scriptureRef").ifBlank { "James 5:16" },
                fullPrayerEn = m.str("fullPrayerEn"),
                fullPrayerEs = m.str("fullPrayerEs").ifBlank { m.str("fullPrayerEn") }
            )
        }
    }

    val earthTopicsDelta: List<EarthStewardshipEntry> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("earth_topics_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val catRaw = m.str("category").uppercase()
            val cat = when {
                "MED" in catRaw || "WELL" in catRaw || "HERB" in catRaw -> EarthTopicCategory.MEDICINE_WELLNESS
                "CLIMATE" in catRaw -> EarthTopicCategory.CLIMATE_CHANGE
                "ENERG" in catRaw -> EarthTopicCategory.CLEAN_ENERGY
                "SPECIES" in catRaw || "ENDANG" in catRaw -> EarthTopicCategory.ENDANGERED_SPECIES
                "HELP" in catRaw || "ACTION" in catRaw -> EarthTopicCategory.HOW_TO_HELP
                "SPACE" in catRaw || "TECH" in catRaw -> EarthTopicCategory.SPACE_TECH_SPIRIT
                "PIONEER" in catRaw -> EarthTopicCategory.PIONEERS
                "GROUP" in catRaw || "ORG" in catRaw -> EarthTopicCategory.GROUPS
                else -> EarthTopicCategory.SCIENCE_MEDICINE
            }
            val safetyEn = m.str("medicalSafetyNoteEn")
            val safetyEs = m.str("medicalSafetyNoteEs")
            val detailEn = listOf(m.str("detailEn"), safetyEn.takeIf { it.isNotBlank() }?.let { "Safety Note: $it" })
                .filterNotNull().filter { it.isNotBlank() }.joinToString("\n\n")
            val detailEs = listOf(m.str("detailEs").ifBlank { m.str("detailEn") }, safetyEs.takeIf { it.isNotBlank() }?.let { "Aviso: $it" })
                .filterNotNull().filter { it.isNotBlank() }.joinToString("\n\n")
            EarthStewardshipEntry(
                id = id,
                category = cat,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                badgeEn = m.str("badgeEn").ifBlank { "Earth & Natural Wellness" },
                badgeEs = m.str("badgeEs").ifBlank { "Tierra y Salud Natural" },
                summaryEn = m.str("summaryEn"),
                summaryEs = m.str("summaryEs").ifBlank { m.str("summaryEn") },
                detailEn = detailEn,
                detailEs = detailEs,
                spiritualLensEn = m.str("spiritualLensEn").ifBlank { "“The Lord created medicines out of the earth.” — Sirach 38:4" },
                spiritualLensEs = m.str("spiritualLensEs").ifBlank { "«El Señor creó de la tierra los medicamentos.» — Eclesiástico 38:4" },
                url = m.strOrNull("url")
            )
        }
    }

    val homeGuidesDelta: List<FamilyHowToGuide> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("home_guides_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val catRaw = m.str("category").uppercase()
            val cat = when {
                "COOK" in catRaw || "PANTRY" in catRaw || "HERB" in catRaw -> FamilyHowToCategory.COOKING_PRESERVING
                "GARDEN" in catRaw || "COMPOST" in catRaw -> FamilyHowToCategory.GARDENING_NATURE
                "KNIT" in catRaw || "SEW" in catRaw -> FamilyHowToCategory.KNITTING_SEWING
                "FISH" in catRaw || "OUTDOOR" in catRaw -> FamilyHowToCategory.FISHING_OUTDOORS
                "CARP" in catRaw || "WELD" in catRaw -> FamilyHowToCategory.CARPENTRY_WELDING
                "SCIEN" in catRaw || "PROSPECT" in catRaw -> FamilyHowToCategory.SCIENCE_PROSPECTING
                "ENGIN" in catRaw || "ARCHIT" in catRaw -> FamilyHowToCategory.ENGINEERING_ARCHITECTURE
                "VALUE" in catRaw || "ETHIC" in catRaw -> FamilyHowToCategory.FAMILY_VALUES_ETHICS
                "WELL" in catRaw || "SELF_HELP" in catRaw -> FamilyHowToCategory.SELF_HELP_WELLNESS
                else -> FamilyHowToCategory.SELF_SUFFICIENCY
            }
            val toolsEn = m.strList("toolsAndMaterialsEn")
            val stepsEn = m.strList("stepsEn")
            FamilyHowToGuide(
                id = id,
                category = cat,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                subtitleEn = m.str("subtitleEn"),
                subtitleEs = m.str("subtitleEs").ifBlank { m.str("subtitleEn") },
                levelBadgeEn = m.str("levelBadgeEn").ifBlank { "Practical Workshop Guide" },
                levelBadgeEs = m.str("levelBadgeEs").ifBlank { "Guía Práctica del Hogar" },
                toolsAndMaterialsEn = toolsEn,
                toolsAndMaterialsEs = m.strList("toolsAndMaterialsEs").ifEmpty { toolsEn },
                stepsEn = stepsEn,
                stepsEs = m.strList("stepsEs").ifEmpty { stepsEn },
                safetyAndEthicsEn = m.str("safetyAndEthicsEn").ifBlank { "Follow safe tool handling and adult supervision." },
                safetyAndEthicsEs = m.str("safetyAndEthicsEs").ifBlank { "Sigue las medidas de seguridad y supervisión adecuada." },
                virtueReflectionEn = m.str("virtueReflectionEn").ifBlank { "Whatever you do, work heartily with gratitude and care." },
                virtueReflectionEs = m.str("virtueReflectionEs").ifBlank { "Todo lo que hagan, háganlo de corazón con gratitud." }
            )
        }
    }

    val homeHandbooksDelta: List<FamilyHowToHandbook> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("home_handbooks_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val catRaw = m.str("category").uppercase()
            val cat = when {
                "COOK" in catRaw || "PANTRY" in catRaw || "HERB" in catRaw -> FamilyHowToCategory.COOKING_PRESERVING
                "GARDEN" in catRaw -> FamilyHowToCategory.GARDENING_NATURE
                "KNIT" in catRaw || "SEW" in catRaw -> FamilyHowToCategory.KNITTING_SEWING
                "FISH" in catRaw || "OUTDOOR" in catRaw -> FamilyHowToCategory.FISHING_OUTDOORS
                "CARP" in catRaw || "WELD" in catRaw -> FamilyHowToCategory.CARPENTRY_WELDING
                "SCIEN" in catRaw -> FamilyHowToCategory.SCIENCE_PROSPECTING
                "ENGIN" in catRaw -> FamilyHowToCategory.ENGINEERING_ARCHITECTURE
                "VALUE" in catRaw -> FamilyHowToCategory.FAMILY_VALUES_ETHICS
                else -> FamilyHowToCategory.SELF_SUFFICIENCY
            }
            val gutId = m.int("gutenbergId", 0)
            val rawUrl = m.str("url")
            val isGutenberg = gutId > 0 || "gutenberg.org" in rawUrl.lowercase()
            val pageUrl = rawUrl.ifBlank {
                if (gutId > 0) "https://www.gutenberg.org/ebooks/$gutId" else "https://archive.org/"
            }
            val downloads = if (gutId > 0) {
                listOf(
                    DownloadableAsset(
                        label = "EPUB (Offline Book)",
                        format = "EPUB",
                        url = "https://www.gutenberg.org/ebooks/$gutId.epub3.images"
                    ),
                    DownloadableAsset(
                        label = "Plain Text (Fast Offline)",
                        format = "TXT",
                        url = "https://www.gutenberg.org/cache/epub/$gutId/pg$gutId.txt"
                    )
                )
            } else {
                listOf(
                    DownloadableAsset(
                        label = "Read Online / Archive",
                        format = "HTML",
                        url = pageUrl
                    )
                )
            }
            FamilyHowToHandbook(
                id = id,
                category = cat,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                author = m.str("author").ifBlank { "Public Domain Classic" },
                source = if (isGutenberg) ResearchSource.PROJECT_GUTENBERG else ResearchSource.INTERNET_ARCHIVE,
                summaryEn = m.str("summaryEn"),
                summaryEs = m.str("summaryEs").ifBlank { m.str("summaryEn") },
                pageUrl = pageUrl,
                thumbnailUrl = m.strOrNull("artworkUrl"),
                downloads = downloads
            )
        }
    }

    val catechismSectionsDelta: List<FullCatechismSection> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("catechism_sections_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val pRaw = m.str("pillar").uppercase()
            val pillar = when {
                "PART_2" in pRaw || "SACRAMENT" in pRaw -> CatechismPillar.PART_2_SACRAMENTS
                "PART_3" in pRaw || "LIFE" in pRaw -> CatechismPillar.PART_3_LIFE_IN_CHRIST
                "PART_4" in pRaw || "PRAYER" in pRaw -> CatechismPillar.PART_4_PRAYER
                else -> CatechismPillar.PART_1_CREED
            }
            val keysEn = m.strList("keyArticlesEn")
            FullCatechismSection(
                id = id,
                pillar = pillar,
                divisionLabelEn = m.str("divisionLabelEn").ifBlank { pillar.shortLabelEn },
                divisionLabelEs = m.str("divisionLabelEs").ifBlank { pillar.shortLabelEs },
                cccRange = m.str("cccRange").ifBlank { pillar.cccSpan },
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                scriptureAnchors = m.str("scriptureAnchors"),
                fullTeachingEn = m.str("fullTeachingEn"),
                fullTeachingEs = m.str("fullTeachingEs").ifBlank { m.str("fullTeachingEn") },
                keyArticlesEn = keysEn,
                keyArticlesEs = m.strList("keyArticlesEs").ifEmpty { keysEn },
                livingPracticeEn = m.str("livingPracticeEn"),
                livingPracticeEs = m.str("livingPracticeEs").ifBlank { m.str("livingPracticeEn") }
            )
        }
    }

    val catechismQuizDelta: List<QuizQuestion> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("catechism_quiz_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val promptEn = m.str("promptEn").ifBlank { return@mapNotNull null }
            val optsEn = m.strList("optionsEn")
            if (optsEn.size < 2) return@mapNotNull null
            val optsEs = m.strList("optionsEs").ifEmpty { optsEn }
            val explEn = m.str("explanationEn")
            val explEs = m.str("explanationEs").ifBlank { explEn }
            QuizQuestion(
                id = id,
                promptEn = promptEn,
                promptEs = m.str("promptEs").ifBlank { promptEn },
                optionsEn = optsEn,
                optionsEs = optsEs,
                correctIndex = m.int("correctIndex", 0).coerceIn(0, optsEn.lastIndex),
                explanationEn = explEn,
                explanationEs = explEs,
                speakerNoteEn = explEn.take(120),
                speakerNoteEs = explEs.take(120)
            )
        }
    }

    val stigmataDelta: List<StigmataRecord> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("stigmata_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val nameEn = m.str("nameEn").ifBlank { return@mapNotNull null }
            val recRaw = m.str("recognition").uppercase()
            val recognition = if ("LESSER" in recRaw || "REPORT" in recRaw) {
                StigmataRecognition.LESSER_KNOWN_REPORTED
            } else {
                StigmataRecognition.KNOWN_RECOGNIZED
            }
            StigmataRecord(
                id = id,
                nameEn = nameEn,
                nameEs = m.str("nameEs").ifBlank { nameEn },
                years = m.str("years").ifBlank { "Historical Record" },
                locationEn = m.str("locationEn").ifBlank { "Universal Church" },
                locationEs = m.str("locationEs").ifBlank { m.str("locationEn").ifBlank { "Iglesia Universal" } },
                recognition = recognition,
                typeEn = m.str("typeEn").ifBlank { "Documented Stigmata" },
                typeEs = m.str("typeEs").ifBlank { "Estigmas Documentados" },
                summaryEn = m.str("summaryEn"),
                summaryEs = m.str("summaryEs").ifBlank { m.str("summaryEn") },
                spiritualMeaningEn = m.str("spiritualMeaningEn"),
                spiritualMeaningEs = m.str("spiritualMeaningEs").ifBlank { m.str("spiritualMeaningEn") },
                artworkRes = R.drawable.img_classical_saints_communion_1798052165971,
                wikiSlug = m.str("wikiSlug").ifBlank { nameEn.replace(" ", "_") }
            )
        }
    }

    val consecrationsDelta: List<ConsecrationGuide> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("consecrations_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val rawInstrListEn = m.strList("instructionsEn")
            val rawInstrTextEn = m.str("instructionsEn")
            val storyEn = m.str("storyEn")
            val instrEn = if (rawInstrListEn.size >= 3) {
                rawInstrListEn
            } else {
                listOfNotNull(
                    storyEn.takeIf { it.isNotBlank() }?.let { "1. Background & Inspiration: $it" },
                    rawInstrTextEn.takeIf { it.isNotBlank() }?.let { "2. Preparation Practice: $it" },
                    "3. Act of Consecration & Daily Renewal: Recite the complete consecration prayer below aloud in peace, and renew it each morning with the short daily dedication."
                ).let { list ->
                    if (list.size >= 3) list else listOf(
                        "1. Prepare quietly in prayer and Scripture reading (${m.str("prepDurationEn").ifBlank { "9 Days" }}).",
                        rawInstrTextEn.ifBlank { "2. Reflect daily on God's faithfulness and entrust your household to His grace." },
                        "3. Recite the complete Consecration Prayer below aloud and renew it daily."
                    )
                }
            }
            val rawInstrListEs = m.strList("instructionsEs")
            val rawInstrTextEs = m.str("instructionsEs")
            val storyEs = m.str("storyEs")
            val instrEs = if (rawInstrListEs.size >= 3) {
                rawInstrListEs
            } else {
                listOfNotNull(
                    storyEs.takeIf { it.isNotBlank() }?.let { "1. Historia e Inspiración: $it" },
                    rawInstrTextEs.takeIf { it.isNotBlank() }?.let { "2. Preparación Práctica: $it" },
                    "3. Acto de Consagración y Renovación Diaria: Recita en voz alta la oración completa de consagración y renuévala cada mañana."
                ).let { list ->
                    if (list.size >= 3) list else instrEn
                }
            }
            ConsecrationGuide(
                id = id,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                traditionEn = m.str("traditionEn").ifBlank { "Sacred Tradition" },
                traditionEs = m.str("traditionEs").ifBlank { "Tradición Sagrada" },
                prepDurationEn = m.str("prepDurationEn").ifBlank { "9 or 33 Days" },
                prepDurationEs = m.str("prepDurationEs").ifBlank { "9 o 33 Días" },
                descriptionEn = m.str("descriptionEn"),
                descriptionEs = m.str("descriptionEs").ifBlank { m.str("descriptionEn") },
                instructionsEn = instrEn,
                instructionsEs = instrEs,
                fullPrayerEn = m.str("fullPrayerEn"),
                fullPrayerEs = m.str("fullPrayerEs").ifBlank { m.str("fullPrayerEn") },
                dailyRenewalEn = m.str("dailyRenewalEn"),
                dailyRenewalEs = m.str("dailyRenewalEs").ifBlank { m.str("dailyRenewalEn") },
                artworkRes = R.drawable.img_classical_annunciation_1798037954451
            )
        }
    }

    val fullRosariesDelta: List<FullChapletOrRosaryGuide> by lazy {
        WebAppCatalogSyncLoader.readJsonArray("full_rosaries_delta.json").mapNotNull { item ->
            val m = item.asObj() ?: return@mapNotNull null
            val id = m.str("id").ifBlank { return@mapNotNull null }
            val titleEn = m.str("titleEn").ifBlank { return@mapNotNull null }
            val stepsEn = m.strList("stepByStepInstructionsEn")
            FullChapletOrRosaryGuide(
                id = id,
                titleEn = titleEn,
                titleEs = m.str("titleEs").ifBlank { titleEn },
                originEn = m.str("originEn").ifBlank { "Christian Devotional Heritage" },
                originEs = m.str("originEs").ifBlank { "Herencia Devocional Cristiana" },
                beadStructureEn = m.str("beadStructureEn").ifBlank { "Traditional Chaplet Beads" },
                beadStructureEs = m.str("beadStructureEs").ifBlank { "Cuentas Tradicionales" },
                descriptionEn = m.str("descriptionEn"),
                descriptionEs = m.str("descriptionEs").ifBlank { m.str("descriptionEn") },
                stepByStepInstructionsEn = stepsEn,
                stepByStepInstructionsEs = m.strList("stepByStepInstructionsEs").ifEmpty { stepsEn },
                completePrayersTextEn = m.str("completePrayersTextEn"),
                completePrayersTextEs = m.str("completePrayersTextEs").ifBlank { m.str("completePrayersTextEn") },
                artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
            )
        }
    }
}

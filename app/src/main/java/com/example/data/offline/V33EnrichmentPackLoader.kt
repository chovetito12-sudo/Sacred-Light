package com.example.data.offline

import org.json.JSONArray
import org.json.JSONObject

data class WebAppMusicCreatorDossier(
    val pieceId: String,
    val creatorBioEn: String,
    val creatorBioEs: String,
    val historyEn: String,
    val historyEs: String
)

data class SacredRelicShrineEntry(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val locationEn: String,
    val locationEs: String,
    val era: String,
    val summaryEn: String,
    val summaryEs: String,
    val prayerEn: String,
    val prayerEs: String
)

data class GreatSacredAuthorEntry(
    val id: String,
    val name: String,
    val era: String,
    val tradition: String,
    val famousWorks: String,
    val summaryEn: String,
    val summaryEs: String
)

data class BibleTranslationInterpretationGuide(
    val id: String,
    val code: String,
    val nameEn: String,
    val nameEs: String,
    val methodEn: String,
    val methodEs: String,
    val notesEn: String,
    val notesEs: String
)

data class KidsAnimatedMovieScene(
    val titleEn: String,
    val titleEs: String,
    val narrationEn: String,
    val narrationEs: String
)

data class KidsAnimatedMovie(
    val id: String,
    val sceneKey: String,
    val emoji: String,
    val titleEn: String,
    val titleEs: String,
    val duration: String,
    val verseRef: String,
    val chimeNotes: List<Int>,
    val lessonEn: String,
    val lessonEs: String,
    val scenes: List<KidsAnimatedMovieScene>
)

data class KidsMiniEbookChapter(
    val headingEn: String,
    val headingEs: String,
    val bodyEn: String,
    val bodyEs: String
)

data class KidsMiniEbook(
    val id: String,
    val emoji: String,
    val titleEn: String,
    val titleEs: String,
    val ageRange: String,
    val verseRef: String,
    val chapters: List<KidsMiniEbookChapter>
)

data class KidsCraftActivity(
    val id: String,
    val emoji: String,
    val titleEn: String,
    val titleEs: String,
    val time: String,
    val materialsEn: String,
    val materialsEs: String,
    val stepsEn: List<String>,
    val stepsEs: List<String>,
    val scriptureRef: String
)

data class KidsInteractiveExercise(
    val id: String,
    val type: String,
    val promptEn: String,
    val promptEs: String,
    val optionsEn: List<String>,
    val optionsEs: List<String>,
    val answerIndex: Int,
    val explainEn: String,
    val explainEs: String
)

data class MusicDossiersAndChordsPack(
    val creatorDossiers: Map<String, WebAppMusicCreatorDossier> = emptyMap(),
    val ukuleleChords: Map<String, String> = emptyMap(),
    val mandolinChords: Map<String, String> = emptyMap(),
    val pianoChords: Map<String, String> = emptyMap()
)

data class V33EnrichmentPack(
    val relicsAndShrines: List<SacredRelicShrineEntry> = emptyList(),
    val greatAuthorsAndTranslators: List<GreatSacredAuthorEntry> = emptyList(),
    val bibleTranslationsAndInterpretations: List<BibleTranslationInterpretationGuide> = emptyList(),
    val kidsAnimatedMovies: List<KidsAnimatedMovie> = emptyList(),
    val kidsMiniEbooks: List<KidsMiniEbook> = emptyList(),
    val kidsCraftsAndExercises: List<KidsCraftActivity> = emptyList(),
    val kidsInteractiveExercises: List<KidsInteractiveExercise> = emptyList()
)

/**
 * 100% offline loader for v33.0 Sacred Light enrichment assets:
 * - music_dossiers_and_chords.json (28 Composer Dossiers + 72 Ukulele/Mandolin/Piano Chord Diagrams)
 * - v33_enrichment_pack.json (18 Sacred Relics & Shrines, 24 Great Sacred Authors & Bible Translators,
 *   12 Bible Translations & Four-Senses Hermeneutics Guides, 12 Kids Animated Mini-Movies,
 *   12 Kids Illustrated Mini-Ebooks, 12 Family Crafts & Exercises, and 16 Interactive Kids Challenges)
 */
object V33EnrichmentPackLoader {

    private fun readAssetText(fileName: String): String? {
        val obj = WebAppCatalogSyncLoader.readJsonObject(fileName)
        return obj?.toString()
    }

    private fun JSONObject.str(key: String, fallback: String = ""): String {
        val v = optString(key, "")
        return if (v.isBlank() || v == "null") fallback else v
    }

    private fun JSONObject.strList(key: String): List<String> {
        val arr = optJSONArray(key) ?: return emptyList()
        return buildList {
            for (i in 0 until arr.length()) {
                val s = arr.optString(i, "")
                if (s.isNotBlank()) add(s)
            }
        }
    }

    private fun JSONObject.intList(key: String): List<Int> {
        val arr = optJSONArray(key) ?: return emptyList()
        return buildList {
            for (i in 0 until arr.length()) {
                add(arr.optInt(i, 60))
            }
        }
    }

    private fun JSONObject.stringMap(key: String): Map<String, String> {
        val o = optJSONObject(key) ?: return emptyMap()
        val out = LinkedHashMap<String, String>()
        val keys = o.keys()
        while (keys.hasNext()) {
            val k = keys.next()
            val v = o.optString(k, "")
            if (v.isNotBlank()) out[k] = v
        }
        return out
    }

    val musicDossiersAndChords: MusicDossiersAndChordsPack by lazy {
        val raw = WebAppCatalogSyncLoader.readJsonObject("music_dossiers_and_chords.json")
            ?: return@lazy MusicDossiersAndChordsPack()
        val root = runCatching { JSONObject(raw.toString()) }.getOrNull()
        // Parse directly from the Map<String, Any?> returned by WebAppCatalogSyncLoader
        @Suppress("UNCHECKED_CAST")
        fun mapObj(v: Any?): Map<String, Any?>? = v as? Map<String, Any?>

        val dossiersRaw = mapObj(raw["creatorDossiers"]).orEmpty()
        val dossiers = LinkedHashMap<String, WebAppMusicCreatorDossier>()
        dossiersRaw.forEach { (pieceId, v) ->
            val m = mapObj(v) ?: return@forEach
            val bioEn = m["creatorBioEn"]?.toString().orEmpty()
            val bioEs = m["creatorBioEs"]?.toString().orEmpty().ifBlank { bioEn }
            val histEn = m["historyEn"]?.toString().orEmpty().ifBlank { m["storyEn"]?.toString().orEmpty() }
            val histEs = m["historyEs"]?.toString().orEmpty().ifBlank { histEn }
            if (bioEn.isNotBlank() || histEn.isNotBlank()) {
                dossiers[pieceId] = WebAppMusicCreatorDossier(
                    pieceId = pieceId,
                    creatorBioEn = bioEn,
                    creatorBioEs = bioEs,
                    historyEn = histEn,
                    historyEs = histEs
                )
            }
        }
        fun strMap(key: String): Map<String, String> =
            mapObj(raw[key]).orEmpty().mapValues { it.value?.toString().orEmpty() }.filterValues { it.isNotBlank() }

        MusicDossiersAndChordsPack(
            creatorDossiers = dossiers,
            ukuleleChords = strMap("ukuleleChords"),
            mandolinChords = strMap("mandolinChords"),
            pianoChords = strMap("pianoChords")
        )
    }

    val enrichmentPack: V33EnrichmentPack by lazy {
        val raw = WebAppCatalogSyncLoader.readJsonObject("v33_enrichment_pack.json")
            ?: return@lazy V33EnrichmentPack()

        @Suppress("UNCHECKED_CAST")
        fun asObj(v: Any?): Map<String, Any?>? = v as? Map<String, Any?>
        @Suppress("UNCHECKED_CAST")
        fun asArr(v: Any?): List<Any?> = (v as? List<Any?>).orEmpty()
        fun Map<String, Any?>.s(key: String, def: String = ""): String =
            this[key]?.toString()?.takeIf { it.isNotBlank() && it != "null" } ?: def
        fun Map<String, Any?>.sList(key: String): List<String> =
            asArr(this[key]).mapNotNull { it?.toString()?.takeIf { str -> str.isNotBlank() } }
        fun Map<String, Any?>.iList(key: String): List<Int> =
            asArr(this[key]).mapNotNull { (it as? Number)?.toInt() ?: it?.toString()?.toIntOrNull() }

        val relics = asArr(raw["relicsAndShrines"]).mapNotNull { item ->
            val m = asObj(item) ?: return@mapNotNull null
            val id = m.s("id").ifBlank { return@mapNotNull null }
            SacredRelicShrineEntry(
                id = id,
                nameEn = m.s("nameEn"),
                nameEs = m.s("nameEs", m.s("nameEn")),
                locationEn = m.s("locationEn"),
                locationEs = m.s("locationEs", m.s("locationEn")),
                era = m.s("era"),
                summaryEn = m.s("summaryEn"),
                summaryEs = m.s("summaryEs", m.s("summaryEn")),
                prayerEn = m.s("prayerEn"),
                prayerEs = m.s("prayerEs", m.s("prayerEn"))
            )
        }

        val authors = asArr(raw["greatAuthorsAndTranslators"]).mapNotNull { item ->
            val m = asObj(item) ?: return@mapNotNull null
            val id = m.s("id").ifBlank { return@mapNotNull null }
            GreatSacredAuthorEntry(
                id = id,
                name = m.s("name"),
                era = m.s("era"),
                tradition = m.s("tradition"),
                famousWorks = m.s("famousWorks"),
                summaryEn = m.s("summaryEn"),
                summaryEs = m.s("summaryEs", m.s("summaryEn"))
            )
        }

        val translations = asArr(raw["bibleTranslationsAndInterpretations"]).mapNotNull { item ->
            val m = asObj(item) ?: return@mapNotNull null
            val id = m.s("id").ifBlank { return@mapNotNull null }
            BibleTranslationInterpretationGuide(
                id = id,
                code = m.s("code"),
                nameEn = m.s("nameEn"),
                nameEs = m.s("nameEs", m.s("nameEn")),
                methodEn = m.s("methodEn"),
                methodEs = m.s("methodEs", m.s("methodEn")),
                notesEn = m.s("notesEn"),
                notesEs = m.s("notesEs", m.s("notesEn"))
            )
        }

        val movies = asArr(raw["kidsAnimatedMovies"]).mapNotNull { item ->
            val m = asObj(item) ?: return@mapNotNull null
            val id = m.s("id").ifBlank { return@mapNotNull null }
            val scenes = asArr(m["scenes"]).mapNotNull { sc ->
                val sm = asObj(sc) ?: return@mapNotNull null
                KidsAnimatedMovieScene(
                    titleEn = sm.s("titleEn"),
                    titleEs = sm.s("titleEs", sm.s("titleEn")),
                    narrationEn = sm.s("narrationEn"),
                    narrationEs = sm.s("narrationEs", sm.s("narrationEn"))
                )
            }
            KidsAnimatedMovie(
                id = id,
                sceneKey = m.s("sceneKey", "creation_sky"),
                emoji = m.s("emoji", "🎬"),
                titleEn = m.s("titleEn"),
                titleEs = m.s("titleEs", m.s("titleEn")),
                duration = m.s("duration", "2 min"),
                verseRef = m.s("verseRef"),
                chimeNotes = m.iList("chimeNotes").ifEmpty { listOf(60, 64, 67, 72) },
                lessonEn = m.s("lessonEn"),
                lessonEs = m.s("lessonEs", m.s("lessonEn")),
                scenes = scenes
            )
        }

        val ebooks = asArr(raw["kidsMiniEbooks"]).mapNotNull { item ->
            val m = asObj(item) ?: return@mapNotNull null
            val id = m.s("id").ifBlank { return@mapNotNull null }
            val chapters = asArr(m["chapters"]).mapNotNull { ch ->
                val cm = asObj(ch) ?: return@mapNotNull null
                KidsMiniEbookChapter(
                    headingEn = cm.s("headingEn"),
                    headingEs = cm.s("headingEs", cm.s("headingEn")),
                    bodyEn = cm.s("bodyEn"),
                    bodyEs = cm.s("bodyEs", cm.s("bodyEn"))
                )
            }
            KidsMiniEbook(
                id = id,
                emoji = m.s("emoji", "📖"),
                titleEn = m.s("titleEn"),
                titleEs = m.s("titleEs", m.s("titleEn")),
                ageRange = m.s("ageRange", "Ages 4–10"),
                verseRef = m.s("verseRef"),
                chapters = chapters
            )
        }

        val crafts = asArr(raw["kidsCraftsAndExercises"]).mapNotNull { item ->
            val m = asObj(item) ?: return@mapNotNull null
            val id = m.s("id").ifBlank { return@mapNotNull null }
            KidsCraftActivity(
                id = id,
                emoji = m.s("emoji", "🎨"),
                titleEn = m.s("titleEn"),
                titleEs = m.s("titleEs", m.s("titleEn")),
                time = m.s("time", "15 min"),
                materialsEn = m.s("materialsEn"),
                materialsEs = m.s("materialsEs", m.s("materialsEn")),
                stepsEn = m.sList("stepsEn"),
                stepsEs = m.sList("stepsEs").ifEmpty { m.sList("stepsEn") },
                scriptureRef = m.s("scriptureRef")
            )
        }

        val exercises = asArr(raw["kidsInteractiveExercises"]).mapNotNull { item ->
            val m = asObj(item) ?: return@mapNotNull null
            val id = m.s("id").ifBlank { return@mapNotNull null }
            KidsInteractiveExercise(
                id = id,
                type = m.s("type", "FILL_BLANK"),
                promptEn = m.s("promptEn"),
                promptEs = m.s("promptEs", m.s("promptEn")),
                optionsEn = m.sList("optionsEn"),
                optionsEs = m.sList("optionsEs").ifEmpty { m.sList("optionsEn") },
                answerIndex = (m["answerIndex"] as? Number)?.toInt() ?: 0,
                explainEn = m.s("explainEn"),
                explainEs = m.s("explainEs", m.s("explainEn"))
            )
        }

        V33EnrichmentPack(
            relicsAndShrines = relics,
            greatAuthorsAndTranslators = authors,
            bibleTranslationsAndInterpretations = translations,
            kidsAnimatedMovies = movies,
            kidsMiniEbooks = ebooks,
            kidsCraftsAndExercises = crafts,
            kidsInteractiveExercises = exercises
        )
    }
}

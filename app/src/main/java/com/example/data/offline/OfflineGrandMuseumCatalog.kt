package com.example.data.offline

import android.content.Context
import com.example.R
import com.example.data.museum.LiveMuseumArtwork
import com.example.data.museum.MuseumArtCategory
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * Unified 100% Offline Grand Sacred Art Museum & Relics Catalog (2,564+ Distinct Works).
 * Aggregates ALL bundled offline museum masterworks, relics, statues, devotional galleries,
 * 550+ real public-domain Saint & Apparition portraits, classical Bible paintings,
 * antique Holy Land maps, illuminated manuscript plates, AND all 1,413+ verified
 * Cleveland Museum of Art Open Access (CC0) works loaded from grand_museum_2564.json!
 */
object OfflineGrandMuseumCatalog {

    @Volatile
    private var cachedArchiveEn: List<LiveMuseumArtwork>? = null

    @Volatile
    private var cachedArchiveEs: List<LiveMuseumArtwork>? = null

    private fun mapCategoryString(raw: String): MuseumArtCategory {
        return when (raw.uppercase()) {
            "RELICS" -> MuseumArtCategory.RELICS
            "STATUES" -> MuseumArtCategory.STATUES
            "PAINTINGS", "BIBLICAL_SCENES", "STORYBOOK_ART" -> MuseumArtCategory.PAINTINGS
            "SAINTS_PORTRAITS", "THE_SAINTS" -> MuseumArtCategory.THE_SAINTS
            "HOLY_MOTHER_MARY", "MARIAN_APPARITIONS" -> MuseumArtCategory.HOLY_MOTHER_MARY
            "JESUS_CHRIST" -> MuseumArtCategory.JESUS_CHRIST
            "GOD_THE_FATHER" -> MuseumArtCategory.GOD_THE_FATHER
            "THE_HOLY_SPIRIT" -> MuseumArtCategory.THE_HOLY_SPIRIT
            "EARTH_AND_CREATION", "EARTH_CREATION" -> MuseumArtCategory.EARTH_CREATION
            "ILLUMINATED_MANUSCRIPTS" -> MuseumArtCategory.ILLUMINATED_MANUSCRIPTS
            "STAINED_GLASS", "ICONS_AND_ALTARS", "ICONS_GLASS" -> MuseumArtCategory.ICONS_GLASS
            "ANGELS_AND_SAINTS", "ANGELS" -> MuseumArtCategory.ANGELS
            "CATHEDRALS" -> MuseumArtCategory.CATHEDRALS
            else -> MuseumArtCategory.DEVOTIONAL
        }
    }

    private fun loadBundledGrandMuseum2564(context: Context, isEs: Boolean): List<LiveMuseumArtwork> {
        val list = ArrayList<LiveMuseumArtwork>(2600)
        try {
            val stream = context.assets.open("offline_data/webapp_sync/grand_museum_2564.json")
            val jsonText = BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
            val arr = JSONArray(jsonText)
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("id", "gm_$i")
                val title = if (isEs) {
                    o.optString("titleEs", "").ifBlank { o.optString("titleEn", "Sacred Artwork") }
                } else {
                    o.optString("titleEn", "Sacred Artwork")
                }
                val artist = o.optString("artist", "").trim()
                val year = o.optString("year", "").trim()
                val byline = listOf(artist, year).filter { it.isNotBlank() }.joinToString(" • ")
                    .ifBlank { "Public Domain Archive" }
                val location = if (isEs) {
                    o.optString("locationEs", "").ifBlank { o.optString("locationEn", "") }
                } else {
                    o.optString("locationEn", "")
                }
                val source = o.optString("source", "Sacred Light Archive")
                val institution = listOf(location, source).filter { it.isNotBlank() }.joinToString(" • ")
                val medium = if (isEs) {
                    o.optString("mediumEs", "").ifBlank { o.optString("mediumEn", "") }
                } else {
                    o.optString("mediumEn", "")
                }
                val story = if (isEs) {
                    o.optString("storyEs", "").ifBlank { o.optString("storyEn", "") }
                } else {
                    o.optString("storyEn", "")
                }
                val symbolism = if (isEs) {
                    o.optString("symbolismEs", "").ifBlank { o.optString("symbolismEn", "") }
                } else {
                    o.optString("symbolismEn", "")
                }
                val dimensions = o.optString("dimensions", "").trim()
                val provenance = o.optString("provenance", "").trim()
                val notes = buildString {
                    if (story.isNotBlank()) append(story)
                    if (symbolism.isNotBlank()) {
                        if (isNotEmpty()) append("\n\n")
                        append(if (isEs) "Simbolismo: " else "Symbolism: ")
                        append(symbolism)
                    }
                    val tech = listOf(medium, dimensions, provenance).filter { it.isNotBlank() }.joinToString(" • ")
                    if (tech.isNotBlank()) {
                        if (isNotEmpty()) append("\n\n")
                        append(tech)
                    }
                    if (isEmpty()) {
                        append(if (isEs) "Obra sagrada histórica de dominio público." else "Historic public-domain sacred masterwork.")
                    }
                }
                var imageUrl = o.optString("imageUrl", "").trim()
                if (imageUrl.startsWith("/api/android-asset/app/src/main/assets/")) {
                    val rel = imageUrl.removePrefix("/api/android-asset/app/src/main/assets/")
                    imageUrl = "file:///android_asset/$rel"
                } else if (imageUrl.startsWith("/api/")) {
                    imageUrl = "https://sacred-light.ai.studio$imageUrl"
                }
                val sourceUrl = o.optString("sourceUrl", "").ifBlank {
                    "https://commons.wikimedia.org/w/index.php?search=${title.replace(" ", "+")}"
                }
                val rawCat = o.optString("category", "PAINTINGS")
                val cat = mapCategoryString(rawCat)
                list.add(
                    LiveMuseumArtwork(
                        id = id,
                        title = title,
                        artistAndDate = byline,
                        institution = institution,
                        mediumOrNotes = notes,
                        imageUrl = imageUrl,
                        sourcePageUrl = sourceUrl,
                        category = cat,
                        fallbackDrawableRes = fallbackDrawableForCategory(cat),
                        isOfflineBundled = true
                    )
                )
            }
        } catch (_: Throwable) {
            // Gracefully fall back to Kotlin-compiled offline collections if JSON unavailable in pure JVM test
        }
        return list
    }

    private fun fallbackDrawableForCategory(cat: MuseumArtCategory): Int = when (cat) {
        MuseumArtCategory.HOLY_MOTHER_MARY -> R.drawable.img_hero_sanctuary_1798035482719
        MuseumArtCategory.ANGELS -> R.drawable.img_kids_angels_chorus_1798052168993
        MuseumArtCategory.EARTH_CREATION -> R.drawable.img_kids_ark_wonder_1798037955431
        else -> R.drawable.img_classical_good_shepherd_1798037955611
    }

    private fun matchesTheme(art: LiveMuseumArtwork, cat: MuseumArtCategory): Boolean {
        if (cat == MuseumArtCategory.ALL) return true
        if (art.category == cat) return true
        val text = "${art.title} ${art.mediumOrNotes} ${art.institution}".lowercase()
        return when (cat) {
            MuseumArtCategory.HOLY_MOTHER_MARY ->
                "mary" in text || "maría" in text || "madonna" in text || "guadalupe" in text ||
                    "lourdes" in text || "fátima" in text || "fatima" in text || "immaculate" in text ||
                    "inmaculada" in text || "annunciation" in text || "anunciación" in text ||
                    "pietà" in text || "pieta" in text || "our lady" in text || "nuestra señora" in text ||
                    "virgen" in text || "virgin" in text || "rosary" in text || "rosario" in text
            MuseumArtCategory.JESUS_CHRIST ->
                "jesus" in text || "jesús" in text || "christ" in text || "cristo" in text ||
                    "shepherd" in text || "pastor" in text || "crucifix" in text || "resurrection" in text ||
                    "resurrección" in text || "nativity" in text || "natividad" in text || "last supper" in text ||
                    "última cena" in text || "sacred heart" in text || "sagrado corazón" in text ||
                    "divine mercy" in text || "divina misericordia" in text || "transfiguration" in text ||
                    "pantocrator" in text || "calvary" in text || "emmaus" in text || "eucharist" in text ||
                    "shroud" in text || "sábana santa" in text || "crown of thorns" in text
            MuseumArtCategory.GOD_THE_FATHER ->
                "father" in text || "padre" in text || "trinity" in text || "trinidad" in text ||
                    "creation" in text || "creación" in text || "ancient of days" in text || "sinai" in text ||
                    "burning bush" in text || "zarza" in text || "genesis" in text || "génesis" in text ||
                    "abraham" in text || "cosmos" in text || "almighty" in text || "todopoderoso" in text
            MuseumArtCategory.THE_HOLY_SPIRIT ->
                "holy spirit" in text || "espíritu santo" in text || "pentecost" in text ||
                    "pentecostés" in text || "dove" in text || "paloma" in text || "baptism" in text ||
                    "bautismo" in text || "paraclete" in text || "stained glass" in text || "vitral" in text
            MuseumArtCategory.THE_SAINTS ->
                "saint" in text || "san " in text || "santa " in text || "blessed" in text ||
                    "beato" in text || "martyr" in text || "mártir" in text || "apostle" in text ||
                    "apóstol" in text || "francis" in text || "therese" in text ||
                    "augustine" in text || "aquinas" in text || "juan diego" in text
            MuseumArtCategory.EARTH_CREATION ->
                "earth" in text || "tierra" in text || "creation" in text || "creación" in text ||
                    "garden" in text || "jardín" in text || "eden" in text || "edén" in text ||
                    "noah" in text || "noé" in text || "assisi" in text || "asís" in text ||
                    "birds" in text || "aves" in text || "sea" in text || "mar" in text ||
                    "holy land" in text || "tierra santa" in text || "map" in text || "mapa" in text ||
                    "animals" in text || "animales" in text || "mountain" in text || "monte" in text
            MuseumArtCategory.ILLUMINATED_MANUSCRIPTS ->
                "manuscript" in text || "manuscrito" in text || "folio" in text || "codex" in text ||
                    "códice" in text || "psalter" in text || "book of hours" in text || "illuminated" in text
            MuseumArtCategory.ANGELS ->
                "angel" in text || "ángel" in text || "archangel" in text || "arcángel" in text ||
                    "michael" in text || "gabriel" in text || "raphael" in text || "cherub" in text ||
                    "seraph" in text
            MuseumArtCategory.DEVOTIONAL ->
                "devotional" in text || "devocional" in text || "rosary" in text || "rosario" in text ||
                    "sacred heart" in text || "prayer" in text || "oración" in text || "altar" in text
            else -> false
        }
    }

    /**
     * Builds the complete 100% offline master list of 2,564+ distinct artworks across all bundled
     * sources (Grand Museum 2,564 archive incl. 1,413 Cleveland Museum of Art CC0 items +
     * Curated Museum + Relics + Statues + Devotional Galleries + 550+ Saint/Apparition portraits +
     * Classical Bible Art + Antique Maps + Illuminated Manuscript Folios).
     */
    fun buildAllOfflineArtworks(context: Context, isEs: Boolean): List<LiveMuseumArtwork> {
        val cached = if (isEs) cachedArchiveEs else cachedArchiveEn
        if (cached != null) return cached

        val out = ArrayList<LiveMuseumArtwork>(2700)
        val seenKeys = HashSet<String>(4096)

        fun addUnique(item: LiveMuseumArtwork) {
            val key = item.id.ifBlank { item.imageUrl }
            if (seenKeys.add(key)) {
                out.add(item)
            }
        }

        // 1. All Curated Sacred Museum Masterworks (Relics, Statues, Paintings, Icons, Cathedrals)
        OfflineSacredMuseumAndManuscriptsData.curatedArtworks.forEach { art ->
            addUnique(art.toLiveArtwork(isEs, context))
        }

        // 2. All Dedicated Devotional Gallery Artworks
        OfflineDevotionalArtGalleryData.allDevotionalArtworks.forEach { dev ->
            val mappedCategory = when (dev.theme) {
                DevotionalArtTheme.HOLY_MOTHER_MARY -> MuseumArtCategory.HOLY_MOTHER_MARY
                DevotionalArtTheme.JESUS_CHRIST -> MuseumArtCategory.JESUS_CHRIST
                DevotionalArtTheme.GOD_THE_FATHER -> MuseumArtCategory.GOD_THE_FATHER
                DevotionalArtTheme.THE_HOLY_SPIRIT -> MuseumArtCategory.THE_HOLY_SPIRIT
                DevotionalArtTheme.EARTH_AND_CREATION -> MuseumArtCategory.EARTH_CREATION
                DevotionalArtTheme.THE_SAINTS -> MuseumArtCategory.THE_SAINTS
                DevotionalArtTheme.ALL -> MuseumArtCategory.DEVOTIONAL
            }
            val wikiQuery = dev.titleEn.replace(" ", "+")
            addUnique(
                LiveMuseumArtwork(
                    id = dev.id,
                    title = if (isEs) dev.titleEs else dev.titleEn,
                    artistAndDate = dev.artistAndYear,
                    institution = dev.sourceOrMuseum,
                    mediumOrNotes = if (isEs) dev.descriptionEs else dev.descriptionEn,
                    imageUrl = dev.assetUri.orEmpty(),
                    sourcePageUrl = "https://commons.wikimedia.org/w/index.php?search=$wikiQuery",
                    category = mappedCategory,
                    fallbackDrawableRes = dev.fallbackDrawableRes,
                    isOfflineBundled = true
                )
            )
        }

        // 3. Full 2,564+ Grand Museum Archive (includes 1,413 Cleveland Museum of Art CC0 works,
        //    387 Illuminated Manuscript folios, 547 Saints/Apparitions, 45 Storybook Plates, 22 Maps)
        loadBundledGrandMuseum2564(context, isEs).forEach { addUnique(it) }

        // 4. All Bundled Historical Apparition & Stigmata Artworks
        OfflineApparitionsCompendiumData.allApparitions.forEach { app ->
            val assetUri = OfflineBundledArtResolver.saintAssetUri(context, app.id) ?: return@forEach
            val subjectKind = OfflineApparitionsAndStigmataExpansion.subjectKindFor(app)
            val cat = when (subjectKind) {
                ApparitionSubjectKind.MARIAN -> MuseumArtCategory.HOLY_MOTHER_MARY
                ApparitionSubjectKind.JESUS -> MuseumArtCategory.JESUS_CHRIST
                ApparitionSubjectKind.ANGEL -> MuseumArtCategory.ANGELS
                ApparitionSubjectKind.SAINT -> MuseumArtCategory.THE_SAINTS
                ApparitionSubjectKind.ALL -> MuseumArtCategory.PAINTINGS
            }
            addUnique(
                LiveMuseumArtwork(
                    id = "art_app_${app.id}",
                    title = app.displayTitle(isEs),
                    artistAndDate = "${app.year} • ${app.displayLocation(isEs)}",
                    institution = if (isEs) app.status.labelEs else app.status.labelEn,
                    mediumOrNotes = "${app.displaySummary(isEs)}\n\n${app.displayMessage(isEs)}",
                    imageUrl = assetUri,
                    sourcePageUrl = app.wikipediaUrl(isEs),
                    category = cat,
                    fallbackDrawableRes = app.artworkRes,
                    isOfflineBundled = true
                )
            )
        }

        // 5. All Bundled Saint, Blessed, Martyr & Venerable Historical Paintings & Portraits
        OfflineSaintsCompendium.allSaints.forEach { saint ->
            val assetUri = OfflineBundledArtResolver.saintAssetUri(context, saint.id) ?: return@forEach
            val feastStr = "${saint.month}/${saint.day}"
            addUnique(
                LiveMuseumArtwork(
                    id = "art_saint_${saint.id}",
                    title = saint.displayName(isEs),
                    artistAndDate = "${saint.displayEra(isEs)} • ${if (isEs) "Fiesta" else "Feast"}: $feastStr",
                    institution = "${saint.displayTitle(isEs)} • ${saint.displayPatronage(isEs)}",
                    mediumOrNotes = saint.displayBio(isEs),
                    imageUrl = assetUri,
                    sourcePageUrl = saint.wikipediaUrl(isEs),
                    category = MuseumArtCategory.THE_SAINTS,
                    fallbackDrawableRes = saint.artworkRes,
                    isOfflineBundled = true
                )
            )
        }

        // 6. All Classical Public-Domain Bible Masterwork Illustrations
        OfflineBundledArtResolver.allKidsIllustrationEntries(context).forEach { (key, uri) ->
            val niceTitle = key.removePrefix("kids_")
                .split("_")
                .joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } }
            val lower = key.lowercase()
            val cat = when {
                "mary" in lower || "annunciation" in lower -> MuseumArtCategory.HOLY_MOTHER_MARY
                "creation" in lower || "noah" in lower || "francis" in lower -> MuseumArtCategory.EARTH_CREATION
                "abraham" in lower || "moses" in lower || "elijah" in lower || "daniel" in lower -> MuseumArtCategory.GOD_THE_FATHER
                "jesus" in lower || "nativity" in lower || "shepherd" in lower || "resurrection" in lower ||
                    "storm" in lower || "loaves" in lower || "samaritan" in lower || "palm" in lower -> MuseumArtCategory.JESUS_CHRIST
                else -> MuseumArtCategory.PAINTINGS
            }
            addUnique(
                LiveMuseumArtwork(
                    id = "art_bible_$key",
                    title = if (isEs) "Obra Bíblica Clásica: $niceTitle" else "Classical Bible Masterwork: $niceTitle",
                    artistAndDate = "19th c. Classical Sacred Illustration Archive",
                    institution = if (isEs) "Colección Bíblica de Dominio Público (Offline)" else "Public-Domain Biblical Art Collection (Offline)",
                    mediumOrNotes = if (isEs) {
                        "Ilustración bíblica histórica de dominio público que representa $niceTitle con gran reverencia y detalle clásico."
                    } else {
                        "Historic public-domain biblical painting depicting $niceTitle, preserved offline in high clarity for prayerful contemplation."
                    },
                    imageUrl = uri,
                    sourcePageUrl = "https://commons.wikimedia.org/w/index.php?search=${niceTitle.replace(" ", "+")}+painting",
                    category = cat,
                    fallbackDrawableRes = R.drawable.img_classical_good_shepherd_1798037955611,
                    isOfflineBundled = true
                )
            )
        }

        // 7. All Antique Holy Land & Creation Cartography Plates
        OfflineBiblicalMapsData.allMaps.forEach { mapItem ->
            val uri = OfflineBundledArtResolver.mapAssetUri(context, mapItem.id) ?: return@forEach
            addUnique(
                LiveMuseumArtwork(
                    id = "art_map_${mapItem.id}",
                    title = mapItem.displayTitle(isEs),
                    artistAndDate = mapItem.displayCreator(isEs),
                    institution = mapItem.displayMedium(isEs),
                    mediumOrNotes = "${mapItem.displayDescription(isEs)}\n\n${mapItem.displayScriptureNote(isEs)}",
                    imageUrl = uri,
                    sourcePageUrl = "https://commons.wikimedia.org/w/index.php?search=${mapItem.titleEn.replace(" ", "+")}",
                    category = MuseumArtCategory.EARTH_CREATION,
                    fallbackDrawableRes = mapItem.fallbackDrawableRes,
                    isOfflineBundled = true
                )
            )
        }

        // 8. All Digitized Illuminated Manuscript Miniatures & Gold-Leaf Folios
        OfflineSacredMuseumAndManuscriptsData.historicalManuscripts.forEach { codex ->
            val bundledScans = OfflineBundledArtResolver.rawBundledScansForCodex(context, codex.id)
            bundledScans.forEachIndexed { idx, folio ->
                addUnique(
                    LiveMuseumArtwork(
                        id = "art_ms_${codex.id}_$idx",
                        title = "${if (isEs) codex.titleEs else codex.titleEn} — ${folio.folioTitle}",
                        artistAndDate = if (isEs) codex.dateAndOriginEs else codex.dateAndOriginEn,
                        institution = if (isEs) codex.libraryEs else codex.libraryEn,
                        mediumOrNotes = if (isEs) folio.captionEs.ifBlank { codex.summaryEs } else folio.captionEn.ifBlank { codex.summaryEn },
                        imageUrl = folio.imageUrl,
                        sourcePageUrl = folio.sourcePageUrl.ifBlank { codex.officialArchiveUrl },
                        category = MuseumArtCategory.ILLUMINATED_MANUSCRIPTS,
                        fallbackDrawableRes = codex.coverDrawableRes,
                        isOfflineBundled = true
                    )
                )
            }
        }

        if (isEs) cachedArchiveEs = out else cachedArchiveEn = out
        return out
    }

    /**
     * Returns an auto-revolving list of story-matched sacred artworks for Today's Daily Reflection
     * or age-appropriate storybook artworks for Kids Garden.
     */
    fun revolvingArtworksFor(
        context: Context,
        isEs: Boolean,
        topicHint: String,
        kidsOnly: Boolean,
        maxItems: Int = 12
    ): List<LiveMuseumArtwork> {
        val all = buildAllOfflineArtworks(context, isEs)
        if (kidsOnly) {
            val kidsArt = all.filter { art ->
                art.id.startsWith("art_bible_") ||
                    art.id.startsWith("kids_") ||
                    art.institution.contains("Storybook", ignoreCase = true) ||
                    art.category == MuseumArtCategory.EARTH_CREATION ||
                    art.title.contains("Noah", ignoreCase = true) ||
                    art.title.contains("Shepherd", ignoreCase = true) ||
                    art.title.contains("Angel", ignoreCase = true) ||
                    art.title.contains("Francis", ignoreCase = true)
            }.filter { it.imageUrl.isNotBlank() }
            return kidsArt.take(maxItems).ifEmpty { all.take(maxItems) }
        }

        val keywords = topicHint.lowercase()
            .split(Regex("[^a-zA-Záéíóúñ]+"))
            .filter { it.length >= 4 }
            .distinct()
        val matched = if (keywords.isNotEmpty()) {
            all.filter { art ->
                art.imageUrl.isNotBlank() && keywords.any { kw ->
                    art.title.contains(kw, ignoreCase = true) ||
                        art.mediumOrNotes.contains(kw, ignoreCase = true)
                }
            }
        } else {
            emptyList()
        }
        val fallback = all.filter {
            it.imageUrl.isNotBlank() && (
                it.category == MuseumArtCategory.JESUS_CHRIST ||
                    it.category == MuseumArtCategory.HOLY_MOTHER_MARY ||
                    it.category == MuseumArtCategory.PAINTINGS ||
                    it.category == MuseumArtCategory.RELICS
                )
        }
        return (matched + fallback).distinctBy { it.id }.take(maxItems)
    }

    fun filterArtworks(
        allOffline: List<LiveMuseumArtwork>,
        category: MuseumArtCategory,
        query: String
    ): List<LiveMuseumArtwork> {
        val q = query.trim()
        return allOffline.filter { art ->
            val catOk = matchesTheme(art, category)
            val searchOk = q.isEmpty() ||
                art.title.contains(q, ignoreCase = true) ||
                art.artistAndDate.contains(q, ignoreCase = true) ||
                art.institution.contains(q, ignoreCase = true) ||
                art.mediumOrNotes.contains(q, ignoreCase = true)
            catOk && searchOk
        }
    }
}

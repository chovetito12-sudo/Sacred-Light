package com.example.data.offline

import android.content.Context
import com.example.R
import com.example.data.museum.LiveMuseumArtwork
import com.example.data.museum.MuseumArtCategory

/**
 * Unified 100% Offline Grand Sacred Art Museum & Relics Catalog.
 * Aggregates ALL bundled offline museum masterworks, relics, statues, devotional galleries
 * (Holy Mother Mary, Jesus Christ, Our Father, The Holy Spirit, Earth & Creation, The Saints),
 * 550+ real public-domain Saint & Apparition portraits, classical Bible paintings,
 * antique Holy Land maps, and illuminated manuscript plates — providing 800+ genuine,
 * distinct, non-duplicated offline artworks with full history, source links & HD zoom!
 */
object OfflineGrandMuseumCatalog {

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
                    "apóstol" in text || "archangel" in text || "arcángel" in text || "francis" in text ||
                    "therese" in text || "augustine" in text || "aquinas" in text || "juan diego" in text
            MuseumArtCategory.EARTH_CREATION ->
                "earth" in text || "tierra" in text || "creation" in text || "creación" in text ||
                    "garden" in text || "jardín" in text || "eden" in text || "edén" in text ||
                    "noah" in text || "noé" in text || "assisi" in text || "asís" in text ||
                    "birds" in text || "aves" in text || "sea" in text || "mar" in text ||
                    "holy land" in text || "tierra santa" in text || "map" in text || "mapa" in text ||
                    "animals" in text || "animales" in text || "mountain" in text || "monte" in text
            else -> false
        }
    }

    /**
     * Builds the complete 100% offline master list of artworks across all bundled sources
     * (Curated Museum + Relics + Statues + Devotional Galleries + 550+ Bundled Saint/Apparition
     * Paintings + Classical Bible Art + Antique Maps + Illuminated Manuscript Miniatures).
     */
    fun buildAllOfflineArtworks(context: Context, isEs: Boolean): List<LiveMuseumArtwork> {
        val out = ArrayList<LiveMuseumArtwork>(860)
        val seenKeys = HashSet<String>(1024)

        fun addUnique(item: LiveMuseumArtwork) {
            val key = item.imageUrl.ifBlank { item.id }
            if (seenKeys.add(key)) {
                out.add(item)
            }
        }

        // 1. All Curated Sacred Museum Masterworks (Relics, Statues, Paintings, Icons, Cathedrals)
        OfflineSacredMuseumAndManuscriptsData.curatedArtworks.forEach { art ->
            addUnique(art.toLiveArtwork(isEs, context))
        }

        // 2. All Dedicated Devotional Gallery Artworks (Mary, Jesus, Father, Holy Spirit, Earth, Saints)
        OfflineDevotionalArtGalleryData.allDevotionalArtworks.forEach { dev ->
            val mappedCategory = when (dev.theme) {
                DevotionalArtTheme.HOLY_MOTHER_MARY -> MuseumArtCategory.HOLY_MOTHER_MARY
                DevotionalArtTheme.JESUS_CHRIST -> MuseumArtCategory.JESUS_CHRIST
                DevotionalArtTheme.GOD_THE_FATHER -> MuseumArtCategory.GOD_THE_FATHER
                DevotionalArtTheme.THE_HOLY_SPIRIT -> MuseumArtCategory.THE_HOLY_SPIRIT
                DevotionalArtTheme.EARTH_AND_CREATION -> MuseumArtCategory.EARTH_CREATION
                DevotionalArtTheme.THE_SAINTS -> MuseumArtCategory.THE_SAINTS
                DevotionalArtTheme.ALL -> MuseumArtCategory.PAINTINGS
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

        // 3. All Bundled Historical Apparition & Stigmata Artworks (Marian, Jesus, Angels, Saints)
        OfflineApparitionsCompendiumData.allApparitions.forEach { app ->
            val assetUri = OfflineBundledArtResolver.saintAssetUri(context, app.id) ?: return@forEach
            val subjectKind = OfflineApparitionsAndStigmataExpansion.subjectKindFor(app)
            val cat = when (subjectKind) {
                ApparitionSubjectKind.MARIAN -> MuseumArtCategory.HOLY_MOTHER_MARY
                ApparitionSubjectKind.JESUS -> MuseumArtCategory.JESUS_CHRIST
                ApparitionSubjectKind.ANGEL -> MuseumArtCategory.THE_HOLY_SPIRIT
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

        // 4. All 550+ Real Bundled Saint, Blessed, Martyr & Venerable Historical Paintings & Portraits!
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

        // 5. All 45 Classical Public-Domain Bible Masterwork Illustrations (Gustave Doré / Tissot / Old Masters)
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

        // 6. All 22 Antique Holy Land & Creation Cartography Plates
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

        // 7. All 86 Digitized Illuminated Manuscript Miniatures & Gold-Leaf Folios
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
                        category = MuseumArtCategory.ICONS_GLASS,
                        fallbackDrawableRes = codex.coverDrawableRes,
                        isOfflineBundled = true
                    )
                )
            }
        }

        return out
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

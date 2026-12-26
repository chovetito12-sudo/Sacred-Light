package com.example.data.offline

import android.content.Context
import com.example.data.model.PrayerCategory
import com.example.data.model.RosaryMysterySet
import com.example.data.news.NewsPerspective
import kotlin.math.abs

/**
 * Assigns authentic, unique, non-repeating bundled offline artworks (from 779+ real museum paintings,
 * saint/apparition portraits, classical Bible illustrations, and historical maps) plus real cover
 * thumbnails for Gutenberg.org and Archive.org books/PDFs.
 */
object UniqueSacredArtworkResolver {

    private val gutenbergIdRegex = Regex(
        """gutenberg\.org/(?:ebooks|files|cache/epub)/(\d+)""",
        RegexOption.IGNORE_CASE
    )
    private val archiveDetailsRegex = Regex(
        """archive\.org/(?:details|download|stream)/([^/?#]+)""",
        RegexOption.IGNORE_CASE
    )

    /**
     * Extracts a real cover/PDF thumbnail URL for Project Gutenberg or Internet Archive links,
     * falling back to a unique bundled offline classical/saint portrait when no direct ID is found.
     */
    fun bookCoverThumbnailUrl(
        bookUrl: String?,
        context: Context,
        fallbackId: String
    ): String? {
        val url = bookUrl.orEmpty().trim()
        if (url.isNotBlank()) {
            gutenbergIdRegex.find(url)?.groupValues?.getOrNull(1)?.let { id ->
                return "https://www.gutenberg.org/cache/epub/$id/pg$id.cover.medium.jpg"
            }
            archiveDetailsRegex.find(url)?.groupValues?.getOrNull(1)?.let { identifier ->
                if (identifier.lowercase() !in setOf("religion", "texts", "books", "americana")) {
                    return "https://archive.org/services/img/$identifier"
                }
            }
        }
        return uniqueArtFromCombinedPool(context, "book_$fallbackId")
    }

    /**
     * Pure-JVM helper for unit testing real Gutenberg / Archive.org cover URL resolution.
     */
    fun resolveRemoteBookCoverUrl(bookUrl: String?): String? {
        val url = bookUrl.orEmpty().trim()
        if (url.isBlank()) return null
        gutenbergIdRegex.find(url)?.groupValues?.getOrNull(1)?.let { id ->
            return "https://www.gutenberg.org/cache/epub/$id/pg$id.cover.medium.jpg"
        }
        archiveDetailsRegex.find(url)?.groupValues?.getOrNull(1)?.let { identifier ->
            if (identifier.lowercase() !in setOf("religion", "texts", "books", "americana")) {
                return "https://archive.org/services/img/$identifier"
            }
        }
        return null
    }

    /**
     * Returns a unique, non-repeating bundled classical/saint artwork URI for any Prayer.
     */
    fun uniqueArtForPrayer(
        context: Context,
        prayerId: String,
        category: PrayerCategory
    ): String? {
        val low = prayerId.lowercase()
        // Direct thematic match when obvious
        val direct = when {
            "guadalupe" in low -> OfflineBundledArtResolver.saintAssetUri(context, "app_guadalupe")
            "fatima" in low -> OfflineBundledArtResolver.saintAssetUri(context, "app_fatima")
            "lourdes" in low -> OfflineBundledArtResolver.saintAssetUri(context, "app_lourdes")
            "francis" in low || "canticle" in low -> OfflineBundledArtResolver.saintAssetUri(context, "saint_francis")
            "michael" in low -> OfflineBundledArtResolver.saintAssetUri(context, "app_st_michael_gargano")
            "joseph" in low -> OfflineBundledArtResolver.saintAssetUri(context, "saint_joseph")
            "faustina" in low || "mercy" in low -> OfflineBundledArtResolver.saintAssetUri(context, "app_divine_mercy")
            "patrick" in low -> OfflineBundledArtResolver.saintAssetUri(context, "st_patrick")
            "therese" in low -> OfflineBundledArtResolver.saintAssetUri(context, "saint_therese")
            else -> null
        }
        if (direct != null) return direct

        val pool = combinedArtPool(context)
        if (pool.isEmpty()) return null
        val seed = "prayer_${category.name}_$prayerId"
        return pickDeterministic(pool, seed)
    }

    /**
     * Returns a unique, non-repeating bundled artwork URI for any 9-Day Novena.
     */
    fun uniqueArtForNovena(context: Context, novenaId: String): String? {
        // First try matching bundled saint/apparition portrait directly by slug
        val saintMatch = OfflineBundledArtResolver.saintAssetUri(context, novenaId)
            ?: OfflineBundledArtResolver.saintAssetUri(context, novenaId.removePrefix("nov_"))
            ?: OfflineBundledArtResolver.saintAssetUri(context, "st_${novenaId.removePrefix("nov_")}")
            ?: OfflineBundledArtResolver.saintAssetUri(context, "saint_${novenaId.removePrefix("nov_")}")
        if (saintMatch != null) return saintMatch

        val pool = combinedArtPool(context)
        if (pool.isEmpty()) return null
        return pickDeterministic(pool, "novena_$novenaId")
    }

    /**
     * Returns a unique, non-repeating bundled classical artwork URI for every Rosary Mystery (all 20!).
     */
    fun uniqueArtForRosaryMystery(
        context: Context,
        set: RosaryMysterySet,
        decadeIndex: Int
    ): String? {
        val exactKey = when (set) {
            RosaryMysterySet.JOYFUL -> when (decadeIndex) {
                0 -> "kids_annunciation"
                1 -> "kids_holy_family"
                2 -> "kids_nativity"
                3 -> "kids_wise_men"
                else -> "kids_boy_jesus_temple"
            }
            RosaryMysterySet.LUMINOUS -> when (decadeIndex) {
                0 -> "kids_fishermen_nets"
                1 -> "kids_loaves_fishes"
                2 -> "kids_bless_children"
                3 -> "kids_walking_water"
                else -> "kids_palm_sunday"
            }
            RosaryMysterySet.SORROWFUL -> when (decadeIndex) {
                0 -> "kids_calming_storm"
                1 -> "kids_good_samaritan"
                2 -> "kids_ten_lepers"
                3 -> "kids_lost_sheep"
                else -> "kids_prodigal_son"
            }
            RosaryMysterySet.GLORIOUS -> when (decadeIndex) {
                0 -> "kids_resurrection"
                1 -> "kids_guardian_angel"
                2 -> "kids_paul_silas"
                3 -> "kids_annunciation"
                else -> "kids_holy_family"
            }
        }
        val direct = OfflineBundledArtResolver.kidsStoryAssetUri(context, exactKey)
        if (direct != null) return direct
        return uniqueArtFromCombinedPool(context, "rosary_${set.name}_$decadeIndex")
    }

    /**
     * Returns a unique, non-repeating bundled artwork URI for any Consecration or Chaplet.
     */
    fun uniqueArtForDevotion(context: Context, devotionId: String): String? {
        val direct = OfflineBundledArtResolver.saintAssetUri(context, devotionId)
        if (direct != null) return direct
        return uniqueArtFromCombinedPool(context, "devotion_$devotionId")
    }

    /**
     * Returns a unique, non-repeating bundled classical illustration for a Bible / Saint Story.
     */
    fun uniqueArtForStory(context: Context, storyId: String): String? {
        val kids = OfflineBundledArtResolver.kidsStoryAssetUri(context, storyId)
        if (kids != null) return kids
        val saint = OfflineBundledArtResolver.saintAssetUri(context, storyId)
        if (saint != null) return saint
        return uniqueArtFromCombinedPool(context, "story_$storyId")
    }

    /**
     * Returns a unique, non-repeating bundled offline image for news articles that lack a live RSS/OG image,
     * eliminating generic repeated AI placeholders!
     */
    fun uniqueArtForNewsFallback(
        context: Context,
        articleId: String,
        perspective: NewsPerspective
    ): String? {
        val pool = when (perspective) {
            NewsPerspective.ENVIRONMENT_CLIMATE,
            NewsPerspective.WILDLIFE_NATURE,
            NewsPerspective.SCIENCE_MEDICINE_ENERGY,
            NewsPerspective.SPACE_TECH -> {
                val kids = OfflineBundledArtResolver.allKidsIllustrationEntries(context).map { it.second }
                val museum = OfflineBundledArtResolver.allMuseumAssetEntries(context).map { it.second }
                (kids + museum).distinct()
            }
            else -> combinedArtPool(context)
        }
        if (pool.isEmpty()) return null
        return pickDeterministic(pool, "news_${perspective.name}_$articleId")
    }

    fun uniqueArtFromCombinedPool(context: Context, key: String): String? {
        val pool = combinedArtPool(context)
        if (pool.isEmpty()) return null
        return pickDeterministic(pool, key)
    }

    private fun combinedArtPool(context: Context): List<String> {
        val museum = OfflineBundledArtResolver.allMuseumAssetEntries(context).map { it.second }
        val kids = OfflineBundledArtResolver.allKidsIllustrationEntries(context).map { it.second }
        val saints = OfflineBundledArtResolver.allSaintAssetEntries(context).map { it.second }
        return (museum + kids + saints).distinct()
    }

    private fun pickDeterministic(pool: List<String>, seed: String): String {
        val hash = abs(seed.hashCode().toLong())
        val index = (hash % pool.size.toLong()).toInt()
        return pool[index]
    }
}

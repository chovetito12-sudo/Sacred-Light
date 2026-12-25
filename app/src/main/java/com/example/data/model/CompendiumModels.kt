package com.example.data.model

import androidx.annotation.DrawableRes

enum class SaintCategory(val labelEn: String, val labelEs: String) {
    ALL("All Saints & Martyrs", "Todos los Santos y Mártires"),
    MARTYRS("Martyrs", "Mártires"),
    APOSTLES_EARLY("Apostles & Early Church", "Apóstoles e Iglesia Primitiva"),
    DOCTORS_MYSTICS("Doctors & Mystics", "Doctores y Místicos"),
    AMERICAS_GLOBAL("Americas & Global", "América y el Mundo"),
    YOUTH_FAMILY("Youth & Family", "Jóvenes y Familias"),
    MARIAN_VISIONARIES("Marian Visionaries", "Videntes Marianos")
}

enum class CanonizationStatus(
    val labelEn: String,
    val labelEs: String,
    val badgeEn: String,
    val badgeEs: String
) {
    ALL("All Statuses", "Todos los Estados", "All", "Todos"),
    CANONIZED("Canonized Saints", "Santos Canonizados", "Canonized Saint", "Santo Canonizado"),
    BEATIFIED("Beatified / Blessed", "Beatos / Beatificados", "Beatified / Blessed", "Beato / Beatificado"),
    NON_CANONIZED("Venerable & Non-Canonized", "Venerables y No Canonizados", "Venerable / Witness", "Venerable / Testigo")
}

enum class CompendiumSortOrder(val labelEn: String, val labelEs: String) {
    CALENDAR("Santoral (Jan–Dec)", "Santoral (Ene–Dic)"),
    ALPHABETICAL("Alphabetical (A–Z)", "Alfabético (A–Z)"),
    CHRONOLOGICAL("Chronological (1st–21st c.)", "Cronológico (Siglos I–XXI)")
}

data class CompendiumSaint(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val titleEn: String,
    val titleEs: String,
    val month: Int,
    val day: Int,
    val yearDied: Int,
    val eraPlaceEn: String,
    val eraPlaceEs: String,
    val isMartyr: Boolean,
    val isFemale: Boolean,
    val category: SaintCategory,
    val patronageEn: String,
    val patronageEs: String,
    val bioEn: String,
    val bioEs: String,
    val animatedSceneEn: String,
    val animatedSceneEs: String,
    val quoteEn: String,
    val quoteEs: String,
    @DrawableRes val artworkRes: Int,
    val wikiSlugEn: String,
    val wikiSlugEs: String = wikiSlugEn,
    val spanishAccentWarmth: Boolean = false,
    val canonizationStatus: CanonizationStatus = CanonizationStatus.CANONIZED,
    val artworkUrl: String? = null
) {
    fun displayName(isEs: Boolean) = if (isEs) nameEs else nameEn
    fun displayTitle(isEs: Boolean) = if (isEs) titleEs else titleEn
    fun displayEra(isEs: Boolean) = if (isEs) eraPlaceEs else eraPlaceEn
    fun displayPatronage(isEs: Boolean) = if (isEs) patronageEs else patronageEn
    fun displayBio(isEs: Boolean) = if (isEs) bioEs else bioEn
    fun displayScene(isEs: Boolean) = if (isEs) animatedSceneEs else animatedSceneEn
    fun displayQuote(isEs: Boolean) = if (isEs) quoteEs else quoteEn
    fun wikipediaUrl(isEs: Boolean): String = if (isEs) {
        "https://es.wikipedia.org/wiki/$wikiSlugEs"
    } else {
        "https://en.wikipedia.org/wiki/$wikiSlugEn"
    }
    fun internetArchiveSearchUrl(): String =
        "https://archive.org/search?query=${java.net.URLEncoder.encode(nameEn, "UTF-8")}"
}

enum class ApparitionStatus(val labelEn: String, val labelEs: String) {
    OFFICIAL_APPROVED("Church-Approved / Official", "Aprobada por la Iglesia / Oficial"),
    REPORTED_UNDER_DISCERNMENT("Reported / Non-Official Devotion", "Reportada / Devoción No Oficial")
}

data class CompendiumApparition(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val locationEn: String,
    val locationEs: String,
    val year: Int,
    val status: ApparitionStatus,
    val visionaryEn: String,
    val visionaryEs: String,
    val summaryEn: String,
    val summaryEs: String,
    val messageEn: String,
    val messageEs: String,
    val quoteEn: String,
    val quoteEs: String,
    @DrawableRes val artworkRes: Int,
    val wikiSlugEn: String,
    val wikiSlugEs: String = wikiSlugEn
) {
    fun displayTitle(isEs: Boolean) = if (isEs) titleEs else titleEn
    fun displayLocation(isEs: Boolean) = if (isEs) locationEs else locationEn
    fun displayVisionary(isEs: Boolean) = if (isEs) visionaryEs else visionaryEn
    fun displaySummary(isEs: Boolean) = if (isEs) summaryEs else summaryEn
    fun displayMessage(isEs: Boolean) = if (isEs) messageEs else messageEn
    fun displayQuote(isEs: Boolean) = if (isEs) quoteEs else quoteEn
    fun wikipediaUrl(isEs: Boolean): String = if (isEs) {
        "https://es.wikipedia.org/wiki/$wikiSlugEs"
    } else {
        "https://en.wikipedia.org/wiki/$wikiSlugEn"
    }
}

data class MassMissalPart(
    val id: String,
    val orderNumber: Int,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val priestOrReadingEn: String,
    val priestOrReadingEs: String,
    val peopleResponseEn: String,
    val peopleResponseEs: String,
    val reflectionEn: String,
    val reflectionEs: String
)

enum class ResearchSource(val labelEn: String, val labelEs: String) {
    INTERNET_ARCHIVE("Internet Archive", "Internet Archive"),
    WIKIPEDIA("Wikipedia & Commons", "Wikipedia y Commons"),
    PROJECT_GUTENBERG("Project Gutenberg", "Project Gutenberg")
}

data class DownloadableAsset(
    val label: String,
    val format: String,
    val url: String
)

data class PublicDomainItem(
    val id: String,
    val source: ResearchSource,
    val title: String,
    val creator: String,
    val summary: String,
    val pageUrl: String,
    val thumbnailUrl: String?,
    val downloads: List<DownloadableAsset>
)

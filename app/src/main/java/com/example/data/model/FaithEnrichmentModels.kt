package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.media.VoiceProfile

// --- PRAYERS, ROSARY & NOVENAS ---

enum class PrayerCategory(val labelEn: String, val labelEs: String) {
    CATHOLIC_TRADITIONAL("Catholic Prayers", "Oraciones Católicas"),
    CHRISTIAN_CLASSIC("Christian Classics", "Clásicos Cristianos"),
    FAMILY_MEALS("Family & Home", "Familia y Hogar"),
    PEACE_ALL_FAITHS("Love & All Creation", "Amor y Creación")
}

data class SacredPrayer(
    val id: String,
    val category: PrayerCategory,
    val titleEn: String,
    val titleEs: String,
    val originEn: String,
    val originEs: String,
    val bodyEn: String,
    val bodyEs: String
)

enum class RosaryMysterySet(
    val titleEn: String,
    val titleEs: String,
    val daysEn: String,
    val daysEs: String
) {
    JOYFUL("Joyful Mysteries", "Misterios Gozosos", "Monday & Saturday", "Lunes y Sábado"),
    LUMINOUS("Luminous Mysteries", "Misterios Luminosos", "Thursday", "Jueves"),
    SORROWFUL("Sorrowful Mysteries", "Misterios Dolorosos", "Tuesday & Friday", "Martes y Viernes"),
    GLORIOUS("Glorious Mysteries", "Misterios Gloriosos", "Wednesday & Sunday", "Miércoles y Domingo")
}

data class RosaryMystery(
    val number: Int,
    val set: RosaryMysterySet,
    val titleEn: String,
    val titleEs: String,
    val scriptureRef: String,
    val fruitEn: String,
    val fruitEs: String,
    val reflectionEn: String,
    val reflectionEs: String
)

data class NovenaGuide(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val patronEn: String,
    val patronEs: String,
    val overviewEn: String,
    val overviewEs: String,
    val dailyIntentionsEn: List<String>,
    val dailyIntentionsEs: List<String>,
    val closingPrayerEn: String,
    val closingPrayerEs: String,
    val isLesserKnown: Boolean = false,
    val feastDayEn: String = "",
    val feastDayEs: String = "",
    @param:DrawableRes val artworkRes: Int = 0
)

// --- CLASSICAL ANIMATED BIBLE STORIES (ADULT) ---

enum class PanDirection {
    ZOOM_IN_CENTER,
    PAN_LEFT_TO_RIGHT,
    PAN_RIGHT_TO_LEFT,
    PAN_UP_TO_LIGHT
}

data class ClassicalStoryScene(
    val headingEn: String,
    val headingEs: String,
    val narrationEn: String,
    val narrationEs: String,
    val scriptureRef: String,
    val speakerHint: String, // "NARRATOR", "JESUS", "MARY"
    val panDirection: PanDirection
)

data class ClassicalAnimatedStory(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    @param:DrawableRes val artworkRes: Int,
    val classicalReferenceEn: String,
    val classicalReferenceEs: String,
    val museumUrl: String,
    val museumLabelEn: String,
    val museumLabelEs: String,
    val scenes: List<ClassicalStoryScene>
)

// --- CATECHISM, QUIZZES & EXTERNAL RESOURCES ---

data class CatechismChapter(
    val id: String,
    val numberLabel: String,
    val titleEn: String,
    val titleEs: String,
    val summaryEn: String,
    val summaryEs: String,
    val keyPointsEn: List<String>,
    val keyPointsEs: List<String>,
    val scriptureAnchor: String,
    val inclusiveBridgeEn: String,
    val inclusiveBridgeEs: String
)

data class QuizQuestion(
    val id: String,
    val promptEn: String,
    val promptEs: String,
    val optionsEn: List<String>,
    val optionsEs: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationEs: String,
    val speakerNoteEn: String,
    val speakerNoteEs: String
)

enum class ExternalResourceType(val labelEn: String, val labelEs: String) {
    GUTENBERG_ARCHIVE("Gutenberg.org & Archive.org", "Gutenberg.org y Archive.org"),
    WEBPAGE("Webpage & Study", "Sitio Web y Estudio"),
    VIDEO_FILM("Videos & Films", "Videos y Películas"),
    ART_MUSEUM("Classical Art", "Arte Clásico"),
    INTERFAITH_EARTH("Peace & Earth", "Paz y Ecología")
}

data class ExternalFaithResource(
    val id: String,
    val type: ExternalResourceType,
    val titleEn: String,
    val titleEs: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val url: String,
    val sourceName: String,
    @param:DrawableRes val thumbnailRes: Int = 0
)

// --- SAINT JUAN DIEGO'S KIDS GARDEN (LIAISON, KID FRIENDS, CHERUBIM, SERAPHIM & ANGELS) ---

enum class GardenCastGroup(val labelEn: String, val labelEs: String) {
    LIAISON("Garden Guide", "Guía del Jardín"),
    ANGEL("Angels & Choirs", "Ángeles y Coros"),
    KID_FRIEND("Kid Friends", "Amigos del Jardín")
}

data class GardenCompanion(
    val id: String,
    val group: GardenCastGroup,
    val nameEn: String,
    val nameEs: String,
    val roleEn: String,
    val roleEs: String,
    val greetingEn: String,
    val greetingEs: String,
    val lessonBioEn: String,
    val lessonBioEs: String,
    val voiceProfile: VoiceProfile
)

data class KidsBibleLesson(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val hostCompanionId: String,
    val scriptureRef: String,
    val summaryEn: String,
    val summaryEs: String,
    val keyTakeawaysEn: List<String>,
    val keyTakeawaysEs: List<String>,
    val kindChallengeEn: String,
    val kindChallengeEs: String
)

data class KidsMemoryCardPair(
    val pairId: String,
    val titleEn: String,
    val titleEs: String,
    val virtueEn: String,
    val virtueEs: String,
    val iconKey: String
)

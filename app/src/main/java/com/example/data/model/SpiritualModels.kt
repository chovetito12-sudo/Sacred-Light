package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class CompanionMode(val label: String, val subtitle: String) {
    BOTH("Jesus & Mary", "Converse together with both"),
    JESUS("Jesus", "Gospel wisdom & joyful love"),
    MARY("Mother Mary", "Maternal peace & tenderness"),
    JUAN_DIEGO("St. Juan Diego", "Kids Garden liaison & humble joy");

    companion object {
        fun fromName(raw: String?): CompanionMode =
            entries.firstOrNull { it.name == raw } ?: BOTH
    }
}

enum class MessageSender(val displayName: String) {
    USER("You"),
    JESUS("Jesus"),
    MARY("Holy Mother Mary"),
    JUAN_DIEGO("Saint Juan Diego");

    companion object {
        fun fromName(raw: String?): MessageSender =
            entries.firstOrNull { it.name == raw } ?: JESUS
    }
}

enum class JournalCategory(val label: String) {
    GRATITUDE("Gratitude"),
    PRAYER("Prayer"),
    FAMILY("Family"),
    EARTH_CARE("Earth Care"),
    VIRTUE("Virtue"),
    REFLECTION("Reflection");

    companion object {
        fun fromName(raw: String?): JournalCategory =
            entries.firstOrNull { it.name == raw } ?: REFLECTION
    }
}

enum class JournalMood(val label: String) {
    PEACEFUL("Peaceful"),
    GRATEFUL("Grateful"),
    HOPEFUL("Hopeful"),
    SEEKING("Seeking"),
    JOYFUL("Joyful");

    companion object {
        fun fromName(raw: String?): JournalMood =
            entries.firstOrNull { it.name == raw } ?: PEACEFUL
    }
}

enum class BookmarkType(val label: String) {
    SCRIPTURE("Scripture"),
    SAINT("Saint"),
    APPARITION("Apparition"),
    DEVOTIONAL("Devotional"),
    KIDS_STORY("Kids Story");

    companion object {
        fun fromName(raw: String?): BookmarkType =
            entries.firstOrNull { it.name == raw } ?: SCRIPTURE
    }
}

@Keep
@IgnoreExtraProperties
data class JournalEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val content: String = "",
    val category: String = JournalCategory.REFLECTION.name,
    val mood: String = JournalMood.PEACEFUL.name,
    val scriptureRef: String? = null,
    val familyShared: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ChatMessageRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val sender: String = MessageSender.USER.name,
    val text: String = "",
    val conversationMode: String = CompanionMode.BOTH.name,
    val scriptureRef: String? = null,
    val kidsFriendly: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SavedBookmark(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemId: String = "",
    val itemType: String = BookmarkType.SCRIPTURE.name,
    val title: String = "",
    val subtitle: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

// --- OFFLINE DOMAIN MODELS ---

data class DailyDevotional(
    val id: String,
    val title: String,
    val timeLabel: String,
    val scriptureReference: String,
    val scriptureVerse: String,
    val reflection: String,
    val prayer: String,
    val familyPractice: String,
    val earthCareAction: String,
    val virtueTag: String,
    val isAiGenerated: Boolean = false
)

enum class ScriptureTheme(val label: String) {
    ALL("All"),
    LOVE_NEIGHBOR("Love & Respect"),
    PEACE("Peace & Comfort"),
    FAMILY("Family & Values"),
    EARTH_CARE("Care for Earth"),
    VIRTUES("Virtues & Ethics"),
    MARIAN("Mary & Grace")
}

data class ScripturePassage(
    val id: String,
    val title: String,
    val reference: String,
    val theme: ScriptureTheme,
    val passageText: String,
    val spiritualInsight: String,
    val familyApplication: String
)

data class SaintBiography(
    val id: String,
    val name: String,
    val title: String,
    val eraAndPlace: String,
    val feastDay: String,
    val virtues: List<String>,
    val biography: String,
    val visionOrMysticalInsight: String,
    val quote: String,
    val universalLesson: String
)

data class MarianApparition(
    val id: String,
    val title: String,
    val locationAndYear: String,
    val visionary: String,
    val summary: String,
    val messageOfMary: String,
    val keyQuote: String,
    val livingVirtue: String
)

data class StoryChoice(
    val label: String,
    val response: String,
    val virtueAwarded: String
)

data class StoryScene(
    val heading: String,
    val narration: String,
    val speakerNote: String,
    val choices: List<StoryChoice> = emptyList()
)

data class InteractiveKidsStory(
    val id: String,
    val title: String,
    val subtitle: String,
    val ageTag: String,
    val virtueFocus: String,
    val scriptureOrSaintRef: String,
    val scenes: List<StoryScene>,
    val familyDiscussionQuestion: String
)

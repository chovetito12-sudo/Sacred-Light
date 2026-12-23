package com.example.data.offline

import com.example.data.model.AppLanguage
import com.example.data.model.BookmarkType
import com.example.data.model.CompanionMode
import com.example.data.model.JournalCategory
import com.example.data.model.JournalMood
import com.example.data.model.MessageSender
import com.example.data.model.ScriptureTheme

class AppStrings(val lang: AppLanguage) {
    val isEs: Boolean get() = lang == AppLanguage.SPANISH

    val appName get() = if (isEs) "Luz Sagrada" else "Sacred Light"
    val navToday get() = if (isEs) "Hoy" else "Today"
    val navConverse get() = if (isEs) "Dialogar" else "Converse"
    val navTreasury get() = if (isEs) "Tesoro" else "Treasury"
    val navKids get() = if (isEs) "Jardín" else "Garden"
    val navJournal get() = if (isEs) "Diario" else "Journal"

    val kidsModeOn get() = if (isEs) "Niños" else "Kids On"
    val kidsModeOff get() = if (isEs) "Niños" else "Kids"
    val studioAndAccess get() = if (isEs) "Idioma, Biblia, Voces y Accesibilidad" else "Language, Bible, Voices & Accessibility"
    val signOut get() = if (isEs) "Cerrar sesión" else "Sign out"
    val cancel get() = if (isEs) "Cancelar" else "Cancel"
    val delete get() = if (isEs) "Eliminar" else "Delete"
    val saveEntry get() = if (isEs) "Guardar" else "Save Entry"
    val listen get() = if (isEs) "Escuchar" else "Listen"
    val stop get() = if (isEs) "Detener" else "Stop"
    val dismiss get() = if (isEs) "Cerrar" else "Dismiss"
    val done get() = if (isEs) "Listo" else "Done"

    val heroTitleAdult get() = if (isEs) "Paz en Tu Hogar Hoy" else "Peace Be With Your Home"
    val heroTitleKids get() = if (isEs) "¡Paz y Alegría Para Ti Hoy!" else "Peace & Joy to You Today"
    val heroSubtitle get() = if (isEs) {
        "Escritura, oración y virtudes para cada corazón y toda la creación."
    } else {
        "Scripture, prayer, and gentle virtues for every heart and all creation."
    }
    val dailyPrayer get() = if (isEs) "Oración Diaria" else "Daily Prayer"
    val nextOffline get() = if (isEs) "Otro Offline" else "Next Offline"
    val craftAiDevotional get() = if (isEs) "Crear Devocional con IA" else "Craft a Personalized AI Devotional"
    val caringForEarth get() = if (isEs) "Cuidando la Tierra de Dios" else "Caring for God's Earth"
    val familyPracticeTitle get() = if (isEs) "Práctica Familiar de Virtud" else "Family Virtue Practice"
    val sitTogetherTitle get() = if (isEs) "Conversa con Jesús y Madre María" else "Sit Together with Jesus & Mother Mary"
    val sitTogetherBody get() = if (isEs) {
        "Habla por voz o texto, explora las Escrituras y visiones de santos, o escucha a Jesús y la Virgen María dialogar contigo."
    } else {
        "Ask a question by voice or text, explore scripture and saint visions, or listen as Jesus and Holy Mother Mary gently share wisdom together."
    }
    val startConversation get() = if (isEs) "Iniciar Diálogo" else "Start Conversation"

    val companionHeaderAdult get() = if (isEs) "Compañía Espiritual" else "Spiritual Companion"
    val companionHeaderKids get() = if (isEs) "Charla Amigable (Niños)" else "Friendly Faith Chat (Kids)"
    val askPlaceholderAdult get() = if (isEs) "Comparte lo que hay en tu corazón…" else "Share what's on your heart…"
    val askPlaceholderKids get() = if (isEs) "Pregúntale a Jesús o María…" else "Ask Jesus or Mary anything…"
    val listeningVoice get() = if (isEs) "Escuchando… habla con libertad" else "Listening… speak freely"
    val emptyChatTitleAdult get() = if (isEs) "Ven, Siéntate en Paz y Habla Libremente" else "Come, Sit in Peace & Speak Freely"
    val emptyChatTitleKids get() = if (isEs) "¡Hola Amigo! Jesús y Madre María Te Escuchan" else "Hi Friend! Jesus & Mother Mary Are Listening"
    val emptyChatBodyAdult get() = if (isEs) {
        "Ten una conversación cálida por voz o texto. En modo Juntos, Jesús y la Virgen María conversan entre sí y contigo."
    } else {
        "Have a candid, casual conversation by voice or text. In Together mode, Jesus and Holy Mother Mary gently interact with each other and with you."
    }
    val emptyChatBodyKids get() = if (isEs) {
        "Toca el micrófono o escribe una pregunta sobre bondad, historias bíblicas, santos, animales o familia."
    } else {
        "Tap the microphone or type a question about kindness, Bible stories, saints, animals, or family!"
    }
    val tryAsking get() = if (isEs) "Prueba preguntar:" else "Try asking:"

    val treasuryTitle get() = if (isEs) "Tesoro de Fe" else "Faith Treasury"
    val treasurySubtitle get() = if (isEs) {
        "Historias con arte clásico, Rosario, novenas, catecismo, Escrituras, santos y enlaces"
    } else {
        "Classical animated stories, Rosary, novenas, catechism, Scriptures, saints & links"
    }
    val searchTreasuryHint get() = if (isEs) "Buscar escrituras, santos o apariciones…" else "Search scriptures, saints, or apparitions…"
    val tabScriptures get() = if (isEs) "Escrituras" else "Scriptures"
    val tabSaints get() = if (isEs) "Santos" else "Saints"
    val tabApparitions get() = if (isEs) "Apariciones" else "Apparitions"
    val discussWithAi get() = if (isEs) "Dialogar con IA" else "Discuss with AI"

    val kidsCornerTitle get() = if (isEs) "Jardín Infantil de San Juan Diego" else "Saint Juan Diego's Kids Garden"
    val kidsCornerSubtitle get() = if (isEs) {
        "Historias animadas interactivas, juegos, quizzes, amigos y ángeles sobre amor y cuidado de la tierra."
    } else {
        "Interactive animated stories, games, quizzes, kid friends & angels teaching love and earth care."
    }
    val kidsModeAcrossApp get() = if (isEs) "Modo Niños en Toda la App" else "Kids Mode Across App"
    val kidsModeAcrossDesc get() = if (isEs) "Usa lenguaje alegre y sencillo en chats y devocionales" else "Uses joyful, child-friendly words in AI chats & devotionals"
    val virtueStarsEarned get() = if (isEs) "Estrellas de Virtud Ganadas" else "Virtue Stars Earned Today"
    val readAndPlay get() = if (isEs) "Leer y Jugar" else "Read & Play"
    val whatKindChoice get() = if (isEs) "¿Qué decisión bondadosa elegirías?" else "What kind choice would you make?"
    val familyQuestionTitle get() = if (isEs) "Pregunta Para Conversar en Familia" else "Family Talk-Together Question"
    val nextPage get() = if (isEs) "Siguiente" else "Next Page"
    val prevPage get() = if (isEs) "Anterior" else "Previous"
    val finishStory get() = if (isEs) "Terminar Historia" else "Finish Story"

    val journalTitle get() = if (isEs) "Diario de Crecimiento Espiritual" else "Spiritual Growth Journal"
    val journalSubtitle get() = if (isEs) {
        "Oraciones personales, reflexiones familiares y tesoros guardados."
    } else {
        "Personal prayers, family reflections, and saved treasures synced safely to your account."
    }
    val tabJournal get() = if (isEs) "Diario" else "Journal"
    val tabBookmarks get() = if (isEs) "Guardados" else "Bookmarks"
    val familyCircle get() = if (isEs) "Círculo Familiar" else "Family Circle"
    val newReflection get() = if (isEs) "Nueva Reflexión" else "New Reflection"
    val editReflection get() = if (isEs) "Editar Reflexión" else "Edit Reflection"
    val reflectWithAi get() = if (isEs) "Reflexionar con IA" else "Reflect with AI"

    fun modeLabel(mode: CompanionMode): String = when (mode) {
        CompanionMode.BOTH -> if (isEs) "Jesús y María" else "Jesus & Mary"
        CompanionMode.JESUS -> if (isEs) "Jesús" else "Jesus"
        CompanionMode.MARY -> if (isEs) "Madre María" else "Mother Mary"
        CompanionMode.JUAN_DIEGO -> if (isEs) "San Juan Diego" else "St. Juan Diego"
    }

    fun modeSubtitle(mode: CompanionMode): String = when (mode) {
        CompanionMode.BOTH -> if (isEs) "Conversa con ambos en amor y alegría" else "Converse joyfully together with both"
        CompanionMode.JESUS -> if (isEs) "Sabiduría del Evangelio, amor y alegría" else "Gospel wisdom, love & joyful warmth"
        CompanionMode.MARY -> if (isEs) "Paz maternal, ternura y gracia" else "Maternal peace, grace & tenderness"
        CompanionMode.JUAN_DIEGO -> if (isEs) "Guía del Jardín Infantil • Voz cálida de Tepeyac" else "Kids Garden Liaison • Warm gentle Spanish cadence"
    }

    fun senderName(sender: MessageSender): String = when (sender) {
        MessageSender.USER -> if (isEs) "Tú" else "You"
        MessageSender.JESUS -> if (isEs) "Jesús" else "Jesus"
        MessageSender.MARY -> if (isEs) "Santísima Madre María" else "Holy Mother Mary"
        MessageSender.JUAN_DIEGO -> if (isEs) "San Juan Diego" else "Saint Juan Diego"
    }

    fun scriptureThemeLabel(theme: ScriptureTheme): String = when (theme) {
        ScriptureTheme.ALL -> if (isEs) "Todos" else "All"
        ScriptureTheme.LOVE_NEIGHBOR -> if (isEs) "Amor y Respeto" else "Love & Respect"
        ScriptureTheme.PEACE -> if (isEs) "Paz y Consuelo" else "Peace & Comfort"
        ScriptureTheme.FAMILY -> if (isEs) "Familia" else "Family & Values"
        ScriptureTheme.EARTH_CARE -> if (isEs) "Cuidado de la Tierra" else "Care for Earth"
        ScriptureTheme.VIRTUES -> if (isEs) "Virtudes" else "Virtues & Ethics"
        ScriptureTheme.MARIAN -> if (isEs) "María y Gracia" else "Mary & Grace"
    }

    fun journalCategoryLabel(cat: JournalCategory): String = when (cat) {
        JournalCategory.GRATITUDE -> if (isEs) "Gratitud" else "Gratitude"
        JournalCategory.PRAYER -> if (isEs) "Oración" else "Prayer"
        JournalCategory.FAMILY -> if (isEs) "Familia" else "Family"
        JournalCategory.EARTH_CARE -> if (isEs) "Tierra" else "Earth Care"
        JournalCategory.VIRTUE -> if (isEs) "Virtud" else "Virtue"
        JournalCategory.REFLECTION -> if (isEs) "Reflexión" else "Reflection"
    }

    fun journalMoodLabel(mood: JournalMood): String = when (mood) {
        JournalMood.PEACEFUL -> if (isEs) "En Paz" else "Peaceful"
        JournalMood.GRATEFUL -> if (isEs) "Agradecido" else "Grateful"
        JournalMood.HOPEFUL -> if (isEs) "Esperanzado" else "Hopeful"
        JournalMood.SEEKING -> if (isEs) "Buscando" else "Seeking"
        JournalMood.JOYFUL -> if (isEs) "Alegre" else "Joyful"
    }

    fun bookmarkTypeLabel(type: BookmarkType): String = when (type) {
        BookmarkType.SCRIPTURE -> if (isEs) "Escritura" else "Scripture"
        BookmarkType.SAINT -> if (isEs) "Santo" else "Saint"
        BookmarkType.APPARITION -> if (isEs) "Aparición" else "Apparition"
        BookmarkType.DEVOTIONAL -> if (isEs) "Devocional" else "Devotional"
        BookmarkType.KIDS_STORY -> if (isEs) "Historia Infantil" else "Kids Story"
    }
}

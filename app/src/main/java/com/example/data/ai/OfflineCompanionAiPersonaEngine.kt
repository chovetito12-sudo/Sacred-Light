package com.example.data.ai

import com.example.data.model.AppLanguage
import com.example.data.model.UnifiedCompanionPersona
import com.example.data.model.VoiceAgeTier

/**
 * 100% OFFLINE Persona-Driven Sacred Companion AI Engine for all 54+ avatars
 * (Floating Guides, Kids Garden Friends, Patron Saint Liaisons, and Biblical Heroes).
 *
 * Works seamlessly on airplanes or with zero internet, crafting authentic bilingual (EN/ES)
 * openings, topic-matched Scripture, encouraging reflection, short prayer, and signature closing.
 */
object OfflineCompanionAiPersonaEngine {

    data class OfflinePersonaReply(
        val persona: UnifiedCompanionPersona,
        val fullMessage: String,
        val scriptureRef: String,
        val shortPrayer: String
    )

    fun generateReply(
        persona: UnifiedCompanionPersona,
        userPrompt: String,
        language: AppLanguage,
        isKidsMode: Boolean
    ): OfflinePersonaReply {
        val isEs = language == AppLanguage.SPANISH
        val q = userPrompt.lowercase()
        val isChildPersona = persona.ageTier == VoiceAgeTier.CHILD || isKidsMode

        val (ref, verse, counsel, prayer) = when {
            listOf("anxious", "worry", "scared", "afraid", "fear", "miedo", "ansio", "preocup", "nervios").any { it in q } -> {
                if (isEs) Quad(
                    "Filipenses 4:6–7",
                    "«No se inquieten por nada; presenten sus peticiones a Dios con oración y acción de gracias, y la paz de Dios guardará sus corazones.»",
                    if (isChildPersona) "Respira despacito conmigo tres veces. Dios te abraza muy fuerte y nunca te deja solito, ni de día ni de noche."
                    else "Respira hondo y suelta esa carga en las manos fieles de Dios. No tienes que resolver todo hoy; da solo el siguiente paso en paz.",
                    "Señor, calma mi corazón ahora mismo y lléname de Tu paz serena. Amén."
                ) else Quad(
                    "Philippians 4:6–7",
                    "“Do not be anxious about anything, but in everything by prayer and thanksgiving let your requests be made known to God, and the peace of God will guard your heart.”",
                    if (isChildPersona) "Let's take three slow, cozy breaths together! God is holding your hand right now, and you are completely safe and loved."
                    else "Pause, breathe slowly, and place this weight into God's faithful hands. You do not have to solve tomorrow today—just take the next gentle step.",
                    "Lord, quiet my racing thoughts and wrap my heart in Your steady peace. Amen."
                )
            }
            listOf("sad", "lonely", "cry", "hurt", "grief", "triste", "solo", "llor", "dolor", "pena").any { it in q } -> {
                if (isEs) Quad(
                    "Salmo 34:18",
                    "«Cercano está el Señor a los quebrantados de corazón y salva a los de espíritu abatido.»",
                    if (isChildPersona) "Está bien sentirte triste a veces. Yo me siento cerquita de ti para escucharte y recordarte lo especial y amado que eres."
                    else "Tus lágrimas importan profundamente para Dios. En la noche más silenciosa, Su ternura permanece más cerca que tu propio aliento.",
                    "Padre compasivo, abraza este dolor con Tu consuelo y renueva mi esperanza. Amén."
                ) else Quad(
                    "Psalm 34:18",
                    "“The Lord is close to the brokenhearted and saves those who are crushed in spirit.”",
                    if (isChildPersona) "It is totally okay to feel sad sometimes. I'm sitting right beside you to cheer you up and remind you how deeply loved you are!"
                    else "Your tears are sacred and seen by God. Even in quiet grief, His tender presence stays closer than your own heartbeat.",
                    "Compassionate God, comfort this weary heart and gently restore my joy. Amen."
                )
            }
            listOf("school", "friend", "kind", "share", "game", "play", "escuela", "amigo", "amable", "jugar", "compartir").any { it in q } -> {
                if (isEs) Quad(
                    "Efesios 4:32",
                    "«Sean bondadosos y compasivos unos con otros, perdonándose mutuamente con alegría.»",
                    "Una sonrisa, compartir un turno o incluir a alguien que está solito hace que brille el amor de Dios más fuerte que mil estrellas.",
                    "Jesús amigo, ayúdame a ser amable, justo y alegre con todos hoy. Amén."
                ) else Quad(
                    "Ephesians 4:32",
                    "“Be kind and compassionate to one another, forgiving each other with a joyful heart.”",
                    "A warm smile, inviting someone new to play, or sharing a kind word shines God's light brighter than a sky full of stars!",
                    "Dear Jesus, help me be a kind, brave, and welcoming friend today. Amen."
                )
            }
            listOf("earth", "nature", "animal", "tree", "ocean", "planet", "tierra", "naturaleza", "animal", "árbol", "mar", "planeta").any { it in q } -> {
                if (isEs) Quad(
                    "Salmo 24:1",
                    "«Del Señor es la tierra y toda su plenitud; el mundo y todos los que en él habitan.»",
                    "Cada árbol, río, ave y pequeño ajolote es un regalo confiado a nuestro cuidado. Ahorrar agua, plantar flores y proteger a las criaturas es una oración viva.",
                    "Creador bondadoso, enséñanos a cuidar Tu hermosa Tierra con gratitud y respeto. Amén."
                ) else Quad(
                    "Psalm 24:1",
                    "“The earth is the Lord's, and everything in it, the world, and all who live in it.”",
                    "Every forest, sparkling stream, bird, and tiny creature is a gift entrusted to us. Caring for nature, saving water, and planting seeds is a living prayer of gratitude!",
                    "Loving Creator, teach us to protect Your beautiful Earth with gentle hands. Amen."
                )
            }
            listOf("thank", "grateful", "joy", "happy", "blessing", "gracias", "alegr", "feliz", "bendici").any { it in q } -> {
                if (isEs) Quad(
                    "1 Tesalonicenses 5:16–18",
                    "«Estén siempre alegres, oren sin cesar y den gracias a Dios en toda circunstancia.»",
                    "¡Qué hermoso corazón agradecido tienes! Dar gracias multiplica la alegría y abre los ojos a los pequeños milagros de cada día.",
                    "Gracias, Señor, por la vida, el amor y las bendiciones visibles e invisibles de hoy. Amén."
                ) else Quad(
                    "1 Thessalonians 5:16–18",
                    "“Rejoice always, pray continually, give thanks in all circumstances.”",
                    "What a radiant, grateful heart! Gratitude multiplies joy and helps us notice heaven's gentle gifts woven into ordinary moments.",
                    "Thank You, Lord, for life, love, and every seen and unseen blessing today. Amen."
                )
            }
            else -> {
                if (isEs) Quad(
                    persona.favoriteScriptureRefEs,
                    "«${persona.favoriteScriptureTextEs}»",
                    if (isChildPersona) "¡Qué gran pregunta! ${persona.mottoEs} Recuerda que siempre puedes hablar con Dios como con tu mejor amigo."
                    else "${persona.mottoEs} Sobre lo que me compartes, te invito a guardar un momento de silencio confiado y mirar esta situación con esperanza y amor.",
                    "Señor, ilumina nuestro camino con sabiduría, ternura y paz en este día. Amén."
                ) else Quad(
                    persona.favoriteScriptureRefEn,
                    "“${persona.favoriteScriptureTextEn}”",
                    if (isChildPersona) "What an awesome question! ${persona.mottoEn} Remember you can always talk to God just like your very best friend."
                    else "${persona.mottoEn} As you carry this question, pause in quiet trust—grace meets you right where you are with clarity and warmth.",
                    "Lord, guide our steps today with wisdom, kindness, and steady peace. Amen."
                )
            }
        }

        val opening = if (isEs) persona.greetingEs else persona.greetingEn
        val closing = if (isEs) persona.closingEs else persona.closingEn
        val prayerLabel = if (isEs) "Oración breve:" else "Short Prayer:"

        val full = buildString {
            appendLine(opening)
            appendLine()
            appendLine("$ref — $verse")
            appendLine()
            appendLine(counsel)
            appendLine()
            appendLine("$prayerLabel $prayer")
            appendLine()
            append(closing)
        }

        return OfflinePersonaReply(
            persona = persona,
            fullMessage = full,
            scriptureRef = ref,
            shortPrayer = prayer
        )
    }

    private data class Quad(
        val ref: String,
        val verse: String,
        val counsel: String,
        val prayer: String
    )
}

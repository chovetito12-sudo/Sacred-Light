package com.example.data.community

/**
 * Strict deterministic pre-upload content safety moderator for the Sacred Light Community Board
 * and Fellowship / Direct Chat.
 *
 * Runs BEFORE any post, reply, or chat message is uploaded to Firebase Firestore:
 * 1. Blocks ALL sexual, explicit, adult, grooming, dating/hookup, violent, self-harm, profanity,
 *    harassment, hate-speech, spam/scam/crypto, or personal contact/PII content.
 * 2. Requires Bulletin Board topics to genuinely relate to faith, Scripture, saints, prayer,
 *    family encouragement, charity, sacred music/art, or care for God's Earth.
 * 3. Allows respectful fellowship greetings and faith-centered conversation in chat rooms and DMs
 *    while blocking all inappropriate, explicit, or non-faith promotional/harmful behavior.
 */
data class ModerationResult(
    val allowed: Boolean,
    val reasonEn: String = "",
    val reasonEs: String = ""
)

object CommunityContentModerator {

    private val blockedExplicitAndAbuseTerms: Set<String> = setOf(
        // Sexual / explicit / NSFW / dating / grooming
        "sex", "sexual", "sexy", "porn", "porno", "pornography", "nsfw", "nude", "nudes", "naked",
        "xxx", "hentai", "erotic", "erotica", "fetish", "bdsm", "onlyfans", "camgirl", "escort",
        "prostitute", "stripper", "hookup", "horny", "orgasm", "masturbate", "masturbation",
        "penis", "vagina", "boobs", "tits", "breasts", "butt", "asshole", "dick", "cock", "pussy",
        "cunt", "whore", "slut", "milf", "incest", "rape", "molest", "pedophile", "grooming",
        "sext", "sexting", "send pics", "send nudes", "hot singles", "sugar daddy", "sugar baby",
        "tinder", "grindr", "fwb", "one night stand", "make out", "kiss me", "sleep with",
        // Spanish explicit / sexual
        "sexo", "sexual", "porno", "pornografia", "desnudo", "desnuda", "desnudos", "puta",
        "puto", "zorra", "verga", "pene", "vagina", "tetas", "nalgas", "orgasmo", "masturbar",
        "violacion", "acosar", "caliente", "cachondo", "cachonda", "coger", "follar",
        // Profanity / slurs / violence / drugs / scams
        "fuck", "fucking", "fucked", "fucker", "shit", "bullshit", "bitch", "bastard", "damn you",
        "motherfucker", "stfu", "wtf", "piss off", "crap", "retard", "faggot", "nigger", "kike",
        "chink", "spic", "nazi", "hitler", "kill yourself", "kys", "suicide", "murder", "bomb",
        "terrorist", "shoot up", "meth", "cocaine", "heroin", "weed", "marijuana", "mdma",
        "cabron", "pendejo", "chingar", "chingada", "mierda", "joder", "maricon", "maldito",
        "matate", "suicidio", "drogas", "cocaina",
        // Spam / scams / gambling / crypto
        "bitcoin", "crypto", "forex", "casino", "gamble", "gambling", "lottery", "wire transfer",
        "cashapp", "venmo me", "paypal me", "western union", "gift card", "click here", "buy now",
        "free money", "get rich", "investment opportunity", "whatsapp me", "telegram me"
    )

    private val faithAndKindnessLexicon: Set<String> = setOf(
        // Core Christian / Catholic / interfaith spiritual terms (EN)
        "god", "jesus", "christ", "lord", "holy", "spirit", "father", "mary", "virgin", "guadalupe",
        "lourdes", "fatima", "saint", "saints", "martyr", "blessed", "venerable", "angel", "angels",
        "archangel", "michael", "gabriel", "raphael", "pray", "prayer", "prayers", "praying", "amen",
        "bible", "scripture", "gospel", "psalm", "psalms", "proverbs", "genesis", "exodus", "isaiah",
        "matthew", "mark", "luke", "john", "acts", "romans", "corinthians", "revelation", "verse",
        "rosary", "novena", "consecration", "chaplet", "mass", "eucharist", "communion", "baptism",
        "confession", "sacrament", "church", "parish", "cathedral", "chapel", "christian", "catholic",
        "orthodox", "protestant", "faith", "hope", "charity", "love", "mercy", "grace", "peace",
        "forgive", "forgiveness", "healing", "heal", "blessing", "bless", "thank", "grateful",
        "gratitude", "praise", "worship", "adore", "adoration", "veneration", "hymn", "hymns",
        "chant", "choir", "music", "song", "sing", "sacred", "icon", "painting", "art", "cross",
        "crucifix", "heaven", "eternal", "soul", "heart", "family", "children", "kids", "mother",
        "homeschool", "virtue", "kindness", "compassion", "humility", "patience", "courage",
        "earth", "creation", "nature", "environment", "animals", "wildlife", "forest", "ocean",
        "garden", "francis", "assisi", "juan diego", "joseph", "therese", "pio", "faustina",
        "apparition", "vision", "miracle", "testimony", "experience", "reflection", "devotional",
        "poem", "poetry", "journal", "intercede", "intercession", "patron", "elyon", "jehovah",
        "yahweh", "adonai", "shaddai", "kingdom", "fellowship", "community", "brother", "sister",
        "help", "support", "encouragement", "comfort", "strength", "wisdom", "guidance", "light",
        "sunday", "easter", "christmas", "lent", "advent", "pentecost", "fasting", "almsgiving",
        // Spanish faith & kindness terms
        "dios", "jesus", "jesucristo", "cristo", "senor", "santo", "santa", "santos", "espiritu",
        "padre", "maria", "virgen", "angel", "angeles", "orar", "oracion", "oraciones", "rezar",
        "biblia", "escritura", "evangelio", "salmo", "versiculo", "rosario", "novena", "consagracion",
        "misa", "eucaristia", "iglesia", "parroquia", "cristiano", "catolico", "fe", "esperanza",
        "caridad", "amor", "misericordia", "gracia", "paz", "perdon", "perdonar", "sanacion",
        "bendicion", "bendiga", "gracias", "alabanza", "adoracion", "himno", "canto", "musica",
        "sagrado", "cruz", "cielo", "alma", "corazon", "familia", "ninos", "virtud", "bondad",
        "tierra", "creacion", "naturaleza", "animales", "milagro", "testimonio", "experiencia",
        "reflexion", "devocional", "poema", "escrito", "intercesion", "jehova", "yahveh", "reino",
        "hermano", "hermana", "ayuda", "fortaleza", "sabiduria", "luz", "pascua", "navidad", "cuaresma", "adviento"
    )

    private val fellowshipGreetingLexicon: Set<String> = setOf(
        "hello", "hi", "welcome", "good morning", "good evening", "good afternoon", "greetings",
        "hola", "buenos dias", "buenas tardes", "buenas noches", "bienvenido", "bienvenida",
        "how are you", "como estas", "nice to meet", "gusto en saludarte", "thank you", "thanks",
        "gracias", "agree", "beautiful", "hermoso", "wonderful", "amen", "yes", "si"
    )

    private val phoneOrLinkRegex = Regex(
        "(https?://\\S+|www\\.\\S+|\\b\\d{3}[-.\\s]?\\d{3}[-.\\s]?\\d{4}\\b|[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})",
        RegexOption.IGNORE_CASE
    )

    private fun normalize(text: String): String {
        return text.lowercase()
            .replace('á', 'a').replace('é', 'e').replace('í', 'i').replace('ó', 'o').replace('ú', 'u')
            .replace('ñ', 'n').replace('ü', 'u')
            .replace('@', 'a').replace('0', 'o').replace('1', 'i').replace('3', 'e').replace('$', 's')
    }

    private fun containsBlockedTerm(rawText: String): Boolean {
        val norm = normalize(rawText)
        val tokens = norm.split(Regex("[^a-z]+")).filter { it.isNotBlank() }.toSet()
        for (term in blockedExplicitAndAbuseTerms) {
            if (' ' in term) {
                if (norm.contains(term)) return true
            } else {
                if (tokens.contains(term)) return true
                if (term.length >= 5 && norm.contains(term)) return true
            }
        }
        return false
    }

    private fun hasFaithRelevance(rawText: String): Boolean {
        val norm = normalize(rawText)
        val tokens = norm.split(Regex("[^a-z]+")).filter { it.isNotBlank() }.toSet()
        for (kw in faithAndKindnessLexicon) {
            if (' ' in kw) {
                if (norm.contains(kw)) return true
            } else if (tokens.contains(kw)) {
                return true
            }
        }
        return false
    }

    private fun isWarmFellowshipGreeting(rawText: String): Boolean {
        val norm = normalize(rawText)
        return fellowshipGreetingLexicon.any { norm.contains(it) }
    }

    fun moderateTopic(title: String, body: String): ModerationResult {
        val cleanTitle = title.trim()
        val cleanBody = body.trim()
        if (cleanTitle.length < 4 || cleanBody.length < 10) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Please enter a clear title (4+ characters) and a faith-focused message (10+ characters).",
                reasonEs = "Por favor escribe un título claro (4+ caracteres) y un mensaje de fe (10+ caracteres)."
            )
        }
        if (cleanTitle.length > 120 || cleanBody.length > 1200) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Posts must keep titles under 120 characters and messages under 1,200 characters.",
                reasonEs = "El título debe tener máximo 120 caracteres y el mensaje máximo 1,200 caracteres."
            )
        }
        val combined = "$cleanTitle $cleanBody"
        if (phoneOrLinkRegex.containsMatchIn(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "For community safety, external URLs, email addresses, and phone numbers cannot be posted.",
                reasonEs = "Por seguridad comunitaria, no se permiten enlaces externos, correos ni números telefónicos."
            )
        }
        if (containsBlockedTerm(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Blocked by Auto-Moderation: Sexual, explicit, profane, violent, or inappropriate content is strictly prohibited.",
                reasonEs = "Bloqueado por Moderación Automática: Se prohíbe estrictamente contenido sexual, explícito, ofensivo o inapropiado."
            )
        }
        if (!hasFaithRelevance(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Topics on this board must relate to faith, prayer, Scripture, saints, sacred music/art, family encouragement, or caring for God's Earth.",
                reasonEs = "Los temas de este tablón deben relacionarse con la fe, oración, Biblia, santos, música/arte sagrado, familia o cuidado de la Tierra."
            )
        }
        return ModerationResult(allowed = true)
    }

    private val appSuggestionLexicon: Set<String> = setOf(
        "add", "addition", "feature", "suggest", "suggestion", "petition", "request", "idea",
        "improve", "improvement", "update", "section", "page", "tab", "mode", "setting", "option",
        "audio", "voice", "sound", "music", "midi", "tablature", "guitar", "piano", "hymn", "song",
        "game", "games", "level", "levels", "avatar", "character", "npc", "button", "controls",
        "language", "translation", "spanish", "english", "latin", "font", "theme", "dark", "light",
        "color", "layout", "offline", "cache", "download", "bookmark", "journal", "calendar",
        "reminder", "notification", "widget", "gallery", "art", "painting", "fullscreen", "news",
        "community", "board", "chat", "poll", "kids", "family", "homeschool", "lesson", "quiz",
        "tutorial", "privacy", "accessibility", "subtitles", "sign", "app", "sacred", "bug", "fix",
        // Spanish app-feedback terms
        "agregar", "anadir", "funcion", "sugerencia", "peticion", "solicitud", "idea", "mejorar",
        "mejora", "actualizacion", "seccion", "pestana", "modo", "opcion", "sonido", "voz", "juego",
        "juegos", "nivel", "niveles", "idioma", "traduccion", "fuente", "tema", "oscuro", "diseno",
        "descargar", "recordatorio", "galeria", "pintura", "noticias", "comunidad", "encuesta",
        "aplicacion", "error", "corregir", "subtitulos"
    )

    private fun hasSuggestionOrFaithRelevance(rawText: String): Boolean {
        if (hasFaithRelevance(rawText)) return true
        val norm = normalize(rawText)
        val tokens = norm.split(Regex("[^a-z]+")).filter { it.isNotBlank() }.toSet()
        return appSuggestionLexicon.any { kw ->
            if (' ' in kw) norm.contains(kw) else tokens.contains(kw)
        }
    }

    fun moderateSuggestion(title: String, body: String): ModerationResult {
        val cleanTitle = title.trim()
        val cleanBody = body.trim()
        if (cleanTitle.length < 4 || cleanBody.length < 10) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Please enter a clear petition title (4+ characters) and describe your suggestion (10+ characters).",
                reasonEs = "Por favor escribe un título claro (4+ caracteres) y describe tu sugerencia (10+ caracteres)."
            )
        }
        if (cleanTitle.length > 120 || cleanBody.length > 1000) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Suggestions must keep titles under 120 characters and descriptions under 1,000 characters.",
                reasonEs = "Las sugerencias deben tener máximo 120 caracteres en el título y 1,000 en la descripción."
            )
        }
        val combined = "$cleanTitle $cleanBody"
        if (phoneOrLinkRegex.containsMatchIn(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "For community safety, external URLs, email addresses, and phone numbers cannot be posted.",
                reasonEs = "Por seguridad comunitaria, no se permiten enlaces externos, correos ni números telefónicos."
            )
        }
        if (containsBlockedTerm(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Blocked by Auto-Moderation: Sexual, explicit, profane, violent, or inappropriate content is strictly prohibited.",
                reasonEs = "Bloqueado por Moderación Automática: Se prohíbe estrictamente contenido sexual, explícito, ofensivo o inapropiado."
            )
        }
        if (!hasSuggestionOrFaithRelevance(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Please describe a constructive faith-friendly feature, prayer, Scripture, music, art, kids, Earth-care, or app improvement suggestion.",
                reasonEs = "Por favor describe una sugerencia constructiva para mejorar la app, sus oraciones, Biblia, música, arte, niños o cuidado de la Tierra."
            )
        }
        return ModerationResult(allowed = true)
    }

    fun moderateMessageOrReply(text: String, requireFaithOrGreeting: Boolean = true): ModerationResult {
        val clean = text.trim()
        if (clean.length < 2) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Please type a short respectful message before sending.",
                reasonEs = "Por favor escribe un mensaje respetuoso antes de enviar."
            )
        }
        if (clean.length > 800) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Messages must be under 800 characters.",
                reasonEs = "Los mensajes deben tener menos de 800 caracteres."
            )
        }
        if (phoneOrLinkRegex.containsMatchIn(clean)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "For everyone's protection, external links, emails, and phone numbers are blocked in chat.",
                reasonEs = "Para proteger a todos, se bloquean enlaces externos, correos y teléfonos en el chat."
            )
        }
        if (containsBlockedTerm(clean)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Blocked by Auto-Moderation: Explicit, sexual, profane, abusive, or inappropriate messages are never allowed here.",
                reasonEs = "Bloqueado por Moderación Automática: Nunca se permiten mensajes sexuales, explícitos, groseros ni inapropiados."
            )
        }
        if (requireFaithOrGreeting && !hasFaithRelevance(clean) && !isWarmFellowshipGreeting(clean)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Please keep conversation centered on faith, prayer, Scripture, encouragement, kindness, or caring for creation.",
                reasonEs = "Por favor mantén la conversación centrada en la fe, oración, Biblia, respeto, aliento o cuidado de la creación."
            )
        }
        return ModerationResult(allowed = true)
    }

    fun moderateSharedSong(
        title: String,
        description: String,
        lyrics: String,
        chordsLine: String,
        tablature: String,
        melodyNotes: String
    ): ModerationResult {
        val cleanTitle = title.trim()
        val cleanDesc = description.trim()
        val cleanLyrics = lyrics.trim()
        val cleanTab = tablature.trim()
        val cleanNotes = melodyNotes.trim()

        if (cleanTitle.length < 3 || cleanTitle.length > 120) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Song title must be between 3 and 120 characters.",
                reasonEs = "El título de la canción debe tener entre 3 y 120 caracteres."
            )
        }
        if (cleanLyrics.length < 8 || cleanLyrics.length > 2400) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Please include wholesome song lyrics (8 to 2,400 characters).",
                reasonEs = "Por favor incluye la letra sana de tu canción (entre 8 y 2,400 caracteres)."
            )
        }
        if (cleanDesc.length > 600 || cleanTab.length > 2400 || cleanNotes.length > 1200 || chordsLine.trim().length > 240) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Song description, tablature, chords, or notes exceed maximum length.",
                reasonEs = "La descripción, tablatura, acordes o notas exceden el límite permitido."
            )
        }
        val combinedText = "$cleanTitle $cleanDesc $cleanLyrics $chordsLine $cleanTab"
        if (phoneOrLinkRegex.containsMatchIn(combinedText)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "For community safety, external URLs, emails, and phone numbers cannot be included in shared songs.",
                reasonEs = "Por seguridad comunitaria, no se permiten enlaces externos, correos ni teléfonos en canciones compartidas."
            )
        }
        if (containsBlockedTerm(combinedText)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Blocked by Auto-Moderation: Explicit, sexual, profane, violent, or inappropriate lyrics are strictly prohibited.",
                reasonEs = "Bloqueado por Moderación Automática: Se prohíben letras sexuales, explícitas, groseras o inapropiadas."
            )
        }
        if (!hasFaithRelevance("$cleanTitle $cleanDesc $cleanLyrics")) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Shared songs on this board must reflect faith, praise, prayer, Scripture, peace, kindness, family, or care for creation.",
                reasonEs = "Las canciones compartidas deben reflejar fe, alabanza, oración, paz, bondad, familia o cuidado de la creación."
            )
        }
        return ModerationResult(allowed = true)
    }

    fun moderatePrayerOrWriting(
        title: String,
        body: String,
        scriptureRef: String = ""
    ): ModerationResult {
        val cleanTitle = title.trim()
        val cleanBody = body.trim()
        val cleanRef = scriptureRef.trim()
        if (cleanTitle.length < 4 || cleanBody.length < 12) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Please enter a clear title (4+ characters) and your prayer, testimony, or writing (12+ characters).",
                reasonEs = "Por favor escribe un título claro (4+ caracteres) y tu oración, testimonio o escrito (12+ caracteres)."
            )
        }
        if (cleanTitle.length > 120 || cleanBody.length > 3000 || cleanRef.length > 100) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Titles must be under 120 characters, references under 100, and prayers/writings under 3,000 characters.",
                reasonEs = "El título debe tener máximo 120 caracteres, la referencia 100 y el texto 3,000 caracteres."
            )
        }
        val combined = "$cleanTitle $cleanBody $cleanRef"
        if (phoneOrLinkRegex.containsMatchIn(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "For community safety, external URLs, email addresses, and phone numbers cannot be posted.",
                reasonEs = "Por seguridad comunitaria, no se permiten enlaces externos, correos ni teléfonos."
            )
        }
        if (containsBlockedTerm(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Blocked by Auto-Moderation: Sexual, explicit, profane, violent, or inappropriate content is strictly prohibited.",
                reasonEs = "Bloqueado por Moderación Automática: Se prohíbe estrictamente contenido sexual, explícito, grosero o inapropiado."
            )
        }
        if (!hasFaithRelevance(combined)) {
            return ModerationResult(
                allowed = false,
                reasonEn = "Shared prayers, writings, and testimonies must genuinely relate to faith, God, prayer, Scripture, saints, gratitude, healing, or spiritual encouragement.",
                reasonEs = "Las oraciones, escritos y testimonios deben relacionarse con la fe, Dios, oración, Biblia, santos, gratitud, sanación o aliento espiritual."
            )
        }
        return ModerationResult(allowed = true)
    }
}

package com.example.media

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

private const val MUSIC_TAG = "SacredMusicEngine"
private const val SAMPLE_RATE = 22_050

enum class SacredMusicTrack(
    val titleEn: String,
    val titleEs: String,
    val moodEn: String,
    val moodEs: String,
    val bpm: Int,
    val isRetroGame: Boolean,
    val melodyMidi: IntArray,
    val bassMidi: IntArray,
    val arpOffsets: IntArray
) {
    DAWN_HARP(
        titleEn = "Golden Dawn Harp",
        titleEs = "Arpa del Amanecer Dorado",
        moodEn = "Devotionals & Morning Peace",
        moodEs = "Devocionales y Paz Matutina",
        bpm = 84,
        isRetroGame = false,
        // C major warm uplifting pentatonic motif
        melodyMidi = intArrayOf(64, 67, 72, 71, 69, 67, 64, 62, 60, 64, 67, 72, 74, 72, 69, 67),
        bassMidi = intArrayOf(48, 48, 52, 52, 45, 45, 48, 48, 41, 41, 48, 48, 43, 43, 48, 48),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    MARIAN_LULLABY(
        titleEn = "Ave Rosa Marian Lullaby",
        titleEs = "Arrullo Mariano Ave Rosa",
        moodEn = "Rosary, Mary & Apparitions",
        moodEs = "Rosario, María y Apariciones",
        bpm = 76,
        isRetroGame = false,
        // F major tender flowing melody
        melodyMidi = intArrayOf(65, 69, 72, 74, 72, 69, 67, 65, 69, 70, 72, 77, 76, 74, 72, 69),
        bassMidi = intArrayOf(41, 41, 45, 45, 46, 46, 48, 48, 41, 41, 46, 46, 48, 48, 41, 41),
        arpOffsets = intArrayOf(0, 7, 12, 19)
    ),
    SHEPHERD_FLUTE(
        titleEn = "Green Pastures Shepherd Flute",
        titleEs = "Flauta del Buen Pastor",
        moodEn = "Psalms, Stories & Calm Reflection",
        moodEs = "Salmos, Historias y Calma",
        bpm = 82,
        isRetroGame = false,
        // G major pastoral flute
        melodyMidi = intArrayOf(67, 71, 74, 76, 74, 71, 69, 67, 64, 67, 71, 74, 72, 71, 69, 67),
        bassMidi = intArrayOf(43, 43, 47, 47, 48, 48, 50, 50, 40, 40, 48, 48, 50, 50, 43, 43),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    CATHEDRAL_CHORALE(
        titleEn = "Sanctuary Cathedral Chorale",
        titleEs = "Coral del Santuario",
        moodEn = "Mass, First Communion & Confirmation",
        moodEs = "Misa, Primera Comunión y Confirmación",
        bpm = 72,
        isRetroGame = false,
        // D major noble hymn
        melodyMidi = intArrayOf(62, 66, 69, 74, 73, 71, 69, 66, 67, 69, 71, 74, 73, 71, 69, 74),
        bassMidi = intArrayOf(38, 38, 45, 45, 47, 47, 42, 42, 43, 43, 38, 38, 45, 45, 38, 38),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    JOYFUL_ANGELS_CANTICLE(
        titleEn = "Seraphim Starlight Bells",
        titleEs = "Campanas de Luz de Serafines",
        moodEn = "Angels, Nativity & Joyful Praise",
        moodEs = "Ángeles, Navidad y Alabanza",
        bpm = 104,
        isRetroGame = false,
        // E major sparkling bell canticle
        melodyMidi = intArrayOf(68, 71, 76, 75, 76, 80, 78, 76, 73, 76, 75, 71, 73, 75, 76, 76),
        bassMidi = intArrayOf(40, 40, 44, 44, 45, 45, 47, 47, 49, 49, 45, 45, 47, 47, 40, 40),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    HEROIC_RED_SEA(
        titleEn = "Pillar of Fire Anthem",
        titleEs = "Himno Columna de Fuego",
        moodEn = "Courage, Red Sea & Saint Heroes",
        moodEs = "Valentía, Mar Rojo y Santos",
        bpm = 112,
        isRetroGame = false,
        // D Dorian / F heroic epic
        melodyMidi = intArrayOf(62, 69, 72, 74, 72, 69, 67, 69, 65, 67, 69, 72, 74, 76, 74, 74),
        bassMidi = intArrayOf(38, 38, 41, 41, 43, 43, 45, 45, 41, 41, 43, 43, 45, 45, 38, 38),
        arpOffsets = intArrayOf(0, 7, 12, 15)
    ),
    PEACEFUL_LIONS_NIGHT(
        titleEn = "Lanterns of Lourdes & Peace",
        titleEs = "Linternas de Lourdes y Paz",
        moodEn = "Night Prayer, Daniel & Grotto",
        moodEs = "Oración Nocturna, Daniel y Gruta",
        bpm = 78,
        isRetroGame = false,
        // A minor -> C major warm starlight
        melodyMidi = intArrayOf(69, 72, 76, 74, 72, 71, 69, 64, 67, 72, 74, 76, 79, 76, 72, 69),
        bassMidi = intArrayOf(45, 45, 48, 48, 43, 43, 40, 40, 41, 41, 48, 48, 43, 43, 45, 45),
        arpOffsets = intArrayOf(0, 7, 12, 15)
    ),
    SNES_TEPEYAC_QUEST(
        titleEn = "Tepeyac Rose Quest (16-Bit HD-2D)",
        titleEs = "Aventura de Rosas del Tepeyac (16-Bit)",
        moodEn = "Catchy SNES Side-Scroller Theme",
        moodEs = "Música Alegre de Aventura 16-Bit",
        bpm = 138,
        isRetroGame = true,
        // Bright joyful 16-bit SNES overworld platformer melody!
        melodyMidi = intArrayOf(72, 76, 79, 84, 83, 79, 76, 74, 72, 74, 76, 79, 81, 79, 76, 72, 74, 77, 81, 79, 76, 72, 74, 79, 84, 83, 81, 79, 76, 74, 72, 72),
        bassMidi = intArrayOf(48, 55, 48, 55, 45, 52, 45, 52, 41, 48, 41, 48, 43, 50, 43, 50, 41, 48, 41, 48, 48, 55, 48, 55, 45, 52, 43, 50, 48, 55, 48, 48),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    SNES_GALILEE_RPG(
        titleEn = "Assisi & Galilee Village (16-Bit RPG)",
        titleEs = "Aldea de Asís y Galilea (RPG 16-Bit)",
        moodEn = "Link's Awakening / Octopath RPG Melody",
        moodEs = "Melodía RPG Clásica estilo 16-Bit",
        bpm = 124,
        isRetroGame = true,
        // Cozy lush Nintendo/Octopath town exploration theme!
        melodyMidi = intArrayOf(67, 71, 74, 79, 78, 74, 71, 69, 67, 69, 71, 74, 76, 74, 71, 67, 72, 76, 79, 78, 76, 74, 71, 74, 79, 81, 79, 76, 74, 71, 69, 67),
        bassMidi = intArrayOf(43, 50, 43, 50, 47, 54, 47, 54, 48, 55, 48, 55, 50, 57, 50, 57, 48, 55, 48, 55, 43, 50, 43, 50, 45, 52, 50, 57, 43, 50, 43, 43),
        arpOffsets = intArrayOf(0, 4, 7, 11)
    ),
    SNES_OCEAN_VOYAGE(
        titleEn = "Noah & Jonah Sea Voyage (16-Bit)",
        titleEs = "Travesía de Noé y Jonás (16-Bit)",
        moodEn = "Upbeat Ocean & Rainbow Adventure",
        moodEs = "Aventura Marina y Arcoíris",
        bpm = 132,
        isRetroGame = true,
        // Bouncy nautical 16-bit chiptune!
        melodyMidi = intArrayOf(69, 72, 76, 79, 76, 74, 72, 69, 65, 69, 72, 76, 74, 72, 71, 67, 69, 72, 76, 81, 79, 76, 74, 72, 74, 76, 79, 76, 74, 72, 69, 69),
        bassMidi = intArrayOf(45, 52, 48, 55, 45, 52, 48, 55, 41, 48, 41, 48, 43, 50, 43, 50, 45, 52, 48, 55, 41, 48, 43, 50, 48, 55, 43, 50, 45, 52, 45, 45),
        arpOffsets = intArrayOf(0, 3, 7, 12)
    ),
    AMAZING_GRACE_CHORALE(
        titleEn = "Amazing Grace (Traditional Hymn)",
        titleEs = "Sublime Gracia (Himno Tradicional)",
        moodEn = "Classic Christian Hymn • Public Domain",
        moodEs = "Himno Cristiano Clásico • Dominio Público",
        bpm = 74,
        isRetroGame = false,
        // Traditional New Britain melody in G major
        melodyMidi = intArrayOf(62, 67, 71, 67, 71, 69, 67, 64, 62, 62, 67, 71, 67, 71, 69, 74, 71, 74, 71, 67, 62, 64, 67, 64, 62, 62, 67, 71, 67, 71, 69, 67),
        bassMidi = intArrayOf(43, 43, 47, 47, 43, 43, 48, 48, 43, 43, 43, 43, 47, 47, 50, 50, 43, 43, 48, 48, 43, 43, 48, 48, 43, 43, 43, 43, 48, 48, 50, 43),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    BE_THOU_MY_VISION_HARP(
        titleEn = "Be Thou My Vision (Celtic Slane)",
        titleEs = "Sé Tú Mi Visión (Arpa Celta)",
        moodEn = "Ancient Irish Christian Hymn",
        moodEs = "Antiguo Himno Cristiano Irlandés",
        bpm = 84,
        isRetroGame = false,
        // Traditional Irish Slane melody in D major
        melodyMidi = intArrayOf(62, 62, 64, 62, 59, 57, 59, 62, 62, 66, 69, 71, 69, 66, 64, 62, 69, 71, 74, 74, 73, 71, 69, 66, 62, 64, 66, 69, 66, 64, 62, 62),
        bassMidi = intArrayOf(38, 38, 45, 45, 47, 47, 43, 43, 38, 38, 45, 45, 47, 47, 45, 38, 45, 45, 47, 47, 45, 45, 42, 42, 43, 43, 38, 38, 45, 45, 38, 38),
        arpOffsets = intArrayOf(0, 7, 12, 19)
    ),
    JOYFUL_ODE_CREATION(
        titleEn = "Joyful, Joyful We Adore Thee (Ode)",
        titleEs = "Himno de la Alegría y Alabanza",
        moodEn = "Uplifting Christian Praise & Victory",
        moodEs = "Alabanza Cristiana Alegre",
        bpm = 108,
        isRetroGame = false,
        // Beethoven's public-domain Ode to Joy hymn melody in C major
        melodyMidi = intArrayOf(64, 64, 65, 67, 67, 65, 64, 62, 60, 60, 62, 64, 64, 62, 62, 62, 64, 64, 65, 67, 67, 65, 64, 62, 60, 60, 62, 64, 62, 60, 60, 60),
        bassMidi = intArrayOf(48, 48, 43, 43, 48, 48, 43, 43, 48, 48, 41, 41, 48, 43, 43, 43, 48, 48, 43, 43, 48, 48, 43, 43, 48, 48, 41, 41, 43, 48, 48, 48),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    SILENT_NIGHT_LULLABY(
        titleEn = "Silent Night / Noche de Paz",
        titleEs = "Noche de Paz (Arrullo Sagrado)",
        moodEn = "Christmas, Bedtime & Quiet Peace",
        moodEs = "Navidad, Descanso y Paz Nocturna",
        bpm = 68,
        isRetroGame = false,
        // Franz Gruber's 1818 Silent Night melody in C major
        melodyMidi = intArrayOf(67, 69, 67, 64, 67, 69, 67, 64, 74, 74, 71, 71, 72, 72, 67, 67, 69, 69, 72, 71, 69, 67, 69, 67, 64, 74, 74, 77, 74, 71, 72, 76),
        bassMidi = intArrayOf(48, 48, 48, 48, 48, 48, 48, 48, 43, 43, 43, 43, 48, 48, 48, 48, 41, 41, 41, 41, 48, 48, 48, 48, 48, 43, 43, 43, 43, 43, 48, 48),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    GREGORIAN_VESPERS(
        titleEn = "Benedictine Vespers Chant",
        titleEs = "Vísperas Gregorianas Benedictinas",
        moodEn = "Evening Prayer, Monastic Peace & Lectio Divina",
        moodEs = "Oración Vespertina y Paz Monástica",
        bpm = 64,
        isRetroGame = false,
        // Modal D Dorian monastic chant contour
        melodyMidi = intArrayOf(62, 65, 67, 69, 69, 67, 65, 64, 62, 64, 65, 67, 65, 64, 62, 62),
        bassMidi = intArrayOf(38, 38, 38, 45, 45, 43, 41, 41, 38, 38, 41, 43, 41, 40, 38, 38),
        arpOffsets = intArrayOf(0, 7, 12, 14)
    ),
    DAVID_GOLDEN_HARP(
        titleEn = "King David's Golden Harp",
        titleEs = "El Arpa Dorada del Rey David",
        moodEn = "Psalms, Anxiety Relief & Gentle Healing",
        moodEs = "Salmos, Calma y Sanación del Corazón",
        bpm = 78,
        isRetroGame = false,
        // Flowing A flat / G major pentatonic harp
        melodyMidi = intArrayOf(67, 69, 71, 74, 76, 74, 71, 69, 67, 64, 67, 71, 74, 79, 76, 74),
        bassMidi = intArrayOf(43, 43, 47, 47, 48, 48, 50, 50, 40, 40, 43, 43, 48, 48, 50, 43),
        arpOffsets = intArrayOf(0, 4, 7, 14)
    ),
    CATHEDRAL_ORGAN_TOCCATA(
        titleEn = "St. Peter's Basilica Processional",
        titleEs = "Procesional de la Basílica de San Pedro",
        moodEn = "Solemn Sunday Worship & Grandeur",
        moodEs = "Liturgia Dominical y Solemnidad",
        bpm = 88,
        isRetroGame = false,
        // Noble C major processional hymn
        melodyMidi = intArrayOf(60, 64, 67, 72, 76, 74, 72, 71, 69, 72, 74, 76, 77, 76, 74, 72),
        bassMidi = intArrayOf(36, 36, 40, 40, 43, 43, 47, 47, 45, 45, 41, 41, 43, 43, 36, 36),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    GUADALUPE_SERENADE(
        titleEn = "Tepeyac Rose Guitar & Harp",
        titleEs = "Serenata de Rosas del Tepeyac",
        moodEn = "Our Lady of Guadalupe & Latin Devotion",
        moodEs = "Virgen de Guadalupe y Devoción Latina",
        bpm = 86,
        isRetroGame = false,
        // Warm 6/8 lyrical Spanish Marian serenade in F major
        melodyMidi = intArrayOf(65, 69, 72, 74, 72, 70, 69, 67, 65, 67, 69, 72, 74, 77, 76, 72),
        bassMidi = intArrayOf(41, 45, 48, 46, 48, 41, 45, 48, 41, 46, 48, 45, 46, 48, 41, 41),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    ASSISI_WOODLAND_FLUTE(
        titleEn = "Assisi Meadow & Brother Sun",
        titleEs = "Pradera de Asís y Hermano Sol",
        moodEn = "St. Francis, Creation Care & Homeschool Focus",
        moodEs = "San Francisco, Naturaleza y Estudio",
        bpm = 90,
        isRetroGame = false,
        // Bright pastoral G major flute & strings
        melodyMidi = intArrayOf(71, 74, 76, 79, 76, 74, 71, 67, 69, 71, 74, 76, 74, 71, 69, 67),
        bassMidi = intArrayOf(43, 43, 48, 48, 43, 43, 50, 50, 45, 45, 47, 47, 48, 50, 43, 43),
        arpOffsets = intArrayOf(0, 7, 11, 14)
    ),
    ST_CECILIA_STRINGS(
        titleEn = "Saint Cecilia Chamber Adagio",
        titleEs = "Adagio de Cuerdas de Santa Cecilia",
        moodEn = "Sacred Art Museum & Manuscript Viewing",
        moodEs = "Museo de Arte Sagrado y Manuscritos",
        bpm = 70,
        isRetroGame = false,
        // Expressive E minor / G major baroque strings
        melodyMidi = intArrayOf(64, 67, 71, 72, 71, 69, 67, 66, 64, 67, 71, 76, 74, 72, 71, 71),
        bassMidi = intArrayOf(40, 40, 43, 43, 48, 48, 47, 47, 40, 40, 45, 45, 47, 47, 40, 40),
        arpOffsets = intArrayOf(0, 3, 7, 12)
    ),
    BYZANTINE_CHERUBIC(
        titleEn = "Byzantine Cherubic Hymn (Mount Sinai)",
        titleEs = "Himno Querúbico Bizantino (Monte Sinaí)",
        moodEn = "Icons, Eastern Liturgy & Deep Stillness",
        moodEs = "Íconos, Liturgia Oriental y Silencio",
        bpm = 62,
        isRetroGame = false,
        // Ancient Byzantine harmonic drone & chant
        melodyMidi = intArrayOf(64, 65, 68, 69, 71, 69, 68, 65, 64, 65, 68, 69, 68, 65, 64, 64),
        bassMidi = intArrayOf(40, 40, 40, 40, 45, 45, 40, 40, 40, 40, 41, 41, 40, 40, 40, 40),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    MIDNIGHT_MASS_BELLS(
        titleEn = "Bethlehem Starlight Chimes",
        titleEs = "Campanas Estrelladas de Belén",
        moodEn = "Advent, Christmas Eve & Candlelight Peace",
        moodEs = "Adviento, Nochebuena y Velas",
        bpm = 76,
        isRetroGame = false,
        // Crystalline F major holiday carillon
        melodyMidi = intArrayOf(72, 74, 76, 77, 76, 74, 72, 69, 70, 72, 74, 77, 76, 74, 72, 72),
        bassMidi = intArrayOf(41, 41, 48, 48, 46, 46, 41, 41, 46, 46, 48, 48, 41, 48, 41, 41),
        arpOffsets = intArrayOf(0, 4, 7, 16)
    ),
    ETHIOPIAN_KRAR_HYMN(
        titleEn = "Lalibela Krar Lyre Praise",
        titleEs = "Alabanza Etíope de Arpa Krar (Lalibela)",
        moodEn = "Ethiopian 81-Book Bible & Ancient Praise",
        moodEs = "Biblia Etíope y Alabanza Antigua",
        bpm = 84,
        isRetroGame = false,
        // Warm Tizita major pentatonic Ethiopian lyre scale
        melodyMidi = intArrayOf(60, 62, 64, 67, 69, 67, 64, 62, 60, 64, 67, 72, 69, 67, 64, 60),
        bassMidi = intArrayOf(48, 48, 43, 43, 45, 45, 43, 43, 48, 48, 45, 45, 43, 43, 48, 48),
        arpOffsets = intArrayOf(0, 4, 7, 9)
    ),
    CELTIC_ABBEY_HARP(
        titleEn = "Iona & Kells Celtic Abbey Harp",
        titleEs = "Arpa Celta de la Abadía de Kells",
        moodEn = "Illuminated Manuscripts & St. Patrick Blessing",
        moodEs = "Manuscritos Iluminados y Bendición Celta",
        bpm = 80,
        isRetroGame = false,
        // Lush D major Celtic harp arpeggiation
        melodyMidi = intArrayOf(62, 66, 69, 71, 74, 71, 69, 66, 64, 67, 69, 71, 69, 66, 64, 62),
        bassMidi = intArrayOf(38, 38, 45, 45, 43, 43, 38, 38, 40, 40, 43, 43, 45, 45, 38, 38),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    // --- AUTHENTIC NAMED HYMN & CHANT MELODIES (v27.0) ---
    AVE_MARIA_SCHUBERT(
        titleEn = "Ave Maria (Franz Schubert — Authentic Melody)",
        titleEs = "Ave María (Franz Schubert — Melodía Auténtica)",
        moodEn = "Authentic Schubert Ellens dritter Gesang (Harp & Voice)",
        moodEs = "Melodía Auténtica Ave María de Schubert (Arpa y Voz)",
        bpm = 62,
        isRetroGame = false,
        // Schubert's Ave Maria opening phrases in C major (C-C-B-C-D-C... E-D-C-A-G...)
        melodyMidi = intArrayOf(
            72, 72, 72, 71, 72, 74, 72, 72,
            74, 74, 72, 71, 69, 67, 67, 67,
            72, 72, 74, 76, 74, 72, 74, 72,
            71, 69, 67, 71, 74, 72, 72, 72
        ),
        bassMidi = intArrayOf(
            48, 48, 48, 48, 48, 48, 48, 48,
            43, 43, 43, 43, 43, 43, 43, 43,
            48, 48, 41, 41, 43, 43, 45, 45,
            41, 41, 43, 43, 43, 48, 48, 48
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    SALVE_REGINA_CHANT(
        titleEn = "Salve Regina (Authentic Solemn Chant)",
        titleEs = "Salve Regina (Canto Gregoriano Auténtico)",
        moodEn = "Authentic Marian Evening Antiphon (Mode V)",
        moodEs = "Antífona Mariana Nocturna Auténtica",
        bpm = 66,
        isRetroGame = false,
        // Salve Regina simple tone contour in C major: C-E-G-A-G... A-B-C-G... A-G-F-E-D-C
        melodyMidi = intArrayOf(
            60, 64, 67, 69, 67, 67, 69, 71,
            72, 67, 69, 67, 65, 64, 62, 60,
            67, 69, 71, 72, 74, 72, 71, 69,
            67, 65, 64, 62, 64, 62, 60, 60
        ),
        bassMidi = intArrayOf(
            48, 48, 48, 48, 48, 48, 45, 45,
            48, 48, 41, 41, 43, 43, 48, 48,
            43, 43, 47, 48, 43, 48, 45, 41,
            43, 41, 48, 43, 48, 43, 48, 48
        ),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    LOURDES_AVE_MARIA(
        titleEn = "Immaculate Mary (Lourdes Ave Hymn)",
        titleEs = "El Trece de Mayo (Himno de Lourdes)",
        moodEn = "Authentic Lourdes Candlelight Processional (3/4)",
        moodEs = "Auténtico Himno de las Antorchas de Lourdes",
        bpm = 96,
        isRetroGame = false,
        // Authentic Lourdes hymn in F major: C-F-F-A-F-F-G-A-G / A-Bb-A-G-F (Ave, Ave, Ave Maria!)
        melodyMidi = intArrayOf(
            60, 65, 65, 69, 65, 65, 67, 69,
            67, 67, 60, 67, 67, 70, 67, 67,
            69, 70, 69, 69, 72, 72, 74, 72,
            70, 69, 67, 69, 70, 69, 67, 65
        ),
        bassMidi = intArrayOf(
            41, 41, 41, 41, 41, 41, 48, 48,
            48, 48, 48, 48, 48, 48, 48, 48,
            41, 41, 41, 41, 46, 46, 46, 46,
            48, 48, 48, 48, 46, 48, 41, 41
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    LA_GUADALUPANA_SERENADE(
        titleEn = "La Guadalupana (Authentic Tepeyac Waltz)",
        titleEs = "La Guadalupana (Vals Auténtico del Tepeyac)",
        moodEn = "Mexican Marian Folk Tribute (Guitar & Strings)",
        moodEs = "Tributo Mariano Mexicano (Guitarra y Cuerdas)",
        bpm = 102,
        isRetroGame = false,
        // Authentic warm 3/4 La Guadalupana melody contour in G major
        melodyMidi = intArrayOf(
            62, 67, 67, 67, 71, 69, 67, 66,
            69, 69, 69, 72, 71, 69, 67, 67,
            71, 74, 74, 74, 76, 74, 72, 71,
            69, 72, 71, 69, 67, 66, 67, 67
        ),
        bassMidi = intArrayOf(
            43, 43, 43, 43, 43, 43, 50, 50,
            50, 50, 50, 50, 50, 50, 43, 43,
            43, 43, 48, 48, 48, 48, 43, 43,
            50, 50, 50, 50, 43, 50, 43, 43
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    PANIS_ANGELICUS_FRANCK(
        titleEn = "Panis Angelicus (César Franck — Authentic)",
        titleEs = "Panis Angelicus (César Franck — Auténtico)",
        moodEn = "Eucharistic Masterwork for Tenor, Harp & Organ",
        moodEs = "Obra Maestra Eucarística para Arpa y Órgano",
        bpm = 70,
        isRetroGame = false,
        // Authentic Panis Angelicus melody in G major: B-A-G-F#-G-E... A-B-C-B-A-G...
        melodyMidi = intArrayOf(
            71, 71, 69, 67, 66, 67, 64, 64,
            69, 69, 71, 72, 71, 69, 67, 67,
            74, 74, 76, 74, 72, 71, 69, 71,
            72, 71, 69, 67, 66, 67, 67, 67
        ),
        bassMidi = intArrayOf(
            43, 43, 43, 43, 47, 47, 40, 40,
            45, 45, 45, 45, 50, 50, 43, 43,
            47, 47, 48, 48, 45, 45, 50, 50,
            48, 48, 50, 50, 50, 43, 43, 43
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    AVE_VERUM_MOZART(
        titleEn = "Ave Verum Corpus K. 618 (Mozart — Authentic)",
        titleEs = "Ave Verum Corpus K. 618 (Mozart — Auténtico)",
        moodEn = "Serene Classical Eucharistic Motet in D Major",
        moodEs = "Sereno Motete Eucarístico Clásico en Re Mayor",
        bpm = 64,
        isRetroGame = false,
        // Mozart K. 618 opening phrases in D major: A-A-D-F#-A-G-G... G-G-B-A-G-F#-F#...
        melodyMidi = intArrayOf(
            69, 69, 74, 66, 69, 67, 67, 67,
            67, 67, 71, 69, 67, 66, 66, 66,
            64, 64, 69, 68, 69, 71, 73, 74,
            71, 69, 67, 66, 64, 62, 62, 62
        ),
        bassMidi = intArrayOf(
            38, 38, 38, 38, 45, 45, 45, 45,
            43, 43, 43, 43, 38, 38, 38, 38,
            45, 45, 45, 45, 45, 45, 45, 38,
            43, 43, 45, 45, 45, 38, 38, 38
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    PANGE_LINGUA_TANTUM(
        titleEn = "Pange Lingua & Tantum Ergo (Mode III Chant)",
        titleEs = "Pange Lingua y Tantum Ergo (Canto Modo III)",
        moodEn = "Authentic Phrygian Eucharistic Benediction Chant",
        moodEs = "Canto Frigio Auténtico de Adoración Eucarística",
        bpm = 68,
        isRetroGame = false,
        // Authentic Phrygian Pange Lingua in E: E-F-E-D-G-G-A-B-B / B-C-B-A-G-A-G-F-E
        melodyMidi = intArrayOf(
            64, 65, 64, 62, 67, 67, 69, 71,
            71, 72, 71, 69, 67, 69, 67, 65,
            67, 69, 72, 71, 69, 67, 69, 67,
            65, 64, 62, 64, 65, 64, 64, 64
        ),
        bassMidi = intArrayOf(
            40, 40, 40, 40, 43, 43, 45, 47,
            47, 48, 47, 45, 43, 45, 43, 41,
            43, 45, 48, 47, 45, 43, 45, 43,
            41, 40, 40, 40, 41, 40, 40, 40
        ),
        arpOffsets = intArrayOf(0, 7, 12, 15)
    ),
    VENI_CREATOR_CHANT(
        titleEn = "Veni Creator Spiritus (Authentic Chant)",
        titleEs = "Veni Creator Spiritus (Canto Auténtico)",
        moodEn = "Authentic Pentecost & Confirmation Gregorian Hymn",
        moodEs = "Himno Gregoriano Auténtico de Pentecostés",
        bpm = 72,
        isRetroGame = false,
        // Authentic Mode VIII Veni Creator in G: G-A-G-F-G-A-G-C-D / C-A-B-C-D-C-A-G
        melodyMidi = intArrayOf(
            67, 69, 67, 65, 67, 69, 67, 72,
            74, 72, 69, 71, 72, 74, 72, 69,
            67, 69, 72, 74, 72, 71, 69, 67,
            69, 71, 69, 67, 65, 67, 67, 67
        ),
        bassMidi = intArrayOf(
            43, 43, 43, 41, 43, 45, 43, 48,
            50, 48, 45, 47, 48, 50, 48, 45,
            43, 45, 48, 50, 48, 47, 45, 43,
            45, 47, 45, 43, 41, 43, 43, 43
        ),
        arpOffsets = intArrayOf(0, 7, 12, 16)
    ),
    HOLY_GOD_TE_DEUM(
        titleEn = "Holy God, We Praise Thy Name (Grosser Gott)",
        titleEs = "Santo Dios, Te Alabamos (Grosser Gott)",
        moodEn = "Authentic 1774 Cathedral Processional Hymn (3/4)",
        moodEs = "Auténtico Himno Catedralicio Te Deum (3/4)",
        bpm = 96,
        isRetroGame = false,
        // Authentic Grosser Gott in F major: F-F-F-E-F-G-F-E / G-G-G-A-G-F-E-F / A-A-A-Bb-A-G-F-G...
        melodyMidi = intArrayOf(
            65, 65, 65, 64, 65, 67, 65, 64,
            67, 67, 67, 69, 67, 65, 64, 65,
            69, 69, 69, 70, 69, 67, 65, 67,
            72, 70, 69, 67, 65, 64, 65, 65
        ),
        bassMidi = intArrayOf(
            41, 41, 41, 48, 41, 48, 41, 48,
            48, 48, 48, 41, 48, 41, 48, 41,
            41, 41, 41, 46, 41, 48, 41, 48,
            41, 46, 41, 48, 41, 48, 41, 41
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    HOLY_HOLY_HOLY_NICAEA(
        titleEn = "Holy, Holy, Holy! (Nicaea Authentic Hymn)",
        titleEs = "¡Santo, Santo, Santo! (Melodía Nicaea)",
        moodEn = "Authentic Dykes Trinity Morning Hymn",
        moodEs = "Auténtico Himno Matutino a la Trinidad",
        bpm = 92,
        isRetroGame = false,
        // Authentic Nicaea in D major: D-D-F#-F#-A-A / B-B-B-B-A-F# / A-A-A-A-D-C#-A...
        melodyMidi = intArrayOf(
            62, 62, 66, 66, 69, 69, 71, 71,
            71, 71, 69, 66, 69, 69, 69, 69,
            74, 73, 69, 69, 74, 74, 71, 71,
            69, 66, 64, 62, 66, 64, 62, 62
        ),
        bassMidi = intArrayOf(
            38, 38, 38, 38, 45, 45, 47, 47,
            43, 43, 38, 38, 45, 45, 45, 45,
            38, 45, 45, 45, 38, 38, 43, 43,
            38, 38, 45, 45, 45, 45, 38, 38
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    JESU_JOY_BACH(
        titleEn = "Jesu, Joy of Man's Desiring (Bach BWV 147)",
        titleEs = "Jesús, Alegría de los Hombres (Bach BWV 147)",
        moodEn = "Authentic Bach Flowing Triplet Chorale in G Major",
        moodEs = "Auténtico Coral Barroco de Bach en Sol Mayor",
        bpm = 104,
        isRetroGame = false,
        // Authentic BWV 147 flowing triplet motif in G major: G-A-B-D-C-C-E-D-D-G-F#-G-D-B-G-A-B-C...
        melodyMidi = intArrayOf(
            67, 69, 71, 74, 72, 72, 76, 74,
            74, 79, 78, 79, 74, 71, 67, 69,
            71, 72, 74, 76, 74, 72, 71, 69,
            71, 67, 66, 67, 69, 62, 66, 67
        ),
        bassMidi = intArrayOf(
            43, 43, 43, 48, 48, 48, 50, 50,
            43, 43, 43, 43, 47, 47, 43, 43,
            48, 48, 48, 48, 50, 50, 43, 45,
            47, 43, 50, 43, 50, 50, 50, 43
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    HALLELUJAH_HANDEL(
        titleEn = "Hallelujah Chorus (Handel's Messiah)",
        titleEs = "Coro Aleluya (El Mesías de Händel)",
        moodEn = "Authentic Baroque Oratorio Triumph in D Major",
        moodEs = "Auténtico Coro Triunfal del Mesías de Händel",
        bpm = 114,
        isRetroGame = false,
        // Authentic Hallelujah motif in D major: D-A-B-A / D-A-B-A / D-D-E-F#-E-D-E-D
        melodyMidi = intArrayOf(
            74, 69, 71, 69, 74, 69, 71, 69,
            74, 74, 76, 78, 76, 74, 76, 74,
            69, 71, 73, 74, 76, 74, 73, 71,
            74, 74, 76, 78, 76, 74, 74, 74
        ),
        bassMidi = intArrayOf(
            38, 38, 45, 45, 38, 38, 45, 45,
            38, 38, 43, 43, 45, 45, 38, 38,
            45, 45, 45, 38, 43, 38, 45, 45,
            38, 38, 43, 43, 45, 45, 38, 38
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    ADESTE_FIDELES_CAROL(
        titleEn = "O Come, All Ye Faithful (Adeste Fideles)",
        titleEs = "Venid Fieles Todos (Adeste Fideles)",
        moodEn = "Authentic 1743 Nativity Processional Carol",
        moodEs = "Auténtico Villancico de Navidad (1743)",
        bpm = 98,
        isRetroGame = false,
        // Authentic Adeste Fideles in G major: G-G-D-G-A-D / B-A-B-C-B-A-G / G-F#-E-F#-G-A-B-F#-E-D
        melodyMidi = intArrayOf(
            67, 67, 62, 67, 69, 62, 71, 69,
            71, 72, 71, 69, 67, 67, 66, 64,
            66, 67, 69, 71, 66, 64, 62, 62,
            74, 72, 71, 72, 71, 69, 67, 67
        ),
        bassMidi = intArrayOf(
            43, 43, 50, 43, 50, 50, 43, 50,
            43, 48, 43, 50, 43, 43, 50, 45,
            50, 43, 50, 43, 50, 45, 50, 50,
            43, 48, 43, 48, 43, 50, 43, 43
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    PESCADOR_DE_HOMBRES_SPANISH(
        titleEn = "Pescador de Hombres (Tú Has Venido a la Orilla)",
        titleEs = "Pescador de Hombres (Melodía Auténtica)",
        moodEn = "Authentic Hispanic Acoustic Guitar & Choir Hymn",
        moodEs = "Auténtico Canto Hispano con Guitarra y Coro",
        bpm = 84,
        isRetroGame = false,
        // Authentic Pescador de Hombres lyrical contour in D major (6/8)
        melodyMidi = intArrayOf(
            66, 66, 64, 62, 64, 66, 69, 69,
            67, 66, 64, 64, 67, 67, 66, 64,
            66, 67, 69, 66, 64, 62, 62, 69,
            71, 74, 73, 71, 69, 66, 64, 62
        ),
        bassMidi = intArrayOf(
            38, 38, 38, 38, 45, 45, 38, 38,
            43, 43, 45, 45, 43, 43, 45, 45,
            38, 38, 45, 38, 45, 38, 38, 38,
            43, 43, 45, 45, 38, 38, 45, 38
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    SANTA_MARIA_CAMINO_SPANISH(
        titleEn = "Santa María del Camino (Authentic Spanish Hymn)",
        titleEs = "Santa María del Camino (Melodía Auténtica)",
        moodEn = "Beloved Hispanic Marian Pilgrimage Processional",
        moodEs = "Amado Canto Mariano de Peregrinación Hispana",
        bpm = 96,
        isRetroGame = false,
        // Authentic Santa Maria del Camino in C major ("Mientras recorres la vida... Ven con nosotros al caminar")
        melodyMidi = intArrayOf(
            64, 64, 64, 67, 65, 64, 62, 62,
            65, 65, 65, 69, 67, 65, 64, 64,
            69, 69, 69, 72, 71, 69, 67, 67,
            65, 64, 62, 64, 67, 65, 64, 60
        ),
        bassMidi = intArrayOf(
            48, 48, 48, 48, 41, 41, 43, 43,
            41, 41, 41, 41, 43, 43, 48, 48,
            41, 41, 41, 41, 43, 43, 48, 48,
            41, 48, 43, 43, 43, 43, 48, 48
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    ),
    IT_IS_WELL_HYMN(
        titleEn = "It Is Well With My Soul (Ville du Havre)",
        titleEs = "Alcancé Salvación / Todo Está Bien en Mi Alma",
        moodEn = "Authentic Philip Bliss Comfort Chorale in C Major",
        moodEs = "Auténtico Coral de Consuelo en Do Mayor",
        bpm = 78,
        isRetroGame = false,
        // Authentic Ville du Havre in C major: G-G-F-E-E-D-E-F-A-G-F-E / G-C-B-A-A-G-F#-G...
        melodyMidi = intArrayOf(
            67, 67, 65, 64, 64, 62, 64, 65,
            69, 67, 65, 64, 67, 72, 71, 69,
            69, 67, 66, 67, 67, 72, 72, 71,
            69, 69, 74, 72, 71, 69, 67, 72
        ),
        bassMidi = intArrayOf(
            48, 48, 43, 48, 48, 43, 48, 41,
            41, 43, 43, 48, 48, 48, 45, 45,
            41, 43, 50, 43, 48, 48, 48, 45,
            41, 41, 43, 48, 43, 41, 43, 48
        ),
        arpOffsets = intArrayOf(0, 4, 7, 12)
    );

    companion object {
        fun forStoryOrMood(text: String, isKids: Boolean = false): SacredMusicTrack {
            val low = text.lowercase()
            return when {
                low.contains("whale") || low.contains("ballena") || low.contains("ark") || low.contains("arca") || low.contains("jonah") || low.contains("jonás") || low.contains("storm") || low.contains("tormenta") ->
                    if (isKids) SNES_OCEAN_VOYAGE else SHEPHERD_FLUTE
                low.contains("red sea") || low.contains("mar rojo") || low.contains("moses") || low.contains("moisés") || low.contains("esther") || low.contains("ester") || low.contains("joan") || low.contains("juana") ->
                    HEROIC_RED_SEA
                low.contains("david") || low.contains("psalm") || low.contains("salmo") || low.contains("prodigal") || low.contains("pródigo") ->
                    DAVID_GOLDEN_HARP
                low.contains("juan diego") || low.contains("tepeyac") || low.contains("guadalupe") ->
                    if (isKids) SNES_TEPEYAC_QUEST else GUADALUPE_SERENADE
                low.contains("mary") || low.contains("maría") || low.contains("rosary") || low.contains("rosario") || low.contains("fatima") || low.contains("fátima") || low.contains("annunciation") ->
                    MARIAN_LULLABY
                low.contains("lourdes") || low.contains("bernadette") || low.contains("lion") || low.contains("león") || low.contains("daniel") || low.contains("night") || low.contains("noche") ->
                    PEACEFUL_LIONS_NIGHT
                low.contains("ethiopia") || low.contains("etíope") || low.contains("enoch") || low.contains("lalibela") ->
                    ETHIOPIAN_KRAR_HYMN
                low.contains("patrick") || low.contains("patricio") || low.contains("kells") || low.contains("celtic") ->
                    CELTIC_ABBEY_HARP
                low.contains("angel") || low.contains("ángel") || low.contains("seraph") || low.contains("cherub") || low.contains("bethlehem") || low.contains("belén") || low.contains("nativity") || low.contains("pentecost") ->
                    JOYFUL_ANGELS_CANTICLE
                low.contains("communion") || low.contains("comunión") || low.contains("confirmation") || low.contains("confirmación") || low.contains("mass") || low.contains("misa") || low.contains("eucharist") || low.contains("emmaus") ->
                    CATHEDRAL_CHORALE
                low.contains("francis") || low.contains("francisco") || low.contains("creation") || low.contains("earth") || low.contains("tierra") ->
                    if (isKids) SNES_GALILEE_RPG else ASSISI_WOODLAND_FLUTE
                low.contains("shepherd") || low.contains("pastor") || low.contains("sheep") || low.contains("oveja") ->
                    if (isKids) SNES_GALILEE_RPG else SHEPHERD_FLUTE
                else -> if (isKids) SNES_GALILEE_RPG else DAWN_HARP
            }
        }
    }
}

/**
 * 100% offline polyphonic Sacred Music & 16-bit HD-2D SNES Game Soundtrack Synthesizer.
 * Uses Android's built-in AudioTrack with gentle, warm waveforms so voice narration
 * remains clear while music brings stories, prayers, devotionals, and games to life.
 */
object SacredMusicEngine {

    private val _activeTrack = MutableStateFlow<SacredMusicTrack?>(null)
    val activeTrack: StateFlow<SacredMusicTrack?> = _activeTrack.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _volume = MutableStateFlow(0.45f)
    val volume: StateFlow<Float> = _volume.asStateFlow()

    @Volatile
    private var running = false

    @Volatile
    private var currentTrackRef: SacredMusicTrack? = null

    @Volatile
    private var volumeRef: Float = 0.45f

    private var playbackThread: Thread? = null
    private val lock = Any()

    fun toggleTrack(track: SacredMusicTrack) {
        if (_isPlaying.value && _activeTrack.value == track) {
            stop()
        } else {
            play(track)
        }
    }

    fun play(track: SacredMusicTrack) {
        com.example.data.network.OfflineRealMusicAudioRepository.stopRealAudio()
        synchronized(lock) {
            currentTrackRef = track
            _activeTrack.value = track
            if (running && playbackThread?.isAlive == true) {
                _isPlaying.value = true
                return
            }
            running = true
            _isPlaying.value = true
            playbackThread = Thread({ renderLoop() }, "SacredMusicSynth").apply {
                priority = Thread.NORM_PRIORITY
                isDaemon = true
                start()
            }
        }
    }

    fun setVolume(newVolume: Float) {
        val clamped = newVolume.coerceIn(0.08f, 1.0f)
        volumeRef = clamped
        _volume.value = clamped
    }

    fun stop() {
        synchronized(lock) {
            running = false
            _isPlaying.value = false
            _activeTrack.value = null
            currentTrackRef = null
        }
    }

    private fun midiToHz(midi: Int): Double = 440.0 * Math.pow(2.0, (midi - 69) / 12.0)

    private fun renderLoop() {
        var audioTrack: AudioTrack? = null
        try {
            val minBuf = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(4096)

            audioTrack = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(minBuf * 2)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()

            audioTrack.play()

            val chunkSize = 1024
            val buffer = ShortArray(chunkSize)
            val reverbSize = 4410 // ~200 ms warm cathedral acoustic tail at 22050 Hz
            val reverbBuf = DoubleArray(reverbSize)
            var reverbIdx = 0
            var sampleCounter = 0L
            var melPhase = 0.0
            var melHarmPhase = 0.0
            var bassPhase = 0.0
            var arpPhase = 0.0
            var padPhase = 0.0

            while (running) {
                val track = currentTrackRef ?: break
                val samplesPerStep = ((SAMPLE_RATE * 60.0) / (track.bpm * 2.0)).toLong().coerceAtLeast(1800L)
                val vol = volumeRef.toDouble()

                for (i in 0 until chunkSize) {
                    if (!running) break
                    val stepIndex = ((sampleCounter / samplesPerStep) % track.melodyMidi.size).toInt()
                    val stepPos = (sampleCounter % samplesPerStep).toDouble() / samplesPerStep.toDouble()
                    val arpIndex = ((sampleCounter / (samplesPerStep / 2).coerceAtLeast(1L)) % track.arpOffsets.size).toInt()

                    val melMidi = track.melodyMidi[stepIndex]
                    val bassMidi = track.bassMidi[stepIndex % track.bassMidi.size]
                    val arpMidi = bassMidi + 12 + track.arpOffsets[arpIndex]

                    val vib = 1.0 + 0.0045 * sin(2.0 * PI * 5.2 * sampleCounter / SAMPLE_RATE)
                    val melHz = midiToHz(melMidi) * vib
                    val melHarmHz = midiToHz(melMidi - 5) // Warm choral/string harmonic support
                    val bassHz = midiToHz(bassMidi)
                    val arpHz = midiToHz(arpMidi)
                    val padHz = midiToHz(bassMidi + 19)

                    melPhase += 2.0 * PI * melHz / SAMPLE_RATE
                    melHarmPhase += 2.0 * PI * melHarmHz / SAMPLE_RATE
                    bassPhase += 2.0 * PI * bassHz / SAMPLE_RATE
                    arpPhase += 2.0 * PI * arpHz / SAMPLE_RATE
                    padPhase += 2.0 * PI * padHz / SAMPLE_RATE
                    if (melPhase > 2.0 * PI) melPhase -= 2.0 * PI
                    if (melHarmPhase > 2.0 * PI) melHarmPhase -= 2.0 * PI
                    if (bassPhase > 2.0 * PI) bassPhase -= 2.0 * PI
                    if (arpPhase > 2.0 * PI) arpPhase -= 2.0 * PI
                    if (padPhase > 2.0 * PI) padPhase -= 2.0 * PI

                    val drySample = if (track.isRetroGame) {
                        // Crisp 16-bit SNES style: warm pulse lead + soft triangle bass + sparkling chime arpeggio
                        val melEnv = (1.0 - stepPos * 0.55) * (if (stepPos < 0.04) stepPos / 0.04 else 1.0)
                        val lead = (if (sin(melPhase) >= 0.0) 0.55 else -0.55) * 0.48 + sin(melPhase) * 0.52
                        val bassTri = (2.0 / PI) * kotlin.math.asin(sin(bassPhase))
                        val arpEnv = exp(-((stepPos * 2.0) % 1.0) * 5.0)
                        val arpBell = (sin(arpPhase) + 0.35 * sin(arpPhase * 2.0)) * arpEnv
                        (lead * 0.34 * melEnv + bassTri * 0.30 + arpBell * 0.22)
                    } else {
                        // Lush Cathedral Ensemble: bowed symphony strings + vocal choir formant + concert harp + cello bass
                        val attack = (stepPos / 0.09).coerceAtMost(1.0)
                        val release = (1.0 - ((stepPos - 0.82).coerceAtLeast(0.0) / 0.18)).coerceIn(0.25, 1.0)
                        val stringLead = (
                            sin(melPhase) * 0.54 +
                                sin(melPhase * 2.0) * 0.24 +
                                sin(melPhase * 3.0) * 0.12 +
                                sin(melPhase * 4.0) * 0.06
                            ) * attack * release
                        val choirHarm = (sin(melHarmPhase) * 0.65 + sin(melHarmPhase * 2.0) * 0.25) * attack * 0.32
                        val harpEnv = exp(-((stepPos * 2.0) % 1.0) * 3.8)
                        val harpWave = (sin(arpPhase) + 0.32 * sin(arpPhase * 2.0) + 0.10 * sin(arpPhase * 3.0)) * harpEnv
                        val celloPad = (sin(bassPhase) * 0.58 + sin(bassPhase * 2.0) * 0.22 + sin(padPhase) * 0.25) * 0.48
                        (stringLead * 0.36 + choirHarm * 0.18 + harpWave * 0.22 + celloPad * 0.26)
                    }

                    val wet = reverbBuf[reverbIdx]
                    val finalSample = if (track.isRetroGame) {
                        drySample
                    } else {
                        val mixed = drySample * 0.80 + wet * 0.28
                        reverbBuf[reverbIdx] = drySample * 0.60 + wet * 0.36
                        reverbIdx = (reverbIdx + 1) % reverbSize
                        mixed
                    }

                    val scaled = (finalSample * vol * 16_500.0).coerceIn(-30_000.0, 30_000.0)
                    buffer[i] = scaled.toInt().toShort()
                    sampleCounter++
                }

                if (running) {
                    audioTrack.write(buffer, 0, chunkSize)
                }
            }
        } catch (e: Exception) {
            Log.w(MUSIC_TAG, "Sacred music playback stopped gracefully", e)
        } finally {
            try {
                audioTrack?.stop()
                audioTrack?.release()
            } catch (_: Exception) {
            }
        }
    }
}

package com.example.data.offline

import com.example.media.MidiInstrument

/**
 * Massive offline expansion adding 38+ additional Catholic, Christian, Spanish, Latin & Eastern
 * playable MIDI compositions (total 68+ offline MIDIs) plus 30+ standalone Guitar/Piano Tablature sheets
 * (total 46+ standalone tabs) — 100% offline with built-in synthesizer playback!
 */
object OfflineMidiAndTablatureExpansion {

    private fun midi(
        id: String,
        titleEn: String,
        titleEs: String,
        composerEra: String,
        categoryEn: String,
        categoryEs: String,
        isLesserKnown: Boolean,
        key: String,
        bpm: Int,
        inst: MidiInstrument,
        notes: List<Int>,
        beats: List<Float>,
        chords: String,
        tab: String,
        piano: String
    ) = SacredMidiPiece(
        id = id,
        titleEn = titleEn,
        titleEs = titleEs,
        composerEra = composerEra,
        categoryEn = categoryEn,
        categoryEs = categoryEs,
        isLesserKnown = isLesserKnown,
        keySignature = key,
        bpm = bpm,
        defaultInstrument = inst,
        midiNotes = notes.toIntArray(),
        noteBeats = beats.toFloatArray(),
        chordsLine = chords,
        guitarTab = tab,
        pianoNotes = piano
    )

    val extraSacredMidis: List<SacredMidiPiece> = listOf(
        // === SPANISH CATHOLIC & CHRISTIAN MIDIS ===
        midi(
            "midi_es_pescador", "Pescador de Hombres (Tú Has Venido a la Orilla)", "Pescador de Hombres",
            "P. Cesáreo Gabaráin • 1974", "Spanish Catholic Classic", "Clásico Católico Español",
            false, "C Major", 90, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(64, 64, 64, 65, 64, 62, 64, 65, 67, 67, 69, 67, 65, 64, 62, 60),
            listOf(1f, 1f, 1f, 0.5f, 0.5f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "C - G7 - C - C7 - F - Dm - G7 - C",
            "e|--0--0--0--1--0-----0--1--3--3--5--3--1--0-----|\nB|-----------------3--------------------------3--1|",
            "E4 E4 E4 F4 E4 D4 E4 F4 G4 | G4 A4 G4 F4 E4 D4 C4"
        ),
        midi(
            "midi_es_junto_a_ti", "Junto a Ti, María", "Junto a Ti, María",
            "Tradicional Mariana Hispana", "Spanish Marian Hymn", "Canto Mariano en Español",
            false, "D Major", 84, MidiInstrument.CELESTIAL_HARP,
            listOf(66, 66, 67, 69, 69, 67, 66, 64, 62, 64, 66, 67, 66, 64, 62),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "D - A - Bm - F#m - G - D - Em - A7 - D",
            "e|--2--2--3--5--5--3--2--0-----0--2--3--2--0-----|\nB|--------------------------3-----------------3--|",
            "F#4 F#4 G4 A4 A4 G4 F#4 E4 D4 | E4 F#4 G4 F#4 E4 D4"
        ),
        midi(
            "midi_es_la_guadalupana", "La Guadalupana (Tepeyac Marian Anthem)", "La Guadalupana",
            "Tradicional Mexicana", "Spanish Marian Classic", "Clásico Guadalupano",
            false, "G Major", 104, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(62, 67, 71, 71, 71, 69, 67, 69, 71, 71, 72, 74, 72, 71, 69, 67),
            listOf(1f, 1f, 1.5f, 0.5f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "G - D7 - G - C - D7 - G",
            "e|-----3--7--7--7--5--3--5--7--7--8--10--8--7--5--3--|\nB|--3------------------------------------------------|",
            "D4 G4 B4 B4 B4 A4 G4 A4 B4 | B4 C5 D5 C5 B4 A4 G4"
        ),
        midi(
            "midi_es_santa_maria_camino", "Santa María del Camino", "Santa María del Camino",
            "Juan Antonio Espinosa • 1969", "Spanish Processional", "Canto Mariano en Español",
            false, "C Major", 96, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(64, 67, 67, 69, 67, 65, 64, 62, 64, 67, 72, 71, 69, 67, 64, 62, 60),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "C - F - C - G7 - C - F - C - G7 - C",
            "e|--0--3--3--5--3--1--0-----0--3--8--7--5--3--0-----|\nB|-----------------------3-----------------------3--1|",
            "E4 G4 G4 A4 G4 F4 E4 D4 | E4 G4 C5 B4 A4 G4 E4 D4 C4"
        ),
        midi(
            "midi_es_cantemos_amor", "Cantemos al Amor de los Amores", "Cantemos al Amor de los Amores",
            "I. Busca de Sagastizábal • 1911", "Spanish Eucharistic Anthem", "Himno Eucarístico Español",
            false, "F Major", 92, MidiInstrument.PIPE_ORGAN,
            listOf(65, 69, 72, 72, 74, 72, 70, 69, 67, 69, 70, 72, 69, 67, 65),
            listOf(1f, 1f, 1.5f, 0.5f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "F - C7 - F - Bb - F - C7 - F",
            "e|--1--5--8--8--10--8--6--5--3--5--6--8--5--3--1--|",
            "F4 A4 C5 C5 D5 C5 Bb4 A4 G4 | A4 Bb4 C5 A4 G4 F4"
        ),
        midi(
            "midi_es_dios_esta_aqui", "Dios Está Aquí", "Dios Está Aquí",
            "Tradicional Alabanza Hispana", "Spanish Worship", "Alabanza en Español",
            false, "D Major", 82, MidiInstrument.GRAND_PIANO,
            listOf(66, 67, 69, 69, 67, 66, 64, 62, 64, 66, 67, 69, 66, 64, 62),
            listOf(1f, 1f, 2f, 1f, 1f, 1f, 1.5f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "D - A - Bm - G - A7 - D",
            "e|--2--3--5--5--3--2--0-----0--2--3--5--2--0-----|\nB|-----------------------3--------------------3--|",
            "F#4 G4 A4 A4 G4 F#4 E4 D4 | E4 F#4 G4 A4 F#4 E4 D4"
        ),
        midi(
            "midi_es_tan_cerca", "Tan Cerca de Mí", "Tan Cerca de Mí",
            "Tradicional Eucarístico Hispano", "Spanish Eucharist", "Canto Eucarístico Español",
            false, "D Major", 88, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(62, 66, 69, 69, 71, 69, 67, 66, 64, 66, 67, 66, 64, 62),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "D - A7 - Bm - G - Em - A7 - D",
            "e|-----2--5--5--7--5--3--2--0--2--3--2--0-----|\nB|--3--------------------------------------3--|",
            "D4 F#4 A4 A4 B4 A4 G4 F#4 E4 F#4 G4 F#4 E4 D4"
        ),
        midi(
            "midi_es_entre_tus_manos", "Entre Tus Manos", "Entre Tus Manos",
            "Tradicional Ofertorio Hispano", "Spanish Offertory", "Ofertorio en Español",
            false, "D Major", 86, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(66, 66, 67, 66, 64, 62, 64, 66, 69, 67, 66, 64, 62),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "D - Em - A7 - D - Bm - Em - A7 - D",
            "e|--2--2--3--2--0-----0--2--5--3--2--0-----|\nB|-----------------3--------------------3--|",
            "F#4 F#4 G4 F#4 E4 D4 | E4 F#4 A4 G4 F#4 E4 D4"
        ),
        midi(
            "midi_es_alma_misionera", "Alma Misionera", "Alma Misionera",
            "Tradicional Misionera Hispana", "Spanish Mission Hymn", "Canto Misionero",
            false, "G Major", 94, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(67, 71, 74, 74, 72, 71, 69, 67, 69, 71, 72, 71, 69, 67),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "G - D - Em - C - G - D - G",
            "e|--3--7--10--10--8--7--5--3--5--7--8--7--5--3--|",
            "G4 B4 D5 D5 C5 B4 A4 G4 | A4 B4 C5 B4 A4 G4"
        ),
        midi(
            "midi_es_oh_maria", "Oh María, Madre Mía", "Oh María, Madre Mía",
            "Tradicional Mariana Española", "Spanish Marian Classic", "Clásico Mariano Español",
            false, "C Major", 92, MidiInstrument.GRAND_PIANO,
            listOf(67, 72, 71, 69, 67, 65, 64, 67, 69, 67, 65, 64, 62, 60),
            listOf(1f, 1.5f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "C - G7 - C - F - C - G7 - C",
            "e|--3--8--7--5--3--1--0--3--5--3--1--0--------|\nB|--------------------------------------3--1--|",
            "G4 C5 B4 A4 G4 F4 E4 | G4 A4 G4 F4 E4 D4 C4"
        ),
        midi(
            "midi_es_alabado_santisimo", "Alabado Sea el Santísimo", "Alabado Sea el Santísimo",
            "Tradicional Hispana s. XVII", "Spanish Benediction", "Bendición Eucarística",
            false, "F Major", 84, MidiInstrument.PIPE_ORGAN,
            listOf(65, 65, 69, 72, 70, 69, 67, 69, 70, 69, 67, 65),
            listOf(1f, 1f, 1.5f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "F - Bb - C7 - F",
            "e|--1--1--5--8--6--5--3--5--6--5--3--1--|",
            "F4 F4 A4 C5 Bb4 A4 G4 | A4 Bb4 A4 G4 F4"
        ),
        midi(
            "midi_es_resucito", "Resucitó, Aleluya", "Resucitó, Aleluya",
            "Tradicional Pascual Hispana", "Spanish Easter", "Canto Pascual",
            false, "E Minor", 112, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(64, 67, 71, 71, 74, 72, 71, 69, 67, 69, 71, 67, 66, 64),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "Em - D - C - B7 - Em",
            "e|--0--3--7--7--10--8--7--5--3--5--7--3--2--0--|",
            "E4 G4 B4 B4 D5 C5 B4 A4 G4 | A4 B4 G4 F#4 E4"
        ),
        midi(
            "midi_es_ven_espiritu", "Ven, Espíritu Santo", "Ven, Espíritu Santo",
            "Tradicional Pentecostal Hispana", "Spanish Pentecost", "Pentecostés en Español",
            false, "C Major", 84, MidiInstrument.CHOIR_STRINGS,
            listOf(64, 65, 67, 69, 67, 65, 64, 62, 64, 67, 65, 64, 62, 60),
            listOf(1f, 1f, 1.5f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "C - F - G - Am - F - G7 - C",
            "e|--0--1--3--5--3--1--0-----0--3--1--0--------|\nB|-----------------------3--------------3--1--|",
            "E4 F4 G4 A4 G4 F4 E4 D4 | E4 G4 F4 E4 D4 C4"
        ),
        midi(
            "midi_es_corazon_santo", "Corazón Santo, Tú Reinarás", "Corazón Santo, Tú Reinarás",
            "Tradicional Sagrado Corazón", "Spanish Sacred Heart", "Sagrado Corazón",
            false, "G Major", 96, MidiInstrument.PIPE_ORGAN,
            listOf(67, 71, 74, 71, 72, 74, 76, 74, 72, 71, 69, 71, 69, 67),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "G - D7 - G - C - G - D7 - G",
            "e|--3--7--10--7--8--10--12--10--8--7--5--7--5--3--|",
            "G4 B4 D5 B4 C5 D5 E5 D5 C5 B4 A4 B4 A4 G4"
        ),
        // === LATIN, GREGORIAN, POLYPHONY & HIDDEN GEMS ===
        midi(
            "midi_veni_sancte_spiritus", "Veni Sancte Spiritus (Golden Sequence)", "Veni Sancte Spiritus (Secuencia Dorada)",
            "Stephen Langton • 13th c. Mode I", "Pentecost Sequence", "Secuencia de Pentecostés",
            true, "D Dorian", 86, MidiInstrument.PIPE_ORGAN,
            listOf(62, 64, 65, 67, 65, 64, 62, 65, 67, 69, 70, 69, 67, 65, 64, 62),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "Dm - F - C - Gm - Dm",
            "e|-----0--1--3--1--0-----1--3--5--6--5--3--1--0-----|\nB|--3-----------------3--------------------------3--|",
            "D4 E4 F4 G4 F4 E4 D4 | F4 G4 A4 Bb4 A4 G4 F4 E4 D4"
        ),
        midi(
            "midi_o_salutaris_hostia", "O Salutaris Hostia (O Saving Victim)", "O Salutaris Hostia",
            "St. Thomas Aquinas • Duguet Melody", "Eucharistic Adoration", "Exposición del Santísimo",
            false, "F Major", 78, MidiInstrument.PIPE_ORGAN,
            listOf(65, 69, 72, 70, 69, 67, 65, 67, 69, 72, 74, 72, 70, 69, 67, 65),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "F - C - Dm - Bb - C7 - F",
            "e|--1--5--8--6--5--3--1--3--5--8--10--8--6--5--3--1--|",
            "F4 A4 C5 Bb4 A4 G4 F4 | G4 A4 C5 D5 C5 Bb4 A4 G4 F4"
        ),
        midi(
            "midi_ave_maria_gounod", "Ave Maria (Bach / Gounod Prelude)", "Ave María (Bach / Gounod)",
            "J. S. Bach (1722) & C. Gounod (1859)", "Classical Marian Masterwork", "Obra Maestra Mariana",
            false, "C Major", 74, MidiInstrument.CELESTIAL_HARP,
            listOf(64, 65, 67, 72, 71, 69, 67, 65, 64, 69, 67, 65, 64, 62, 60),
            listOf(2f, 1.5f, 1.5f, 2f, 1f, 1f, 1.5f, 1f, 1.5f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "C - Dm7/C - G7/B - C - Am - D7 - G7 - C",
            "e|--0--1--3--8--7--5--3--1--0--5--3--1--0--------|\nB|-----------------------------------------3--1--|",
            "E4 F4 G4 C5 B4 A4 G4 F4 E4 | A4 G4 F4 E4 D4 C4"
        ),
        midi(
            "midi_vexilla_regis", "Vexilla Regis Prodeunt (Royal Banners Forward Go)", "Vexilla Regis (Estandartes del Rey)",
            "St. Venantius Fortunatus • 569 AD", "Ancient Passiontide Gem", "Himno de Pasión del Siglo VI",
            true, "D Dorian", 82, MidiInstrument.PIPE_ORGAN,
            listOf(65, 67, 69, 69, 70, 69, 67, 65, 67, 69, 67, 65, 64, 62),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - F - Bb - C - Dm",
            "e|--1--3--5--5--6--5--3--1--3--5--3--1--0-----|\nB|-----------------------------------------3--|",
            "F4 G4 A4 A4 Bb4 A4 G4 F4 | G4 A4 G4 F4 E4 D4"
        ),
        midi(
            "midi_jesu_dulcis_memoria", "Jesu Dulcis Memoria (Jesus, the Very Thought of Thee)", "Jesu Dulcis Memoria",
            "12th c. Cistercian Chant • Mode I", "Monastic Hidden Gem", "Joya Monástica del Siglo XII",
            true, "D Dorian", 80, MidiInstrument.CHOIR_STRINGS,
            listOf(62, 65, 67, 69, 69, 67, 65, 67, 69, 67, 65, 64, 62),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "Dm - F - C - Gm - Dm",
            "e|-----1--3--5--5--3--1--3--5--3--1--0-----|\nB|--3-----------------------------------3--|",
            "D4 F4 G4 A4 A4 G4 F4 G4 A4 G4 F4 E4 D4"
        ),
        midi(
            "midi_tota_pulchra_es", "Tota Pulchra Es, Maria (All Fair Art Thou)", "Tota Pulchra Es, María",
            "4th c. Marian Antiphon • Mode I", "Lesser-Known Immaculate Conception Chant", "Antífona de la Inmaculada",
            true, "D Dorian", 84, MidiInstrument.CELESTIAL_HARP,
            listOf(62, 69, 70, 69, 67, 65, 67, 69, 65, 64, 62, 65, 64, 62),
            listOf(1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - Gm - C - F - Am - Dm",
            "e|-----5--6--5--3--1--3--5--1--0-----1--0-----|\nB|--3-----------------------------3--------3--|",
            "D4 A4 Bb4 A4 G4 F4 G4 A4 F4 E4 D4 F4 E4 D4"
        ),
        midi(
            "midi_salve_mater", "Salve Mater Misericordiae", "Salve Mater Misericordiae",
            "11th c. Carmelite Marian Chant • Mode V", "Lesser-Known Marian Gem", "Joya Mariana Carmelita",
            true, "F Major", 86, MidiInstrument.CHOIR_STRINGS,
            listOf(65, 69, 72, 72, 74, 72, 70, 69, 72, 70, 69, 67, 65),
            listOf(1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "F - Bb - C - F - Dm - C - F",
            "e|--1--5--8--8--10--8--6--5--8--6--5--3--1--|",
            "F4 A4 C5 C5 D5 C5 Bb4 A4 C5 Bb4 A4 G4 F4"
        ),
        midi(
            "midi_christus_vincit", "Christus Vincit, Christus Regnat (Laudes Regiae)", "Christus Vincit (Cristo Vence, Cristo Reina)",
            "8th c. Carolingian Acclamation", "Solemn Acclamation", "Aclamación Solemne Antigua",
            true, "G Major", 100, MidiInstrument.BELL_CARILLON,
            listOf(67, 71, 74, 74, 71, 74, 76, 74, 72, 71, 69, 71, 67),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "G - D - Em - C - D7 - G",
            "e|--3--7--10--10--7--10--12--10--8--7--5--7--3--|",
            "G4 B4 D5 D5 B4 D5 E5 D5 C5 B4 A4 B4 G4"
        ),
        midi(
            "midi_in_paradisum", "In Paradisum (May the Angels Lead You)", "In Paradisum (Al Paraíso Te Lleven los Ángeles)",
            "Ancient Roman Rite • Mode VII", "Funeral Consolation Chant", "Canto de Esperanza Eterna",
            true, "G Mixolydian", 78, MidiInstrument.CHOIR_STRINGS,
            listOf(67, 69, 71, 72, 71, 69, 67, 71, 74, 72, 71, 69, 67),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "G - C - G - D - F - G",
            "e|--3--5--7--8--7--5--3--7--10--8--7--5--3--|",
            "G4 A4 B4 C5 B4 A4 G4 | B4 D5 C5 B4 A4 G4"
        ),
        midi(
            "midi_da_pacem_domine", "Da Pacem, Domine (Give Peace, O Lord)", "Da Pacem, Domine (Danos la Paz, Señor)",
            "6th c. Gregorian Peace Antiphon", "Ancient Peace Chant", "Antífona Antigua de la Paz",
            true, "D Dorian", 76, MidiInstrument.CHOIR_STRINGS,
            listOf(62, 65, 64, 62, 67, 65, 64, 65, 67, 69, 67, 65, 64, 62),
            listOf(1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "Dm - C - F - Gm - Dm",
            "e|-----1--0-----3--1--0--1--3--5--3--1--0-----|\nB|--3--------3-----------------------------3--|",
            "D4 F4 E4 D4 G4 F4 E4 F4 G4 A4 G4 F4 E4 D4"
        ),
        midi(
            "midi_concordi_laetitia", "Concordi Laetitia (With Harmonious Joy)", "Concordi Laetitia (Gozo Mariano Pascual)",
            "14th c. Easter Marian Sequence • Mode VI", "Lesser-Known Medieval Gem", "Joya Medieval Mariana",
            true, "F Major", 104, MidiInstrument.BELL_CARILLON,
            listOf(65, 67, 69, 70, 69, 67, 65, 69, 72, 70, 69, 67, 65),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "F - C - Dm - Bb - C7 - F",
            "e|--1--3--5--6--5--3--1--5--8--6--5--3--1--|",
            "F4 G4 A4 Bb4 A4 G4 F4 | A4 C5 Bb4 A4 G4 F4"
        ),
        midi(
            "midi_lourdes_ave", "Immaculate Mary (Lourdes Pilgrimage Ave)", "El Trece de Mayo (Himno de Lourdes)",
            "1873 French Marian Processional", "Marian Pilgrimage", "Peregrinación Mariana",
            false, "G Major", 100, MidiInstrument.BELL_CARILLON,
            listOf(62, 67, 67, 71, 67, 69, 69, 71, 72, 71, 69, 67, 74, 71, 69, 67),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1.5f, 1f, 1f, 2f),
            "G - D7 - G - C - G - D7 - G",
            "e|-----3--3--7--3--5--5--7--8--7--5--3--10--7--5--3--|\nB|--3------------------------------------------------|",
            "D4 G4 G4 B4 G4 A4 A4 B4 C5 B4 A4 G4 | D5 B4 A4 G4"
        ),
        midi(
            "midi_adeste_fideles", "Adeste Fideles (O Come, All Ye Faithful)", "Adeste Fideles (Venid Fieles Todos)",
            "John Francis Wade • 1743", "Christmas Classic", "Villancico Universal",
            false, "G Major", 102, MidiInstrument.PIPE_ORGAN,
            listOf(67, 67, 62, 67, 69, 62, 71, 69, 71, 72, 71, 69, 67, 66, 67),
            listOf(1f, 2f, 1f, 1f, 2f, 2f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 2f),
            "G - D - G - C - G - D7 - G",
            "e|--3--3-----3--5-----7--5--7--8--7--5--3--2--3--|\nB|--------3--------3-----------------------------|",
            "G4 G4 D4 G4 A4 D4 | B4 A4 B4 C5 B4 A4 G4 F#4 G4"
        ),
        midi(
            "midi_silent_night", "Silent Night (Stille Nacht)", "Noche de Paz (Stille Nacht)",
            "Franz Gruber & Fr. Joseph Mohr • 1818", "Christmas Classic", "Villancico Clásico",
            false, "C Major", 74, MidiInstrument.CELESTIAL_HARP,
            listOf(67, 69, 67, 64, 67, 69, 67, 64, 74, 74, 71, 72, 72, 67),
            listOf(1.5f, 0.5f, 1f, 3f, 1.5f, 0.5f, 1f, 3f, 2f, 1f, 3f, 2f, 1f, 3f),
            "C - G7 - C - F - C - G7 - C",
            "e|--3--5--3--0---3--5--3--0---10--10--7---8--8--3--|",
            "G4 A4 G4 E4 | G4 A4 G4 E4 | D5 D5 B4 | C5 C5 G4"
        ),
        midi(
            "midi_joy_to_world", "Joy to the World (Antioch)", "Al Mundo Paz (Joy to the World)",
            "Isaac Watts & G. F. Handel • 1719", "Christmas Joy Anthem", "Himno de Navidad",
            false, "D Major", 112, MidiInstrument.BELL_CARILLON,
            listOf(74, 73, 71, 69, 67, 66, 64, 62, 69, 71, 71, 73, 73, 74),
            listOf(1.5f, 0.75f, 0.5f, 1.5f, 0.5f, 1f, 1f, 2f, 0.5f, 1.5f, 0.5f, 1.5f, 0.5f, 2f),
            "D - A7 - D - G - A7 - D",
            "e|--10--9--7--5--3--2--0-----5--7--7--9--9--10--|\nB|------------------------3---------------------|",
            "D5 C#5 B4 A4 G4 F#4 E4 D4 | A4 B4 B4 C#5 C#5 D5"
        ),
        midi(
            "midi_amazing_grace", "Amazing Grace (New Britain)", "Sublime Gracia (Amazing Grace)",
            "John Newton • 1779", "Universal Christian Classic", "Himno Cristiano Universal",
            false, "G Major", 84, MidiInstrument.GRAND_PIANO,
            listOf(62, 67, 71, 67, 71, 69, 67, 64, 62, 62, 67, 71, 67, 71, 69, 74),
            listOf(1f, 2f, 0.5f, 0.5f, 2f, 1f, 2f, 1f, 2f, 1f, 2f, 0.5f, 0.5f, 2f, 1f, 3f),
            "G - G7 - C - G - Em - D7 - G",
            "e|-----3--7--3--7--5--3--0--------3--7--3--7--5--10--|\nB|--3-----------------------3--3---------------------|",
            "D4 G4 B4 G4 B4 A4 G4 E4 D4 | D4 G4 B4 G4 B4 A4 D5"
        ),
        midi(
            "midi_all_creatures", "All Creatures of Our God and King (St. Francis)", "Criaturas del Señor (San Francisco)",
            "St. Francis of Assisi (1225) • Lasst uns erfreuen", "Creation & Earth Hymn", "Himno de la Creación",
            false, "D Major", 104, MidiInstrument.PIPE_ORGAN,
            listOf(62, 62, 64, 66, 62, 66, 67, 69, 69, 71, 73, 74, 73, 71, 69, 66, 64, 62),
            listOf(1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 2f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "D - Bm - A - D - G - A7 - D",
            "e|--------0--2-----2--3--5--5--7--9--10--9--7--5--2--0-----|\nB|--3--3--------3---------------------------------------3--|",
            "D4 D4 E4 F#4 D4 F#4 G4 A4 | A4 B4 C#5 D5 C#5 B4 A4 F#4 E4 D4"
        ),
        midi(
            "midi_mighty_fortress", "A Mighty Fortress Is Our God (Ein feste Burg)", "Castillo Fuerte Es Nuestro Dios",
            "Martin Luther • 1529", "Reformation Classic", "Clásico Cristiano Histórico",
            false, "C Major", 98, MidiInstrument.PIPE_ORGAN,
            listOf(72, 72, 72, 67, 69, 71, 72, 71, 69, 67, 72, 71, 69, 67, 69, 65, 64, 62, 60),
            listOf(1f, 1f, 1f, 0.5f, 0.5f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "C - G - Am - F - C - G7 - C",
            "e|--8--8--8--3--5--7--8--7--5--3--8--7--5--3--5--1--0-----|\nB|-----------------------------------------------------3--1|",
            "C5 C5 C5 G4 A4 B4 C5 B4 A4 G4 | C5 B4 A4 G4 A4 F4 E4 D4 C4"
        ),
        midi(
            "midi_crown_him", "Crown Him with Many Crowns (Diademata)", "Corónenle Rey de Reyes",
            "Matthew Bridges & George Elvey • 1868", "Christ the King Anthem", "Himno a Cristo Rey",
            false, "D Major", 104, MidiInstrument.PIPE_ORGAN,
            listOf(62, 62, 66, 66, 71, 71, 69, 67, 66, 64, 62, 69, 71, 73, 74, 73, 71, 69),
            listOf(1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "D - Bm - G - D - A7 - D",
            "e|--------2--2--7--7--5--3--2--0-----5--7--9--10--9--7--5--|\nB|--3--3--------------------------3------------------------|",
            "D4 D4 F#4 F#4 B4 B4 A4 G4 F#4 E4 D4 | A4 B4 C#5 D5 C#5 B4 A4"
        ),
        midi(
            "midi_holy_god_praise", "Holy God, We Praise Thy Name (Grosser Gott)", "Santo Dios, Te Alabamos (Te Deum)",
            "Ignaz Franz • 1774", "Solemn Benediction Classic", "Himno Solemne de Alabanza",
            false, "F Major", 96, MidiInstrument.PIPE_ORGAN,
            listOf(65, 65, 65, 62, 64, 65, 67, 69, 67, 65, 69, 69, 69, 67, 69, 70, 69, 67, 65),
            listOf(1f, 1f, 1f, 1f, 1f, 1f, 1f, 1.5f, 0.5f, 2f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "F - Dm - C7 - F - Bb - C7 - F",
            "e|--1--1--1-----0--1--3--5--3--1--5--5--5--3--5--6--5--3--1--|\nB|-----------3-----------------------------------------------|",
            "F4 F4 F4 D4 E4 F4 G4 A4 G4 F4 | A4 A4 A4 G4 A4 Bb4 A4 G4 F4"
        ),
        midi(
            "midi_immaculate_conception_spain", "Salve a la Virgen (Cantiga de Santa María #100)", "Cantiga de Santa María (Alfonso X, s. XIII)",
            "King Alfonso X El Sabio • c. 1270 Spain", "Medieval Spanish Hidden Gem", "Joya Medieval Española (s. XIII)",
            true, "D Dorian", 108, MidiInstrument.CELESTIAL_HARP,
            listOf(62, 65, 67, 69, 67, 65, 64, 62, 65, 67, 69, 72, 71, 69, 67, 65, 64, 62),
            listOf(1f, 1f, 1f, 1.5f, 0.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - C - F - Gm - Am - Dm",
            "e|-----1--3--5--3--1--0-----1--3--5--8--7--5--3--1--0-----|\nB|--3--------------------3-----------------------------3--|",
            "D4 F4 G4 A4 G4 F4 E4 D4 | F4 G4 A4 C5 B4 A4 G4 F4 E4 D4"
        ),
        midi(
            "midi_byzantine_agios", "Agios O Theos (Byzantine Trisagion Chant)", "Trisagio Bizantino (Santo Dios, Santo Fuerte)",
            "5th c. Eastern Christian Liturgy", "Eastern Orthodox Hidden Gem", "Canto Bizantino Oriental",
            true, "E Phrygian", 78, MidiInstrument.CHOIR_STRINGS,
            listOf(64, 65, 67, 69, 67, 65, 64, 62, 64, 67, 65, 64, 62, 64),
            listOf(1f, 1f, 1.5f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "Em - F - G - Am - F - Em",
            "e|--0--1--3--5--3--1--0-----0--3--1--0-----0--|\nB|-----------------------3--------------3-----|",
            "E4 F4 G4 A4 G4 F4 E4 D4 | E4 G4 F4 E4 D4 E4"
        ),
        midi(
            "midi_o_quam_amabilis", "O Quam Amabilis (St. Alphonsus Liguori)", "Oh Cuán Amable (San Alfonso María de Ligorio)",
            "St. Alphonsus Liguori • 18th c. Naples", "Lesser-Known Saint's Melody", "Melodía de San Alfonso",
            true, "G Major", 86, MidiInstrument.GRAND_PIANO,
            listOf(67, 69, 71, 74, 72, 71, 69, 67, 66, 67, 69, 71, 69, 67),
            listOf(1f, 1f, 1.5f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "G - C - D7 - Em - C - D7 - G",
            "e|--3--5--7--10--8--7--5--3--2--3--5--7--5--3--|",
            "G4 A4 B4 D5 C5 B4 A4 G4 F#4 G4 A4 B4 A4 G4"
        ),
        midi(
            "midi_veni_jesu_cherubini", "Veni Jesu, Amor Mi (Come, Jesus, My Love)", "Veni Jesu, Amor Mi (Cherubini)",
            "Luigi Cherubini • 1800 Sacred Motet", "Lesser-Known Classical Motet", "Motete Clásico de Adoración",
            true, "D Major", 76, MidiInstrument.CHOIR_STRINGS,
            listOf(66, 67, 69, 66, 64, 62, 69, 71, 73, 74, 71, 69, 66, 64, 62),
            listOf(1.5f, 0.5f, 1.5f, 1f, 1f, 2f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "D - A7 - D - G - Em - A7 - D",
            "e|--2--3--5--2--0-----5--7--9--10--7--5--2--0-----|\nB|-----------------3---------------------------3--|",
            "F#4 G4 A4 F#4 E4 D4 | A4 B4 C#5 D5 B4 A4 F#4 E4 D4"
        )
    )

    val extraStandaloneTabs: List<StandaloneTablaturePiece> = listOf(
        StandaloneTablaturePiece(
            "tab_es_junto_a_ti", "Junto a Ti, María (Spanish Marian Classic)", "Junto a Ti, María",
            "Tradicional Mariana Hispana", "D Major", "Capo 0",
            "Arpegio suave 4/4 (P-I-M-A-M-I)", "D - A - Bm - F#m - G - D - Em - A7 - D",
            "e|--2--2--3--5--5--3--2--0-----0--2--3--2--0-----|\nB|--------------------------3-----------------3--|\n   Jun-to a ti, Ma-rí-a, co-mo un ni-ño quie-ro es-tar",
            "F#4 F#4 G4 A4 A4 G4 F#4 E4 D4 E4 F#4 G4 F#4 E4 D4",
            "F#4 F#4 G4 A4 A4 G4 F#4 E4 D4 E4 F#4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_es_santa_maria_camino", "Santa María del Camino", "Santa María del Camino",
            "Juan Antonio Espinosa • 1969", "C Major", "Capo 0",
            "D - D U - U D U (4/4)", "C - F - C - G7 - C",
            "e|--0--3--3--5--3--1--0-----0--3--8--7--5--3--0-----|\nB|-----------------------3-----------------------3--1|\n   Ven con no-so-tros al ca-mi-nar, San-ta Ma-rí-a ven",
            "E4 G4 G4 A4 G4 F4 E4 D4 E4 G4 C5 B4 A4 G4 E4 D4 C4",
            "E4 G4 G4 A4 G4 F4 E4 D4 E4 G4 C5 B4 A4 G4 E4 D4 C4"
        ),
        StandaloneTablaturePiece(
            "tab_es_dios_esta_aqui", "Dios Está Aquí (God Is Here)", "Dios Está Aquí",
            "Alabanza Hispana Universal", "D Major", "Capo 0",
            "Balada lenta 4/4 (D - D U - U D)", "D - A - Bm - G - A7 - D",
            "e|--2--3--5--5--3--2--0-----0--2--3--5--2--0-----|\nB|-----------------------3--------------------3--|\n   Dios es-tá a-quí, tan cier-to co-mo el ai-re...",
            "F#4 G4 A4 A4 G4 F#4 E4 D4 E4 F#4 G4 A4 F#4 E4 D4",
            "F#4 G4 A4 A4 G4 F#4 E4 D4 E4 F#4 G4 A4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_es_entre_tus_manos", "Entre Tus Manos", "Entre Tus Manos",
            "Tradicional Litúrgica Hispana", "D Major", "Capo 0",
            "Vals lento 3/4 (Bajo - Rasgueo - Rasgueo)", "D - Em - A7 - D - Bm - Em - A7 - D",
            "e|--2--2--3--2--0-----0--2--5--3--2--0-----|\nB|-----------------3--------------------3--|\n   En-tre tus ma-nos es-tá mi vi-da, Se-ñor",
            "F#4 F#4 G4 F#4 E4 D4 E4 F#4 A4 G4 F#4 E4 D4",
            "F#4 F#4 G4 F#4 E4 D4 E4 F#4 A4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_es_tan_cerca_de_mi", "Tan Cerca de Mí", "Tan Cerca de Mí",
            "Tradicional Eucarístico Hispano", "D Major", "Capo 0",
            "Balada acústica 4/4", "D - A7 - Bm - G - Em - A7 - D",
            "e|-----2--5--5--7--5--3--2--0--2--3--2--0-----|\nB|--3--------------------------------------3--|\n   Tan cer-ca de mí, que has-ta lo pue-do to-car",
            "D4 F#4 A4 A4 B4 A4 G4 F#4 E4 F#4 G4 F#4 E4 D4",
            "D4 F#4 A4 A4 B4 A4 G4 F#4 E4 F#4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_es_alma_misionera", "Alma Misionera", "Alma Misionera",
            "Tradicional Misionera Hispana", "G Major", "Capo 0",
            "D - D U - U D U (4/4)", "G - D - Em - C - G - D - G",
            "e|--3--7--10--10--8--7--5--3--5--7--8--7--5--3--|\n   Se-ñor to-ma mi vi-da nue-va, llé-va-me...",
            "G4 B4 D5 D5 C5 B4 A4 G4 A4 B4 C5 B4 A4 G4",
            "G4 B4 D5 D5 C5 B4 A4 G4 A4 B4 C5 B4 A4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_es_vaso_nuevo", "Vaso Nuevo (Gracias Quiero Darte por Amarme)", "Vaso Nuevo",
            "Tradicional Cristiana en Español", "D Major", "Capo 0",
            "Arpegio devocional 4/4", "D - Bm - Em - A7 - D",
            "e|--2--2--3--5--3--2--0-----0--2--3--2--0-----|\nB|-----------------------3-----------------3--|\n   Gra-cias quie-ro dar-te por a-mar-me, Se-ñor",
            "F#4 F#4 G4 A4 G4 F#4 E4 D4 E4 F#4 G4 F#4 E4 D4",
            "F#4 F#4 G4 A4 G4 F#4 E4 D4 E4 F#4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_es_alabare", "Alabaré a Mi Señor", "Alabaré, Alabaré a Mi Señor",
            "Alonso & Pagán • Alabanza Hispana", "E Major", "Capo 2 (Play in D)",
            "Alegre 4/4 (D - U - D - U)", "E - B7 - E - A - B7 - E",
            "e|--0--0--4--4--2--0--2--4--2--0--|\n   A-la-ba-ré, a-la-ba-ré a mi Se-ñor!",
            "E4 E4 G#4 G#4 F#4 E4 F#4 G#4 F#4 E4",
            "E4 E4 G#4 G#4 F#4 E4 F#4 G#4 F#4 E4"
        ),
        StandaloneTablaturePiece(
            "tab_es_demos_gracias", "Demos Gracias al Señor", "Demos Gracias al Señor",
            "P. Cesáreo Gabaráin", "C Major", "Capo 0",
            "Ritmo alegre 2/4", "C - F - C - G7 - C",
            "e|--0--3--3--5--3--1--0--3--1--0-----|\nB|--------------------------------3--1|\n   De-mos gra-cias al Se-ñor, de-mos gra-cias!",
            "E4 G4 G4 A4 G4 F4 E4 G4 F4 E4 D4 C4",
            "E4 G4 G4 A4 G4 F4 E4 G4 F4 E4 D4 C4"
        ),
        StandaloneTablaturePiece(
            "tab_es_maria_mirame", "María, Mírame", "María, Mírame",
            "Devoción Mariana Hispana", "C Major", "Capo 0",
            "Arpegio contemplativo 4/4", "C - G - Am - Em - F - C - Dm - G7 - C",
            "e|--0--1--3--5--3--1--0-----0--1--3--1--0-----|\nB|-----------------------3-----------------3--1|\n   Ma-rí-a mí-ra-me, de la ma-no llé-va-me",
            "E4 F4 G4 A4 G4 F4 E4 D4 E4 F4 G4 F4 E4 D4 C4",
            "E4 F4 G4 A4 G4 F4 E4 D4 E4 F4 G4 F4 E4 D4 C4"
        ),
        StandaloneTablaturePiece(
            "tab_es_cristo_te_necesita", "Cristo Te Necesita Para Amar", "Cristo Te Necesita Para Amar",
            "P. Cesáreo Gabaráin", "D Major", "Capo 0",
            "Ritmo folk 4/4", "D - Bm - G - A7 - D",
            "e|--2--2--5--5--3--2--0--2--3--2--0-----|\nB|-----------------------------------3--|\n   Cris-to te ne-ce-si-ta pa-ra a-mar!",
            "F#4 F#4 A4 A4 G4 F#4 E4 F#4 G4 F#4 E4 D4",
            "F#4 F#4 A4 A4 G4 F#4 E4 F#4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_es_resucito", "Resucitó, Aleluya", "Resucitó, Aleluya",
            "Canto Pascual Hispano", "E Minor", "Capo 0",
            "Rasgueo enérgico español 4/4", "Em - D - C - B7 - Em",
            "e|--0--3--7--7--10--8--7--5--3--5--7--3--2--0--|\n   ¡Re-su-ci-tó, re-su-ci-tó, a-le-lu-ya!",
            "E4 G4 B4 B4 D5 C5 B4 A4 G4 A4 B4 G4 F#4 E4",
            "E4 G4 B4 B4 D5 C5 B4 A4 G4 A4 B4 G4 F#4 E4"
        ),
        StandaloneTablaturePiece(
            "tab_es_cantemos_amor", "Cantemos al Amor de los Amores", "Cantemos al Amor de los Amores",
            "Ignacio Busca de Sagastizábal • 1911", "F Major", "Capo 3 (Play in D)",
            "Marcha solemne 4/4", "F - C7 - F - Bb - F - C7 - F",
            "e|--1--5--8--8--10--8--6--5--3--5--6--8--5--3--1--|\n   Can-te-mos al A-mor de los a-mo-res!",
            "F4 A4 C5 C5 D5 C5 Bb4 A4 G4 A4 Bb4 C5 A4 G4 F4",
            "F4 A4 C5 C5 D5 C5 Bb4 A4 G4 A4 Bb4 C5 A4 G4 F4"
        ),
        StandaloneTablaturePiece(
            "tab_es_oh_maria_madre", "Oh María, Madre Mía", "Oh María, Madre Mía",
            "Tradicional Mariana Española", "C Major", "Capo 0",
            "Vals solemne 3/4", "C - G7 - C - F - C - G7 - C",
            "e|--3--8--7--5--3--1--0--3--5--3--1--0--------|\nB|--------------------------------------3--1--|\n   Oh Ma-rí-a, Ma-dre mí-a, con-sue-lo del mor-tal",
            "G4 C5 B4 A4 G4 F4 E4 G4 A4 G4 F4 E4 D4 C4",
            "G4 C5 B4 A4 G4 F4 E4 G4 A4 G4 F4 E4 D4 C4"
        ),
        StandaloneTablaturePiece(
            "tab_es_caminare_presencia", "Caminaré en Presencia del Señor", "Caminaré en Presencia del Señor",
            "Juan Antonio Espinosa • Salmo 116", "E Minor", "Capo 0",
            "Moderado 4/4", "Em - Am - B7 - Em - G - D - Em",
            "e|--0--2--3--5--3--2--0--3--5--7--5--3--2--0--|\n   Ca-mi-na-ré en pre-sen-cia del Se-ñor",
            "E4 F#4 G4 A4 G4 F#4 E4 G4 A4 B4 A4 G4 F#4 E4",
            "E4 F#4 G4 A4 G4 F#4 E4 G4 A4 B4 A4 G4 F#4 E4"
        ),
        StandaloneTablaturePiece(
            "tab_es_ven_senor_no_tardes", "Ven, Ven, Señor, No Tardes", "Ven, Ven, Señor, No Tardes",
            "P. Cesáreo Gabaráin • Adviento", "G Major", "Capo 0",
            "4/4 Firme (D - D U - D U)", "G - C - D7 - G - Em - Am - D7 - G",
            "e|--3--3--7--5--3--2--3--5--3--0-----3--|\nB|--------------------------------3-----|\n   Ven, ven, Se-ñor, no tar-des, ven pron-to",
            "G4 G4 B4 A4 G4 F#4 G4 A4 G4 E4 D4 G4",
            "G4 G4 B4 A4 G4 F#4 G4 A4 G4 E4 D4 G4"
        ),
        // === ADDITIONAL UNIVERSAL CHRISTIAN, CATHOLIC & CLASSICAL GUITAR/PIANO TABS ===
        StandaloneTablaturePiece(
            "tab_amazing_grace", "Amazing Grace (Fingerstyle & Chords)", "Sublime Gracia (Acordes y Tablatura)",
            "John Newton • 1779", "G Major", "Capo 0",
            "3/4 Flowing Waltz (Bass - Down - Up)", "G - G7 - C - G - Em - D7 - G",
            "e|-----3--7--3--7--5--3--0--------3--7--3--7--5--10--|\nB|--3-----------------------3--3---------------------|\n   A-ma-zing grace, how sweet the sound!",
            "D4 G4 B4 G4 B4 A4 G4 E4 D4 D4 G4 B4 G4 B4 A4 D5",
            "D4 G4 B4 G4 B4 A4 G4 E4 D4 D4 G4 B4 G4 B4 A4 D5"
        ),
        StandaloneTablaturePiece(
            "tab_silent_night", "Silent Night (Classical Acoustic)", "Noche de Paz (Guitarra Acústica)",
            "Franz Gruber • 1818", "C Major", "Capo 0",
            "6/8 Gentle Arpeggio", "C - G7 - C - F - C - G7 - C",
            "e|--3--5--3--0---3--5--3--0---10--10--7---8--8--3--|\n   Si-lent night, ho-ly night, all is calm!",
            "G4 A4 G4 E4 G4 A4 G4 E4 D5 D5 B4 C5 C5 G4",
            "G4 A4 G4 E4 G4 A4 G4 E4 D5 D5 B4 C5 C5 G4"
        ),
        StandaloneTablaturePiece(
            "tab_adeste_fideles", "O Come, All Ye Faithful (Adeste Fideles)", "Venid Fieles Todos (Adeste Fideles)",
            "John Francis Wade • 1743", "G Major", "Capo 0",
            "4/4 Joyful March", "G - D - G - C - G - D7 - G",
            "e|--3--3-----3--5-----7--5--7--8--7--5--3--2--3--|\nB|--------3--------3-----------------------------|\n   O come all ye faith-ful, joy-ful and tri-um-phant!",
            "G4 G4 D4 G4 A4 D4 B4 A4 B4 C5 B4 A4 G4 F#4 G4",
            "G4 G4 D4 G4 A4 D4 B4 A4 B4 C5 B4 A4 G4 F#4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_all_creatures_god", "All Creatures of Our God and King", "Criaturas del Señor (San Francisco)",
            "St. Francis of Assisi • 1225", "D Major", "Capo 0",
            "3/2 Joyful Acoustic Strum", "D - Bm - A - D - G - A7 - D",
            "e|--------0--2-----2--3--5--5--7--9--10--9--7--5--2--0-----|\nB|--3--3--------3---------------------------------------3--|\n   All crea-tures of our God and King, Al-le-lu-ia!",
            "D4 D4 E4 F#4 D4 F#4 G4 A4 A4 B4 C#5 D5 C#5 B4 A4 F#4 E4 D4",
            "D4 D4 E4 F#4 D4 F#4 G4 A4 A4 B4 C#5 D5 C#5 B4 A4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_immaculate_mary", "Immaculate Mary (Lourdes Ave Hymn)", "El Trece de Mayo (Himno de Lourdes)",
            "1873 Marian Pilgrimage", "G Major", "Capo 0",
            "3/4 Pilgrimage Waltz", "G - D7 - G - C - G - D7 - G",
            "e|-----3--3--7--3--5--5--7--8--7--5--3--10--7--5--3--|\nB|--3------------------------------------------------|\n   Im-ma-cu-late Ma-ry, A-ve, A-ve, A-ve Ma-ri-a!",
            "D4 G4 G4 B4 G4 A4 A4 B4 C5 B4 A4 G4 D5 B4 A4 G4",
            "D4 G4 G4 B4 G4 A4 A4 B4 C5 B4 A4 G4 D5 B4 A4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_be_not_afraid", "Be Not Afraid (Isaiah 43 Devotional Acoustic)", "No Temas (Meditación de Isaías 43)",
            "Scriptural Trust Acoustic Setting", "G Major", "Capo 0",
            "Fingerpicking 4/4 (P-I-M-A)", "G - D/F# - Em - C - Am7 - D7 - G",
            "e|--3--5--7--7--5--3--2--3--5--3--0-----3--|\nB|-----------------------------------3-----|\n   Be not a-fraid, I go be-fore you al-ways",
            "G4 A4 B4 B4 A4 G4 F#4 G4 A4 G4 E4 D4 G4",
            "G4 A4 B4 B4 A4 G4 F#4 G4 A4 G4 E4 D4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_great_is_thy_faithfulness", "Great Is Thy Faithfulness", "Oh Tu Fidelidad (Lamentaciones 3, 23)",
            "Thomas Chisholm & William Runyan • 1923", "D Major", "Capo 0",
            "3/4 Warm Acoustic Waltz", "D - G - A7 - D - Bm - E7 - A7 - D",
            "e|--2--2--2--2--0-----2--3--5--3--2--0-----|\nB|-----------------3--------------------3--|\n   Great is Thy faith-ful-ness, O God my Fa-ther!",
            "F#4 F#4 F#4 F#4 E4 D4 F#4 G4 A4 G4 F#4 E4 D4",
            "F#4 F#4 F#4 F#4 E4 D4 F#4 G4 A4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_nearer_my_god", "Nearer, My God, to Thee (Bethany)", "Cerca de Ti, Señor",
            "Lowell Mason • 1856", "G Major", "Capo 0",
            "4/4 Slow Reverent Pluck", "G - C - G - D7 - G",
            "e|--7--5--3--3--0--0-----3--5--7--5--3--|\nB|--------------------3-----------------|\n   Nea-rer my God to Thee, nea-rer to Thee",
            "B4 A4 G4 G4 E4 E4 D4 G4 A4 B4 A4 G4",
            "B4 A4 G4 G4 E4 E4 D4 G4 A4 B4 A4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_rock_of_ages", "Rock of Ages, Cleft for Me (Toplady)", "Roca de la Eternidad",
            "Augustus Toplady & Thomas Hastings • 1830", "G Major", "Capo 0",
            "3/4 Steady Strum", "G - C - G - D7 - G",
            "e|--3--5--3--0--3--8--7--5--3--2--3--|\n   Rock of A-ges, cleft for me, let me hide!",
            "G4 A4 G4 E4 G4 C5 B4 A4 G4 F#4 G4",
            "G4 A4 G4 E4 G4 C5 B4 A4 G4 F#4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_joyful_joyful", "Joyful, Joyful, We Adore Thee (Ode to Joy)", "Jubilosos Te Adoramos (Beethoven)",
            "Henry van Dyke & L. van Beethoven • 1824", "G Major", "Capo 0",
            "4/4 Uplifting Strum", "G - D7 - G - C - G - D7 - G",
            "e|--7--7--8--10--10--8--7--5--3--3--5--7--7--5--5--|\n   Joy-ful, joy-ful we a-dore Thee, God of glo-ry!",
            "B4 B4 C5 D5 D5 C5 B4 A4 G4 G4 A4 B4 B4 A4 A4",
            "B4 B4 C5 D5 D5 C5 B4 A4 G4 G4 A4 B4 B4 A4 A4"
        ),
        StandaloneTablaturePiece(
            "tab_holy_god_praise", "Holy God, We Praise Thy Name", "Santo Dios, Te Alabamos",
            "Ignaz Franz • 1774", "F Major", "Capo 3 (Play in D)",
            "3/4 Majestic Down-Strums", "F - Dm - C7 - F - Bb - C7 - F",
            "e|--1--1--1-----0--1--3--5--3--1--|\nB|-----------3--------------------|\n   Ho-ly God, we praise Thy Name!",
            "F4 F4 F4 D4 E4 F4 G4 A4 G4 F4",
            "F4 F4 F4 D4 E4 F4 G4 A4 G4 F4"
        ),
        StandaloneTablaturePiece(
            "tab_mighty_fortress", "A Mighty Fortress Is Our God", "Castillo Fuerte Es Nuestro Dios",
            "Martin Luther • 1529", "C Major", "Capo 0",
            "4/4 Bold Quarter Strums", "C - G - Am - F - C - G7 - C",
            "e|--8--8--8--3--5--7--8--7--5--3--|\n   A migh-ty for-tress is our God!",
            "C5 C5 C5 G4 A4 B4 C5 B4 A4 G4",
            "C5 C5 C5 G4 A4 B4 C5 B4 A4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_crown_him", "Crown Him with Many Crowns", "Corónenle Rey de Reyes",
            "George Elvey • 1868", "D Major", "Capo 0",
            "4/4 Triumphant Strum", "D - Bm - G - D - A7 - D",
            "e|--------2--2--7--7--5--3--2--0-----|\nB|--3--3--------------------------3--|\n   Crown Him with ma-ny crowns, Lamb up-on His throne",
            "D4 D4 F#4 F#4 B4 B4 A4 G4 F#4 E4 D4",
            "D4 D4 F#4 F#4 B4 B4 A4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_ave_maria_schubert", "Ave Maria (Schubert Fingerstyle Tab)", "Ave María (Schubert en Guitarra)",
            "Franz Schubert • 1825", "C Major", "Capo 0",
            "6/8 Classical Arpeggio", "C - Am - Dm7 - G7 - C - F - G7 - C",
            "e|--3--3--5--3--8--7--5--3--5--3--1--0-----|\nB|--------------------------------------3--|\n   A-ve Ma-ri-a, gra-ti-a ple-na!",
            "G4 G4 A4 G4 C5 B4 A4 G4 A4 G4 F4 E4 D4 C4",
            "G4 G4 A4 G4 C5 B4 A4 G4 A4 G4 F4 E4 D4 C4"
        )
    )
}

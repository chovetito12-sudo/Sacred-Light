package com.example.data.offline

import com.example.media.MidiInstrument
import com.example.media.MidiNoteEvent

data class SacredMidiPiece(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val composerEra: String,
    val categoryEn: String,
    val categoryEs: String,
    val isLesserKnown: Boolean,
    val keySignature: String,
    val bpm: Int,
    val defaultInstrument: MidiInstrument,
    val midiNotes: IntArray,
    val noteBeats: FloatArray,
    val chordsLine: String,
    val guitarTab: String,
    val pianoNotes: String
) {
    fun toMidiEvents(): List<MidiNoteEvent> {
        return midiNotes.indices.map { i ->
            val n = midiNotes[i]
            val b = noteBeats.getOrElse(i) { 1f }
            val harm = if (n > 56) n - 12 else 0
            MidiNoteEvent(midiNote = n, beats = b, harmonyNote = harm)
        }
    }
}

data class StandaloneTablaturePiece(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val artistOrTradition: String,
    val keySignature: String,
    val capo: String,
    val strummingPattern: String,
    val chordsProgression: String,
    val guitarTab: String,
    val pianoNotes: String,
    val playableNoteString: String
)

data class HymnTablatureSheet(
    val chords: String,
    val guitarTab: String,
    val pianoNotes: String
)

/**
 * 100% Offline Sacred MIDI Library (30 Known & Lesser-Known Catholic/Christian Chants, Hymns & Motets)
 * + Universal Tablature Library (16 additional songs not in the main hymn catalog)
 * + Automatic Tablature generator for every hymn in OfflineSacredMusicLibraryData
 * + Semitone Chord Transposer for the Custom Tablature Studio!
 */
object OfflineMidiAndTablatureData {

    private fun piece(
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

    val sacredMidiLibrary: List<SacredMidiPiece> = listOf(
        piece(
            "midi_pange_lingua", "Pange Lingua Gloriosi (Tantum Ergo)", "Pange Lingua / Tantum Ergo",
            "St. Thomas Aquinas • 13th c. Phrygian Mode III", "Eucharistic Gregorian Chant", "Canto Gregoriano Eucarístico",
            false, "E Phrygian", 86, MidiInstrument.PIPE_ORGAN,
            listOf(64, 64, 65, 67, 67, 65, 64, 62, 64, 67, 69, 69, 67, 69, 71, 72, 71, 69, 67, 64),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "Em - F - G - Am - Em - Dm - Em",
            "e|--0--0--1--3--3--1--0-----0--3--5--5--3--5--7--8--7--5--3--0--|\nB|-----------------------3--------------------------------------|",
            "E4 E4 F4 G4 G4 F4 E4 D4 E4 G4 A4 A4 G4 A4 B4 C5 B4 A4 G4 E4"
        ),
        piece(
            "midi_salve_regina", "Salve Regina (Solemn Gregorian Tone)", "Salve Regina (Tono Gregoriano)",
            "Hermann of Reichenau • 11th c. Mode I", "Marian Antiphon", "Antífona Mariana",
            false, "D Dorian", 80, MidiInstrument.CHOIR_STRINGS,
            listOf(62, 69, 67, 69, 65, 64, 62, 65, 67, 69, 67, 65, 64, 62, 60, 62),
            listOf(1.5f, 1f, 1f, 1.5f, 1f, 1f, 2f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 2f),
            "Dm - C - F - Gm - Dm - C - Dm",
            "e|-----5--3--5--1--0--------1--3--5--3--1--0-----------|\nB|--3-----------------3-----------------------3--1--3--|",
            "D4 A4 G4 A4 F4 E4 D4 | F4 G4 A4 G4 F4 E4 D4 C4 D4"
        ),
        piece(
            "midi_veni_creator", "Veni Creator Spiritus", "Ven Espíritu Creador",
            "Rabanus Maurus • 9th c. Mode VIII", "Pentecost Chant", "Canto de Pentecostés",
            false, "G Mixolydian", 90, MidiInstrument.PIPE_ORGAN,
            listOf(67, 69, 67, 65, 67, 69, 67, 72, 74, 72, 71, 69, 72, 71, 69, 67),
            listOf(1f, 1f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "G - F - C - Dm - G",
            "e|--3--5--3--1--3--5--3--8--10--8--7--5--8--7--5--3--|",
            "G4 A4 G4 F4 G4 A4 G4 C5 D5 C5 B4 A4 C5 B4 A4 G4"
        ),
        piece(
            "midi_adoro_te", "Adoro Te Devote (Hidden God)", "Adoro Te Devote",
            "St. Thomas Aquinas • 13th c. Mode V", "Eucharistic Chant", "Canto Eucarístico",
            false, "C Major", 84, MidiInstrument.CELESTIAL_HARP,
            listOf(60, 64, 67, 67, 67, 69, 67, 65, 64, 62, 60, 64, 67, 72, 71, 69, 67, 64, 62, 60),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "C - F - C - G - Am - F - G - C",
            "e|-----0--3--3--3--5--3--1--0--------0--3--8--7--5--3--0-----|\nB|--1--------------------------3--1-----------------------3--1|",
            "C4 E4 G4 G4 G4 A4 G4 F4 E4 D4 C4 | E4 G4 C5 B4 A4 G4 E4 D4 C4"
        ),
        piece(
            "midi_ave_verum", "Ave Verum Corpus (Mozart K. 618)", "Ave Verum Corpus (Mozart)",
            "W. A. Mozart • 1791", "Sacred Polyphony", "Polifonía Sagrada",
            false, "D Major", 76, MidiInstrument.CHOIR_STRINGS,
            listOf(69, 69, 71, 69, 66, 66, 67, 69, 67, 66, 64, 64, 66, 67, 69, 67, 66, 64, 62),
            listOf(2f, 1f, 1f, 2f, 1f, 1f, 2f, 1f, 1f, 2f, 2f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "D - A7 - D - G - Em - A7 - D",
            "e|--5--5--7--5--2--2--3--5--3--2--0--0--2--3--5--3--2--0-----|\nB|--------------------------------------------------------3--|",
            "A4 A4 B4 A4 F#4 F#4 G4 A4 G4 F#4 E4 | E4 F#4 G4 A4 G4 F#4 E4 D4"
        ),
        piece(
            "midi_ubi_caritas", "Ubi Caritas et Amor", "Ubi Caritas (Donde Hay Caridad)",
            "Gregorian Antiphon • Holy Thursday Mode VI", "Charity & Love Chant", "Canto de Caridad",
            false, "F Major", 82, MidiInstrument.CHOIR_STRINGS,
            listOf(65, 67, 69, 69, 67, 69, 70, 69, 67, 65, 67, 69, 67, 65, 62, 65),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "F - C - Dm - Bb - C - F",
            "e|--1--3--5--5--3--5--6--5--3--1--3--5--3--1-----1--|\nB|--------------------------------------------3-----|",
            "F4 G4 A4 A4 G4 A4 Bb4 A4 G4 F4 | G4 A4 G4 F4 D4 F4"
        ),
        piece(
            "midi_panis_angelicus", "Panis Angelicus (Bread of Angels)", "Panis Angelicus (César Franck)",
            "César Franck • 1872", "Eucharistic Masterwork", "Obra Maestra Eucarística",
            false, "G Major", 78, MidiInstrument.CELESTIAL_HARP,
            listOf(71, 71, 72, 74, 71, 69, 67, 69, 71, 74, 72, 71, 69, 67, 66, 67),
            listOf(1.5f, 0.5f, 1f, 2f, 1f, 1f, 2f, 1f, 1f, 2f, 1f, 1f, 1.5f, 0.5f, 1f, 2f),
            "G - C - D7 - Em - C - D7 - G",
            "e|--7--7--8--10--7--5--3--5--7--10--8--7--5--3--2--3--|",
            "B4 B4 C5 D5 B4 A4 G4 | A4 B4 D5 C5 B4 A4 G4 F#4 G4"
        ),
        piece(
            "midi_ave_maria_schubert", "Ave Maria (Ellens dritter Gesang)", "Ave María (Franz Schubert)",
            "Franz Schubert • 1825", "Marian Classical Aria", "Aria Mariana Clásica",
            false, "C Major", 72, MidiInstrument.CELESTIAL_HARP,
            listOf(67, 67, 69, 67, 72, 71, 69, 67, 69, 67, 65, 64, 62, 64, 65, 67, 64, 60),
            listOf(2f, 1f, 0.5f, 0.5f, 2f, 1f, 1f, 1.5f, 0.5f, 1f, 1f, 1.5f, 0.5f, 1f, 1f, 1.5f, 1f, 2f),
            "C - Am - Dm7 - G7 - C - F - G7 - C",
            "e|--3--3--5--3--8--7--5--3--5--3--1--0-----0--1--3--0-----|\nB|--------------------------------------3--------------1--|",
            "G4 G4 A4 G4 C5 B4 A4 G4 | A4 G4 F4 E4 D4 E4 F4 G4 E4 C4"
        ),
        piece(
            "midi_ave_maris_stella", "Ave Maris Stella (Hail Star of the Sea)", "Ave Maris Stella (Estrella del Mar)",
            "9th c. Gregorian Vespers • Mode I", "Marian Vespers Chant", "Himno Mariano de Vísperas",
            false, "D Dorian", 92, MidiInstrument.PIPE_ORGAN,
            listOf(62, 69, 71, 67, 69, 71, 72, 71, 69, 67, 69, 65, 64, 62, 65, 64, 62),
            listOf(1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - G - Am - C - F - C - Dm",
            "e|-----5--7--3--5--7--8--7--5--3--5--1--0-----1--0-----|\nB|--3--------------------------------------3--------3--|",
            "D4 A4 B4 G4 A4 B4 C5 B4 A4 G4 A4 F4 E4 D4 F4 E4 D4"
        ),
        piece(
            "midi_alma_redemptoris", "Alma Redemptoris Mater", "Alma Redemptoris Mater",
            "Hermann of Reichenau • Advent/Christmas Antiphon", "Lesser-Known Marian Antiphon", "Antífona Mariana Clásica",
            true, "C Major", 80, MidiInstrument.CHOIR_STRINGS,
            listOf(60, 64, 67, 69, 67, 64, 65, 67, 69, 72, 71, 69, 67, 65, 64, 62, 60),
            listOf(1.5f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "C - Em - F - C - Am - F - G - C",
            "e|-----0--3--5--3--0--1--3--5--8--7--5--3--1--0-----|\nB|--1--------------------------------------------3--1|",
            "C4 E4 G4 A4 G4 E4 F4 G4 A4 C5 B4 A4 G4 F4 E4 D4 C4"
        ),
        piece(
            "midi_regina_caeli", "Regina Caeli Laetare (Easter Marian Antiphon)", "Regina Caeli (Alegría Pascual)",
            "12th c. Eastertone • Mode VI", "Easter Chant", "Antífona Pascual",
            false, "F Major", 96, MidiInstrument.BELL_CARILLON,
            listOf(65, 67, 65, 67, 69, 70, 69, 67, 65, 69, 72, 70, 69, 67, 69, 67, 65),
            listOf(1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "F - C - Dm - Bb - C7 - F",
            "e|--1--3--1--3--5--6--5--3--1--5--8--6--5--3--5--3--1--|",
            "F4 G4 F4 G4 A4 Bb4 A4 G4 F4 | A4 C5 Bb4 A4 G4 A4 G4 F4"
        ),
        piece(
            "midi_sub_tuum", "Sub Tuum Praesidium (Oldest Marian Prayer, AD 250)", "Bajo Tu Amparo (Sub Tuum Praesidium)",
            "Alexandrian Papyrus • c. 250 AD", "Ancient Hidden Gem", "Joya Antigua (Siglo III)",
            true, "D Minor", 78, MidiInstrument.CHOIR_STRINGS,
            listOf(62, 65, 67, 69, 67, 65, 64, 62, 65, 67, 65, 64, 62, 60, 62),
            listOf(1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - Gm - C - F - Am - Dm",
            "e|-----1--3--5--3--1--0-----1--3--1--0-----------|\nB|--3--------------------3--------------3--1--3--|",
            "D4 F4 G4 A4 G4 F4 E4 D4 | F4 G4 F4 E4 D4 C4 D4"
        ),
        piece(
            "midi_rorate_caeli", "Rorate Caeli Desuper (Drop Down Dew, O Heavens)", "Rorate Caeli (Cielos, Lloved al Justo)",
            "Ancient Advent Prose • Mode I", "Lesser-Known Advent Chant", "Canto de Adviento Poco Conocido",
            true, "D Dorian", 82, MidiInstrument.PIPE_ORGAN,
            listOf(62, 65, 69, 69, 67, 69, 72, 71, 69, 67, 65, 67, 64, 62),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - F - C - Gm - Am - Dm",
            "e|-----1--5--5--3--5--8--7--5--3--1--3--0-----|\nB|--3--------------------------------------3--|",
            "D4 F4 A4 A4 G4 A4 C5 B4 A4 G4 F4 G4 E4 D4"
        ),
        piece(
            "midi_attende_domine", "Attende Domine (Have Mercy, O Lord)", "Attende Domine (Escúchanos, Señor)",
            "10th c. Mozarabic Lenten Chant • Mode V", "Lesser-Known Lenten Chant", "Canto Mozárabe de Cuaresma",
            true, "F Major", 76, MidiInstrument.CHOIR_STRINGS,
            listOf(65, 69, 72, 72, 74, 72, 70, 69, 67, 69, 70, 69, 67, 65),
            listOf(1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "F - Bb - C - Dm - Bb - C - F",
            "e|--1--5--8--8--10--8--6--5--3--5--6--5--3--1--|",
            "F4 A4 C5 C5 D5 C5 Bb4 A4 G4 A4 Bb4 A4 G4 F4"
        ),
        piece(
            "midi_parce_domine", "Parce Domine (Spare Your People, Lord)", "Parce Domine (Perdona, Señor)",
            "Joel 2:17 • Traditional Lenten Antiphon", "Lesser-Known Lenten Gem", "Joya de Cuaresma",
            true, "D Dorian", 80, MidiInstrument.PIPE_ORGAN,
            listOf(62, 65, 64, 62, 67, 69, 67, 65, 64, 65, 67, 64, 62),
            listOf(1.5f, 1f, 1f, 1.5f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - C - Gm - Am - Dm",
            "e|-----1--0-----3--5--3--1--0--1--3--0-----|\nB|--3--------3--------------------------3--|",
            "D4 F4 E4 D4 G4 A4 G4 F4 E4 F4 G4 E4 D4"
        ),
        piece(
            "midi_stabat_mater", "Stabat Mater Dolorosa", "Stabat Mater (Estaba la Madre)",
            "Jacopone da Todi • 13th c. Sequence", "Lenten Marian Sequence", "Secuencia Mariana Clásica",
            false, "D Minor", 76, MidiInstrument.CHOIR_STRINGS,
            listOf(62, 64, 65, 64, 62, 67, 65, 64, 62, 60, 62, 65, 64, 62),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - Am - Gm - A7 - Dm",
            "e|-----0--1--0-----3--1--0--------1--0-----|\nB|--3-----------3-----------3--1--3-----3--|",
            "D4 E4 F4 E4 D4 G4 F4 E4 D4 C4 D4 F4 E4 D4"
        ),
        piece(
            "midi_victimae_paschali", "Victimae Paschali Laudes (Easter Sequence)", "Victimae Paschali Laudes",
            "Wipo of Burgundy • 11th c. Mode I", "Easter Sequence", "Secuencia de Pascua",
            true, "D Dorian", 98, MidiInstrument.BELL_CARILLON,
            listOf(62, 60, 62, 65, 67, 65, 64, 62, 69, 67, 65, 67, 69, 65, 64, 62),
            listOf(1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "Dm - C - F - G - Am - Dm",
            "e|-----------1--3--1--0-----5--3--1--3--5--1--0-----|\nB|--3--1--3--------------3-----------------------3--|",
            "D4 C4 D4 F4 G4 F4 E4 D4 | A4 G4 F4 G4 A4 F4 E4 D4"
        ),
        piece(
            "midi_o_filii", "O Filii et Filiae (Ye Sons and Daughters)", "O Filii et Filiae (Aleluya Pascual)",
            "Jean Tisserand • 1494 French Easter Carol", "Lesser-Known Easter Gem", "Canto Pascual Francés (1494)",
            true, "A Minor", 108, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(69, 72, 74, 76, 72, 74, 71, 69, 69, 72, 74, 76, 72, 74, 71, 69),
            listOf(1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 2f),
            "Am - C - G - Em - Am - Dm - E7 - Am",
            "e|--5--8--10--12--8--10--7--5--|--5--8--10--12--8--10--7--5--|",
            "A4 C5 D5 E5 C5 D5 B4 A4 | A4 C5 D5 E5 C5 D5 B4 A4"
        ),
        piece(
            "midi_o_sanctissima", "O Sanctissima (Sicilian Mariners Marian Hymn)", "O Sanctissima (Himno Siciliano a María)",
            "18th c. Sicilian Traditional", "Lesser-Known Marian Hymn", "Himno Mariano Tradicional",
            true, "D Major", 88, MidiInstrument.CELESTIAL_HARP,
            listOf(69, 71, 69, 67, 66, 67, 69, 69, 71, 69, 67, 66, 64, 62, 66, 69, 67, 66, 64, 62),
            listOf(1.5f, 0.5f, 1f, 1f, 1f, 1f, 2f, 1.5f, 0.5f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 2f),
            "D - G - D - A7 - D",
            "e|--5--7--5--3--2--3--5---5--7--5--3--2--0-----2--5--3--2--0-----|\nB|------------------------------------------3-----------------3--|",
            "A4 B4 A4 G4 F#4 G4 A4 | A4 B4 A4 G4 F#4 E4 D4 | F#4 A4 G4 F#4 E4 D4"
        ),
        piece(
            "midi_conditor_alme", "Conditor Alme Siderum (Creator of the Stars of Night)", "Creador de las Estrellas (Conditor Alme)",
            "7th c. Advent Office Hymn • Mode IV", "Lesser-Known Ancient Hymn", "Himno de Adviento del Siglo VII",
            true, "E Minor", 86, MidiInstrument.PIPE_ORGAN,
            listOf(64, 67, 69, 67, 69, 71, 69, 67, 64, 67, 65, 64, 62, 64),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Em - G - Am - Bm - Em - D - Em",
            "e|--0--3--5--3--5--7--5--3--0--3--1--0-----0--|\nB|--------------------------------------3-----|",
            "E4 G4 A4 G4 A4 B4 A4 G4 E4 G4 F4 E4 D4 E4"
        ),
        piece(
            "midi_anima_christi", "Anima Christi (Soul of Christ)", "Alma de Cristo (Anima Christi)",
            "14th c. Prayer • Traditional Sacred Melody", "Eucharistic Devotion", "Devoción Eucarística",
            false, "G Major", 82, MidiInstrument.GRAND_PIANO,
            listOf(67, 71, 74, 71, 72, 71, 69, 67, 69, 71, 72, 71, 69, 67, 66, 67),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 2f),
            "G - Em - C - D7 - G",
            "e|--3--7--10--7--8--7--5--3--5--7--8--7--5--3--2--3--|",
            "G4 B4 D5 B4 C5 B4 A4 G4 | A4 B4 C5 B4 A4 G4 F#4 G4"
        ),
        piece(
            "midi_be_thou_my_vision", "Be Thou My Vision (Slane — Irish Saint's Hymn)", "Sé Mi Visión (Himno Irlandés Antiguo)",
            "6th c. St. Dallán Forgaill • Traditional Slane", "Celtic Christian Classic", "Himno Celta Clásico",
            false, "D Major", 92, MidiInstrument.CELESTIAL_HARP,
            listOf(62, 62, 64, 62, 59, 57, 57, 59, 62, 62, 64, 66, 69, 69, 71, 69, 66, 64, 62),
            listOf(1f, 1f, 0.5f, 0.5f, 1f, 1.5f, 0.5f, 1f, 1f, 1f, 1f, 1f, 1.5f, 0.5f, 1f, 1f, 1f, 1f, 2f),
            "D - Bm - G - A7 - D - Em - A7 - D",
            "e|-----------------------2--5--5--7--5--2--0-----|\nB|--3--3--5--3--0-----0--3--------------------3--|\nG|-----------------2-----------------------------|",
            "D4 D4 E4 D4 B3 A3 A3 B3 D4 D4 E4 F#4 A4 A4 B4 A4 F#4 E4 D4"
        ),
        piece(
            "midi_dona_nobis", "Dona Nobis Pacem (Grant Us Peace Canon)", "Dona Nobis Pacem (Danos la Paz)",
            "16th c. Traditional Sacred Round", "Peace Canon", "Canon de la Paz",
            false, "F Major", 88, MidiInstrument.BELL_CARILLON,
            listOf(65, 60, 69, 67, 65, 67, 65, 64, 65, 67, 69, 70, 69, 67, 65, 72, 70, 69, 67, 65),
            listOf(1f, 1f, 1.5f, 0.5f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1.5f, 1.5f, 1f, 1f, 1f, 2f),
            "F - C7 - F - Bb - F - C7 - F",
            "e|--1-----5--3--1--3--1--0--1--3--5--6--5--3--1--8--6--5--3--1--|\nB|-----1--------------------------------------------------------|",
            "F4 C4 A4 G4 F4 | G4 F4 E4 F4 G4 A4 Bb4 A4 G4 F4 | C5 Bb4 A4 G4 F4"
        ),
        piece(
            "midi_o_come_emmanuel", "O Come, O Come, Emmanuel (Veni Emmanuel)", "Oh Ven, Oh Ven, Emmanuel",
            "15th c. French Processional • Mode I", "Advent Classic", "Clásico de Adviento",
            false, "E Minor", 92, MidiInstrument.PIPE_ORGAN,
            listOf(64, 67, 71, 71, 71, 69, 72, 71, 69, 67, 69, 71, 67, 64, 67, 69, 66, 64),
            listOf(1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Em - Am - G - D - Em - C - B7 - Em",
            "e|--0--3--7--7--7--5--8--7--5--3--5--7--3--0--3--5--2--0--|",
            "E4 G4 B4 B4 B4 A4 C5 B4 A4 G4 | A4 B4 G4 E4 G4 A4 F#4 E4"
        ),
        piece(
            "midi_mortal_flesh", "Let All Mortal Flesh Keep Silence (Picardy)", "Guarde Silencio Todo Mortal (Liturgia de Santiago)",
            "4th c. Liturgy of St. James • 17th c. Picardy", "Lesser-Known Ancient Liturgical Hymn", "Himno Litúrgico del Siglo IV",
            true, "D Minor", 82, MidiInstrument.PIPE_ORGAN,
            listOf(62, 64, 65, 67, 69, 67, 69, 69, 69, 67, 65, 64, 62, 62, 64, 65, 67, 64, 62),
            listOf(1f, 1f, 1f, 1f, 1.5f, 0.5f, 2f, 1f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Dm - Am - Gm - Dm - C - Dm",
            "e|-----0--1--3--5--3--5--5--5--3--1--0--------0--1--3--0-----|\nB|--3-----------------------------------3--3--------------3--|",
            "D4 E4 F4 G4 A4 G4 A4 | A4 A4 G4 F4 E4 D4 | D4 E4 F4 G4 E4 D4"
        ),
        piece(
            "midi_o_sacred_head", "O Sacred Head, Surrounded (Passion Chorale)", "Oh Rostro Ensangrentado (J.S. Bach)",
            "St. Bernard / Hassler / J.S. Bach • 1729", "Good Friday Chorale", "Coral de Viernes Santo",
            false, "C Major", 74, MidiInstrument.PIPE_ORGAN,
            listOf(64, 69, 67, 65, 64, 62, 64, 71, 72, 72, 71, 69, 69, 67, 64, 65, 64, 62, 60),
            listOf(1f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 2f),
            "Am - Dm - G - C - F - E7 - Am",
            "e|--0--5--3--1--0-----0--7--8--8--7--5--5--3--0--1--0--------|\nB|-----------------3-----------------------------------3--1--|",
            "E4 A4 G4 F4 E4 D4 E4 | B4 C5 C5 B4 A4 A4 G4 | E4 F4 E4 D4 C4"
        ),
        piece(
            "midi_faith_of_fathers", "Faith of Our Fathers (St. Catherine)", "Fe de Nuestros Padres",
            "Fr. Frederick Faber • 1849", "Classic Catholic Hymn", "Himno Católico Clásico",
            false, "G Major", 98, MidiInstrument.GRAND_PIANO,
            listOf(71, 69, 67, 67, 66, 67, 69, 64, 69, 67, 66, 67, 71, 71, 72, 74, 71, 69, 67),
            listOf(1f, 1f, 1.5f, 0.5f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1.5f, 1f, 1f, 2f),
            "G - D7 - Em - C - G - D7 - G",
            "e|--7--5--3--3--2--3--5--0--5--3--2--3--7--7--8--10--7--5--3--|",
            "B4 A4 G4 G4 F#4 G4 A4 E4 | A4 G4 F#4 G4 | B4 B4 C5 D5 B4 A4 G4"
        ),
        piece(
            "midi_christ_lord_risen", "Jesus Christ Is Risen Today (Easter Hymn)", "Cristo Ha Resucitado Hoy (Aleluya)",
            "Lyra Davidica • 1708", "Easter Joy Anthem", "Himno Triunfal de Pascua",
            false, "C Major", 108, MidiInstrument.BELL_CARILLON,
            listOf(60, 64, 67, 60, 65, 69, 69, 67, 64, 65, 67, 60, 64, 62, 60),
            listOf(1f, 1f, 1f, 1f, 1f, 1f, 1f, 2f, 1f, 1f, 1f, 1f, 1f, 1f, 2f),
            "C - F - C - G7 - C - F - G7 - C",
            "e|-----0--3-----1--5--5--3--0--1--3-----0-----|\nB|--1--------1-----------------------1-----3--1|",
            "C4 E4 G4 C4 F4 A4 A4 G4 | E4 F4 G4 C4 E4 D4 C4"
        ),
        piece(
            "midi_tantum_ergo_spanish", "Tantum Ergo (Spanish Chant Melody)", "Tantum Ergo (Melodía Española)",
            "Traditional Spanish Liturgical Chant", "Lesser-Known Benediction Chant", "Canto Español de Adoración",
            true, "D Major", 84, MidiInstrument.ACOUSTIC_GUITAR,
            listOf(62, 66, 69, 69, 71, 69, 67, 66, 64, 66, 67, 66, 64, 62),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "D - A7 - G - D - Em - A7 - D",
            "e|-----2--5--5--7--5--3--2--0--2--3--2--0-----|\nB|--3--------------------------------------3--|",
            "D4 F#4 A4 A4 B4 A4 G4 F#4 E4 F#4 G4 F#4 E4 D4"
        ),
        piece(
            "midi_te_deum_chant", "Te Deum Laudamus (Ambrosian Hymn of Praise)", "Te Deum Laudamus (Himno de San Ambrosio)",
            "4th c. St. Ambrose & St. Augustine • Mode III", "Ancient Solemn Thanksgiving", "Himno de Acción de Gracias (s. IV)",
            true, "E Phrygian", 90, MidiInstrument.PIPE_ORGAN,
            listOf(64, 67, 69, 69, 69, 71, 69, 67, 69, 67, 64, 67, 69, 67, 64),
            listOf(1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1f, 2f),
            "Em - G - Am - G - Em",
            "e|--0--3--5--5--5--7--5--3--5--3--0--3--5--3--0--|",
            "E4 G4 A4 A4 A4 B4 A4 G4 A4 G4 E4 G4 A4 G4 E4"
        )
    ) + OfflineMidiAndTablatureExpansion.extraSacredMidis

    /**
     * Generates accurate, ready-to-play Guitar Tablature, Chord Progressions, and Piano Notes
     * for EVERY hymn in OfflineSacredMusicLibraryData so no hymn is ever without tablature!
     */
    fun tablatureForSacredHymn(hymnId: String, title: String, keyOrTone: String): HymnTablatureSheet {
        val lower = "$hymnId $title".lowercase()
        val matchedMidi = sacredMidiLibrary.firstOrNull { m ->
            val mt = m.titleEn.lowercase()
            mt.split(" ").take(2).all { w -> w.length > 2 && lower.contains(w) }
        }
        if (matchedMidi != null) {
            return HymnTablatureSheet(
                chords = "${matchedMidi.keySignature} | ${matchedMidi.chordsLine}",
                guitarTab = matchedMidi.guitarTab,
                pianoNotes = matchedMidi.pianoNotes
            )
        }
        val keyLow = keyOrTone.lowercase()
        return when {
            "d minor" in keyLow || "dorian" in keyLow || "minor" in keyLow || "phrygian" in keyLow -> HymnTablatureSheet(
                chords = "Key: D Minor / Dorian | Dm - C - Bb - Am - Gm - A7 - Dm",
                guitarTab = "e|-----1--3--5--3--1--0--------1--0-----|\nB|--3--------------------3--1--------3--|\nG|--2--------------------2--------------|",
                pianoNotes = "D4 F4 G4 A4 G4 F4 E4 D4 | C4 D4 F4 E4 D4"
            )
            "f major" in keyLow || "bb" in keyLow -> HymnTablatureSheet(
                chords = "Key: F Major | F - Bb - C7 - Dm - Gm - C7 - F",
                guitarTab = "e|--1--3--5--6--5--3--1--5--3--1--0--1--|\nB|--1-----------3-----------------1--1--|",
                pianoNotes = "F4 G4 A4 Bb4 A4 G4 F4 | A4 G4 F4 E4 F4"
            )
            "g major" in keyLow || "mixolydian" in keyLow -> HymnTablatureSheet(
                chords = "Key: G Major | G - C - D7 - Em - Am - D7 - G",
                guitarTab = "e|--3--5--7--8--7--5--3--2--3--5--3--|\nB|--0--------5--------0--3--0--------|",
                pianoNotes = "G4 A4 B4 C5 B4 A4 G4 F#4 G4 A4 G4"
            )
            "d major" in keyLow -> HymnTablatureSheet(
                chords = "Key: D Major | D - G - A7 - Bm - Em - A7 - D",
                guitarTab = "e|--2--3--5--7--5--3--2--0--2-----|\nB|--3-----------------------3--3--|",
                pianoNotes = "D4 F#4 G4 A4 B4 A4 G4 F#4 E4 D4"
            )
            else -> HymnTablatureSheet(
                chords = "Key: C Major | C - F - G7 - Am - Dm - G7 - C",
                guitarTab = "e|--0--1--3--5--3--1--0--------0-----|\nB|--1--------------------3--1-----3--1|",
                pianoNotes = "C4 E4 F4 G4 A4 G4 F4 E4 D4 C4"
            )
        }
    }

    /**
     * Standalone Universal Tablature Library for beloved sacred, worship, acoustic, and classical pieces
     * NOT already inside the primary liturgical hymn catalog — 100% offline with built-in MIDI preview!
     */
    val standaloneTablatureLibrary: List<StandaloneTablaturePiece> = listOf(
        StandaloneTablaturePiece(
            "tab_how_great", "How Great Thou Art (O Store Gud)", "Cuán Grande Es Él",
            "Swedish Folk Hymn • Stuart Hine", "G Major", "Capo 0 (or Capo 2 for A)",
            "D - D U - U D U (Slow 4/4)", "G - G7 - C - G - D7 - G",
            "e|-----------0--0-----3--3--2--0-----|\nB|--0--0--3--------1--------------3--|\nG|--0--0-----------------------------|\n   O Lord my God, when I in awesome wonder",
            "D4 D4 D4 B3 | D4 D4 D4 E4 C4 | E4 E4 E4 D4 B3 | G4 G4 F#4 E4 D4",
            "D4 D4 D4 B3 D4 D4 D4 E4 C4 E4 E4 E4 D4 B3 G4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_it_is_well", "It Is Well with My Soul (Ville du Havre)", "Estoy Bien con Mi Dios",
            "Horatio Spafford & Philip Bliss • 1876", "C Major", "Capo 0",
            "Thumb-Pluck Arpeggio (4/4)", "C - G - Am - F - G7 - C",
            "e|--3--3--1--0--0--3--5--5--3--3-----|\nB|--------------------------------1--|\n   When peace like a river attendeth my way",
            "G4 G4 F4 E4 E4 D4 E4 F4 A4 G4 F4 E4 | G4 C5 C5 B4 A4 A4 G4",
            "G4 G4 F4 E4 E4 D4 E4 F4 A4 G4 F4 E4 G4 C5 C5 B4 A4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_come_thou_fount", "Come, Thou Fount of Every Blessing (Nettleton)", "Fuente de la Vida Eterna",
            "Robert Robinson • 1758 / Wyeth 1813", "D Major", "Capo 0",
            "Waltz 3/4: Bass - Strum - Strum", "D - A7 - D - G - D - A7 - D",
            "e|--2--0-----2--5--5--7--5--2--0-----|\nB|--------3--3--------------------3--|\n   Come Thou Fount of ev-ery bles-sing",
            "F#4 E4 D4 D4 F#4 A4 E4 E4 F#4 A4 B4 A4 F#4 E4 D4",
            "F#4 E4 D4 D4 F#4 A4 E4 E4 F#4 A4 B4 A4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_here_i_am_lord", "Here I Am, Lord (Isaiah 6 Meditation)", "Heme Aquí, Señor (Isaías 6)",
            "Scriptural Call Meditation • Acoustic Style", "G Major", "Capo 0",
            "Gentle Fingerpicking (P-I-M-A)", "G - C - D - Em - C - Am7 - D7 - G",
            "e|-----3--2--0-----0--2--3--2--0-----|\nB|--0-----------3-----------------3--|\n   Here I am, Lord, is it I, Lord?",
            "B4 D5 C5 B4 A4 G4 | A4 B4 C5 B4 A4 G4",
            "B4 D5 C5 B4 A4 G4 A4 B4 C5 B4 A4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_make_me_channel", "Prayer of St. Francis (Make Me a Channel of Your Peace)", "Oración de San Francisco (Hazme Instrumento)",
            "Franciscan Peace Acoustic Setting", "D Major", "Capo 0",
            "Arpeggio 4/4 (P-I-M-I-A-I-M-I)", "D - Dmaj7 - Em7 - A7 - Em - A7 - D",
            "e|--2--2--2--2--3--2--0-----0--2--0--|\nB|--3--------------------3-----------|\n   Make me a chan-nel of Your peace",
            "F#4 F#4 F#4 F#4 G4 F#4 E4 D4 | E4 E4 E4 E4 F#4 E4 D4",
            "F#4 F#4 F#4 F#4 G4 F#4 E4 D4 E4 E4 E4 E4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_what_a_friend", "What a Friend We Have in Jesus", "Oh Qué Amigo Nos Es Cristo",
            "Joseph Scriven & Charles Converse • 1868", "F Major", "Capo 3 (Play in D) or Capo 5 (Play in C)",
            "D - D U - D U (4/4)", "F - Bb - F - C7 - F",
            "e|--8--8--10--8--5--1--3--5--3--1----|\nB|-----------------------------------|\n   What a friend we have in Je-sus!",
            "C5 C5 D5 C5 A4 F4 D4 | C4 F4 A4 C5 A4 G4",
            "C5 C5 D5 C5 A4 F4 D4 C4 F4 A4 C5 A4 G4 F4"
        ),
        StandaloneTablaturePiece(
            "tab_greensleeves", "What Child Is This? (Greensleeves)", "¿Qué Niño Es Este? (Greensleeves)",
            "16th c. English Renaissance Ballad", "E Minor", "Capo 0",
            "6/8 Classical Fingerpicking", "Em - D - C - B7 - Em - G - D - B7 - Em",
            "e|-----0--3--5--7--5--3--2-----0--2--3--0--0-----0--2--|\nB|--0-----------------------3-----------------4--------|\n   What Child is this who laid to rest on Mary's lap?",
            "E4 G4 A4 B4 C5 B4 A4 F#4 D4 E4 F#4 G4 E4 E4 D#4 E4 F#4",
            "E4 G4 A4 B4 C5 B4 A4 F#4 D4 E4 F#4 G4 E4 E4 D#4 E4 F#4 E4"
        ),
        StandaloneTablaturePiece(
            "tab_blessed_assurance", "Blessed Assurance, Jesus Is Mine", "Grata Certeza, Soy de Jesús",
            "Fanny Crosby & Phoebe Knapp • 1873", "D Major", "Capo 0",
            "9/8 Flowing Waltz (1-2-3 4-5-6 7-8-9)", "D - G - D - Bm - E7 - A7 - D",
            "e|--2--0-----2--5--5--3--2--0--2-----|\nB|--------3--------------------------|\n   Bles-sed as-sur-ance Je-sus is mine!",
            "F#4 E4 D4 A4 A4 G4 A4 B4 A4 | A4 F#4 D4 E4 F#4 G4 E4",
            "F#4 E4 D4 A4 A4 G4 A4 B4 A4 A4 F#4 D4 E4 F#4 G4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_abide_with_me", "Abide with Me (Eventide)", "Quédate Conmigo, Señor",
            "Henry Francis Lyte & William Monk • 1861", "C Major", "Capo 3 for Eb",
            "Slow Reverent Quarter Strums", "C - G - Am - F - C - G7 - C",
            "e|--0--0-----0--3--5--3--3--1--0-----|\nB|--------3--------------------------|\n   A-bide with me, fast falls the e-ven-tide",
            "E4 E4 D4 C4 G4 | A4 G4 G4 F4 E4 | E4 F4 G4 A4 G4 F4 D4 E4",
            "E4 E4 D4 C4 G4 A4 G4 G4 F4 E4 E4 F4 G4 A4 G4 F4 D4 E4 C4"
        ),
        StandaloneTablaturePiece(
            "tab_holy_holy_holy", "Holy, Holy, Holy! Lord God Almighty (Nicaea)", "Santo, Santo, Santo, Señor Omnipotente",
            "Reginald Heber & John Dykes • 1861", "D Major", "Capo 0",
            "Majestic 4/4 Down-Strums", "D - Bm - A - D - G - D - A7 - D",
            "e|-----------2--2--5--5--7--7--5-----|\nB|--3--3--3--------------------------|\n   Ho-ly ho-ly ho-ly Lord God Al-migh-ty!",
            "D4 D4 F#4 F#4 A4 A4 B4 B4 A4 | F#4 F#4 A4 A4 G4 F#4 E4 D4",
            "D4 D4 F#4 F#4 A4 A4 B4 B4 A4 F#4 F#4 A4 A4 G4 F#4 E4 D4"
        ),
        StandaloneTablaturePiece(
            "tab_fair_lord_jesus", "Fairest Lord Jesus (Crusaders' Hymn)", "Hermoso Jesús, Señor de Creación",
            "17th c. Silesian Catholic Folk Hymn", "F Major", "Capo 0",
            "Warm 4/4 Fingerstyle", "F - Dm - Gm - C7 - F - Bb - C7 - F",
            "e|--1--1--1--3--0--1--5--5--5--6--3--5--|\n   Fai-rest Lord Je-sus, Ru-ler of all na-ture!",
            "F4 F4 F4 G4 E4 F4 | A4 A4 A4 Bb4 G4 A4 | C5 Bb4 A4 G4 F4",
            "F4 F4 F4 G4 E4 F4 A4 A4 A4 Bb4 G4 A4 C5 Bb4 A4 G4 F4"
        ),
        StandaloneTablaturePiece(
            "tab_jesus_joy_bach", "Jesu, Joy of Man's Desiring (BWV 147)", "Jesús, Alegría de los Hombres (J.S. Bach)",
            "Johann Sebastian Bach • 1723", "G Major", "Capo 0",
            "Triplet Classical Fingerstyle (9/8)", "G - C - D - G - Em - Am - D7 - G",
            "e|--------0--2--3--2--0-----0--2--3--5--3--2--0-----|\nB|--0--3-----------------3-----------------------3--|\n   Classic Bach Guitar Triplet Arpeggio",
            "G4 A4 B4 D5 C5 C5 E5 D5 D5 G5 F#5 G5 D5 B4 G4 A4 B4 C5",
            "G4 A4 B4 D5 C5 C5 E5 D5 D5 G5 F#5 G5 D5 B4 G4 A4 B4 C5"
        ),
        StandaloneTablaturePiece(
            "tab_morning_has_broken", "Morning Has Broken (Bunessan — Gaelic Hymn)", "Ha Amanecido (Melodía Gaélica)",
            "Eleanor Farjeon & Scottish Gaelic Tune", "C Major", "Capo 0",
            "Flowing 3/4 Arpeggio", "C - Dm - G - F - C - Am - G - C",
            "e|-----0--3--8--10--7--5--3--5--3--0--|\nB|--1---------------------------------|\n   Mor-ning has bro-ken like the first mor-ning",
            "C4 E4 G4 C5 D5 B4 A4 G4 | A4 G4 E4 C4 D4 E4 F4 E4 D4 C4",
            "C4 E4 G4 C5 D5 B4 A4 G4 A4 G4 E4 C4 D4 E4 F4 E4 D4 C4"
        ),
        StandaloneTablaturePiece(
            "tab_la_guadalupana", "La Guadalupana (Desde el Cielo Una Hermosa Mañana)", "La Guadalupana (Tradicional Mexicana)",
            "Traditional Mexican Marian Anthem", "G Major", "Capo 0",
            "3/4 Mariachi / Acoustic Waltz", "G - D7 - G - C - D7 - G",
            "e|--3--3--7--7--5--3--2--3--5--3--0-----|\nB|-----------------------------------3--|\n   Des-de el cie-lo u-na her-mo-sa ma-ña-na!",
            "D4 G4 B4 B4 B4 A4 G4 A4 B4 | B4 C5 D5 C5 B4 A4 G4",
            "D4 G4 B4 B4 B4 A4 G4 A4 B4 B4 C5 D5 C5 B4 A4 G4"
        ),
        StandaloneTablaturePiece(
            "tab_pescador_hombres", "Lord, You Have Come to the Lakeshore (Pescador de Hombres)", "Pescador de Hombres (Tú Has Venido a la Orilla)",
            "Fr. Cesáreo Gabaráin • 1974", "C Major", "Capo 0",
            "6/8 Gentle Acoustic Sway", "C - G7 - C - C7 - F - Dm - G7 - C",
            "e|--0--0--0--1--0-----0--1--3--3--5--3--1--0-----|\nB|-----------------3--------------------------3--|\n   Tú has ve-ni-do a la o-ri-lla, Señor me has mirado",
            "E4 E4 E4 F4 E4 D4 E4 F4 G4 | G4 A4 G4 F4 E4 D4 C4",
            "E4 E4 E4 F4 E4 D4 E4 F4 G4 G4 A4 G4 F4 E4 D4 C4"
        ),
        StandaloneTablaturePiece(
            "tab_for_beauty_earth", "For the Beauty of the Earth (Dix)", "Por la Belleza de la Tierra",
            "Folliott Pierpoint & Conrad Kocher • 1864", "G Major", "Capo 0",
            "Joyful 4/4 Down-Up Strum", "G - C - D - G - Em - A7 - D - G",
            "e|--3--2--3--5--3--0--2--3--2--0-----|\nB|--------------------------------3--|\n   For the beau-ty of the earth, skies of blue!",
            "G4 F#4 G4 A4 G4 C5 B4 | A4 G4 F#4 G4 A4 B4 G4",
            "G4 F#4 G4 A4 G4 C5 B4 A4 G4 F#4 G4 A4 B4 G4"
        )
    ) + OfflineMidiAndTablatureExpansion.extraStandaloneTabs

    private val sharpScale = listOf("C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B")
    private val flatToSharp = mapOf("DB" to "C#", "EB" to "D#", "GB" to "F#", "AB" to "G#", "BB" to "A#")

    /**
     * Transposes chord tokens (like C, Dm7, F#m, Bb, G7) by [semitones] (-5..+7) for guitarists & pianists.
     */
    fun transposeChords(input: String, semitones: Int): String {
        if (semitones == 0) return input
        val regex = Regex("\\b([A-G])([#b]?)(m|maj7|m7|7|sus4|dim|aug|add9)?\\b")
        return regex.replace(input) { m ->
            val root = m.groupValues[1]
            val acc = m.groupValues[2]
            val suffix = m.groupValues[3]
            val raw = (root + acc).uppercase()
            val normalized = flatToSharp[raw] ?: raw
            val idx = sharpScale.indexOf(normalized)
            if (idx < 0) m.value else {
                val nextIdx = ((idx + semitones) % 12 + 12) % 12
                sharpScale[nextIdx] + suffix
            }
        }
    }
}

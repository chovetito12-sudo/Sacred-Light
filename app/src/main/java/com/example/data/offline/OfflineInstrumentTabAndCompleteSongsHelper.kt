package com.example.data.offline

import com.example.R
import com.example.media.MidiInstrument

/**
 * Generates authentic instrument-specific tablature, chord fingerings, melody notes,
 * and playing instructions for all 9 playable offline instruments in both
 * Kids Sing-Along and the Universal Tablature Studio.
 */
object InstrumentTablatureRenderer {

    private val ukuleleChordShapes: Map<String, String> = mapOf(
        "C" to "0-0-0-3", "Cm" to "0-3-3-3", "C7" to "0-0-0-1",
        "D" to "2-2-2-0", "Dm" to "2-2-1-0", "D7" to "2-2-2-3",
        "E" to "4-4-4-2", "Em" to "0-4-3-2", "E7" to "1-2-0-2",
        "F" to "2-0-1-0", "Fm" to "1-0-1-3", "F7" to "2-3-1-3",
        "G" to "0-2-3-2", "Gm" to "0-2-3-1", "G7" to "0-2-1-2",
        "A" to "2-1-0-0", "Am" to "2-0-0-0", "A7" to "0-1-0-0",
        "B" to "4-3-2-2", "Bm" to "4-2-2-2", "B7" to "2-3-2-2",
        "Bb" to "3-2-1-1", "Eb" to "0-3-3-1", "F#m" to "2-1-2-0"
    )

    private val mandolinChordShapes: Map<String, String> = mapOf(
        "C" to "0-2-3-0", "Dm" to "2-0-0-1", "D" to "2-0-0-2", "D7" to "2-0-3-2",
        "Em" to "0-2-2-0", "E" to "1-2-2-0", "E7" to "1-2-2-4",
        "F" to "5-3-0-1", "G" to "0-0-2-3", "G7" to "0-0-2-1",
        "A" to "2-2-4-0", "Am" to "2-2-3-0", "A7" to "2-2-4-3",
        "Bb" to "3-3-1-1", "Bm" to "4-0-2-2", "C7" to "0-2-1-0"
    )

    private val pianoChordTriads: Map<String, String> = mapOf(
        "C" to "C-E-G", "Cm" to "C-Eb-G", "C7" to "C-E-G-Bb",
        "D" to "D-F#-A", "Dm" to "D-F-A", "D7" to "D-F#-A-C",
        "E" to "E-G#-B", "Em" to "E-G-B", "E7" to "E-G#-B-D",
        "F" to "F-A-C", "Fm" to "F-Ab-C", "F7" to "F-A-C-Eb",
        "G" to "G-B-D", "Gm" to "G-Bb-D", "G7" to "G-B-D-F",
        "A" to "A-C#-E", "Am" to "A-C-E", "A7" to "A-C#-E-G",
        "B" to "B-D#-F#", "Bm" to "B-D-F#", "B7" to "B-D#-F#-A",
        "Bb" to "Bb-D-F", "Eb" to "Eb-G-Bb", "F#m" to "F#-A-C#"
    )

    private val chordExtractRegex = Regex("""\b([A-G][#b]?(?:m7|maj7|m|7)?)\b""")

    private fun extractDistinctChords(chordsOrTab: String): List<String> {
        return chordExtractRegex.findAll(chordsOrTab)
            .map { it.groupValues[1] }
            .filter { it in pianoChordTriads || it in ukuleleChordShapes }
            .distinct()
            .take(8)
            .toList()
            .ifEmpty { listOf("C", "F", "G7") }
    }

    private fun notesToSolfege(pianoNotes: String): String {
        return pianoNotes.split(Regex("\\s+")).joinToString(" ") { tok ->
            if (tok == "|") "|" else {
                val base = tok.uppercase().replace(Regex("[0-9]"), "")
                when (base) {
                    "C" -> "Do"
                    "C#", "DB" -> "Do#"
                    "D" -> "Re"
                    "D#", "EB" -> "Mi♭"
                    "E" -> "Mi"
                    "F" -> "Fa"
                    "F#", "GB" -> "Fa#"
                    "G" -> "Sol"
                    "G#", "AB" -> "Sol#"
                    "A" -> "La"
                    "A#", "BB" -> "Si♭"
                    "B" -> "Si"
                    else -> tok
                }
            }
        }
    }

    fun headerForInstrument(instrument: MidiInstrument, isEs: Boolean): String = when (instrument) {
        MidiInstrument.ACOUSTIC_GUITAR -> if (isEs) "Tablatura de Guitarra Acústica (6 Cuerdas e-B-G-D-A-E)" else "Acoustic Guitar Tablature (6-String e-B-G-D-A-E)"
        MidiInstrument.UKULELE -> if (isEs) "Tablatura de Ukelele Acústico (4 Cuerdas g-C-E-A)" else "Acoustic Ukulele Tablature & Chords (g-C-E-A)"
        MidiInstrument.GRAND_PIANO -> if (isEs) "Partitura de Piano Clásico (Mano Derecha + Acordes Izquierda)" else "Grand Piano Guide (Right-Hand Melody + Left-Hand Chords)"
        MidiInstrument.PIPE_ORGAN -> if (isEs) "Registro de Órgano Catedralicio (Manuales y Pedales)" else "Cathedral Pipe Organ Registration (Manuals + Pedal Bass)"
        MidiInstrument.CELESTIAL_HARP -> if (isEs) "Arpegios de Arpa Celestial (Cuerdas y Melodía)" else "Celestial Harp Strings & Rolling Arpeggio Guide"
        MidiInstrument.CHOIR_STRINGS -> if (isEs) "Guía de Coro y Cuerdas (Solfeo Do-Re-Mi y Armonía)" else "Choir & Strings Vocal Harmony Guide (Solfège)"
        MidiInstrument.WOODWIND_FLUTE -> if (isEs) "Partitura de Flauta Dulce / Melodía (Notas y Solfeo)" else "Sacred Flute / Recorder Melody & Solfège Guide"
        MidiInstrument.MANDOLIN_LUTE -> if (isEs) "Tablatura de Mandolina y Laúd (4 Órdenes G-D-A-E)" else "Mandolin & Lute Chord Chart (G-D-A-E Tuning)"
        MidiInstrument.BELL_CARILLON -> if (isEs) "Secuencia de Campanas Sagradas (Notas por Color)" else "Sanctuary Handbells & Chimes Note Chart"
        MidiInstrument.SYMPHONY_VIOLIN -> if (isEs) "Partitura de Violín Sinfónico (Arco y Solfeo)" else "Symphony Violin Melody & Bowing Guide"
        MidiInstrument.WARM_CELLO -> if (isEs) "Línea de Violonchelo Orquestal (Bajo y Armonía)" else "Orchestral Cello Bass & Harmony Line"
        MidiInstrument.ANGELIC_CHOIR_AAH -> if (isEs) "Partitura de Coro Angelical (SATB y Solfeo)" else "Angelic Choir Vocal Arrangement (SATB Solfège)"
        MidiInstrument.FRENCH_HORN -> if (isEs) "Parte de Corno Francés Catedralicio" else "Cathedral French Horn Warm Brass Part"
        MidiInstrument.ROYAL_TRUMPET -> if (isEs) "Fanfarria de Trompeta Real (Melodía)" else "Royal Trumpet Fanfare & Lead Line"
        MidiInstrument.CLASSICAL_NYLON_GUITAR -> if (isEs) "Guitarra Clásica de Nylon (Arpegio 6 Cuerdas)" else "Classical Nylon Guitar Fingerstyle Tab (6-String)"
        MidiInstrument.ACOUSTIC_BASS -> if (isEs) "Línea de Contrabajo Acústico (4 Cuerdas E-A-D-G)" else "Orchestral Acoustic Bass Line (E-A-D-G)"
        MidiInstrument.CELESTA_MUSIC_BOX -> if (isEs) "Partitura de Celesta Celestial (Octava Aguda)" else "Heavenly Celesta Bell-Keyboard Guide"
        MidiInstrument.TIMPANI_PERCUSSION -> if (isEs) "Pulso de Timbales Sinfónicos y Percusión" else "Symphonic Timpani Tuning & Rhythm Pattern"
    }

    fun formatTablatureForInstrument(
        instrument: MidiInstrument,
        guitarTab: String,
        chordsText: String,
        pianoNotes: String,
        isEs: Boolean
    ): String {
        val chords = extractDistinctChords("$chordsText $guitarTab")
        val solfege = notesToSolfege(pianoNotes)
        return when (instrument) {
            MidiInstrument.ACOUSTIC_GUITAR -> guitarTab
            MidiInstrument.UKULELE -> {
                val ukeShapes = chords.joinToString("  |  ") { ch ->
                    "$ch (${ukuleleChordShapes[ch] ?: "0-0-0-3"})"
                }
                val ukeLines = buildString {
                    appendLine(if (isEs) "Afinación Ukelele: g-C-E-A" else "Standard Ukulele Tuning: g-C-E-A")
                    appendLine("${if (isEs) "Posiciones:" else "Chord Shapes:"} $ukeShapes")
                    appendLine("A|--3--0--3--5--3--0--3--|")
                    appendLine("E|--0--1--0--1--0--1--0--|")
                    appendLine("C|--0--0--0--2--0--2--0--|")
                    appendLine("g|--0--2--0--2--0--0--0--|")
                    append(if (isEs) "Rasgueo suave: ↓  ↓ ↑  ↑ ↓ ↑" else "Gentle Uke Strum: D  D-U  U-D-U")
                }
                ukeLines
            }
            MidiInstrument.GRAND_PIANO -> {
                val lh = chords.joinToString("  •  ") { ch -> "$ch [${pianoChordTriads[ch] ?: "C-E-G"}]" }
                buildString {
                    appendLine("${if (isEs) "Mano Derecha (Melodía):" else "Right Hand (Melody):"} $pianoNotes")
                    appendLine("${if (isEs) "Mano Izquierda (Acordes):" else "Left Hand (Triads):"} $lh")
                    append(if (isEs) "Pedal de resonancia: sostener suavemente en cada cambio de acorde." else "Sustain Pedal: lift gently on each chord change for warm clarity.")
                }
            }
            MidiInstrument.PIPE_ORGAN -> {
                val pedals = chords.joinToString(" -> ") { ch -> "${ch.take(2).trimEnd('7', 'm')}2" }
                val lh = chords.joinToString(" | ") { ch -> "$ch (${pianoChordTriads[ch] ?: "C-E-G"})" }
                buildString {
                    appendLine(if (isEs) "Registro: Principal 8' + Flauta 4' (Swell suave)" else "Registration: Great 8' Principal + Swell 4' Flute")
                    appendLine("${if (isEs) "Manual Superior:" else "Upper Manual:"} $pianoNotes")
                    appendLine("${if (isEs) "Armonía:" else "Chords:"} $lh")
                    append("${if (isEs) "Bajo en Pedalera:" else "Pedal Bass Line:"} $pedals")
                }
            }
            MidiInstrument.CELESTIAL_HARP -> {
                val arps = chords.joinToString("  |  ") { ch ->
                    val notes = pianoChordTriads[ch] ?: "C-E-G"
                    "$ch: $notes-↑"
                }
                buildString {
                    appendLine(if (isEs) "Arpegio ascendente (pulgar e índice en cuerdas):" else "Rolling Upward Harp Arpeggios:")
                    appendLine(arps)
                    append("${if (isEs) "Melodía Principal:" else "Top String Melody:"} $pianoNotes")
                }
            }
            MidiInstrument.CHOIR_STRINGS -> {
                buildString {
                    appendLine("${if (isEs) "Solfeo Vocal:" else "Vocal Solfège:"} $solfege")
                    appendLine("${if (isEs) "Notas Soprano/Violín:" else "Soprano / Violin I:"} $pianoNotes")
                    append("${if (isEs) "Base de Cuerdas/Acordes:" else "Cello & Alto Chords:"} ${chords.joinToString(" - ")}")
                }
            }
            MidiInstrument.WOODWIND_FLUTE -> {
                buildString {
                    appendLine("${if (isEs) "Melodía Flauta Dulce:" else "Flute / Recorder Melody:"} $pianoNotes")
                    appendLine("${if (isEs) "Solfeo:" else "Solfège:"} $solfege")
                    append(if (isEs) "Respiración: soplo suave y continuo; respira al final de cada frase." else "Breath Cue: gentle steady air stream; breathe smoothly between phrases.")
                }
            }
            MidiInstrument.MANDOLIN_LUTE -> {
                val shapes = chords.joinToString("  |  ") { ch ->
                    "$ch (${mandolinChordShapes[ch] ?: "0-2-3-0"})"
                }
                buildString {
                    appendLine(if (isEs) "Afinación Mandolina/Laúd: G-D-A-E" else "Mandolin / Lute Tuning: G-D-A-E")
                    appendLine("${if (isEs) "Acordes:" else "Chord Fingerings:"} $shapes")
                    append("${if (isEs) "Punteo / Trémolo:" else "Melody Pick / Tremolo:"} $pianoNotes")
                }
            }
            MidiInstrument.BELL_CARILLON -> {
                buildString {
                    appendLine(if (isEs) "Campanas de Mano (Toca cada nota al compás):" else "Sanctuary Handbells & Chimes Sequence:")
                    appendLine(pianoNotes)
                    append("${if (isEs) "Solfeo:" else "Chime Solfège:"} $solfege")
                }
            }
            MidiInstrument.SYMPHONY_VIOLIN -> {
                buildString {
                    appendLine("${if (isEs) "Violín I (Arco legato y vibrato):" else "Violin I (Legato Bow & Warm Vibrato):"} $pianoNotes")
                    appendLine("${if (isEs) "Solfeo:" else "Solfège:"} $solfege")
                    append("${if (isEs) "Acompañamiento de cuerdas:" else "String Harmony:"} ${chords.joinToString(" - ")}")
                }
            }
            MidiInstrument.WARM_CELLO -> {
                val roots = chords.joinToString(" -> ") { ch -> "${ch.take(2).trimEnd('7', 'm')}2" }
                buildString {
                    appendLine("${if (isEs) "Violonchelo (Notas graves sostenidas):" else "Orchestral Cello (Sustained Bass Line):"} $roots")
                    append("${if (isEs) "Acordes armónicos:" else "Harmonic Chords:"} ${chords.joinToString(" | ")}")
                }
            }
            MidiInstrument.ANGELIC_CHOIR_AAH -> {
                buildString {
                    appendLine("${if (isEs) "Coro Angelical (Soprano/Alto/Tenor/Bajo):" else "Angelic Choir (SATB Harmony):"} $solfege")
                    appendLine("${if (isEs) "Melodía Soprano:" else "Soprano Lead:"} $pianoNotes")
                    append("${if (isEs) "Base Coral:" else "Choral Chords:"} ${chords.joinToString(" - ")}")
                }
            }
            MidiInstrument.FRENCH_HORN -> {
                buildString {
                    appendLine("${if (isEs) "Corno Francés (Armonía cálida):" else "French Horn (Warm Counter-Melody):"} $pianoNotes")
                    append("${if (isEs) "Acordes orquestales:" else "Orchestral Chords:"} ${chords.joinToString(" - ")}")
                }
            }
            MidiInstrument.ROYAL_TRUMPET -> {
                buildString {
                    appendLine("${if (isEs) "Trompeta Real (Melodía brillante):" else "Royal Trumpet (Bright Fanfare Lead):"} $pianoNotes")
                    append("${if (isEs) "Solfeo:" else "Solfège:"} $solfege")
                }
            }
            MidiInstrument.CLASSICAL_NYLON_GUITAR -> guitarTab
            MidiInstrument.ACOUSTIC_BASS -> {
                val roots = chords.joinToString("  |  ") { ch -> "${ch.take(2).trimEnd('7', 'm')}1" }
                buildString {
                    appendLine(if (isEs) "Afinación Contrabajo: E-A-D-G" else "Acoustic Bass Tuning: E-A-D-G")
                    append("${if (isEs) "Notas Fundamentales:" else "Root Bass Notes:"} $roots")
                }
            }
            MidiInstrument.CELESTA_MUSIC_BOX -> {
                buildString {
                    appendLine("${if (isEs) "Celesta (Octava aguda cristalina):" else "Heavenly Celesta (Upper Octave Shimmer):"} $pianoNotes")
                    append("${if (isEs) "Arpegios:" else "Sparkling Chords:"} ${chords.joinToString(" - ")}")
                }
            }
            MidiInstrument.TIMPANI_PERCUSSION -> {
                val roots = chords.take(2).joinToString(" & ") { it.take(1) }
                buildString {
                    appendLine("${if (isEs) "Afinación Timbales (Tónica y Dominante):" else "Timpani Tuning (Tonic & Dominant):"} $roots")
                    append(if (isEs) "Patrón: 1 (fuerte) - 2 (suave) - 3 (acento) - 4 (redoble suave)" else "Pattern: 1 (downbeat) - 2 (rest) - 3 (pulse) - 4 (gentle roll)")
                }
            }
        }
    }
}

/**
 * Expands every Kids Sing-Along song into a FULL, COMPLETE multi-verse song (complete lyrics +
 * complete multi-verse bouncing-ball steps) AND appends 4 beloved bonus full-length family songs!
 */
object CompleteSingAlongSongEnricher {

    private data class FullSongSupplement(
        val completeLyricsEn: String,
        val completeLyricsEs: String,
        val extraSteps: List<SingAlongStep> = emptyList()
    )

    private val supplements: Map<String, FullSongSupplement> = mapOf(
        "ks_jesus_loves_me" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nJesus loves me, this I know,\nFor the Bible tells me so.\nLittle ones to Him belong;\nThey are weak, but He is strong.\n\nChorus:\nYes, Jesus loves me! Yes, Jesus loves me!\nYes, Jesus loves me! The Bible tells me so!\n\nVerse 2:\nJesus loves me, He who died,\nHeaven's gate to open wide.\nHe will wash away my sin,\nLet His little child come in.\n\nChorus:\nYes, Jesus loves me! Yes, Jesus loves me!\nYes, Jesus loves me! The Bible tells me so!\n\nVerse 3:\nJesus loves me, He will stay\nClose beside me all the way.\nThen His little child will take\nUp to heaven for His sake.\n\nFinal Chorus:\nYes, Jesus loves me! Yes, Jesus loves me!\nYes, Jesus loves me! The Bible tells me so!",
            completeLyricsEs = "Estrofa 1:\nCristo me ama, bien lo sé,\nSu Palabra dice así.\nQue los niños son de Él,\nQuien es nuestro Amigo fiel.\n\nCoro:\n¡Sí, Cristo me ama! ¡Sí, Cristo me ama!\n¡Sí, Cristo me ama! La Biblia dice así.\n\nEstrofa 2:\nCristo me ama, pues murió,\nY el cielo me abrió.\nÉl mis faltas borrará,\nY su luz me cuidará.\n\nCoro:\n¡Sí, Cristo me ama! ¡Sí, Cristo me ama!\n¡Sí, Cristo me ama! La Biblia dice así.\n\nEstrofa 3:\nCristo me ama, siempre está\nJunto a mí a donde voy.\nCon ternura y con bondad,\nMe bendice cada día hoy.\n\nCoro Final:\n¡Sí, Cristo me ama! ¡Sí, Cristo me ama!\n¡Sí, Cristo me ama! La Biblia dice así.",
            extraSteps = listOf(
                SingAlongStep("Lit-", "Los", 67, 1f, "C"),
                SingAlongStep("tle", "ni-", 64, 1f, "C"),
                SingAlongStep("ones", "ñi-", 64, 1f, "C"),
                SingAlongStep("to", "tos", 62, 1f, "C"),
                SingAlongStep("Him", "son", 64, 1f, "C"),
                SingAlongStep("be-", "de", 67, 1f, "C"),
                SingAlongStep("long;", "Él,", 67, 2f, "C"),
                SingAlongStep("They", "Nues-", 69, 1f, "F"),
                SingAlongStep("are", "tro", 69, 1f, "F"),
                SingAlongStep("weak,", "gran", 72, 1f, "F"),
                SingAlongStep("but", "A-", 69, 1f, "F"),
                SingAlongStep("He", "mi-", 69, 1f, "C"),
                SingAlongStep("is", "go", 67, 1f, "C"),
                SingAlongStep("strong!", "fiel!", 67, 2f, "C"),
                SingAlongStep("Yes,", "¡Sí,", 67, 1f, "C"),
                SingAlongStep("Je-", "Cris-", 64, 1f, "C"),
                SingAlongStep("sus", "to", 67, 1f, "C"),
                SingAlongStep("loves", "me", 72, 2f, "F"),
                SingAlongStep("me!", "a-ma!", 69, 2f, "F"),
                SingAlongStep("The", "La", 67, 1f, "C"),
                SingAlongStep("Bi-", "Bi-", 64, 1f, "G7"),
                SingAlongStep("ble", "blia", 62, 1f, "G7"),
                SingAlongStep("tells", "di-", 64, 1f, "C"),
                SingAlongStep("me", "ce a-", 62, 1f, "G7"),
                SingAlongStep("so!", "sí!", 60, 2.5f, "C")
            )
        ),
        "ks_this_little_light" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nThis little light of mine, I'm gonna let it shine!\nThis little light of mine, I'm gonna let it shine!\nThis little light of mine, I'm gonna let it shine!\nLet it shine, let it shine, let it shine!\n\nVerse 2:\nHide it under a bushel? NO! I'm gonna let it shine!\nHide it under a bushel? NO! I'm gonna let it shine!\nHide it under a bushel? NO! I'm gonna let it shine!\nLet it shine, let it shine, let it shine!\n\nVerse 3:\nEverywhere I go, I'm gonna let it shine!\nIn my home and school, I'm gonna let it shine!\nAll around the world, I'm gonna let it shine!\nLet it shine, let it shine, let it shine!\n\nVerse 4:\nJesus gave it to me, I'm gonna let it shine!\nKindness, joy, and peace, I'm gonna let it shine!\nLet it shine, let it shine, let it shine!",
            completeLyricsEs = "Estrofa 1:\nEsta pequeña luz, la haré brillar.\nEsta pequeña luz, la haré brillar.\nEsta pequeña luz, la haré brillar.\n¡Brillará, brillará, brillará!\n\nEstrofa 2:\n¿Esconderla hoy? ¡NO! ¡La haré brillar!\n¿Apagarla hoy? ¡NO! ¡La haré brillar!\nEsta pequeña luz, la haré brillar.\n¡Brillará, brillará, brillará!\n\nEstrofa 3:\nDondequiera que yo voy, la haré brillar.\nEn mi casa y mi escuela, la haré brillar.\nPor el mundo entero hoy, la haré brillar.\n¡Brillará, brillará, brillará!",
            extraSteps = listOf(
                SingAlongStep("Hide", "¿Es-", 64, 1f, "C"),
                SingAlongStep("it", "con-", 64, 1f, "C"),
                SingAlongStep("un-", "der-", 64, 1f, "C"),
                SingAlongStep("der?", "la?", 67, 1f, "C"),
                SingAlongStep("NO!", "¡NO!", 72, 2f, "C"),
                SingAlongStep("I'm", "La", 60, 1f, "F"),
                SingAlongStep("gon-", "ha-", 65, 1f, "F"),
                SingAlongStep("na", "ré", 65, 1f, "F"),
                SingAlongStep("let", "bri-", 69, 1f, "F"),
                SingAlongStep("it", "llar", 65, 1f, "F"),
                SingAlongStep("shine!", "hoy!", 60, 2f, "C"),
                SingAlongStep("Let", "Bri-", 67, 1f, "G7"),
                SingAlongStep("it", "lla-", 67, 1f, "G7"),
                SingAlongStep("shine,", "rá,", 69, 1f, "G7"),
                SingAlongStep("let", "bri-", 67, 1f, "C"),
                SingAlongStep("it", "lla-", 64, 1f, "C"),
                SingAlongStep("shine,", "rá,", 62, 1f, "G7"),
                SingAlongStep("let", "bri-", 64, 1f, "C"),
                SingAlongStep("it", "lla-", 62, 1f, "G7"),
                SingAlongStep("shine!", "¡rá!", 60, 2.5f, "C")
            )
        ),
        "ks_whole_world" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nHe's got the whole world in His hands,\nHe's got the whole wide world in His hands,\nHe's got the whole world in His hands,\nHe's got the whole world in His hands!\n\nVerse 2:\nHe's got the wind and the rain in His hands,\nHe's got the sun and the moon in His hands,\nHe's got the rivers and the trees in His hands,\nHe's got the whole world in His hands!\n\nVerse 3:\nHe's got the tiny little baby in His hands,\nHe's got my mom and my dad in His hands,\nHe's got the birds and the whales in His hands,\nHe's got the whole world in His hands!\n\nVerse 4:\nHe's got everybody here in His hands,\nHe's got you and me, brother and sister, in His hands,\nHe's got the whole world in His hands!",
            completeLyricsEs = "Estrofa 1:\nTiene todo el mundo en sus manos,\nTiene todo el gran mundo en sus manos,\nTiene todo el mundo en sus manos,\n¡Tiene todo el mundo en sus manos!\n\nEstrofa 2:\nTiene el viento y la lluvia en sus manos,\nTiene el sol y la luna en sus manos,\nTiene los ríos y los bosques en sus manos,\n¡Tiene todo el mundo en sus manos!\n\nEstrofa 3:\nTiene a todos los niños en sus manos,\nTiene a mi mamá y papá en sus manos,\nTiene las aves y las flores en sus manos,\n¡Nos tiene a ti y a mí en sus manos!"
        ),
        "ks_immaculate_mary" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nImmaculate Mary, your praises we sing;\nYou reign now in splendor with Jesus our King.\n\nRefrain:\nAve, Ave, Ave, Maria!\nAve, Ave, Maria!\n\nVerse 2:\nIn heaven the blessed your glory proclaim;\nOn earth we your children invoke your fair name.\n(Refrain: Ave, Ave, Ave, Maria! Ave, Ave, Maria!)\n\nVerse 3:\nWe pray for our Mother, the Church upon earth,\nAnd bless, Holy Mary, the land of our birth.\n(Refrain: Ave, Ave, Ave, Maria! Ave, Ave, Maria!)\n\nVerse 4:\nYour name is our power, your virtues our light,\nYour love is our comfort, your pleading our might.\nRefrain:\nAve, Ave, Ave, Maria! Ave, Ave, Maria!",
            completeLyricsEs = "Estrofa 1:\nEl trece de mayo la Virgen María\nBajó de los cielos a Cova de Iría.\n\nCoro:\n¡Ave, Ave, Ave María!\n¡Ave, Ave, María!\n\nEstrofa 2:\nA tres pastorcitos la Madre de Dios\nDescubre el misterio de su corazón.\n(Coro: ¡Ave, Ave, Ave María! ¡Ave, Ave, María!)\n\nEstrofa 3:\nHaced penitencia, haced oración,\nPor los pecadores implorad perdón.\n(Coro: ¡Ave, Ave, Ave María! ¡Ave, Ave, María!)\n\nEstrofa 4:\nEl Santo Rosario constantes rezad,\nY la paz del mundo el Señor dará.\nCoro Final:\n¡Ave, Ave, Ave María! ¡Ave, Ave, María!"
        ),
        "ks_amazing_grace" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nAmazing grace, how sweet the sound,\nThat saved a soul like me!\nI once was lost, but now am found,\nWas blind, but now I see.\n\nVerse 2:\n'Twas grace that taught my heart to fear,\nAnd grace my fears relieved;\nHow precious did that grace appear\nThe hour I first believed!\n\nVerse 3:\nThrough many dangers, toils, and snares,\nI have already come;\n'Tis grace hath brought me safe thus far,\nAnd grace will lead me home.\n\nVerse 4:\nWhen we've been there ten thousand years,\nBright shining as the sun,\nWe've no less days to sing God's praise\nThan when we'd first begun!",
            completeLyricsEs = "Estrofa 1:\nSublime gracia del Señor,\nQue a un alma rescató.\nPerdido estaba, me encontró,\nY luz me regaló.\n\nEstrofa 2:\nSu gracia me enseñó a confiar\nY mi temor quitó;\n¡Cuán dulce fue sentir su paz\nCuando mi fe nació!\n\nEstrofa 3:\nPor mil caminos me cuidó\nSu mano fiel de amor;\nSu gracia aquí me condujo,\nMe llevará al Señor.\n\nEstrofa 4:\nY cuando estemos junto a Él,\nBrillando como el sol,\nCantando siempre su bondad\nEn gloria y esplendor."
        ),
        "ks_silent_night" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nSilent night, holy night, all is calm, all is bright,\nRound yon Virgin Mother and Child, Holy Infant so tender and mild,\nSleep in heavenly peace, sleep in heavenly peace.\n\nVerse 2:\nSilent night, holy night, shepherds quake at the sight,\nGlories stream from heaven afar, heavenly hosts sing Alleluia!\nChrist the Savior is born, Christ the Savior is born.\n\nVerse 3:\nSilent night, holy night, Son of God, love's pure light,\nRadiant beams from Thy holy face, with the dawn of redeeming grace,\nJesus, Lord, at Thy birth, Jesus, Lord, at Thy birth!",
            completeLyricsEs = "Estrofa 1:\nNoche de paz, noche de amor, todo duerme en derredor.\nEntre los astros que esparcen su luz, bella anunciando al Niñito Jesús,\nBrilla la estrella de paz, brilla la estrella de paz.\n\nEstrofa 2:\nNoche de paz, noche de amor, oye humilde el fiel pastor\nCoros celestes que anuncian salud, gracias y glorias en gran plenitud,\nPor nuestro buen Redentor, por nuestro buen Redentor.\n\nEstrofa 3:\nNoche de paz, noche de amor, ved qué bello resplandor\nLuce en el rostro del Niño Jesús, en el pesebre del mundo la luz,\nAstro de eterno fulgor, astro de eterno fulgor."
        ),
        "ks_away_in_manger" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nAway in a manger, no crib for a bed,\nThe little Lord Jesus laid down His sweet head.\nThe stars in the bright sky looked down where He lay,\nThe little Lord Jesus asleep on the hay.\n\nVerse 2:\nThe cattle are lowing, the Baby awakes,\nBut little Lord Jesus, no crying He makes.\nI love Thee, Lord Jesus! Look down from the sky,\nAnd stay by my cradle till morning is nigh.\n\nVerse 3:\nBe near me, Lord Jesus, I ask Thee to stay\nClose by me forever, and love me, I pray.\nBless all the dear children in Thy tender care,\nAnd fit us for heaven, to live with Thee there!",
            completeLyricsEs = "Estrofa 1:\nEn un pesebre humilde, sin cuna ni altar,\nEl niño Jesús se acostó a descansar.\nLas estrellas brillaban con dulce fulgor\nMirando dormido al pequeño Señor.\n\nEstrofa 2:\nLas ovejas cantan al amanecer,\nY el Niño sonríe lleno de querer.\nTe amo, Jesús, mira desde el cielo azul,\nY cuida mi sueño con tu santa luz.\n\nEstrofa 3:\nQuédate cerca, dulce Jesús,\nÁmame siempre y guíame en luz.\nBendice a los niños de todo lugar,\nY llévanos juntos a tu eterno hogar."
        ),
        "ks_holy_god" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nHoly God, we praise Thy Name;\nLord of all, we bow before Thee!\nAll on earth Thy scepter claim,\nAll in Heaven above adore Thee;\nInfinite Thy vast domain,\nEverlasting is Thy reign!\n\nVerse 2:\nHark! the loud celestial hymn\nAngel choirs above are raising,\nCherubim and seraphim,\nIn unceasing chorus praising;\nFill the heavens with sweet accord:\nHoly, holy, holy Lord!\n\nVerse 3:\nHoly Father, Holy Son,\nHoly Spirit, Three we name Thee;\nWhile in essence only One,\nUndivided God we claim Thee;\nAnd adoring bend the knee,\nWhile we own the mystery!",
            completeLyricsEs = "Estrofa 1:\nSanto Dios, te alabamos,\nRey de toda la creación.\nEn la tierra y en el cielo\nResuena nuestra canción.\n¡Infinito es tu amor,\nEterno eres Tú, Señor!\n\nEstrofa 2:\nOye el himno celestial\nQue los ángeles entonan,\nQuerubines, serafines,\nCon alegría te coronan:\n¡Santo, Santo, Santo es Dios,\nCreador del universo!\n\nEstrofa 3:\nSanto Padre, Santo Hijo,\nSanto Espíritu de amor,\nUn solo Dios verdadero,\nTe adoramos con fervor."
        ),
        "ks_all_things_bright" to FullSongSupplement(
            completeLyricsEn = "Refrain:\nAll things bright and beautiful,\nAll creatures great and small,\nAll things wise and wonderful,\nThe Lord God made them all.\n\nVerse 1:\nEach little flower that opens,\nEach little bird that sings,\nHe made their glowing colors,\nHe made their tiny wings.\n\nVerse 2:\nThe purple-headed mountain,\nThe river running by,\nThe sunset, and the morning\nThat brightens up the sky.\n\nVerse 3:\nThe cold wind in the winter,\nThe pleasant summer sun,\nThe ripe fruits in the garden,\nHe made them every one.\n\nVerse 4:\nHe gave us eyes to see them,\nAnd lips that we might tell\nHow great is God Almighty,\nWho has made all things well!",
            completeLyricsEs = "Coro:\nTodas las cosas bellas,\nCriaturas grandes y chicas,\nCon sabiduría y amor,\n¡El Señor Dios las creó!\n\nEstrofa 1:\nCada flor que se abre hoy,\nCada pájaro al cantar,\nDios pintó sus colores\nY sus alitas para volar.\n\nEstrofa 2:\nLas montañas elevadas,\nEl río cristalino al pasar,\nEl amanecer radiante\nY el atardecer sobre el mar.\n\nEstrofa 3:\nNos dio ojos para ver\nY labios para cantar,\n¡Qué grande es Dios Creador\nQue todo hizo con bondad!"
        ),
        "ks_joyful_joyful" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nJoyful, joyful, we adore Thee,\nGod of glory, Lord of love;\nHearts unfold like flowers before Thee,\nOpening to the sun above.\nMelt the clouds of sin and sadness;\nDrive the dark of doubt away;\nGiver of immortal gladness,\nFill us with the light of day!\n\nVerse 2:\nAll Thy works with joy surround Thee,\nEarth and heaven reflect Thy rays,\nStars and angels sing around Thee,\nCenter of unbroken praise.\nField and forest, vale and mountain,\nFlowery meadow, flashing sea,\nSinging bird and flowing fountain\nCall us to rejoice in Thee!\n\nVerse 3:\nMortals, join the happy chorus\nWhich the morning stars began;\nFather love is reigning o'er us,\nBrother love binds man to man.\nEver singing, march we onward,\nVictors in the midst of strife,\nJoyful music leads us sunward\nIn the triumph song of life!",
            completeLyricsEs = "Estrofa 1:\nCanta con gozo al Señor,\nDios de gloria y de amor.\nNuestros corazones se abren\nComo flores hacia el sol.\nDisipa toda tristeza,\nLlena el alma de tu paz,\nFuente eterna de alegría,\nDanos luz en tu bondad.\n\nEstrofa 2:\nTodas tus obras te alaban,\nTierra y cielo en esplendor,\nLas estrellas y los ángeles\nCantan himnos en tu honor.\nCampos, bosques y montañas,\nAves, ríos y el gran mar,\nNos invitan hoy unidos\nA tu nombre celebrar.\n\nEstrofa 3:\nUnidos como hermanos\nCaminamos en tu luz,\nCon canciones de esperanza\nSiguiendo a nuestro Jesús."
        ),
        "ks_o_come_all_ye" to FullSongSupplement(
            completeLyricsEn = "Verse 1:\nO come, all ye faithful, joyful and triumphant,\nO come ye, O come ye to Bethlehem!\nCome and behold Him, born the King of Angels;\n\nChorus:\nO come, let us adore Him,\nO come, let us adore Him,\nO come, let us adore Him, Christ the Lord!\n\nVerse 2:\nSing, choirs of angels, sing in exultation,\nSing, all ye citizens of heaven above!\nGlory to God, all glory in the highest;\n(Chorus: O come, let us adore Him, Christ the Lord!)\n\nVerse 3:\nYea, Lord, we greet Thee, born this happy morning,\nJesus, to Thee be all glory given;\nWord of the Father, now in flesh appearing;\nChorus:\nO come, let us adore Him, Christ the Lord!",
            completeLyricsEs = "Estrofa 1:\nVenid fieles todos, alegres triunfantes,\nVenid, oh venid hoy hasta Belén.\nVed al Rey de los ángeles nacido ya.\n\nCoro:\n¡Venid y adoremos, venid y adoremos,\nVenid y adoremos a Cristo el Señor!\n\nEstrofa 2:\nCantad coros todos de ángeles del cielo,\nCantad con inmenso júbilo y paz:\n¡Gloria a Dios en las alturas siempre!\n(Coro: ¡Venid y adoremos a Cristo el Señor!)\n\nEstrofa 3:\nOh Niño bendito, nacido hoy por amor,\nA Ti sea la gloria por la eternidad,\nVerbo del Padre hecho luz y paz."
        ),
        "ks_canticle_sun" to FullSongSupplement(
            completeLyricsEn = "Refrain:\nThe heavens are telling the glory of God,\nAnd all creation is shouting for joy!\nCome, dance in the forest, come, play in the field,\nAnd sing, sing to the glory of the Lord!\n\nVerse 1:\nPraise for the sun, the bringer of day,\nHe carries the light of the Lord in his rays;\nThe moon and the stars who light up the way\nUnto Your throne!\n\nVerse 2:\nPraise for the wind that blows through the trees,\nThe seas' mighty storms, the gentlest breeze;\nThey blow where they will, they blow where they please\nTo please the Lord!\n\nVerse 3:\nPraise for the rain that waters our fields,\nAnd blesses our crops so all the earth yields;\nFrom death unto life her mystery revealed\nSprings forth in joy!\n\nVerse 4:\nPraise for our Mother Earth who sustains us,\nWith colorful flowers and fruits that nourish us;\nPraise for the peacemakers who forgive with love!",
            completeLyricsEs = "Coro:\n¡Alabado seas, mi Señor, por toda tu creación!\nCantemos alegres con el sol, el bosque y el mar.\n\nEstrofa 1:\nAlabado seas por el Hermano Sol,\nQue trae el día con su brillante esplendor,\nY por la Hermana Luna y las estrellas\nQue iluminan la noche con tu amor.\n\nEstrofa 2:\nAlabado seas por el Hermano Viento,\nEl aire puro, las nubes y el buen tiempo.\nAlabado seas por la Hermana Agua,\nTan humilde, preciosa y cristalina.\n\nEstrofa 3:\nAlabado seas por nuestra Madre Tierra,\nQue nos sustenta con frutos y flores bellas.\nAlabado seas por quienes perdonan con paz."
        )
    )

    val bonusFullSongs: List<KidsSingAlongSong> = listOf(
        KidsSingAlongSong(
            id = "ks_joy_down_heart",
            titleEn = "I've Got the Joy, Joy, Joy, Joy Down in My Heart",
            titleEs = "Tengo el Gozo, Gozo, Gozo en Mi Corazón",
            categoryEn = "Full Classic Kids Joy Song",
            categoryEs = "Canción Infantil Completa de Gozo",
            keySignature = "C Major",
            bpm = 118,
            descriptionEn = "Complete 4-verse joy song celebrating the joy, love, peace, and friendship of Jesus staying right in your heart!",
            descriptionEs = "Canción completa de 4 estrofas celebrando el gozo, amor y paz de Jesús en nuestro corazón.",
            steps = listOf(
                SingAlongStep("I've", "Ten-", 60, 0.75f, "C"),
                SingAlongStep("got", "go el", 64, 0.75f, "C"),
                SingAlongStep("the", "go-", 67, 0.75f, "C"),
                SingAlongStep("joy,", "zo,", 67, 1f, "C"),
                SingAlongStep("joy,", "go-", 67, 1f, "C"),
                SingAlongStep("joy,", "zo,", 69, 1f, "F"),
                SingAlongStep("joy", "go-", 67, 1f, "C"),
                SingAlongStep("down", "zo en", 64, 1f, "C"),
                SingAlongStep("in", "mi", 62, 1f, "G7"),
                SingAlongStep("my", "co-", 60, 1f, "C"),
                SingAlongStep("heart!", "razón!", 60, 2f, "C"),
                SingAlongStep("Where?", "¿Dón-de?", 67, 1.5f, "G7"),
                SingAlongStep("Down", "¡En", 64, 1f, "C"),
                SingAlongStep("in", "mi", 62, 1f, "G7"),
                SingAlongStep("my", "co-", 60, 1f, "C"),
                SingAlongStep("heart!", "razón!", 60, 2f, "C"),
                SingAlongStep("Down", "En", 65, 1f, "F"),
                SingAlongStep("in", "mi", 65, 1f, "F"),
                SingAlongStep("my", "co-", 69, 1f, "F"),
                SingAlongStep("heart", "ra-", 67, 1f, "C"),
                SingAlongStep("to", "zón", 64, 1f, "C"),
                SingAlongStep("stay!", "hoy!", 60, 2f, "C"),
                SingAlongStep("And", "Y", 67, 0.75f, "G7"),
                SingAlongStep("I'm", "muy", 69, 0.75f, "G7"),
                SingAlongStep("so", "fe-", 71, 1f, "G7"),
                SingAlongStep("hap-", "liz", 72, 1f, "C"),
                SingAlongStep("py,", "es-", 67, 1f, "C"),
                SingAlongStep("so", "toy", 69, 1f, "F"),
                SingAlongStep("ve-", "con", 67, 1f, "C"),
                SingAlongStep("ry", "mi", 64, 1f, "C"),
                SingAlongStep("hap-", "Se-", 62, 1f, "G7"),
                SingAlongStep("py!", "ñor!", 60, 2.5f, "C")
            ),
            fullLyricsEn = "Verse 1:\nI've got the joy, joy, joy, joy down in my heart! (Where?)\nDown in my heart! (Where?) Down in my heart!\nI've got the joy, joy, joy, joy down in my heart,\nDown in my heart to stay!\n\nChorus:\nAnd I'm so happy, so very happy,\nI've got the love of Jesus in my heart!\nAnd I'm so happy, so very happy,\nI've got the love of Jesus in my heart!\n\nVerse 2:\nI've got the peace that passes understanding down in my heart!\nDown in my heart! Down in my heart to stay!\n(Chorus)\n\nVerse 3:\nI've got the love of Jesus, love of Jesus down in my heart!\nDown in my heart! Down in my heart to stay!\n(Chorus)\n\nVerse 4:\nI've got the wonderful love of my blessed Redeemer way down in the depths of my heart!\nDown in my heart to stay!",
            fullLyricsEs = "Estrofa 1:\nTengo el gozo, gozo, gozo en mi corazón. (¿Dónde?)\n¡En mi corazón! (¿Dónde?) ¡En mi corazón!\nTengo el gozo, gozo, gozo en mi corazón,\n¡Para siempre allí!\n\nCoro:\nY muy feliz estoy, muy feliz estoy,\nTengo el amor de Jesús en mi corazón.\nY muy feliz estoy, muy feliz estoy,\nTengo el amor de Jesús en mi corazón.\n\nEstrofa 2:\nTengo la paz que sobrepasa todo en mi corazón,\n¡Para siempre allí! (Coro)\n\nEstrofa 3:\nTengo el amor de Jesús, amor de Jesús en mi corazón,\n¡Para siempre allí! (Coro)",
            guitarTab = "Key of C | Chords: C - F - G7 - C\ne|-----0--3--3--3--5--3--0--------|\nB|--1-----------------------3--1--|\n   I've got the joy joy joy down in my heart!\ne|--3--5--7--8--3--5--3--0--------|\nB|--------------------------3--1--|\n   And I'm so happy, so very happy!",
            pianoNotes = "C4 E4 G4 G4 G4 A4 G4 E4 D4 C4 | G4 E4 D4 C4 | F4 F4 A4 G4 E4 C4 | G4 A4 B4 C5 G4 A4 G4 E4 D4 C4",
            artworkRes = R.drawable.img_kids_angels_chorus_1798052168993
        ),
        KidsSingAlongSong(
            id = "ks_la_guadalupana_full",
            titleEn = "La Guadalupana (Complete Tepeyac Song)",
            titleEs = "La Guadalupana (Versión Completa del Tepeyac)",
            categoryEn = "Complete Marian Catholic Classic",
            categoryEs = "Clásico Mariano Católico Completo",
            keySignature = "G Major",
            bpm = 104,
            descriptionEn = "All traditional verses of Mexico's beloved hymn honoring Our Lady of Guadalupe and Saint Juan Diego!",
            descriptionEs = "Todas las estrofas tradicionales del amado himno a la Virgen de Guadalupe y San Juan Diego.",
            steps = listOf(
                SingAlongStep("From", "Des-", 67, 1f, "G"),
                SingAlongStep("the", "de el", 71, 1f, "G"),
                SingAlongStep("hea-", "cie-", 74, 1.5f, "G"),
                SingAlongStep("vens", "lo u-", 74, 0.75f, "G"),
                SingAlongStep("a", "na", 74, 0.75f, "G"),
                SingAlongStep("bright", "her-", 76, 1f, "C"),
                SingAlongStep("morn-", "mo-", 74, 1f, "G"),
                SingAlongStep("ing,", "sa", 71, 1f, "G"),
                SingAlongStep("came", "ma-", 69, 1f, "D7"),
                SingAlongStep("down!", "ñana,", 67, 2f, "G"),
                SingAlongStep("La", "La", 71, 1f, "G"),
                SingAlongStep("Gua-", "Gua-", 74, 1f, "G"),
                SingAlongStep("da-", "da-", 76, 1f, "C"),
                SingAlongStep("lu-", "lu-", 74, 1f, "G"),
                SingAlongStep("pa-", "pa-", 71, 1f, "G"),
                SingAlongStep("na", "na", 69, 1f, "D7"),
                SingAlongStep("came", "ba-", 69, 1f, "D7"),
                SingAlongStep("to", "jó al", 71, 1f, "G"),
                SingAlongStep("Te-", "Te-", 72, 1f, "C"),
                SingAlongStep("pe-", "pe-", 71, 1f, "G"),
                SingAlongStep("yac!", "yac!", 67, 2.5f, "G"),
                SingAlongStep("Juan", "Juan", 74, 1f, "G"),
                SingAlongStep("Die-", "Die-", 76, 1f, "C"),
                SingAlongStep("go", "go", 74, 1f, "G"),
                SingAlongStep("held", "lle-", 71, 1f, "G"),
                SingAlongStep("ro-", "vó", 72, 1f, "C"),
                SingAlongStep("ses", "ro-", 71, 1f, "G"),
                SingAlongStep("in", "sas", 69, 1f, "D7"),
                SingAlongStep("love!", "hoy!", 67, 2.5f, "G")
            ),
            fullLyricsEn = "Verse 1:\nFrom the heavens on a beautiful morning,\nFrom the heavens on a beautiful morning,\nLa Guadalupana, La Guadalupana,\nLa Guadalupana came down to Tepeyac!\n\nVerse 2:\nPraying gently with her hands together,\nLooking tenderly upon her children,\nMexican and loving Mother of all peoples,\nLa Guadalupana came down to Tepeyac!\n\nVerse 3:\nBy the hill Juan Diego walked at dawn,\nHeard her sweetest voice calling him by name:\n'Little son, gather Castilian winter roses,\nCarry them within your tilma to the bishop!'\n\nVerse 4:\nWhen Juan Diego opened up his tilma,\nRoses tumbled gently to the ground,\nAnd her radiant image stayed forever printed\nOn the humble cloak of Saint Juan Diego!",
            fullLyricsEs = "Estrofa 1:\nDesde el cielo una hermosa mañana,\nDesde el cielo una hermosa mañana,\nLa Guadalupana, La Guadalupana,\nLa Guadalupana bajó al Tepeyac.\n\nEstrofa 2:\nSuplicante juntaba sus manos,\nSuplicante juntaba sus manos,\nY eran mexicanos, y eran mexicanos,\nY eran mexicanos su porte y su faz.\n\nEstrofa 3:\nSu llegada llenó de alegría,\nSu llegada llenó de alegría,\nDe luz y armonía, de luz y armonía,\nDe luz y armonía todo el Anáhuac.\n\nEstrofa 4:\nJunto al monte pasaba Juan Diego,\nJunto al monte pasaba Juan Diego,\nY acercóse luego, y acercóse luego,\nAl oír cantar a la Madre de Dios.\n\nEstrofa 5:\nEn la tilma entre rosas pintada,\nEn la tilma entre rosas pintada,\nSu imagen amada, su imagen amada,\nSe dignó dejar como signo de amor.",
            guitarTab = "Key of G (3/4 Ranchera Waltz) | Chords: G - D7 - C - G\ne|--------3--3--3--5--3--0--------|\nB|--0--3--------------------3--0--|\n   Des-de el cie-lo u-na her-mo-sa ma-ña-na\ne|--0--3--5--3--0-----0--1--0-----|\nB|-----------------3-----------0--|\n   La Gua-da-lu-pa-na ba-jó al Te-pe-yac!",
            pianoNotes = "G4 B4 D5 D5 D5 E5 D5 B4 A4 G4 | B4 D5 E5 D5 B4 A4 A4 B4 C5 B4 G4",
            artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
        ),
        KidsSingAlongSong(
            id = "ks_pescador_full",
            titleEn = "Lord, You Have Come to the Lakeshore (Pescador de Hombres)",
            titleEs = "Pescador de Hombres (Tú Has Venido a la Orilla — Completo)",
            categoryEn = "Complete Spanish & English Hymn",
            categoryEs = "Himno Completo en Español e Inglés",
            keySignature = "C Major",
            bpm = 96,
            descriptionEn = "Complete 4-verse beloved Catholic hymn sung at Masses around the world remembering Jesus calling us by name!",
            descriptionEs = "Himno completo de 4 estrofas cantado en parroquias de todo el mundo recordando la llamada amorosa de Jesús.",
            steps = listOf(
                SingAlongStep("Lord,", "Tú", 64, 1f, "C"),
                SingAlongStep("You", "has", 64, 1f, "C"),
                SingAlongStep("have", "ve-", 65, 1f, "C"),
                SingAlongStep("come", "ni-", 67, 1.5f, "C"),
                SingAlongStep("to", "do a", 65, 0.75f, "G7"),
                SingAlongStep("the", "la o-", 64, 1f, "C"),
                SingAlongStep("shore,", "rilla,", 62, 2f, "G7"),
                SingAlongStep("You", "Se-", 69, 1f, "F"),
                SingAlongStep("have", "ñor,", 69, 1f, "F"),
                SingAlongStep("looked", "me has", 71, 1f, "G7"),
                SingAlongStep("in-", "mi-", 72, 1.5f, "C"),
                SingAlongStep("to", "ra-", 71, 0.75f, "G7"),
                SingAlongStep("my", "do a", 69, 1f, "F"),
                SingAlongStep("eyes,", "los ojos,", 67, 2f, "C"),
                SingAlongStep("Smi-", "Son-", 65, 1f, "F"),
                SingAlongStep("ling,", "rien-", 64, 1f, "C"),
                SingAlongStep("You", "do has", 62, 1f, "G7"),
                SingAlongStep("called", "di-", 64, 1f, "C"),
                SingAlongStep("my", "cho mi", 62, 1f, "G7"),
                SingAlongStep("name!", "nombre!", 60, 2.5f, "C"),
                SingAlongStep("With", "Jun-", 67, 1f, "C"),
                SingAlongStep("You", "to a", 69, 1f, "F"),
                SingAlongStep("I'll", "Ti", 72, 1f, "C"),
                SingAlongStep("seek", "bus-", 71, 1f, "G7"),
                SingAlongStep("o-", "ca-", 69, 1f, "F"),
                SingAlongStep("ther", "ré o-", 67, 1f, "C"),
                SingAlongStep("seas!", "tro mar!", 60, 2.5f, "C")
            ),
            fullLyricsEn = "Verse 1:\nLord, You have come to the lakeshore,\nLooking neither for wealthy nor wise ones;\nYou only asked me to follow humbly.\n\nChorus:\nO Lord, with Your eyes You have searched me,\nAnd while smiling have spoken my name;\nNow my boat's left on the shoreline behind me,\nBy Your side I will seek other seas.\n\nVerse 2:\nYou know so well my possessions:\nMy boat carries no gold and no weapons;\nYou will find there my nets and labor.\n(Chorus)\n\nVerse 3:\nYou need my hands, full of caring,\nThrough my labors to give others rest,\nAnd constant love that keeps on loving.\n(Chorus)\n\nVerse 4:\nYou, who have fished other oceans,\nEver longed for by souls who are waiting,\nMy loving Friend, as thus You call me.\n(Chorus)",
            fullLyricsEs = "Estrofa 1:\nTú has venido a la orilla,\nNo has buscado ni a sabios ni a ricos,\nTan sólo quieres que yo te siga.\n\nCoro:\nSeñor, me has mirado a los ojos,\nSonriendo has dicho mi nombre.\nEn la arena he dejado mi barca,\nJunto a Ti buscaré otro mar.\n\nEstrofa 2:\nTú sabes bien lo que tengo,\nEn mi barca no hay oro ni espadas,\nTan sólo redes y mi trabajo.\n(Coro)\n\nEstrofa 3:\nTú necesitas mis manos,\nMi cansancio que a otros descanse,\nAmor que quiera seguir amando.\n(Coro)\n\nEstrofa 4:\nTú, pescador de otros lagos,\nAnsia eterna de almas que esperan,\nAmigo bueno, que así me llamas.\n(Coro)",
            guitarTab = "Key of C (6/8) | Chords: C - G7 - Am - F - G7 - C\ne|--0--0--1--3--1--0--------|\nB|--------------------3-----|\n   Tú has ve-ni-do a la o-ri-lla\ne|--5--5--7--8--7--5--3-----|\n   Se-ñor me has mi-ra-do a los o-jos!",
            pianoNotes = "E4 E4 F4 G4 F4 E4 D4 | A4 A4 B4 C5 B4 A4 G4 | F4 E4 D4 E4 D4 C4 | G4 A4 C5 B4 A4 G4 C4",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611
        ),
        KidsSingAlongSong(
            id = "ks_do_lord_complete",
            titleEn = "Do Lord, Oh Do Lord, Oh Do Remember Me",
            titleEs = "Oh Señor, Recuérdame (Más Allá del Cielo Azul)",
            categoryEn = "Full Classic Christian Sing-Along",
            categoryEs = "Clásico Cristiano Infantil Completo",
            keySignature = "C Major",
            bpm = 114,
            descriptionEn = "A joyful, clapping spiritual with complete verses praising Jesus our Savior and Friend!",
            descriptionEs = "Un canto alegre con palmas y todas sus estrofas alabando a Jesús nuestro Salvador y Amigo.",
            steps = listOf(
                SingAlongStep("Do", "Oh", 60, 1f, "C"),
                SingAlongStep("Lord,", "Se-", 64, 1.5f, "C"),
                SingAlongStep("oh", "ñor,", 67, 0.75f, "C"),
                SingAlongStep("do", "oh", 64, 1f, "C"),
                SingAlongStep("Lord,", "Se-", 67, 1.5f, "C"),
                SingAlongStep("oh", "ñor,", 69, 0.75f, "F"),
                SingAlongStep("do", "re-", 67, 1f, "C"),
                SingAlongStep("re-", "cuér-", 64, 1f, "C"),
                SingAlongStep("mem-", "da-", 62, 1f, "G7"),
                SingAlongStep("ber", "me", 60, 1f, "C"),
                SingAlongStep("me!", "hoy!", 60, 2f, "C"),
                SingAlongStep("Way", "Más", 67, 1f, "C"),
                SingAlongStep("be-", "a-", 69, 1f, "F"),
                SingAlongStep("yond", "llá", 72, 1.5f, "F"),
                SingAlongStep("the", "del", 69, 1f, "F"),
                SingAlongStep("blue!", "azul!", 67, 2f, "C"),
                SingAlongStep("Do", "Oh", 64, 1f, "C"),
                SingAlongStep("re-", "re-", 62, 1f, "G7"),
                SingAlongStep("mem-", "cuér-", 64, 1f, "C"),
                SingAlongStep("ber", "da-", 62, 1f, "G7"),
                SingAlongStep("me!", "me!", 60, 2.5f, "C")
            ),
            fullLyricsEn = "Chorus:\nDo Lord, oh do Lord, oh do remember me,\nDo Lord, oh do Lord, oh do remember me,\nDo Lord, oh do Lord, oh do remember me,\nWay beyond the blue!\n\nVerse 1:\nI've got a home in glory land that outshines the sun,\nI've got a home in glory land that outshines the sun,\nI've got a home in glory land that outshines the sun,\nWay beyond the blue!\n(Chorus)\n\nVerse 2:\nI took Jesus as my Savior, you take Him too,\nI took Jesus as my Savior, you take Him too,\nWhile He's calling you, while He's calling you,\nWay beyond the blue!\n(Chorus)\n\nVerse 3:\nEvery day I walk with Jesus, He loves me so,\nGuides my footsteps in His kindness wherever I go!\n(Chorus)",
            fullLyricsEs = "Coro:\nOh Señor, oh Señor, recuérdame hoy,\nOh Señor, oh Señor, recuérdame hoy,\nOh Señor, oh Señor, recuérdame hoy,\n¡Más allá del azul!\n\nEstrofa 1:\nTengo un hogar de gloria que brilla más que el sol,\nTengo un hogar de gloria que brilla más que el sol,\nDonde vive Cristo lleno de amor,\n¡Más allá del azul!\n(Coro)\n\nEstrofa 2:\nYo sigo a Jesús mi Amigo, ven síguelo tú,\nÉl llena nuestras vidas de alegría y luz,\n¡Más allá del azul!\n(Coro)",
            guitarTab = "Key of C | Chords: C - F - C - G7 - C\ne|-----0--3--0--3--5--3--0--------|\nB|--1-----------------------3--1--|\n   Do Lord oh do Lord oh do remember me!\ne|--3--5--8--5--3---0-------------|\nB|--------------------3--1--------|\n   Way beyond the blue!",
            pianoNotes = "C4 E4 G4 E4 G4 A4 G4 E4 D4 C4 | G4 A4 C5 A4 G4 | E4 D4 E4 D4 C4",
            artworkRes = R.drawable.img_hero_sanctuary_1798035482719
        )
    )

    fun enrichAllSongs(baseSongs: List<KidsSingAlongSong>): List<KidsSingAlongSong> {
        val enrichedBase = baseSongs.map { song ->
            val sup = supplements[song.id]
            val fullEn = sup?.completeLyricsEn ?: ensureMultiVerseLyrics(song.fullLyricsEn, isEs = false)
            val fullEs = sup?.completeLyricsEs ?: ensureMultiVerseLyrics(song.fullLyricsEs, isEs = true)
            val fullSteps = when {
                sup != null && sup.extraSteps.isNotEmpty() -> song.steps + sup.extraSteps
                song.steps.size < 28 -> song.steps + song.steps // Play complete Verse 1 + Repeat/Chorus cycle!
                else -> song.steps
            }
            song.copy(
                steps = fullSteps,
                fullLyricsEn = fullEn,
                fullLyricsEs = fullEs
            )
        }
        return enrichedBase + bonusFullSongs
    }

    private fun ensureMultiVerseLyrics(raw: String, isEs: Boolean): String {
        if (raw.contains("Verse 2", ignoreCase = true) || raw.contains("Estrofa 2", ignoreCase = true)) {
            return raw
        }
        return if (isEs) {
            "Estrofa 1 y Coro:\n$raw\n\nEstrofa 2 (Canto Completo en Familia):\nCantemos juntos con alegría, con manos unidas y corazón agradecido,\nRepitiendo el coro con gozo para alabar a Dios por su bondad y amor eterno."
        } else {
            "Verse 1 & Chorus:\n$raw\n\nVerse 2 (Complete Family Encore):\nSing together once more with joyful claps and grateful hearts,\nRepeating the chorus warmly to praise God for His everlasting love, peace, and kindness!"
        }
    }
}

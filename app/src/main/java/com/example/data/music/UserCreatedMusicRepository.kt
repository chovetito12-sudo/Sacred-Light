package com.example.data.music

import android.content.Context
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

data class UserCreatedSong(
    val id: String,
    val title: String,
    val composerName: String = "My Composition",
    val lyrics: String = "",
    val instrument: String = MidiInstrument.ACOUSTIC_GUITAR.name,
    val secondaryInstruments: List<String> = emptyList(),
    val bpm: Int = 98,
    val keySignature: String = "C Major",
    val chordsLine: String = "C - G - Am - F",
    val tablature: String = "",
    val melodyNotes: String = "C4 E4 G4 A4 G4 E4 D4 C4",
    val sourceType: String = SOURCE_CREATED,
    val sharedPostId: String? = null,
    val savedAtEpochMs: Long = System.currentTimeMillis(),
    val arrangementJson: String = ""
) {
    fun primaryMidiInstrument(): MidiInstrument =
        MidiInstrument.entries.firstOrNull { it.name == instrument } ?: MidiInstrument.ACOUSTIC_GUITAR

    fun ensembleInstruments(): List<MidiInstrument> =
        secondaryInstruments.mapNotNull { code -> MidiInstrument.entries.firstOrNull { it.name == code } }
            .filter { it != primaryMidiInstrument() }
            .distinct()

    companion object {
        const val SOURCE_CREATED = "CREATED"
        const val SOURCE_DOWNLOADED = "DOWNLOADED"
    }
}

data class SongStarterTemplate(
    val id: String,
    val labelEn: String,
    val labelEs: String,
    val titleEn: String,
    val titleEs: String,
    val keySignature: String,
    val bpm: Int,
    val instrument: MidiInstrument,
    val chordsLine: String,
    val melodyNotes: String,
    val lyricsEn: String,
    val lyricsEs: String
)

/**
 * 100% offline app-private repository for user-created songs AND community songs downloaded
 * from the Faith Message Board. Zero broad storage permissions required (uses context.filesDir).
 */
object UserCreatedMusicRepository {

    private const val FILE_NAME = "user_created_songs_v1.json"

    private val _songs = MutableStateFlow<List<UserCreatedSong>>(emptyList())
    val songs: StateFlow<List<UserCreatedSong>> = _songs.asStateFlow()

    @Volatile
    private var loadedOnce = false

    val starterTemplates: List<SongStarterTemplate> = listOf(
        SongStarterTemplate(
            id = "tpl_psalm_peace",
            labelEn = "Peaceful Psalm",
            labelEs = "Salmo de Paz",
            titleEn = "Song of Still Waters",
            titleEs = "Canto de Aguas Tranquilas",
            keySignature = "C Major",
            bpm = 92,
            instrument = MidiInstrument.CELESTIAL_HARP,
            chordsLine = "C - F - G7 - C - Am - Dm - G - C",
            melodyNotes = "C4 E4 G4 A4 G4 E4 F4 D4 C4 | G4 A4 C5 B4 A4 G4 E4 C4",
            lyricsEn = "Verse 1:\nBy quiet streams You guide my soul,\nYour gentle mercy makes me whole.\n\nChorus:\nSing praise to God, our Light and Peace,\nWhose tender love will never cease!",
            lyricsEs = "Estrofa 1:\nJunto a aguas calmas guías mi ser,\nTu dulce gracia me hace renacer.\n\nCoro:\n¡Cantemos gloria al Dios de paz,\nSu tierno amor no acabará jamás!"
        ),
        SongStarterTemplate(
            id = "tpl_joyful_acoustic",
            labelEn = "Joyful Acoustic Praise",
            labelEs = "Alabanza Acústica Alegre",
            titleEn = "Morning Sunlight Hymn",
            titleEs = "Himno de la Luz Matutina",
            keySignature = "G Major",
            bpm = 112,
            instrument = MidiInstrument.ACOUSTIC_GUITAR,
            chordsLine = "G - D - Em - C - G - D7 - G",
            melodyNotes = "G4 B4 D5 E5 D5 B4 A4 G4 | B4 D5 G5 E5 D5 B4 A4 G4",
            lyricsEn = "Verse 1:\nWake with the birds to greet the day,\nWalk in the light of Jesus' way.\n\nChorus:\nAlleluia, grateful and free,\nCreation sings Your majesty!",
            lyricsEs = "Estrofa 1:\nCon las aves saludo el nuevo sol,\nCamino alegre en tu resplandor.\n\nCoro:\n¡Aleluya, con gratitud y amor,\nToda la tierra canta al Creador!"
        ),
        SongStarterTemplate(
            id = "tpl_marian_lullaby",
            labelEn = "Gentle Marian Hymn",
            labelEs = "Canto Mariano Suave",
            titleEn = "Roses of Tepeyac",
            titleEs = "Rosas del Tepeyac",
            keySignature = "F Major",
            bpm = 86,
            instrument = MidiInstrument.GRAND_PIANO,
            chordsLine = "F - Bb - C7 - F - Dm - Gm - C7 - F",
            melodyNotes = "F4 A4 C5 D5 C5 A4 G4 F4 | A4 C5 D5 C5 Bb4 A4 G4 F4",
            lyricsEn = "Verse 1:\nMother of tenderness, star of the dawn,\nHold every child when shadows are long.\n\nChorus:\nAve Maria, gentle and bright,\nLead us to Jesus, the World's True Light.",
            lyricsEs = "Estrofa 1:\nMadre de ternura, estrella del alba,\nAbraza a tus hijos y llena de calma.\n\nCoro:\nAve María, llena de luz,\nGuía nuestros pasos hacia Jesús."
        )
    )

    private fun storageFile(context: Context): File = File(context.applicationContext.filesDir, FILE_NAME)

    fun ensureLoaded(context: Context): List<UserCreatedSong> {
        if (!loadedOnce) {
            val file = storageFile(context)
            val parsed = if (file.exists()) {
                runCatching { parseSongsJson(file.readText()) }.getOrDefault(emptyList())
            } else {
                emptyList()
            }
            _songs.value = parsed
            loadedOnce = true
        }
        return _songs.value
    }

    private fun persist(context: Context, list: List<UserCreatedSong>) {
        _songs.value = list
        loadedOnce = true
        runCatching {
            storageFile(context).writeText(serializeSongsJson(list))
        }
    }

    fun saveSong(context: Context, song: UserCreatedSong): List<UserCreatedSong> {
        val current = ensureLoaded(context)
        val updated = listOf(song) + current.filterNot { it.id == song.id }
        persist(context, updated)
        return updated
    }

    fun deleteSong(context: Context, songId: String): List<UserCreatedSong> {
        val current = ensureLoaded(context)
        val updated = current.filterNot { it.id == songId }
        persist(context, updated)
        return updated
    }

    fun isSharedSongDownloaded(sharedPostId: String): Boolean {
        return _songs.value.any { it.sharedPostId == sharedPostId }
    }

    fun downloadSharedSongToApp(
        context: Context,
        postId: String,
        title: String,
        authorName: String,
        lyrics: String,
        instrument: String,
        secondaryInstruments: List<String>,
        bpm: Int,
        keySignature: String,
        chordsLine: String,
        tablature: String,
        melodyNotes: String
    ): UserCreatedSong {
        val current = ensureLoaded(context)
        val existing = current.firstOrNull { it.sharedPostId == postId }
        val song = UserCreatedSong(
            id = existing?.id ?: "dl_${postId.take(24)}_${System.currentTimeMillis()}",
            title = title.trim(),
            composerName = authorName.trim().ifBlank { "Community Musician" },
            lyrics = lyrics.trim(),
            instrument = instrument,
            secondaryInstruments = secondaryInstruments,
            bpm = bpm.coerceIn(50, 180),
            keySignature = keySignature.ifBlank { "C Major" },
            chordsLine = chordsLine.trim(),
            tablature = tablature.trim(),
            melodyNotes = melodyNotes.trim(),
            sourceType = UserCreatedSong.SOURCE_DOWNLOADED,
            sharedPostId = postId,
            savedAtEpochMs = System.currentTimeMillis()
        )
        val updated = listOf(song) + current.filterNot { it.id == song.id || it.sharedPostId == postId }
        persist(context, updated)
        return song
    }

    /**
     * Converts any playable note sequence (e.g. "C4 E4 G4 A4 G4 E4 D4 C4") and chord line
     * into authentic 6-string standard guitar tablature (e-B-G-D-A-E) with accurate fret positions.
     */
    fun autoGenerateGuitarTabFromNotesAndChords(
        melodyNotes: String,
        chordsLine: String,
        keySignature: String = "C Major"
    ): String {
        val events = MidiSynthPlayer.parseNoteStringToMidi(melodyNotes).filter { it.midiNote > 0 }
        // Standard guitar open string MIDI numbers: e(64), B(59), G(55), D(50), A(45), E(40)
        val stringNames = listOf("e", "B", "G", "D", "A", "E")
        val openMidi = listOf(64, 59, 55, 50, 45, 40)

        if (events.isEmpty()) {
            return buildString {
                appendLine("Key: $keySignature | Chords: ${chordsLine.ifBlank { "C - G - Am - F" }}")
                appendLine("e|--0--1--3--5--3--1--0--|")
                appendLine("B|--1--1--0--1--0--1--1--|")
                appendLine("G|--0--2--0--2--0--2--0--|")
                appendLine("D|--2--3--0--2--0--3--2--|")
                appendLine("A|--3-----2--0--2-----3--|")
                append("E|--------3-----3--------|")
            }
        }

        val chunks = events.chunked(16)
        return buildString {
            appendLine("Key: $keySignature | Chords: ${chordsLine.ifBlank { "C - G - Am - F" }}")
            chunks.forEachIndexed { chunkIdx, chunk ->
                if (chunks.size > 1) {
                    appendLine("[Part ${chunkIdx + 1}]")
                }
                val lines = Array(6) { idx -> StringBuilder("${stringNames[idx]}|--") }
                chunk.forEachIndexed { noteIdx, ev ->
                    var note = ev.midiNote
                    while (note > 76) note -= 12
                    while (note < 40) note += 12
                    var chosenString = 0
                    var chosenFret = 0
                    for (s in 0 until 6) {
                        val fret = note - openMidi[s]
                        if (fret in 0..12) {
                            chosenString = s
                            chosenFret = fret
                            break
                        }
                    }
                    val fretStr = chosenFret.toString().padEnd(2, '-')
                    for (s in 0 until 6) {
                        if (s == chosenString) {
                            lines[s].append(fretStr).append("-")
                        } else {
                            lines[s].append("---")
                        }
                        if (noteIdx == 7 && chunk.size > 8) {
                            lines[s].append("|--")
                        }
                    }
                }
                for (s in 0 until 6) {
                    append(lines[s].toString()).append("|")
                    if (s < 5 || chunkIdx < chunks.lastIndex) appendLine()
                }
            }
        }
    }

    fun serializeSongsJson(songs: List<UserCreatedSong>): String {
        val arr = JSONArray()
        songs.forEach { s ->
            val secArr = JSONArray()
            s.secondaryInstruments.forEach { secArr.put(it) }
            val obj = JSONObject()
                .put("id", s.id)
                .put("title", s.title)
                .put("composerName", s.composerName)
                .put("lyrics", s.lyrics)
                .put("instrument", s.instrument)
                .put("secondaryInstruments", secArr)
                .put("bpm", s.bpm)
                .put("keySignature", s.keySignature)
                .put("chordsLine", s.chordsLine)
                .put("tablature", s.tablature)
                .put("melodyNotes", s.melodyNotes)
                .put("sourceType", s.sourceType)
                .put("savedAtEpochMs", s.savedAtEpochMs)
            if (s.sharedPostId != null) {
                obj.put("sharedPostId", s.sharedPostId)
            }
            if (s.arrangementJson.isNotBlank()) {
                obj.put("arrangementJson", s.arrangementJson)
            }
            arr.put(obj)
        }
        return arr.toString()
    }

    fun parseSongsJson(raw: String): List<UserCreatedSong> {
        if (raw.isBlank()) return emptyList()
        val arr = JSONArray(raw)
        val out = mutableListOf<UserCreatedSong>()
        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val secList = mutableListOf<String>()
            val secArr = o.optJSONArray("secondaryInstruments")
            if (secArr != null) {
                for (j in 0 until secArr.length()) {
                    val v = secArr.optString(j)
                    if (v.isNotBlank()) secList.add(v)
                }
            }
            val sharedId = if (o.has("sharedPostId") && !o.isNull("sharedPostId")) {
                o.optString("sharedPostId").takeIf { it.isNotBlank() }
            } else {
                null
            }
            out.add(
                UserCreatedSong(
                    id = o.optString("id", "song_$i"),
                    title = o.optString("title", "Untitled Song"),
                    composerName = o.optString("composerName", "My Composition"),
                    lyrics = o.optString("lyrics", ""),
                    instrument = o.optString("instrument", MidiInstrument.ACOUSTIC_GUITAR.name),
                    secondaryInstruments = secList,
                    bpm = o.optInt("bpm", 98).coerceIn(50, 180),
                    keySignature = o.optString("keySignature", "C Major"),
                    chordsLine = o.optString("chordsLine", "C - G - Am - F"),
                    tablature = o.optString("tablature", ""),
                    melodyNotes = o.optString("melodyNotes", "C4 E4 G4 A4 G4 E4 D4 C4"),
                    sourceType = o.optString("sourceType", UserCreatedSong.SOURCE_CREATED),
                    sharedPostId = sharedId,
                    savedAtEpochMs = o.optLong("savedAtEpochMs", 0L),
                    arrangementJson = o.optString("arrangementJson", "")
                )
            )
        }
        return out
    }
}

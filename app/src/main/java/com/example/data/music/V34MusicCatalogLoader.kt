package com.example.data.music

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

data class RealChoirTrack52(
    val id: String,
    val title: String,
    val composer: String,
    val ensemble: String,
    val category: String,
    val duration: String,
    val streamUrl: String,
    val sourcesCount: Int
)

data class V34HymnRecord(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val composerAndEra: String,
    val categoryEn: String,
    val categoryEs: String,
    val reflectionEn: String,
    val reflectionEs: String,
    val fullLyrics: String,
    val publicAccessSource: String,
    val publicAccessUrl: String
)

data class V34MidiPieceRecord(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val composerEra: String,
    val categoryEn: String,
    val categoryEs: String,
    val keySignature: String,
    val bpm: Int,
    val chords: String,
    val guitarTab: String,
    val pianoNotes: String
)

data class V34GuitarTabRecord(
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

/**
 * Loads the complete v34.0 Sacred Music parity archive offline from bundled JSON assets:
 * - 52 Real Choir, Chant, Symphony & Organ MP3 Recordings (m1..m52)
 * - 70 Complete Sacred Hymns (EN/ES) with full multi-line lyrics
 * - 68 Complete Multi-Section Playable MIDI Songs
 * - 46 Complete 6-String Guitar Tablatures (Verse + Refrain)
 */
object V34MusicCatalogLoader {

    @Volatile
    private var cachedChoirs: List<RealChoirTrack52>? = null

    @Volatile
    private var cachedHymns: List<V34HymnRecord>? = null

    @Volatile
    private var cachedMidis: List<V34MidiPieceRecord>? = null

    @Volatile
    private var cachedTabs: List<V34GuitarTabRecord>? = null

    private fun readAsset(context: Context, path: String): String? = runCatching {
        context.assets.open(path).use { stream ->
            BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).readText()
        }
    }.getOrNull()

    fun loadRealChoirs52(context: Context): List<RealChoirTrack52> {
        cachedChoirs?.let { return it }
        val text = readAsset(context, "offline_data/webapp_sync/v34_real_choir_52.json") ?: return emptyList()
        val list = mutableListOf<RealChoirTrack52>()
        runCatching {
            val arr = JSONArray(text)
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val rawUrl = o.optString("url", "")
                val fullUrl = if (rawUrl.startsWith("/api/")) {
                    "https://sacred-light.ai.studio$rawUrl"
                } else {
                    rawUrl
                }
                list.add(
                    RealChoirTrack52(
                        id = o.optString("id", "m${i + 1}"),
                        title = o.optString("title", "Sacred Choir Recording"),
                        composer = o.optString("composer", "Traditional"),
                        ensemble = o.optString("ensemble", "Sacred Choir"),
                        category = o.optString("category", "Choir"),
                        duration = o.optString("duration", "3:30"),
                        streamUrl = fullUrl,
                        sourcesCount = o.optInt("sourcesCount", 2)
                    )
                )
            }
        }
        cachedChoirs = list
        return list
    }

    private fun ensureCompleteMusicLoaded(context: Context) {
        if (cachedHymns != null && cachedMidis != null && cachedTabs != null) return
        val text = readAsset(context, "offline_data/webapp_sync/v34_sacred_music_complete.json") ?: return
        runCatching {
            val root = JSONObject(text)
            val hymns = mutableListOf<V34HymnRecord>()
            val hArr = root.optJSONArray("hymns") ?: JSONArray()
            for (i in 0 until hArr.length()) {
                val o = hArr.optJSONObject(i) ?: continue
                hymns.add(
                    V34HymnRecord(
                        id = o.optString("id", "h_$i"),
                        titleEn = o.optString("titleEn", "Sacred Hymn"),
                        titleEs = o.optString("titleEs", o.optString("titleEn", "Himno Sagrado")),
                        composerAndEra = o.optString("composerAndEra", ""),
                        categoryEn = o.optString("categoryEn", "Hymn"),
                        categoryEs = o.optString("categoryEs", "Himno"),
                        reflectionEn = o.optString("reflectionEn", ""),
                        reflectionEs = o.optString("reflectionEs", ""),
                        fullLyrics = o.optString("offlineLyricExcerpt", ""),
                        publicAccessSource = o.optString("publicAccessSource", ""),
                        publicAccessUrl = o.optString("publicAccessUrl", "")
                    )
                )
            }

            val midis = mutableListOf<V34MidiPieceRecord>()
            val mArr = root.optJSONArray("midiPieces") ?: JSONArray()
            for (i in 0 until mArr.length()) {
                val o = mArr.optJSONObject(i) ?: continue
                midis.add(
                    V34MidiPieceRecord(
                        id = o.optString("id", "midi_$i"),
                        titleEn = o.optString("titleEn", "Sacred MIDI"),
                        titleEs = o.optString("titleEs", o.optString("titleEn", "MIDI Sagrado")),
                        composerEra = o.optString("composerEra", ""),
                        categoryEn = o.optString("categoryEn", "Sacred"),
                        categoryEs = o.optString("categoryEs", "Sagrado"),
                        keySignature = o.optString("key", "C Major"),
                        bpm = o.optInt("bpm", 96),
                        chords = o.optString("chords", ""),
                        guitarTab = o.optString("guitarTab", "").ifBlank { o.optString("tab", "") },
                        pianoNotes = o.optString("pianoNotes", "").ifBlank { o.optString("piano", "") }
                    )
                )
            }

            val tabs = mutableListOf<V34GuitarTabRecord>()
            val tArr = root.optJSONArray("tablatures") ?: JSONArray()
            for (i in 0 until tArr.length()) {
                val o = tArr.optJSONObject(i) ?: continue
                tabs.add(
                    V34GuitarTabRecord(
                        id = o.optString("id", "tab_$i"),
                        titleEn = o.optString("titleEn", "Sacred Guitar Tab"),
                        titleEs = o.optString("titleEs", o.optString("titleEn", "Tablatura Sagrada")),
                        artistOrTradition = o.optString("artistOrTradition", "Sacred Tradition"),
                        keySignature = o.optString("keySignature", "G Major"),
                        capo = o.optString("capo", "No Capo"),
                        strummingPattern = o.optString("strummingPattern", "D - D U - U D U"),
                        chordsProgression = o.optString("chordsProgression", ""),
                        guitarTab = o.optString("guitarTab", ""),
                        pianoNotes = o.optString("pianoNotes", ""),
                        playableNoteString = o.optString("playableNoteString", "")
                    )
                )
            }

            cachedHymns = hymns
            cachedMidis = midis
            cachedTabs = tabs
        }
    }

    fun loadHymns70(context: Context): List<V34HymnRecord> {
        ensureCompleteMusicLoaded(context)
        return cachedHymns.orEmpty()
    }

    fun loadMidis68(context: Context): List<V34MidiPieceRecord> {
        ensureCompleteMusicLoaded(context)
        return cachedMidis.orEmpty()
    }

    fun loadTabs46(context: Context): List<V34GuitarTabRecord> {
        ensureCompleteMusicLoaded(context)
        return cachedTabs.orEmpty()
    }
}

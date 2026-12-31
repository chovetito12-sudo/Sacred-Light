package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.FiberManualRecord
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.data.community.CommunityBoardRepository
import com.example.data.music.UserCreatedMusicRepository
import com.example.data.music.UserCreatedSong
import com.example.media.KidsFxRackState
import com.example.media.KidsMusicAudioEngine
import com.example.media.KidsMusicPresetCatalog
import com.example.media.KidsPianoVoiceType
import com.example.media.KidsStudioInstrument
import com.example.media.KidsStudioPresetSong
import com.example.media.MidiInstrument
import com.example.media.VoiceProfile
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private data class SingingCharacterOption(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val emoji: String,
    val profile: VoiceProfile
)

private val singingCharacters = listOf(
    SingingCharacterOption(
        id = "singer_juan_diego",
        nameEn = "St. Juan Diego",
        nameEs = "San Juan Diego",
        emoji = "🌹",
        profile = VoiceProfile.Character(
            speakerLabelEn = "St. Juan Diego",
            speakerLabelEs = "San Juan Diego",
            voiceTagEn = "Humble Singing Guide",
            voiceTagEs = "Guía Cantante Humilde",
            pitch = 1.04f,
            rate = 0.94f,
            preferFemale = false,
            spanishAccentRegion = com.example.data.model.SpanishAccentRegion.MEXICAN
        )
    ),
    SingingCharacterOption(
        id = "singer_guardian_angel",
        nameEn = "Guardian Angel",
        nameEs = "Ángel de la Guarda",
        emoji = "👼",
        profile = VoiceProfile.Character(
            speakerLabelEn = "Guardian Angel",
            speakerLabelEs = "Ángel de la Guarda",
            voiceTagEn = "Bright Celestial Singer",
            voiceTagEs = "Voz Celestial Alegre",
            pitch = 1.24f,
            rate = 0.96f,
            preferFemale = true,
            isChildVoice = true
        )
    ),
    SingingCharacterOption(
        id = "singer_shepherd_boy",
        nameEn = "Little Shepherd",
        nameEs = "Pequeño Pastor",
        emoji = "🐑",
        profile = VoiceProfile.Character(
            speakerLabelEn = "Little Shepherd",
            speakerLabelEs = "Pequeño Pastor",
            voiceTagEn = "Joyful Boy Singer",
            voiceTagEs = "Voz Alegre de Pastorcito",
            pitch = 1.28f,
            rate = 1.02f,
            preferFemale = false,
            isChildVoice = true,
            isChildBoyVoice = true
        )
    ),
    SingingCharacterOption(
        id = "singer_mary_lullaby",
        nameEn = "Gentle Mary",
        nameEs = "Dulce María",
        emoji = "💙",
        profile = VoiceProfile.Character(
            speakerLabelEn = "Gentle Mary",
            speakerLabelEs = "Dulce María",
            voiceTagEn = "Tender Lullaby Voice",
            voiceTagEs = "Voz Dulce de Cuna",
            pitch = 1.12f,
            rate = 0.90f,
            preferFemale = true
        )
    ),
    SingingCharacterOption(
        id = "singer_seraph_choir",
        nameEn = "Seraphim Choir",
        nameEs = "Coro Serafín",
        emoji = "✨",
        profile = VoiceProfile.Character(
            speakerLabelEn = "Seraphim Choir",
            speakerLabelEs = "Coro Serafín",
            voiceTagEn = "Heavenly Choir Lead",
            voiceTagEs = "Voz Coral Celestial",
            pitch = 1.18f,
            rate = 0.92f,
            preferFemale = true
        )
    )
)

/**
 * Interactive Kids Music Studio (v36.0)
 * - 7 Playable Instruments: Multi-Type Piano, Xylophone, Strum/Chord Guitar, Concert Harp,
 *   Auto-Blow Sliding Trombone, Auto-Blow Valve Trumpet, Full Drum Kit
 * - Singing Character Voices (type lyrics -> hear character sing melody + Follow the Notes!)
 * - Simultaneous Instrument + Mic Vocal Recording & Playback (runtime RECORD_AUDIO permission)
 * - Full Real-Time FX Rack (Chorus, Reverb, Transpose, Distort, Delay, Velocity, Speed, Metronome)
 * - All 96 Preset Songs (68 Sacred MIDIs + 28 Complete Kids Sing-Alongs) + Community Board Share
 * - Universal Fullscreen Mode toggle for phones, tablets, and landscape play!
 */
@Composable
fun KidsInteractiveMusicStudioScreen(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (String, String, VoiceProfile) -> Unit,
    onRequestSignIn: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val audioEngine = remember { KidsMusicAudioEngine() }
    val communityRepo = remember(context) { CommunityBoardRepository(context) }
    val all96Songs = remember(context) { KidsMusicPresetCatalog.loadAll96PresetSongs(context) }

    var isFullscreen by remember { mutableStateOf(false) }
    var selectedInstrument by remember { mutableStateOf(KidsStudioInstrument.PIANO_MULTI) }
    var pianoVoice by remember { mutableStateOf(KidsPianoVoiceType.GRAND) }
    var fx by remember { mutableStateOf(KidsFxRackState()) }
    var showFxRack by remember { mutableStateOf(false) }
    var showSongLibrary by remember { mutableStateOf(false) }

    // Follow-the-Notes & Active Song state
    var activeSong by remember { mutableStateOf(all96Songs.firstOrNull()) }
    var isPlayingSong by remember { mutableStateOf(false) }
    var highlightedMidiNote by remember { mutableIntStateOf(-1) }
    var activeLyricStepText by remember { mutableStateOf("") }
    var songPlaybackJob by remember { mutableStateOf<Job?>(null) }

    // Singing Character Voice state
    var selectedSinger by remember { mutableStateOf(singingCharacters.first()) }
    var customLyrics by remember(isEs) {
        mutableStateOf(
            if (isEs) "Brilla la luz de Jesús en mi corazón, cantemos con alegría y amor"
            else "Jesus shines His gentle light in my heart, let us sing with joy and love"
        )
    }

    // Simultaneous Mic + Instrument Recorder state
    var isRecording by remember { mutableStateOf(false) }
    var isPlayingTake by remember { mutableStateOf(false) }
    var recElapsedSec by remember { mutableIntStateOf(0) }
    var playbackProgress by remember { mutableFloatStateOf(0f) }
    var hasRecordedTake by remember { mutableStateOf(false) }
    var micPermissionGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var statusBanner by remember { mutableStateOf<String?>(null) }
    var shareTitle by remember(isEs) {
        mutableStateOf(if (isEs) "Mi Canción del Jardín Infantil" else "My Kids Garden Praise Song")
    }
    var isSharing by remember { mutableStateOf(false) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        micPermissionGranted = granted
        audioEngine.startRecording(context, withMicrophone = granted)
        isRecording = true
        recElapsedSec = 0
        statusBanner = if (granted) {
            if (isEs) "🎙️ Grabando voz por micrófono + instrumento en vivo..." else "🎙️ Recording live microphone vocals + instrument together..."
        } else {
            if (isEs) "🎹 Grabando notas del instrumento (micrófono sin permiso)." else "🎹 Recording instrument notes (microphone permission not granted)."
        }
    }

    DisposableEffect(audioEngine) {
        onDispose {
            songPlaybackJob?.cancel()
            audioEngine.release()
        }
    }

    // Recording timer
    LaunchedEffect(isRecording) {
        if (isRecording) {
            while (isActive && isRecording) {
                delay(1000L)
                recElapsedSec++
            }
        }
    }

    // Metronome loop
    LaunchedEffect(fx.metronomeOn, fx.bpm) {
        if (fx.metronomeOn) {
            var beat = 0
            while (isActive && fx.metronomeOn) {
                audioEngine.playMetronomeClick(accent = beat % 4 == 0)
                beat++
                val beatMs = (60_000L / fx.bpm.coerceIn(50, 180))
                delay(beatMs)
            }
        }
    }

    fun stopSongPlayback() {
        songPlaybackJob?.cancel()
        songPlaybackJob = null
        isPlayingSong = false
        highlightedMidiNote = -1
        activeLyricStepText = ""
    }

    fun playPresetSong(song: KidsStudioPresetSong, withSingingVoice: Boolean) {
        stopSongPlayback()
        activeSong = song
        isPlayingSong = true
        val effectiveBpm = ((song.bpm * fx.speedMultiplier).roundToInt()).coerceIn(48, 200)
        val beatMs = 60_000f / effectiveBpm.toFloat()

        if (withSingingVoice) {
            val spokenLyrics = if (isEs) song.lyricsEs else song.lyricsEn
            onSpeak("kids_studio_sing_${song.id}", spokenLyrics.take(360), selectedSinger.profile)
        }

        songPlaybackJob = scope.launch {
            song.notes.forEachIndexed { idx, midi ->
                if (!isActive) return@launch
                highlightedMidiNote = midi
                val stepWord = if (isEs) {
                    song.stepLyricsEs.getOrNull(idx).orEmpty()
                } else {
                    song.stepLyricsEn.getOrNull(idx).orEmpty()
                }
                activeLyricStepText = if (stepWord.isNotBlank()) stepWord else midiToNoteLabel(midi)
                val beats = song.beats.getOrElse(idx) { 1f }.coerceIn(0.25f, 3f)
                val durMs = (beats * beatMs).roundToInt().coerceIn(160, 1200)
                audioEngine.playNote(
                    midiNote = midi,
                    instrument = if (selectedInstrument == KidsStudioInstrument.DRUM_KIT) KidsStudioInstrument.PIANO_MULTI else selectedInstrument,
                    pianoType = pianoVoice,
                    fx = fx,
                    durationMs = durMs,
                    recordIfActive = false
                )
                delay(durMs.toLong())
            }
            highlightedMidiNote = -1
            activeLyricStepText = ""
            isPlayingSong = false
        }
    }

    fun singCustomLyricsWithMelody() {
        val text = customLyrics.trim()
        if (text.isBlank()) return
        stopSongPlayback()
        val melody = activeSong?.notes?.takeIf { it.size >= 4 }
            ?: listOf(60, 64, 67, 69, 67, 64, 62, 60, 64, 67, 72, 71, 69, 67, 64, 60)
        onSpeak("kids_studio_custom_sing", text, selectedSinger.profile)
        isPlayingSong = true
        val words = text.split(Regex("\\s+")).filter { it.isNotBlank() }
        val beatMs = (60_000f / (fx.bpm * fx.speedMultiplier).coerceIn(50f, 190f)).roundToInt()

        songPlaybackJob = scope.launch {
            val totalSteps = maxOf(words.size, melody.size.coerceAtMost(16))
            for (i in 0 until totalSteps) {
                if (!isActive) return@launch
                val note = melody[i % melody.size]
                highlightedMidiNote = note
                activeLyricStepText = words.getOrElse(i % words.size) { midiToNoteLabel(note) }
                audioEngine.playNote(
                    midiNote = note,
                    instrument = if (selectedInstrument == KidsStudioInstrument.DRUM_KIT) KidsStudioInstrument.PIANO_MULTI else selectedInstrument,
                    pianoType = pianoVoice,
                    fx = fx,
                    durationMs = beatMs,
                    recordIfActive = false
                )
                delay(beatMs.toLong())
            }
            highlightedMidiNote = -1
            activeLyricStepText = ""
            isPlayingSong = false
        }
    }

    fun toggleRecording() {
        if (isRecording) {
            audioEngine.stopRecording()
            isRecording = false
            hasRecordedTake = audioEngine.hasRecordedTake()
            statusBanner = if (isEs) {
                "✓ Grabación lista (${audioEngine.recordedNotesCount()} notas • ${"%.1f".format(audioEngine.recordedDurationSeconds())}s). ¡Pulsa Reproducir!"
            } else {
                "✓ Recording ready (${audioEngine.recordedNotesCount()} notes • ${"%.1f".format(audioEngine.recordedDurationSeconds())}s). Tap Play Take!"
            }
        } else {
            val hasMic = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
            if (hasMic) {
                micPermissionGranted = true
                audioEngine.startRecording(context, withMicrophone = true)
                isRecording = true
                recElapsedSec = 0
                statusBanner = if (isEs) "🎙️ Grabando voz por micrófono + instrumento en vivo..." else "🎙️ Recording live microphone vocals + instrument together..."
            } else {
                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
    }

    fun shareStudioSongToCommunity() {
        val songObj = activeSong
        val titleToShare = shareTitle.trim().ifBlank {
            songObj?.let { if (isEs) it.titleEs else it.titleEn }
                ?: if (isEs) "Canto del Jardín Infantil" else "Kids Garden Song"
        }
        val lyricsToShare = customLyrics.trim().ifBlank {
            songObj?.let { if (isEs) it.lyricsEs else it.lyricsEn }
                ?: "Sing praise to the Lord with joy!"
        }
        val melodyStr = (songObj?.notes ?: listOf(60, 64, 67, 72, 69, 67, 64, 60))
            .joinToString(" ") { midiToNoteLabel(it) }
        val chords = songObj?.chordsLine ?: "C - G - Am - F"
        val tab = songObj?.guitarTab?.takeIf { it.isNotBlank() }
            ?: UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(melodyStr, chords)

        val userSong = UserCreatedSong(
            id = "kids_studio_${System.currentTimeMillis()}",
            title = titleToShare,
            composerName = if (isEs) "Pequeño Músico del Jardín" else "Kids Garden Musician",
            lyrics = lyricsToShare,
            instrument = MidiInstrument.GRAND_PIANO.name,
            bpm = fx.bpm,
            keySignature = songObj?.keySignature ?: "C Major",
            chordsLine = chords,
            tablature = tab,
            melodyNotes = melodyStr
        )
        UserCreatedMusicRepository.saveSong(context, userSong)
        isSharing = true
        scope.launch {
            communityRepo.shareMusicPost(
                title = userSong.title,
                description = if (isEs) {
                    "Creado en el Estudio Musical Infantil (${selectedInstrument.labelEs} + voz ${selectedSinger.nameEs})."
                } else {
                    "Created in Kids Music Studio (${selectedInstrument.labelEn} + ${selectedSinger.nameEn} voice)."
                },
                lyrics = userSong.lyrics,
                instrument = userSong.instrument,
                secondaryInstruments = emptyList(),
                bpm = userSong.bpm,
                keySignature = userSong.keySignature,
                chordsLine = userSong.chordsLine,
                tablature = userSong.tablature,
                melodyNotes = userSong.melodyNotes,
                isEs = isEs
            ).onSuccess {
                isSharing = false
                statusBanner = if (isEs) {
                    "✓ ¡«$titleToShare» guardada y compartida en el Tablón Comunitario!"
                } else {
                    "✓ \"$titleToShare\" saved & shared to the Community Board!"
                }
            }.onFailure { err ->
                isSharing = false
                statusBanner = if (err.message?.contains("Sign", ignoreCase = true) == true) {
                    onRequestSignIn()
                    if (isEs) "Guardada offline. Inicia sesión para compartir en la comunidad." else "Saved offline! Sign in to share with the community."
                } else {
                    if (isEs) "✓ Guardada en tu biblioteca offline (${err.message ?: "sin conexión"})." else "✓ Saved to your offline library (${err.message ?: "offline"})."
                }
            }
        }
    }

    @Composable
    fun StudioBody(compactFullscreen: Boolean) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (compactFullscreen) Modifier.verticalScroll(rememberScrollState()).padding(12.dp) else Modifier),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header Card
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) "🎹 Estudio Musical Infantil Interactivo" else "🎹 Interactive Kids Music Studio",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = if (isEs) {
                                    "7 Instrumentos • Voces Cantantes • Mic + Grabadora • 96 Canciones"
                                } else {
                                    "7 Instruments • Singing Voices • Live Mic Recorder • 96 Preset Songs"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        if (!compactFullscreen) {
                            FilledTonalButton(
                                onClick = { isFullscreen = true },
                                modifier = Modifier.testTag("kids_music_fullscreen_btn")
                            ) {
                                Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Pantalla" else "Full")
                            }
                        }
                    }

                    // 7 Instruments Selector Strip
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(KidsStudioInstrument.entries) { inst ->
                            FilterChip(
                                selected = selectedInstrument == inst,
                                onClick = { selectedInstrument = inst },
                                label = {
                                    Text("${inst.emoji} ${if (isEs) inst.labelEs else inst.labelEn}")
                                },
                                modifier = Modifier.testTag("kids_inst_${inst.name.lowercase()}")
                            )
                        }
                    }

                    // Piano Voice Sub-selector
                    if (selectedInstrument == KidsStudioInstrument.PIANO_MULTI) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(KidsPianoVoiceType.entries) { vType ->
                                FilterChip(
                                    selected = pianoVoice == vType,
                                    onClick = { pianoVoice = vType },
                                    label = { Text(if (isEs) vType.labelEs else vType.labelEn) },
                                    modifier = Modifier.testTag("kids_piano_voice_${vType.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            }

            // Follow-the-Notes Banner
            if (isPlayingSong || activeLyricStepText.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFFFFF3C4),
                    border = BorderStroke(1.5.dp, Color(0xFFD97706)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = Color(0xFFB45309))
                            Column {
                                Text(
                                    text = if (isEs) "Sigue las Notas • ${activeSong?.titleEs ?: ""}" else "Follow the Notes • ${activeSong?.titleEn ?: ""}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF78350F)
                                )
                                Text(
                                    text = "${if (highlightedMidiNote > 0) midiToNoteLabel(highlightedMidiNote) else ""}  ${activeLyricStepText}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF92400E)
                                )
                            }
                        }
                        FilledTonalButton(
                            onClick = { stopSongPlayback() },
                            modifier = Modifier.testTag("kids_music_stop_song_btn")
                        ) {
                            Icon(Icons.Rounded.Stop, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Parar" else "Stop")
                        }
                    }
                }
            }

            // Interactive Playable Instrument Stage
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    when (selectedInstrument) {
                        KidsStudioInstrument.PIANO_MULTI -> InteractiveKidsPianoStage(
                            highlightedMidi = highlightedMidiNote,
                            isEs = isEs,
                            onPlayMidi = { midi ->
                                highlightedMidiNote = midi
                                audioEngine.playNote(midi, selectedInstrument, pianoVoice, fx)
                            }
                        )
                        KidsStudioInstrument.XYLOPHONE -> InteractiveXylophoneStage(
                            highlightedMidi = highlightedMidiNote,
                            isEs = isEs,
                            onPlayMidi = { midi ->
                                highlightedMidiNote = midi
                                audioEngine.playNote(midi, selectedInstrument, pianoVoice, fx)
                            }
                        )
                        KidsStudioInstrument.GUITAR_STRUM -> InteractiveStrumGuitarStage(
                            isEs = isEs,
                            onPlayNote = { midi ->
                                highlightedMidiNote = midi
                                audioEngine.playNote(midi, selectedInstrument, pianoVoice, fx, durationMs = 580)
                            },
                            onStrumChord = { notes ->
                                audioEngine.playChordStrum(notes, selectedInstrument, pianoVoice, fx)
                            }
                        )
                        KidsStudioInstrument.CONCERT_HARP -> InteractiveConcertHarpStage(
                            highlightedMidi = highlightedMidiNote,
                            isEs = isEs,
                            onPluckMidi = { midi ->
                                highlightedMidiNote = midi
                                audioEngine.playNote(midi, selectedInstrument, pianoVoice, fx, durationMs = 700)
                            }
                        )
                        KidsStudioInstrument.SLIDING_TROMBONE -> InteractiveSlidingTromboneStage(
                            isEs = isEs,
                            onSlideTone = { fromMidi, toMidi ->
                                highlightedMidiNote = toMidi
                                audioEngine.playNote(
                                    midiNote = fromMidi,
                                    instrument = selectedInstrument,
                                    pianoType = pianoVoice,
                                    fx = fx,
                                    durationMs = 560,
                                    glissandoTargetMidi = toMidi
                                )
                            }
                        )
                        KidsStudioInstrument.VALVE_TRUMPET -> InteractiveValveTrumpetStage(
                            isEs = isEs,
                            onBlowNote = { midi ->
                                highlightedMidiNote = midi
                                audioEngine.playNote(midi, selectedInstrument, pianoVoice, fx, durationMs = 520)
                            }
                        )
                        KidsStudioInstrument.DRUM_KIT -> InteractiveDrumKitStage(
                            isEs = isEs,
                            onHitPad = { pad -> audioEngine.playDrumPad(pad, fx) }
                        )
                    }
                }
            }

            // Live Mic + Instrument Recorder & Action Toolbar
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (isEs) "🎙️ Grabadora en Vivo (Micrófono + Instrumento)" else "🎙️ Live Recorder (Microphone + Instrument Together)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    @OptIn(ExperimentalLayoutApi::class)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { toggleRecording() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isRecording) Color(0xFFDC2626) else MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("kids_music_record_btn")
                        ) {
                            Icon(
                                imageVector = if (isRecording) Icons.Rounded.Stop else Icons.Rounded.FiberManualRecord,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                if (isRecording) {
                                    if (isEs) "Parar REC (${recElapsedSec}s)" else "Stop REC (${recElapsedSec}s)"
                                } else {
                                    if (isEs) "Grabar Mic + Notas" else "Rec Mic + Notes"
                                }
                            )
                        }
                        FilledTonalButton(
                            enabled = hasRecordedTake && !isRecording,
                            onClick = {
                                if (isPlayingTake) {
                                    audioEngine.stopPlaybackTake()
                                    isPlayingTake = false
                                } else {
                                    isPlayingTake = true
                                    playbackProgress = 0f
                                    audioEngine.playRecordedTake(
                                        fx = fx,
                                        onProgress = { p -> playbackProgress = p },
                                        onFinished = { isPlayingTake = false }
                                    )
                                }
                            },
                            modifier = Modifier.testTag("kids_music_play_take_btn")
                        ) {
                            Icon(
                                imageVector = if (isPlayingTake) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isPlayingTake) (if (isEs) "Parar" else "Stop") else (if (isEs) "Escuchar Toma" else "Play Take"))
                        }
                        if (hasRecordedTake && !isRecording) {
                            OutlinedButton(
                                onClick = {
                                    audioEngine.clearRecording()
                                    hasRecordedTake = false
                                    playbackProgress = 0f
                                    statusBanner = if (isEs) "Grabación borrada." else "Recording cleared."
                                },
                                modifier = Modifier.testTag("kids_music_clear_take_btn")
                            ) {
                                Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Borrar" else "Clear")
                            }
                        }
                        OutlinedButton(
                            onClick = { showFxRack = !showFxRack },
                            modifier = Modifier.testTag("kids_music_fx_toggle_btn")
                        ) {
                            Icon(Icons.Rounded.Tune, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Rack FX" else "FX Rack")
                        }
                        OutlinedButton(
                            onClick = { showSongLibrary = !showSongLibrary },
                            modifier = Modifier.testTag("kids_music_songs96_toggle_btn")
                        ) {
                            Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "96 Canciones" else "96 Songs")
                        }
                    }

                    if (isPlayingTake) {
                        LinearProgressIndicator(
                            progress = { playbackProgress },
                            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50))
                        )
                    }
                    if (!statusBanner.isNullOrBlank()) {
                        Text(
                            text = statusBanner!!,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Real-Time FX Rack (Collapsible)
            if (showFxRack) {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = if (isEs) "🎛️ Rack de Efectos en Tiempo Real (FX)" else "🎛️ Real-Time Studio FX Rack",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        @OptIn(ExperimentalLayoutApi::class)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            FilterChip(
                                selected = fx.chorus,
                                onClick = { fx = fx.copy(chorus = !fx.chorus) },
                                label = { Text(if (isEs) "Coro (Chorus)" else "Chorus") }
                            )
                            FilterChip(
                                selected = fx.reverb,
                                onClick = { fx = fx.copy(reverb = !fx.reverb) },
                                label = { Text(if (isEs) "Reverberación" else "Reverb") }
                            )
                            FilterChip(
                                selected = fx.distortWarmth,
                                onClick = { fx = fx.copy(distortWarmth = !fx.distortWarmth) },
                                label = { Text(if (isEs) "Calidez / Distorsión" else "Distort / Warmth") }
                            )
                            FilterChip(
                                selected = fx.delayEcho,
                                onClick = { fx = fx.copy(delayEcho = !fx.delayEcho) },
                                label = { Text(if (isEs) "Eco (Delay)" else "Delay / Echo") }
                            )
                            FilterChip(
                                selected = fx.metronomeOn,
                                onClick = { fx = fx.copy(metronomeOn = !fx.metronomeOn) },
                                label = { Text(if (isEs) "Metrónomo (${fx.bpm})" else "Metronome (${fx.bpm})") }
                            )
                        }

                        Text(
                            text = if (isEs) "Transponer: ${if (fx.transposeSemitones >= 0) "+${fx.transposeSemitones}" else "${fx.transposeSemitones}"} semitonos"
                            else "Transpose: ${if (fx.transposeSemitones >= 0) "+${fx.transposeSemitones}" else "${fx.transposeSemitones}"} semitones",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Slider(
                            value = fx.transposeSemitones.toFloat(),
                            onValueChange = { fx = fx.copy(transposeSemitones = it.roundToInt()) },
                            valueRange = -12f..12f
                        )

                        Text(
                            text = if (isEs) "Velocidad / Volumen: ${(fx.velocity * 100).roundToInt()}%  •  Rapidez: ${"%.2f".format(fx.speedMultiplier)}x  •  BPM: ${fx.bpm}"
                            else "Velocity: ${(fx.velocity * 100).roundToInt()}%  •  Speed: ${"%.2f".format(fx.speedMultiplier)}x  •  BPM: ${fx.bpm}",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Slider(
                                value = fx.velocity,
                                onValueChange = { fx = fx.copy(velocity = it) },
                                valueRange = 0.3f..1.0f,
                                modifier = Modifier.weight(1f)
                            )
                            Slider(
                                value = fx.speedMultiplier,
                                onValueChange = { fx = fx.copy(speedMultiplier = it) },
                                valueRange = 0.6f..1.5f,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Slider(
                            value = fx.bpm.toFloat(),
                            onValueChange = { fx = fx.copy(bpm = it.roundToInt()) },
                            valueRange = 60f..160f
                        )
                    }
                }
            }

            // Singing Character Voices Studio + Community Share
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (isEs) "🎤 Voces de Personajes Cantantes + Letra Propia" else "🎤 Singing Character Voices + Custom Lyrics",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(singingCharacters) { singer ->
                            FilterChip(
                                selected = selectedSinger.id == singer.id,
                                onClick = { selectedSinger = singer },
                                label = { Text("${singer.emoji} ${if (isEs) singer.nameEs else singer.nameEn}") }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = customLyrics,
                        onValueChange = { customLyrics = it },
                        label = { Text(if (isEs) "Escribe tu letra de fe para que el personaje la cante" else "Type faith lyrics for the character to sing with melody") },
                        minLines = 2,
                        maxLines = 4,
                        modifier = Modifier.fillMaxWidth().testTag("kids_music_lyrics_input")
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = { singCustomLyricsWithMelody() },
                            modifier = Modifier.weight(1f).testTag("kids_music_sing_lyrics_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Cantar + Melodía" else "Sing + Melody")
                        }
                        FilledTonalButton(
                            enabled = !isSharing,
                            onClick = { shareStudioSongToCommunity() },
                            modifier = Modifier.testTag("kids_music_share_community_btn")
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Compartir" else "Share")
                        }
                    }
                    OutlinedTextField(
                        value = shareTitle,
                        onValueChange = { shareTitle = it },
                        label = { Text(if (isEs) "Título para guardar / compartir en el Tablón" else "Song Title for Save / Community Share") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // All 96 Preset Songs Browser (68 Sacred MIDIs + 28 Kids Sing-Alongs)
            if (showSongLibrary) {
                Kids96PresetSongsBrowserCard(
                    songs = all96Songs,
                    activeSong = activeSong,
                    isEs = isEs,
                    onPlayFollowNotes = { song, sing ->
                        shareTitle = if (isEs) song.titleEs else song.titleEn
                        if (song.isSingAlong) {
                            customLyrics = (if (isEs) song.lyricsEs else song.lyricsEn).take(260)
                        }
                        playPresetSong(song, withSingingVoice = sing)
                    }
                )
            }
        }
    }

    if (isFullscreen) {
        UniversalFullscreenStageDialog(
            title = if (isEs) "🎹 Estudio Musical Infantil" else "🎹 Kids Music Studio",
            subtitle = "${selectedInstrument.emoji} ${if (isEs) selectedInstrument.labelEs else selectedInstrument.labelEn} • ${all96Songs.size} ${if (isEs) "Canciones" else "Songs"}",
            isEs = isEs,
            onDismiss = { isFullscreen = false },
            testTagPrefix = "kids_music_studio_fs"
        ) { _, _ ->
            StudioBody(compactFullscreen = true)
        }
    } else {
        Box(modifier = modifier.fillMaxWidth().testTag("kids_interactive_music_studio")) {
            StudioBody(compactFullscreen = false)
        }
    }
}

@Composable
private fun InteractiveKidsPianoStage(
    highlightedMidi: Int,
    isEs: Boolean,
    onPlayMidi: (Int) -> Unit
) {
    val whiteNotes = listOf(60, 62, 64, 65, 67, 69, 71, 72, 74)
    val blackNotes = listOf(61, 63, -1, 66, 68, 70, -1, 73)
    var lastDraggedMidi by remember { mutableIntStateOf(-1) }
    var stageWidthPx by remember { mutableIntStateOf(1) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = if (isEs) "🎹 Toca o desliza tus dedos por las teclas (C4–D5)" else "🎹 Tap or slide your finger across the keys (C4–D5)",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(156.dp)
                .onSizeChanged { stageWidthPx = it.width.coerceAtLeast(1) }
                .pointerInput(whiteNotes) {
                    detectHorizontalDragGestures(
                        onDragEnd = { lastDraggedMidi = -1 }
                    ) { change, _ ->
                        val idx = ((change.position.x / stageWidthPx.toFloat()) * whiteNotes.size)
                            .toInt()
                            .coerceIn(0, whiteNotes.lastIndex)
                        val midi = whiteNotes[idx]
                        if (midi != lastDraggedMidi) {
                            lastDraggedMidi = midi
                            onPlayMidi(midi)
                        }
                    }
                }
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                whiteNotes.forEach { midi ->
                    val isLit = highlightedMidi == midi
                    Surface(
                        color = if (isLit) Color(0xFFFDE047) else Color(0xFFFFFDF7),
                        shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp, topStart = 4.dp, topEnd = 4.dp),
                        border = BorderStroke(if (isLit) 2.5.dp else 1.dp, if (isLit) Color(0xFFD97706) else Color(0xFF94A3B8)),
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { onPlayMidi(midi) }
                            .testTag("piano_key_$midi")
                    ) {
                        Box(contentAlignment = Alignment.BottomCenter, modifier = Modifier.padding(bottom = 8.dp)) {
                            Text(
                                text = midiToNoteLabel(midi),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E293B)
                            )
                        }
                    }
                }
            }
            // Black keys overlay
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(92.dp)
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                blackNotes.forEach { midi ->
                    if (midi < 0) {
                        Spacer(Modifier.width(24.dp))
                    } else {
                        val isLit = highlightedMidi == midi
                        Surface(
                            color = if (isLit) Color(0xFFF59E0B) else Color(0xFF1E293B),
                            shape = RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp),
                            border = BorderStroke(1.dp, Color(0xFF475569)),
                            modifier = Modifier
                                .width(28.dp)
                                .fillMaxHeight()
                                .clickable { onPlayMidi(midi) }
                                .testTag("piano_key_$midi")
                        ) {
                            Box(contentAlignment = Alignment.BottomCenter, modifier = Modifier.padding(bottom = 4.dp)) {
                                Text(
                                    text = midiToNoteLabel(midi).take(2),
                                    fontSize = 9.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveXylophoneStage(
    highlightedMidi: Int,
    isEs: Boolean,
    onPlayMidi: (Int) -> Unit
) {
    val notes = listOf(72, 74, 76, 77, 79, 81, 83, 84, 86, 88)
    val rainbow = listOf(
        Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFEAB308), Color(0xFF22C55E),
        Color(0xFF14B8A6), Color(0xFF3B82F6), Color(0xFF6366F1), Color(0xFFA855F7),
        Color(0xFFEC4899), Color(0xFFF43F5E)
    )
    var lastIdx by remember { mutableIntStateOf(-1) }
    var stageW by remember { mutableIntStateOf(1) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = if (isEs) "🌈 Xilófono Arcoíris — ¡Toca o desliza la baqueta!" else "🌈 Rainbow Xylophone — Tap or swipe the mallet across bars!",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(152.dp)
                .onSizeChanged { stageW = it.width.coerceAtLeast(1) }
                .pointerInput(notes) {
                    detectHorizontalDragGestures(onDragEnd = { lastIdx = -1 }) { change, _ ->
                        val idx = ((change.position.x / stageW.toFloat()) * notes.size).toInt().coerceIn(0, notes.lastIndex)
                        if (idx != lastIdx) {
                            lastIdx = idx
                            onPlayMidi(notes[idx])
                        }
                    }
                },
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            notes.forEachIndexed { idx, midi ->
                val isLit = highlightedMidi == midi || (highlightedMidi > 0 && highlightedMidi % 12 == midi % 12)
                val barHeight = (150 - idx * 6).dp
                Surface(
                    color = if (isLit) Color(0xFFFFF59D) else rainbow[idx % rainbow.size],
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(if (isLit) 3.dp else 1.dp, if (isLit) Color(0xFF92400E) else Color.White.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .weight(1f)
                        .height(barHeight)
                        .clickable { onPlayMidi(midi) }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = midiToNoteLabel(midi).replace("5", "").replace("6", ""),
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isLit) Color(0xFF78350F) else Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveStrumGuitarStage(
    isEs: Boolean,
    onPlayNote: (Int) -> Unit,
    onStrumChord: (List<Int>) -> Unit
) {
    val openStrings = listOf(64 to "e (E4)", 59 to "B (B3)", 55 to "G (G3)", 50 to "D (D3)", 45 to "A (A2)", 40 to "E (E2)")
    val chords = listOf(
        "C" to listOf(48, 52, 55, 60, 64),
        "G" to listOf(43, 47, 50, 55, 59, 67),
        "Am" to listOf(45, 52, 57, 60, 64),
        "F" to listOf(41, 48, 53, 57, 60),
        "D" to listOf(50, 57, 62, 66),
        "Em" to listOf(40, 47, 52, 55, 59, 64)
    )
    var lastStr by remember { mutableIntStateOf(-1) }
    var boxH by remember { mutableIntStateOf(1) }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = if (isEs) "🎸 Acordes Rápidos o desliza arriba/abajo para rasguear las 6 cuerdas" else "🎸 Tap Faith Chords or swipe up/down across the 6 strings to strum!",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(chords) { (label, notes) ->
                Button(
                    onClick = { onStrumChord(notes) },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.testTag("guitar_chord_$label")
                ) {
                    Text(label, fontWeight = FontWeight.ExtraBold)
                }
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(148.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Brush.horizontalGradient(listOf(Color(0xFF5C3A21), Color(0xFF7C4D2B), Color(0xFF5C3A21))))
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .onSizeChanged { boxH = it.height.coerceAtLeast(1) }
                .pointerInput(openStrings) {
                    detectVerticalDragGestures(onDragEnd = { lastStr = -1 }) { change, _ ->
                        val idx = ((change.position.y / boxH.toFloat()) * openStrings.size).toInt().coerceIn(0, openStrings.lastIndex)
                        if (idx != lastStr) {
                            lastStr = idx
                            onPlayNote(openStrings[idx].first)
                        }
                    }
                },
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            openStrings.forEachIndexed { idx, (midi, label) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPlayNote(midi) },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFF3C4),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(54.dp)
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height((1.5f + idx * 0.45f).dp)
                            .background(Color(0xFFE5C185))
                    )
                }
            }
        }
    }
}

@Composable
private fun InteractiveConcertHarpStage(
    highlightedMidi: Int,
    isEs: Boolean,
    onPluckMidi: (Int) -> Unit
) {
    val harpNotes = listOf(60, 62, 64, 65, 67, 69, 71, 72, 74, 76, 77, 79, 81, 83)
    var lastIdx by remember { mutableIntStateOf(-1) }
    var stageW by remember { mutableIntStateOf(1) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = if (isEs) "🪉 Arpa Celestial — Desliza tus dedos suavemente por las 14 cuerdas doradas" else "🪉 Concert Harp — Sweep your fingers gently across the 14 golden strings!",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(152.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFF1E293B), Color(0xFF312E81))))
                .padding(horizontal = 8.dp, vertical = 10.dp)
                .onSizeChanged { stageW = it.width.coerceAtLeast(1) }
                .pointerInput(harpNotes) {
                    detectHorizontalDragGestures(onDragEnd = { lastIdx = -1 }) { change, _ ->
                        val idx = ((change.position.x / stageW.toFloat()) * harpNotes.size).toInt().coerceIn(0, harpNotes.lastIndex)
                        if (idx != lastIdx) {
                            lastIdx = idx
                            onPluckMidi(harpNotes[idx])
                        }
                    }
                },
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            harpNotes.forEach { midi ->
                val isC = midi % 12 == 0
                val isF = midi % 12 == 5
                val isLit = highlightedMidi == midi
                val stringColor = when {
                    isLit -> Color(0xFFFFF59D)
                    isC -> Color(0xFFF87171)
                    isF -> Color(0xFF60A5FA)
                    else -> Color(0xFFFCD34D)
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable { onPluckMidi(midi) }
                ) {
                    Box(
                        modifier = Modifier
                            .width(if (isLit) 4.dp else 2.5.dp)
                            .weight(1f)
                            .background(stringColor)
                    )
                    Text(
                        text = midiToNoteLabel(midi).take(1),
                        fontSize = 10.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun InteractiveSlidingTromboneStage(
    isEs: Boolean,
    onSlideTone: (Int, Int) -> Unit
) {
    var slidePos by remember { mutableFloatStateOf(0.5f) }
    var lastMidi by remember { mutableIntStateOf(53) }
    var autoBlow by remember { mutableStateOf(true) }

    val currentMidi = (41 + (slidePos * 24f).roundToInt()).coerceIn(41, 65)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isEs) "🎺 Trombón Deslizante Auto-Soplo • Nota: ${midiToNoteLabel(currentMidi)}"
                else "🎺 Auto-Blow Sliding Trombone • Note: ${midiToNoteLabel(currentMidi)}",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            FilterChip(
                selected = autoBlow,
                onClick = { autoBlow = !autoBlow },
                label = { Text(if (isEs) "Auto-Soplo" else "Auto-Blow") }
            )
        }
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = Color(0xFFFEF3C7),
            border = BorderStroke(2.dp, Color(0xFFD97706)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Slider(
                    value = slidePos,
                    onValueChange = { next ->
                        slidePos = next
                        val nextMidi = (41 + (next * 24f).roundToInt()).coerceIn(41, 65)
                        if (autoBlow && nextMidi != lastMidi) {
                            onSlideTone(lastMidi, nextMidi)
                            lastMidi = nextMidi
                        }
                    },
                    valueRange = 0f..1f
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("F2 (Low)", style = MaterialTheme.typography.labelSmall, color = Color(0xFF78350F))
                    Button(
                        onClick = { onSlideTone(currentMidi, currentMidi) },
                        modifier = Modifier.testTag("trombone_blow_btn")
                    ) {
                        Text(if (isEs) "🎺 Soplar Nota (${midiToNoteLabel(currentMidi)})" else "🎺 Blow Brass (${midiToNoteLabel(currentMidi)})")
                    }
                    Text("F4 (High)", style = MaterialTheme.typography.labelSmall, color = Color(0xFF78350F))
                }
            }
        }
    }
}

@Composable
private fun InteractiveValveTrumpetStage(
    isEs: Boolean,
    onBlowNote: (Int) -> Unit
) {
    var v1 by remember { mutableStateOf(false) }
    var v2 by remember { mutableStateOf(false) }
    var v3 by remember { mutableStateOf(false) }
    var partialIdx by remember { mutableIntStateOf(1) } // 0=Low, 1=Mid, 2=High
    val basePartials = listOf(60, 67, 72) // C4, G4, C5
    val valveDrop = (if (v1) 2 else 0) + (if (v2) 1 else 0) + (if (v3) 3 else 0)
    val targetMidi = (basePartials[partialIdx] - valveDrop).coerceIn(54, 76)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = if (isEs) "📯 Trompeta de 3 Pistones Auto-Soplo • Nota: ${midiToNoteLabel(targetMidi)}"
            else "📯 Auto-Blow 3-Valve Trumpet • Note: ${midiToNoteLabel(targetMidi)}",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(
                0 to (if (isEs) "Registro Grave" else "Low Partial"),
                1 to (if (isEs) "Registro Medio" else "Mid Partial"),
                2 to (if (isEs) "Registro Agudo" else "High Partial")
            ).forEach { (idx, label) ->
                FilterChip(
                    selected = partialIdx == idx,
                    onClick = {
                        partialIdx = idx
                        val nextMidi = (basePartials[idx] - valveDrop).coerceIn(54, 76)
                        onBlowNote(nextMidi)
                    },
                    label = { Text(label) }
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(
                Triple("V1 (-2)", v1) { v1 = !v1 },
                Triple("V2 (-1)", v2) { v2 = !v2 },
                Triple("V3 (-3)", v3) { v3 = !v3 }
            ).forEach { (label, pressed, toggle) ->
                Surface(
                    shape = CircleShape,
                    color = if (pressed) Color(0xFFD97706) else Color(0xFFFEF3C7),
                    border = BorderStroke(2.dp, Color(0xFFB45309)),
                    modifier = Modifier
                        .size(64.dp)
                        .clickable {
                            toggle()
                            val nextDrop = (if (label.startsWith("V1")) !v1 else v1).let { if (it) 2 else 0 } +
                                (if (label.startsWith("V2")) !v2 else v2).let { if (it) 1 else 0 } +
                                (if (label.startsWith("V3")) !v3 else v3).let { if (it) 3 else 0 }
                            onBlowNote((basePartials[partialIdx] - nextDrop).coerceIn(54, 76))
                        }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = label.take(2),
                            fontWeight = FontWeight.ExtraBold,
                            color = if (pressed) Color.White else Color(0xFF78350F)
                        )
                    }
                }
            }
            Button(
                onClick = { onBlowNote(targetMidi) },
                modifier = Modifier.weight(1f).height(56.dp).testTag("trumpet_blow_btn")
            ) {
                Text(if (isEs) "📯 Soplar\n${midiToNoteLabel(targetMidi)}" else "📯 Blow\n${midiToNoteLabel(targetMidi)}", textAlign = TextAlign.Center)
            }
        }
    }
}

@Composable
private fun InteractiveDrumKitStage(
    isEs: Boolean,
    onHitPad: (Int) -> Unit
) {
    val pads = listOf(
        Triple(0, if (isEs) "🥁 Bombo" else "🥁 Kick", Color(0xFFDC2626)),
        Triple(1, if (isEs) "🪘 Caja" else "🪘 Snare", Color(0xFFEA580C)),
        Triple(2, if (isEs) "✨ Hi-Hat" else "✨ Hi-Hat", Color(0xFFCA8A04)),
        Triple(3, if (isEs) "💥 Platillo" else "💥 Crash", Color(0xFF16A34A)),
        Triple(4, if (isEs) "🔵 Tom Alto" else "🔵 High Tom", Color(0xFF0284C7)),
        Triple(5, if (isEs) "🟣 Tom Bajo" else "🟣 Low Tom", Color(0xFF7C3AED)),
        Triple(6, if (isEs) "🎶 Pandereta" else "🎶 Tambourine", Color(0xFFDB2777)),
        Triple(7, if (isEs) "🔔 Campana" else "🔔 Sacred Bell", Color(0xFF0D9488))
    )
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = if (isEs) "🥁 Batería Completa (8 Pads con percusión sagrada)" else "🥁 Full Drum Kit (8 Responsive Percussion Pads)",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        pads.chunked(4).forEach { rowPads ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowPads.forEach { (idx, label, col) ->
                    Surface(
                        color = col,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(66.dp)
                            .clickable { onHitPad(idx) }
                            .testTag("drum_pad_$idx")
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(4.dp)) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Kids96PresetSongsBrowserCard(
    songs: List<KidsStudioPresetSong>,
    activeSong: KidsStudioPresetSong?,
    isEs: Boolean,
    onPlayFollowNotes: (KidsStudioPresetSong, Boolean) -> Unit
) {
    var search by remember { mutableStateOf("") }
    var filterMode by remember { mutableIntStateOf(0) } // 0=All 96, 1=28 Sing-Alongs, 2=68 Sacred MIDIs
    var expandedTabSongId by remember { mutableStateOf<String?>(null) }

    val filtered = remember(songs, search, filterMode, isEs) {
        val q = search.trim().lowercase()
        songs.filter { s ->
            val passFilter = when (filterMode) {
                1 -> s.isSingAlong
                2 -> !s.isSingAlong
                else -> true
            }
            val passQuery = q.isEmpty() ||
                s.titleEn.lowercase().contains(q) ||
                s.titleEs.lowercase().contains(q) ||
                s.sourceLabelEn.lowercase().contains(q)
            passFilter && passQuery
        }
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = if (isEs) "🎵 Biblioteca Completa de ${songs.size} Canciones Preestablecidas (28 Cantos + 68 MIDIs)"
                else "🎵 Complete ${songs.size} Preset Songs Library (28 Kids Sing-Alongs + 68 Sacred MIDIs)",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                placeholder = { Text(if (isEs) "Buscar entre 96 canciones y MIDIs..." else "Search 96 songs, hymns & MIDIs...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("kids_music_96_search")
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = filterMode == 0,
                    onClick = { filterMode = 0 },
                    label = { Text(if (isEs) "Todas (${songs.size})" else "All (${songs.size})") }
                )
                FilterChip(
                    selected = filterMode == 1,
                    onClick = { filterMode = 1 },
                    label = { Text(if (isEs) "Cantos (28)" else "Sing-Alongs (28)") }
                )
                FilterChip(
                    selected = filterMode == 2,
                    onClick = { filterMode = 2 },
                    label = { Text(if (isEs) "MIDIs (68)" else "MIDIs (68)") }
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 360.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filtered.forEach { song ->
                    val isSelected = activeSong?.id == song.id
                    val isExpanded = expandedTabSongId == song.id
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f) else MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                if (song.artworkRes != null) {
                                    Image(
                                        painter = painterResource(id = song.artworkRes),
                                        contentDescription = if (isEs) song.titleEs else song.titleEn,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.size(44.dp).clip(RoundedCornerShape(10.dp))
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isEs) song.titleEs else song.titleEn,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${if (isEs) song.sourceLabelEs else song.sourceLabelEn} • ${song.keySignature} • ${song.bpm} BPM",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                FilledTonalButton(
                                    onClick = { onPlayFollowNotes(song, false) },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isEs) "Seguir Notas" else "Follow Notes")
                                }
                                if (song.isSingAlong) {
                                    OutlinedButton(
                                        onClick = { onPlayFollowNotes(song, true) },
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(if (isEs) "🎤 Cantar" else "🎤 Sing")
                                    }
                                }
                                OutlinedButton(
                                    onClick = { expandedTabSongId = if (isExpanded) null else song.id },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(if (isExpanded) (if (isEs) "Ocultar" else "Hide") else (if (isEs) "Letra / Tab" else "Lyrics / Tab"))
                                }
                            }
                            if (isExpanded) {
                                Text(
                                    text = if (isEs) song.lyricsEs else song.lyricsEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (song.guitarTab.isNotBlank()) {
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = song.guitarTab,
                                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                                            modifier = Modifier.padding(8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun midiToNoteLabel(midi: Int): String {
    val names = arrayOf("C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B")
    val octave = (midi / 12) - 1
    return "${names[((midi % 12) + 12) % 12]}$octave"
}

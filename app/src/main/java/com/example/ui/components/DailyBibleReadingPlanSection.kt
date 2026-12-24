package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.model.CompanionMode
import com.example.data.model.UserPreferencesState
import com.example.data.offline.BibleReaderCharacter
import com.example.data.offline.DailyBibleReadingDay
import com.example.data.offline.OfflineDailyBiblePlanData
import com.example.media.VoiceProfile

/**
 * Daily Bible Reading Plan with Persistent Pause & Continue Later,
 * Choice of Character/Personality Voice Reader, Daily Prayers & Reflections,
 * and Live AI Voice Chatbot Q&A about any verse or passage.
 */
@Composable
fun DailyBibleReadingPlanSection(
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    isListeningVoice: Boolean,
    onSpeakSegment: (id: String, text: String, profile: VoiceProfile, onFinished: (() -> Unit)?) -> Unit,
    onStopSpeaking: () -> Unit,
    onSaveBibleProgress: (dayIndex: Int, segmentIndex: Int) -> Unit,
    onSelectReaderCharacter: (String) -> Unit,
    onMarkDayCompleted: (dayIndex: Int) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit,
    onStartVoiceQuestion: (onFinalTranscript: (String) -> Unit) -> Unit,
    onStopVoiceQuestion: () -> Unit
) {
    val context = LocalContext.current
    val plan = OfflineDailyBiblePlanData.readingPlan
    val safeSavedDay = prefs.dailyBibleDayIndex.coerceIn(0, plan.lastIndex)

    var selectedDayIndex by remember(safeSavedDay) { mutableIntStateOf(safeSavedDay) }
    val currentDay: DailyBibleReadingDay = plan[selectedDayIndex.coerceIn(0, plan.lastIndex)]
    val safeSavedSegment = if (selectedDayIndex == safeSavedDay) {
        prefs.dailyBibleSegmentIndex.coerceIn(0, currentDay.segments.lastIndex)
    } else {
        0
    }
    var activeSegmentIndex by remember(selectedDayIndex, safeSavedSegment) {
        mutableIntStateOf(safeSavedSegment)
    }
    var isAutoPlayingPlan by remember(selectedDayIndex) { mutableStateOf(false) }
    var customQuestion by remember { mutableStateOf("") }
    var micPermissionHint by remember { mutableStateOf<String?>(null) }

    val selectedCharacter = remember(prefs.dailyBibleReaderCharacter) {
        BibleReaderCharacter.fromKey(prefs.dailyBibleReaderCharacter)
    }
    val readerVoiceProfile = remember(selectedCharacter, prefs.jesusVoice, prefs.maryVoice, isEs) {
        selectedCharacter.toVoiceProfile(prefs.jesusVoice, prefs.maryVoice, isEs)
    }

    val currentSegmentAudioId = "daily_bible_d${selectedDayIndex}_s${activeSegmentIndex}"
    val isCurrentlyReadingBible = speakingId?.startsWith("daily_bible_d${selectedDayIndex}_") == true

    fun startReadingFrom(segIdx: Int) {
        val clamped = segIdx.coerceIn(0, currentDay.segments.lastIndex)
        activeSegmentIndex = clamped
        isAutoPlayingPlan = true
        onSaveBibleProgress(selectedDayIndex, clamped)

        val seg = currentDay.segments[clamped]
        val spokenText = if (isEs) {
            "${seg.verseLabel}. ${seg.textEs}"
        } else {
            "${seg.verseLabel}. ${seg.textEn}"
        }
        val audioId = "daily_bible_d${selectedDayIndex}_s$clamped"
        onSpeakSegment(audioId, spokenText, readerVoiceProfile) {
            if (clamped < currentDay.segments.lastIndex) {
                startReadingFrom(clamped + 1)
            } else {
                isAutoPlayingPlan = false
                onMarkDayCompleted(selectedDayIndex)
                onSaveBibleProgress(selectedDayIndex, clamped)
            }
        }
    }

    fun pauseReadingAndSave() {
        isAutoPlayingPlan = false
        onStopSpeaking()
        onSaveBibleProgress(selectedDayIndex, activeSegmentIndex)
    }

    fun sendContextualQuestion(userQuestion: String) {
        val trimmed = userQuestion.trim()
        if (trimmed.isEmpty()) return
        val passageTitle = if (isEs) currentDay.titleEs else currentDay.titleEn
        val passageRef = if (isEs) currentDay.referenceEs else currentDay.referenceEn
        val activeSeg = currentDay.segments.getOrNull(activeSegmentIndex)
        val activeExcerpt = activeSeg?.let {
            if (isEs) "${it.verseLabel}: ${it.textEs}" else "${it.verseLabel}: ${it.textEn}"
        }.orEmpty()
        val fullPrompt = if (isEs) {
            "Estoy leyendo mi Lectura Bíblica Diaria — Día ${currentDay.dayNumber}: '$passageTitle' ($passageRef). Versículo actual ($activeExcerpt). Mi pregunta es: $trimmed"
        } else {
            "I am reading my Daily Bible Reading — Day ${currentDay.dayNumber}: '$passageTitle' ($passageRef). Current verse ($activeExcerpt). My question is: $trimmed"
        }
        customQuestion = ""
        onAskCharacterLive(selectedCharacter.companionMode, fullPrompt)
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            micPermissionHint = null
            onStartVoiceQuestion { spoken ->
                sendContextualQuestion(spoken)
            }
        } else {
            micPermissionHint = if (isEs) {
                "Activa el permiso del micrófono para preguntar con tu voz, o escribe tu pregunta abajo."
            } else {
                "Enable microphone permission to ask by voice, or type your question below."
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("daily_bible_reading_plan_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Progress & Resume Hero Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) {
                                "PLAN DE LECTURA BÍBLICA DIARIA • DÍA ${currentDay.dayNumber}/${plan.size}"
                            } else {
                                "DAILY BIBLE READING PLAN • DAY ${currentDay.dayNumber}/${plan.size}"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isEs) currentDay.titleEs else currentDay.titleEn,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "${if (isEs) currentDay.referenceEs else currentDay.referenceEn} • ${if (isEs) currentDay.testamentTagEs else currentDay.testamentTagEn}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.82f)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "${prefs.completedBibleDays.size}/${plan.size}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }

                LinearProgressIndicator(
                    progress = { (prefs.completedBibleDays.size.toFloat() / plan.size.toFloat()).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                )

                // Saved Pause Bookmark Banner
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isEs) {
                                "Marcador guardado: Día ${safeSavedDay + 1} • Parte ${prefs.dailyBibleSegmentIndex + 1} (${selectedCharacter.labelEs}). Pausa cuando quieras y continúa después exactamente aquí."
                            } else {
                                "Saved bookmark: Day ${safeSavedDay + 1} • Part ${prefs.dailyBibleSegmentIndex + 1} (${selectedCharacter.labelEn}). Pause anytime and continue later right where you left off."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // 2. Day Selector Strip (Days 1..24)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            itemsIndexed(plan) { idx, day ->
                val isSelected = idx == selectedDayIndex
                val isCompleted = prefs.completedBibleDays.contains(idx)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        pauseReadingAndSave()
                        selectedDayIndex = idx
                        activeSegmentIndex = 0
                        onSaveBibleProgress(idx, 0)
                    },
                    label = {
                        Text(if (isEs) "Día ${day.dayNumber}" else "Day ${day.dayNumber}")
                    },
                    leadingIcon = if (isCompleted) {
                        {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    } else null,
                    modifier = Modifier.testTag("bible_plan_day_${day.dayNumber}")
                )
            }
        }

        // 3. Choice of Character / Personality Reading It
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RecordVoiceOver,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Column {
                        Text(
                            text = if (isEs) "Elige Quién Lee la Biblia Contigo" else "Choose Who Reads Scripture With You",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "${selectedCharacter.labelEs} • ${selectedCharacter.roleTagEs}"
                            } else {
                                "${selectedCharacter.labelEn} • ${selectedCharacter.roleTagEn}"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(BibleReaderCharacter.entries) { character ->
                        FilterChip(
                            selected = character == selectedCharacter,
                            onClick = {
                                onSelectReaderCharacter(character.key)
                                if (isCurrentlyReadingBible) {
                                    pauseReadingAndSave()
                                }
                            },
                            label = {
                                Text(if (isEs) character.labelEs else character.labelEn)
                            },
                            modifier = Modifier.testTag("bible_reader_char_${character.key.lowercase()}")
                        )
                    }
                }

                // Pause / Continue / Prev / Next / Restart Transport Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = {
                            val prev = (activeSegmentIndex - 1).coerceAtLeast(0)
                            if (isCurrentlyReadingBible) {
                                startReadingFrom(prev)
                            } else {
                                activeSegmentIndex = prev
                                onSaveBibleProgress(selectedDayIndex, prev)
                            }
                        },
                        modifier = Modifier.testTag("bible_reader_prev_verse")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SkipPrevious,
                            contentDescription = if (isEs) "Versículo anterior" else "Previous verse"
                        )
                    }

                    Button(
                        onClick = {
                            if (isCurrentlyReadingBible) {
                                pauseReadingAndSave()
                            } else {
                                startReadingFrom(activeSegmentIndex)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("bible_reader_play_pause_button")
                    ) {
                        Icon(
                            imageVector = if (isCurrentlyReadingBible) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            when {
                                isCurrentlyReadingBible -> if (isEs) "Pausar y Guardar" else "Pause & Save Place"
                                activeSegmentIndex > 0 -> if (isEs) "Continuar (Parte ${activeSegmentIndex + 1})" else "Continue (Part ${activeSegmentIndex + 1})"
                                else -> if (isEs) "Escuchar con ${selectedCharacter.labelEs}" else "Read Aloud (${selectedCharacter.labelEn})"
                            }
                        )
                    }

                    IconButton(
                        onClick = {
                            val next = (activeSegmentIndex + 1).coerceAtMost(currentDay.segments.lastIndex)
                            if (isCurrentlyReadingBible) {
                                startReadingFrom(next)
                            } else {
                                activeSegmentIndex = next
                                onSaveBibleProgress(selectedDayIndex, next)
                            }
                        },
                        modifier = Modifier.testTag("bible_reader_next_verse")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SkipNext,
                            contentDescription = if (isEs) "Siguiente versículo" else "Next verse"
                        )
                    }

                    IconButton(
                        onClick = {
                            pauseReadingAndSave()
                            activeSegmentIndex = 0
                            onSaveBibleProgress(selectedDayIndex, 0)
                        },
                        modifier = Modifier.testTag("bible_reader_restart_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = if (isEs) "Reiniciar día" else "Restart day"
                        )
                    }
                }
            }
        }

        // 4. Segmented Scripture Verses (tap any verse to read or bookmark right there!)
        currentDay.segments.forEachIndexed { segIdx, seg ->
            val isActive = segIdx == activeSegmentIndex
            val isSpeakingThis = speakingId == "daily_bible_d${selectedDayIndex}_s$segIdx"
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isActive) {
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.78f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ),
                border = BorderStroke(
                    width = if (isActive) 1.5.dp else 1.dp,
                    color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        activeSegmentIndex = segIdx
                        onSaveBibleProgress(selectedDayIndex, segIdx)
                    }
                    .testTag("bible_segment_${selectedDayIndex}_$segIdx")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${seg.verseLabel} • ${if (isEs) "Parte" else "Part"} ${segIdx + 1}/${currentDay.segments.size}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        FilledTonalButton(
                            onClick = {
                                if (isSpeakingThis) {
                                    pauseReadingAndSave()
                                } else {
                                    startReadingFrom(segIdx)
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (isSpeakingThis) Icons.Rounded.Pause else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                if (isSpeakingThis) (if (isEs) "Pausar" else "Pause")
                                else (if (isEs) "Leer Aquí" else "Read Here")
                            )
                        }
                    }
                    Text(
                        text = "“${if (isEs) seg.textEs else seg.textEn}”",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // 5. Paired Daily Reflection & Daily Prayer Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.52f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Spa,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (isEs) "Reflexión y Oración del Día" else "Daily Reflection & Daily Prayer",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                    val reflAudioId = "daily_bible_prayer_$selectedDayIndex"
                    val isSpeakingPrayer = speakingId == reflAudioId
                    IconButton(
                        onClick = {
                            if (isSpeakingPrayer) {
                                onStopSpeaking()
                            } else {
                                val text = if (isEs) {
                                    "Reflexión del día: ${currentDay.dailyReflectionEs} Oración del día: ${currentDay.dailyPrayerEs}"
                                } else {
                                    "Daily Reflection: ${currentDay.dailyReflectionEn} Daily Prayer: ${currentDay.dailyPrayerEn}"
                                }
                                onSpeakSegment(reflAudioId, text, readerVoiceProfile, null)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (isSpeakingPrayer) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isEs) "Escuchar reflexión y oración" else "Listen to reflection and prayer",
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
                Text(
                    text = if (isEs) currentDay.dailyReflectionEs else currentDay.dailyReflectionEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isEs) "Oración Diaria" else "Daily Prayer",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isEs) currentDay.dailyPrayerEs else currentDay.dailyPrayerEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                val isCompleted = prefs.completedBibleDays.contains(selectedDayIndex)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            onMarkDayCompleted(selectedDayIndex)
                            if (selectedDayIndex < plan.lastIndex) {
                                val nextDay = selectedDayIndex + 1
                                selectedDayIndex = nextDay
                                activeSegmentIndex = 0
                                onSaveBibleProgress(nextDay, 0)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("bible_plan_mark_complete_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isCompleted) {
                                if (isEs) "Completado • Siguiente Día" else "Completed • Next Day"
                            } else {
                                if (isEs) "Completar Día ${currentDay.dayNumber}" else "Complete Day ${currentDay.dayNumber}"
                            }
                        )
                    }
                }
            }
        }

        // 6. Integrated AI Voice Chatbot Q&A About This Passage
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Column {
                        Text(
                            text = if (isEs) {
                                "Pregúntale por Voz o Chat a ${selectedCharacter.labelEs}"
                            } else {
                                "AI Voice & Chat Q&A with ${selectedCharacter.labelEn}"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "¿Tienes dudas sobre este pasaje? Habla o escribe y te responderá en voz alta."
                            } else {
                                "Have a question about this scripture? Speak or type and hear a live voice response."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                // Quick Question Chips
                val quickPrompts = remember(isEs) {
                    if (isEs) {
                        listOf(
                            "¿Qué significa este pasaje para mi vida hoy?",
                            "Explícame el contexto histórico de estos versículos",
                            "Ora conmigo sobre esta lectura"
                        )
                    } else {
                        listOf(
                            "What does this passage mean for my life today?",
                            "Explain the historical background of these verses",
                            "Pray with me over today's reading"
                        )
                    }
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(quickPrompts) { prompt ->
                        AssistChip(
                            onClick = { sendContextualQuestion(prompt) },
                            label = { Text(prompt) }
                        )
                    }
                }

                // Voice Mic + Text Question Input
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = customQuestion,
                        onValueChange = { customQuestion = it },
                        placeholder = {
                            Text(
                                if (isEs) "Pregunta sobre este pasaje..."
                                else "Ask any question about this passage..."
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("bible_qa_question_input")
                    )
                    IconButton(
                        onClick = {
                            if (isListeningVoice) {
                                onStopVoiceQuestion()
                            } else {
                                val hasMic = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasMic) {
                                    micPermissionHint = null
                                    onStartVoiceQuestion { spoken ->
                                        sendContextualQuestion(spoken)
                                    }
                                } else {
                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        },
                        modifier = Modifier.testTag("bible_qa_voice_mic_button")
                    ) {
                        Icon(
                            imageVector = if (isListeningVoice) Icons.Rounded.Stop else Icons.Rounded.Mic,
                            contentDescription = if (isEs) "Preguntar con voz" else "Ask by voice",
                            tint = if (isListeningVoice) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = { sendContextualQuestion(customQuestion) },
                        enabled = customQuestion.isNotBlank(),
                        modifier = Modifier.testTag("bible_qa_send_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = if (isEs) "Enviar pregunta" else "Send question",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                if (isListeningVoice) {
                    Text(
                        text = if (isEs) "Escuchando tu pregunta sobre el pasaje..." else "Listening for your scripture question...",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (micPermissionHint != null) {
                    Text(
                        text = micPermissionHint.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

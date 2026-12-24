package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WbSunny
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.CompanionMode
import com.example.data.model.UserPreferencesState
import com.example.data.offline.OfflineKidsGardenData
import com.example.data.offline.OfflineSacramentsPrepData
import com.example.data.offline.SacramentTrack
import com.example.media.SacredMusicTrack
import com.example.media.VoiceProfile

/**
 * Interactive First Holy Communion & Confirmation Preparation Center (100% Offline Ready)
 * featuring progress tracking, interactive lessons, Confirmation Saint picker, quizzes,
 * mood music, AND live companion coaching with Jesus, Holy Mother Mary & Saint Juan Diego!
 */
@Composable
fun SacramentsPrepSection(
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (mode: CompanionMode, prompt: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTrack by remember { mutableStateOf(SacramentTrack.FIRST_COMMUNION) }
    var completedIds by remember { mutableStateOf(setOf<String>()) }
    var chosenConfirmationSaint by remember { mutableStateOf<String?>(null) }

    val trackLessons = remember(selectedTrack) {
        OfflineSacramentsPrepData.lessons.filter { it.track == selectedTrack }
    }
    val completedInTrack = trackLessons.count { completedIds.contains(it.id) }
    val progress = completedInTrack.toFloat() / trackLessons.size.coerceAtLeast(1).toFloat()

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header & Track Switcher
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (isEs) {
                        "Preparación para Primera Comunión y Confirmación"
                    } else {
                        "First Holy Communion & Confirmation Prep"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) {
                        "Guías paso a paso, preguntas, quizzes y acompañamiento EN VIVO con Jesús, Madre María, San Juan Diego y los Ángeles—100% disponible sin conexión."
                    } else {
                        "Step-by-step guides, interactive quizzes, Saint chooser, and LIVE coaching with Jesus, Holy Mother Mary, Saint Juan Diego & Angels—100% offline ready!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SacramentTrack.entries.forEach { track ->
                        FilterChip(
                            selected = selectedTrack == track,
                            onClick = { selectedTrack = track },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (track == SacramentTrack.FIRST_COMMUNION) {
                                        Icons.Rounded.WbSunny
                                    } else {
                                        Icons.Rounded.LocalFireDepartment
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text(if (isEs) track.labelEs else track.labelEn) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("sacrament_track_${track.name.lowercase()}")
                        )
                    }
                }

                // Live Progress Meter + Live Companion Encouragement
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (isEs) {
                                "Progreso: $completedInTrack de ${trackLessons.size} pasos completados"
                            } else {
                                "Progress: $completedInTrack of ${trackLessons.size} steps completed"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${(progress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                    )
                }

                // Quick Live Mentor Bar — talk live with Jesus, Mary, or St. Juan Diego at any point!
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val trackName = if (isEs) selectedTrack.labelEs else selectedTrack.labelEn
                    item {
                        FilledTonalButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "Señor Jesús, llevo $completedInTrack de ${trackLessons.size} pasos en mi preparación de $trackName. ¿Puedes darme aliento y responder mis dudas en vivo?"
                                } else {
                                    "Lord Jesus, I've completed $completedInTrack of ${trackLessons.size} steps preparing for $trackName! Can You encourage me and guide my next step?"
                                }
                                onAskCharacterLive(CompanionMode.JESUS, prompt)
                            },
                            modifier = Modifier.testTag("sacrament_live_jesus")
                        ) {
                            Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Hablar con Jesús" else "Ask Jesus Live")
                        }
                    }
                    item {
                        FilledTonalButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "Santísima Madre María, me estoy preparando para mi $trackName (paso $completedInTrack/${trackLessons.size}). Acompáñame con tu ternura y consejos."
                                } else {
                                    "Holy Mother Mary, I am preparing for $trackName (step $completedInTrack/${trackLessons.size}). Please walk with me and share your warm advice!"
                                }
                                onAskCharacterLive(CompanionMode.MARY, prompt)
                            },
                            modifier = Modifier.testTag("sacrament_live_mary")
                        ) {
                            Text(if (isEs) "Hablar con María" else "Ask Mary Live")
                        }
                    }
                    item {
                        FilledTonalButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "¡Hola San Juan Diego! Llevo $completedInTrack de ${trackLessons.size} pasos en $trackName. ¡Anímame junto con los ángeles y amigos del jardín!"
                                } else {
                                    "Hola Saint Juan Diego! I'm on step $completedInTrack of ${trackLessons.size} in $trackName prep! Cheer me on with the angels!"
                                }
                                onAskCharacterLive(CompanionMode.JUAN_DIEGO, prompt)
                            },
                            modifier = Modifier.testTag("sacrament_live_juan_diego")
                        ) {
                            Text(if (isEs) "San Juan Diego" else "Ask St. Juan Diego")
                        }
                    }
                }
            }
        }

        // Mood-matched Cathedral Chorale music bar
        CompactMoodMusicBar(
            recommendedTrack = SacredMusicTrack.CATHEDRAL_CHORALE,
            isEs = isEs
        )

        // Interactive Lessons
        trackLessons.forEach { lesson ->
            var expanded by remember(lesson.id) { mutableStateOf(lesson.stepNumber == 1) }
            val isDone = completedIds.contains(lesson.id)
            val title = if (isEs) lesson.titleEs else lesson.titleEn
            val summary = if (isEs) lesson.summaryEs else lesson.summaryEn
            val steps = if (isEs) lesson.keyStepsEs else lesson.keyStepsEn
            val speaker = if (isEs) lesson.guideSpeakerNameEs else lesson.guideSpeakerNameEn
            val guideLine = if (isEs) lesson.guideLineEs else lesson.guideLineEn
            val audioId = "sacrament_${lesson.id}"
            val isSpeaking = speakingId == audioId

            val guideMode = when {
                lesson.guideSpeakerNameEn.contains("Mary") && !lesson.guideSpeakerNameEn.contains("Jesus") -> CompanionMode.MARY
                lesson.guideSpeakerNameEn.contains("Juan Diego") -> CompanionMode.JUAN_DIEGO
                lesson.guideSpeakerNameEn.contains("Jesus") && lesson.guideSpeakerNameEn.contains("Mary") -> CompanionMode.BOTH
                else -> CompanionMode.JESUS
            }
            val voiceProfile = when (guideMode) {
                CompanionMode.MARY -> VoiceProfile.Mary(prefs.maryVoice)
                CompanionMode.JUAN_DIEGO -> OfflineKidsGardenData.juanDiegoVoice
                else -> VoiceProfile.Jesus(prefs.jesusVoice)
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    width = if (isDone) 1.5.dp else 1.dp,
                    color = if (isDone) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sacrament_lesson_${lesson.id}")
            ) {
                Column(
                    modifier = Modifier
                        .clickable { expanded = !expanded }
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = {
                                completedIds = if (isDone) completedIds - lesson.id else completedIds + lesson.id
                            },
                            modifier = Modifier.testTag("sacrament_check_${lesson.id}")
                        ) {
                            Icon(
                                imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                contentDescription = if (isDone) {
                                    if (isEs) "Paso completado" else "Completed step"
                                } else {
                                    if (isEs) "Marcar paso completado" else "Mark step complete"
                                },
                                tint = if (isDone) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${if (isEs) "Paso" else "Step"} ${lesson.stepNumber} • ${lesson.scriptureRef}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Icon(
                            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null
                        )
                    }

                    AnimatedVisibility(visible = expanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(text = summary, style = MaterialTheme.typography.bodyMedium)
                            steps.forEach { bullet ->
                                Text(
                                    text = "• $bullet",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            // Inline Character Encouragement Card
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "✦ $speaker",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = "“$guideLine”",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        val full = "$title. $summary ${steps.joinToString(" ")} $speaker says: $guideLine"
                                        onSpeak(audioId, full, voiceProfile)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isSpeaking) (if (isEs) "Parar" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                                }
                                Button(
                                    onClick = {
                                        onAskCharacterLive(
                                            guideMode,
                                            if (isEs) lesson.liveChatPromptEs else lesson.liveChatPromptEn
                                        )
                                    },
                                    modifier = Modifier.weight(1.25f)
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isEs) "Charlar en Vivo" else "Ask Live")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Confirmation Saint Name Interactive Chooser
        if (selectedTrack == SacramentTrack.CONFIRMATION) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isEs) "Explora Nombres de Santos para Tu Confirmación" else "Explore Confirmation Saint Name Ideas",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(OfflineSacramentsPrepData.confirmationSaintIdeas) { s ->
                            val sName = if (isEs) s.nameEs else s.nameEn
                            FilterChip(
                                selected = chosenConfirmationSaint == sName,
                                onClick = { chosenConfirmationSaint = sName },
                                label = { Text("$sName (${s.feastDay})") }
                            )
                        }
                    }
                    val picked = OfflineSacramentsPrepData.confirmationSaintIdeas.firstOrNull {
                        (if (isEs) it.nameEs else it.nameEn) == chosenConfirmationSaint
                    }
                    if (picked != null) {
                        val sName = if (isEs) picked.nameEs else picked.nameEn
                        val pat = if (isEs) picked.patronageEs else picked.patronageEn
                        Text(
                            text = if (isEs) "Santo elegido: $sName • Patrono de: $pat" else "Chosen Saint: $sName • Patron of: $pat",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        FilledTonalButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "Estoy pensando elegir a $sName ($pat) como mi Santo de Confirmación. Jesús, Madre María y San Juan Diego, ¿qué virtudes puedo imitar de $sName?"
                                } else {
                                    "I am thinking of choosing $sName ($pat) as my Confirmation Saint! Jesus, Mother Mary, and Saint Juan Diego, what virtues can I imitate from $sName?"
                                }
                                onAskCharacterLive(CompanionMode.BOTH, prompt)
                            }
                        ) {
                            Text(if (isEs) "Hablar sobre $sName en Vivo" else "Talk About $sName Live")
                        }
                    }
                }
            }
        }

        // Track Interactive Quiz
        InteractiveQuizCard(
            title = if (selectedTrack == SacramentTrack.FIRST_COMMUNION) {
                if (isEs) "Quiz de Primera Comunión" else "First Holy Communion Readiness Quiz"
            } else {
                if (isEs) "Quiz de Confirmación y Espíritu Santo" else "Confirmation & Holy Spirit Readiness Quiz"
            },
            subtitle = if (isEs) {
                "Comprueba tu preparación sin conexión y celebra tu progreso"
            } else {
                "Check your readiness offline and celebrate your progress!"
            },
            questions = if (selectedTrack == SacramentTrack.FIRST_COMMUNION) {
                OfflineSacramentsPrepData.firstCommunionQuiz
            } else {
                OfflineSacramentsPrepData.confirmationQuiz
            },
            isEs = isEs,
            hostVoice = VoiceProfile.Jesus(prefs.jesusVoice),
            onSpeak = onSpeak,
            testTagPrefix = if (selectedTrack == SacramentTrack.FIRST_COMMUNION) "first_communion_quiz" else "confirmation_quiz"
        )
    }
}

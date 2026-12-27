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
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WaterDrop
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
import com.example.data.offline.OfflineSacramentsExpandedData
import com.example.data.offline.OfflineSacramentsPrepData
import com.example.data.offline.SacramentTrack
import com.example.media.SacredMusicTrack
import com.example.media.VoiceProfile

/**
 * Interactive Sacraments Preparation Center (100% Offline Ready) covering
 * Baptism, First Holy Communion, Confirmation & Holy Matrimony with:
 * - Step-by-step lessons & completion progress tracking
 * - Essential Catholic Prayers checklist with audio narration & Catechism CCC deep-links
 * - Direct links to the full Catechism of the Catholic Church (CCC §§ 1–2865)
 * - Confirmation Saint chooser, interactive quizzes, mood music & LIVE companion coaching!
 */
@Composable
fun SacramentsPrepSection(
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (mode: CompanionMode, prompt: String) -> Unit,
    onOpenCatechismSection: (sectionId: String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedTrack by remember { mutableStateOf(SacramentTrack.FIRST_COMMUNION) }
    var completedIds by remember { mutableStateOf(setOf<String>()) }
    var memorizedPrayerIds by remember { mutableStateOf(setOf<String>()) }
    var prayersExpanded by remember { mutableStateOf(true) }
    var chosenConfirmationSaint by remember { mutableStateOf<String?>(null) }

    val trackLessons = remember(selectedTrack) {
        OfflineSacramentsPrepData.lessons.filter { it.track == selectedTrack }
    }
    val trackPrayers = remember(selectedTrack) {
        OfflineSacramentsExpandedData.essentialSacramentPrayers.filter { selectedTrack in it.tracks }
    }
    val completedInTrack = trackLessons.count { completedIds.contains(it.id) }
    val progress = completedInTrack.toFloat() / trackLessons.size.coerceAtLeast(1).toFloat()
    val trackCccRange = OfflineSacramentsExpandedData.catechismRangeFor(selectedTrack)
    val trackCccSectionId = OfflineSacramentsExpandedData.catechismSectionIdFor(selectedTrack)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header & 4-Track Switcher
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
                        "Sacramentos: Bautismo, Primera Comunión, Confirmación y Matrimonio"
                    } else {
                        "Sacraments Prep: Baptism, Communion, Confirmation & Marriage"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) {
                        "Guías paso a paso, todas las oraciones esenciales para triunfar, enlaces directos al Catecismo Completo (CCC), quizzes y acompañamiento EN VIVO—100% sin conexión."
                    } else {
                        "Complete step-by-step guides, all essential prayers to succeed, direct links into the Full Catechism (CCC), interactive quizzes & LIVE coaching—100% offline ready!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SacramentTrack.entries) { track ->
                        val icon = when (track) {
                            SacramentTrack.BAPTISM -> Icons.Rounded.WaterDrop
                            SacramentTrack.FIRST_COMMUNION -> Icons.Rounded.WbSunny
                            SacramentTrack.CONFIRMATION -> Icons.Rounded.LocalFireDepartment
                            SacramentTrack.MARRIAGE -> Icons.Rounded.Favorite
                        }
                        FilterChip(
                            selected = selectedTrack == track,
                            onClick = { selectedTrack = track },
                            leadingIcon = {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text(if (isEs) track.labelEs else track.labelEn) },
                            modifier = Modifier.testTag("sacrament_track_${track.name.lowercase()}")
                        )
                    }
                }

                // Direct Deep-Link Button to Complete Catechism Section
                FilledTonalButton(
                    onClick = { onOpenCatechismSection(trackCccSectionId) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sacrament_open_catechism_${selectedTrack.name.lowercase()}")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (isEs) {
                            "Leer Enseñanza Completa del Catecismo ($trackCccRange)"
                        } else {
                            "Read Full Catechism Teaching ($trackCccRange)"
                        }
                    )
                }

                // Live Progress Meter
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

                // Quick Live Mentor Bar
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
                                    "Santísima Madre María, me estoy preparando para $trackName (paso $completedInTrack/${trackLessons.size}). Acompáñame con tu ternura y consejos."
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
                                    "¡Hola San Juan Diego! Llevo $completedInTrack de ${trackLessons.size} pasos en $trackName. ¡Anímame junto con los ángeles!"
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

        // Essential Prayers Needed to Succeed for this Sacrament (Expandable + Memorized Checkboxes + Catechism Links)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sacrament_essential_prayers_card")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { prayersExpanded = !prayersExpanded },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        val learnedCount = trackPrayers.count { it.id in memorizedPrayerIds }
                        Text(
                            text = if (isEs) {
                                "Oraciones Esenciales para Triunfar ($learnedCount/${trackPrayers.size} practicadas)"
                            } else {
                                "Essential Prayers to Know & Practice ($learnedCount/${trackPrayers.size} practiced)"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Escucha, memoriza y abre la enseñanza del Catecismo correspondiente a cada oración."
                            } else {
                                "Listen aloud, check off as you memorize, and jump straight to the matching Catechism teaching."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                        )
                    }
                    Icon(
                        imageVector = if (prayersExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (isEs) "Mostrar oraciones" else "Toggle essential prayers"
                    )
                }

                AnimatedVisibility(visible = prayersExpanded) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        trackPrayers.forEach { prayer ->
                            val isLearned = prayer.id in memorizedPrayerIds
                            val pTitle = if (isEs) prayer.titleEs else prayer.titleEn
                            val pText = if (isEs) prayer.textEs else prayer.textEn
                            val pTip = if (isEs) prayer.tipEs else prayer.tipEn
                            val audioId = "sacrament_prayer_${prayer.id}"
                            val isSpeaking = speakingId == audioId

                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    1.dp,
                                    if (isLearned) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        IconButton(
                                            onClick = {
                                                memorizedPrayerIds = if (isLearned) {
                                                    memorizedPrayerIds - prayer.id
                                                } else {
                                                    memorizedPrayerIds + prayer.id
                                                }
                                            },
                                            modifier = Modifier.testTag("sacrament_prayer_check_${prayer.id}")
                                        ) {
                                            Icon(
                                                imageVector = if (isLearned) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                                contentDescription = if (isEs) "Marcar oración aprendida" else "Mark prayer practiced",
                                                tint = if (isLearned) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = pTitle,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = prayer.cccReference,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                    Text(
                                        text = pText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "✦ $pTip",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        OutlinedButton(
                                            onClick = {
                                                onSpeak(
                                                    audioId,
                                                    "$pTitle. $pText",
                                                    VoiceProfile.Mary(prefs.maryVoice)
                                                )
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
                                        FilledTonalButton(
                                            onClick = { onOpenCatechismSection(prayer.cccSectionId) },
                                            modifier = Modifier.weight(1.1f)
                                        ) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isEs) "Ver Catecismo" else "Open CCC")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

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
            val linkedCccId = OfflineSacramentsExpandedData.catechismSectionIdForLesson(lesson)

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

                            OutlinedButton(
                                onClick = { onOpenCatechismSection(linkedCccId) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    if (isEs) "Abrir Enseñanza Relacionada en el Catecismo"
                                    else "Open Linked Teaching in Complete Catechism"
                                )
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

        // Track Interactive Quiz (supports all 4 Sacraments!)
        val quizTitle = when (selectedTrack) {
            SacramentTrack.BAPTISM -> if (isEs) "Quiz de Bautismo" else "Baptism Readiness Quiz"
            SacramentTrack.FIRST_COMMUNION -> if (isEs) "Quiz de Primera Comunión" else "First Holy Communion Readiness Quiz"
            SacramentTrack.CONFIRMATION -> if (isEs) "Quiz de Confirmación y Espíritu Santo" else "Confirmation & Holy Spirit Readiness Quiz"
            SacramentTrack.MARRIAGE -> if (isEs) "Quiz de Santo Matrimonio" else "Holy Matrimony Readiness Quiz"
        }
        val quizQuestions = when (selectedTrack) {
            SacramentTrack.BAPTISM -> OfflineSacramentsExpandedData.baptismQuiz
            SacramentTrack.FIRST_COMMUNION -> OfflineSacramentsPrepData.firstCommunionQuiz
            SacramentTrack.CONFIRMATION -> OfflineSacramentsPrepData.confirmationQuiz
            SacramentTrack.MARRIAGE -> OfflineSacramentsExpandedData.marriageQuiz
        }
        val quizPrefix = when (selectedTrack) {
            SacramentTrack.BAPTISM -> "baptism_quiz"
            SacramentTrack.FIRST_COMMUNION -> "first_communion_quiz"
            SacramentTrack.CONFIRMATION -> "confirmation_quiz"
            SacramentTrack.MARRIAGE -> "marriage_quiz"
        }

        InteractiveQuizCard(
            title = quizTitle,
            subtitle = if (isEs) {
                "Comprueba tu preparación sin conexión y celebra tu progreso"
            } else {
                "Check your readiness offline and celebrate your progress!"
            },
            questions = quizQuestions,
            isEs = isEs,
            hostVoice = VoiceProfile.Jesus(prefs.jesusVoice),
            onSpeak = onSpeak,
            testTagPrefix = quizPrefix
        )
    }
}

package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.OfflineDailyRevolvingDevotionsData
import com.example.media.VoiceProfile
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Front-page card on TodayScreen featuring a revolving, day-by-day changing
 * Daily Prayer, Daily Devotional, and Daily Reflection (with Previous/Next/Today browsing,
 * TTS narration, Journal reflection shortcut, and Companion chat).
 */
@Composable
fun FrontPageRevolvingDailyDevotionCard(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit,
    onOpenConverse: () -> Unit,
    modifier: Modifier = Modifier
) {
    var dayOffset by remember { mutableIntStateOf(0) }
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Daily Prayer, 1 = Daily Devotional, 2 = Daily Reflection

    val entry = remember(dayOffset) {
        OfflineDailyRevolvingDevotionsData.entryAtOffset(dayOffset)
    }
    val dateLabel = remember(dayOffset, isEs) {
        val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, dayOffset) }
        val fmt = SimpleDateFormat(
            if (isEs) "EEE d 'de' MMM" else "EEE, MMM d",
            if (isEs) Locale.forLanguageTag("es") else Locale.US
        )
        fmt.format(Date(cal.timeInMillis))
    }

    val audioId = "revolving_daily_${entry.dayIndex}_$activeTab"
    val isSpeaking = speakingId == audioId

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("front_revolving_daily_devotion_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header with Date + Day Rotation Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = if (isEs) "Oración, Devocional y Reflexión Diaria" else "Daily Revolving Prayer, Devotional & Reflection",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${if (dayOffset == 0) (if (isEs) "Hoy • " else "Today • ") else ""}$dateLabel • ${if (isEs) entry.themeEs else entry.themeEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { dayOffset -= 1 },
                        modifier = Modifier.testTag("revolving_daily_prev_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronLeft,
                            contentDescription = if (isEs) "Día anterior" else "Previous day"
                        )
                    }
                    if (dayOffset != 0) {
                        IconButton(
                            onClick = { dayOffset = 0 },
                            modifier = Modifier.testTag("revolving_daily_today_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Today,
                                contentDescription = if (isEs) "Volver a hoy" else "Back to today",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    IconButton(
                        onClick = { dayOffset += 1 },
                        modifier = Modifier.testTag("revolving_daily_next_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = if (isEs) "Siguiente día" else "Next day"
                        )
                    }
                }
            }

            // Today's Revolving Scripture Banner
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.38f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "“${if (isEs) entry.scriptureVerseEs else entry.scriptureVerseEn}”",
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "— ${entry.scriptureRef}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // 3-Tab Switcher: Daily Prayer | Daily Devotional | Daily Reflection
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    label = { Text(if (isEs) "Oración" else "Prayer") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("revolving_tab_prayer")
                )
                FilterChip(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    label = { Text(if (isEs) "Devocional" else "Devotional") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("revolving_tab_devotional")
                )
                FilterChip(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    label = { Text(if (isEs) "Reflexión" else "Reflection") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("revolving_tab_reflection")
                )
            }

            // Active Section Content
            val sectionTitle = when (activeTab) {
                0 -> if (isEs) entry.dailyPrayerTitleEs else entry.dailyPrayerTitleEn
                1 -> if (isEs) entry.devotionalTitleEs else entry.devotionalTitleEn
                else -> if (isEs) entry.reflectionTitleEs else entry.reflectionTitleEn
            }
            val sectionBody = when (activeTab) {
                0 -> if (isEs) entry.dailyPrayerEs else entry.dailyPrayerEn
                1 -> if (isEs) entry.devotionalBodyEs else entry.devotionalBodyEn
                else -> if (isEs) entry.reflectionPromptEs else entry.reflectionPromptEn
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.28f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = sectionTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = sectionBody,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isEs) "Paso de hoy: ${entry.actionStepEs}" else "Today's Step: ${entry.actionStepEn}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            // Action Buttons: Listen, Reflect in Journal, Ask Companion
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledTonalButton(
                    onClick = {
                        val spoken = buildString {
                            append(if (isEs) entry.themeEs else entry.themeEn).append(". ")
                            append(if (isEs) entry.scriptureVerseEs else entry.scriptureVerseEn).append(". ")
                            append(sectionTitle).append(". ")
                            append(sectionBody).append(" ")
                            append(if (isEs) entry.actionStepEs else entry.actionStepEn)
                        }
                        onSpeak(audioId, spoken, VoiceProfile.Narrator)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("revolving_daily_listen_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                }
                OutlinedButton(
                    onClick = {
                        onReflectInJournal(
                            entry.scriptureRef,
                            if (isEs) entry.themeEs else entry.themeEn
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("revolving_daily_journal_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EditNote,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Diario" else "Journal")
                }
                IconButton(
                    onClick = onOpenConverse,
                    modifier = Modifier.testTag("revolving_daily_chat_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Forum,
                        contentDescription = if (isEs) "Hablar en Chat" else "Talk in Companion Chat",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

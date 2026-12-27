package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.data.offline.OfflineDailyGospelData
import com.example.media.VoiceProfile

/**
 * Front-Page Daily Gospel Reading & Reflection Card.
 * Rotates automatically every day (with Previous / Today / Next browsing), reads aloud
 * with natural chapter & verse pronunciation, and connects to Journal & AI Companion.
 */
@Composable
fun FrontPageDailyGospelCard(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onReflectInJournal: (title: String, prompt: String, scriptureRef: String) -> Unit,
    onOpenConverse: () -> Unit,
    modifier: Modifier = Modifier
) {
    var dayOffset by remember { mutableIntStateOf(0) }
    val entry = remember(dayOffset) { OfflineDailyGospelData.forDayOffset(dayOffset) }

    val bookLabel = if (isEs) entry.gospelBookEs else entry.gospelBookEn
    val title = if (isEs) entry.liturgicalTitleEs else entry.liturgicalTitleEn
    val reference = if (isEs) entry.referenceEs else entry.referenceEn
    val gospelText = if (isEs) entry.gospelTextEs else entry.gospelTextEn
    val reflection = if (isEs) entry.reflectionEs else entry.reflectionEn
    val livingStep = if (isEs) entry.livingWordStepEs else entry.livingWordStepEn
    val shortPrayer = if (isEs) entry.shortPrayerEs else entry.shortPrayerEn

    val audioId = "front_daily_gospel_${entry.id}"
    val isSpeaking = speakingId == audioId

    val dayBadge = when {
        dayOffset == 0 -> if (isEs) "Evangelio de Hoy" else "Today's Gospel"
        dayOffset > 0 -> if (isEs) "Evangelio +$dayOffset d" else "Gospel +$dayOffset d"
        else -> if (isEs) "Evangelio $dayOffset d" else "Gospel $dayOffset d"
    }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.34f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("front_daily_gospel_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header row with day switcher
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "$dayBadge • $bookLabel",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { dayOffset -= 1 },
                        modifier = Modifier.testTag("daily_gospel_prev_day")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronLeft,
                            contentDescription = if (isEs) "Evangelio anterior" else "Previous day Gospel"
                        )
                    }
                    IconButton(
                        onClick = { dayOffset += 1 },
                        modifier = Modifier.testTag("daily_gospel_next_day")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = if (isEs) "Evangelio siguiente" else "Next day Gospel"
                        )
                    }
                }
            }

            // Citation chip + Today reset pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "✝ $reference",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                if (dayOffset != 0) {
                    TextButton(
                        onClick = { dayOffset = 0 },
                        modifier = Modifier.testTag("daily_gospel_reset_today")
                    ) {
                        Text(if (isEs) "Volver a Hoy" else "Back to Today")
                    }
                }
            }

            // Gospel passage illuminated box
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.36f),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "“$gospelText”",
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp)
                )
            }

            // Daily Reflection
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (isEs) "Reflexión del Evangelio" else "Daily Gospel Reflection",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Text(
                    text = reflection,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Living Word step + Short Prayer
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (isEs) "Paso de Vida Hoy: $livingStep" else "Living the Gospel Today: $livingStep",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = if (isEs) "Oración: $shortPrayer" else "Prayer: $shortPrayer",
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.9f)
                    )
                }
            }

            // Action row: Listen, Journal, Ask Companion
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val narration = if (isEs) {
                            "Lectura del Santo Evangelio, $reference: $title. $gospelText Reflexión del día: $reflection Paso para hoy: $livingStep Oración: $shortPrayer"
                        } else {
                            "Daily Gospel reading, $reference: $title. $gospelText Daily reflection: $reflection Today's living step: $livingStep Prayer: $shortPrayer"
                        }
                        onSpeak(audioId, narration, VoiceProfile.Jesus())
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("daily_gospel_listen_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (isSpeaking) {
                            if (isEs) " Detener" else " Stop"
                        } else {
                            if (isEs) " Escuchar" else " Listen"
                        }
                    )
                }

                OutlinedButton(
                    onClick = {
                        val journalTitle = if (isEs) "Evangelio: $title" else "Daily Gospel: $title"
                        val body = if (isEs) {
                            "Lectura ($reference):\n“$gospelText”\n\nReflexión:\n$reflection\n\nPaso de vida: $livingStep\n\nOración:\n$shortPrayer"
                        } else {
                            "Reading ($reference):\n“$gospelText”\n\nReflection:\n$reflection\n\nLiving step: $livingStep\n\nPrayer:\n$shortPrayer"
                        }
                        onReflectInJournal(journalTitle, body, reference)
                    },
                    modifier = Modifier.testTag("daily_gospel_journal_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.BookmarkAdd,
                        contentDescription = if (isEs) "Guardar Evangelio en Diario" else "Save Gospel to Journal",
                        modifier = Modifier.size(18.dp)
                    )
                    Text(if (isEs) " Diario" else " Journal")
                }

                IconButton(
                    onClick = onOpenConverse,
                    modifier = Modifier.testTag("daily_gospel_converse_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Forum,
                        contentDescription = if (isEs) "Conversar sobre el Evangelio" else "Discuss Gospel with Companion",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

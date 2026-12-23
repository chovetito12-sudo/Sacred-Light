package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.EmojiEmotions
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FlutterDash
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.QuestionMark
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.GardenCastGroup
import com.example.data.model.GardenCompanion
import com.example.data.model.KidsBibleLesson
import com.example.data.offline.OfflineKidsGardenData
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.OliveSage
import com.example.ui.theme.OliveSageSoft
import com.example.ui.theme.RoseMary
import com.example.ui.theme.RoseMarySoft
import kotlinx.coroutines.delay

@Composable
fun GardenFriendsAndAngelsStrip(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val cast = OfflineKidsGardenData.gardenCompanions
    var activeCompanion by remember { mutableStateOf(cast.first()) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = if (isEs) {
                "Saluda a San Juan Diego, los Ángeles y Amigos"
            } else {
                "Tap to Meet St. Juan Diego, Angels & Friends"
            },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(cast, key = { it.id }) { companion ->
                val selected = activeCompanion.id == companion.id
                val (badgeBg, iconTint, iconVec) = when (companion.group) {
                    GardenCastGroup.LIAISON -> Triple(RoseMarySoft, RoseMary, Icons.Rounded.LocalFlorist)
                    GardenCastGroup.ANGEL -> Triple(CandleGoldLight, CandleGold, Icons.Rounded.AutoAwesome)
                    GardenCastGroup.KID_FRIEND -> Triple(OliveSageSoft, OliveSage, Icons.Rounded.EmojiEmotions)
                }

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (selected) badgeBg else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = if (selected) 2.dp else 1.dp,
                        color = if (selected) iconTint else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .clickable {
                            activeCompanion = companion
                            val greeting = if (isEs) companion.greetingEs else companion.greetingEn
                            onSpeak("garden_cast_${companion.id}", greeting, companion.voiceProfile)
                        }
                        .testTag("garden_cast_${companion.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(badgeBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = iconVec,
                                contentDescription = null,
                                tint = iconTint,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isEs) companion.nameEs else companion.nameEn,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) companion.group.labelEs else companion.group.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = iconTint
                            )
                        }
                    }
                }
            }
        }

        // Interactive Speech Bubble for selected Companion (St. Juan Diego, Angel, or Kid Friend)
        val audioId = "garden_cast_${activeCompanion.id}"
        val isSpeaking = speakingId == audioId
        val activeName = if (isEs) activeCompanion.nameEs else activeCompanion.nameEn
        val activeRole = if (isEs) activeCompanion.roleEs else activeCompanion.roleEn
        val activeGreeting = if (isEs) activeCompanion.greetingEs else activeCompanion.greetingEn
        val activeBio = if (isEs) activeCompanion.lessonBioEs else activeCompanion.lessonBioEn

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = activeName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = activeRole,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    FilledTonalButton(
                        onClick = { onSpeak(audioId, activeGreeting, activeCompanion.voiceProfile) },
                        modifier = Modifier.testTag("garden_cast_speak_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Hear Voice"))
                    }
                }
                Text(
                    text = "“$activeGreeting”",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = activeBio,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

private data class MemoryTile(
    val tileId: Int,
    val pairId: String,
    val labelEn: String,
    val labelEs: String,
    val iconKey: String,
    val isVirtueSide: Boolean
)

@Composable
fun VirtueMatchMemoryGame(
    isEs: Boolean,
    onWinVirtueStar: (String) -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var gameSeed by remember { mutableIntStateOf(0) }
    val deck = remember(gameSeed) {
        val raw = mutableListOf<MemoryTile>()
        var idCounter = 0
        OfflineKidsGardenData.memoryCardPairs.forEach { pair ->
            raw.add(MemoryTile(idCounter++, pair.pairId, pair.titleEn, pair.titleEs, pair.iconKey, false))
            raw.add(MemoryTile(idCounter++, pair.pairId, pair.virtueEn, pair.virtueEs, pair.iconKey, true))
        }
        raw.shuffled()
    }

    var matchedPairIds by remember(gameSeed) { mutableStateOf(emptySet<String>()) }
    var flippedTileIds by remember(gameSeed) { mutableStateOf(emptyList<Int>()) }
    var moves by remember(gameSeed) { mutableIntStateOf(0) }

    LaunchedEffect(flippedTileIds) {
        if (flippedTileIds.size == 2) {
            val first = deck.first { it.tileId == flippedTileIds[0] }
            val second = deck.first { it.tileId == flippedTileIds[1] }
            moves += 1
            if (first.pairId == second.pairId) {
                val updated = matchedPairIds + first.pairId
                matchedPairIds = updated
                flippedTileIds = emptyList()
                if (updated.size == OfflineKidsGardenData.memoryCardPairs.size) {
                    val starName = if (isEs) "Campeón de Virtudes" else "Virtue Memory Champion"
                    onWinVirtueStar(starName)
                    val celebration = if (isEs) {
                        "¡Bravo! ¡Encontraste todas las parejas de virtudes en el Jardín de San Juan Diego!"
                    } else {
                        "Hooray! You matched every virtue pair in Saint Juan Diego's Kids Garden!"
                    }
                    onSpeak("memory_win_$gameSeed", celebration, OfflineKidsGardenData.juanDiegoVoice)
                }
            } else {
                delay(750L)
                flippedTileIds = emptyList()
            }
        }
    }

    val isWon = matchedPairIds.size == OfflineKidsGardenData.memoryCardPairs.size

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) "Juego de Memoria de Virtudes" else "Virtue Match Memory Game",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isEs) {
                            "Empareja cada símbolo con su virtud • Movimientos: $moves"
                        } else {
                            "Match each sacred symbol with its virtue • Moves: $moves"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = { gameSeed += 1 },
                    modifier = Modifier.testTag("memory_game_reset")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = if (isEs) "Reiniciar juego" else "Restart memory game",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // 4 rows x 3 columns grid
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                deck.chunked(3).forEach { rowTiles ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowTiles.forEach { tile ->
                            val isMatched = matchedPairIds.contains(tile.pairId)
                            val isRevealed = isMatched || flippedTileIds.contains(tile.tileId)
                            val tileBg = when {
                                isMatched -> MaterialTheme.colorScheme.tertiaryContainer
                                isRevealed -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                            }
                            Surface(
                                color = tileBg,
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(
                                    width = if (isMatched) 1.5.dp else 1.dp,
                                    color = if (isMatched) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outlineVariant
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(78.dp)
                                    .clickable(enabled = !isRevealed && flippedTileIds.size < 2) {
                                        flippedTileIds = flippedTileIds + tile.tileId
                                    }
                                    .testTag("memory_tile_${tile.tileId}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = if (isRevealed) iconForKey(tile.iconKey) else Icons.Rounded.QuestionMark,
                                        contentDescription = null,
                                        tint = if (isMatched) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = if (isRevealed) {
                                            if (isEs) tile.labelEs else tile.labelEn
                                        } else {
                                            if (isEs) "Tocar" else "Flip"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = isWon) {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = if (isEs) {
                                "¡Ganaste una Estrella de Virtud en $moves movimientos!"
                            } else {
                                "You earned a Virtue Star in $moves moves!"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }
        }
    }
}

private fun iconForKey(key: String): ImageVector = when (key) {
    "rose" -> Icons.Rounded.LocalFlorist
    "dove" -> Icons.Rounded.FlutterDash
    "angel" -> Icons.Rounded.AutoAwesome
    "earth" -> Icons.Rounded.Eco
    "heart" -> Icons.Rounded.Favorite
    else -> Icons.Rounded.Star
}

@Composable
fun KidsBibleLessonCard(
    lesson: KidsBibleLesson,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val host = remember(lesson.hostCompanionId) {
        OfflineKidsGardenData.gardenCompanions.firstOrNull { it.id == lesson.hostCompanionId }
            ?: OfflineKidsGardenData.gardenCompanions.first()
    }
    val audioId = "kids_lesson_${lesson.id}"
    val isSpeaking = speakingId == audioId
    val title = if (isEs) lesson.titleEs else lesson.titleEn
    val summary = if (isEs) lesson.summaryEs else lesson.summaryEn
    val takeaways = if (isEs) lesson.keyTakeawaysEs else lesson.keyTakeawaysEn
    val challenge = if (isEs) lesson.kindChallengeEs else lesson.kindChallengeEn
    val hostName = if (isEs) host.nameEs else host.nameEn

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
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
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "$hostName • ${lesson.scriptureRef}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(
                    onClick = {
                        val speech = "$title. $summary ${takeaways.joinToString(" ")} $challenge"
                        onSpeak(audioId, speech, host.voiceProfile)
                    }
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = if (isSpeaking) "Stop" else "Listen",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                takeaways.forEach { bullet ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WbSunny,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier
                                .padding(top = 3.dp)
                                .size(14.dp)
                        )
                        Text(
                            text = bullet,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isEs) "Reto de Bondad: $challenge" else "Kindness Challenge: $challenge",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

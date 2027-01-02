package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.model.CompanionCategory
import com.example.data.model.UnifiedCompanionAndLiaisonCatalog
import com.example.data.model.UnifiedCompanionPersona
import com.example.media.VoiceProfile

/**
 * Joyful Storybook Kids Garden Friends Bar featuring ALL 9 Kids Garden AI Avatar Friends:
 * Infant Jesus, St. Juan Diego, Priscilly Lilly, Rosita the Pink Axolotl,
 * Leo (starry teal-and-gold wheelchair), Maya (lavender butterfly wheelchair),
 * Little Mateo, Little Sofia, and St. Thérèse of Lisieux.
 */
@Composable
fun KidsGardenFriendsBar(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onChatWithFriend: (UnifiedCompanionPersona) -> Unit,
    modifier: Modifier = Modifier
) {
    val friends = remember { UnifiedCompanionAndLiaisonCatalog.kidsGardenFriends }
    var selectedFriend by remember { mutableStateOf(friends.first()) }
    val previewPainter = if (LocalInspectionMode.current) painterResource(selectedFriend.portraitRes) else null

    Card(
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(2.dp, Color(selectedFriend.accentHex).copy(alpha = 0.55f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("kids_garden_friends_bar")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(selectedFriend.accentHex).copy(alpha = 0.14f),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = Color(selectedFriend.accentHex)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) "Amigos del Jardín Infantil (9 Avatares)" else "Kids Garden Friends (9 AI Avatars)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = if (isEs) "Toca a un amigo para escuchar su voz y conversar sin internet" else "Tap any friend to hear their joyful voice & chat 100% offline",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(horizontal = 2.dp)
            ) {
                items(friends, key = { it.id }) { friend ->
                    val isSelected = friend.id == selectedFriend.id
                    val accent = Color(friend.accentHex)
                    val thumbPreview = if (LocalInspectionMode.current) painterResource(friend.portraitRes) else null
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (isSelected) accent.copy(alpha = 0.18f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        border = BorderStroke(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) accent else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .width(92.dp)
                            .clickable { selectedFriend = friend }
                            .testTag("kids_friend_chip_${friend.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, accent, CircleShape)
                            ) {
                                AsyncImage(
                                    model = friend.portraitRes,
                                    contentDescription = if (isEs) friend.nameEs else friend.nameEn,
                                    placeholder = thumbPreview,
                                    error = thumbPreview,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Text(
                                text = (if (isEs) friend.nameEs else friend.nameEn).substringBefore(" •"),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Active friend spotlight with voice & chat CTA
            val speakKey = "kids_friend_greet_${selectedFriend.id}"
            val isSpeaking = speakingId == speakKey
            val accent = Color(selectedFriend.accentHex)

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .border(2.dp, accent, CircleShape)
                        ) {
                            AsyncImage(
                                model = selectedFriend.portraitRes,
                                contentDescription = if (isEs) selectedFriend.nameEs else selectedFriend.nameEn,
                                placeholder = previewPainter,
                                error = previewPainter,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${selectedFriend.emoji} ${if (isEs) selectedFriend.nameEs else selectedFriend.nameEn}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) selectedFriend.roleTitleEs else selectedFriend.roleTitleEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = accent
                            )
                        }
                    }
                    Text(
                        text = if (isEs) selectedFriend.greetingEs else selectedFriend.greetingEn,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                onSpeak(
                                    speakKey,
                                    if (isEs) selectedFriend.greetingEs else selectedFriend.greetingEn,
                                    selectedFriend.toVoiceProfile(isEs)
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("kids_friend_speak_${selectedFriend.id}")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Voz" else "Hear Voice"),
                                maxLines = 1
                            )
                        }
                        OutlinedButton(
                            onClick = { onChatWithFriend(selectedFriend) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("kids_friend_chat_${selectedFriend.id}")
                        ) {
                            Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Conversar" else "Chat Now", maxLines = 1)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Compact searchable 54+ Companion Persona Selector & Offline Chat Studio strip
 * for ConverseScreen so users can chat offline with ANY of the 54+ Saints, Angels,
 * Biblical Heroes, Marian titles, Floating Guides, or Kids Friends!
 */
@Composable
fun AllPersonasCompanionPickerCard(
    isEs: Boolean,
    isKidsMode: Boolean,
    selectedPersona: UnifiedCompanionPersona?,
    speakingId: String?,
    onSelectPersona: (UnifiedCompanionPersona?) -> Unit,
    onSpeakPersona: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeCategory by remember(isKidsMode) {
        mutableStateOf(if (isKidsMode) CompanionCategory.KIDS_FRIENDS else CompanionCategory.FLOATING_GUIDES)
    }
    val visibleCategories = remember(isKidsMode) {
        if (isKidsMode) listOf(CompanionCategory.KIDS_FRIENDS, CompanionCategory.FLOATING_GUIDES)
        else CompanionCategory.entries.filter { it != CompanionCategory.HOLY_FAMILY_ANGELS }
    }
    val listForCategory = remember(activeCategory, isKidsMode) {
        when (activeCategory) {
            CompanionCategory.FLOATING_GUIDES ->
                if (isKidsMode) UnifiedCompanionAndLiaisonCatalog.floatingKidsCherubs
                else UnifiedCompanionAndLiaisonCatalog.floatingMainGuides + UnifiedCompanionAndLiaisonCatalog.floatingKidsCherubs
            CompanionCategory.KIDS_FRIENDS -> UnifiedCompanionAndLiaisonCatalog.kidsGardenFriends
            CompanionCategory.SECTION_LIAISONS -> UnifiedCompanionAndLiaisonCatalog.sectionPatronLiaisons
            else -> UnifiedCompanionAndLiaisonCatalog.extraConverseCompanions
        }
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .testTag("all_54_personas_picker_card")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isEs) "✨ 54+ Santos, Ángeles y Amigos IA (100% Offline)" else "✨ 54+ Saints, Angels & AI Friends (100% Offline)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                if (selectedPersona != null) {
                    Text(
                        text = if (isEs) "Modo Clásico" else "Reset",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onSelectPersona(null) }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(visibleCategories) { cat ->
                    FilterChip(
                        selected = activeCategory == cat,
                        onClick = { activeCategory = cat },
                        label = { Text(if (isEs) cat.labelEs else cat.labelEn, maxLines = 1) }
                    )
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listForCategory, key = { it.id }) { p ->
                    val isSelected = selectedPersona?.id == p.id
                    val accent = Color(p.accentHex)
                    val preview = if (LocalInspectionMode.current) painterResource(p.portraitRes) else null
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) accent.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) accent else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .clickable {
                                onSelectPersona(p)
                                onSpeakPersona("persona_intro_${p.id}", if (isEs) p.greetingEs else p.greetingEn, p.toVoiceProfile(isEs))
                            }
                            .testTag("converse_persona_chip_${p.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, accent, CircleShape)
                            ) {
                                AsyncImage(
                                    model = p.portraitRes,
                                    contentDescription = if (isEs) p.nameEs else p.nameEn,
                                    placeholder = preview,
                                    error = preview,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Column {
                                Text(
                                    text = (if (isEs) p.nameEs else p.nameEn).substringBefore(" •"),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                                Text(
                                    text = if (isEs) p.ageTier.labelEs else p.ageTier.labelEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            if (selectedPersona != null) {
                val speakId = "persona_active_${selectedPersona.id}"
                val isSpeaking = speakingId == speakId
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(selectedPersona.accentHex).copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, Color(selectedPersona.accentHex).copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${selectedPersona.emoji} ${if (isEs) selectedPersona.nameEs else selectedPersona.nameEn}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) selectedPersona.mottoEs else selectedPersona.mottoEn,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        FilledTonalButton(
                            onClick = {
                                onSpeakPersona(
                                    speakId,
                                    if (isEs) selectedPersona.greetingEs else selectedPersona.greetingEn,
                                    selectedPersona.toVoiceProfile(isEs)
                                )
                            }
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

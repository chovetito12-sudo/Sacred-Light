package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.KidsWebAppAngel
import com.example.data.offline.KidsWebAppStory
import com.example.data.offline.WebAppCatalogSyncLoader
import com.example.media.VoiceProfile

/**
 * 24 Illustrated Kids Bible Stories & 24 Kids Angels synced from sacred-light.ai.studio,
 * complete with bilingual audio read-aloud, memory verses, fun facts, and bedtime prayers.
 */
@Composable
fun KidsWebAppStoriesAndAngelsSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onEarnVirtue: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val pack = remember { WebAppCatalogSyncLoader.kidsWebAppPack }
    var activeMode by remember { mutableStateOf("STORIES") } // STORIES or ANGELS
    var storyFilter by remember { mutableStateOf("ALL") } // ALL, OT, NT
    var angelFilter by remember { mutableStateOf("ALL") }
    var expandedId by remember { mutableStateOf<String?>(null) }

    val filteredStories = remember(pack.stories, storyFilter) {
        when (storyFilter) {
            "OT" -> pack.stories.filter { it.testament.equals("OT", ignoreCase = true) }
            "NT" -> pack.stories.filter { it.testament.equals("NT", ignoreCase = true) }
            else -> pack.stories
        }
    }

    val angelGroups = remember(pack.angels) {
        listOf("ALL") + pack.angels.map { it.group }.distinct()
    }
    val filteredAngels = remember(pack.angels, angelFilter) {
        if (angelFilter == "ALL") pack.angels else pack.angels.filter { it.group == angelFilter }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("kids_webapp_stories_angels_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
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
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) "Colección Infantil Biblia y Ángeles (48 Relatos)" else "Kids Illustrated Bible Stories & Angels (48)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = if (isEs) {
                        "24 historias bíblicas ilustradas + 24 ángeles guardianes y bíblicos con versículo para memorizar, oración y lectura en voz alta."
                    } else {
                        "24 joyful illustrated Bible stories + 24 friendly Angels & Guardian Angels with memory verses, fun facts, kid prayers, and read-aloud audio."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = activeMode == "STORIES",
                        onClick = { activeMode = "STORIES" },
                        label = { Text(if (isEs) "📖 Historias Bíblicas (${pack.stories.size})" else "📖 Bible Stories (${pack.stories.size})") },
                        modifier = Modifier.testTag("kids_webapp_mode_stories")
                    )
                    FilterChip(
                        selected = activeMode == "ANGELS",
                        onClick = { activeMode = "ANGELS" },
                        label = { Text(if (isEs) "🪽 Ángeles (${pack.angels.size})" else "🪽 Kids Angels (${pack.angels.size})") },
                        modifier = Modifier.testTag("kids_webapp_mode_angels")
                    )
                }
            }
        }

        if (activeMode == "STORIES") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = storyFilter == "ALL",
                        onClick = { storyFilter = "ALL" },
                        label = { Text(if (isEs) "Todas (${pack.stories.size})" else "All (${pack.stories.size})") }
                    )
                }
                item {
                    FilterChip(
                        selected = storyFilter == "OT",
                        onClick = { storyFilter = "OT" },
                        label = { Text(if (isEs) "Antiguo Testamento" else "Old Testament") }
                    )
                }
                item {
                    FilterChip(
                        selected = storyFilter == "NT",
                        onClick = { storyFilter = "NT" },
                        label = { Text(if (isEs) "Nuevo Testamento" else "New Testament") }
                    )
                }
            }

            filteredStories.forEach { story ->
                KidsWebAppStoryCard(
                    story = story,
                    isEs = isEs,
                    expanded = expandedId == story.id,
                    isSpeaking = speakingId == "kids_web_${story.id}",
                    onToggleExpand = { expandedId = if (expandedId == story.id) null else story.id },
                    onSpeak = {
                        val title = if (isEs) story.titleEs else story.titleEn
                        val body = if (isEs) story.storyEs else story.storyEn
                        val prayer = if (isEs) story.kidPrayerEs else story.kidPrayerEn
                        onSpeak("kids_web_${story.id}", "$title. $body $prayer", VoiceProfile.Mary())
                        onEarnVirtue("story_reader_${story.id}")
                    }
                )
            }
        } else {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                angelGroups.forEach { grp ->
                    item {
                        val label = when (grp) {
                            "ALL" -> if (isEs) "Todos (${pack.angels.size})" else "All (${pack.angels.size})"
                            "archangel" -> if (isEs) "Arcángeles y Custodios" else "Archangels & Guardians"
                            "choir" -> if (isEs) "Coros Celestiales" else "Heavenly Choirs"
                            "biblical" -> if (isEs) "Ángeles Bíblicos" else "Bible Angels"
                            else -> grp.replaceFirstChar { it.uppercase() }
                        }
                        FilterChip(
                            selected = angelFilter == grp,
                            onClick = { angelFilter = grp },
                            label = { Text(label) }
                        )
                    }
                }
            }

            filteredAngels.forEach { angel ->
                KidsWebAppAngelCard(
                    angel = angel,
                    isEs = isEs,
                    expanded = expandedId == angel.id,
                    isSpeaking = speakingId == "kids_angel_${angel.id}",
                    onToggleExpand = { expandedId = if (expandedId == angel.id) null else angel.id },
                    onSpeak = {
                        val name = if (isEs) angel.nameEs else angel.nameEn
                        val body = if (isEs) angel.storyEs else angel.storyEn
                        val prayer = if (isEs) angel.kidPrayerEs else angel.kidPrayerEn
                        onSpeak("kids_angel_${angel.id}", "$name. $body $prayer", VoiceProfile.Narrator)
                        onEarnVirtue("angel_friend_${angel.id}")
                    }
                )
            }
        }
    }
}

@Composable
private fun KidsWebAppStoryCard(
    story: KidsWebAppStory,
    isEs: Boolean,
    expanded: Boolean,
    isSpeaking: Boolean,
    onToggleExpand: () -> Unit,
    onSpeak: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleExpand() }
            .testTag("kids_web_story_${story.id}")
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = story.badgeEmoji, style = MaterialTheme.typography.headlineSmall)
                    Column {
                        Text(
                            text = if (isEs) story.titleEs else story.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${story.testament} • ${story.scripture}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand"
                )
            }

            Text(
                text = if (isEs) story.summaryEs else story.summaryEn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isEs) story.storyEs else story.storyEn,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (isEs) "Versículo para Memorizar" else "Memory Verse",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isEs) story.memoryVerseEs else story.memoryVerseEn,
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = FontStyle.Italic
                            )
                        }
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (isEs) "Oración Infantil" else "Kid's Prayer",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) story.kidPrayerEs else story.kidPrayerEn,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    FilledTonalButton(onClick = onSpeak) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isSpeaking) {
                                if (isEs) "Detener Audio" else "Stop Audio"
                            } else {
                                if (isEs) "Escuchar Historia y Oración" else "Read Story & Prayer Aloud"
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun KidsWebAppAngelCard(
    angel: KidsWebAppAngel,
    isEs: Boolean,
    expanded: Boolean,
    isSpeaking: Boolean,
    onToggleExpand: () -> Unit,
    onSpeak: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleExpand() }
            .testTag("kids_web_angel_${angel.id}")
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = angel.badgeEmoji, style = MaterialTheme.typography.headlineSmall)
                    Column {
                        Text(
                            text = if (isEs) angel.nameEs else angel.nameEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${if (isEs) angel.meaningEs else angel.meaningEn} • ${angel.scripture}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand"
                )
            }

            Text(
                text = if (isEs) angel.summaryEs else angel.summaryEn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isEs) angel.storyEs else angel.storyEn,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "✨ ${if (isEs) angel.funFactEs else angel.funFactEn}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "🙏 ${if (isEs) angel.kidPrayerEs else angel.kidPrayerEn}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    FilledTonalButton(onClick = onSpeak) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isSpeaking) {
                                if (isEs) "Detener Audio" else "Stop Audio"
                            } else {
                                if (isEs) "Escuchar Historia del Ángel" else "Read Angel Story Aloud"
                            }
                        )
                    }
                }
            }
        }
    }
}

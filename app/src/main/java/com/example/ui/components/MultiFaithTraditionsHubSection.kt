package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.offline.WebAppExpandedFeaturesLoader
import com.example.media.VoiceProfile

/**
 * Interactive 10-Tradition Multi-Faith & Ecumenical Heritage Hub synced from
 * https://sacred-light.ai.studio/ (`multi_faith_traditions.json`).
 * Features Story/Beliefs/Calendar, Step-by-Step Instructions & Tutorials,
 * Sacred Art & Media Guides, and Primary Ebooks for every tradition.
 */
@Composable
fun MultiFaithTraditionsHubSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val traditions = remember { WebAppExpandedFeaturesLoader.multiFaithTraditions }
    var selectedId by remember(traditions) { mutableStateOf(traditions.firstOrNull()?.id ?: "") }
    var activeSubTab by remember { mutableIntStateOf(0) } // 0=Overview, 1=Tutorials, 2=Art&Media, 3=Ebooks

    val active = remember(traditions, selectedId) {
        traditions.firstOrNull { it.id == selectedId } ?: traditions.firstOrNull()
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("multi_faith_traditions_hub"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Public,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) "✦ Todas las Tradiciones de Fe (${traditions.size})" else "✦ All Faiths & Traditions Hub (${traditions.size})",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) {
                        "Explora con respeto la historia, calendario litúrgico, tutoriales prácticos, arte sagrado y libros clásicos de 10 tradiciones cristianas y raíces bíblicas."
                    } else {
                        "Explore with warm respect the history, liturgical calendar, step-by-step practice tutorials, sacred art, and primary ebooks of 10 Christian & Biblical heritage traditions."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                )
            }
        }

        // Tradition selector chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(traditions, key = { it.id }) { tr ->
                FilterChip(
                    selected = tr.id == active?.id,
                    onClick = {
                        selectedId = tr.id
                        activeSubTab = 0
                    },
                    label = { Text(if (isEs) tr.nameEs else tr.nameEn) },
                    modifier = Modifier.testTag("faith_tradition_chip_${tr.id}")
                )
            }
        }

        if (active == null) {
            Text(
                text = if (isEs) "Cargando tradiciones de fe…" else "Loading faith traditions…",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            return@Column
        }

        // Hero Tradition Card
        val titleText = if (isEs) active.nameEs else active.nameEn
        val canonText = if (isEs) active.canonEs else active.canonEn
        val overviewText = if (isEs) active.overviewEs else active.overviewEn
        val historyText = if (isEs) active.historyStoryEs else active.historyStoryEn
        val calendarText = if (isEs) active.calendarHighlightsEs else active.calendarHighlightsEn
        val audioId = "faith_hub_${active.id}"
        val isSpeaking = speakingId == audioId

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (active.heroArtworkUrl.isNotBlank()) {
                    AsyncImage(
                        model = active.heroArtworkUrl,
                        contentDescription = titleText,
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(R.drawable.img_sacred_library_banner),
                        error = painterResource(R.drawable.img_sacred_library_banner),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                }

                Text(
                    text = titleText,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (canonText.isNotBlank()) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = canonText,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            onSpeak(
                                audioId,
                                "$titleText. $overviewText $historyText",
                                VoiceProfile.Narrator
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("faith_hub_listen_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                    }
                    OutlinedButton(
                        onClick = {
                            val prompt = if (isEs) {
                                "Cuéntame más sobre la historia, espiritualidad y oraciones de la tradición: $titleText."
                            } else {
                                "Share a warm, respectful overview of the history, spirituality, and prayers of $titleText."
                            }
                            onAskCompanion(prompt)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("faith_hub_ask_ai_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Preguntar" else "Ask Companion")
                    }
                }

                // 4 Sub-Tab FilterChips
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = activeSubTab == 0,
                            onClick = { activeSubTab = 0 },
                            leadingIcon = { Icon(Icons.Rounded.CalendarMonth, null, Modifier.size(16.dp)) },
                            label = { Text(if (isEs) "Historia y Calendario" else "Story & Calendar") },
                            modifier = Modifier.testTag("faith_subtab_overview")
                        )
                    }
                    item {
                        FilterChip(
                            selected = activeSubTab == 1,
                            onClick = { activeSubTab = 1 },
                            leadingIcon = { Icon(Icons.Rounded.School, null, Modifier.size(16.dp)) },
                            label = { Text(if (isEs) "Tutoriales (${active.tutorials.size})" else "Tutorials (${active.tutorials.size})") },
                            modifier = Modifier.testTag("faith_subtab_tutorials")
                        )
                    }
                    item {
                        FilterChip(
                            selected = activeSubTab == 2,
                            onClick = { activeSubTab = 2 },
                            leadingIcon = { Icon(Icons.Rounded.Collections, null, Modifier.size(16.dp)) },
                            label = { Text(if (isEs) "Arte y Medios (${active.gallery.size + active.mediaGuides.size})" else "Art & Media (${active.gallery.size + active.mediaGuides.size})") },
                            modifier = Modifier.testTag("faith_subtab_media")
                        )
                    }
                    item {
                        FilterChip(
                            selected = activeSubTab == 3,
                            onClick = { activeSubTab = 3 },
                            leadingIcon = { Icon(Icons.AutoMirrored.Rounded.MenuBook, null, Modifier.size(16.dp)) },
                            label = { Text(if (isEs) "Ebooks (${active.ebooks.size})" else "Ebooks (${active.ebooks.size})") },
                            modifier = Modifier.testTag("faith_subtab_ebooks")
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                when (activeSubTab) {
                    0 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = if (isEs) "Visión General y Creencias" else "Overview & Core Beliefs",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = overviewText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (historyText.isNotBlank()) {
                                Text(
                                    text = if (isEs) "Historia y Legado" else "History & Living Heritage",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = historyText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            if (calendarText.isNotBlank()) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = if (isEs) "Calendario y Fiestas Principales" else "Liturgical Calendar & Key Feasts",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = calendarText,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    1 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            active.tutorials.forEachIndexed { idx, tut ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "${idx + 1}. ${if (isEs) tut.titleEs else tut.titleEn}",
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        val steps = if (isEs) tut.stepsEs else tut.stepsEn
                                        steps.forEachIndexed { sIdx, step ->
                                            Text(
                                                text = "• ${sIdx + 1}. $step",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            if (active.gallery.isNotEmpty()) {
                                Text(
                                    text = if (isEs) "Galería de Arte Sagrado" else "Sacred Art Gallery",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    items(active.gallery) { art ->
                                        Card(
                                            shape = RoundedCornerShape(14.dp),
                                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                            modifier = Modifier.width(210.dp)
                                        ) {
                                            Column {
                                                AsyncImage(
                                                    model = art.artworkUrl,
                                                    contentDescription = if (isEs) art.titleEs else art.titleEn,
                                                    contentScale = ContentScale.Crop,
                                                    placeholder = painterResource(R.drawable.img_sacred_library_banner),
                                                    error = painterResource(R.drawable.img_sacred_library_banner),
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .height(120.dp)
                                                )
                                                Text(
                                                    text = if (isEs) art.titleEs else art.titleEn,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.padding(10.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            if (active.mediaGuides.isNotEmpty()) {
                                Text(
                                    text = if (isEs) "Guías de Música, Liturgia y Medios" else "Sacred Music, Liturgy & Media Guides",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                active.mediaGuides.forEach { mg ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = if (isEs) mg.titleEs else mg.titleEn,
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = if (isEs) mg.detailEs else mg.detailEn,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    3 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            active.ebooks.forEach { eb ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = if (isEs) eb.titleEs else eb.titleEn,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val excerpt = if (isEs) eb.excerptEs else eb.excerptEn
                                        if (excerpt.isNotBlank()) {
                                            Text(
                                                text = excerpt,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        if (eb.url.startsWith("https://") || eb.url.startsWith("http://")) {
                                            OutlinedButton(
                                                onClick = {
                                                    runCatching {
                                                        context.startActivity(
                                                            Intent(Intent.ACTION_VIEW, Uri.parse(eb.url))
                                                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                                        )
                                                    }
                                                }
                                            ) {
                                                Icon(Icons.AutoMirrored.Rounded.OpenInNew, null, Modifier.size(16.dp))
                                                Spacer(Modifier.width(6.dp))
                                                Text(if (isEs) "Abrir Texto / Ebook" else "Open Primary Ebook")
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
    }
}

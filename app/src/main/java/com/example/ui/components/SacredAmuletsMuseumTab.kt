package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.data.offline.OfflineSacredAmuletsData
import com.example.data.offline.SacredAmuletCategory
import com.example.data.offline.SacredAmuletItem
import com.example.data.offline.UniqueSacredArtworkResolver
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGoldLight

@Composable
fun SacredAmuletsMuseumTab(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val allItems = OfflineSacredAmuletsData.allAmulets
    var selectedCategory by remember { mutableStateOf<SacredAmuletCategory?>(null) }
    var lesserKnownOnly by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var zoomedItem by remember { mutableStateOf<Pair<SacredAmuletItem, String?>?>(null) }

    val filtered = remember(selectedCategory, lesserKnownOnly, searchQuery, isEs) {
        val q = searchQuery.trim()
        allItems.filter { item ->
            val catOk = selectedCategory == null || item.category == selectedCategory
            val rarityOk = !lesserKnownOnly || item.isLesserKnown
            val qOk = q.isEmpty() ||
                item.titleEn.contains(q, ignoreCase = true) ||
                item.titleEs.contains(q, ignoreCase = true) ||
                item.inscriptionOriginal.contains(q, ignoreCase = true) ||
                item.inscriptionTranslationEn.contains(q, ignoreCase = true) ||
                item.inscriptionTranslationEs.contains(q, ignoreCase = true) ||
                item.historicalStoryEn.contains(q, ignoreCase = true) ||
                item.historicalStoryEs.contains(q, ignoreCase = true)
            catOk && rarityOk && qOk
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("sacred_amulets_museum_tab"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Amuletos Sagrados, Medallas y Artículos Benditos (${allItems.size})"
                        else "Sacred Amulets, Medals & Blessed Holy Items (${allItems.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) "36 sacramentales cristianos conocidos y joyas históricas poco conocidas con inscripciones originales en latín, griego, hebreo, ge'ez y armenio, traducción, historia y zoom 1x–5x."
                    else "36 well-known & rare historical Christian sacramentals with authentic Latin, Greek, Hebrew, Ge'ez & Armenian inscriptions, full translations, faithful blessing guides & 1x–5x zoom.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar (San Benito, CSPB, Medalla Milagrosa, Escapulario, P.Oxy. 1077, Lalibela)..."
                    else "Search (St. Benedict, CSPB, Miraculous, Scapular, P.Oxy. 1077, Khachkar, Lalibela)..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("amulets_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedCategory == null && !lesserKnownOnly,
                    onClick = {
                        selectedCategory = null
                        lesserKnownOnly = false
                    },
                    label = { Text(if (isEs) "Todos (${allItems.size})" else "All (${allItems.size})") },
                    modifier = Modifier.testTag("amulet_filter_all")
                )
            }
            item {
                val rareCount = allItems.count { it.isLesserKnown }
                FilterChip(
                    selected = lesserKnownOnly,
                    onClick = { lesserKnownOnly = !lesserKnownOnly },
                    label = { Text(if (isEs) "Joyas Poco Conocidas ($rareCount)" else "Lesser-Known Gems ($rareCount)") },
                    modifier = Modifier.testTag("amulet_filter_rare")
                )
            }
            items(SacredAmuletCategory.entries) { cat ->
                val count = allItems.count { it.category == cat }
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    label = { Text("${if (isEs) cat.labelEs else cat.labelEn} ($count)") },
                    modifier = Modifier.testTag("amulet_filter_${cat.name.lowercase()}")
                )
            }
        }

        Text(
            text = if (isEs) "Mostrando ${filtered.size} de ${allItems.size} artículos sagrados sin conexión"
            else "Showing ${filtered.size} of ${allItems.size} offline sacred items",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary
        )

        filtered.forEach { item ->
            var expanded by remember(item.id) { mutableStateOf(item.id == "amulet_01_st_benedict") }
            val title = if (isEs) item.titleEs else item.titleEn
            val era = if (isEs) item.eraAndOriginEs else item.eraAndOriginEn
            val langLabel = if (isEs) item.inscriptionLanguageEs else item.inscriptionLanguageEn
            val translation = if (isEs) item.inscriptionTranslationEs else item.inscriptionTranslationEn
            val story = if (isEs) item.historicalStoryEs else item.historicalStoryEn
            val guide = if (isEs) item.blessingAndDevotionalGuideEs else item.blessingAndDevotionalGuideEn
            val audioId = "amulet_audio_${item.id}"
            val isSpeaking = speakingId == audioId
            val artUri = remember(item.id) {
                item.artworkUrl ?: UniqueSacredArtworkResolver.uniqueArtForDevotion(
                    context = context,
                    devotionId = item.id,
                    titleEn = item.titleEn,
                    originOrTraditionEn = item.eraAndOriginEn
                )
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("amulet_card_${item.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = artUri,
                            fallbackDrawableRes = item.fallbackArtworkRes,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = false,
                            modifier = Modifier
                                .size(68.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Surface(
                                    color = if (item.isLesserKnown) MaterialTheme.colorScheme.tertiaryContainer
                                    else MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = if (item.isLesserKnown) {
                                            if (isEs) "Poco Conocido" else "Lesser-Known"
                                        } else {
                                            if (isEs) item.category.labelEs else item.category.labelEn
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (item.isLesserKnown) MaterialTheme.colorScheme.onTertiaryContainer
                                        else MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = era,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        IconButton(
                            onClick = { expanded = !expanded },
                            modifier = Modifier.testTag("amulet_toggle_${item.id}")
                        ) {
                            Icon(
                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = if (expanded) "Collapse" else "Expand"
                            )
                        }
                    }

                    // Original Inscription Ribbon (always visible)
                    Surface(
                        color = CandleGoldLight.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "${if (isEs) "Inscripción Original" else "Original Inscription"} ($langLabel)",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            CompositionLocalProvider(
                                LocalLayoutDirection provides if (item.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                            ) {
                                Text(
                                    text = item.inscriptionOriginal,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    textAlign = if (item.isRtl) TextAlign.End else TextAlign.Start,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }

                    if (expanded) {
                        Text(
                            text = "${if (isEs) "Traducción: " else "Translation: "}$translation",
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${if (isEs) "Historia Sagrada: " else "Historical Story: "}$story",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "${if (isEs) "Guía de Bendición y Devoción Fiel: " else "Blessing & Faithful Devotional Guide: "}$guide",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilledTonalButton(
                                onClick = {
                                    onSpeak(audioId, "$title. $translation $story $guide", VoiceProfile.Narrator)
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                            }
                            OutlinedButton(
                                onClick = { zoomedItem = item to artUri },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("amulet_zoom_${item.id}")
                            ) {
                                Icon(Icons.Rounded.ZoomIn, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Zoom 1x–5x" else "1x–5x Zoom")
                            }
                        }
                    }
                }
            }
        }
    }

    zoomedItem?.let { (item, artUri) ->
        var scale by remember(item.id) { mutableFloatStateOf(1f) }
        var offset by remember(item.id) { mutableStateOf(Offset.Zero) }
        val title = if (isEs) item.titleEs else item.titleEn
        val subtitle = if (isEs) item.eraAndOriginEs else item.eraAndOriginEn

        UniversalFullscreenStageDialog(
            title = title,
            subtitle = "$subtitle • ${String.format("%.1fx", scale)}",
            isEs = isEs,
            onDismiss = { zoomedItem = null },
            topActions = {
                IconButton(onClick = { scale = (scale - 0.5f).coerceAtLeast(1f) }) {
                    Icon(Icons.Rounded.ZoomOut, contentDescription = "Zoom Out")
                }
                IconButton(onClick = { scale = (scale + 0.5f).coerceAtMost(5f) }) {
                    Icon(Icons.Rounded.ZoomIn, contentDescription = "Zoom In")
                }
            }
        ) { _, _ ->
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .clipToBounds()
                        .pointerInput(item.id) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val newScale = (scale * zoom).coerceIn(1f, 5f)
                                scale = newScale
                                offset = if (newScale > 1f) offset + pan else Offset.Zero
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = artUri,
                        fallbackDrawableRes = item.fallbackArtworkRes,
                        contentDescription = title,
                        contentScale = ContentScale.Fit,
                        enableFullscreenOnClick = false,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale,
                                translationX = offset.x,
                                translationY = offset.y
                            )
                    )
                }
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
                            text = item.inscriptionOriginal,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isEs) item.inscriptionTranslationEs else item.inscriptionTranslationEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

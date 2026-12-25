package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.RestartAlt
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.offline.HistoricalBiblicalMapItem
import com.example.data.offline.HistoricalMapEra
import com.example.data.offline.OfflineBiblicalMapsData
import com.example.data.offline.OfflineBundledArtResolver
import com.example.media.VoiceProfile

/**
 * 100% Offline Religious, Biblical & Historical Maps & Holy Land Art Gallery
 * featuring 22 genuine public-domain antique maps, medieval mappaemundi, cartographic
 * engravings, and classical Holy Land paintings with pinch-to-zoom & pan inspection.
 */
@Composable
fun BiblicalHistoricalMapsSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedEra by remember { mutableStateOf(HistoricalMapEra.ALL) }
    var searchQuery by remember { mutableStateOf("") }
    var zoomedMap by remember { mutableStateOf<HistoricalBiblicalMapItem?>(null) }

    val filteredMaps = remember(selectedEra, searchQuery) {
        val q = searchQuery.trim()
        OfflineBiblicalMapsData.allMaps.filter { m ->
            val eraOk = selectedEra == HistoricalMapEra.ALL || m.era == selectedEra
            val qOk = q.isEmpty() ||
                m.titleEn.contains(q, ignoreCase = true) ||
                m.titleEs.contains(q, ignoreCase = true) ||
                m.keyLocationsEn.contains(q, ignoreCase = true) ||
                m.keyLocationsEs.contains(q, ignoreCase = true) ||
                m.creatorAndYearEn.contains(q, ignoreCase = true) ||
                m.descriptionEn.contains(q, ignoreCase = true) ||
                m.descriptionEs.contains(q, ignoreCase = true)
            eraOk && qOk
        }
    }

    if (zoomedMap != null) {
        HistoricalMapZoomLightboxDialog(
            item = zoomedMap!!,
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak,
            onAskCompanion = onAskCompanion,
            onDismiss = { zoomedMap = null }
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("biblical_historical_maps_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.68f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiary,
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Map,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Mapas Bíblicos, Históricos y Pinturas" else "Biblical, Religious & Historical Maps",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "${OfflineBiblicalMapsData.allMaps.size} mapas originales, mosaicos y paisajes históricos • 100% sin conexión"
                            } else {
                                "${OfflineBiblicalMapsData.allMaps.size} original antique maps, mosaics & Holy Land paintings • 100% offline"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
                Text(
                    text = if (isEs) {
                        "Toca cualquier mapa o pintura original para abrirlo en pantalla completa con zoom táctil y explorar ciudades bíblicas, rutas apostólicas y santuarios."
                    } else {
                        "Tap any original map or painting to open the full-screen pinch-to-zoom atlas viewer and explore biblical cities, apostolic journeys, and sacred shrines."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(if (isEs) "Buscar Jerusalén, Madaba, San Pablo, Sinaí, Camino..." else "Search Jerusalem, Madaba, St. Paul, Sinai, Ortelius...")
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
                .testTag("maps_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(HistoricalMapEra.entries) { era ->
                FilterChip(
                    selected = selectedEra == era,
                    onClick = { selectedEra = era },
                    label = { Text(if (isEs) era.labelEs else era.labelEn) },
                    modifier = Modifier.testTag("maps_era_${era.name.lowercase()}")
                )
            }
        }

        filteredMaps.forEach { mapItem ->
            val assetUri = remember(mapItem.id) {
                OfflineBundledArtResolver.mapAssetUri(context, mapItem.id)
            }
            val audioId = "hist_map_${mapItem.id}"
            val isSpeaking = speakingId == audioId

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { zoomedMap = mapItem }
                    .testTag("map_card_${mapItem.id}")
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(215.dp)
                            .background(Color(0xFF14110E))
                            .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = assetUri,
                            fallbackDrawableRes = mapItem.fallbackDrawableRes,
                            contentDescription = mapItem.displayTitle(isEs),
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize()
                        )
                        Surface(
                            color = Color(0xCC1B1F2A),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ZoomIn,
                                    contentDescription = null,
                                    tint = Color(0xFFF6E7C8),
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (isEs) "Tocar para Ampliar" else "Tap to Zoom",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFF6E7C8)
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEs) mapItem.era.labelEs else mapItem.era.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = mapItem.displayTitle(isEs),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = mapItem.displayCreator(isEs),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = mapItem.displayMedium(isEs),
                            style = MaterialTheme.typography.labelSmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = mapItem.displayDescription(isEs),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Place,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = if (isEs) "Lugares y Rutas Clave" else "Key Cities & Landmarks",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = mapItem.displayLocations(isEs),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                        Text(
                            text = mapItem.displayScriptureNote(isEs),
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilledTonalButton(
                                onClick = { zoomedMap = mapItem },
                                modifier = Modifier.testTag("map_zoom_btn_${mapItem.id}")
                            ) {
                                Icon(Icons.Rounded.ZoomIn, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Ver Mapa" else "Inspect Map")
                            }
                            FilledTonalButton(
                                onClick = {
                                    val txt = "${mapItem.displayTitle(isEs)}. ${mapItem.displayCreator(isEs)}. ${mapItem.displayDescription(isEs)} ${mapItem.displayScriptureNote(isEs)}"
                                    onSpeak(audioId, txt, VoiceProfile.Narrator)
                                }
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HistoricalMapZoomLightboxDialog(
    item: HistoricalBiblicalMapItem,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val assetUri = remember(item.id) { OfflineBundledArtResolver.mapAssetUri(context, item.id) }
    var scale by remember(item.id) { mutableFloatStateOf(1f) }
    var offset by remember(item.id) { mutableStateOf(Offset.Zero) }
    val audioId = "hist_map_dlg_${item.id}"
    val isSpeaking = speakingId == audioId

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Bar with Zoom Controls & Close
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.displayTitle(isEs),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = item.displayCreator(isEs),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { scale = (scale - 0.5f).coerceAtLeast(1f); if (scale <= 1f) offset = Offset.Zero }) {
                            Icon(Icons.Rounded.ZoomOut, contentDescription = if (isEs) "Alejar" else "Zoom out")
                        }
                        IconButton(onClick = { scale = (scale + 0.6f).coerceAtMost(4.5f) }) {
                            Icon(Icons.Rounded.ZoomIn, contentDescription = if (isEs) "Acercar" else "Zoom in")
                        }
                        IconButton(onClick = { scale = 1f; offset = Offset.Zero }) {
                            Icon(Icons.Rounded.RestartAlt, contentDescription = if (isEs) "Restablecer" else "Reset zoom")
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Cerrar" else "Close")
                        }
                    }
                }

                // Pinch-to-Zoom & Pan Map Canvas
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .background(Color(0xFF14171F))
                        .clip(RoundedCornerShape(0.dp))
                        .pointerInput(item.id) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val nextScale = (scale * zoom).coerceIn(1f, 5f)
                                scale = nextScale
                                offset = if (nextScale > 1f) {
                                    Offset(
                                        x = (offset.x + pan.x).coerceIn(-1200f * nextScale, 1200f * nextScale),
                                        y = (offset.y + pan.y).coerceIn(-1200f * nextScale, 1200f * nextScale)
                                    )
                                } else {
                                    Offset.Zero
                                }
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = assetUri,
                        fallbackDrawableRes = item.fallbackDrawableRes,
                        contentDescription = item.displayTitle(isEs),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale,
                                translationX = offset.x,
                                translationY = offset.y
                            )
                    )
                    Surface(
                        color = Color(0xAA000000),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = if (isEs) "Pellizca o arrastra para explorar • ${(scale * 100).toInt()}%" else "Pinch & drag to inspect details • ${(scale * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }

                // Scrollable Historical Atlas Notes Footer
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(215.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = item.displayDescription(isEs),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${if (isEs) "Lugares clave: " else "Key landmarks: "}${item.displayLocations(isEs)}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = item.displayScriptureNote(isEs),
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilledTonalButton(
                            onClick = {
                                val txt = "${item.displayTitle(isEs)}. ${item.displayDescription(isEs)} ${item.displayScriptureNote(isEs)}"
                                onSpeak(audioId, txt, VoiceProfile.Narrator)
                            }
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Narrar" else "Read Aloud"))
                        }
                        FilledTonalButton(
                            onClick = {
                                onDismiss()
                                val prompt = if (isEs) {
                                    "Cuéntame la historia bíblica y geográfica detrás de '${item.titleEs}' y los lugares sagrados que muestra."
                                } else {
                                    "Tell me the biblical and historical geography behind '${item.titleEn}' and the sacred places shown on it."
                                }
                                onAskCompanion(prompt)
                            }
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Preguntar al Guía" else "Ask Guide")
                        }
                    }
                }
            }
        }
    }
}

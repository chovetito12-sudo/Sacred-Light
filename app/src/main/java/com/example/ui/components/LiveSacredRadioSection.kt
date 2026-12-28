package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Radio
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.media.SacredRadioCategory
import com.example.media.SacredRadioPlayerEngine
import com.example.media.SacredRadioStation
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.SanctuaryNavyCard
import com.example.ui.theme.SanctuaryNavyDeep

/**
 * 24/7 Live Sacred Radio Tuner (9 Stations synced from sacred-light.ai.studio).
 * Streams live Catholic, Orthodox, Spanish, Sacred Classical, and Worship radio
 * in-app with zero ads and zero foreground-service permissions.
 */
@Composable
fun LiveSacredRadioSection(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val radioState by SacredRadioPlayerEngine.state.collectAsStateWithLifecycle()
    var selectedCategory by remember { mutableStateOf(SacredRadioCategory.ALL) }

    val filteredStations = remember(selectedCategory) {
        if (selectedCategory == SacredRadioCategory.ALL) {
            SacredRadioPlayerEngine.stations
        } else {
            SacredRadioPlayerEngine.stations.filter { it.category == selectedCategory }
        }
    }
    val activeStation: SacredRadioStation? = remember(radioState.activeStationId) {
        SacredRadioPlayerEngine.stations.firstOrNull { it.id == radioState.activeStationId }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("live_sacred_radio_section"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Royal Sapphire Navy Live Radio Hero Deck
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = SanctuaryNavyDeep),
            border = BorderStroke(1.2.dp, CandleGoldBright.copy(alpha = 0.7f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(SanctuaryNavyCard, SanctuaryNavyDeep)
                        )
                    )
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            color = if (radioState.isPlaying) CandleGoldBright else CandleGoldBright.copy(alpha = 0.25f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = when {
                                    radioState.isBuffering -> if (isEs) "CONECTANDO EN VIVO..." else "CONNECTING LIVE..."
                                    radioState.isPlaying -> if (isEs) "● AL AIRE 24/7 • EN VIVO" else "● ON AIR 24/7 • LIVE"
                                    else -> if (isEs) "RADIO SAGRADA 24/7 • 9 ESTACIONES" else "24/7 SACRED RADIO • 9 STATIONS"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (radioState.isPlaying) SanctuaryNavyDeep else CandleGoldBright,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = activeStation?.displayName(isEs)
                                ?: if (isEs) "Radio Sagrada en Vivo (EWTN, Vaticano, Ortodoxa y Clásica)" else "Live Sacred Radio (EWTN, Vatican, Orthodox & Classical)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = activeStation?.displayTagline(isEs)
                                ?: if (isEs) "Toca cualquier estación abajo para escuchar transmisiones cristianas 24/7 sin anuncios." else "Tap any station below to listen to ad-free 24/7 live sacred broadcasts.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.82f)
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    Surface(
                        color = CandleGoldBright.copy(alpha = 0.16f),
                        shape = CircleShape,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (radioState.isBuffering) {
                                CircularProgressIndicator(
                                    color = CandleGoldBright,
                                    strokeWidth = 2.5.dp,
                                    modifier = Modifier.size(22.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.Radio,
                                    contentDescription = if (isEs) "Radio Sagrada en Vivo" else "Live Sacred Radio",
                                    tint = CandleGoldBright,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                }

                // Controls & Volume Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            if (radioState.isPlaying || radioState.isBuffering) {
                                SacredRadioPlayerEngine.stop()
                            } else {
                                SacredRadioPlayerEngine.playStation(activeStation ?: SacredRadioPlayerEngine.stations.first())
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CandleGoldBright,
                            contentColor = SanctuaryNavyDeep
                        ),
                        modifier = Modifier.testTag("radio_hero_play_stop_button")
                    ) {
                        Icon(
                            imageVector = if (radioState.isPlaying || radioState.isBuffering) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (radioState.isPlaying || radioState.isBuffering) {
                                if (isEs) "Detener Radio" else "Stop Radio"
                            } else {
                                if (isEs) "Escuchar en Vivo" else "Listen Live"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }

                    IconButton(
                        onClick = { SacredRadioPlayerEngine.toggleMute() },
                        modifier = Modifier.testTag("radio_mute_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (radioState.isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isEs) "Silenciar radio" else "Mute radio",
                            tint = Color.White
                        )
                    }

                    Slider(
                        value = if (radioState.isMuted) 0f else radioState.volume,
                        onValueChange = { SacredRadioPlayerEngine.setVolume(it) },
                        colors = SliderDefaults.colors(
                            thumbColor = CandleGoldBright,
                            activeTrackColor = CandleGoldBright,
                            inactiveTrackColor = Color.White.copy(alpha = 0.25f)
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                radioState.errorMessage?.let { err ->
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.92f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = err,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.weight(1f)
                            )
                            if (activeStation != null) {
                                IconButton(onClick = { SacredRadioPlayerEngine.playStation(activeStation) }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Refresh,
                                        contentDescription = if (isEs) "Reintentar" else "Retry",
                                        tint = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Category Filter Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SacredRadioCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("radio_cat_${cat.name.lowercase()}")
                )
            }
        }

        // All 9 Live Stations Cards
        filteredStations.forEach { station ->
            val isThisActive = radioState.activeStationId == station.id
            val isThisPlaying = isThisActive && radioState.isPlaying
            val isThisBuffering = isThisActive && radioState.isBuffering
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isThisActive) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ),
                border = BorderStroke(
                    width = if (isThisActive) 1.5.dp else 1.dp,
                    color = if (isThisActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { SacredRadioPlayerEngine.toggleStation(station) }
                    .testTag("radio_station_${station.id}")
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
                        Surface(
                            color = if (isThisPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                            shape = CircleShape,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                when {
                                    isThisBuffering -> CircularProgressIndicator(
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    isThisPlaying -> Icon(
                                        imageVector = Icons.Rounded.Stop,
                                        contentDescription = if (isEs) "Detener ${station.nameEs}" else "Stop ${station.nameEn}",
                                        tint = MaterialTheme.colorScheme.onPrimary
                                    )
                                    else -> Icon(
                                        imageVector = Icons.Rounded.PlayArrow,
                                        contentDescription = if (isEs) "Reproducir ${station.nameEs}" else "Play ${station.nameEn}",
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = station.languageBadge,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                if (isThisPlaying) {
                                    Text(
                                        text = if (isEs) "● EN VIVO" else "● ON AIR",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Text(
                                text = station.displayName(isEs),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = station.displayTagline(isEs),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { SacredRadioPlayerEngine.toggleStation(station) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (isThisPlaying || isThisBuffering) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = when {
                                    isThisBuffering -> if (isEs) "Conectando..." else "Connecting..."
                                    isThisPlaying -> if (isEs) "Detener" else "Stop"
                                    else -> if (isEs) "Escuchar" else "Play Live"
                                }
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                runCatching {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(station.websiteUrl)))
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                contentDescription = if (isEs) "Sitio oficial" else "Official site",
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Web" else "Site")
                        }
                    }
                }
            }
        }
    }
}

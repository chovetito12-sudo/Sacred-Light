package com.example.ui.components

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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.data.offline.LatinTreasuryCategory
import com.example.data.offline.OfflineOriginalLanguagePrayersData
import com.example.data.offline.OriginalLanguagePrayerRecord
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGoldLight

fun buildOriginalLanguageVoiceProfile(record: OriginalLanguagePrayerRecord): VoiceProfile.Character =
    VoiceProfile.Character(
        speakerLabelEn = record.languageNameEn,
        speakerLabelEs = record.languageNameEs,
        voiceTagEn = "Original Language (${record.languageCode})",
        voiceTagEs = "Idioma Original (${record.languageCode})",
        pitch = 0.96f,
        rate = 0.86f,
        preferFemale = null,
        overrideLocaleTag = record.ttsLocaleTag
    )

fun buildEcclesiasticalLatinVoiceProfile(): VoiceProfile.Character =
    VoiceProfile.Character(
        speakerLabelEn = "Ecclesiastical Latin",
        speakerLabelEs = "Latín Eclesiástico",
        voiceTagEn = "Roman Latin Chant",
        voiceTagEs = "Latín Eclesiástico",
        pitch = 0.94f,
        rate = 0.86f,
        preferFemale = null,
        overrideLocaleTag = "it-IT"
    )

@Composable
fun OriginalLanguageGlobalToggleBar(
    enabled: Boolean,
    onToggle: (Boolean) -> Unit,
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (enabled) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.78f)
        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("original_language_global_toggle_bar")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Translate,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Column {
                    Text(
                        text = if (isEs) {
                            "Idioma Original: ${if (enabled) "SÍ" else "NO"}"
                        } else {
                            "Original Language: ${if (enabled) "ON" else "OFF"}"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isEs) {
                            "Griego Koiné, Hebreo, Arameo, Latín, Náhuatl, Polaco, Francés, Italiano, Español, Portugués e Irlandés"
                        } else {
                            "Koine Greek, Hebrew, Aramaic, Latin, Nahuatl, Polish, French, Italian, Spanish, Portuguese & Old Irish"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Switch(
                checked = enabled,
                onCheckedChange = onToggle,
                modifier = Modifier.testTag("original_language_global_switch")
            )
        }
    }
}

@Composable
fun OriginalLanguagePerCardSection(
    itemId: String,
    titleEn: String,
    titleEs: String,
    categoryHint: String = "",
    globalOriginalEnabled: Boolean,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val record = remember(itemId, titleEn, titleEs, categoryHint) {
        OfflineOriginalLanguagePrayersData.resolveOriginalFor(
            id = itemId,
            titleEn = titleEn,
            titleEs = titleEs,
            categoryHint = categoryHint
        )
    }
    var localExpanded by remember(itemId) { mutableStateOf(false) }
    val showPanel = globalOriginalEnabled || localExpanded
    val audioId = "orig_tts_${itemId}_${record.id}"
    val isSpeaking = speakingId == audioId

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedButton(
            onClick = { localExpanded = !localExpanded },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("read_original_btn_$itemId")
        ) {
            Icon(
                imageVector = Icons.Rounded.Translate,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (showPanel) {
                    if (isEs) "Ocultar Idioma Original (${record.languageNameEs})"
                    else "Hide Original Language (${record.languageNameEn})"
                } else {
                    if (isEs) "Leer en Idioma Original (${record.languageCode.uppercase()})"
                    else "Read in Original Language (${record.languageCode.uppercase()})"
                }
            )
        }

        if (showPanel) {
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.42f),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("original_language_panel_$itemId")
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEs) record.languageNameEs else record.languageNameEn,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        FilledTonalButton(
                            onClick = {
                                onSpeak(
                                    audioId,
                                    record.spokenPhoneticText,
                                    buildOriginalLanguageVoiceProfile(record)
                                )
                            },
                            modifier = Modifier.testTag("listen_original_btn_$itemId")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = if (isSpeaking) "Stop" else "Listen Original",
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                if (isSpeaking) {
                                    if (isEs) "Detener" else "Stop"
                                } else {
                                    if (isEs) "Escuchar Original" else "Listen Original"
                                }
                            )
                        }
                    }

                    val scriptDirection = if (record.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                    CompositionLocalProvider(LocalLayoutDirection provides scriptDirection) {
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = record.originalScript,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = if (record.isRtl) TextAlign.End else TextAlign.Start,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp)
                            )
                        }
                    }

                    Text(
                        text = "${if (isEs) "Transliteración: " else "Transliteration: "}${record.transliteration}",
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${if (isEs) "Guía de Pronunciación: " else "Pronunciation Guide: "}${if (isEs) record.pronunciationGuideEs else record.pronunciationGuideEn}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${if (isEs) "Origen Histórico: " else "Historical Origin: "}${if (isEs) record.historicalOriginEs else record.historicalOriginEn}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun SolemnLatinConsecrationsShowcase(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val consecrations = OfflineOriginalLanguagePrayersData.solemnLatinConsecrations
    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("solemn_latin_consecrations_showcase"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = CandleGoldLight.copy(alpha = 0.55f)),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "6 Consagraciones Solemnes en Latín Eclesiástico"
                        else "6 Solemn Ecclesiastical Latin Consecrations",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = if (isEs) "Texto latino auténtico, guía fonética, traducción completa y narración en latín sin conexión."
                    else "Authentic Latin text, phonetic pronunciation guide, complete EN/ES translations, and offline Latin audio.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        consecrations.forEach { item ->
            var expanded by remember(item.id) { mutableStateOf(false) }
            var showFullscreen by remember(item.id) { mutableStateOf(false) }
            val audioLatinId = "latin_cons_lat_${item.id}"
            val isSpeakingLatin = speakingId == audioLatinId

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("solemn_latin_cons_card_${item.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = null,
                            fallbackDrawableRes = item.artworkRes,
                            contentDescription = item.titleLatin,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = item.titleLatin,
                            fullscreenSubtitle = if (isEs) item.authorAndYearEs else item.authorAndYearEn,
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = item.titleLatin,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isEs) item.titleEs else item.titleEn,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) item.authorAndYearEs else item.authorAndYearEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        IconButton(
                            onClick = { expanded = !expanded },
                            modifier = Modifier.testTag("solemn_latin_cons_toggle_${item.id}")
                        ) {
                            Icon(
                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = if (expanded) "Collapse" else "Expand"
                            )
                        }
                    }

                    if (expanded) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilledTonalButton(
                                onClick = {
                                    onSpeak(audioLatinId, item.latinText, buildEcclesiasticalLatinVoiceProfile())
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("solemn_latin_listen_${item.id}")
                            ) {
                                Icon(
                                    imageVector = if (isSpeakingLatin) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    if (isSpeakingLatin) (if (isEs) "Detener" else "Stop")
                                    else (if (isEs) "Escuchar Latín" else "Listen Latin")
                                )
                            }
                            OutlinedButton(
                                onClick = { showFullscreen = true },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Pantalla Completa" else "Full Screen")
                            }
                        }

                        Surface(
                            color = CandleGoldLight.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "LATIN",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = item.latinText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${if (isEs) "Fonética: " else "Phonetics: "}${item.phoneticGuide}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }

                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (isEs) "Traducción al Español" else "English Translation",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = if (isEs) item.translationEs else item.translationEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isEs) item.historicalNoteEs else item.historicalNoteEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            if (showFullscreen) {
                FullscreenPrayerReaderDialog(
                    title = item.titleLatin,
                    subtitle = "${if (isEs) item.titleEs else item.titleEn} • ${if (isEs) item.authorAndYearEs else item.authorAndYearEn}",
                    bodyText = "${item.latinText}\n\n— ${if (isEs) "Traducción" else "Translation"} —\n${if (isEs) item.translationEs else item.translationEn}",
                    artworkUri = null,
                    fallbackArtworkRes = item.artworkRes,
                    isEs = isEs,
                    isSpeaking = isSpeakingLatin,
                    onToggleSpeak = {
                        onSpeak(audioLatinId, item.latinText, buildEcclesiasticalLatinVoiceProfile())
                    },
                    onDismiss = { showFullscreen = false },
                    extraNote = item.phoneticGuide
                )
            }
        }
    }
}

@Composable
fun LatinPrayersTreasurySubTab(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf<LatinTreasuryCategory?>(null) }
    val allEntries = OfflineOriginalLanguagePrayersData.latinTreasuryEntries
    val filtered = remember(selectedCategory) {
        if (selectedCategory == null) allEntries else allEntries.filter { it.category == selectedCategory }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("latin_prayers_treasury_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = if (isEs) "Tesoro de Oraciones en Latín Eclesiástico"
                    else "Ecclesiastical Latin Prayers Treasury",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) "6 Consagraciones Solemnes en Latín, Rosario cuenta por cuenta, Coronillas, Novenas y Guía de Pronunciación."
                    else "6 Solemn Latin Consecrations, Step-by-Step Latin Rosary & 20 Mysteries, Chaplets, Novenas & Pronunciation Guide.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text(if (isEs) "Todo (${allEntries.size})" else "All (${allEntries.size})") },
                    modifier = Modifier.testTag("latin_filter_all")
                )
            }
            items(LatinTreasuryCategory.entries) { cat ->
                val count = allEntries.count { it.category == cat }
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    label = { Text("${if (isEs) cat.labelEs else cat.labelEn} ($count)") },
                    modifier = Modifier.testTag("latin_filter_${cat.name.lowercase()}")
                )
            }
        }

        filtered.forEach { entry ->
            var expanded by remember(entry.id) { mutableStateOf(entry.category != LatinTreasuryCategory.LATIN_CONSECRATIONS) }
            val audioId = "latin_treasury_${entry.id}"
            val isSpeaking = speakingId == audioId

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("latin_entry_${entry.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = null,
                            fallbackDrawableRes = entry.artworkRes,
                            contentDescription = entry.titleLatin,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = entry.titleLatin,
                            fullscreenSubtitle = if (isEs) entry.subtitleEs else entry.subtitleEn,
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = entry.titleLatin,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isEs) entry.titleEs else entry.titleEn,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) entry.subtitleEs else entry.subtitleEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        IconButton(onClick = { expanded = !expanded }) {
                            Icon(
                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = if (expanded) "Collapse" else "Expand"
                            )
                        }
                    }

                    if (expanded) {
                        val steps = if (isEs) entry.stepByStepEs else entry.stepByStepEn
                        if (steps.isNotEmpty()) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "Tutorial Paso a Paso de las Cuentas" else "Step-by-Step Bead Tutorial",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    steps.forEach { step ->
                                        Text(
                                            text = "• $step",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }

                        Surface(
                            color = CandleGoldLight.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "LATIN TEXT",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    FilledTonalButton(
                                        onClick = {
                                            onSpeak(audioId, entry.latinText, buildEcclesiasticalLatinVoiceProfile())
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Latín" else "Listen Latin"))
                                    }
                                }
                                Text(
                                    text = entry.latinText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${if (isEs) "Pronunciación: " else "Pronunciation: "}${entry.phoneticGuide}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }

                        Text(
                            text = if (isEs) entry.translationEs else entry.translationEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

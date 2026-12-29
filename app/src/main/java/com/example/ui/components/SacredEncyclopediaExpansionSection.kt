package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Church
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.V33EnrichmentPackLoader

/**
 * 100% Offline Sacred Reference Encyclopedia Hub for v33.0:
 * 1. 18 Sacred Relics & World Pilgrimage Shrines
 * 2. 24 Great Sacred Authors, Church Fathers & Bible Translators
 * 3. 12 Bible Translations & Four-Senses Interpretation Guides
 * 4. 28 Sacred Music Composer Dossiers + 72 Ukulele/Mandolin/Piano Chord Diagrams
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SacredEncyclopediaExpansionSection(
    isEs: Boolean,
    onSpeak: (id: String, text: String) -> Unit
) {
    val pack = remember { V33EnrichmentPackLoader.enrichmentPack }
    val musicPack = remember { V33EnrichmentPackLoader.musicDossiersAndChords }
    var tab by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var chordInstrument by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sacred_encyclopedia_v33_hub"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = if (isEs) {
                        "✦ Enciclopedia Sagrada: Reliquias, Autores, Traducciones y Acordes (Offline)"
                    } else {
                        "✦ Sacred Encyclopedia: Relics, Great Authors, Translations & Chord Charts (Offline)"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) {
                        "${pack.relicsAndShrines.size} Reliquias y Santuarios • ${pack.greatAuthorsAndTranslators.size} Grandes Autores • ${pack.bibleTranslationsAndInterpretations.size} Traducciones e Interpretación • ${musicPack.creatorDossiers.size} Compositores y ${musicPack.ukuleleChords.size + musicPack.mandolinChords.size + musicPack.pianoChords.size} Acordes"
                    } else {
                        "${pack.relicsAndShrines.size} Relics & Shrines • ${pack.greatAuthorsAndTranslators.size} Great Authors • ${pack.bibleTranslationsAndInterpretations.size} Translations & Hermeneutics • ${musicPack.creatorDossiers.size} Composer Dossiers & ${musicPack.ukuleleChords.size + musicPack.mandolinChords.size + musicPack.pianoChords.size} Chords"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf(
                0 to (if (isEs) "⛪ Reliquias (${pack.relicsAndShrines.size})" else "⛪ Relics & Shrines (${pack.relicsAndShrines.size})"),
                1 to (if (isEs) "✍️ Autores (${pack.greatAuthorsAndTranslators.size})" else "✍️ Great Authors (${pack.greatAuthorsAndTranslators.size})"),
                2 to (if (isEs) "📜 Traducciones (${pack.bibleTranslationsAndInterpretations.size})" else "📜 Translations (${pack.bibleTranslationsAndInterpretations.size})"),
                3 to (if (isEs) "🎸 Compositores y Acordes" else "🎸 Composers & Chords")
            ).forEach { (idx, label) ->
                FilterChip(
                    selected = tab == idx,
                    onClick = { tab = idx },
                    label = { Text(label, fontWeight = FontWeight.SemiBold) },
                    modifier = Modifier.testTag("encyclopedia_v33_tab_$idx")
                )
            }
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text(if (isEs) "Buscar reliquia, autor, traducción o compositor..." else "Search relic, author, translation, or composer...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("encyclopedia_v33_search")
        )

        val q = query.trim().lowercase()
        when (tab) {
            0 -> {
                val filtered = pack.relicsAndShrines.filter {
                    q.isEmpty() || it.nameEn.lowercase().contains(q) || it.nameEs.lowercase().contains(q) ||
                        it.locationEn.lowercase().contains(q) || it.summaryEn.lowercase().contains(q)
                }
                filtered.forEach { relic ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(if (isEs) relic.nameEs else relic.nameEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("${if (isEs) relic.locationEs else relic.locationEn} • ${relic.era}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(onClick = {
                                    val txt = if (isEs) "${relic.nameEs}. ${relic.summaryEs} ${relic.prayerEs}" else "${relic.nameEn}. ${relic.summaryEn} ${relic.prayerEn}"
                                    onSpeak("relic_${relic.id}", txt)
                                }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = if (isEs) "Escuchar" else "Listen")
                                }
                            }
                            Text(if (isEs) relic.summaryEs else relic.summaryEn, style = MaterialTheme.typography.bodyMedium)
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                Text("🙏 ${if (isEs) relic.prayerEs else relic.prayerEn}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                            }
                        }
                    }
                }
            }
            1 -> {
                val filtered = pack.greatAuthorsAndTranslators.filter {
                    q.isEmpty() || it.name.lowercase().contains(q) || it.famousWorks.lowercase().contains(q) ||
                        it.tradition.lowercase().contains(q) || it.summaryEn.lowercase().contains(q)
                }
                filtered.forEach { auth ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${auth.name} (${auth.era})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(auth.tradition, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(onClick = {
                                    onSpeak("auth_${auth.id}", "${auth.name}. ${if (isEs) auth.summaryEs else auth.summaryEn}")
                                }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = if (isEs) "Escuchar" else "Listen")
                                }
                            }
                            Text("📚 ${auth.famousWorks}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.secondary)
                            Text(if (isEs) auth.summaryEs else auth.summaryEn, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            2 -> {
                val filtered = pack.bibleTranslationsAndInterpretations.filter {
                    q.isEmpty() || it.code.lowercase().contains(q) || it.nameEn.lowercase().contains(q) ||
                        it.nameEs.lowercase().contains(q) || it.notesEn.lowercase().contains(q)
                }
                filtered.forEach { tr ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("[${tr.code}] ${if (isEs) tr.nameEs else tr.nameEn}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(if (isEs) tr.methodEs else tr.methodEn, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(onClick = {
                                    onSpeak("tr_${tr.id}", if (isEs) "${tr.nameEs}. ${tr.notesEs}" else "${tr.nameEn}. ${tr.notesEn}")
                                }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = if (isEs) "Escuchar" else "Listen")
                                }
                            }
                            Text(if (isEs) tr.notesEs else tr.notesEn, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            3 -> {
                // Chord Charts (Ukulele / Mandolin / Piano)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Ukulele (${musicPack.ukuleleChords.size})", "Mandolin (${musicPack.mandolinChords.size})", "Piano (${musicPack.pianoChords.size})").forEachIndexed { idx, lbl ->
                        FilterChip(selected = chordInstrument == idx, onClick = { chordInstrument = idx }, label = { Text(lbl) })
                    }
                }
                val chordMap = when (chordInstrument) {
                    0 -> musicPack.ukuleleChords
                    1 -> musicPack.mandolinChords
                    else -> musicPack.pianoChords
                }
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    FlowRow(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        chordMap.entries.forEach { (chord, voicing) ->
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Text(
                                    text = "$chord: $voicing",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                // Composer Dossiers
                musicPack.creatorDossiers.values.filter {
                    q.isEmpty() || it.pieceId.lowercase().contains(q) || it.creatorBioEn.lowercase().contains(q) || it.creatorBioEs.lowercase().contains(q)
                }.forEach { dossier ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = dossier.pieceId.removePrefix("music_").replace("_", " ").replaceFirstChar { it.uppercase() },
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                IconButton(onClick = {
                                    onSpeak("dossier_${dossier.pieceId}", if (isEs) dossier.creatorBioEs else dossier.creatorBioEn)
                                }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = if (isEs) "Escuchar" else "Listen")
                                }
                            }
                            Text(if (isEs) dossier.creatorBioEs else dossier.creatorBioEn, style = MaterialTheme.typography.bodyMedium)
                            val hist = if (isEs) dossier.historyEs else dossier.historyEn
                            if (hist.isNotBlank()) {
                                Text(hist, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

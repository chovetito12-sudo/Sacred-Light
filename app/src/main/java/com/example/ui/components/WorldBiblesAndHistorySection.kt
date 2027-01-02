package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.CompanionMode
import com.example.data.offline.OfflineExpandedBibleHistoryData
import com.example.data.offline.OfflineWorldBiblesAndHistoryData
import com.example.data.offline.WorldBibleEdition
import com.example.data.offline.WorldBibleGroup
import com.example.media.VoiceProfile

@Composable
fun WorldBiblesAndHistorySection(
    isEs: Boolean,
    speakingId: String?,
    selectedWorldBibleId: String,
    onSelectWorldBible: (String) -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeSubTab by remember { mutableIntStateOf(0) } // 0 = Complete Offline Bibles (12), 1 = 120 Translations, 2 = Ethiopian 81-Book, 3 = Book of Mormon, 4 = Bible History
    var activeCompleteBibleId by remember(selectedWorldBibleId, isEs) {
        mutableStateOf(
            com.example.data.offline.CompleteOfflineBibleRepository.closestCompleteIdFor(
                selectedWorldBibleId,
                isEs
            )
        )
    }
    var selectedGroup by remember { mutableStateOf(if (isEs) WorldBibleGroup.SPANISH else WorldBibleGroup.ENGLISH) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedEditionId by remember { mutableStateOf(selectedWorldBibleId) }

    val filteredEditions = remember(selectedGroup, searchQuery) {
        val q = searchQuery.trim()
        val base = if (q.isNotEmpty()) {
            OfflineWorldBiblesAndHistoryData.allWorldEditions
        } else {
            OfflineWorldBiblesAndHistoryData.editionsForGroup(selectedGroup)
        }
        base.filter { ed ->
            q.isEmpty() ||
                ed.name.contains(q, ignoreCase = true) ||
                ed.code.contains(q, ignoreCase = true) ||
                ed.noteEn.contains(q, ignoreCase = true) ||
                ed.noteEs.contains(q, ignoreCase = true) ||
                ed.group.labelEn.contains(q, ignoreCase = true)
        }
    }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_ancient_bibles_codex)
    } else null

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Hero banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AsyncImage(
                    model = R.drawable.img_ancient_bibles_codex,
                    contentDescription = if (isEs) "Biblias antiguas en arameo, griego, latín y ge'ez etíope" else "Ancient Aramaic, Greek, Latin, and Ethiopian Ge'ez Bible manuscripts",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                )
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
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
                        val totalEditions = OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount
                        Text(
                            text = if (isEs) {
                                "Biblias del Mundo e Historia ($totalEditions Ediciones 100% Offline)"
                            } else {
                                "World Bibles & Translation History ($totalEditions Editions • 100% Offline)"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    val totalEditionsSummary = OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount
                    Text(
                        text = if (isEs) {
                            "Las $totalEditionsSummary ediciones están sincronizadas y listas 100% sin internet desde el primer momento (sin descargas): lector completo libro por libro y versículo por versículo, comparador de $totalEditionsSummary traducciones, Biblia Etíope (81 libros), Libro de Mormón e Historia Bíblica."
                        } else {
                            "All $totalEditionsSummary Bible editions are synced and ready 100% offline from the start (zero downloads needed): complete book-by-book & verse-by-verse reader, all $totalEditionsSummary translations comparator, Ethiopian 81-Book Canon, Book of Mormon & Bible History."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Sub-tab switcher — all counts dynamically synced to OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount
        val syncedBibleCount = OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount
        val subTabs = listOf(
            if (isEs) "Lector Completo ($syncedBibleCount Offline)" else "Full Offline Reader ($syncedBibleCount)",
            if (isEs) "$syncedBibleCount Traducciones" else "$syncedBibleCount Translations",
            if (isEs) "Etíope (81)" else "Ethiopian (81)",
            if (isEs) "Libro de Mormón" else "Book of Mormon",
            if (isEs) "Historia Bíblica (${OfflineWorldBiblesAndHistoryData.bibleHistoryChapters.size})" else "Bible History (${OfflineWorldBiblesAndHistoryData.bibleHistoryChapters.size})",
            if (isEs) "Testigos de Jehová" else "Jehovah's Witnesses",
            if (isEs) "Autores e Interpretaciones" else "Authors & Interpretations"
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(subTabs.indices.toList()) { idx ->
                FilterChip(
                    selected = activeSubTab == idx,
                    onClick = { activeSubTab = idx },
                    label = { Text(subTabs[idx]) },
                    modifier = Modifier.testTag("world_bible_subtab_$idx")
                )
            }
        }

        when (activeSubTab) {
            0 -> {
                CompleteOfflineBibleReaderSection(
                    isEs = isEs,
                    initialEditionId = activeCompleteBibleId,
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onAskCharacterLive = onAskCharacterLive
                )
            }

            1 -> {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            if (isEs) "Buscar KJV, RVR, NVI, Arameo, Griego, Latín, Etíope..."
                            else "Search KJV, NIV, ESV, RVR, Aramaic, Greek, Latin, Ethiopian..."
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
                        .testTag("world_bible_search")
                )

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(WorldBibleGroup.entries) { group ->
                        FilterChip(
                            selected = selectedGroup == group && searchQuery.isBlank(),
                            onClick = {
                                selectedGroup = group
                                searchQuery = ""
                            },
                            label = { Text(if (isEs) group.labelEs else group.labelEn) },
                            modifier = Modifier.testTag("world_bible_group_${group.name.lowercase()}")
                        )
                    }
                }

                filteredEditions.forEach { edition ->
                    WorldBibleEditionCard(
                        edition = edition,
                        isEs = isEs,
                        isSelected = edition.id == selectedWorldBibleId,
                        isExpanded = edition.id == expandedEditionId,
                        speakingId = speakingId,
                        onToggleExpand = {
                            expandedEditionId = if (expandedEditionId == edition.id) "" else edition.id
                        },
                        onSelectDefault = { onSelectWorldBible(edition.id) },
                        onOpenCompleteReader = {
                            activeCompleteBibleId = com.example.data.offline.CompleteOfflineBibleRepository
                                .closestCompleteIdFor(edition.id, isEs)
                            activeSubTab = 0
                        },
                        onSpeak = onSpeak,
                        onAskCharacterLive = onAskCharacterLive
                    )
                }
            }

            2 -> {
                // Ethiopian 81-Book Canon & Interpretations
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (isEs) "Canon de la Iglesia Ortodoxa Etíope Tewahedo (81 Libros)" else "Ethiopian Orthodox Tewahedo Bible (81-Book Ge'ez Canon)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "Etiopía abrazó el cristianismo desde el siglo IV y conservó en lengua antigua Ge'ez el canon bíblico más amplio del mundo (46 libros del Antiguo Testamento y 35 del Nuevo), preservando libros completos como 1 Enoc y Jubileos."
                            } else {
                                "Ethiopia embraced Christianity in the 4th century and preserved in ancient Ge'ez the world's largest traditional Christian Bible canon (46 Old Testament + 35 New Testament books), including complete texts of 1 Enoch and Jubilees."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                OfflineWorldBiblesAndHistoryData.ethiopianUniqueBooks.forEach { book ->
                    val audioId = "eth_book_${book.id}"
                    val isSpeaking = speakingId == audioId
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = if (isEs) book.titleEs else book.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${book.geezName} • ${book.era}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isEs) book.summaryEs else book.summaryEn,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ) {
                                Text(
                                    text = if (isEs) book.samplePassageEs else book.samplePassageEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Text(
                                text = if (isEs) book.interpretationEs else book.interpretationEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilledTonalButton(
                                    onClick = {
                                        val speakText = if (isEs) {
                                            "${book.titleEs}. ${book.summaryEs} ${book.samplePassageEs} ${book.interpretationEs}"
                                        } else {
                                            "${book.titleEn}. ${book.summaryEn} ${book.samplePassageEn} ${book.interpretationEn}"
                                        }
                                        onSpeak(audioId, speakText, VoiceProfile.Narrator)
                                    },
                                    modifier = Modifier.testTag("eth_listen_${book.id}")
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
                                        val q = if (isEs) {
                                            "Explícame con cariño el significado espiritual de ${book.titleEs} en la Biblia Etíope de 81 libros."
                                        } else {
                                            "Please share the spiritual meaning and history of ${book.titleEn} in the Ethiopian 81-book Bible."
                                        }
                                        onAskCharacterLive(CompanionMode.JESUS, q)
                                    },
                                    modifier = Modifier.testTag("eth_ask_${book.id}")
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isEs) "Preguntar a IA" else "Ask AI")
                                }
                            }
                        }
                    }
                }
            }

            3 -> {
                // Book of Mormon (Church of Jesus Christ of Latter-day Saints)
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (isEs) "La Iglesia de Jesucristo de los Santos de los Últimos Días • El Libro de Mormón" else "The Church of Jesus Christ of Latter-day Saints • The Book of Mormon",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "Otro Testamento de Jesucristo leído junto a la Santa Biblia. También puedes elegir la perspectiva 'Iglesia de Jesucristo (SUD)' en Ajustes → Perspectiva de Interpretación."
                            } else {
                                "Another Testament of Jesus Christ read alongside the Holy Bible. You can also select 'Church of Jesus Christ (LDS & Book of Mormon)' in Studio Settings → Beliefs & Interpretation Perspective."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                OfflineWorldBiblesAndHistoryData.bookOfMormonPassages.forEach { passage ->
                    val audioId = "bom_${passage.id}"
                    val isSpeaking = speakingId == audioId
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = if (isEs) passage.referenceEs else passage.referenceEn,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) passage.titleEs else passage.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ) {
                                Text(
                                    text = "\"${if (isEs) passage.textEs else passage.textEn}\"",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontStyle = FontStyle.Italic,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Text(
                                text = if (isEs) passage.reflectionEs else passage.reflectionEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilledTonalButton(
                                    onClick = {
                                        val speakText = if (isEs) {
                                            "${passage.referenceEs}. ${passage.titleEs}. ${passage.textEs}. ${passage.reflectionEs}"
                                        } else {
                                            "${passage.referenceEn}. ${passage.titleEn}. ${passage.textEn}. ${passage.reflectionEn}"
                                        }
                                        onSpeak(audioId, speakText, VoiceProfile.Narrator)
                                    },
                                    modifier = Modifier.testTag("bom_listen_${passage.id}")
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
                                        val q = if (isEs) {
                                            "Conversemos con amor sobre ${passage.referenceEs} del Libro de Mormón y cómo se une con los Evangelios de la Biblia."
                                        } else {
                                            "Let's reflect together on ${passage.referenceEn} from The Book of Mormon and how it harmonizes with the Gospels in the Bible."
                                        }
                                        onAskCharacterLive(CompanionMode.JESUS, q)
                                    },
                                    modifier = Modifier.testTag("bom_ask_${passage.id}")
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isEs) "Preguntar a Jesús" else "Ask Jesus")
                                }
                            }
                        }
                    }
                }
            }

            4 -> {
                // History of the Bible & Why Different Translations & Interpretations Exist
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.HistoryEdu, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = if (isEs) "Historia de la Biblia y Por Qué Existen Tantas Traducciones" else "History of the Bible & Why Different Translations Exist",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = if (isEs) {
                                "Descubre cómo viajaron las Sagradas Escrituras desde antiguos pergaminos hebreos y arameos hasta hoy—y por qué existen traducciones literales, dinámicas y cánones de 66, 73, 79 y 81 libros."
                            } else {
                                "Trace how Sacred Scripture traveled from ancient Hebrew & Aramaic scrolls to today—and understand why literal, thought-for-thought, paraphrase, and 66-, 73-, 79-, and 81-book traditions exist."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                OfflineWorldBiblesAndHistoryData.bibleHistoryChapters.forEach { chapter ->
                    val audioId = "bible_hist_${chapter.id}"
                    val isSpeaking = speakingId == audioId
                    var showFullStory by remember(chapter.id) { mutableStateOf(false) }
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.testTag("bible_hist_card_${chapter.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = chapter.eraBadge,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = if (isEs) chapter.titleEs else chapter.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) chapter.narrativeEs else chapter.narrativeEn,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            val fullStory = if (isEs) chapter.fullStoryEs else chapter.fullStoryEn
                            if (fullStory.isNotBlank()) {
                                OutlinedButton(
                                    onClick = { showFullStory = !showFullStory },
                                    modifier = Modifier.testTag("bible_hist_story_toggle_${chapter.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        if (showFullStory) {
                                            if (isEs) "Ocultar Historia Completa y Referencias" else "Hide Full Story & References"
                                        } else {
                                            if (isEs) "Leer Historia Completa y Referencias" else "Read Full Story & Historical References"
                                        }
                                    )
                                }
                                if (showFullStory) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.28f)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = if (isEs) "Relato Histórico Completo" else "Full Historical Story",
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = fullStory,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                            val keyFigs = if (isEs) chapter.keyFiguresEs else chapter.keyFiguresEn
                                            if (keyFigs.isNotBlank()) {
                                                Text(
                                                    text = (if (isEs) "Figuras Clave: " else "Key Figures: ") + keyFigs,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                            if (chapter.scriptureAndHistoricalRefs.isNotBlank()) {
                                                Text(
                                                    text = (if (isEs) "Referencias Bíblicas e Históricas: " else "Scripture & Historical References: ") + chapter.scriptureAndHistoricalRefs,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontStyle = FontStyle.Italic,
                                                    color = MaterialTheme.colorScheme.secondary
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = if (isEs) "¿Por qué existen diferencias?" else "Why Translations & Interpretations Differ:",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = if (isEs) chapter.whyDifferencesMatterEs else chapter.whyDifferencesMatterEn,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        val speakText = if (isEs) {
                                            "${chapter.titleEs}. ${chapter.narrativeEs} ${chapter.fullStoryEs} ${chapter.whyDifferencesMatterEs}"
                                        } else {
                                            "${chapter.titleEn}. ${chapter.narrativeEn} ${chapter.fullStoryEn} ${chapter.whyDifferencesMatterEn}"
                                        }
                                        onSpeak(audioId, speakText, VoiceProfile.Narrator)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("bible_hist_listen_${chapter.id}")
                                ) {
                                    Icon(
                                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Historia" else "Listen to Chapter"))
                                }
                                OutlinedButton(
                                    onClick = {
                                        val q = if (isEs) {
                                            "Cuéntame más sobre '${chapter.titleEs}' (${chapter.scriptureAndHistoricalRefs}) con detalles bíblicos e históricos."
                                        } else {
                                            "Tell me more about '${chapter.titleEn}' (${chapter.scriptureAndHistoricalRefs}) with warm biblical and historical context."
                                        }
                                        onAskCharacterLive(CompanionMode.JESUS, q)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isEs) "Explorar" else "Ask Guide")
                                }
                            }
                        }
                    }
                }
            }

            5 -> {
                // Jehovah's Witnesses Faith & Perspectives Section (100% Offline)
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                    modifier = Modifier.testTag("jw_perspectives_header_card")
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Public, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = if (isEs) "Testigos de Jehová: Fe y Perspectivas Bíblicas" else "Jehovah's Witnesses: Faith & Perspectives",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = if (isEs) {
                                "Guía respetuosa y 100% sin conexión sobre las creencias, la esperanza del Reino, la Traducción del Nuevo Mundo y el énfasis en el nombre divino Jehová (YHWH), junto a los puentes de amor y paz compartidos con toda la familia cristiana."
                            } else {
                                "A respectful, 100% offline study guide exploring Jehovah's Witnesses beliefs, God's Kingdom and earthly paradise hope, the New World Translation, and honoring God's personal name Jehovah (YHWH)—highlighting shared bridges of peace and Scripture."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                OfflineExpandedBibleHistoryData.jehovahsWitnessTopics.forEach { topic ->
                    val audioId = "jw_topic_${topic.id}"
                    val isSpeaking = speakingId == audioId
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.testTag("jw_topic_card_${topic.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = "${topic.badge} • ${topic.scriptureRef}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = if (isEs) topic.titleEs else topic.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) topic.summaryEs else topic.summaryEn,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                            ) {
                                Text(
                                    text = if (isEs) topic.keyPointsEs else topic.keyPointsEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)
                            ) {
                                Text(
                                    text = if (isEs) topic.ecumenicalBridgeEs else topic.ecumenicalBridgeEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        val speech = if (isEs) {
                                            "${topic.titleEs}. ${topic.summaryEs} ${topic.keyPointsEs}"
                                        } else {
                                            "${topic.titleEn}. ${topic.summaryEn} ${topic.keyPointsEn}"
                                        }
                                        onSpeak(audioId, speech, VoiceProfile.Narrator)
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
                                    onClick = {
                                        val prompt = if (isEs) {
                                            "Explícame respetuosamente la perspectiva de los Testigos de Jehová sobre '${topic.titleEs}' (${topic.scriptureRef}) y cómo dialoga con otras tradiciones cristianas."
                                        } else {
                                            "Respectfully explain the Jehovah's Witnesses perspective on '${topic.titleEn}' (${topic.scriptureRef}) and how it compares with other Christian traditions."
                                        }
                                        onAskCharacterLive(CompanionMode.JESUS, prompt)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isEs) "Preguntar" else "Ask Guide")
                                }
                            }
                        }
                    }
                }
            }

            6 -> {
                BibleTranslationsAndInterpretationsHistoryPanel(
                    isEs = isEs,
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onAskCharacterLive = onAskCharacterLive
                )
            }
        }
    }
}

@Composable
private fun WorldBibleEditionCard(
    edition: WorldBibleEdition,
    isEs: Boolean,
    isSelected: Boolean,
    isExpanded: Boolean,
    speakingId: String?,
    onToggleExpand: () -> Unit,
    onSelectDefault: () -> Unit,
    onOpenCompleteReader: () -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit
) {
    val audioId = "wb_${edition.id}"
    val isSpeaking = speakingId == audioId

    Card(
        onClick = onToggleExpand,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("world_bible_card_${edition.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Text(
                            text = edition.code,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Column {
                        Text(
                            text = edition.name,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${edition.year} • ${if (isEs) edition.style.labelEs else edition.style.labelEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Text(
                text = if (isEs) edition.noteEs else edition.noteEn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (isExpanded) {
                HorizontalDivider()
                edition.originalScriptLine?.let { script ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = script,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            edition.transliterationLine?.let { trans ->
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = trans,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic
                                )
                            }
                        }
                    }
                }

                InlineBibleTranslationHistoryBox(
                    edition = edition,
                    isEs = isEs
                )

                ParallelVerseBlock(
                    label = if (isEs) "Salmo 23:1–2" else "Psalm 23:1–2",
                    verse = edition.psalm23Sample
                )
                ParallelVerseBlock(
                    label = if (isEs) "Bienaventuranzas (Mateo 5:3–9)" else "Beatitudes (Matthew 5:3–9)",
                    verse = edition.beatitudesSample
                )
                ParallelVerseBlock(
                    label = if (isEs) "Juan 1:1–5" else "John 1:1–5",
                    verse = edition.john1Sample
                )
                ParallelVerseBlock(
                    label = if (isEs) "Padre Nuestro (Mateo 6:9–10)" else "Lord's Prayer (Matthew 6:9–10)",
                    verse = edition.lordsPrayerSample
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onSelectDefault,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("world_bible_select_${edition.id}")
                    ) {
                        Text(
                            if (isSelected) {
                                if (isEs) "Activa Offline" else "Active Offline"
                            } else {
                                if (isEs) "Usar Esta Biblia" else "Use This Bible"
                            }
                        )
                    }
                    FilledTonalButton(
                        onClick = {
                            val text = "${edition.name}. ${edition.psalm23Sample} ${edition.beatitudesSample} ${edition.lordsPrayerSample}"
                            onSpeak(audioId, text, VoiceProfile.Narrator)
                        },
                        modifier = Modifier.testTag("world_bible_speak_${edition.id}")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isEs) "Escuchar" else "Listen",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            val q = if (isEs) {
                                "Cuéntame sobre la traducción ${edition.name} (${edition.year}) y qué la hace especial para leer la Biblia."
                            } else {
                                "Tell me about the ${edition.name} (${edition.year}) translation and what makes its heritage special."
                            }
                            onAskCharacterLive(CompanionMode.JESUS, q)
                        },
                        modifier = Modifier.testTag("world_bible_ask_${edition.id}")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = if (isEs) "Preguntar a IA" else "Ask AI", modifier = Modifier.size(18.dp))
                    }
                }
                FilledTonalButton(
                    onClick = onOpenCompleteReader,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("world_bible_open_full_${edition.id}")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Abrir Biblia Completa Sin Conexión" else "Read Complete Bible Offline (All Books & Chapters)")
                }
            }
        }
    }
}

@Composable
private fun ParallelVerseBlock(label: String, verse: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = verse,
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic
            )
        }
    }
}

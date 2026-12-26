package com.example.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.model.CompanionMode
import com.example.data.offline.CompleteOfflineBible
import com.example.data.offline.CompleteOfflineBibleRepository
import com.example.data.offline.OfflineBibleSearchHit
import com.example.media.VoiceProfile

/**
 * Full-Bible standalone offline reader allowing users to browse EVERY book,
 * EVERY chapter, and EVERY verse of 12 complete public-domain Bibles & sacred texts
 * (English Catholic 73-book, English Protestant 66-book, Spanish Catholic 73-book,
 * Reina-Valera 1909, Latin Vulgate 73-book, Koine Greek NT, Aramaic Peshitta NT,
 * and Complete Book of Mormon) — with full-text verse search and multi-character audio narration.
 */
@Composable
fun CompleteOfflineBibleReaderSection(
    isEs: Boolean,
    initialEditionId: String,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedEditionId by remember(initialEditionId) { mutableStateOf(initialEditionId) }
    var loadedBible by remember { mutableStateOf<CompleteOfflineBible?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var loadError by remember { mutableStateOf<String?>(null) }

    var selectedBookIndex by remember { mutableIntStateOf(0) }
    var selectedChapterIndex by remember { mutableIntStateOf(0) }
    var verseSearchQuery by remember { mutableStateOf("") }
    var searchHits by remember { mutableStateOf<List<OfflineBibleSearchHit>>(emptyList()) }
    var isSearching by remember { mutableStateOf(false) }

    LaunchedEffect(selectedEditionId) {
        isLoading = true
        loadError = null
        try {
            val bible = CompleteOfflineBibleRepository.loadBible(context, selectedEditionId)
            loadedBible = bible
            selectedBookIndex = selectedBookIndex.coerceIn(0, (bible.books.size - 1).coerceAtLeast(0))
            val maxChap = (bible.books.getOrNull(selectedBookIndex)?.chapterCount ?: 1) - 1
            selectedChapterIndex = selectedChapterIndex.coerceIn(0, maxChap.coerceAtLeast(0))
        } catch (t: Throwable) {
            loadError = t.message ?: "Unable to open offline Bible asset."
        } finally {
            isLoading = false
        }
    }

    LaunchedEffect(loadedBible, verseSearchQuery) {
        val bible = loadedBible
        val q = verseSearchQuery.trim()
        if (bible == null || q.length < 2) {
            searchHits = emptyList()
            isSearching = false
        } else {
            isSearching = true
            searchHits = CompleteOfflineBibleRepository.searchBible(bible, q, maxResults = 50)
            isSearching = false
        }
    }

    val currentEdition = remember(selectedEditionId) {
        CompleteOfflineBibleRepository.editionById(selectedEditionId)
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Edition selector header card
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        val syncedTotal = com.example.data.offline.OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount
                        Text(
                            text = if (isEs) {
                                "$syncedTotal Ediciones Bíblicas 100% Offline (Sin Descarga)"
                            } else {
                                "$syncedTotal Bible Editions • 100% Offline (No Download Needed)"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "Todos los libros, capítulos y versículos integrados desde el inicio en ${CompleteOfflineBibleRepository.editions.size} textos completos de estudio y $syncedTotal traducciones."
                            } else {
                                "Every single book, chapter, and verse built directly into the app from the start across ${CompleteOfflineBibleRepository.editions.size} full-text volumes & all $syncedTotal editions."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Translation selector chips
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(CompleteOfflineBibleRepository.editions, key = { it.id }) { ed ->
                        FilterChip(
                            selected = selectedEditionId == ed.id,
                            onClick = { selectedEditionId = ed.id },
                            label = { Text("${ed.code} • ${ed.bookCount}") },
                            modifier = Modifier.testTag("complete_bible_ed_${ed.id}")
                        )
                    }
                }

                Text(
                    text = if (isEs) {
                        "${currentEdition.titleEs} — ${currentEdition.bookCount} libros • ${currentEdition.chapterCount} capítulos • ${currentEdition.verseCount} versículos"
                    } else {
                        "${currentEdition.titleEn} — ${currentEdition.bookCount} books • ${currentEdition.chapterCount} chapters • ${currentEdition.verseCount} verses"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = if (isEs) currentEdition.traditionNoteEs else currentEdition.traditionNoteEn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Full-Bible offline verse search bar
        OutlinedTextField(
            value = verseSearchQuery,
            onValueChange = { verseSearchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar palabra o versículo en toda esta Biblia..."
                    else "Search any word or phrase across all ${currentEdition.verseCount} verses..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (verseSearchQuery.isNotEmpty()) {
                    IconButton(onClick = { verseSearchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("complete_bible_search")
        )

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 28.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CircularProgressIndicator()
                    Text(
                        text = if (isEs) "Abriendo Biblia completa offline..." else "Opening complete offline Bible...",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        } else if (loadError != null) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.errorContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = loadError!!,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(14.dp)
                )
            }
        } else if (loadedBible != null) {
            val bible = loadedBible!!

            // If user typed a search query, show instant offline verse search hits
            if (verseSearchQuery.trim().length >= 2) {
                Text(
                    text = if (isSearching) {
                        if (isEs) "Buscando en toda la Biblia..." else "Searching entire Bible..."
                    } else if (isEs) {
                        "${searchHits.size} resultados encontrados en ${currentEdition.code}"
                    } else {
                        "${searchHits.size} matches found in ${currentEdition.code}"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                searchHits.forEach { hit ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedBookIndex = hit.bookIndex
                                selectedChapterIndex = (hit.chapterNumber - 1).coerceAtLeast(0)
                                verseSearchQuery = ""
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = hit.reference,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = hit.verseText,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            } else {
                // Book picker strip
                Text(
                    text = if (isEs) "Libro (${bible.books.size} libros):" else "Book (${bible.books.size} books):",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    itemsIndexed(bible.books, key = { idx, b -> "${bible.edition.id}_${idx}_${b.name}" }) { idx, book ->
                        FilterChip(
                            selected = selectedBookIndex == idx,
                            onClick = {
                                selectedBookIndex = idx
                                selectedChapterIndex = 0
                            },
                            label = { Text(book.name) },
                            modifier = Modifier.testTag("complete_bible_book_$idx")
                        )
                    }
                }

                val activeBook = bible.books.getOrNull(selectedBookIndex) ?: bible.books.first()

                // Chapter picker strip
                Text(
                    text = if (isEs) {
                        "Capítulo de ${activeBook.name} (${activeBook.chapterCount}):"
                    } else {
                        "${activeBook.name} Chapter (${activeBook.chapterCount}):"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items((1..activeBook.chapterCount).toList()) { chNum ->
                        FilterChip(
                            selected = selectedChapterIndex == chNum - 1,
                            onClick = { selectedChapterIndex = chNum - 1 },
                            label = { Text("$chNum") },
                            modifier = Modifier.testTag("complete_bible_chap_$chNum")
                        )
                    }
                }

                val activeVerses = activeBook.chapters.getOrNull(selectedChapterIndex) ?: emptyList()
                val chapterTitle = "${activeBook.name} ${selectedChapterIndex + 1}"
                val audioId = "complete_bible_${bible.edition.id}_${activeBook.index}_${selectedChapterIndex}"
                val isSpeaking = speakingId == audioId

                // Chapter Reader Card
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = chapterTitle,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${bible.edition.code} • ${activeVerses.size} ${if (isEs) "versículos" else "verses"} • 100% Offline",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            FilledTonalButton(
                                onClick = {
                                    val fullChapterSpeech = "$chapterTitle. " + activeVerses.joinToString(" ")
                                    onSpeak(audioId, fullChapterSpeech, VoiceProfile.Narrator)
                                },
                                modifier = Modifier.testTag("complete_bible_listen_chapter")
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                            }
                        }

                        HorizontalDivider()

                        // Render all verses in this chapter with clean superscript-style verse numbers
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            activeVerses.forEachIndexed { idx, verseText ->
                                Text(
                                    text = buildAnnotatedString {
                                        withStyle(
                                            SpanStyle(
                                                color = MaterialTheme.colorScheme.primary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        ) {
                                            append("${idx + 1}  ")
                                        }
                                        append(verseText)
                                    },
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        HorizontalDivider()

                        // Previous / Next Chapter navigation
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    if (selectedChapterIndex > 0) {
                                        selectedChapterIndex -= 1
                                    } else if (selectedBookIndex > 0) {
                                        selectedBookIndex -= 1
                                        val prevBook = bible.books[selectedBookIndex]
                                        selectedChapterIndex = (prevBook.chapterCount - 1).coerceAtLeast(0)
                                    }
                                },
                                enabled = selectedBookIndex > 0 || selectedChapterIndex > 0,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("complete_bible_prev_chapter")
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Anterior" else "Previous")
                            }
                            Button(
                                onClick = {
                                    if (selectedChapterIndex < activeBook.chapterCount - 1) {
                                        selectedChapterIndex += 1
                                    } else if (selectedBookIndex < bible.books.lastIndex) {
                                        selectedBookIndex += 1
                                        selectedChapterIndex = 0
                                    }
                                },
                                enabled = selectedBookIndex < bible.books.lastIndex || selectedChapterIndex < activeBook.chapterCount - 1,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("complete_bible_next_chapter")
                            ) {
                                Text(if (isEs) "Siguiente" else "Next")
                                Spacer(Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "Estoy leyendo $chapterTitle (${bible.edition.titleEs}). Por favor explícame su contexto histórico y su mensaje espiritual."
                                } else {
                                    "I am reading $chapterTitle (${bible.edition.titleEn}). Please explain its historical background and spiritual meaning for today."
                                }
                                onAskCharacterLive(CompanionMode.JESUS, prompt)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Preguntar sobre $chapterTitle" else "Ask AI Guide about $chapterTitle")
                        }
                    }
                }
            }
        }
    }
}

package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.offline.OfflineBundledArtResolver
import com.example.data.offline.OfflineKidsFaithBook
import com.example.data.offline.OfflineKidsFaithBooksData
import com.example.data.offline.OfflineKidsGardenData
import com.example.media.VoiceProfile

/**
 * Dedicated 100% Offline Public-Domain Children's Faith Books Library:
 * Displays 10 complete, multi-chapter illustrated faith books adapted from
 * timeless public-domain classics (The Pilgrim's Progress, Little Flowers of St. Francis,
 * Child's Story Bible OT & NT, Psalms for Bedtime, etc.) with a full-screen
 * chapter reader, font sizing, and instant Read-Aloud audio narration.
 */
@Composable
fun KidsFaithBooksSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val books = OfflineKidsFaithBooksData.allBooks
    var activeBook by remember { mutableStateOf<OfflineKidsFaithBook?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("kids_faith_books_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
            ),
            modifier = Modifier.fillMaxWidth()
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
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) {
                            "Biblioteca Infantil de Libros de Fe (${books.size} Libros Completos)"
                        } else {
                            "Free Public-Access Kids Faith Books (${books.size} Full Books)"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Text(
                    text = if (isEs) {
                        "Libros infantiles completos de dominio público y acceso gratuito (El Progreso del Peregrino, Florecillas de San Francisco, Biblia Infantil, Salmos al Dormir y más) con capítulos largos, ilustraciones clásicas y lectura en voz alta 100% sin conexión."
                    } else {
                        "Complete multi-chapter public-domain children's faith books (The Pilgrim's Progress, Little Flowers of St. Francis, Child's Story Bible, Bedtime Psalms & more) with classical illustrations and Read-Aloud narration 100% offline."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        books.forEach { book ->
            val coverUri = remember(book.id) {
                OfflineBundledArtResolver.kidsStoryAssetUri(context, book.artKey)
            }
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { activeBook = book }
                    .testTag("kids_book_card_${book.id}")
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = coverUri,
                        fallbackDrawableRes = book.fallbackDrawableRes,
                        contentDescription = book.displayTitle(isEs),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(92.dp)
                            .height(124.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = if (isEs) "${book.chapters.size} Capítulos" else "${book.chapters.size} Chapters",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = book.ageRange,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = book.displayTitle(isEs),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = book.displayAuthor(isEs),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = book.displaySummary(isEs),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                        FilledTonalButton(
                            onClick = { activeBook = book },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("open_kids_book_${book.id}")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Leer Libro Completo Offline" else "Read Full Book Offline")
                        }
                    }
                }
            }
        }
    }

    val opened = activeBook
    if (opened != null) {
        KidsFaithBookReaderDialog(
            book = opened,
            isEs = isEs,
            speakingId = speakingId,
            onDismiss = { activeBook = null },
            onSpeak = onSpeak,
            onAskCompanion = { prompt ->
                activeBook = null
                onAskCompanion(prompt)
            }
        )
    }
}

@Composable
private fun KidsFaithBookReaderDialog(
    book: OfflineKidsFaithBook,
    isEs: Boolean,
    speakingId: String?,
    onDismiss: () -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit
) {
    val context = LocalContext.current
    var chapterIndex by remember(book.id) { mutableIntStateOf(0) }
    var textSizeSp by remember(book.id) { mutableIntStateOf(17) }

    val chapter = book.chapters[chapterIndex]
    val chapterTitle = if (isEs) chapter.titleEs else chapter.titleEn
    val chapterBody = if (isEs) chapter.bodyEs else chapter.bodyEn
    val audioId = "kids_book_${book.id}_ch_${chapter.number}"
    val isSpeaking = speakingId == audioId
    val coverUri = remember(book.id) {
        OfflineBundledArtResolver.kidsStoryAssetUri(context, book.artKey)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxSize()
                .testTag("kids_book_reader_dialog")
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Reader Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar libro" else "Close book"
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = book.displayTitle(isEs),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isEs) {
                                "Capítulo ${chapterIndex + 1} de ${book.chapters.size} • 100% Sin Conexión"
                            } else {
                                "Chapter ${chapterIndex + 1} of ${book.chapters.size} • 100% Offline"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    OutlinedButton(
                        onClick = { textSizeSp = (textSizeSp - 2).coerceAtLeast(14) },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                    ) { Text("A-") }
                    Spacer(Modifier.width(4.dp))
                    OutlinedButton(
                        onClick = { textSizeSp = (textSizeSp + 2).coerceAtMost(24) },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                    ) { Text("A+") }
                }

                // Chapter Selector Strip
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(book.chapters) { idx, chItem ->
                        FilterChip(
                            selected = idx == chapterIndex,
                            onClick = { chapterIndex = idx },
                            label = {
                                Text(if (isEs) "Cap. ${chItem.number}" else "Ch. ${chItem.number}")
                            }
                        )
                    }
                }

                // Scrollable Illustrated Chapter Body
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 18.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = coverUri,
                        fallbackDrawableRes = book.fallbackDrawableRes,
                        contentDescription = book.displayTitle(isEs),
                        contentScale = ContentScale.Fit,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = book.displayTitle(isEs),
                        fullscreenSubtitle = chapterTitle,
                        showFullscreenBadge = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .background(androidx.compose.ui.graphics.Color(0xFF14110E))
                            .clip(RoundedCornerShape(20.dp))
                    )

                    Text(
                        text = if (isEs) "Capítulo ${chapter.number}: $chapterTitle" else "Chapter ${chapter.number}: $chapterTitle",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                val speech = "$chapterTitle. $chapterBody"
                                onSpeak(audioId, speech, OfflineKidsGardenData.juanDiegoVoice)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("kids_book_listen_button")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Capítulo" else "Read Aloud"))
                        }
                        OutlinedButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "Acabamos de leer '${book.titleEs}' ($chapterTitle). ¿San Juan Diego puede contarnos más sobre esta enseñanza para niños?"
                                } else {
                                    "We just read '${book.titleEn}' ($chapterTitle). Can Saint Juan Diego share a warm reflection on this chapter for kids?"
                                }
                                onAskCompanion(prompt)
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Preguntar" else "Ask Guide")
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = chapterBody,
                            fontSize = textSizeSp.sp,
                            lineHeight = (textSizeSp + 10).sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(18.dp)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { if (chapterIndex > 0) chapterIndex -= 1 },
                            enabled = chapterIndex > 0,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Anterior" else "Previous")
                        }
                        Button(
                            onClick = {
                                if (chapterIndex < book.chapters.lastIndex) {
                                    chapterIndex += 1
                                } else {
                                    onDismiss()
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                if (chapterIndex < book.chapters.lastIndex) {
                                    if (isEs) "Siguiente Capítulo" else "Next Chapter"
                                } else {
                                    if (isEs) "Terminar Libro" else "Finish Book"
                                }
                            )
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    }
}

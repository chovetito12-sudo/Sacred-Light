package com.example.ui.components

import android.content.Intent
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.BookmarkType
import com.example.data.model.CompanionMode
import com.example.data.offline.OfflineSacredLiteratureData
import com.example.data.offline.SacredClassicBook
import com.example.data.offline.SacredLiteratureCategory
import com.example.data.offline.UniqueSacredArtworkResolver
import com.example.media.VoiceProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SacredLiteratureLibrarySection(
    isEs: Boolean,
    savedKeys: Set<String>,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedCategory by remember { mutableStateOf(SacredLiteratureCategory.ALL) }
    var searchQuery by remember { mutableStateOf("") }
    var activeBook by remember { mutableStateOf<SacredClassicBook?>(null) }

    val filteredBooks = remember(selectedCategory, searchQuery) {
        val q = searchQuery.trim()
        OfflineSacredLiteratureData.books.filter { book ->
            val catOk = selectedCategory == SacredLiteratureCategory.ALL || book.category == selectedCategory
            val qOk = q.isEmpty() ||
                book.titleEn.contains(q, ignoreCase = true) ||
                book.titleEs.contains(q, ignoreCase = true) ||
                book.authorEn.contains(q, ignoreCase = true) ||
                book.authorEs.contains(q, ignoreCase = true) ||
                book.summaryEn.contains(q, ignoreCase = true) ||
                book.summaryEs.contains(q, ignoreCase = true)
            catOk && qOk
        }
    }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_sacred_library_banner)
    } else null

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AsyncImage(
                    model = R.drawable.img_sacred_library_banner,
                    contentDescription = if (isEs) "Biblioteca monástica de escritos sagrados" else "Classic monastery library of sacred Christian writings",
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
                    Text(
                        text = if (isEs) {
                            "Biblioteca de Santos y Clásicos Cristianos (${OfflineSacredLiteratureData.books.size} Obras Offline)"
                        } else {
                            "Saints & Christian Classics Library (${OfflineSacredLiteratureData.books.size} Offline Books)"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) {
                            "Lee capítulos completos sin conexión de San Agustín, Santo Tomás, Santa Teresa, San Francisco, Santa Teresita, Chesterton, Nican Mopohua, 1 Enoc y más—o abre gratis los archivos TXT, PDF y EPUB de dominio público."
                        } else {
                            "Read rich offline selections from St. Augustine, St. Thomas Aquinas, St. Teresa of Ávila, St. Francis, St. Thérèse, Chesterton, Nican Mopohua, 1 Enoch, Book of Mormon & more—plus free public-domain TXT, PDF & EPUB ebooks."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar autor, santo o libro (Agustín, Teresa, Francisco...)"
                    else "Search author, saint, or book (Augustine, Teresa, Francis...)"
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
                .testTag("sacred_library_search")
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(SacredLiteratureCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("sacred_library_cat_${cat.name.lowercase()}")
                )
            }
        }

        filteredBooks.forEach { book ->
            val isSaved = "${BookmarkType.DEVOTIONAL.name}:${book.id}" in savedKeys
            val title = if (isEs) book.titleEs else book.titleEn
            val author = if (isEs) book.authorEs else book.authorEn
            val summary = if (isEs) book.summaryEs else book.summaryEn

            Card(
                onClick = { activeBook = book },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sacred_book_card_${book.id}")
            ) {
                val bookThumbRes = when (book.category) {
                    SacredLiteratureCategory.SAINTS_MYSTICS -> R.drawable.img_saint_therese_roses
                    SacredLiteratureCategory.CHURCH_FATHERS -> R.drawable.img_sacred_library_banner
                    SacredLiteratureCategory.DEVOTIONAL_CLASSICS -> R.drawable.img_classical_good_shepherd_1798037955611
                    SacredLiteratureCategory.MARIAN_GUADALUPE -> R.drawable.img_classical_guadalupe_roses_1798052163654
                    SacredLiteratureCategory.ANCIENT_TRADITIONS -> R.drawable.img_ancient_bibles_codex
                    SacredLiteratureCategory.ALL -> R.drawable.img_sacred_library_banner
                }
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        val coverThumb = remember(book.id, book.freeEbookUrl) {
                            UniqueSacredArtworkResolver.bookCoverThumbnailUrl(
                                bookUrl = book.freeEbookUrl,
                                context = context,
                                fallbackId = book.id
                            )
                        }
                        BundledOfflineAssetImage(
                            imageUriOrPath = coverThumb,
                            fallbackDrawableRes = bookThumbRes,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = title,
                            fullscreenSubtitle = "$author • ${book.year}",
                            modifier = Modifier
                                .size(72.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$author • ${book.year}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = {
                                onToggleBookmark(book.id, BookmarkType.DEVOTIONAL, title, author)
                            },
                            modifier = Modifier.testTag("sacred_book_bookmark_${book.id}")
                        ) {
                            Icon(
                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = if (isEs) "Guardar libro" else "Bookmark book",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Text(
                        text = summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { activeBook = book },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("sacred_book_read_${book.id}")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Leer Offline" else "Read Offline")
                        }
                        OutlinedButton(
                            onClick = { openSafeExternalUrl(context, book.freeEbookUrl) },
                            modifier = Modifier.testTag("sacred_book_ebook_${book.id}")
                        ) {
                            Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("TXT/PDF/EPUB")
                        }
                    }
                }
            }
        }
    }

    activeBook?.let { book ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val title = if (isEs) book.titleEs else book.titleEn
        val author = if (isEs) book.authorEs else book.authorEn
        val chapters = if (isEs) book.offlineChaptersEs else book.offlineChaptersEn
        val audioId = "book_read_${book.id}"
        val isSpeaking = speakingId == audioId

        ModalBottomSheet(
            onDismissRequest = { activeBook = null },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$author • ${book.year} • ${book.freeFormatsLabel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                HorizontalDivider()

                chapters.forEachIndexed { idx, excerpt ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isEs) "Lectura ${idx + 1} (Disponible sin conexión)" else "Reading ${idx + 1} (Available Offline)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = excerpt,
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            val fullText = "$title, by $author. " + chapters.joinToString(" ")
                            onSpeak(audioId, fullText, VoiceProfile.Narrator)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("sacred_book_modal_listen")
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
                            val shareText = "$title — $author (${book.year})\n\n${chapters.joinToString("\n\n")}\n\nFree full public-domain edition: ${book.freeEbookUrl}"
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, title)
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(sendIntent, title))
                        },
                        modifier = Modifier.testTag("sacred_book_modal_share")
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Exportar TXT" else "Export Text")
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { openSafeExternalUrl(context, book.freeEbookUrl) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("sacred_book_modal_open_ebook")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Abrir Ebook Completo (TXT/PDF/EPUB)" else "Open Full Free Ebook (TXT/PDF/EPUB)")
                    }
                }

                OutlinedButton(
                    onClick = {
                        activeBook = null
                        val q = if (isEs) {
                            "Reflexionemos juntos sobre '$title' de $author y cómo puedo aplicar su sabiduría en mi vida hoy."
                        } else {
                            "Let's reflect together on '$title' by $author and how its timeless wisdom can bless my life today."
                        }
                        onAskCharacterLive(CompanionMode.BOTH, q)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sacred_book_modal_ask_ai")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Conversar con Jesús y María sobre este libro" else "Discuss This Book With Jesus & Mary")
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

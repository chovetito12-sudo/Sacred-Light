package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DownloadForOffline
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TextDecrease
import androidx.compose.material.icons.rounded.TextIncrease
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.DownloadableAsset
import com.example.data.model.PublicDomainItem
import com.example.data.network.InAppEbookRepository
import com.example.data.network.LoadedEbookContent
import com.example.data.network.SavedInAppEbook
import com.example.media.VoiceProfile
import kotlinx.coroutines.launch

private enum class ReaderPaperTheme(
    val labelEn: String,
    val labelEs: String,
    val bg: Color,
    val ink: Color
) {
    PARCHMENT("Parchment", "Pergamino", Color(0xFFF7F1E3), Color(0xFF231B12)),
    DAYLIGHT("Daylight", "Día", Color(0xFFFFFFFF), Color(0xFF191C22)),
    CANDLELIGHT("Night", "Noche", Color(0xFF151922), Color(0xFFEBE4D6))
}

/**
 * Dedicated full-screen in-app Ebook Reader supporting EPUB, TXT, HTML, and PDF files
 * from Gutenberg.org & Archive.org, with one-tap "Save in App (Offline)" storage,
 * adjustable font sizing (A-/A+), paper themes, pinch-to-zoom PDF pages, and TTS Read-Aloud!
 */
@Composable
fun InAppEbookViewerDialog(
    bookItem: PublicDomainItem?,
    savedBook: SavedInAppEbook?,
    preferredAsset: DownloadableAsset? = null,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onSavedLibraryChanged: (List<SavedInAppEbook>) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val bookId = savedBook?.id ?: bookItem?.id ?: return
    val bookTitle = savedBook?.title ?: bookItem?.title.orEmpty()
    val bookCreator = savedBook?.creator ?: bookItem?.creator.orEmpty()

    var isLoading by remember(bookId, preferredAsset) { mutableStateOf(true) }
    var loaded by remember(bookId, preferredAsset) { mutableStateOf<LoadedEbookContent?>(null) }
    var currentSaved by remember(bookId) {
        mutableStateOf(savedBook ?: InAppEbookRepository.loadSavedEbooks(context).firstOrNull { it.id == bookId })
    }
    var isSaving by remember { mutableStateOf(false) }
    var statusMsg by remember { mutableStateOf<String?>(null) }

    var chapterIndex by remember(bookId) { mutableIntStateOf(currentSaved?.lastChapterIndex ?: 0) }
    var fontSizeSp by remember { mutableFloatStateOf(18f) }
    var paperTheme by remember { mutableStateOf(ReaderPaperTheme.PARCHMENT) }

    var pdfBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var pdfZoom by remember { mutableFloatStateOf(1f) }

    LaunchedEffect(bookId, preferredAsset) {
        isLoading = true
        loaded = if (savedBook != null) {
            InAppEbookRepository.loadSavedBookForViewer(context, savedBook)
        } else if (bookItem != null) {
            InAppEbookRepository.loadBookForViewer(context, bookItem, preferredAsset)
        } else {
            LoadedEbookContent.Error("No book selected.")
        }
        isLoading = false
    }

    LaunchedEffect(loaded, chapterIndex) {
        val current = loaded
        if (current is LoadedEbookContent.PdfBook) {
            val safePage = chapterIndex.coerceIn(0, (current.pageCount - 1).coerceAtLeast(0))
            pdfBitmap = InAppEbookRepository.renderPdfPageBitmap(current.file, safePage)
            pdfZoom = 1f
        }
        if (currentSaved != null) {
            InAppEbookRepository.updateLastChapter(context, bookId, chapterIndex)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(
            color = paperTheme.bg,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .testTag("in_app_ebook_viewer_dialog")
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Reader Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("ebook_viewer_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar lector" else "Close reader",
                            tint = paperTheme.ink
                        )
                    }
                    Column(modifier = Modifier.weight(1f).padding(horizontal = 6.dp)) {
                        Text(
                            text = bookTitle,
                            style = MaterialTheme.typography.titleSmall.copy(fontFamily = FontFamily.Serif),
                            fontWeight = FontWeight.Bold,
                            color = paperTheme.ink,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = buildString {
                                append(bookCreator)
                                when (val c = loaded) {
                                    is LoadedEbookContent.TextBook -> append(" • ${c.format}")
                                    is LoadedEbookContent.PdfBook -> append(" • PDF (${c.pageCount}p)")
                                    else -> {}
                                }
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = paperTheme.ink.copy(alpha = 0.72f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Save in App / Saved Offline Toggle
                    if (currentSaved != null) {
                        IconButton(
                            onClick = {
                                val updated = InAppEbookRepository.deleteSavedEbook(context, bookId)
                                currentSaved = null
                                onSavedLibraryChanged(updated)
                                statusMsg = if (isEs) "Copia offline eliminada de la app." else "Removed offline copy from app."
                            },
                            modifier = Modifier.testTag("ebook_viewer_remove_saved_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = if (isEs) "Quitar copia guardada" else "Remove saved offline copy",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    } else if (bookItem != null) {
                        FilledTonalButton(
                            onClick = {
                                if (!isSaving) {
                                    scope.launch {
                                        isSaving = true
                                        val res = InAppEbookRepository.downloadAndStoreBookInApp(
                                            context = context,
                                            item = bookItem,
                                            preferredAsset = preferredAsset
                                        )
                                        res.onSuccess { rec ->
                                            currentSaved = rec
                                            onSavedLibraryChanged(InAppEbookRepository.loadSavedEbooks(context))
                                            statusMsg = if (isEs) {
                                                "¡Guardado en la app (${rec.format}, ${InAppEbookRepository.formatFileSize(rec.sizeBytes)})!"
                                            } else {
                                                "Saved inside app (${rec.format}, ${InAppEbookRepository.formatFileSize(rec.sizeBytes)})!"
                                            }
                                        }.onFailure { err ->
                                            statusMsg = err.localizedMessage
                                                ?: if (isEs) "No se pudo guardar sin conexión." else "Could not save offline right now."
                                        }
                                        isSaving = false
                                    }
                                }
                            },
                            enabled = !isSaving,
                            modifier = Modifier.testTag("ebook_viewer_save_in_app_button")
                        ) {
                            Icon(Icons.Rounded.DownloadForOffline, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                if (isSaving) (if (isEs) "Guardando..." else "Saving...")
                                else (if (isEs) "Guardar" else "Save in App")
                            )
                        }
                    }
                }

                // Controls Strip: Paper Theme + Font Size A-/A+ + Saved Badge
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ReaderPaperTheme.entries.forEach { t ->
                            FilterChip(
                                selected = paperTheme == t,
                                onClick = { paperTheme = t },
                                label = { Text(if (isEs) t.labelEs else t.labelEn, maxLines = 1) }
                            )
                        }
                    }
                    if (loaded is LoadedEbookContent.TextBook) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { fontSizeSp = (fontSizeSp - 2f).coerceAtLeast(13f) }) {
                                Icon(
                                    Icons.Rounded.TextDecrease,
                                    contentDescription = if (isEs) "Reducir letra" else "Smaller text",
                                    tint = paperTheme.ink
                                )
                            }
                            Text(
                                text = "${fontSizeSp.toInt()}",
                                style = MaterialTheme.typography.labelMedium,
                                color = paperTheme.ink
                            )
                            IconButton(onClick = { fontSizeSp = (fontSizeSp + 2f).coerceAtMost(32f) }) {
                                Icon(
                                    Icons.Rounded.TextIncrease,
                                    contentDescription = if (isEs) "Aumentar letra" else "Larger text",
                                    tint = paperTheme.ink
                                )
                            }
                        }
                    }
                }

                if (currentSaved != null || statusMsg != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (currentSaved != null) {
                            Icon(
                                Icons.Rounded.BookmarkAdded,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = statusMsg ?: if (isEs) {
                                "Guardado offline en la app (${currentSaved?.format} • ${InAppEbookRepository.formatFileSize(currentSaved?.sizeBytes ?: 0L)})"
                            } else {
                                "Stored offline in app (${currentSaved?.format} • ${InAppEbookRepository.formatFileSize(currentSaved?.sizeBytes ?: 0L)})"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = paperTheme.ink.copy(alpha = 0.8f)
                        )
                    }
                }

                HorizontalDivider(color = paperTheme.ink.copy(alpha = 0.14f))

                // Main Reader Content Area
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    if (isLoading) {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator()
                            Text(
                                text = if (isEs) "Abriendo libro en el visor..." else "Opening ebook in reader...",
                                color = paperTheme.ink
                            )
                        }
                    } else {
                        when (val content = loaded) {
                            is LoadedEbookContent.TextBook -> {
                                val safeIdx = chapterIndex.coerceIn(0, (content.chapters.size - 1).coerceAtLeast(0))
                                val chapter = content.chapters.getOrNull(safeIdx)
                                val scrollState = rememberScrollState()
                                LaunchedEffect(safeIdx) { scrollState.scrollTo(0) }

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(scrollState)
                                        .padding(horizontal = 20.dp, vertical = 18.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    if (chapter != null) {
                                        Text(
                                            text = chapter.title,
                                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = FontFamily.Serif),
                                            fontWeight = FontWeight.Bold,
                                            color = paperTheme.ink
                                        )
                                        Text(
                                            text = chapter.body,
                                            fontSize = fontSizeSp.sp,
                                            lineHeight = (fontSizeSp * 1.55f).sp,
                                            fontFamily = FontFamily.Serif,
                                            color = paperTheme.ink
                                        )
                                    }
                                    Spacer(Modifier.height(24.dp))
                                }
                            }

                            is LoadedEbookContent.PdfBook -> {
                                val transformState = rememberTransformableState { zoomChange, _, _ ->
                                    pdfZoom = (pdfZoom * zoomChange).coerceIn(1f, 3.5f)
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color(0xFF1F222A))
                                        .transformable(state = transformState),
                                    contentAlignment = Alignment.Center
                                ) {
                                    val bmp = pdfBitmap
                                    if (bmp != null) {
                                        Image(
                                            bitmap = bmp.asImageBitmap(),
                                            contentDescription = "$bookTitle page ${chapterIndex + 1}",
                                            contentScale = ContentScale.Fit,
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(8.dp)
                                                .graphicsLayer(scaleX = pdfZoom, scaleY = pdfZoom)
                                        )
                                    } else {
                                        CircularProgressIndicator()
                                    }
                                }
                            }

                            is LoadedEbookContent.Error -> {
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = content.message,
                                        color = paperTheme.ink,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            }

                            null -> {}
                        }
                    }
                }

                // Bottom Navigation & Audio Bar
                val totalSections = when (val c = loaded) {
                    is LoadedEbookContent.TextBook -> c.chapters.size
                    is LoadedEbookContent.PdfBook -> c.pageCount
                    else -> 1
                }.coerceAtLeast(1)
                val safeCurrent = chapterIndex.coerceIn(0, totalSections - 1)

                LinearProgressIndicator(
                    progress = { (safeCurrent + 1f) / totalSections.toFloat() },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(
                        onClick = { if (safeCurrent > 0) chapterIndex = safeCurrent - 1 },
                        enabled = safeCurrent > 0
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Ant." else "Prev")
                    }

                    val textContent = loaded as? LoadedEbookContent.TextBook
                    if (textContent != null) {
                        val audioId = "ebook_${bookId}_$safeCurrent"
                        val isSpeaking = speakingId == audioId
                        FilledTonalButton(
                            onClick = {
                                val text = textContent.chapters.getOrNull(safeCurrent)?.body.orEmpty().take(3600)
                                onSpeak(audioId, "$bookTitle. $text", VoiceProfile.Narrator)
                            },
                            modifier = Modifier.testTag("ebook_viewer_listen_button")
                        ) {
                            Icon(
                                if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text("${safeCurrent + 1}/$totalSections")
                        }
                    } else {
                        Text(
                            text = if (isEs) "Página ${safeCurrent + 1} / $totalSections" else "Page ${safeCurrent + 1} / $totalSections",
                            style = MaterialTheme.typography.labelLarge,
                            color = paperTheme.ink
                        )
                    }

                    Button(
                        onClick = { if (safeCurrent < totalSections - 1) chapterIndex = safeCurrent + 1 },
                        enabled = safeCurrent < totalSections - 1
                    ) {
                        Text(if (isEs) "Sig." else "Next")
                        Spacer(Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

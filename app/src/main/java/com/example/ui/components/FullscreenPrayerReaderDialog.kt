package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TextDecrease
import androidx.compose.material.icons.rounded.TextIncrease
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

/**
 * Full-screen comfortable prayer, rosary, chaplet, novena & consecration reader with
 * adjustable large font controls (A- / A+ from 16sp to 34sp), tap-to-zoom artwork,
 * and integrated audio narration.
 */
@Composable
fun FullscreenPrayerReaderDialog(
    title: String,
    subtitle: String,
    bodyText: String,
    artworkUri: String?,
    @DrawableRes fallbackArtworkRes: Int,
    isEs: Boolean,
    isSpeaking: Boolean,
    onToggleSpeak: () -> Unit,
    onDismiss: () -> Unit,
    extraNote: String? = null,
    originalLanguageContent: (@Composable () -> Unit)? = null
) {
    var fontSizeSp by remember { mutableFloatStateOf(22f) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .testTag("fullscreen_prayer_reader_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Top bar: Close + Font Size A- / A+ + Listen
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        FilledTonalButton(
                            onClick = { fontSizeSp = (fontSizeSp - 2f).coerceAtLeast(16f) },
                            modifier = Modifier.testTag("prayer_reader_font_decrease")
                        ) {
                            Icon(Icons.Rounded.TextDecrease, contentDescription = if (isEs) "Reducir letra" else "Decrease font size", modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("A-")
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "${fontSizeSp.toInt()}sp",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                            )
                        }
                        FilledTonalButton(
                            onClick = { fontSizeSp = (fontSizeSp + 2f).coerceAtMost(34f) },
                            modifier = Modifier.testTag("prayer_reader_font_increase")
                        ) {
                            Icon(Icons.Rounded.TextIncrease, contentDescription = if (isEs) "Agrandar letra" else "Increase font size", modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("A+")
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("prayer_reader_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar lector" else "Close reader"
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = artworkUri,
                        fallbackDrawableRes = fallbackArtworkRes,
                        contentDescription = title,
                        contentScale = ContentScale.Crop,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = title,
                        fullscreenSubtitle = subtitle,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(20.dp))
                    )

                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    if (subtitle.isNotBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Text(
                        text = bodyText,
                        fontSize = fontSizeSp.sp,
                        lineHeight = (fontSizeSp * 1.48f).sp,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    originalLanguageContent?.invoke()

                    if (!extraNote.isNullOrBlank()) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = extraNote,
                                fontSize = (fontSizeSp - 2f).coerceAtLeast(15f).sp,
                                lineHeight = ((fontSizeSp - 2f).coerceAtLeast(15f) * 1.4f).sp,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                }

                Button(
                    onClick = onToggleSpeak,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("prayer_reader_listen_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (isSpeaking) {
                            if (isEs) "Detener Lectura" else "Stop Listening"
                        } else {
                            if (isEs) "Escuchar Oración en Voz Alta" else "Listen to Prayer Aloud"
                        }
                    )
                }
            }
        }
    }
}

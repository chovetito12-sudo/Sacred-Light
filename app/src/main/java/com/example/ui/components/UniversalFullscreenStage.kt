package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

/**
 * Universal Fullscreen Stage Dialog used across all Sacred Light media, music, tabs,
 * lyrics, cinema, lightbox, art studio, and arcade experiences.
 *
 * - Adapts seamlessly to Portrait and Landscape rotation via BoxWithConstraints.
 * - Preserves safe-area WindowInsets (camera cutouts, navigation bars, foldables).
 * - Uses a compact floating top bar on short landscape viewports (< 480.dp height)
 *   so interactive canvases, videos, tabs, and lyrics get maximum screen area.
 */
@Composable
fun UniversalFullscreenStageDialog(
    title: String,
    subtitle: String? = null,
    isEs: Boolean,
    onDismiss: () -> Unit,
    darkBackdrop: Boolean = false,
    testTagPrefix: String = "universal_fullscreen",
    topActions: @Composable () -> Unit = {},
    content: @Composable BoxScope.(isLandscape: Boolean, isShortViewport: Boolean) -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        BackHandler(onBack = onDismiss)
        val bgColor = if (darkBackdrop) Color(0xFF0A0E17) else MaterialTheme.colorScheme.background
        val fgColor = if (darkBackdrop) Color(0xFFFDF8EC) else MaterialTheme.colorScheme.onBackground

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .testTag("${testTagPrefix}_dialog"),
            color = bgColor,
            contentColor = fgColor
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                val isLandscape = maxWidth > maxHeight
                val isShortViewport = maxHeight < 480.dp

                Column(modifier = Modifier.fillMaxSize()) {
                    // Compact responsive header bar (shrinks gracefully in landscape)
                    Surface(
                        color = if (darkBackdrop) Color(0xFF131B2E) else MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = fgColor,
                        tonalElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = if (isShortViewport) 8.dp else 12.dp,
                                    vertical = if (isShortViewport) 2.dp else 6.dp
                                ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            IconButton(
                                onClick = onDismiss,
                                modifier = Modifier.testTag("${testTagPrefix}_exit_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.FullscreenExit,
                                    contentDescription = if (isEs) "Salir de pantalla completa" else "Exit Fullscreen"
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = title,
                                    style = if (isShortViewport) {
                                        MaterialTheme.typography.titleSmall
                                    } else {
                                        MaterialTheme.typography.titleMedium
                                    },
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (!subtitle.isNullOrBlank() && !isShortViewport) {
                                    Text(
                                        text = subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = fgColor.copy(alpha = 0.78f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            topActions()
                            IconButton(
                                onClick = onDismiss,
                                modifier = Modifier.testTag("${testTagPrefix}_close_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = if (isEs) "Cerrar" else "Close"
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        content(isLandscape, isShortViewport)
                    }
                }
            }
        }
    }
}

/**
 * Accessible 48dp touch-target Fullscreen toggle button for all media, music, tabs,
 * cinema, lightbox, art, and game headers.
 */
@Composable
fun UniversalFullscreenToggleButton(
    isFullscreen: Boolean,
    isEs: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "fullscreen_toggle_btn"
) {
    FilledTonalIconButton(
        onClick = onToggle,
        modifier = modifier.testTag(testTag)
    ) {
        Icon(
            imageVector = if (isFullscreen) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
            contentDescription = if (isFullscreen) {
                if (isEs) "Salir de pantalla completa" else "Exit Fullscreen"
            } else {
                if (isEs) "Pantalla completa" else "Fullscreen"
            }
        )
    }
}

/**
 * Adaptive two-pane layout that switches cleanly between side-by-side Row in
 * Landscape / Tablet (>= 640.dp width) and vertical Column in Portrait.
 */
@Composable
fun AdaptiveTwoPaneContainer(
    modifier: Modifier = Modifier,
    landscapeBreakpoint: Dp = 640.dp,
    primaryWeight: Float = 0.56f,
    secondaryWeight: Float = 0.44f,
    spacing: Dp = 12.dp,
    primaryPane: @Composable () -> Unit,
    secondaryPane: @Composable () -> Unit
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        if (maxWidth >= landscapeBreakpoint) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing),
                verticalAlignment = Alignment.Top
            ) {
                Box(modifier = Modifier.weight(primaryWeight)) { primaryPane() }
                Box(modifier = Modifier.weight(secondaryWeight)) { secondaryPane() }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(spacing)
            ) {
                primaryPane()
                secondaryPane()
            }
        }
    }
}

/**
 * Compact Fullscreen badge chip that fits cleanly in card toolbars while maintaining a
 * full 48dp accessible touch target via Surface/Row sizing.
 */
@Composable
fun FullscreenActionChip(
    isEs: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    labelEn: String = "Fullscreen",
    labelEs: String = "Pantalla Completa",
    testTag: String = "fullscreen_action_chip"
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Fullscreen,
                contentDescription = if (isEs) labelEs else labelEn,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = if (isEs) labelEs else labelEn,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
    }
}

package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ClosedCaption
import androidx.compose.material.icons.rounded.OpenInFull
import androidx.compose.material.icons.rounded.SignLanguage
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SwitchAccount
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.data.model.AppLanguage
import com.example.data.model.SignConcept
import com.example.data.model.SignLanguageAvatarCatalog
import com.example.data.model.SignLanguageAvatarOption
import com.example.media.LiveSubtitleState
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldGlow
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.MarianIndigo
import com.example.ui.theme.MarianSkySoft
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun LiveSubtitlesAndSignOverlay(
    subtitleState: LiveSubtitleState?,
    subtitlesEnabled: Boolean,
    signLanguageEnabled: Boolean,
    language: AppLanguage,
    onStopAudio: () -> Unit,
    selectedAvatarId: String = SignLanguageAvatarCatalog.DEFAULT_SIGNER_ID,
    onSelectSignAvatar: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val visible = subtitleState != null && (subtitlesEnabled || signLanguageEnabled)
    var expandedAvatarDialog by remember { mutableStateOf(false) }
    val activeSigner = remember(selectedAvatarId) {
        SignLanguageAvatarCatalog.findById(selectedAvatarId)
    }

    if (expandedAvatarDialog && subtitleState != null && signLanguageEnabled) {
        val isEs = language == AppLanguage.SPANISH
        val glossLabel = if (isEs) subtitleState.signConcept.glossEs else subtitleState.signConcept.glossEn
        val cueLabel = if (isEs) subtitleState.signConcept.cueEs else subtitleState.signConcept.cueEn
        var focusHandsZoom by remember { mutableStateOf(false) }
        var showAvatarSwitcher by remember { mutableStateOf(true) }

        Dialog(
            onDismissRequest = { expandedAvatarDialog = false },
            properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = MarianIndigo),
                border = BorderStroke(1.5.dp, CandleGoldGlow.copy(alpha = 0.72f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("expanded_sign_avatar_dialog")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) "Intérprete HD de Señas (LSM / ASL)" else "HD Sign Language Companion (ASL / LSM)",
                                style = MaterialTheme.typography.titleMedium,
                                color = CandleGoldLight,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$glossLabel • ${if (isEs) activeSigner.nameEs else activeSigner.nameEn} • 0.8× Sync",
                                style = MaterialTheme.typography.labelLarge,
                                color = MarianSkySoft,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(onClick = { expandedAvatarDialog = false }) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = if (isEs) "Cerrar vista ampliada" else "Close expanded view",
                                tint = CandleGoldGlow
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        androidx.compose.material3.FilterChip(
                            selected = !focusHandsZoom,
                            onClick = { focusHandsZoom = false },
                            label = { Text(if (isEs) "Cuerpo y Manos" else "Full Companion") },
                            modifier = Modifier.weight(1f)
                        )
                        androidx.compose.material3.FilterChip(
                            selected = focusHandsZoom,
                            onClick = { focusHandsZoom = true },
                            label = { Text(if (isEs) "Zoom a Manos" else "Hands Close-Up") },
                            modifier = Modifier.weight(1f)
                        )
                        androidx.compose.material3.FilterChip(
                            selected = showAvatarSwitcher,
                            onClick = { showAvatarSwitcher = !showAvatarSwitcher },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.SwitchAccount,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text(if (isEs) "Avatares" else "Avatars") },
                            modifier = Modifier.testTag("sign_dialog_toggle_avatars")
                        )
                    }

                    Surface(
                        color = Color(0xFF0E1D33),
                        shape = RoundedCornerShape(22.dp),
                        border = BorderStroke(1.2.dp, CandleGoldGlow.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(290.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            SignLanguageCompanionCanvas(
                                concept = subtitleState.signConcept,
                                spokenWord = subtitleState.spokenWord,
                                signer = activeSigner,
                                handsFocusZoom = focusHandsZoom,
                                modifier = Modifier.fillMaxSize()
                            )
                            if (subtitleState.spokenWord.isNotBlank()) {
                                Surface(
                                    color = Color(0xD90E1D33),
                                    shape = RoundedCornerShape(50),
                                    border = BorderStroke(1.dp, CandleGoldGlow.copy(alpha = 0.7f)),
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = if (subtitleState.fingerspellLetter != null) {
                                            "${if (isEs) "DELETREO" else "SPELL"} '${subtitleState.fingerspellLetter}' • ${subtitleState.spokenWord.uppercase()}"
                                        } else {
                                            "${if (isEs) "PALABRA" else "SIGNING"}: ${subtitleState.spokenWord.uppercase()}"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = CandleGoldLight,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (showAvatarSwitcher) {
                        SignLanguageAvatarPickerStrip(
                            selectedAvatarId = selectedAvatarId,
                            isEs = isEs,
                            onSelect = onSelectSignAvatar,
                            darkSurface = true
                        )
                    }

                    Surface(
                        color = Color(0xFF172D4F),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = cueLabel,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CandleGoldLight,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = subtitleState.snippetText,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFE7EEF7),
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }

    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { it / 2 }) + fadeOut(),
        modifier = modifier
    ) {
        val state = subtitleState ?: return@AnimatedVisibility
        val isEs = language == AppLanguage.SPANISH
        val glossLabel = if (isEs) state.signConcept.glossEs else state.signConcept.glossEn
        val cueLabel = if (isEs) state.signConcept.cueEs else state.signConcept.cueEn
        val signSystemTag = if (isEs) "LSM / ASL" else "ASL / LSM"

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.inverseSurface.copy(alpha = 0.97f)
            ),
            border = BorderStroke(1.2.dp, CandleGoldGlow.copy(alpha = 0.55f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .widthIn(max = 660.dp)
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp)
                .testTag("live_accessibility_overlay")
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (signLanguageEnabled) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.testTag("sign_language_avatar_panel")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 142.dp, height = 152.dp)
                                .clickable { expandedAvatarDialog = true }
                                .testTag("sign_avatar_expand_trigger")
                        ) {
                            Surface(
                                color = Color(0xFF0E1D33),
                                shape = RoundedCornerShape(18.dp),
                                border = BorderStroke(1.4.dp, CandleGoldGlow.copy(alpha = 0.7f)),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                SignLanguageCompanionCanvas(
                                    concept = state.signConcept,
                                    spokenWord = state.spokenWord,
                                    signer = activeSigner,
                                    handsFocusZoom = false,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            if (state.fingerspellLetter != null) {
                                Surface(
                                    color = CandleGold.copy(alpha = 0.92f),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(5.dp)
                                ) {
                                    Text(
                                        text = state.fingerspellLetter.toString(),
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MarianIndigo,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                                    )
                                }
                            }
                            Surface(
                                color = Color(0xCC0E1D33),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.OpenInFull,
                                    contentDescription = if (isEs) "Ampliar avatar de señas" else "Expand signing avatar",
                                    tint = CandleGoldGlow,
                                    modifier = Modifier
                                        .padding(4.dp)
                                        .size(14.dp)
                                )
                            }
                        }
                        Surface(
                            color = CandleGold.copy(alpha = 0.32f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SignLanguage,
                                    contentDescription = null,
                                    tint = CandleGoldGlow,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = if (state.fingerspellLetter != null && state.spokenWord.isNotBlank()) {
                                        "${state.fingerspellLetter} • ${state.spokenWord.take(10).uppercase()}"
                                    } else {
                                        glossLabel
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = CandleGoldLight,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (subtitlesEnabled) Icons.Rounded.ClosedCaption else Icons.Rounded.SignLanguage,
                            contentDescription = null,
                            tint = CandleGoldGlow,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${state.speakerName} • ${state.voiceTag}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CandleGoldGlow,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    if (subtitlesEnabled) {
                        val safeStart = state.highlightStart.coerceIn(0, state.snippetText.length)
                        val safeEnd = state.highlightEnd.coerceIn(safeStart, state.snippetText.length)
                        val annotated = buildAnnotatedString {
                            if (safeStart > 0) {
                                append(state.snippetText.substring(0, safeStart))
                            }
                            if (safeEnd > safeStart) {
                                withStyle(
                                    SpanStyle(
                                        color = MarianIndigo,
                                        background = CandleGoldGlow,
                                        fontWeight = FontWeight.Bold
                                    )
                                ) {
                                    append(state.snippetText.substring(safeStart, safeEnd))
                                }
                            }
                            if (safeEnd < state.snippetText.length) {
                                append(state.snippetText.substring(safeEnd))
                            }
                        }
                        Text(
                            text = annotated,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.inverseOnSurface,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.testTag("live_subtitle_text")
                        )
                    }

                    if (signLanguageEnabled) {
                        Text(
                            text = "$signSystemTag (0.8×): $cueLabel",
                            style = MaterialTheme.typography.labelSmall,
                            color = MarianSkySoft.copy(alpha = 0.95f),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isEs) {
                                "Intérprete: ${activeSigner.nameEs} • Toca para cambiar avatar"
                            } else {
                                "Signer: ${activeSigner.nameEn} • Tap avatar to switch or zoom"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = CandleGoldLight.copy(alpha = 0.9f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                IconButton(
                    onClick = onStopAudio,
                    modifier = Modifier.testTag("overlay_stop_audio_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Stop,
                        contentDescription = if (isEs) "Detener audio" else "Stop audio",
                        tint = CandleGoldGlow
                    )
                }
            }
        }
    }
}

private enum class ArticulatedHandShape(
    val thumbExt: Float,
    val indexExt: Float,
    val middleExt: Float,
    val ringExt: Float,
    val pinkyExt: Float,
    val spread: Float
) {
    OPEN_SPREAD(1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f),
    FLAT_TOGETHER(0.88f, 1.0f, 1.0f, 1.0f, 0.96f, 0.20f),
    ILY_LOVE(1.0f, 1.0f, 0.12f, 0.12f, 1.0f, 1.0f),
    F_CIRCLE(0.58f, 0.50f, 1.0f, 1.0f, 0.96f, 0.92f),
    MIDDLE_TOUCH(0.28f, 0.16f, 1.0f, 0.16f, 0.16f, 0.25f),
    CUPPED_LISTEN(0.88f, 0.86f, 0.90f, 0.86f, 0.80f, 0.35f),
    GENTLE_CRADLE(0.94f, 0.90f, 0.94f, 0.90f, 0.86f, 0.72f),
    INDEX_POINT(0.32f, 1.0f, 0.14f, 0.14f, 0.14f, 0.28f),
    FIST_STRONG(0.36f, 0.15f, 0.15f, 0.15f, 0.15f, 0.20f),
    WATER_THREE_W(0.26f, 1.0f, 1.0f, 1.0f, 0.16f, 0.82f),
    TWO_PEACE_V(0.30f, 1.0f, 1.0f, 0.15f, 0.15f, 0.78f),
    PINKY_PROMISE(0.32f, 0.15f, 0.15f, 0.15f, 1.0f, 0.55f)
}

private data class SignPoseSpec(
    val lx: Float,
    val ly: Float,
    val rx: Float,
    val ry: Float,
    val leftAngle: Float,
    val rightAngle: Float,
    val leftShape: ArticulatedHandShape,
    val rightShape: ArticulatedHandShape,
    val motionArrowFrom: Offset? = null,
    val motionArrowTo: Offset? = null
)

@Composable
fun SignLanguageAvatarPickerStrip(
    selectedAvatarId: String,
    isEs: Boolean,
    onSelect: (String) -> Unit,
    darkSurface: Boolean = false,
    modifier: Modifier = Modifier
) {
    val options = remember { SignLanguageAvatarCatalog.allSignLanguageAvatars }
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = if (isEs) {
                "Elegir Avatar Intérprete (${options.size} Avatares y Guías)"
            } else {
                "Choose Sign Language Avatar (${options.size} Avatars & Liaisons)"
            },
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = if (darkSurface) CandleGoldLight else MaterialTheme.colorScheme.primary
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sign_language_avatar_picker_row")
        ) {
            items(options, key = { it.id }) { option ->
                val isSelected = option.id == selectedAvatarId ||
                    (selectedAvatarId.isBlank() && option.id == SignLanguageAvatarCatalog.DEFAULT_SIGNER_ID)
                val borderColor = if (isSelected) {
                    CandleGoldGlow
                } else if (darkSurface) {
                    Color.White.copy(alpha = 0.25f)
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                }
                Surface(
                    onClick = { onSelect(option.id) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSelected) {
                        if (darkSurface) CandleGold.copy(alpha = 0.28f) else MaterialTheme.colorScheme.primaryContainer
                    } else {
                        if (darkSurface) Color(0xFF172D4F) else MaterialTheme.colorScheme.surfaceContainerLow
                    },
                    border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
                    modifier = Modifier
                        .width(84.dp)
                        .testTag("sign_avatar_option_${option.id}")
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp)
                    ) {
                        if (option.portraitRes != null) {
                            Image(
                                painter = painterResource(id = option.portraitRes),
                                contentDescription = if (isEs) option.nameEs else option.nameEn,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, Color(option.haloColorHex), CircleShape)
                            )
                        } else {
                            Surface(
                                color = Color(0xFF10223C),
                                shape = CircleShape,
                                border = BorderStroke(1.5.dp, CandleGoldGlow),
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.SignLanguage,
                                        contentDescription = if (isEs) option.nameEs else option.nameEn,
                                        tint = CandleGoldLight,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                        }
                        Text(
                            text = if (isEs) option.nameEs else option.nameEn,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (darkSurface) Color(0xFFF4F7FB) else MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            textAlign = TextAlign.Center,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isEs) option.voiceStyleLabelEs else option.voiceStyleLabelEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (darkSurface) CandleGoldLight.copy(alpha = 0.85f) else MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            textAlign = TextAlign.Center,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

/**
 * Lag-free 60fps ASL / LSM Sign Language Companion Avatar with word-locked stroke sync,
 * smooth pose interpolation, large high-contrast 2-segment articulated hands,
 * switchable in-app Companion Avatars & Section Liaisons, and Hands Close-Up mode.
 */
@Composable
fun SignLanguageCompanionCanvas(
    concept: SignConcept,
    spokenWord: String = "",
    signer: SignLanguageAvatarOption = SignLanguageAvatarCatalog.defaultSigner,
    handsFocusZoom: Boolean = false,
    modifier: Modifier = Modifier
) {
    // Word-synchronized 0.8x natural ASL/LSM cadence gesture stroke:
    // calmer, clearer 0.8x speed (525ms stroke + 450ms settle) locked to every spoken word!
    val wordStroke = remember { Animatable(0f) }
    LaunchedEffect(concept, spokenWord) {
        wordStroke.snapTo(0.05f)
        wordStroke.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 525, easing = FastOutSlowInEasing)
        )
        wordStroke.animateTo(
            targetValue = 0.25f,
            animationSpec = tween(durationMillis = 450, easing = FastOutSlowInEasing)
        )
    }

    val infinite = rememberInfiniteTransition(label = "sign_hd_motion")
    val gentleWave by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1560, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sign_wave"
    )
    val wave = (wordStroke.value * 0.72f + gentleWave * 0.28f).coerceIn(0f, 1f)
    val orbitAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2.0).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2750, easing = androidx.compose.animation.core.LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sign_orbit"
    )
    val blinkCycle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600),
            repeatMode = RepeatMode.Restart
        ),
        label = "blink_cycle"
    )
    val eyeOpenFactor = if (blinkCycle > 0.94f) 0.15f else 1.0f

    // Phoneme-driven lip-sync viseme parameters derived from the active spoken word + live speech pulse
    val isSpeakingActive = spokenWord.isNotBlank()
    val phonemePair = remember(spokenWord, wave) {
        if (spokenWord.isBlank()) {
            0.12f to 0.55f // gentle resting closed smile
        } else {
            val clean = spokenWord.lowercase()
            val vowelOpen = when {
                'a' in clean || 'á' in clean -> 0.92f
                'o' in clean || 'ó' in clean -> 0.80f
                'e' in clean || 'é' in clean -> 0.62f
                'u' in clean || 'ú' in clean -> 0.58f
                'i' in clean || 'í' in clean -> 0.44f
                else -> 0.35f
            }
            val mouthRound = when {
                'o' in clean || 'u' in clean || 'w' in clean -> 0.38f
                'e' in clean || 'i' in clean -> 0.88f
                else -> 0.66f
            }
            val dynamicOpen = (vowelOpen * (0.45f + 0.55f * wordStroke.value)).coerceIn(0.14f, 0.96f)
            dynamicOpen to mouthRound
        }
    }
    val lipOpen = phonemePair.first
    val lipWidthFactor = phonemePair.second

    // Concept-aware facial expression & natural upper-body posture sway
    val browLift = when (concept) {
        SignConcept.JOY, SignConcept.LIGHT, SignConcept.WELCOME, SignConcept.THANK_YOU -> 0.16f + wave * 0.06f
        SignConcept.COMFORT, SignConcept.FORGIVE, SignConcept.HEAL -> -0.04f
        else -> 0.05f + gentleWave * 0.04f
    }
    val postureLeanX = when (concept) {
        SignConcept.LOVE, SignConcept.FORGIVE, SignConcept.KINDNESS -> (gentleWave - 0.5f) * 0.032f
        SignConcept.WELCOME, SignConcept.JOY -> (wave - 0.5f) * 0.04f
        else -> (gentleWave - 0.5f) * 0.018f
    }
    val breathLiftY = (gentleWave - 0.5f) * 0.016f

    val pose = when (concept) {
        SignConcept.LOVE -> SignPoseSpec(
            0.30f + wave * 0.05f, 0.64f - wave * 0.05f, 0.70f - wave * 0.05f, 0.64f - wave * 0.05f,
            -14f + wave * 8f, 14f - wave * 8f, ArticulatedHandShape.ILY_LOVE, ArticulatedHandShape.ILY_LOVE,
            Offset(0.50f, 0.56f), Offset(0.50f, 0.45f)
        )
        SignConcept.PEACE -> SignPoseSpec(
            0.28f - wave * 0.08f, 0.60f + wave * 0.14f, 0.72f + wave * 0.08f, 0.60f + wave * 0.14f,
            -36f - wave * 22f, 36f + wave * 22f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.76f, 0.58f), Offset(0.86f, 0.76f)
        )
        SignConcept.PRAY -> SignPoseSpec(
            0.43f, 0.64f - wave * 0.04f, 0.57f, 0.64f - wave * 0.04f,
            16f, -16f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.50f, 0.58f), Offset(0.50f, 0.47f)
        )
        SignConcept.FAMILY -> SignPoseSpec(
            0.32f + cos(orbitAngle) * 0.07f, 0.66f + sin(orbitAngle) * 0.05f,
            0.68f - cos(orbitAngle) * 0.07f, 0.66f + sin(orbitAngle) * 0.05f,
            -12f, 12f, ArticulatedHandShape.F_CIRCLE, ArticulatedHandShape.F_CIRCLE,
            Offset(0.32f, 0.54f), Offset(0.68f, 0.54f)
        )
        SignConcept.EARTH -> SignPoseSpec(
            0.30f, 0.70f + wave * 0.05f, 0.70f, 0.70f - wave * 0.05f,
            28f, -28f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.GENTLE_CRADLE
        )
        SignConcept.THANK_YOU -> SignPoseSpec(
            0.25f, 0.78f, 0.52f + wave * 0.18f, 0.46f + wave * 0.16f,
            -18f, 18f + wave * 30f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.54f, 0.42f), Offset(0.76f, 0.62f)
        )
        SignConcept.LIGHT -> SignPoseSpec(
            0.26f - wave * 0.07f, 0.52f - wave * 0.14f, 0.74f + wave * 0.07f, 0.52f - wave * 0.14f,
            -20f - wave * 12f, 20f + wave * 12f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.76f, 0.54f), Offset(0.84f, 0.34f)
        )
        SignConcept.JESUS -> SignPoseSpec(
            0.37f + wave * 0.06f, 0.66f, 0.63f - wave * 0.06f, 0.66f,
            26f, -26f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.MIDDLE_TOUCH,
            Offset(0.68f, 0.58f), Offset(0.45f, 0.58f)
        )
        SignConcept.MARY -> SignPoseSpec(
            0.26f, 0.74f, 0.58f + wave * 0.10f, 0.40f + wave * 0.16f,
            -14f, 12f + wave * 16f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.60f, 0.36f), Offset(0.74f, 0.58f)
        )
        SignConcept.KINDNESS -> SignPoseSpec(
            0.44f + cos(orbitAngle) * 0.08f, 0.64f + sin(orbitAngle) * 0.06f, 0.74f, 0.76f,
            8f, 22f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.GENTLE_CRADLE
        )
        SignConcept.LISTEN -> SignPoseSpec(
            0.26f, 0.78f, 0.70f, 0.38f - wave * 0.04f,
            -16f, -16f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.CUPPED_LISTEN
        )
        SignConcept.GOD -> SignPoseSpec(
            0.28f, 0.74f, 0.54f, 0.50f - wave * 0.18f,
            -14f, -8f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.54f, 0.54f), Offset(0.54f, 0.28f)
        )
        SignConcept.FATHER -> SignPoseSpec(
            0.26f, 0.76f, 0.58f + wave * 0.04f, 0.34f - wave * 0.03f,
            -14f, 8f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.64f, 0.34f), Offset(0.55f, 0.30f)
        )
        SignConcept.CHILD -> SignPoseSpec(
            0.26f, 0.76f, 0.68f, 0.64f + wave * 0.09f,
            -14f, 74f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.74f, 0.60f), Offset(0.74f, 0.74f)
        )
        SignConcept.FRIEND -> SignPoseSpec(
            0.42f + wave * 0.04f, 0.64f, 0.58f - wave * 0.04f, 0.64f,
            24f - wave * 12f, -24f + wave * 12f, ArticulatedHandShape.INDEX_POINT, ArticulatedHandShape.INDEX_POINT,
            Offset(0.40f, 0.56f), Offset(0.60f, 0.56f)
        )
        SignConcept.HELP -> SignPoseSpec(
            0.44f, 0.74f - wave * 0.12f, 0.54f, 0.66f - wave * 0.12f,
            68f, -10f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.FIST_STRONG,
            Offset(0.50f, 0.76f), Offset(0.50f, 0.54f)
        )
        SignConcept.FORGIVE -> SignPoseSpec(
            0.38f, 0.68f, 0.54f + wave * 0.14f, 0.64f + wave * 0.04f,
            52f, -24f + wave * 18f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.48f, 0.62f), Offset(0.74f, 0.66f)
        )
        SignConcept.JOY -> SignPoseSpec(
            0.34f, 0.68f - wave * 0.14f, 0.66f, 0.68f - wave * 0.14f,
            -16f, 16f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.68f, 0.70f), Offset(0.68f, 0.48f)
        )
        SignConcept.COMFORT -> SignPoseSpec(
            0.36f, 0.52f + wave * 0.16f, 0.64f, 0.52f + wave * 0.16f,
            -10f, 10f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.GENTLE_CRADLE,
            Offset(0.68f, 0.50f), Offset(0.68f, 0.72f)
        )
        SignConcept.BRAVE -> SignPoseSpec(
            0.32f - wave * 0.05f, 0.60f - wave * 0.06f, 0.68f + wave * 0.05f, 0.60f - wave * 0.06f,
            -18f, 18f, ArticulatedHandShape.FIST_STRONG, ArticulatedHandShape.FIST_STRONG,
            Offset(0.34f, 0.60f), Offset(0.66f, 0.60f)
        )
        SignConcept.WATER -> SignPoseSpec(
            0.28f, 0.74f + sin(orbitAngle) * 0.04f, 0.58f + wave * 0.12f, 0.48f + sin(orbitAngle) * 0.05f,
            -20f, 12f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.WATER_THREE_W,
            Offset(0.56f, 0.44f), Offset(0.74f, 0.52f)
        )
        SignConcept.BREAD -> SignPoseSpec(
            0.38f, 0.68f, 0.58f, 0.64f + wave * 0.08f,
            40f, -34f + wave * 16f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.60f, 0.58f), Offset(0.56f, 0.72f)
        )
        SignConcept.BOOK -> SignPoseSpec(
            0.40f - wave * 0.09f, 0.66f, 0.60f + wave * 0.09f, 0.66f,
            24f - wave * 42f, -24f + wave * 42f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.50f, 0.56f), Offset(0.74f, 0.56f)
        )
        SignConcept.SPEAK -> SignPoseSpec(
            0.26f, 0.78f, 0.54f + wave * 0.16f, 0.44f + wave * 0.05f,
            -14f, 22f + wave * 18f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.INDEX_POINT,
            Offset(0.54f, 0.42f), Offset(0.74f, 0.48f)
        )
        SignConcept.WALK -> SignPoseSpec(
            0.36f, 0.64f + wave * 0.10f, 0.64f, 0.74f - wave * 0.10f,
            52f, -52f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.36f, 0.76f), Offset(0.64f, 0.60f)
        )
        SignConcept.HOME -> SignPoseSpec(
            0.42f, 0.54f - wave * 0.04f, 0.58f, 0.54f - wave * 0.04f,
            34f, -34f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.38f, 0.56f), Offset(0.50f, 0.44f)
        )
        SignConcept.ANIMAL -> SignPoseSpec(
            0.24f - wave * 0.06f, 0.58f - wave * 0.12f, 0.76f + wave * 0.06f, 0.58f - wave * 0.12f,
            -44f + wave * 34f, 44f - wave * 34f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.OPEN_SPREAD
        )
        SignConcept.MUSIC -> SignPoseSpec(
            0.34f, 0.72f, 0.58f + cos(orbitAngle) * 0.10f, 0.58f + sin(orbitAngle) * 0.06f,
            50f, -18f + wave * 28f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.48f, 0.54f), Offset(0.72f, 0.58f)
        )
        SignConcept.KING -> SignPoseSpec(
            0.34f, 0.34f - wave * 0.05f, 0.66f, 0.34f - wave * 0.05f,
            -16f, 16f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.50f, 0.24f), Offset(0.50f, 0.34f)
        )
        SignConcept.ANGEL -> SignPoseSpec(
            0.22f - wave * 0.06f, 0.52f - wave * 0.10f, 0.78f + wave * 0.06f, 0.52f - wave * 0.10f,
            -50f + wave * 20f, 50f - wave * 20f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.22f, 0.46f), Offset(0.78f, 0.46f)
        )
        SignConcept.CROSS -> SignPoseSpec(
            0.36f, 0.66f, 0.56f, 0.52f + wave * 0.16f,
            10f, -8f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.INDEX_POINT,
            Offset(0.56f, 0.46f), Offset(0.56f, 0.70f)
        )
        SignConcept.HOPE -> SignPoseSpec(
            0.34f, 0.58f, 0.66f, 0.46f + wave * 0.10f,
            -24f + wave * 18f, 24f - wave * 18f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.FLAT_TOGETHER,
            Offset(0.68f, 0.42f), Offset(0.58f, 0.56f)
        )
        SignConcept.NIGHT -> SignPoseSpec(
            0.38f, 0.72f, 0.58f, 0.56f + wave * 0.10f,
            60f, -54f - wave * 18f, ArticulatedHandShape.FLAT_TOGETHER, ArticulatedHandShape.CUPPED_LISTEN
        )
        SignConcept.YES_AMEN -> SignPoseSpec(
            0.28f, 0.76f, 0.66f, 0.56f + wave * 0.06f,
            -14f, 8f + wave * 28f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.FIST_STRONG,
            Offset(0.72f, 0.52f), Offset(0.72f, 0.66f)
        )
        SignConcept.QUESTION -> SignPoseSpec(
            0.26f, 0.76f, 0.64f + wave * 0.06f, 0.52f - wave * 0.08f,
            -14f, 10f - wave * 20f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.INDEX_POINT,
            Offset(0.62f, 0.42f), Offset(0.68f, 0.58f)
        )
        SignConcept.GIVE -> SignPoseSpec(
            0.34f - wave * 0.06f, 0.66f + wave * 0.04f, 0.66f + wave * 0.06f, 0.66f + wave * 0.04f,
            -28f - wave * 16f, 28f + wave * 16f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.GENTLE_CRADLE,
            Offset(0.50f, 0.60f), Offset(0.76f, 0.66f)
        )
        SignConcept.HEAL -> SignPoseSpec(
            0.40f - wave * 0.12f, 0.62f, 0.60f + wave * 0.12f, 0.62f,
            -12f - wave * 18f, 12f + wave * 18f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.50f, 0.56f), Offset(0.78f, 0.56f)
        )
        SignConcept.FINGERSPELL -> SignPoseSpec(
            0.26f, 0.78f, 0.64f + wave * 0.05f, 0.54f - wave * 0.04f,
            -16f, 6f - wave * 10f, ArticulatedHandShape.GENTLE_CRADLE, ArticulatedHandShape.TWO_PEACE_V,
            Offset(0.60f, 0.44f), Offset(0.72f, 0.44f)
        )
        SignConcept.WELCOME -> SignPoseSpec(
            0.24f, 0.72f, 0.76f - wave * 0.20f, 0.60f + wave * 0.06f,
            -24f, 34f - wave * 34f, ArticulatedHandShape.OPEN_SPREAD, ArticulatedHandShape.OPEN_SPREAD,
            Offset(0.80f, 0.54f), Offset(0.56f, 0.62f)
        )
    }

    // Smoothly interpolate wrists & rotations between signs so every word transition is fluid & immediate
    val animLx by animateFloatAsState(
        targetValue = pose.lx,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "sign_lx"
    )
    val animLy by animateFloatAsState(
        targetValue = pose.ly,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "sign_ly"
    )
    val animRx by animateFloatAsState(
        targetValue = pose.rx,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "sign_rx"
    )
    val animRy by animateFloatAsState(
        targetValue = pose.ry,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "sign_ry"
    )
    val animLeftAngle by animateFloatAsState(
        targetValue = pose.leftAngle,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "sign_l_angle"
    )
    val animRightAngle by animateFloatAsState(
        targetValue = pose.rightAngle,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "sign_r_angle"
    )

    val robePrimary = remember(signer.robeColorHex) { Color(signer.robeColorHex) }
    val haloGlow = remember(signer.haloColorHex) { Color(signer.haloColorHex) }
    val hasPortrait = signer.portraitRes != null

    BoxWithConstraints(modifier = modifier) {
        val portraitSize = (minOf(maxWidth, maxHeight) * 0.34f).coerceIn(42.dp, 98.dp)
        val portraitTopOffset = (maxHeight * 0.08f).coerceAtLeast(6.dp)

        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val unit = minOf(w, h)
            val cx = w * 0.5f

            // 1. Clean high-contrast dark studio backdrop so warm skin hands & gold arrows pop clearly
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF1F3B63), Color(0xFF10223C), Color(0xFF081222)),
                    center = Offset(cx, h * 0.36f),
                    radius = maxOf(w, h) * 0.9f
                )
            )

            if (!handsFocusZoom) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            haloGlow.copy(alpha = 0.25f + wave * 0.07f),
                            Color.Transparent
                        ),
                        center = Offset(cx, h * 0.30f),
                        radius = unit * 0.44f
                    ),
                    radius = unit * 0.44f,
                    center = Offset(cx, h * 0.30f)
                )

                // 2. Sculpted Shoulders & Tunic Torso tinted to match the chosen Avatar / Liaison + breathing posture!
                val bodyCx = cx + unit * postureLeanX
                val bodyTopY = h * (0.50f - breathLiftY)
                val torsoPath = Path().apply {
                    moveTo(cx - unit * 0.34f, h * 0.99f)
                    quadraticTo(bodyCx - unit * 0.30f, h * (0.54f - breathLiftY), bodyCx, bodyTopY)
                    quadraticTo(bodyCx + unit * 0.30f, h * (0.54f - breathLiftY), cx + unit * 0.34f, h * 0.99f)
                    close()
                }
                drawPath(
                    path = torsoPath,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            robePrimary.copy(alpha = 0.92f),
                            Color(0xFF1D303F),
                            Color(0xFF111E28)
                        ),
                        start = Offset(bodyCx - unit * 0.24f, bodyTopY),
                        end = Offset(cx + unit * 0.26f, h * 0.96f)
                    )
                )

                drawArc(
                    color = haloGlow.copy(alpha = 0.85f),
                    startAngle = 20f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(bodyCx - unit * 0.12f, h * (0.46f - breathLiftY)),
                    size = Size(unit * 0.24f, unit * 0.12f),
                    style = Stroke(width = unit * 0.02f, cap = StrokeCap.Round)
                )

                // 3. Classic Vector Head with Expressive Eyebrows & Phoneme-Driven Lip-Syncing!
                if (!hasPortrait) {
                    drawRoundRect(
                        color = Color(0xFFDDA983),
                        topLeft = Offset(bodyCx - unit * 0.048f, h * (0.39f - breathLiftY)),
                        size = Size(unit * 0.096f, h * 0.13f),
                        cornerRadius = CornerRadius(unit * 0.035f, unit * 0.035f)
                    )

                    val headCenter = Offset(bodyCx, h * (0.26f - breathLiftY * 1.1f))
                    val headRadius = unit * 0.145f
                    drawCircle(
                        color = Color(0xFF281D19),
                        radius = headRadius * 1.16f,
                        center = Offset(bodyCx, headCenter.y - headRadius * 0.10f)
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFFF7D5B7), Color(0xFFE6B58E), Color(0xFFC68E68)),
                            center = Offset(bodyCx - headRadius * 0.22f, headCenter.y - headRadius * 0.22f),
                            radius = headRadius * 1.25f
                        ),
                        radius = headRadius,
                        center = headCenter
                    )

                    // Expressive eyebrows reacting to sign emotion
                    val browY = headCenter.y - headRadius * (0.25f + browLift * 0.45f)
                    listOf(-1f, 1f).forEach { side ->
                        val bx = bodyCx + side * headRadius * 0.34f
                        val browPath = Path().apply {
                            moveTo(bx - headRadius * 0.16f, browY + headRadius * 0.03f)
                            quadraticTo(bx, browY - headRadius * 0.05f, bx + headRadius * 0.16f, browY + headRadius * 0.03f)
                        }
                        drawPath(
                            path = browPath,
                            color = Color(0xFF3E261A),
                            style = Stroke(width = unit * 0.014f, cap = StrokeCap.Round)
                        )
                    }

                    val eyeY = headCenter.y - headRadius * 0.05f
                    val eyeW = headRadius * 0.23f
                    val eyeH = headRadius * 0.17f * eyeOpenFactor
                    listOf(bodyCx - headRadius * 0.34f, bodyCx + headRadius * 0.34f).forEach { ex ->
                        drawOval(
                            color = Color(0xFFFDF8F4),
                            topLeft = Offset(ex - eyeW * 0.55f, eyeY - eyeH * 0.55f),
                            size = Size(eyeW * 1.1f, eyeH * 1.1f)
                        )
                        if (eyeOpenFactor > 0.3f) {
                            drawCircle(color = Color(0xFF3E261A), radius = eyeH * 0.46f, center = Offset(ex, eyeY))
                            drawCircle(color = Color.White, radius = eyeH * 0.15f, center = Offset(ex - eyeH * 0.14f, eyeY - eyeH * 0.14f))
                        }
                    }

                    // Phoneme-driven animated lip-sync mouth
                    val mouthCenterY = headCenter.y + headRadius * 0.40f
                    val mouthW = headRadius * (0.46f * lipWidthFactor)
                    val mouthH = headRadius * (0.30f * lipOpen)
                    if (isSpeakingActive && lipOpen > 0.22f) {
                        drawOval(
                            color = Color(0xFF6B2823),
                            topLeft = Offset(bodyCx - mouthW * 0.5f, mouthCenterY - mouthH * 0.42f),
                            size = Size(mouthW, mouthH)
                        )
                        drawOval(
                            color = Color(0xFFBF645B),
                            topLeft = Offset(bodyCx - mouthW * 0.5f, mouthCenterY - mouthH * 0.42f),
                            size = Size(mouthW, mouthH),
                            style = Stroke(width = unit * 0.012f)
                        )
                    } else {
                        val smilePath = Path().apply {
                            moveTo(bodyCx - headRadius * 0.30f, headCenter.y + headRadius * 0.36f)
                            quadraticTo(bodyCx, headCenter.y + headRadius * 0.55f, bodyCx + headRadius * 0.30f, headCenter.y + headRadius * 0.36f)
                        }
                        drawPath(
                            path = smilePath,
                            color = Color(0xFF8C493E),
                            style = Stroke(width = unit * 0.018f, cap = StrokeCap.Round)
                        )
                    }

                    val hairBangPath = Path().apply {
                        moveTo(bodyCx - headRadius * 0.95f, headCenter.y - headRadius * 0.22f)
                        quadraticTo(bodyCx - headRadius * 0.25f, headCenter.y - headRadius * 1.10f, bodyCx + headRadius * 0.95f, headCenter.y - headRadius * 0.26f)
                        quadraticTo(bodyCx + headRadius * 0.2f, headCenter.y - headRadius * 0.65f, bodyCx - headRadius * 0.95f, headCenter.y - headRadius * 0.22f)
                        close()
                    }
                    drawPath(path = hairBangPath, color = Color(0xFF281D19))
                }
            }

            // Concept visuals (Earth globe / Light beam)
            if (concept == SignConcept.EARTH) {
                val globeCenter = Offset(cx, if (handsFocusZoom) h * 0.54f else h * 0.68f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF7AD0FF), Color(0xFF2F7EC0), Color(0xFF194B78)),
                        center = globeCenter,
                        radius = unit * 0.13f
                    ),
                    radius = unit * 0.11f,
                    center = globeCenter
                )
                drawCircle(
                    color = Color(0xFF63B978).copy(alpha = 0.85f),
                    radius = unit * 0.042f,
                    center = Offset(globeCenter.x - unit * 0.025f, globeCenter.y - unit * 0.01f)
                )
            } else if (concept == SignConcept.LIGHT) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(CandleGoldLight.copy(alpha = 0.65f), CandleGoldGlow.copy(alpha = 0.2f), Color.Transparent),
                        center = Offset(cx, h * 0.22f),
                        radius = unit * (0.16f + wave * 0.05f)
                    ),
                    radius = unit * (0.16f + wave * 0.05f),
                    center = Offset(cx, h * 0.22f)
                )
            }

            // Compute wrist coordinates (zoomed & centered when Hands Close-Up mode is active!)
            val leftWrist = if (handsFocusZoom) {
                Offset(w * (0.14f + (animLx - 0.18f) * 1.1f).coerceIn(0.18f, 0.44f), h * (0.58f + (animLy - 0.62f) * 0.9f).coerceIn(0.38f, 0.84f))
            } else {
                Offset(w * animLx, h * animLy)
            }
            val rightWrist = if (handsFocusZoom) {
                Offset(w * (0.86f - (0.82f - animRx) * 1.1f).coerceIn(0.56f, 0.82f), h * (0.58f + (animRy - 0.62f) * 0.9f).coerceIn(0.38f, 0.84f))
            } else {
                Offset(w * animRx, h * animRy)
            }

            if (!handsFocusZoom) {
                val leftShoulder = Offset(cx - unit * 0.23f, h * 0.58f)
                val rightShoulder = Offset(cx + unit * 0.23f, h * 0.58f)
                val leftElbow = Offset(
                    (leftShoulder.x + leftWrist.x) * 0.45f - unit * 0.06f,
                    maxOf(leftShoulder.y, leftWrist.y) + h * 0.09f
                )
                val rightElbow = Offset(
                    (rightShoulder.x + rightWrist.x) * 0.55f + unit * 0.06f,
                    maxOf(rightShoulder.y, rightWrist.y) + h * 0.09f
                )
                drawShadedArm(leftShoulder, leftElbow, leftWrist, unit)
                drawShadedArm(rightShoulder, rightElbow, rightWrist, unit)
            }

            // Directional golden motion cue arrow so users immediately see how the sign moves
            val arrowFrom = pose.motionArrowFrom
            val arrowTo = pose.motionArrowTo
            if (arrowFrom != null && arrowTo != null) {
                drawMotionGuideArrow(
                    from = Offset(w * arrowFrom.x, h * arrowFrom.y),
                    to = Offset(w * arrowTo.x, h * arrowTo.y),
                    unit = unit,
                    pulse = wave
                )
            }

            // Large, crystal-clear 2-segment articulated hands!
            val handScale = if (handsFocusZoom) unit * 0.34f else unit * 0.225f
            drawArticulated3DHand(
                wrist = leftWrist,
                scale = handScale,
                rotationDeg = animLeftAngle,
                isLeftHand = true,
                shape = pose.leftShape
            )
            drawArticulated3DHand(
                wrist = rightWrist,
                scale = handScale,
                rotationDeg = animRightAngle,
                isLeftHand = false,
                shape = pose.rightShape
            )
        }

        // Framed Avatar / Section Liaison Portrait medallion with live posture bob + phoneme lip-sync glow ring!
        if (!handsFocusZoom && signer.portraitRes != null) {
            val bobDp = (breathLiftY * 140f).dp
            val swayDp = (postureLeanX * 140f).dp
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = swayDp, y = portraitTopOffset - bobDp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Image(
                    painter = painterResource(id = signer.portraitRes),
                    contentDescription = signer.nameEn,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(portraitSize)
                        .clip(CircleShape)
                        .border(if (isSpeakingActive) (2.2f + lipOpen * 1.8f).dp else 2.2.dp, haloGlow, CircleShape)
                )
                // Phoneme-synced live vocal resonance mouth bar for all 41 portrait avatars
                if (isSpeakingActive) {
                    Surface(
                        color = Color(0xCC0D1B2A),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, haloGlow.copy(alpha = 0.8f)),
                        modifier = Modifier.padding(bottom = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            listOf(0.55f, 1.0f, 0.72f).forEach { mult ->
                                Box(
                                    modifier = Modifier
                                        .width(3.dp)
                                        .height((4f + lipOpen * 9f * mult).dp)
                                        .clip(CircleShape)
                                        .background(haloGlow)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawMotionGuideArrow(
    from: Offset,
    to: Offset,
    unit: Float,
    pulse: Float
) {
    val alpha = 0.45f + pulse * 0.45f
    val color = CandleGoldGlow.copy(alpha = alpha)
    drawLine(
        color = color,
        start = from,
        end = to,
        strokeWidth = unit * 0.016f,
        cap = StrokeCap.Round
    )
    val dx = to.x - from.x
    val dy = to.y - from.y
    val angle = kotlin.math.atan2(dy.toDouble(), dx.toDouble())
    val headLen = unit * 0.055f
    val wing1 = Offset(
        to.x - (cos(angle - 0.55) * headLen).toFloat(),
        to.y - (sin(angle - 0.55) * headLen).toFloat()
    )
    val wing2 = Offset(
        to.x - (cos(angle + 0.55) * headLen).toFloat(),
        to.y - (sin(angle + 0.55) * headLen).toFloat()
    )
    drawLine(color = color, start = to, end = wing1, strokeWidth = unit * 0.016f, cap = StrokeCap.Round)
    drawLine(color = color, start = to, end = wing2, strokeWidth = unit * 0.016f, cap = StrokeCap.Round)
}

private fun DrawScope.drawShadedArm(
    shoulder: Offset,
    elbow: Offset,
    wrist: Offset,
    unit: Float
) {
    val sleevePath = Path().apply {
        moveTo(shoulder.x, shoulder.y)
        quadraticTo(elbow.x, elbow.y, (elbow.x + wrist.x) * 0.52f, (elbow.y + wrist.y) * 0.52f)
    }
    drawPath(
        path = sleevePath,
        color = Color(0xFF152530),
        style = Stroke(width = unit * 0.086f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
    drawPath(
        path = sleevePath,
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFF39596A), Color(0xFF213745)),
            start = shoulder,
            end = elbow
        ),
        style = Stroke(width = unit * 0.070f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )

    val forearmStart = Offset((elbow.x + wrist.x) * 0.50f, (elbow.y + wrist.y) * 0.50f)
    drawLine(
        color = Color(0xFF7B4A31),
        start = forearmStart,
        end = wrist,
        strokeWidth = unit * 0.064f,
        cap = StrokeCap.Round
    )
    drawLine(
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFFF6CFAF), Color(0xFFDDA67E)),
            start = forearmStart,
            end = wrist
        ),
        start = forearmStart,
        end = wrist,
        strokeWidth = unit * 0.052f,
        cap = StrokeCap.Round
    )
}

/**
 * Draws a large, high-contrast 2-segment articulated 5-finger hand centered at the wrist.
 * Extended fingers show two distinct phalanges + joint crease + fingertip highlight;
 * curled fingers draw unmistakably folded finger ovals across the upper palm so every
 * ASL/LSM handshape (ILY, F-circle, Jesus middle-touch, Flat, Open) reads effortlessly.
 */
private fun DrawScope.drawArticulated3DHand(
    wrist: Offset,
    scale: Float,
    rotationDeg: Float,
    isLeftHand: Boolean,
    shape: ArticulatedHandShape
) {
    val mirror = if (isLeftHand) 1f else -1f
    val outlineColor = Color(0xFF472515)
    val palmLight = Color(0xFFFCE0C5)
    val palmMid = Color(0xFFEBB991)
    val palmShadow = Color(0xFFC58860)

    rotate(degrees = rotationDeg, pivot = wrist) {
        val palmWidth = scale * 0.64f
        val palmHeight = scale * 0.56f
        val palmCenter = Offset(wrist.x, wrist.y - palmHeight * 0.44f)

        // Bright contrast halo behind hand so fingers never blend into background
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(CandleGoldGlow.copy(alpha = 0.34f), Color.Transparent),
                center = palmCenter,
                radius = scale * 1.18f
            ),
            radius = scale * 1.18f,
            center = palmCenter
        )

        val fingerSpecs = listOf(
            FingerSpec(0.32f * mirror, 0.78f, 0.148f, shape.indexExt, 15f * mirror),
            FingerSpec(0.11f * mirror, 0.88f, 0.154f, shape.middleExt, 4f * mirror),
            FingerSpec(-0.11f * mirror, 0.80f, 0.146f, shape.ringExt, -7f * mirror),
            FingerSpec(-0.31f * mirror, 0.66f, 0.132f, shape.pinkyExt, -19f * mirror)
        )

        val knuckleY = wrist.y - palmHeight * 0.78f

        // 1. Draw extended fingers first (behind palm edge)
        fingerSpecs.filter { it.extension >= 0.45f }.forEach { f ->
            val baseX = wrist.x + palmWidth * f.xOffsetRatio
            val base = Offset(baseX, knuckleY)
            val fingerLen = scale * f.maxLenRatio * (0.35f + 0.65f * f.extension)
            val spreadRad = Math.toRadians((f.baseSpreadDeg * shape.spread).toDouble())
            val dx = (sin(spreadRad) * fingerLen).toFloat()
            val dy = -(cos(spreadRad) * fingerLen).toFloat()
            val midJoint = Offset(base.x + dx * 0.54f, base.y + dy * 0.54f)
            val tip = Offset(base.x + dx, base.y + dy)
            val thickness = scale * f.thicknessRatio

            // Crisp dark outline
            drawLine(
                color = outlineColor,
                start = base,
                end = tip,
                strokeWidth = thickness + scale * 0.048f,
                cap = StrokeCap.Round
            )
            // Proximal + distal shaded phalanges
            drawLine(
                brush = Brush.linearGradient(
                    colors = listOf(palmLight, palmMid, palmShadow),
                    start = tip,
                    end = base
                ),
                start = base,
                end = tip,
                strokeWidth = thickness,
                cap = StrokeCap.Round
            )
            // Knuckle crease ring
            drawLine(
                color = outlineColor.copy(alpha = 0.55f),
                start = Offset(midJoint.x - thickness * 0.35f, midJoint.y),
                end = Offset(midJoint.x + thickness * 0.35f, midJoint.y),
                strokeWidth = scale * 0.022f,
                cap = StrokeCap.Round
            )
            // Bright fingertip highlight for immediate finger-count recognition
            drawCircle(
                color = Color(0xFFFFF3E6),
                radius = thickness * 0.28f,
                center = Offset(tip.x - dx * 0.04f, tip.y - dy * 0.04f)
            )
        }

        // 2. Sculpted 3D Palm
        val palmTopLeft = Offset(wrist.x - palmWidth * 0.5f, wrist.y - palmHeight * 0.84f)
        drawRoundRect(
            color = outlineColor,
            topLeft = Offset(palmTopLeft.x - scale * 0.026f, palmTopLeft.y - scale * 0.026f),
            size = Size(palmWidth + scale * 0.052f, palmHeight + scale * 0.052f),
            cornerRadius = CornerRadius(palmWidth * 0.34f, palmWidth * 0.34f)
        )
        drawRoundRect(
            brush = Brush.radialGradient(
                colors = listOf(palmLight, palmMid, palmShadow),
                center = Offset(palmCenter.x - palmWidth * 0.12f, palmCenter.y - palmHeight * 0.12f),
                radius = palmWidth * 0.95f
            ),
            topLeft = palmTopLeft,
            size = Size(palmWidth, palmHeight),
            cornerRadius = CornerRadius(palmWidth * 0.32f, palmWidth * 0.32f)
        )

        // Palm life-line crease
        drawArc(
            color = palmShadow.copy(alpha = 0.65f),
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(palmCenter.x - palmWidth * 0.32f, palmCenter.y - palmHeight * 0.10f),
            size = Size(palmWidth * 0.64f, palmHeight * 0.34f),
            style = Stroke(width = scale * 0.028f, cap = StrokeCap.Round)
        )

        // 3. Draw curled/folded fingers IN FRONT of the upper palm so folded fingers read cleanly!
        fingerSpecs.filter { it.extension < 0.45f }.forEach { f ->
            val fx = wrist.x + palmWidth * f.xOffsetRatio
            val fw = scale * f.thicknessRatio * 1.15f
            val fh = scale * 0.24f
            val topLeft = Offset(fx - fw * 0.5f, knuckleY - fh * 0.22f)
            drawRoundRect(
                color = outlineColor,
                topLeft = Offset(topLeft.x - scale * 0.018f, topLeft.y - scale * 0.018f),
                size = Size(fw + scale * 0.036f, fh + scale * 0.036f),
                cornerRadius = CornerRadius(fw * 0.45f, fw * 0.45f)
            )
            drawRoundRect(
                color = palmMid,
                topLeft = topLeft,
                size = Size(fw, fh),
                cornerRadius = CornerRadius(fw * 0.42f, fw * 0.42f)
            )
        }

        // 4. Opposable Articulated Thumb (drawn clearly in front with distinct angle)
        val thumbBase = Offset(wrist.x + palmWidth * 0.44f * mirror, wrist.y - palmHeight * 0.30f)
        val thumbLen = scale * 0.60f * (0.42f + 0.58f * shape.thumbExt)
        val thumbAngleDeg = when (shape) {
            ArticulatedHandShape.F_CIRCLE -> 20f * mirror
            ArticulatedHandShape.MIDDLE_TOUCH -> -12f * mirror
            else -> (48f + 18f * shape.spread) * mirror
        }
        val thumbRad = Math.toRadians(thumbAngleDeg.toDouble())
        val thumbTip = Offset(
            thumbBase.x + (sin(thumbRad) * thumbLen).toFloat(),
            thumbBase.y - (cos(thumbRad) * thumbLen).toFloat()
        )
        val thumbThickness = scale * 0.172f
        drawLine(
            color = outlineColor,
            start = thumbBase,
            end = thumbTip,
            strokeWidth = thumbThickness + scale * 0.048f,
            cap = StrokeCap.Round
        )
        drawLine(
            brush = Brush.linearGradient(
                colors = listOf(palmLight, palmMid),
                start = thumbTip,
                end = thumbBase
            ),
            start = thumbBase,
            end = thumbTip,
            strokeWidth = thumbThickness,
            cap = StrokeCap.Round
        )
        drawCircle(
            color = Color(0xFFFFF3E6),
            radius = thumbThickness * 0.26f,
            center = thumbTip
        )

        // Visual golden O-ring accent for ASL "F" (Family) handshape
        if (shape == ArticulatedHandShape.F_CIRCLE) {
            val ringCenter = Offset((thumbTip.x + wrist.x + palmWidth * 0.26f * mirror) * 0.5f, thumbTip.y - scale * 0.06f)
            drawCircle(
                color = CandleGoldLight.copy(alpha = 0.85f),
                radius = scale * 0.13f,
                center = ringCenter,
                style = Stroke(width = scale * 0.036f)
            )
        }
    }
}

private data class FingerSpec(
    val xOffsetRatio: Float,
    val maxLenRatio: Float,
    val thicknessRatio: Float,
    val extension: Float,
    val baseSpreadDeg: Float
)

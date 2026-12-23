package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ClosedCaption
import androidx.compose.material.icons.rounded.OpenInFull
import androidx.compose.material.icons.rounded.SignLanguage
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.data.model.AppLanguage
import com.example.data.model.SignConcept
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
    modifier: Modifier = Modifier
) {
    val visible = subtitleState != null && (subtitlesEnabled || signLanguageEnabled)
    var expandedAvatarDialog by remember { mutableStateOf(false) }

    if (expandedAvatarDialog && subtitleState != null && signLanguageEnabled) {
        val isEs = language == AppLanguage.SPANISH
        val glossLabel = if (isEs) subtitleState.signConcept.glossEs else subtitleState.signConcept.glossEn
        val cueLabel = if (isEs) subtitleState.signConcept.cueEs else subtitleState.signConcept.cueEn
        Dialog(onDismissRequest = { expandedAvatarDialog = false }) {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = MarianIndigo),
                border = BorderStroke(1.5.dp, CandleGoldGlow.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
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
                                text = if (isEs) "Intérprete 3D de Señas (LSM / ASL)" else "3D Sign Language Companion (ASL / LSM)",
                                style = MaterialTheme.typography.titleSmall,
                                color = CandleGoldLight
                            )
                            Text(
                                text = "$glossLabel • ${subtitleState.speakerName}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MarianSkySoft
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

                    Surface(
                        color = Color(0xFF0E1D33),
                        shape = RoundedCornerShape(22.dp),
                        border = BorderStroke(1.dp, CandleGoldGlow.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(270.dp)
                    ) {
                        SignLanguageCompanionCanvas(
                            concept = subtitleState.signConcept,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Text(
                        text = cueLabel,
                        style = MaterialTheme.typography.bodyMedium,
                        color = CandleGoldLight,
                        fontWeight = FontWeight.Medium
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
                containerColor = MaterialTheme.colorScheme.inverseSurface.copy(alpha = 0.96f)
            ),
            border = BorderStroke(1.dp, CandleGoldGlow.copy(alpha = 0.45f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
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
                                .size(width = 114.dp, height = 120.dp)
                                .clickable { expandedAvatarDialog = true }
                                .testTag("sign_avatar_expand_trigger")
                        ) {
                            Surface(
                                color = Color(0xFF0E1D33),
                                shape = RoundedCornerShape(18.dp),
                                border = BorderStroke(1.2.dp, CandleGoldGlow.copy(alpha = 0.65f)),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                SignLanguageCompanionCanvas(
                                    concept = state.signConcept,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Surface(
                                color = Color(0xB00E1D33),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.OpenInFull,
                                    contentDescription = if (isEs) "Ampliar avatar 3D" else "Expand 3D signing avatar",
                                    tint = CandleGoldGlow,
                                    modifier = Modifier
                                        .padding(3.dp)
                                        .size(13.dp)
                                )
                            }
                        }
                        Surface(
                            color = CandleGold.copy(alpha = 0.28f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SignLanguage,
                                    contentDescription = null,
                                    tint = CandleGoldGlow,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = glossLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = CandleGoldLight,
                                    maxLines = 1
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
                            text = "$signSystemTag: $cueLabel",
                            style = MaterialTheme.typography.labelSmall,
                            color = MarianSkySoft.copy(alpha = 0.9f),
                            maxLines = 2,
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
    // Open 5-finger welcoming hand (Welcome, Light, Mary's rays)
    OPEN_SPREAD(1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f),

    // Neat flat 5-finger hand (Peace, Thank You, Praying palms)
    FLAT_TOGETHER(0.85f, 1.0f, 1.0f, 1.0f, 0.96f, 0.25f),

    // Authentic ASL/LSM "I Love You" handshape (Thumb + Index + Pinky extended; Middle + Ring curled!)
    ILY_LOVE(1.0f, 1.0f, 0.22f, 0.22f, 1.0f, 0.9f),

    // Authentic ASL "F" Family handshape (Thumb + Index forming circle, 3 fingers fanned open!)
    F_CIRCLE(0.62f, 0.55f, 1.0f, 1.0f, 0.95f, 0.85f),

    // Authentic ASL/LSM "Jesus" handshape (Middle finger extended toward opposite open palm)
    MIDDLE_TOUCH(0.45f, 0.35f, 1.0f, 0.35f, 0.35f, 0.3f),

    // Cupped listening hand beside ear
    CUPPED_LISTEN(0.9f, 0.82f, 0.86f, 0.82f, 0.78f, 0.38f),

    // Gently curved open 5-finger cradle (Earth / Kindness)
    GENTLE_CRADLE(0.95f, 0.88f, 0.92f, 0.88f, 0.84f, 0.65f)
}

private data class SignPoseSpec(
    val lx: Float,
    val ly: Float,
    val rx: Float,
    val ry: Float,
    val leftAngle: Float,
    val rightAngle: Float,
    val leftShape: ArticulatedHandShape,
    val rightShape: ArticulatedHandShape
)

/**
 * 3D-shaded, anatomically articulated ASL / LSM Sign Language Companion Avatar
 * featuring volumetric studio lighting, facial expression with natural blinking,
 * sculpted upper/lower arms, and individually drawn 5-finger hands showing clear handshapes.
 */
@Composable
fun SignLanguageCompanionCanvas(
    concept: SignConcept,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "sign_3d_motion")
    val wave by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1350, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sign_wave"
    )
    val orbitAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2.0).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = FastOutSlowInEasing),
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

    val pose = when (concept) {
        SignConcept.LOVE -> SignPoseSpec(
            lx = 0.34f + wave * 0.04f,
            ly = 0.62f - wave * 0.04f,
            rx = 0.66f - wave * 0.04f,
            ry = 0.62f - wave * 0.04f,
            leftAngle = -18f + wave * 8f,
            rightAngle = 18f - wave * 8f,
            leftShape = ArticulatedHandShape.ILY_LOVE,
            rightShape = ArticulatedHandShape.ILY_LOVE
        )
        SignConcept.PEACE -> SignPoseSpec(
            lx = 0.28f - wave * 0.05f,
            ly = 0.64f + wave * 0.12f,
            rx = 0.72f + wave * 0.05f,
            ry = 0.64f + wave * 0.12f,
            leftAngle = -48f - wave * 18f,
            rightAngle = 48f + wave * 18f,
            leftShape = ArticulatedHandShape.FLAT_TOGETHER,
            rightShape = ArticulatedHandShape.FLAT_TOGETHER
        )
        SignConcept.PRAY -> SignPoseSpec(
            lx = 0.455f,
            ly = 0.62f - wave * 0.03f,
            rx = 0.545f,
            ry = 0.62f - wave * 0.03f,
            leftAngle = 14f,
            rightAngle = -14f,
            leftShape = ArticulatedHandShape.FLAT_TOGETHER,
            rightShape = ArticulatedHandShape.FLAT_TOGETHER
        )
        SignConcept.FAMILY -> SignPoseSpec(
            lx = 0.34f + cos(orbitAngle) * 0.07f,
            ly = 0.68f + sin(orbitAngle) * 0.05f,
            rx = 0.66f - cos(orbitAngle) * 0.07f,
            ry = 0.68f + sin(orbitAngle) * 0.05f,
            leftAngle = -14f,
            rightAngle = 14f,
            leftShape = ArticulatedHandShape.F_CIRCLE,
            rightShape = ArticulatedHandShape.F_CIRCLE
        )
        SignConcept.EARTH -> SignPoseSpec(
            lx = 0.34f,
            ly = 0.70f + wave * 0.04f,
            rx = 0.66f,
            ry = 0.70f - wave * 0.04f,
            leftAngle = 32f,
            rightAngle = -32f,
            leftShape = ArticulatedHandShape.GENTLE_CRADLE,
            rightShape = ArticulatedHandShape.GENTLE_CRADLE
        )
        SignConcept.THANK_YOU -> SignPoseSpec(
            lx = 0.28f,
            ly = 0.76f,
            rx = 0.52f + wave * 0.16f,
            ry = 0.46f + wave * 0.14f,
            leftAngle = -20f,
            rightAngle = 22f + wave * 28f,
            leftShape = ArticulatedHandShape.GENTLE_CRADLE,
            rightShape = ArticulatedHandShape.FLAT_TOGETHER
        )
        SignConcept.LIGHT -> SignPoseSpec(
            lx = 0.26f - wave * 0.06f,
            ly = 0.46f - wave * 0.12f,
            rx = 0.74f + wave * 0.06f,
            ry = 0.46f - wave * 0.12f,
            leftAngle = -24f - wave * 12f,
            rightAngle = 24f + wave * 12f,
            leftShape = ArticulatedHandShape.OPEN_SPREAD,
            rightShape = ArticulatedHandShape.OPEN_SPREAD
        )
        SignConcept.JESUS -> SignPoseSpec(
            lx = 0.41f + wave * 0.05f,
            ly = 0.66f,
            rx = 0.59f - wave * 0.05f,
            ry = 0.66f,
            leftAngle = 24f,
            rightAngle = -24f,
            leftShape = ArticulatedHandShape.OPEN_SPREAD,
            rightShape = ArticulatedHandShape.MIDDLE_TOUCH
        )
        SignConcept.MARY -> SignPoseSpec(
            lx = 0.30f,
            ly = 0.72f,
            rx = 0.58f + wave * 0.08f,
            ry = 0.38f + wave * 0.16f,
            leftAngle = -15f,
            rightAngle = 14f + wave * 14f,
            leftShape = ArticulatedHandShape.GENTLE_CRADLE,
            rightShape = ArticulatedHandShape.OPEN_SPREAD
        )
        SignConcept.KINDNESS -> SignPoseSpec(
            lx = 0.48f + cos(orbitAngle) * 0.07f,
            ly = 0.64f + sin(orbitAngle) * 0.05f,
            rx = 0.72f,
            ry = 0.76f,
            leftAngle = 10f,
            rightAngle = 24f,
            leftShape = ArticulatedHandShape.OPEN_SPREAD,
            rightShape = ArticulatedHandShape.GENTLE_CRADLE
        )
        SignConcept.LISTEN -> SignPoseSpec(
            lx = 0.28f,
            ly = 0.76f,
            rx = 0.67f,
            ry = 0.34f - wave * 0.03f,
            leftAngle = -18f,
            rightAngle = -14f,
            leftShape = ArticulatedHandShape.GENTLE_CRADLE,
            rightShape = ArticulatedHandShape.CUPPED_LISTEN
        )
        SignConcept.WELCOME -> SignPoseSpec(
            lx = 0.24f,
            ly = 0.70f,
            rx = 0.76f - wave * 0.18f,
            ry = 0.58f + wave * 0.06f,
            leftAngle = -28f,
            rightAngle = 36f - wave * 34f,
            leftShape = ArticulatedHandShape.OPEN_SPREAD,
            rightShape = ArticulatedHandShape.OPEN_SPREAD
        )
    }

    val lx by animateFloatAsState(pose.lx, tween(260), label = "lx")
    val ly by animateFloatAsState(pose.ly, tween(260), label = "ly")
    val rx by animateFloatAsState(pose.rx, tween(260), label = "rx")
    val ry by animateFloatAsState(pose.ry, tween(260), label = "ry")
    val lAng by animateFloatAsState(pose.leftAngle, tween(260), label = "lAng")
    val rAng by animateFloatAsState(pose.rightAngle, tween(260), label = "rAng")

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val unit = minOf(w, h)
        val cx = w * 0.5f

        // 1. 3D Studio Backdrop with soft warm top key light
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF223E66),
                    Color(0xFF132642),
                    Color(0xFF0A1526)
                ),
                center = Offset(cx, h * 0.34f),
                radius = maxOf(w, h) * 0.85f
            )
        )

        // Subtle volumetric golden rim aura behind companion
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    CandleGoldGlow.copy(alpha = 0.24f + wave * 0.08f),
                    CandleGoldGlow.copy(alpha = 0.05f),
                    Color.Transparent
                ),
                center = Offset(cx, h * 0.36f),
                radius = unit * 0.44f
            ),
            radius = unit * 0.44f,
            center = Offset(cx, h * 0.36f)
        )

        // 2. 3D Sculpted Shoulders & Tunic Torso with cloth fold shading
        val torsoPath = Path().apply {
            moveTo(cx - unit * 0.34f, h * 0.99f)
            quadraticTo(cx - unit * 0.31f, h * 0.54f, cx, h * 0.50f)
            quadraticTo(cx + unit * 0.31f, h * 0.54f, cx + unit * 0.34f, h * 0.99f)
            close()
        }
        drawPath(
            path = torsoPath,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF6B8A72),
                    Color(0xFF476351),
                    Color(0xFF2D4135)
                ),
                start = Offset(cx - unit * 0.26f, h * 0.52f),
                end = Offset(cx + unit * 0.28f, h * 0.96f)
            )
        )

        // Subtle draped tunic gold collar & cloth shadow
        drawArc(
            color = CandleGoldLight.copy(alpha = 0.8f),
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(cx - unit * 0.13f, h * 0.46f),
            size = Size(unit * 0.26f, unit * 0.14f),
            style = Stroke(width = unit * 0.022f, cap = StrokeCap.Round)
        )

        // 3. 3D Shaded Neck with chin cast shadow
        drawRoundRect(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFFC8916A), Color(0xFFE7BA95), Color(0xFFD09A74)),
                start = Offset(cx - unit * 0.06f, h * 0.42f),
                end = Offset(cx + unit * 0.06f, h * 0.53f)
            ),
            topLeft = Offset(cx - unit * 0.055f, h * 0.41f),
            size = Size(unit * 0.11f, h * 0.13f),
            cornerRadius = CornerRadius(unit * 0.04f, unit * 0.04f)
        )

        // 4. Sculpted Hair (back volume + side locks)
        val headCenter = Offset(cx, h * 0.29f)
        val headRadius = unit * 0.155f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF4A372E), Color(0xFF281D19), Color(0xFF1A1210)),
                center = Offset(cx - headRadius * 0.25f, headCenter.y - headRadius * 0.45f),
                radius = headRadius * 1.45f
            ),
            radius = headRadius * 1.18f,
            center = Offset(cx, headCenter.y - headRadius * 0.10f)
        )

        // Ears (shaded for depth)
        drawCircle(color = Color(0xFFD5A07A), radius = headRadius * 0.22f, center = Offset(cx - headRadius * 0.96f, headCenter.y + headRadius * 0.05f))
        drawCircle(color = Color(0xFFD5A07A), radius = headRadius * 0.22f, center = Offset(cx + headRadius * 0.96f, headCenter.y + headRadius * 0.05f))

        // 5. 3D Volumetric Face with forehead highlight & cheek warmth
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFFF6D2B2),
                    Color(0xFFE5B48D),
                    Color(0xFFC68E68)
                ),
                center = Offset(cx - headRadius * 0.22f, headCenter.y - headRadius * 0.24f),
                radius = headRadius * 1.25f
            ),
            radius = headRadius,
            center = headCenter
        )

        // Soft cheek blush
        drawCircle(
            color = Color(0xFFE48C78).copy(alpha = 0.22f),
            radius = headRadius * 0.24f,
            center = Offset(cx - headRadius * 0.45f, headCenter.y + headRadius * 0.18f)
        )
        drawCircle(
            color = Color(0xFFE48C78).copy(alpha = 0.22f),
            radius = headRadius * 0.24f,
            center = Offset(cx + headRadius * 0.45f, headCenter.y + headRadius * 0.18f)
        )

        // Expressive Eyes with white sclera, warm brown iris, specular glint & natural blink
        val eyeY = headCenter.y - headRadius * 0.06f
        val leftEyeX = cx - headRadius * 0.34f
        val rightEyeX = cx + headRadius * 0.34f
        val eyeW = headRadius * 0.23f
        val eyeH = headRadius * 0.17f * eyeOpenFactor

        listOf(leftEyeX, rightEyeX).forEach { ex ->
            // Gentle eyebrow
            drawArc(
                color = Color(0xFF2D201B),
                startAngle = 200f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(ex - eyeW * 0.7f, eyeY - headRadius * 0.27f),
                size = Size(eyeW * 1.4f, headRadius * 0.16f),
                style = Stroke(width = unit * 0.012f, cap = StrokeCap.Round)
            )
            // Sclera
            drawOval(
                color = Color(0xFFFDF8F4),
                topLeft = Offset(ex - eyeW * 0.55f, eyeY - eyeH * 0.55f),
                size = Size(eyeW * 1.1f, eyeH * 1.1f)
            )
            // Iris + pupil
            if (eyeOpenFactor > 0.3f) {
                drawCircle(color = Color(0xFF4A2E20), radius = eyeH * 0.46f, center = Offset(ex, eyeY))
                drawCircle(color = Color(0xFF1A110C), radius = eyeH * 0.24f, center = Offset(ex, eyeY))
                drawCircle(
                    color = Color.White.copy(alpha = 0.9f),
                    radius = eyeH * 0.14f,
                    center = Offset(ex - eyeH * 0.15f, eyeY - eyeH * 0.15f)
                )
            }
        }

        // Subtle sculpted nose shadow
        drawLine(
            color = Color(0xFFC18A65),
            start = Offset(cx, headCenter.y - headRadius * 0.02f),
            end = Offset(cx + headRadius * 0.05f, headCenter.y + headRadius * 0.18f),
            strokeWidth = unit * 0.011f,
            cap = StrokeCap.Round
        )

        // Warm genuine smile
        val smilePath = Path().apply {
            moveTo(cx - headRadius * 0.32f, headCenter.y + headRadius * 0.36f)
            quadraticTo(cx, headCenter.y + headRadius * 0.56f, cx + headRadius * 0.32f, headCenter.y + headRadius * 0.36f)
        }
        drawPath(
            path = smilePath,
            color = Color(0xFF8C493E),
            style = Stroke(width = unit * 0.018f, cap = StrokeCap.Round)
        )

        // Soft front hair sweep
        val hairBangPath = Path().apply {
            moveTo(cx - headRadius * 0.95f, headCenter.y - headRadius * 0.22f)
            quadraticTo(cx - headRadius * 0.25f, headCenter.y - headRadius * 1.10f, cx + headRadius * 0.95f, headCenter.y - headRadius * 0.26f)
            quadraticTo(cx + headRadius * 0.2f, headCenter.y - headRadius * 0.65f, cx - headRadius * 0.95f, headCenter.y - headRadius * 0.22f)
            close()
        }
        drawPath(path = hairBangPath, color = Color(0xFF2B1F1A))

        // Optional glowing 3D Earth or Light orb behind hands
        if (concept == SignConcept.EARTH) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF7AD0FF), Color(0xFF2F7EC0), Color(0xFF194B78)),
                    center = Offset(cx - unit * 0.03f, h * 0.67f),
                    radius = unit * 0.13f
                ),
                radius = unit * 0.11f,
                center = Offset(cx, h * 0.69f)
            )
            // Green continent touch
            drawCircle(
                color = Color(0xFF63B978).copy(alpha = 0.78f),
                radius = unit * 0.042f,
                center = Offset(cx - unit * 0.025f, h * 0.68f)
            )
            drawCircle(
                color = Color(0xFF63B978).copy(alpha = 0.68f),
                radius = unit * 0.032f,
                center = Offset(cx + unit * 0.035f, h * 0.71f)
            )
        } else if (concept == SignConcept.LIGHT) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(CandleGoldLight.copy(alpha = 0.7f), CandleGoldGlow.copy(alpha = 0.25f), Color.Transparent),
                    center = Offset(cx, h * 0.20f),
                    radius = unit * (0.14f + wave * 0.05f)
                ),
                radius = unit * (0.14f + wave * 0.05f),
                center = Offset(cx, h * 0.20f)
            )
        }

        // 6. Articulated 3D Arms (Upper arm + Elbow + Forearm + Wrist)
        val leftShoulder = Offset(cx - unit * 0.23f, h * 0.60f)
        val rightShoulder = Offset(cx + unit * 0.23f, h * 0.60f)
        val leftWrist = Offset(w * lx, h * ly)
        val rightWrist = Offset(w * rx, h * ry)
        val leftElbow = Offset(
            (leftShoulder.x + leftWrist.x) * 0.45f - unit * 0.05f,
            maxOf(leftShoulder.y, leftWrist.y) + h * 0.10f
        )
        val rightElbow = Offset(
            (rightShoulder.x + rightWrist.x) * 0.55f + unit * 0.05f,
            maxOf(rightShoulder.y, rightWrist.y) + h * 0.10f
        )

        drawShadedArm(leftShoulder, leftElbow, leftWrist, unit)
        drawShadedArm(rightShoulder, rightElbow, rightWrist, unit)

        // 7. Articulated 3D 5-Finger Hands (Clearly visible individual fingers & handshapes!)
        val handScale = unit * 0.165f
        drawArticulated3DHand(
            wrist = leftWrist,
            scale = handScale,
            rotationDeg = lAng,
            isLeftHand = true,
            shape = pose.leftShape
        )
        drawArticulated3DHand(
            wrist = rightWrist,
            scale = handScale,
            rotationDeg = rAng,
            isLeftHand = false,
            shape = pose.rightShape
        )
    }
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
    // Deep shadow edge
    drawPath(
        path = sleevePath,
        color = Color(0xFF283C31),
        style = Stroke(width = unit * 0.088f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
    // Highlighted sleeve
    drawPath(
        path = sleevePath,
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFF6B8A72), Color(0xFF425E4C)),
            start = shoulder,
            end = elbow
        ),
        style = Stroke(width = unit * 0.072f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )

    // Exposed forearm skin to wrist
    val forearmStart = Offset((elbow.x + wrist.x) * 0.50f, (elbow.y + wrist.y) * 0.50f)
    drawLine(
        color = Color(0xFFB57C58),
        start = forearmStart,
        end = wrist,
        strokeWidth = unit * 0.062f,
        cap = StrokeCap.Round
    )
    drawLine(
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFFF1C7A5), Color(0xFFD9A37C)),
            start = forearmStart,
            end = wrist
        ),
        start = forearmStart,
        end = wrist,
        strokeWidth = unit * 0.050f,
        cap = StrokeCap.Round
    )
}

/**
 * Draws an anatomically articulated 3D-shaded 5-finger hand centered at the wrist,
 * with distinct thumb, index, middle, ring, and pinky fingers so every ASL/LSM gesture
 * is unmistakably legible instead of a closed circle/fist.
 */
private fun DrawScope.drawArticulated3DHand(
    wrist: Offset,
    scale: Float,
    rotationDeg: Float,
    isLeftHand: Boolean,
    shape: ArticulatedHandShape
) {
    val mirror = if (isLeftHand) 1f else -1f
    val outlineColor = Color(0xFF6A3F2B)
    val palmLight = Color(0xFFF8D6B8)
    val palmMid = Color(0xFFE7B68E)
    val palmShadow = Color(0xFFC38862)

    rotate(degrees = rotationDeg, pivot = wrist) {
        val palmWidth = scale * 0.62f
        val palmHeight = scale * 0.58f
        val palmCenter = Offset(wrist.x, wrist.y - palmHeight * 0.44f)

        // Soft luminous contrast halo behind hand so fingers pop cleanly over the tunic
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(CandleGoldGlow.copy(alpha = 0.28f), Color.Transparent),
                center = palmCenter,
                radius = scale * 1.15f
            ),
            radius = scale * 1.15f,
            center = palmCenter
        )

        // 1. Four main fingers (Index, Middle, Ring, Pinky) drawn from knuckle line upward
        val fingerSpecs = listOf(
            // (xOffsetRatio, maxLenRatio, thicknessRatio, extension, baseSpreadDeg)
            FingerSpec(0.30f * mirror, 0.74f, 0.145f, shape.indexExt, 12f * mirror),
            FingerSpec(0.10f * mirror, 0.84f, 0.150f, shape.middleExt, 3f * mirror),
            FingerSpec(-0.10f * mirror, 0.76f, 0.142f, shape.ringExt, -6f * mirror),
            FingerSpec(-0.28f * mirror, 0.62f, 0.128f, shape.pinkyExt, -16f * mirror)
        )

        val knuckleY = wrist.y - palmHeight * 0.76f
        fingerSpecs.forEach { f ->
            val baseX = wrist.x + palmWidth * f.xOffsetRatio
            val base = Offset(baseX, knuckleY)
            val fingerLen = scale * f.maxLenRatio * (0.28f + 0.72f * f.extension)
            val spreadRad = Math.toRadians((f.baseSpreadDeg * shape.spread).toDouble())
            val dx = (sin(spreadRad) * fingerLen).toFloat()
            val dy = -(cos(spreadRad) * fingerLen).toFloat()
            val tip = Offset(base.x + dx, base.y + dy)
            val thickness = scale * f.thicknessRatio

            // Dark contour for high-contrast finger legibility
            drawLine(
                color = outlineColor,
                start = base,
                end = tip,
                strokeWidth = thickness + scale * 0.036f,
                cap = StrokeCap.Round
            )
            // 3D shaded finger phalanx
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
            // Finger specular highlight along top ridge
            drawLine(
                color = Color.White.copy(alpha = 0.35f),
                start = Offset(base.x + dx * 0.25f, base.y + dy * 0.25f),
                end = Offset(base.x + dx * 0.82f, base.y + dy * 0.82f),
                strokeWidth = thickness * 0.28f,
                cap = StrokeCap.Round
            )
            // Subtle knuckle joint crease
            val midJoint = Offset(base.x + dx * 0.52f, base.y + dy * 0.52f)
            drawCircle(
                color = palmShadow.copy(alpha = 0.55f),
                radius = thickness * 0.24f,
                center = midJoint
            )
        }

        // 2. Sculpted 3D Palm
        val palmTopLeft = Offset(wrist.x - palmWidth * 0.5f, wrist.y - palmHeight * 0.84f)
        drawRoundRect(
            color = outlineColor,
            topLeft = Offset(palmTopLeft.x - scale * 0.02f, palmTopLeft.y - scale * 0.02f),
            size = Size(palmWidth + scale * 0.04f, palmHeight + scale * 0.04f),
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

        // Subtle curved palm crease for realism
        drawArc(
            color = palmShadow.copy(alpha = 0.5f),
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(palmCenter.x - palmWidth * 0.32f, palmCenter.y - palmHeight * 0.12f),
            size = Size(palmWidth * 0.64f, palmHeight * 0.34f),
            style = Stroke(width = scale * 0.024f, cap = StrokeCap.Round)
        )

        // 3. Articulated Opposable Thumb (drawn in front of palm edge for realistic 3D depth)
        val thumbBase = Offset(wrist.x + palmWidth * 0.42f * mirror, wrist.y - palmHeight * 0.28f)
        val thumbLen = scale * 0.56f * (0.38f + 0.62f * shape.thumbExt)
        val thumbAngleDeg = if (shape == ArticulatedHandShape.F_CIRCLE) {
            22f * mirror
        } else {
            (46f + 16f * shape.spread) * mirror
        }
        val thumbRad = Math.toRadians(thumbAngleDeg.toDouble())
        val thumbTip = Offset(
            thumbBase.x + (sin(thumbRad) * thumbLen).toFloat(),
            thumbBase.y - (cos(thumbRad) * thumbLen).toFloat()
        )
        val thumbThickness = scale * 0.165f
        drawLine(
            color = outlineColor,
            start = thumbBase,
            end = thumbTip,
            strokeWidth = thumbThickness + scale * 0.036f,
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

        // Visual O-ring accent for ASL "F" (Family) handshape
        if (shape == ArticulatedHandShape.F_CIRCLE) {
            val ringCenter = Offset((thumbTip.x + wrist.x + palmWidth * 0.25f * mirror) * 0.5f, thumbTip.y - scale * 0.06f)
            drawCircle(
                color = CandleGoldLight.copy(alpha = 0.65f),
                radius = scale * 0.11f,
                center = ringCenter,
                style = Stroke(width = scale * 0.03f)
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

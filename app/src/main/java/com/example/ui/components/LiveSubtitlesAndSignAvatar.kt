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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ClosedCaption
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.SignConcept
import com.example.media.LiveSubtitleState
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldGlow
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.MarianIndigo
import com.example.ui.theme.MarianSkySoft
import com.example.ui.theme.OliveSage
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
                .widthIn(max = 620.dp)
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
                        Surface(
                            color = MarianIndigo,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, CandleGoldGlow.copy(alpha = 0.6f)),
                            modifier = Modifier.size(86.dp)
                        ) {
                            SignLanguageCompanionCanvas(
                                concept = state.signConcept,
                                modifier = Modifier.fillMaxSize()
                            )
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
                            color = MarianSkySoft.copy(alpha = 0.85f),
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

/**
 * Illustrated Sign Language Companion Avatar rendering smooth animated gestures
 * corresponding to core ASL/LSM spiritual concepts alongside live subtitles.
 */
@Composable
fun SignLanguageCompanionCanvas(
    concept: SignConcept,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "sign_motion")
    val wave by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1250, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sign_wave"
    )
    val orbitAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2.0).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sign_orbit"
    )

    // Target normalized hand coordinates (0..1 space) for each core sign concept
    val (targetLeftX, targetLeftY, targetRightX, targetRightY) = when (concept) {
        SignConcept.LOVE -> Quad(0.62f, 0.62f, 0.38f, 0.62f)
        SignConcept.PEACE -> Quad(0.24f, 0.68f + wave * 0.12f, 0.76f, 0.68f + wave * 0.12f)
        SignConcept.PRAY -> Quad(0.47f, 0.56f - wave * 0.04f, 0.53f, 0.56f - wave * 0.04f)
        SignConcept.FAMILY -> Quad(
            0.34f + cos(orbitAngle) * 0.08f,
            0.66f + sin(orbitAngle) * 0.06f,
            0.66f - cos(orbitAngle) * 0.08f,
            0.66f + sin(orbitAngle) * 0.06f
        )
        SignConcept.EARTH -> Quad(
            0.35f,
            0.67f + wave * 0.06f,
            0.65f,
            0.67f - wave * 0.06f
        )
        SignConcept.THANK_YOU -> Quad(0.30f, 0.72f, 0.52f + wave * 0.14f, 0.44f + wave * 0.14f)
        SignConcept.LIGHT -> Quad(0.24f - wave * 0.06f, 0.42f - wave * 0.14f, 0.76f + wave * 0.06f, 0.42f - wave * 0.14f)
        SignConcept.JESUS -> Quad(
            0.44f + wave * 0.08f,
            0.62f,
            0.56f - wave * 0.08f,
            0.62f
        )
        SignConcept.MARY -> Quad(0.32f, 0.70f, 0.54f, 0.34f + wave * 0.18f)
        SignConcept.KINDNESS -> Quad(
            0.50f + cos(orbitAngle) * 0.09f,
            0.62f + sin(orbitAngle) * 0.07f,
            0.70f,
            0.74f
        )
        SignConcept.LISTEN -> Quad(0.28f, 0.72f, 0.66f, 0.36f - wave * 0.03f)
        SignConcept.WELCOME -> Quad(0.26f, 0.70f, 0.74f - wave * 0.18f, 0.58f + wave * 0.08f)
    }

    val lx by animateFloatAsState(targetLeftX, tween(280), label = "lx")
    val ly by animateFloatAsState(targetLeftY, tween(280), label = "ly")
    val rx by animateFloatAsState(targetRightX, tween(280), label = "rx")
    val ry by animateFloatAsState(targetRightY, tween(280), label = "ry")

    val skinTone = Color(0xFFE7BA95)
    val robeColor = OliveSage
    val hairColor = Color(0xFF2B2220)
    val haloGlow = CandleGoldGlow

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Soft warm aura behind companion
        drawCircle(
            color = haloGlow.copy(alpha = 0.16f + wave * 0.08f),
            radius = w * 0.38f,
            center = Offset(w * 0.5f, h * 0.38f)
        )

        // Shoulders & tunic torso
        val torsoPath = Path().apply {
            moveTo(w * 0.22f, h * 0.96f)
            quadraticTo(w * 0.24f, h * 0.56f, w * 0.50f, h * 0.54f)
            quadraticTo(w * 0.76f, h * 0.56f, w * 0.78f, h * 0.96f)
            close()
        }
        drawPath(path = torsoPath, color = robeColor)

        // Subtle collar accent
        drawArc(
            color = CandleGoldLight.copy(alpha = 0.75f),
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(w * 0.38f, h * 0.49f),
            size = androidx.compose.ui.geometry.Size(w * 0.24f, h * 0.14f),
            style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
        )

        // Neck
        drawLine(
            color = skinTone,
            start = Offset(w * 0.50f, h * 0.43f),
            end = Offset(w * 0.50f, h * 0.55f),
            strokeWidth = w * 0.11f,
            cap = StrokeCap.Round
        )

        // Hair cap & Head
        drawCircle(
            color = hairColor,
            radius = w * 0.185f,
            center = Offset(w * 0.50f, h * 0.29f)
        )
        drawCircle(
            color = skinTone,
            radius = w * 0.155f,
            center = Offset(w * 0.50f, h * 0.31f)
        )

        // Friendly eyes & gentle smile
        val eyeRadius = w * 0.018f
        drawCircle(color = hairColor, radius = eyeRadius, center = Offset(w * 0.445f, h * 0.30f))
        drawCircle(color = hairColor, radius = eyeRadius, center = Offset(w * 0.555f, h * 0.30f))

        val smilePath = Path().apply {
            moveTo(w * 0.44f, h * 0.365f)
            quadraticTo(w * 0.50f, h * 0.405f, w * 0.56f, h * 0.365f)
        }
        drawPath(
            path = smilePath,
            color = Color(0xFF7B4438),
            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
        )

        // Optional symbolic earth/light glow motif
        if (concept == SignConcept.EARTH) {
            drawCircle(
                color = Color(0xFF5DA9E9).copy(alpha = 0.65f),
                radius = w * 0.10f,
                center = Offset(w * 0.50f, h * 0.69f)
            )
        } else if (concept == SignConcept.LIGHT) {
            drawCircle(
                color = haloGlow.copy(alpha = 0.45f),
                radius = w * (0.07f + wave * 0.04f),
                center = Offset(w * 0.50f, h * 0.22f)
            )
        }

        // Left & Right Animated Arms
        val leftShoulder = Offset(w * 0.30f, h * 0.62f)
        val rightShoulder = Offset(w * 0.70f, h * 0.62f)
        val leftHand = Offset(w * lx, h * ly)
        val rightHand = Offset(w * rx, h * ry)
        val leftElbow = Offset((leftShoulder.x + leftHand.x) * 0.46f, maxOf(leftShoulder.y, leftHand.y) + h * 0.08f)
        val rightElbow = Offset((rightShoulder.x + rightHand.x) * 0.54f, maxOf(rightShoulder.y, rightHand.y) + h * 0.08f)

        val armStroke = Stroke(width = w * 0.075f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val leftArmPath = Path().apply {
            moveTo(leftShoulder.x, leftShoulder.y)
            quadraticTo(leftElbow.x, leftElbow.y, leftHand.x, leftHand.y)
        }
        val rightArmPath = Path().apply {
            moveTo(rightShoulder.x, rightShoulder.y)
            quadraticTo(rightElbow.x, rightElbow.y, rightHand.x, rightHand.y)
        }
        drawPath(leftArmPath, color = robeColor, style = armStroke)
        drawPath(rightArmPath, color = robeColor, style = armStroke)

        // Expressive signing hands with soft highlight ring
        val handRadius = w * 0.062f
        drawCircle(color = haloGlow.copy(alpha = 0.35f), radius = handRadius * 1.35f, center = leftHand)
        drawCircle(color = haloGlow.copy(alpha = 0.35f), radius = handRadius * 1.35f, center = rightHand)
        drawCircle(color = skinTone, radius = handRadius, center = leftHand)
        drawCircle(color = skinTone, radius = handRadius, center = rightHand)
    }
}

private data class Quad(val a: Float, val b: Float, val c: Float, val d: Float)

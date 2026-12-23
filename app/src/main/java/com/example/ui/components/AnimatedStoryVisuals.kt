package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.PanDirection
import com.example.data.model.QuizQuestion
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGoldGlow
import com.example.ui.theme.CandleGoldLight
import kotlin.math.sin

/**
 * Animated artwork stage for both Classical Adult Oil-Painting Bible Stories
 * and Kid-Friendly Storybook Adventures, applying gentle Ken Burns pan/zoom
 * motion plus subtle floating golden sunbeams / twinkling garden stars.
 */
@Composable
fun AnimatedArtStage(
    @DrawableRes artworkRes: Int,
    contentDescription: String,
    panDirection: PanDirection,
    isKidsStyle: Boolean,
    badgeLabel: String,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "ken_burns_stage")
    val motion by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 10_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ken_burns_motion"
    )
    val shimmer by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2.0).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5_500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particle_shimmer"
    )

    val scale = when (panDirection) {
        PanDirection.ZOOM_IN_CENTER -> 1.04f + motion * 0.12f
        PanDirection.PAN_LEFT_TO_RIGHT -> 1.14f
        PanDirection.PAN_RIGHT_TO_LEFT -> 1.14f
        PanDirection.PAN_UP_TO_LIGHT -> 1.12f + motion * 0.05f
    }
    val offsetXFraction = when (panDirection) {
        PanDirection.PAN_LEFT_TO_RIGHT -> -0.05f + motion * 0.10f
        PanDirection.PAN_RIGHT_TO_LEFT -> 0.05f - motion * 0.10f
        else -> 0f
    }
    val offsetYFraction = when (panDirection) {
        PanDirection.PAN_UP_TO_LIGHT -> 0.04f - motion * 0.08f
        else -> 0f
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(228.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        Image(
            painter = painterResource(id = artworkRes),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = size.width * offsetXFraction
                    translationY = size.height * offsetYFraction
                }
        )

        // Atmospheric floating golden light motes or storybook sparkles
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val particleColor = if (isKidsStyle) Color(0xFFFFF2B2) else CandleGoldGlow
            for (i in 0 until 10) {
                val seed = i * 0.63f
                val px = ((i * 0.11f + 0.06f) + sin(shimmer + seed) * 0.025f).coerceIn(0.03f, 0.97f) * w
                val py = ((0.15f + (i % 4) * 0.2f) - motion * 0.07f + sin(shimmer * 1.3f + seed) * 0.03f).coerceIn(0.05f, 0.90f) * h
                val alpha = (0.22f + 0.35f * ((sin(shimmer + i * 1.1f) + 1f) * 0.5f)).coerceIn(0.12f, 0.65f)
                val radius = if (isKidsStyle) (3.5f + (i % 3) * 2.2f) else (2.5f + (i % 3) * 1.8f)
                drawCircle(
                    color = particleColor.copy(alpha = alpha),
                    radius = radius,
                    center = Offset(px, py)
                )
            }
        }

        // Gentle bottom vignette for legibility
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color(0x99121E33)),
                        startY = 220f
                    )
                )
        )

        Surface(
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp)
        ) {
            Text(
                text = badgeLabel,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun InteractiveQuizCard(
    title: String,
    subtitle: String,
    questions: List<QuizQuestion>,
    isEs: Boolean,
    hostVoice: VoiceProfile,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onCompleteAward: ((Int) -> Unit)? = null,
    testTagPrefix: String = "quiz",
    modifier: Modifier = Modifier
) {
    var questionIndex by remember(questions) { mutableIntStateOf(0) }
    var selectedOption by remember(questionIndex) { mutableStateOf<Int?>(null) }
    var correctCount by remember(questions) { mutableIntStateOf(0) }
    var isFinished by remember(questions) { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$correctCount / ${questions.size}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            if (isFinished) {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = if (isEs) "¡Excelente Recorrido!" else "Wonderful Journey!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Respondiste $correctCount de ${questions.size} preguntas con amor y curiosidad."
                            } else {
                                "You answered $correctCount out of ${questions.size} questions with joyful curiosity!"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        FilledTonalButton(
                            onClick = {
                                questionIndex = 0
                                selectedOption = null
                                correctCount = 0
                                isFinished = false
                            },
                            modifier = Modifier.testTag("${testTagPrefix}_restart_button")
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Jugar de Nuevo" else "Play Again")
                        }
                    }
                }
            } else if (questions.isNotEmpty()) {
                val q = questions[questionIndex]
                val prompt = if (isEs) q.promptEs else q.promptEn
                val options = if (isEs) q.optionsEs else q.optionsEn
                val explanation = if (isEs) q.explanationEs else q.explanationEn
                val speakerNote = if (isEs) q.speakerNoteEs else q.speakerNoteEn

                LinearProgressIndicator(
                    progress = { (questionIndex + 1f) / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (isEs) {
                            "Pregunta ${questionIndex + 1} de ${questions.size}"
                        } else {
                            "Question ${questionIndex + 1} of ${questions.size}"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(
                        onClick = { onSpeak("${testTagPrefix}_q_${q.id}", prompt, hostVoice) }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isEs) "Escuchar pregunta" else "Read question aloud",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Text(
                    text = prompt,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                options.forEachIndexed { idx, optText ->
                    val isAnswered = selectedOption != null
                    val isPicked = selectedOption == idx
                    val isCorrect = idx == q.correctIndex

                    val containerColor = when {
                        !isAnswered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        isCorrect -> MaterialTheme.colorScheme.tertiaryContainer
                        isPicked -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.8f)
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f)
                    }
                    val borderColor = when {
                        isAnswered && isCorrect -> MaterialTheme.colorScheme.tertiary
                        isAnswered && isPicked -> MaterialTheme.colorScheme.error
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }

                    Surface(
                        color = containerColor,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(if (isPicked || (isAnswered && isCorrect)) 1.5.dp else 1.dp, borderColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isAnswered) {
                                selectedOption = idx
                                if (idx == q.correctIndex) {
                                    correctCount += 1
                                }
                            }
                            .testTag("${testTagPrefix}_option_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (isAnswered && (isCorrect || isPicked)) {
                                Icon(
                                    imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                    contentDescription = null,
                                    tint = if (isCorrect) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = optText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                AnimatedVisibility(visible = selectedOption != null) {
                    Surface(
                        color = CandleGoldLight.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = speakerNote,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Button(
                                onClick = {
                                    if (questionIndex < questions.lastIndex) {
                                        questionIndex += 1
                                        selectedOption = null
                                    } else {
                                        isFinished = true
                                        onCompleteAward?.invoke(correctCount)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("${testTagPrefix}_next_question_button")
                            ) {
                                Text(
                                    if (questionIndex < questions.lastIndex) {
                                        if (isEs) "Siguiente Pregunta" else "Next Question"
                                    } else {
                                        if (isEs) "Ver Resultado" else "See Score"
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

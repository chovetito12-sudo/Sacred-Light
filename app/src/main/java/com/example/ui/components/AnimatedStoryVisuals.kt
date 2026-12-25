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
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.material.icons.rounded.Fullscreen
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

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.input.pointer.pointerInput
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

/**
 * Living animated story stage for both Classical Adult Masterwork Stories
 * and Saint Juan Diego's Kids Garden Adventures. Combines smooth Ken Burns camera
 * depth with story-reactive animated characters (angels, Jesus, Mary, St. Juan Diego,
 * garden kids, ark/whale/waves, shepherd & lamb, roses, starlight, musical notes)
 * driven directly by what each scene says — plus interactive tap-to-sparkle bursts!
 */
@Composable
fun AnimatedArtStage(
    @DrawableRes artworkRes: Int,
    contentDescription: String,
    panDirection: PanDirection,
    isKidsStyle: Boolean,
    badgeLabel: String,
    sceneHeading: String = "",
    sceneText: String = "",
    speakerHint: String = "",
    isSpeaking: Boolean = false,
    isEs: Boolean = false,
    artworkUrl: String? = null,
    modifier: Modifier = Modifier
) {
    val choreography = remember(sceneHeading, sceneText, speakerHint, isKidsStyle) {
        StorySceneChoreographer.planFor(
            sceneHeading = sceneHeading,
            sceneText = sceneText,
            speakerHint = speakerHint,
            isKidsStyle = isKidsStyle
        )
    }

    val infinite = rememberInfiniteTransition(label = "living_story_stage")
    val motion by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 10_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ken_burns_motion"
    )
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2.0).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4_800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "actor_phase"
    )

    val scope = rememberCoroutineScope()
    var tapOrigin by remember { mutableStateOf<Offset?>(null) }
    val tapBurst = remember { Animatable(0f) }
    var showFullscreenArtwork by remember { mutableStateOf(false) }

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
            .height(242.dp)
            .clip(RoundedCornerShape(24.dp))
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    tapOrigin = offset
                    scope.launch {
                        tapBurst.snapTo(0.02f)
                        tapBurst.animateTo(1f, animationSpec = tween(durationMillis = 750))
                    }
                }
            }
    ) {
        BundledOfflineAssetImage(
            imageUriOrPath = artworkUrl,
            fallbackDrawableRes = artworkRes,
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

        // Gentle bottom vignette for crisp foreground character & badge contrast
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0x18000000), Color(0x99121E33)),
                        startY = 180f
                    )
                )
        )

        // Living story-reactive animated characters, nature, miracles & tap bursts
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawStoryChoreography(
                plan = choreography,
                phase = phase,
                slowWave = motion,
                isSpeaking = isSpeaking,
                tapBurstOrigin = tapOrigin,
                tapBurstProgress = tapBurst.value
            )
        }

        Surface(
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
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

        IconButton(
            onClick = { showFullscreenArtwork = true },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(4.dp)
        ) {
            Surface(
                color = Color(0xB812100D),
                shape = CircleShape,
                modifier = Modifier.size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Fullscreen,
                        contentDescription = "View full artwork",
                        tint = Color(0xFFFFE5A5),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        // Live scene animation indicator pill
        Surface(
            color = Color(0xCC132640),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(12.dp)
        ) {
            val actionText = if (isEs) choreography.actionLabelEs else choreography.actionLabelEn
            val tapHint = if (isEs) " • Toca para brillar" else " • Tap to sparkle"
            Text(
                text = "✦ $actionText$tapHint",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFFFF2C2),
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }
    }

    if (showFullscreenArtwork) {
        FullscreenArtworkViewerDialog(
            imageUriOrPath = artworkUrl,
            fallbackDrawableRes = artworkRes,
            title = contentDescription,
            subtitle = badgeLabel,
            onDismiss = { showFullscreenArtwork = false }
        )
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

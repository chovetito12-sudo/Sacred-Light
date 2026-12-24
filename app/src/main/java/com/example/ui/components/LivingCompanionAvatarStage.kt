package com.example.ui.components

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.FaceRetouchingNatural
import androidx.compose.material.icons.rounded.HeadsetMic
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AvatarCharacterSlot
import com.example.data.model.CompanionAvatarCatalog
import com.example.data.model.CompanionAvatarOption
import com.example.data.model.CompanionMode
import com.example.media.LiveSubtitleState
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

enum class CompanionEmotion(
    val labelEn: String,
    val labelEs: String,
    val gestureHintEn: String,
    val gestureHintEs: String,
    val tintColor: Color
) {
    PEACEFUL_WARMTH(
        "Peaceful Warmth", "Calidez Serena",
        "Gentle radiant presence", "Presencia cálida y serena",
        Color(0xFFFFDE7A)
    ),
    JOYFUL_SMILE(
        "Joyful Blessing", "Alegría y Bendición",
        "Smiling warmly with uplift", "Sonriendo con gran alegría",
        Color(0xFFFFCF5E)
    ),
    COMPASSIONATE_COMFORT(
        "Tender Comfort", "Consuelo Tierno",
        "Listening closely with open arms", "Abrazando tu corazón con ternura",
        Color(0xFFF4A3B8)
    ),
    ENCOURAGING_LIGHT(
        "Encouraging Light", "Luz de Fortaleza",
        "Raising hand in blessing", "Alzando la mano en bendición",
        Color(0xFF7AD6C2)
    ),
    ATTENTIVE_LISTENING(
        "Listening to You", "Escuchándote con Amor",
        "Leaning in attentively", "Escuchando cada palabra",
        Color(0xFF82B8F2)
    );

    companion object {
        fun detect(
            latestUserText: String,
            latestReplyText: String,
            isListening: Boolean,
            isSpeaking: Boolean
        ): CompanionEmotion {
            if (isListening) return ATTENTIVE_LISTENING
            val combined = "$latestUserText $latestReplyText".lowercase()
            return when {
                listOf("sad", "anxious", "worry", "fear", "hurt", "cry", "grief", "lonely", "tired", "stressed", "triste", "ansios", "miedo", "dolor", "llor", "cansad", "solo", "angustia")
                    .any { combined.contains(it) } -> COMPASSIONATE_COMFORT
                listOf("thank", "joy", "happy", "amazing", "love", "communion", "confirmation", "celebrat", "gracias", "alegr", "feliz", "comunión", "confirmación", "amor")
                    .any { combined.contains(it) } -> JOYFUL_SMILE
                listOf("brave", "courage", "strength", "guide", "decision", "help", "pray", "valient", "fuerza", "guía", "decisión", "ayuda", "orar")
                    .any { combined.contains(it) } -> ENCOURAGING_LIGHT
                isSpeaking -> JOYFUL_SMILE
                else -> PEACEFUL_WARMTH
            }
        }
    }
}

/**
 * On-Screen Living Talking Character Avatar Stage for ConverseScreen:
 * - Animated lip-sync indicator & rhythmic speaking mouth resonance synced to TTS & subtitles
 * - Dynamic gestures, halo shimmer, open-arm blessing motion & body-language breathing
 * - Emotion reactivity driven by user input & mood
 * - Live Headset / Bluetooth Hands-Free badge + 32-Avatar Gallery Picker button!
 */
@Composable
fun LivingCompanionAvatarStage(
    companionMode: CompanionMode,
    selectedAvatars: Map<String, String>,
    latestUserText: String,
    latestReplyText: String,
    isSpeaking: Boolean,
    subtitleState: LiveSubtitleState?,
    isListeningVoice: Boolean,
    isHandsFreeActive: Boolean,
    connectedAudioDeviceLabel: String?,
    isEs: Boolean,
    onSelectAvatar: (slotKey: String, avatarId: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(true) }
    var showPickerSheet by remember { mutableStateOf(false) }

    val emotion = remember(latestUserText, latestReplyText, isListeningVoice, isSpeaking) {
        CompanionEmotion.detect(latestUserText, latestReplyText, isListeningVoice, isSpeaking)
    }

    val jesusAvatar = CompanionAvatarCatalog.selectedOrDefault(AvatarCharacterSlot.JESUS, selectedAvatars)
    val maryAvatar = CompanionAvatarCatalog.selectedOrDefault(AvatarCharacterSlot.MARY, selectedAvatars)
    val juanAvatar = CompanionAvatarCatalog.selectedOrDefault(AvatarCharacterSlot.JUAN_DIEGO, selectedAvatars)

    val speakerName = subtitleState?.speakerName?.lowercase().orEmpty()
    val jesusTalking = isSpeaking && (companionMode == CompanionMode.JESUS || speakerName.contains("jesus") || speakerName.contains("jesús"))
    val maryTalking = isSpeaking && (companionMode == CompanionMode.MARY || speakerName.contains("mary") || speakerName.contains("maría"))
    val juanTalking = isSpeaking && (companionMode == CompanionMode.JUAN_DIEGO || speakerName.contains("juan"))

    val infinite = rememberInfiniteTransition(label = "living_avatar_stage")
    val breath by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2600, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "avatar_breath"
    )
    val lipCycle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(420, easing = LinearEasing), RepeatMode.Restart),
        label = "avatar_lipsync"
    )
    val haloSpin by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(14_000, easing = LinearEasing), RepeatMode.Restart),
        label = "avatar_halo"
    )

    // Combine real subtitle word-progress seed + smooth oscillation for natural lip-sync cadence
    val wordSeed = (subtitleState?.highlightStart ?: 0) % 7
    val lipOpenness = if (isSpeaking) {
        (0.25f + 0.75f * abs(sin(lipCycle + wordSeed * 0.65f))).coerceIn(0.15f, 1f)
    } else {
        0f
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
        border = BorderStroke(1.dp, emotion.tintColor.copy(alpha = 0.7f)),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .testTag("living_companion_avatar_stage")
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Compact Top Strip: Emotion + Bluetooth/Headset status + Choose Avatar + Collapse
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = emotion.tintColor.copy(alpha = 0.25f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (isEs) emotion.labelEs else emotion.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    if (isHandsFreeActive || connectedAudioDeviceLabel != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.HeadsetMic,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = connectedAudioDeviceLabel
                                        ?: if (isEs) "Pantalla Apagada OK" else "Screen-Off Ready",
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { showPickerSheet = true },
                        modifier = Modifier.testTag("choose_avatar_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FaceRetouchingNatural,
                            contentDescription = if (isEs) "Elegir Avatar" else "Choose Character Avatar",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = { expanded = !expanded },
                        modifier = Modifier.testTag("toggle_avatar_stage_button")
                    ) {
                        Icon(
                            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (expanded) {
                                if (isEs) "Minimizar avatar" else "Collapse avatar"
                            } else {
                                if (isEs) "Mostrar avatar" else "Expand avatar"
                            }
                        )
                    }
                }
            }

            if (expanded) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    when (companionMode) {
                        CompanionMode.BOTH -> {
                            AnimatedPortraitAvatarBubble(
                                avatar = jesusAvatar,
                                title = if (isEs) "Jesús" else "Jesus",
                                emotion = emotion,
                                isTalking = jesusTalking || (isSpeaking && !maryTalking),
                                isListening = isListeningVoice,
                                breath = breath,
                                lipOpenness = lipOpenness,
                                haloSpin = haloSpin,
                                onTap = { showPickerSheet = true }
                            )
                            AnimatedPortraitAvatarBubble(
                                avatar = maryAvatar,
                                title = if (isEs) "Madre María" else "Mother Mary",
                                emotion = emotion,
                                isTalking = maryTalking,
                                isListening = isListeningVoice,
                                breath = breath,
                                lipOpenness = lipOpenness,
                                haloSpin = haloSpin,
                                onTap = { showPickerSheet = true }
                            )
                        }
                        CompanionMode.JESUS -> {
                            AnimatedPortraitAvatarBubble(
                                avatar = jesusAvatar,
                                title = if (isEs) "Jesús" else "Jesus",
                                emotion = emotion,
                                isTalking = isSpeaking,
                                isListening = isListeningVoice,
                                breath = breath,
                                lipOpenness = lipOpenness,
                                haloSpin = haloSpin,
                                onTap = { showPickerSheet = true }
                            )
                        }
                        CompanionMode.MARY -> {
                            AnimatedPortraitAvatarBubble(
                                avatar = maryAvatar,
                                title = if (isEs) "Santísima Madre María" else "Holy Mother Mary",
                                emotion = emotion,
                                isTalking = isSpeaking,
                                isListening = isListeningVoice,
                                breath = breath,
                                lipOpenness = lipOpenness,
                                haloSpin = haloSpin,
                                onTap = { showPickerSheet = true }
                            )
                        }
                        CompanionMode.JUAN_DIEGO -> {
                            AnimatedPortraitAvatarBubble(
                                avatar = juanAvatar,
                                title = if (isEs) "San Juan Diego" else "Saint Juan Diego",
                                emotion = emotion,
                                isTalking = juanTalking || isSpeaking,
                                isListening = isListeningVoice,
                                breath = breath,
                                lipOpenness = lipOpenness,
                                haloSpin = haloSpin,
                                onTap = { showPickerSheet = true }
                            )
                        }
                    }
                }

                // Body-Language / Gesture & Choose Avatar Footer
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (isSpeaking) {
                            if (isEs) "✦ Hablando con calidez • ${emotion.gestureHintEs}" else "✦ Speaking warmly • ${emotion.gestureHintEn}"
                        } else {
                            if (isEs) "✦ ${emotion.gestureHintEs}" else "✦ ${emotion.gestureHintEn}"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    FilledTonalButton(
                        onClick = { showPickerSheet = true },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("open_avatar_gallery_pill")
                    ) {
                        Text(
                            text = if (isEs) "32 Avatares" else "32 Avatars",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }

    if (showPickerSheet) {
        AvatarGalleryPickerSheet(
            selectedAvatars = selectedAvatars,
            isEs = isEs,
            onSelectAvatar = onSelectAvatar,
            onDismiss = { showPickerSheet = false }
        )
    }
}

@Composable
private fun AnimatedPortraitAvatarBubble(
    avatar: CompanionAvatarOption,
    title: String,
    emotion: CompanionEmotion,
    isTalking: Boolean,
    isListening: Boolean,
    breath: Float,
    lipOpenness: Float,
    haloSpin: Float,
    onTap: () -> Unit
) {
    val haloColor = Color(avatar.haloColorHex)
    val auraColor = Color(avatar.auraColorHex)
    val gentleTilt = when {
        isListening -> 3.5f * (breath - 0.5f) + 2.5f
        isTalking -> 2.8f * sin(haloSpin * 0.14f)
        emotion == CompanionEmotion.COMPASSIONATE_COMFORT -> -2.2f + breath * 1.5f
        else -> (breath - 0.5f) * 2.2f
    }
    val verticalBreath = (breath - 0.5f) * 4.5f - (if (isTalking) lipOpenness * 3.5f else 0f)
    val scalePulse = 1f + breath * 0.025f + (if (isTalking) lipOpenness * 0.03f else 0f)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.clickable(onClick = onTap)
    ) {
        Box(
            modifier = Modifier.size(124.dp),
            contentAlignment = Alignment.Center
        ) {
            // Sacred Radiant Halo, Emotion Particles & Gestural Blessing Glow Canvas
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val outerR = size.minDimension * 0.49f

                // Outer emotion & holiness aura
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            haloColor.copy(alpha = if (isTalking) 0.72f else 0.45f),
                            auraColor.copy(alpha = 0.20f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = outerR * (1.0f + lipOpenness * 0.12f)
                    ),
                    radius = outerR * (1.0f + lipOpenness * 0.12f),
                    center = Offset(cx, cy)
                )

                // Slowly rotating sacred halo rays
                for (i in 0 until 12) {
                    val deg = haloSpin + i * 30f
                    val rad = deg * PI / 180.0
                    val r1 = outerR * 0.76f
                    val r2 = outerR * (0.92f + (if (isTalking) lipOpenness * 0.07f else breath * 0.04f))
                    drawLine(
                        color = haloColor.copy(alpha = 0.65f),
                        start = Offset(cx + cos(rad).toFloat() * r1, cy + sin(rad).toFloat() * r1),
                        end = Offset(cx + cos(rad).toFloat() * r2, cy + sin(rad).toFloat() * r2),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }

                // Active listening / speaking acoustic ring
                if (isTalking || isListening) {
                    drawCircle(
                        color = if (isListening) Color(0xFF72B6F7) else emotion.tintColor,
                        radius = outerR * (0.80f + lipOpenness * 0.09f),
                        center = Offset(cx, cy),
                        style = Stroke(width = 2.6.dp.toPx())
                    )
                }
            }

            // Portrait image with breathing body-language motion & warm tilt
            Image(
                painter = painterResource(id = avatar.portraitRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(94.dp)
                    .graphicsLayer {
                        translationY = verticalBreath
                        rotationZ = gentleTilt
                        scaleX = scalePulse
                        scaleY = scalePulse
                    }
                    .clip(CircleShape)
            )

            // Expressive Lip-Sync Mouth Waveform & Blessing Hand Gesture Overlay Badge
            Canvas(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 4.dp)
                    .width(64.dp)
                    .height(22.dp)
            ) {
                val w = size.width
                val h = size.height
                // Soft dark glass capsule behind expressive mouth/lip-sync animation
                drawRoundRect(
                    color = Color(0xCC122338),
                    topLeft = Offset(0f, 0f),
                    size = Size(w, h),
                    cornerRadius = CornerRadius(h / 2f)
                )
                if (isTalking) {
                    // Animated lip-sync bars + expressive mouth aperture synced to TTS voice!
                    val bars = 5
                    val gap = w / (bars + 2)
                    for (b in 0 until bars) {
                        val centerWeight = 1f - abs(b - 2) * 0.24f
                        val barH = (4.dp.toPx() + 11.dp.toPx() * lipOpenness * centerWeight).coerceAtMost(h - 4.dp.toPx())
                        val bx = gap * (b + 1.5f)
                        drawLine(
                            color = haloColor,
                            start = Offset(bx, h / 2f - barH / 2f),
                            end = Offset(bx, h / 2f + barH / 2f),
                            strokeWidth = 3.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                } else {
                    // Gentle serene smile curve reflecting current emotional warmth
                    val smileDrop = when (emotion) {
                        CompanionEmotion.JOYFUL_SMILE -> 5.dp.toPx()
                        CompanionEmotion.COMPASSIONATE_COMFORT -> 2.8.dp.toPx()
                        else -> 3.8.dp.toPx()
                    }
                    drawArc(
                        color = emotion.tintColor,
                        startAngle = 15f,
                        sweepAngle = 150f,
                        useCenter = false,
                        topLeft = Offset(w * 0.28f, h * 0.25f),
                        size = Size(w * 0.44f, smileDrop * 2.2f),
                        style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
            }
        }

        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = avatar.nameEn,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarGalleryPickerSheet(
    selectedAvatars: Map<String, String>,
    isEs: Boolean,
    onSelectAvatar: (slotKey: String, avatarId: String) -> Unit,
    onDismiss: () -> Unit
) {
    var activeSlot by remember { mutableStateOf(AvatarCharacterSlot.JESUS) }
    val slotAvatars = remember(activeSlot) { CompanionAvatarCatalog.avatarsFor(activeSlot) }
    val currentId = CompanionAvatarCatalog.selectedOrDefault(activeSlot, selectedAvatars).id
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (isEs) "Galería de Avatares (32 Estilos Sin Conexión)" else "Character Avatar Gallery (32 Offline Styles)",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (isEs) {
                    "Personaliza la apariencia en pantalla de Jesús, Madre María, San Juan Diego y los Ángeles y Santos."
                } else {
                    "Choose from 8 unique bundled avatars each for Jesus, Holy Mother Mary, Saint Juan Diego & Angels/Saints."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AvatarCharacterSlot.entries) { slot ->
                    FilterChip(
                        selected = activeSlot == slot,
                        onClick = { activeSlot = slot },
                        label = { Text(if (isEs) slot.labelEs else slot.labelEn) },
                        modifier = Modifier.testTag("avatar_slot_${slot.key}")
                    )
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(360.dp)
            ) {
                items(slotAvatars, key = { it.id }) { option ->
                    val isSelected = option.id == currentId
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectAvatar(activeSlot.key, option.id) }
                            .testTag("avatar_option_${option.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box {
                                Image(
                                    painter = painterResource(id = option.portraitRes),
                                    contentDescription = if (isEs) option.nameEs else option.nameEn,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(86.dp)
                                        .clip(CircleShape)
                                )
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier
                                            .align(Alignment.BottomEnd)
                                            .size(22.dp)
                                            .background(MaterialTheme.colorScheme.surface, CircleShape)
                                    )
                                }
                            }
                            Text(
                                text = if (isEs) option.nameEs else option.nameEn,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (isEs) option.styleTagEs else option.styleTagEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

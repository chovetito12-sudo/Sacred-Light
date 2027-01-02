package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.model.ChatMessageRecord
import com.example.data.model.CompanionMode
import com.example.data.model.MessageSender
import com.example.data.model.SaintVoiceCatalog
import com.example.data.model.UserPreferencesState
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.VolunteerActivism
import com.example.data.ai.AiPrayerParameters
import com.example.data.offline.AppStrings
import com.example.media.LiveSubtitleState
import com.example.media.VoiceProfile
import com.example.ui.components.AiPrayerStudioSheet
import com.example.ui.components.LivingCompanionAvatarStage
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.OliveSage
import com.example.ui.theme.OliveSageSoft
import com.example.ui.theme.RoseMary
import com.example.ui.theme.RoseMarySoft
import com.example.viewmodel.DataUiState

private val adultStartersEn = listOf(
    "Where in the Bible does it say \"love is patient\"?",
    "Tell me about St. Maximilian Kolbe and the Christian martyrs.",
    "Tell me about Our Lady of Fatima, Marian apparitions, and Biblical prophecies.",
    "I'm feeling anxious today—can you share a Psalm or Proverb and enlighten my heart?",
    "Jesus and Mary, what Scripture helps when making a big life decision?",
    "How can we love and respect neighbors of different beliefs?"
)

private val adultStartersEs = listOf(
    "¿Dónde dice la Biblia «el amor es paciente»?",
    "Cuéntame sobre San Maximiliano Kolbe y los mártires cristianos.",
    "Háblame de Nuestra Señora de Fátima, las apariciones marianas y las profecías bíblicas.",
    "Hoy me siento ansioso—¿pueden compartir un Salmo o Proverbio para darme luz y paz?",
    "Jesús y Madre María, ¿qué pasaje de la Biblia ayuda al tomar una decisión importante?",
    "¿Cómo podemos amar y respetar a vecinos con creencias diferentes?"
)

private val kidsStartersEn = listOf(
    "Where in the Bible does it say \"do not be afraid\"?",
    "Tell me a cool story about a Saint or Blessed, like Blessed Carlo Acutis!",
    "Tell me about Our Lady of Guadalupe and Saint Juan Diego's roses!",
    "Jesus, how can I be a really good friend at school?",
    "How can my family take care of birds, trees, and our planet?"
)

private val kidsStartersEs = listOf(
    "¿Dónde dice la Biblia «no tengas miedo»?",
    "¡Cuéntame una historia bonita de un Santo o Beato, como el Beato Carlo Acutis!",
    "¡Háblame de la Virgen de Guadalupe y las rosas de San Juan Diego!",
    "Jesús, ¿cómo puedo ser un muy buen amigo en la escuela?",
    "¿Cómo puede mi familia cuidar los pajaritos, los árboles y nuestro planeta?"
)

private data class RespectfulSummonPrompt(
    val mode: CompanionMode,
    val labelEn: String,
    val labelEs: String,
    val promptEn: String,
    val promptEs: String
)

private val respectfulSummonPrompts = listOf(
    RespectfulSummonPrompt(
        mode = CompanionMode.JESUS,
        labelEn = "Call Jesus",
        labelEs = "Llamar a Jesús",
        promptEn = "Peace be with You, Lord Jesus — thank You and Our Heavenly Father for today. May I talk with You?",
        promptEs = "La paz sea contigo, Señor Jesús — gracias a Ti y a Nuestro Padre Celestial por hoy. ¿Puedo hablar contigo?"
    ),
    RespectfulSummonPrompt(
        mode = CompanionMode.MARY,
        labelEn = "Call Holy Mother Mary",
        labelEs = "Llamar a Madre María",
        promptEn = "Hail Mary, full of grace — dear Holy Mother Mary, please sit with me in love and peace.",
        promptEs = "Dios te salve, Madre María llena de gracia — acompáñame hoy con tu amor y tu paz."
    ),
    RespectfulSummonPrompt(
        mode = CompanionMode.BOTH,
        labelEn = "Jesus & Mary Together",
        labelEs = "Jesús y María Juntos",
        promptEn = "Peace to You, Lord Jesus and Holy Mother Mary — join our home with the joy of the Holy Spirit!",
        promptEs = "Paz a ustedes, Señor Jesús y Santísima Madre María — ¡acompañen nuestro hogar con la alegría del Espíritu Santo!"
    ),
    RespectfulSummonPrompt(
        mode = CompanionMode.JUAN_DIEGO,
        labelEn = "St. Juan Diego (Kids Garden)",
        labelEs = "San Juan Diego (Jardín)",
        promptEn = "Hola, Saint Juan Diego! Please welcome us into Saint Juan Diego's Kids Garden with our friends and the angels!",
        promptEs = "¡Hola, San Juan Diego! ¡Por favor recíbenos en el Jardín Infantil con nuestros amigos y los ángeles!"
    )
)

@Composable
fun ConverseScreen(
    messagesState: DataUiState<List<ChatMessageRecord>>,
    companionMode: CompanionMode,
    prefs: UserPreferencesState,
    strings: AppStrings,
    isAiResponding: Boolean,
    chatError: String?,
    speakingId: String?,
    subtitleState: LiveSubtitleState? = null,
    isListeningVoice: Boolean,
    partialTranscript: String,
    voiceError: String?,
    connectedAudioDeviceLabel: String? = null,
    isOnline: Boolean = true,
    offlineChatMode: Boolean = false,
    onSelectMode: (CompanionMode) -> Unit,
    onSelectAvatar: (slotKey: String, avatarId: String) -> Unit = { _, _ -> },
    onToggleOfflineChatMode: (Boolean) -> Unit = {},
    onToggleAutoSpeak: (Boolean) -> Unit,
    onToggleContinuousListening: (Boolean) -> Unit,
    onSendMessage: (String) -> Unit,
    onClearConversation: () -> Unit,
    onClearChatError: () -> Unit,
    onSpeakMessage: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onStartVoiceInput: ((String) -> Unit) -> Unit,
    onStopVoiceInput: () -> Unit,
    onClearVoiceError: () -> Unit,
    onOpenStudio: () -> Unit,
    onCraftCustomPrayer: (AiPrayerParameters) -> Unit = {},
    onSaveChatToJournal: (title: String, content: String, scriptureRef: String?, isPrayer: Boolean) -> Unit = { _, _, _, _ -> },
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var inputText by remember { mutableStateOf("") }
    var showClearDialog by remember { mutableStateOf(false) }
    var showSummonGuide by remember { mutableStateOf(false) }
    var showPrayerStudio by remember { mutableStateOf(false) }
    var micPermissionNotice by remember { mutableStateOf<String?>(null) }
    var selectedUnifiedPersona by remember { mutableStateOf<com.example.data.model.UnifiedCompanionPersona?>(null) }
    var latestOfflinePersonaReply by remember { mutableStateOf<com.example.data.ai.OfflineCompanionAiPersonaEngine.OfflinePersonaReply?>(null) }
    val listState = rememberLazyListState()
    val kidsMode = prefs.kidsMode
    val autoSpeakReplies = prefs.autoSpeakReplies
    val continuousListening = prefs.continuousListeningEnabled

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            micPermissionNotice = null
            onStartVoiceInput { spokenText ->
                inputText = ""
                onSendMessage(spokenText)
            }
        } else {
            micPermissionNotice = if (strings.isEs) {
                "Se necesita permiso de micrófono para hablar con voz. También puedes escribir tu mensaje."
            } else {
                "Microphone permission is needed to speak with voice recognition. You can also type anytime."
            }
        }
    }

    val handsFreePermissionsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        val micOk = results[Manifest.permission.RECORD_AUDIO] == true ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        if (micOk) {
            micPermissionNotice = null
            onToggleContinuousListening(true)
        } else {
            micPermissionNotice = if (strings.isEs) {
                "Se necesita permiso de micrófono para activar la escucha continua manos libres."
            } else {
                "Microphone permission is required to enable Hands-Free continuous listening."
            }
        }
    }

    val messages = (messagesState as? DataUiState.Success)?.data.orEmpty()

    LaunchedEffect(messages.size, isAiResponding) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    if (showPrayerStudio) {
        AiPrayerStudioSheet(
            isEs = strings.isEs,
            isResponding = isAiResponding,
            onDismiss = { showPrayerStudio = false },
            onCraftPrayer = onCraftCustomPrayer
        )
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = {
                Text(
                    if (strings.isEs) "¿Iniciar una conversación nueva?" else "Start a fresh conversation?"
                )
            },
            text = {
                Text(
                    if (strings.isEs) {
                        "Esto borrará el historial de mensajes para comenzar un diálogo nuevo con Jesús y Madre María."
                    } else {
                        "This clears your saved chat history so you can begin a new conversation with Jesus and Mother Mary."
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearDialog = false
                        onClearConversation()
                    }
                ) {
                    Text(if (strings.isEs) "Limpiar" else "Clear")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .imePadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            // Companion Selector & Voice/Translation Controls
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (kidsMode) strings.companionHeaderKids else strings.companionHeaderAdult,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = strings.modeSubtitle(companionMode),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = onOpenStudio,
                                modifier = Modifier.testTag("converse_voice_studio_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.RecordVoiceOver,
                                    contentDescription = strings.studioAndAccess,
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                            IconButton(
                                onClick = { onToggleAutoSpeak(!autoSpeakReplies) },
                                modifier = Modifier.testTag("toggle_auto_speak_button")
                            ) {
                                Icon(
                                    imageVector = if (autoSpeakReplies) {
                                        Icons.AutoMirrored.Rounded.VolumeUp
                                    } else {
                                        Icons.AutoMirrored.Rounded.VolumeOff
                                    },
                                    contentDescription = if (autoSpeakReplies) {
                                        if (strings.isEs) "Desactivar voz automática" else "Disable automatic audio replies"
                                    } else {
                                        if (strings.isEs) "Activar voz automática" else "Enable automatic audio replies"
                                    },
                                    tint = if (autoSpeakReplies) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                            if (messages.isNotEmpty()) {
                                IconButton(
                                    onClick = {
                                        val transcript = messages.joinToString("\n\n") { m ->
                                            val who = strings.senderName(MessageSender.fromName(m.sender))
                                            val refPart = m.scriptureRef?.takeIf { it.isNotBlank() }?.let { " [$it]" }.orEmpty()
                                            "$who$refPart:\n${m.text}"
                                        }.take(4900)
                                        val firstRef = messages.lastOrNull { !it.scriptureRef.isNullOrBlank() }?.scriptureRef
                                        val chatTitle = if (strings.isEs) {
                                            "Conversación con IA • ${strings.modeLabel(companionMode)}"
                                        } else {
                                            "AI Companion Chat • ${strings.modeLabel(companionMode)}"
                                        }
                                        onSaveChatToJournal(chatTitle, transcript, firstRef, false)
                                    },
                                    modifier = Modifier.testTag("save_full_chat_journal_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.BookmarkAdd,
                                        contentDescription = if (strings.isEs) "Guardar toda la conversación en el Diario" else "Save entire chat to Journal",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(
                                    onClick = { showClearDialog = true },
                                    modifier = Modifier.testTag("clear_chat_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.DeleteOutline,
                                        contentDescription = if (strings.isEs) "Limpiar conversación" else "Clear conversation",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(CompanionMode.entries) { mode ->
                            FilterChip(
                                selected = companionMode == mode,
                                onClick = { onSelectMode(mode) },
                                label = { Text(strings.modeLabel(mode)) },
                                leadingIcon = {
                                    val icon = when (mode) {
                                        CompanionMode.BOTH -> Icons.Rounded.AutoAwesome
                                        CompanionMode.JESUS -> Icons.Rounded.WbSunny
                                        CompanionMode.MARY -> Icons.Rounded.Spa
                                        CompanionMode.JUAN_DIEGO -> Icons.Rounded.LocalFlorist
                                    }
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("mode_chip_${mode.name.lowercase()}")
                            )
                        }
                    }

                    if (kidsMode || prefs.kidsOnlyMode) {
                        val kidsAdventurePrompts = if (strings.isEs) {
                            listOf(
                                "🦁 Cuéntame un cuento divertido de la Biblia",
                                "🌈 ¿Cómo puedo ser súper amable hoy?",
                                "👼 Háblame sobre mi Ángel de la Guarda",
                                "🎵 Invéntame una canción alegre de gracias"
                            )
                        } else {
                            listOf(
                                "🦁 Tell me a fun Bible adventure story!",
                                "🌈 How can I be super kind today?",
                                "👼 Tell me about my Guardian Angel!",
                                "🎵 Make up a happy thank-you song!"
                            )
                        }
                        Surface(
                            color = Color(0xFFFFF2B2),
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(2.dp, Color(0xFF2D2A5E)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("converse_kids_cartoon_prompts_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (strings.isEs) "🎨 ¡Toca una pregunta divertida para charlar!" else "🎨 Tap a fun storybook question to chat!",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF2D2A5E)
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(kidsAdventurePrompts) { prompt ->
                                        AssistChip(
                                            onClick = { onSendMessage(prompt) },
                                            label = { Text(prompt) }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Hands-Free Background Listening & Respectful Invocation Prompts Strip
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = continuousListening,
                                onClick = {
                                    if (continuousListening) {
                                        onToggleContinuousListening(false)
                                    } else {
                                        val needed = mutableListOf<String>()
                                        if (ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.RECORD_AUDIO
                                            ) != PackageManager.PERMISSION_GRANTED
                                        ) {
                                            needed.add(Manifest.permission.RECORD_AUDIO)
                                        }
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                            ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.POST_NOTIFICATIONS
                                            ) != PackageManager.PERMISSION_GRANTED
                                        ) {
                                            needed.add(Manifest.permission.POST_NOTIFICATIONS)
                                        }
                                        if (needed.isEmpty()) {
                                            onToggleContinuousListening(true)
                                        } else {
                                            handsFreePermissionsLauncher.launch(needed.toTypedArray())
                                        }
                                    }
                                },
                                label = {
                                    Text(
                                        if (continuousListening) {
                                            if (strings.isEs) "Manos Libres (Pantalla Apagada): Activo" else "Hands-Free (Screen-Off & Headset): On"
                                        } else {
                                            if (strings.isEs) "Manos Libres / Audífonos" else "Hands-Free / Headset"
                                        }
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Hearing,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("converse_hands_free_chip")
                            )
                        }
                        item {
                            val activeOffline = !isOnline || offlineChatMode
                            FilterChip(
                                selected = activeOffline,
                                onClick = { onToggleOfflineChatMode(!offlineChatMode) },
                                label = {
                                    Text(
                                        when {
                                            !isOnline -> if (strings.isEs) "Chat Offline (Activo)" else "Offline AI (Active)"
                                            offlineChatMode -> if (strings.isEs) "IA Instantánea Offline: Sí" else "Instant Offline AI: On"
                                            else -> if (strings.isEs) "Modo IA Offline" else "Offline AI Chat"
                                        }
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.CloudOff,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("converse_offline_chat_chip")
                            )
                        }
                        item {
                            FilterChip(
                                selected = showPrayerStudio,
                                onClick = { showPrayerStudio = true },
                                label = {
                                    Text(if (strings.isEs) "Crear Oración Única" else "Custom Prayer Studio")
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.VolunteerActivism,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("converse_prayer_studio_chip")
                            )
                        }
                        item {
                            FilterChip(
                                selected = showSummonGuide,
                                onClick = { showSummonGuide = !showSummonGuide },
                                label = {
                                    Text(if (strings.isEs) "Frases para Llamarlos" else "Greeting Prompts")
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("converse_summon_guide_chip")
                            )
                        }
                    }

                    AnimatedVisibility(visible = showSummonGuide) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = if (strings.isEs) {
                                        "Di o toca una frase respetuosa para llamar a quien desees:"
                                    } else {
                                        "Say or tap a respectful greeting to invite them anytime:"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                respectfulSummonPrompts.forEach { sp ->
                                    AssistChip(
                                        onClick = {
                                            onSelectMode(sp.mode)
                                            showSummonGuide = false
                                            onSendMessage(if (strings.isEs) sp.promptEs else sp.promptEn)
                                        },
                                        label = {
                                            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                                                Text(
                                                    text = if (strings.isEs) sp.labelEs else sp.labelEn,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                                Text(
                                                    text = "“${if (strings.isEs) sp.promptEs else sp.promptEn}”",
                                                    style = MaterialTheme.typography.bodySmall
                                                )
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Animated Lip-Syncing Character Avatar Stage (32 selectable avatars + live emotions + headset status)
            val latestUserText = remember(messages) {
                messages.lastOrNull { MessageSender.fromName(it.sender) == MessageSender.USER }?.text.orEmpty()
            }
            val latestReplyText = remember(messages) {
                messages.lastOrNull { MessageSender.fromName(it.sender) != MessageSender.USER }?.text.orEmpty()
            }
            LivingCompanionAvatarStage(
                companionMode = companionMode,
                selectedAvatars = prefs.selectedAvatars,
                latestUserText = latestUserText,
                latestReplyText = latestReplyText,
                isSpeaking = speakingId != null,
                subtitleState = subtitleState,
                isListeningVoice = isListeningVoice,
                isHandsFreeActive = continuousListening,
                connectedAudioDeviceLabel = connectedAudioDeviceLabel,
                isEs = strings.isEs,
                onSelectAvatar = onSelectAvatar,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )

            // 54+ Unified Offline Personas Picker (Floating Guides, 9 Kids Friends, 30 Section Liaisons & Extra Companions)
            com.example.ui.components.AllPersonasCompanionPickerCard(
                isEs = strings.isEs,
                isKidsMode = kidsMode || prefs.kidsOnlyMode,
                selectedPersona = selectedUnifiedPersona,
                speakingId = speakingId,
                onSelectPersona = { persona ->
                    selectedUnifiedPersona = persona
                    if (persona == null) latestOfflinePersonaReply = null
                },
                onSpeakPersona = onSpeakMessage,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
            )

            latestOfflinePersonaReply?.let { reply ->
                val p = reply.persona
                val replySpeakId = "offline_persona_reply_${p.id}"
                val isReplySpeaking = speakingId == replySpeakId
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f)),
                    border = BorderStroke(1.5.dp, Color(p.accentHex).copy(alpha = 0.65f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("offline_persona_reply_card")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${p.emoji} ${if (strings.isEs) p.nameEs else p.nameEn} • ${if (strings.isEs) "IA 100% Offline" else "100% Offline AI"}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = {
                                    onSpeakMessage(replySpeakId, reply.fullMessage, p.toVoiceProfile(strings.isEs))
                                },
                                modifier = Modifier.testTag("offline_persona_speak_btn")
                            ) {
                                Icon(
                                    imageVector = if (isReplySpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = if (strings.isEs) "Escuchar respuesta" else "Listen to reply",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            IconButton(
                                onClick = {
                                    onSaveChatToJournal(
                                        "${if (strings.isEs) p.nameEs else p.nameEn} • ${reply.scriptureRef}",
                                        reply.fullMessage,
                                        reply.scriptureRef,
                                        true
                                    )
                                },
                                modifier = Modifier.testTag("offline_persona_save_journal_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.BookmarkAdd,
                                    contentDescription = if (strings.isEs) "Guardar en Diario" else "Save to Journal",
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                        Text(
                            text = reply.fullMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Messages Stream
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (messagesState) {
                    is DataUiState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    is DataUiState.Error -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = messagesState.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }

                    is DataUiState.Success -> {
                        if (messages.isEmpty() && !isAiResponding) {
                            EmptyConverseWelcome(
                                kidsMode = kidsMode,
                                strings = strings,
                                onSelectPrompt = { prompt -> onSendMessage(prompt) }
                            )
                        } else {
                            LazyColumn(
                                state = listState,
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(
                                    start = 16.dp,
                                    end = 16.dp,
                                    top = 16.dp,
                                    bottom = 96.dp
                                ),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(
                                    items = messages,
                                    key = { it.id.ifBlank { "${it.sender}_${it.text.hashCode()}" } }
                                ) { msg ->
                                    ChatBubbleCard(
                                        message = msg,
                                        prefs = prefs,
                                        strings = strings,
                                        speakingId = speakingId,
                                        onSpeak = onSpeakMessage,
                                        onSaveToJournal = onSaveChatToJournal
                                    )
                                }

                                if (isAiResponding) {
                                    item(key = "ai_thinking") {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                                            shape = RoundedCornerShape(20.dp),
                                            modifier = Modifier.fillMaxWidth(0.85f)
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(14.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                CircularProgressIndicator(
                                                    modifier = Modifier.size(18.dp),
                                                    strokeWidth = 2.dp
                                                )
                                                Text(
                                                    text = when (companionMode) {
                                                        CompanionMode.BOTH -> if (strings.isEs) "Jesús y Madre María conversan contigo…" else "Jesus & Mother Mary are conversing with you…"
                                                        CompanionMode.JESUS -> if (strings.isEs) "Jesús está reflexionando contigo…" else "Jesus is reflecting with you…"
                                                        CompanionMode.MARY -> if (strings.isEs) "La Santísima Madre María reflexiona contigo…" else "Holy Mother Mary is reflecting with you…"
                                                        CompanionMode.JUAN_DIEGO -> if (strings.isEs) "San Juan Diego te sonríe y prepara su respuesta…" else "Saint Juan Diego smiles and is replying to you…"
                                                    },
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Status banners (voice listening / errors)
            AnimatedVisibility(visible = isListeningVoice) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.GraphicEq,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (partialTranscript.isBlank()) {
                                strings.listeningVoice
                            } else {
                                "“$partialTranscript”"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onStopVoiceInput) {
                            Text(strings.done)
                        }
                    }
                }
            }

            val bannerError = chatError ?: voiceError ?: micPermissionNotice
            AnimatedVisibility(visible = bannerError != null) {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = bannerError.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(
                            onClick = {
                                onClearChatError()
                                onClearVoiceError()
                                micPermissionNotice = null
                            }
                        ) {
                            Text(strings.dismiss)
                        }
                    }
                }
            }

            // Input & Voice Recognition Bar
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = {
                            if (isListeningVoice) {
                                onStopVoiceInput()
                            } else {
                                val hasMic = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasMic) {
                                    onStartVoiceInput { spokenText ->
                                        inputText = ""
                                        onSendMessage(spokenText)
                                    }
                                } else {
                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        },
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = if (isListeningVoice) {
                                MaterialTheme.colorScheme.errorContainer
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer
                            },
                            contentColor = if (isListeningVoice) {
                                MaterialTheme.colorScheme.onErrorContainer
                            } else {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            }
                        ),
                        modifier = Modifier.testTag("voice_mic_button")
                    ) {
                        Icon(
                            imageVector = if (isListeningVoice) Icons.Rounded.MicOff else Icons.Rounded.Mic,
                            contentDescription = if (isListeningVoice) {
                                if (strings.isEs) "Detener voz" else "Stop voice recognition"
                            } else {
                                if (strings.isEs) "Hablar por micrófono" else "Speak by voice"
                            }
                        )
                    }

                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = {
                            Text(
                                text = if (kidsMode) strings.askPlaceholderKids else strings.askPlaceholderAdult,
                                maxLines = 1
                            )
                        },
                        maxLines = 4,
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chat_message_input")
                    )

                    IconButton(
                        onClick = {
                            val toSend = inputText.trim()
                            if (toSend.isNotEmpty()) {
                                inputText = ""
                                val activePersona = selectedUnifiedPersona
                                if (activePersona != null) {
                                    val offlineReply = com.example.data.ai.OfflineCompanionAiPersonaEngine.generateReply(
                                        persona = activePersona,
                                        userPrompt = toSend,
                                        language = prefs.language,
                                        isKidsMode = kidsMode || prefs.kidsOnlyMode
                                    )
                                    latestOfflinePersonaReply = offlineReply
                                    if (autoSpeakReplies) {
                                        onSpeakMessage(
                                            "offline_persona_reply_${activePersona.id}",
                                            offlineReply.fullMessage,
                                            activePersona.toVoiceProfile(strings.isEs)
                                        )
                                    }
                                }
                                onSendMessage(toSend)
                            }
                        },
                        enabled = inputText.isNotBlank() && !isAiResponding,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("send_chat_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = if (strings.isEs) "Enviar mensaje" else "Send message"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyConverseWelcome(
    kidsMode: Boolean,
    strings: AppStrings,
    onSelectPrompt: (String) -> Unit
) {
    val prompts = when {
        kidsMode && strings.isEs -> kidsStartersEs
        kidsMode -> kidsStartersEn
        strings.isEs -> adultStartersEs
        else -> adultStartersEn
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (kidsMode) strings.emptyChatTitleKids else strings.emptyChatTitleAdult,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (kidsMode) strings.emptyChatBodyKids else strings.emptyChatBodyAdult,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            Text(
                text = strings.tryAsking,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(prompts) { prompt ->
            AssistChip(
                onClick = { onSelectPrompt(prompt) },
                label = {
                    Text(
                        text = prompt,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item { Spacer(Modifier.height(72.dp)) }
    }
}

@Composable
private fun ChatBubbleCard(
    message: ChatMessageRecord,
    prefs: UserPreferencesState,
    strings: AppStrings,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onSaveToJournal: (title: String, content: String, scriptureRef: String?, isPrayer: Boolean) -> Unit
) {
    val sender = MessageSender.fromName(message.sender)
    val isUser = sender == MessageSender.USER
    val isMary = sender == MessageSender.MARY
    val isJuanDiego = sender == MessageSender.JUAN_DIEGO
    val audioId = "chat_${message.id.ifBlank { message.text.hashCode().toString() }}"
    val isSpeaking = speakingId == audioId
    var savedToJournal by remember(message.id, message.text) { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        if (isUser) {
            Surface(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(
                    topStart = 22.dp,
                    topEnd = 22.dp,
                    bottomStart = 22.dp,
                    bottomEnd = 6.dp
                ),
                modifier = Modifier.widthIn(max = 320.dp)
            ) {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                )
            }
        } else {
            val accentColor = when {
                isMary -> RoseMary
                isJuanDiego -> OliveSage
                else -> CandleGold
            }
            val badgeBg = when {
                isMary -> RoseMarySoft
                isJuanDiego -> OliveSageSoft
                else -> CandleGoldLight
            }
            val voiceProfile: VoiceProfile = when {
                isMary -> VoiceProfile.Mary(prefs.maryVoice)
                isJuanDiego -> VoiceProfile.Saint(
                    signature = SaintVoiceCatalog.forSaint("saint_juan_diego"),
                    saintName = if (strings.isEs) "San Juan Diego" else "Saint Juan Diego"
                )
                else -> VoiceProfile.Jesus(prefs.jesusVoice)
            }
            val voiceTag = if (strings.isEs) voiceProfile.voiceTagEs else voiceProfile.voiceTagEn

            Card(
                shape = RoundedCornerShape(
                    topStart = 6.dp,
                    topEnd = 22.dp,
                    bottomStart = 22.dp,
                    bottomEnd = 22.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(1.dp, accentColor.copy(alpha = 0.35f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier.fillMaxWidth(0.92f)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(badgeBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = when {
                                        isMary -> Icons.Rounded.Spa
                                        isJuanDiego -> Icons.Rounded.LocalFlorist
                                        else -> Icons.Rounded.WbSunny
                                    },
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = strings.senderName(sender),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = accentColor
                                )
                                Text(
                                    text = voiceTag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    val senderTitle = strings.senderName(sender)
                                    val looksLikePrayer = message.text.contains("Amen", ignoreCase = true) ||
                                        message.text.contains("Amén", ignoreCase = true)
                                    val titlePrefix = if (looksLikePrayer) {
                                        if (strings.isEs) "Oración con $senderTitle" else "Prayer with $senderTitle"
                                    } else {
                                        if (strings.isEs) "Palabra de $senderTitle" else "Word from $senderTitle"
                                    }
                                    onSaveToJournal(
                                        titlePrefix,
                                        message.text,
                                        message.scriptureRef,
                                        looksLikePrayer
                                    )
                                    savedToJournal = true
                                },
                                modifier = Modifier.testTag("chat_save_journal_${message.id.ifBlank { message.text.hashCode().toString() }}")
                            ) {
                                Icon(
                                    imageVector = if (savedToJournal) Icons.Rounded.BookmarkAdded else Icons.Rounded.BookmarkAdd,
                                    contentDescription = if (strings.isEs) "Guardar en Diario" else "Save to Journal",
                                    tint = accentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            IconButton(
                                onClick = { onSpeak(audioId, message.text, voiceProfile) }
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = if (isSpeaking) strings.stop else strings.listen,
                                    tint = accentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = message.text,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (!message.scriptureRef.isNullOrBlank()) {
                        Surface(
                            color = badgeBg.copy(alpha = 0.72f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MenuBook,
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = message.scriptureRef,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accentColor
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

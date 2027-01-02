package com.example.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.ChildCare
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudUpload
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.BuildConfig
import com.example.R
import com.example.auth.AuthScreen
import com.example.auth.signOutUser
import com.example.data.ai.SpiritualAiService
import com.example.data.model.AppFeatureModule
import com.example.data.model.AppLanguage
import com.example.data.model.BookmarkType
import com.example.data.model.JournalCategory
import com.example.data.model.JournalMood
import com.example.data.model.UserPreferencesState
import com.example.data.offline.AppStrings
import com.example.data.repository.LocalSacredLightRepository
import com.example.data.repository.PreferencesRepository
import com.example.data.repository.SacredLightRepository
import com.example.media.AudioCompanionManager
import com.example.media.HandsFreeCompanionService
import com.example.media.SacredMusicEngine
import com.example.notifications.DailyReminderScheduler
import com.example.ui.components.LiveSubtitlesAndSignOverlay
import com.example.ui.components.OnboardingTutorialOverlay
import com.example.ui.components.StudioPreferencesSheet
import com.example.ui.components.WhatsNewUpdateDialog
import com.example.ui.screens.ConverseScreen
import com.example.ui.screens.JournalDraftPrefill
import com.example.ui.screens.JournalScreen
import com.example.ui.screens.KidsStoriesScreen
import com.example.ui.screens.TodayScreen
import com.example.ui.screens.TreasuryScreen
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.CandleGoldGlow
import com.example.ui.theme.CandleGoldPill
import com.example.ui.theme.MarianIndigo
import com.example.ui.theme.SacredLightTheme
import com.example.ui.theme.SanctuaryBorderGold
import com.example.ui.theme.SanctuaryNavyDeep
import com.example.util.AppUpdateAndSupportHelper
import com.example.viewmodel.DataUiState
import com.example.viewmodel.SacredLightViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

private enum class SacredDestination(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
) {
    TODAY(Icons.Rounded.WbSunny, Icons.Outlined.WbSunny, "nav_today"),
    CONVERSE(Icons.Rounded.Forum, Icons.Outlined.Forum, "nav_converse"),
    TREASURY(Icons.Rounded.AutoStories, Icons.Outlined.AutoStories, "nav_treasury"),
    KIDS(Icons.Rounded.ChildCare, Icons.Outlined.ChildCare, "nav_kids"),
    JOURNAL(Icons.Rounded.EditNote, Icons.Outlined.EditNote, "nav_journal"),
    SETTINGS(Icons.Rounded.Tune, Icons.Outlined.Tune, "nav_settings");

    fun label(strings: AppStrings): String = when (this) {
        TODAY -> strings.navToday
        CONVERSE -> strings.navConverse
        TREASURY -> strings.navTreasury
        KIDS -> strings.navKids
        JOURNAL -> strings.navJournal
        SETTINGS -> if (strings.isEs) "Ajustes" else "Settings"
    }

    val guideSectionKey: String
        get() = when (this) {
            TODAY -> "today"
            CONVERSE -> "converse"
            TREASURY -> "treasury"
            KIDS -> "kids"
            JOURNAL -> "journal"
            SETTINGS -> "settings"
        }
}

@Composable
fun SacredLightApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val rootPrefsRepo = remember(context) { PreferencesRepository(context.applicationContext) }
    var rootPrefsLoaded by remember { mutableStateOf(false) }
    var rootPrefs by remember { mutableStateOf(UserPreferencesState()) }

    LaunchedEffect(rootPrefsRepo) {
        rootPrefsRepo.preferencesFlow.collect { loaded ->
            rootPrefs = loaded
            rootPrefsLoaded = true
        }
    }

    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    var showOptionalAuthScreen by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
            if (auth.currentUser != null) {
                showOptionalAuthScreen = false
            }
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val isKidsCartoonActive = rootPrefs.kidsMode || rootPrefs.kidsOnlyMode
    SacredLightTheme(
        themeStyle = rootPrefs.themeStyle,
        guiLayout = rootPrefs.guiLayout,
        kidsCartoonMode = isKidsCartoonActive
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            val sessionKey = currentUser?.uid ?: "local_guest"
            key(sessionKey) {
                AuthenticatedSacredLightShell(
                    currentUserId = currentUser?.uid,
                    onSignedOut = { currentUser = null },
                    onRequestSignIn = { showOptionalAuthScreen = true }
                )
            }

            if (showOptionalAuthScreen && currentUser == null) {
                AuthScreen(
                    onAuthSuccess = {
                        currentUser = Firebase.auth.currentUser
                        showOptionalAuthScreen = false
                    },
                    onContinueWithoutSignIn = { showOptionalAuthScreen = false }
                )
            }

            // Show initial installation welcome tutorial immediately upon first launch
            if (rootPrefsLoaded && rootPrefs.shouldShowInitialTutorial) {
                OnboardingTutorialOverlay(
                    initialPrefs = rootPrefs,
                    onSkip = {
                        scope.launch { rootPrefsRepo.setOnboardingCompleted(true, BuildConfig.VERSION_CODE) }
                    },
                    onComplete = { lang, ageGroup, kidsOnly, subtitles, signLang, reminderOn, remHour, remMin ->
                        scope.launch {
                            rootPrefsRepo.setLanguage(lang)
                            rootPrefsRepo.setUserAgeGroup(ageGroup)
                            rootPrefsRepo.setKidsOnlyMode(kidsOnly)
                            rootPrefsRepo.setSubtitlesEnabled(subtitles)
                            rootPrefsRepo.setSignLanguageEnabled(signLang)
                            rootPrefsRepo.setDailyReminder(reminderOn, remHour, remMin)
                            rootPrefsRepo.setOnboardingCompleted(true, BuildConfig.VERSION_CODE)
                        }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AuthenticatedSacredLightShell(
    currentUserId: String?,
    onSignedOut: () -> Unit,
    onRequestSignIn: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val sessionKey = currentUserId ?: "local_guest"

    val viewModel: SacredLightViewModel = viewModel(
        key = sessionKey,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val repo = if (currentUserId != null) {
                    val databaseId = app.getString(R.string.firestore_database_id)
                    val db = FirebaseFirestore.getInstance(databaseId)
                    SacredLightRepository(db)
                } else {
                    LocalSacredLightRepository(app)
                }
                SacredLightViewModel(
                    repository = repo,
                    preferencesRepository = PreferencesRepository(app),
                    aiService = SpiritualAiService(),
                    currentUserId = sessionKey,
                    appContext = app
                )
            }
        }
    )

    val audioManager = remember(context) { AudioCompanionManager(context) }
    DisposableEffect(audioManager) {
        onDispose {
            SacredMusicEngine.stop()
            com.example.data.network.OfflineRealMusicAudioRepository.stopRealAudio()
            audioManager.release()
        }
    }

    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val isPreferencesLoaded by viewModel.isPreferencesLoaded.collectAsStateWithLifecycle()
    val strings = remember(prefs.language) { AppStrings(prefs.language) }

    val devotional by viewModel.currentDevotional.collectAsStateWithLifecycle()
    val isGeneratingDevotional by viewModel.isGeneratingDevotional.collectAsStateWithLifecycle()
    val devotionalError by viewModel.devotionalError.collectAsStateWithLifecycle()

    val companionMode by viewModel.companionMode.collectAsStateWithLifecycle()
    val chatMessagesState by viewModel.chatMessagesState.collectAsStateWithLifecycle()
    val isAiResponding by viewModel.isAiResponding.collectAsStateWithLifecycle()
    val chatError by viewModel.chatError.collectAsStateWithLifecycle()
    val latestSpokenTurns by viewModel.latestSpokenTurns.collectAsStateWithLifecycle()

    val journalState by viewModel.journalState.collectAsStateWithLifecycle()
    val bookmarksState by viewModel.bookmarksState.collectAsStateWithLifecycle()
    val journalFeedback by viewModel.journalFeedback.collectAsStateWithLifecycle()
    val earnedVirtues by viewModel.earnedVirtues.collectAsStateWithLifecycle()

    val speakingId by audioManager.speakingId.collectAsStateWithLifecycle()
    val subtitleState by audioManager.subtitleState.collectAsStateWithLifecycle()
    val isListeningVoice by audioManager.isListening.collectAsStateWithLifecycle()
    val partialTranscript by audioManager.partialTranscript.collectAsStateWithLifecycle()
    val voiceError by audioManager.voiceError.collectAsStateWithLifecycle()
    val connectedAudioDeviceLabel by audioManager.connectedAudioDeviceLabel.collectAsStateWithLifecycle()
    val isOnline by remember(context) {
        AppUpdateAndSupportHelper.observeOnlineStatus(context.applicationContext)
    }.collectAsStateWithLifecycle(initialValue = false)
    val offlineChatMode by viewModel.offlineChatMode.collectAsStateWithLifecycle()

    LaunchedEffect(isOnline) {
        viewModel.updateOnlineStatus(isOnline)
    }

    LaunchedEffect(prefs.signLanguageEnabled) {
        audioManager.setSignLanguageSyncMode(prefs.signLanguageEnabled)
    }

    var currentDestination by remember { mutableStateOf(SacredDestination.TODAY) }
    var requestedTreasuryTab by remember { mutableStateOf<Int?>(null) }
    var requestedCommunitySubTab by remember { mutableStateOf<Int?>(null) }
    var requestedKidsTab by remember { mutableStateOf<Int?>(null) }
    var pendingJournalDraft by remember { mutableStateOf<JournalDraftPrefill?>(null) }
    var showSignOutDialog by remember { mutableStateOf(false) }
    var showStudioSheet by remember { mutableStateOf(false) }
    var showOnboardingReplay by remember { mutableStateOf(false) }
    var showWhatsNewManual by remember { mutableStateOf(false) }
    var dismissedOnlineUpdateBanner by remember { mutableStateOf(false) }

    val visibleDestinations = remember(prefs.kidsOnlyMode, prefs.disabledFeatures) {
        if (prefs.kidsOnlyMode) {
            listOf(SacredDestination.KIDS, SacredDestination.CONVERSE, SacredDestination.TODAY, SacredDestination.SETTINGS)
        } else {
            SacredDestination.entries.filter { dest ->
                when (dest) {
                    SacredDestination.TODAY, SacredDestination.TREASURY, SacredDestination.SETTINGS -> true
                    SacredDestination.CONVERSE -> prefs.isFeatureEnabled(AppFeatureModule.CONVERSE_AI)
                    SacredDestination.KIDS -> prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN) ||
                        prefs.isFeatureEnabled(AppFeatureModule.HOMESCHOOL) ||
                        prefs.isFeatureEnabled(AppFeatureModule.ARCADE_GAMES)
                    SacredDestination.JOURNAL -> prefs.isFeatureEnabled(AppFeatureModule.JOURNAL)
                }
            }
        }
    }

    remember(context) { com.example.data.repository.FloatingGuideAndParentalStore.load(context) }
    val floatingGuideState by com.example.data.repository.FloatingGuideAndParentalStore.state.collectAsStateWithLifecycle()

    LaunchedEffect(prefs.kidsOnlyMode, visibleDestinations) {
        if (currentDestination !in visibleDestinations) {
            currentDestination = if (prefs.kidsOnlyMode) SacredDestination.KIDS else SacredDestination.TODAY
        }
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val serviceStopSignal by HandsFreeCompanionService.stopSignalCounter.collectAsStateWithLifecycle()

    LaunchedEffect(serviceStopSignal) {
        if (serviceStopSignal > 0 && prefs.continuousListeningEnabled) {
            audioManager.setContinuousListening(false)
            viewModel.toggleContinuousListening(false)
        }
    }

    LaunchedEffect(prefs.language) {
        audioManager.setLanguage(prefs.language)
    }

    LaunchedEffect(prefs.customVoiceOverrides) {
        audioManager.updateCustomVoiceOverrides(prefs.customVoiceOverrides)
    }

    LaunchedEffect(prefs.jesusVoice, prefs.maryVoice) {
        audioManager.updateVoicePresets(prefs.jesusVoice, prefs.maryVoice)
    }

    LaunchedEffect(
        prefs.dailyReminderEnabled,
        prefs.dailyReminderHour,
        prefs.dailyReminderMinute,
        prefs.language
    ) {
        if (prefs.dailyReminderEnabled) {
            DailyReminderScheduler.scheduleDailyReminder(
                context = context,
                hour = prefs.dailyReminderHour,
                minute = prefs.dailyReminderMinute,
                isSpanish = prefs.language == AppLanguage.SPANISH
            )
        } else {
            DailyReminderScheduler.cancelDailyReminder(context)
        }
    }

    LaunchedEffect(prefs.continuousListeningEnabled, prefs.language) {
        if (prefs.continuousListeningEnabled) {
            val hasMic = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED
            if (hasMic) {
                HandsFreeCompanionService.start(context, prefs.language == AppLanguage.SPANISH)
                audioManager.setContinuousListening(
                    enabled = true,
                    language = prefs.language,
                    onFinalTranscript = { spoken ->
                        currentDestination = SacredDestination.CONVERSE
                        viewModel.handleSpokenVoiceInput(spoken)
                    }
                )
            } else {
                viewModel.toggleContinuousListening(false)
            }
        } else {
            audioManager.setContinuousListening(false)
            HandsFreeCompanionService.stop(context)
        }
    }

    LaunchedEffect(latestSpokenTurns) {
        val turns = latestSpokenTurns
        if (!turns.isNullOrEmpty()) {
            audioManager.speakTurnSequence(
                turns = turns,
                jesusPreset = prefs.jesusVoice,
                maryPreset = prefs.maryVoice,
                language = prefs.language,
                onSequenceFinished = {
                    if (prefs.continuousListeningEnabled) {
                        audioManager.resumeContinuousListeningAfterReply()
                    }
                }
            )
            viewModel.consumeLatestSpokenTurns()
        }
    }

    LaunchedEffect(journalFeedback) {
        val msg = journalFeedback
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearJournalFeedback()
        }
    }

    val homeDestination = if (prefs.kidsOnlyMode) SacredDestination.KIDS else SacredDestination.TODAY
    if (currentDestination != homeDestination) {
        BackHandler {
            audioManager.stopSpeaking()
            currentDestination = homeDestination
        }
    }

    if (showSignOutDialog) {
        AlertDialog(
            onDismissRequest = { showSignOutDialog = false },
            title = {
                Text(
                    if (strings.isEs) "¿Cerrar sesión en Luz Sagrada?" else "Sign out of Sacred Light?"
                )
            },
            text = {
                Text(
                    if (strings.isEs) {
                        "Tu diario espiritual, favoritos y conversaciones siguen guardados de forma segura en tu cuenta de Google."
                    } else {
                        "Your spiritual journal, bookmarks, and conversations remain safely saved in your Google account."
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showSignOutDialog = false
                        audioManager.setContinuousListening(false)
                        HandsFreeCompanionService.stop(context)
                        audioManager.stopSpeaking()
                        audioManager.stopVoiceRecognition()
                        signOutUser(
                            credentialManager = credentialManager,
                            scope = scope,
                            onSignOutComplete = onSignedOut
                        )
                    }
                ) {
                    Text(strings.signOut)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSignOutDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    if (showStudioSheet) {
        StudioPreferencesSheet(
            prefs = prefs,
            speakingId = speakingId,
            onDismiss = { showStudioSheet = false },
            onSelectLanguage = { viewModel.setLanguage(it) },
            onSelectTranslation = { viewModel.setTranslation(it) },
            onSelectInterpretation = { viewModel.setInterpretationLens(it) },
            onSelectJesusVoice = { viewModel.setJesusVoice(it) },
            onSelectMaryVoice = { viewModel.setMaryVoice(it) },
            onToggleSubtitles = { viewModel.toggleSubtitles(it) },
            onToggleSignLanguage = { viewModel.toggleSignLanguage(it) },
            onSelectSignLanguageAvatar = { viewModel.setSignLanguageAvatar(it) },
            onToggleAutoSpeak = { viewModel.toggleAutoSpeak(it) },
            onToggleContinuousListening = { viewModel.toggleContinuousListening(it) },
            onToggleKidsMode = { viewModel.toggleKidsMode(it) },
            onToggleKidsOnlyMode = { enabled ->
                viewModel.setKidsOnlyMode(enabled)
                if (enabled) {
                    currentDestination = SacredDestination.KIDS
                }
            },
            onSelectAgeGroup = { viewModel.setUserAgeGroup(it) },
            onSetDailyReminder = { enabled, hour, minute ->
                viewModel.setDailyReminder(enabled, hour, minute)
            },
            availableDeviceVoices = audioManager.availableVoicesFor(prefs.language),
            onSetCustomVoiceOverride = { charKey, lang, voiceId ->
                viewModel.setCustomVoiceOverride(charKey, lang, voiceId)
            },
            isOnline = isOnline,
            onToggleAutoCheckUpdates = { viewModel.setAutoCheckUpdatesOnline(it) },
            onToggleAutoUpdate = { viewModel.setAutoUpdateEnabled(it) },
            onOpenWhatsNew = { showWhatsNewManual = true },
            onSelectThemeStyle = { viewModel.setThemeStyle(it) },
            onSelectGuiLayout = { viewModel.setGuiLayout(it) },
            onToggleFeatureModule = { featureId, enabled ->
                viewModel.setFeatureEnabled(featureId, enabled)
            },
            onApplyCustomizationPreset = { preset ->
                viewModel.applyCustomizationPreset(preset)
            },
            onToggleShowSectionLiaisons = { enabled ->
                viewModel.setShowSectionLiaisons(enabled)
            },
            onToggleLiaison = { liaisonId, enabled ->
                viewModel.setLiaisonEnabled(liaisonId, enabled)
            },
            onReplayTutorial = { showOnboardingReplay = true },
            onPreviewVoice = { id, text, profile, lang ->
                audioManager.speak(id, text, profile, lang)
            }
        )
    }

    val bookmarks = (bookmarksState as? DataUiState.Success)?.data.orEmpty()
    val isDevotionalSaved = bookmarks.any {
        it.itemId == devotional.id && it.itemType == BookmarkType.DEVOTIONAL.name
    }

    val isKidsCartoon = prefs.kidsMode || prefs.kidsOnlyMode
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp
        val isShortLandscape = maxHeight < 480.dp && maxWidth > maxHeight

        if (isKidsCartoon) {
            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                drawRect(color = Color(0xFFFFF9E6))
                val step = 64.dp.toPx()
                val colors = listOf(
                    Color(0x2E38BDF8),
                    Color(0x29FF5E7E),
                    Color(0x36FFB703),
                    Color(0x2934D399)
                )
                var row = 0
                var y = step / 2f
                while (y < size.height + step) {
                    var col = 0
                    var x = if (row % 2 == 0) step / 2f else step
                    while (x < size.width + step) {
                        val c = colors[(row + col) % colors.size]
                        drawCircle(
                            color = c,
                            radius = (6 + ((row + col) % 3) * 2).dp.toPx(),
                            center = androidx.compose.ui.geometry.Offset(x, y)
                        )
                        x += step
                        col++
                    }
                    y += step
                    row++
                }
            }
        }

        Scaffold(
            containerColor = if (isKidsCartoon) Color.Transparent else MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                    expandedHeight = if (isShortLandscape) 48.dp else TopAppBarDefaults.TopAppBarExpandedHeight,
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(if (isShortLandscape) 6.dp else 10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color.White,
                                border = BorderStroke(1.5.dp, CandleGoldBright),
                                shadowElevation = 2.dp,
                                modifier = Modifier.size(if (isShortLandscape) 30.dp else 38.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_app_icon_fg_1798035479590),
                                    contentDescription = strings.appName,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                )
                            }
                            Column {
                                Text(
                                    text = if (isKidsCartoon) "✨ ${strings.appName} Kids" else strings.appName,
                                    style = if (isShortLandscape) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (isKidsCartoon) Color(0xFF241E4E) else MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (!isShortLandscape) {
                                    Text(
                                        text = when {
                                            prefs.kidsOnlyMode -> if (strings.isEs) "🌈 v${BuildConfig.VERSION_NAME} • Aventura Niños" else "🌈 v${BuildConfig.VERSION_NAME} • Kids Adventure"
                                            prefs.kidsMode -> if (strings.isEs) "🎨 v${BuildConfig.VERSION_NAME} • Modo Caricatura" else "🎨 v${BuildConfig.VERSION_NAME} • Kids Cartoon Mode"
                                            else -> "v${BuildConfig.VERSION_NAME} • ${prefs.activeTranslation.shortCode}"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isKidsCartoon) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isKidsCartoon) Color(0xFFFF5E7E) else MaterialTheme.colorScheme.secondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.testTag("topbar_version_label")
                                    )
                                }
                            }
                        }
                    },
                    actions = {
                        TextButton(
                            onClick = {
                                val nextLang = if (prefs.language == AppLanguage.ENGLISH) {
                                    AppLanguage.SPANISH
                                } else {
                                    AppLanguage.ENGLISH
                                }
                                viewModel.setLanguage(nextLang)
                            },
                            modifier = Modifier.testTag("topbar_language_toggle")
                        ) {
                            Text(
                                text = if (prefs.language == AppLanguage.SPANISH) "ES" else "EN",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        if (prefs.kidsOnlyMode) {
                            FilterChip(
                                selected = true,
                                onClick = { viewModel.setKidsOnlyMode(false) },
                                label = {
                                    Text(if (strings.isEs) "Completa" else "Full App")
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.ChildCare,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("topbar_switch_full_app_chip")
                            )
                        } else {
                            FilterChip(
                                selected = prefs.kidsMode,
                                onClick = { viewModel.toggleKidsMode(!prefs.kidsMode) },
                                label = {
                                    Text(
                                        text = if (prefs.kidsMode) strings.kidsModeOn else strings.kidsModeOff
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.ChildCare,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("topbar_kids_mode_chip")
                            )
                        }
                        IconButton(
                            onClick = { showStudioSheet = true },
                            modifier = Modifier.testTag("topbar_studio_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Tune,
                                contentDescription = strings.studioAndAccess,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (currentUserId != null) {
                            IconButton(
                                onClick = { showSignOutDialog = true },
                                modifier = Modifier.testTag("sign_out_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.Logout,
                                    contentDescription = strings.signOut,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        } else {
                            IconButton(
                                onClick = onRequestSignIn,
                                modifier = Modifier.testTag("optional_sign_in_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CloudUpload,
                                    contentDescription = if (strings.isEs) "Respaldo opcional en la nube" else "Optional cloud sync sign-in",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = if (isKidsCartoon) Color(0xFFFFF3C4) else MaterialTheme.colorScheme.background
                    )
                )
            },
            bottomBar = {
                if (!useRail) {
                    Column {
                        HorizontalDivider(
                            thickness = if (isKidsCartoon) 3.dp else 1.dp,
                            color = if (isKidsCartoon) Color(0xFF2D2A5E) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.75f)
                        )
                        NavigationBar(
                            containerColor = if (isKidsCartoon) Color(0xFFE0F5FF) else MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp
                        ) {
                            visibleDestinations.forEach { dest ->
                                val selected = currentDestination == dest
                                val destLabel = dest.label(strings)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { currentDestination = dest },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = destLabel
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = destLabel,
                                            maxLines = 1,
                                            fontWeight = if (selected || isKidsCartoon) FontWeight.Bold else FontWeight.Medium
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = if (isKidsCartoon) Color.White else MarianIndigo,
                                        selectedTextColor = if (isKidsCartoon) Color(0xFFFF5E7E) else MaterialTheme.colorScheme.primary,
                                        indicatorColor = if (isKidsCartoon) Color(0xFFFF5E7E) else CandleGoldPill.copy(alpha = 0.78f),
                                        unselectedIconColor = if (isKidsCartoon) Color(0xFF2D2A5E) else MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = if (isKidsCartoon) Color(0xFF2D2A5E) else MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(dest.tag)
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = if (isKidsCartoon) Color(0xFF4F46E5) else SanctuaryNavyDeep,
                        contentColor = Color.White,
                        header = {
                            Surface(
                                shape = CircleShape,
                                color = Color.White,
                                border = BorderStroke(if (isKidsCartoon) 3.dp else 2.dp, if (isKidsCartoon) Color(0xFFFFB703) else CandleGoldBright),
                                modifier = Modifier
                                    .padding(top = 10.dp, bottom = 6.dp)
                                    .size(44.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_app_icon_fg_1798035479590),
                                    contentDescription = strings.appName,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                )
                            }
                        }
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(top = 8.dp)
                        ) {
                            visibleDestinations.forEach { dest ->
                                val selected = currentDestination == dest
                                val destLabel = dest.label(strings)
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { currentDestination = dest },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = destLabel
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = destLabel,
                                            maxLines = 1,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                        )
                                    },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = if (isKidsCartoon) Color(0xFF241E4E) else CandleGoldGlow,
                                        selectedTextColor = if (isKidsCartoon) Color(0xFFFFE066) else CandleGoldGlow,
                                        indicatorColor = if (isKidsCartoon) Color(0xFFFFB703) else CandleGold.copy(alpha = 0.28f),
                                        unselectedIconColor = if (isKidsCartoon) Color.White else Color(0xFFD5DFEE),
                                        unselectedTextColor = if (isKidsCartoon) Color(0xFFE0F5FF) else Color(0xFFC5D3E8)
                                    ),
                                    modifier = Modifier.testTag(dest.tag)
                                )
                            }
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f).fillMaxSize()) {
                    if (isKidsCartoon && currentDestination != SacredDestination.KIDS) {
                        Surface(
                            color = Color(0xFFFFE4EC),
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(2.5.dp, Color(0xFF2D2A5E)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                .testTag("kids_cartoon_mode_active_banner")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (strings.isEs) {
                                        "🌈 Modo Niños Activo • ¡Películas, Juegos, Cantos y Retos!"
                                    } else {
                                        "🌈 Kids Adventure Mode • Movies, Games, Sing-Alongs & Quizzes!"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF241E4E),
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(
                                    onClick = { currentDestination = SacredDestination.KIDS },
                                    modifier = Modifier.testTag("kids_banner_jump_garden_btn")
                                ) {
                                    Text(
                                        text = if (strings.isEs) "Ir al Jardín 🎈" else "Kids Garden 🎈",
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFFFF5E7E)
                                    )
                                }
                            }
                        }
                    }
                    if (isKidsCartoon && floatingGuideState.isInBedtimeQuietHours()) {
                        Surface(
                            color = Color(0xFF1A237E),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.5.dp, Color(0xFFFFD54F)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                                .testTag("kids_bedtime_quiet_hours_banner")
                        ) {
                            Text(
                                text = if (strings.isEs) {
                                    "🌙 Horario Nocturno Activo (${floatingGuideState.bedtimeStartHour}:00–${floatingGuideState.bedtimeEndHour}:00) • ¡Es hora de una oración tranquila y dormir!"
                                } else {
                                    "🌙 Bedtime Quiet Hours (${floatingGuideState.bedtimeStartHour}:00–${floatingGuideState.bedtimeEndHour}:00) • Time for a gentle bedtime prayer & sweet rest!"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFFFF8E1),
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                    if (isOnline && (prefs.autoCheckUpdatesOnline || prefs.autoUpdateEnabled) && !dismissedOnlineUpdateBanner) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                .testTag("online_update_banner")
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SystemUpdate,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = if (strings.isEs) {
                                        if (prefs.autoUpdateEnabled) "Auto-Actualización Google Play • v${BuildConfig.VERSION_NAME}"
                                        else "En línea • Verifica nueva versión en Play"
                                    } else {
                                        if (prefs.autoUpdateEnabled) "Google Play Auto-Update Ready • v${BuildConfig.VERSION_NAME}"
                                        else "Online • Check Google Play for updates"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(
                                    onClick = { showWhatsNewManual = true },
                                    modifier = Modifier.testTag("online_banner_whats_new_action")
                                ) {
                                    Text(if (strings.isEs) "Novedades" else "New")
                                }
                                TextButton(
                                    onClick = {
                                        AppUpdateAndSupportHelper.openPlayStoreUpdatePage(context, strings.isEs)
                                    },
                                    modifier = Modifier.testTag("online_update_banner_action")
                                ) {
                                    Text(if (strings.isEs) "Actualizar" else "Update")
                                }
                                IconButton(
                                    onClick = { dismissedOnlineUpdateBanner = true },
                                    modifier = Modifier.testTag("online_update_banner_dismiss")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = if (strings.isEs) "Cerrar aviso" else "Dismiss update banner",
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (currentDestination) {
                        SacredDestination.TODAY -> TodayScreen(
                            devotional = devotional,
                            prefs = prefs,
                            strings = strings,
                            isGeneratingDevotional = isGeneratingDevotional,
                            devotionalError = devotionalError,
                            isBookmarked = isDevotionalSaved,
                            speakingId = speakingId,
                            onSpeak = { id, text, profile ->
                                audioManager.speak(id, text, profile, prefs.language)
                            },
                            onNextOfflineDevotional = { viewModel.nextOfflineDevotional() },
                            onGenerateAiDevotional = { theme -> viewModel.generateAiDevotional(theme) },
                            onToggleBookmark = {
                                viewModel.toggleBookmark(
                                    itemId = devotional.id,
                                    itemType = BookmarkType.DEVOTIONAL,
                                    title = devotional.title,
                                    subtitle = devotional.scriptureReference
                                )
                            },
                            onReflectInJournal = { ref, title ->
                                pendingJournalDraft = JournalDraftPrefill(title = title, scriptureRef = ref)
                                currentDestination = SacredDestination.JOURNAL
                            },
                            onOpenConverse = { currentDestination = SacredDestination.CONVERSE },
                            onOpenKidsStories = {
                                requestedKidsTab = 0
                                currentDestination = SacredDestination.KIDS
                            },
                            onOpenKidsTab = { tabIdx ->
                                requestedKidsTab = tabIdx
                                currentDestination = SacredDestination.KIDS
                            },
                            onOpenHomeschoolAcademy = {
                                requestedKidsTab = 3
                                currentDestination = SacredDestination.KIDS
                            },
                            onOpenTreasuryTab = { tabIndex ->
                                requestedTreasuryTab = tabIndex
                                currentDestination = SacredDestination.TREASURY
                            },
                            onOpenStudio = { showStudioSheet = true },
                            onSwitchKidsOnlyMode = { enabled ->
                                viewModel.setKidsOnlyMode(enabled)
                                if (enabled) {
                                    currentDestination = SacredDestination.KIDS
                                }
                            },
                            onAskCompanionPrompt = { prompt ->
                                currentDestination = SacredDestination.CONVERSE
                                viewModel.handleSpokenVoiceInput(prompt)
                            },
                            modifier = Modifier.fillMaxSize()
                        )

                        SacredDestination.CONVERSE -> ConverseScreen(
                            messagesState = chatMessagesState,
                            companionMode = companionMode,
                            prefs = prefs,
                            strings = strings,
                            isAiResponding = isAiResponding,
                            chatError = chatError,
                            speakingId = speakingId,
                            subtitleState = subtitleState,
                            isListeningVoice = isListeningVoice,
                            partialTranscript = partialTranscript,
                            voiceError = voiceError,
                            connectedAudioDeviceLabel = connectedAudioDeviceLabel,
                            isOnline = isOnline,
                            offlineChatMode = offlineChatMode,
                            onSelectMode = { viewModel.setCompanionMode(it) },
                            onSelectAvatar = { slotKey, avatarId ->
                                viewModel.setSelectedAvatar(slotKey, avatarId)
                            },
                            onToggleOfflineChatMode = { viewModel.setOfflineChatMode(it) },
                            onToggleAutoSpeak = { viewModel.toggleAutoSpeak(it) },
                            onToggleContinuousListening = { viewModel.toggleContinuousListening(it) },
                            onSendMessage = { viewModel.handleSpokenVoiceInput(it) },
                            onClearConversation = { viewModel.clearConversation() },
                            onClearChatError = { viewModel.clearChatError() },
                            onSpeakMessage = { id, text, profile ->
                                audioManager.speak(id, text, profile, prefs.language)
                            },
                            onStartVoiceInput = { callback ->
                                audioManager.refreshConnectedAudioDevice()
                                audioManager.startVoiceRecognition(prefs.language, callback)
                            },
                            onStopVoiceInput = { audioManager.stopVoiceRecognition() },
                            onClearVoiceError = { audioManager.clearVoiceError() },
                            onOpenStudio = { showStudioSheet = true },
                            onCraftCustomPrayer = { params -> viewModel.sendCustomPrayerRequest(params) },
                            onSaveChatToJournal = { title, content, scriptureRef, isPrayer ->
                                viewModel.saveJournalEntry(
                                    existingId = null,
                                    title = title.take(120),
                                    content = content.take(5000),
                                    category = if (isPrayer) JournalCategory.PRAYER else JournalCategory.REFLECTION,
                                    mood = JournalMood.PEACEFUL,
                                    scriptureRef = scriptureRef?.take(120),
                                    familyShared = false,
                                    onSaved = {}
                                )
                            },
                            modifier = Modifier.fillMaxSize()
                        )

                        SacredDestination.TREASURY -> TreasuryScreen(
                            bookmarks = bookmarks,
                            prefs = prefs,
                            strings = strings,
                            speakingId = speakingId,
                            onSelectTranslation = { viewModel.setTranslation(it) },
                            onOpenStudio = { showStudioSheet = true },
                            onSpeak = { id, text, profile ->
                                audioManager.speak(id, text, profile, prefs.language)
                            },
                            onToggleBookmark = { itemId, type, title, subtitle ->
                                viewModel.toggleBookmark(itemId, type, title, subtitle)
                            },
                            onAskCompanion = { prompt ->
                                currentDestination = SacredDestination.CONVERSE
                                viewModel.handleSpokenVoiceInput(prompt)
                            },
                            onAskCharacterLive = { mode, prompt ->
                                viewModel.setCompanionMode(mode)
                                currentDestination = SacredDestination.CONVERSE
                                viewModel.handleSpokenVoiceInput(prompt)
                            },
                            onReflectInJournal = { ref, title ->
                                pendingJournalDraft = JournalDraftPrefill(title = title, scriptureRef = ref)
                                currentDestination = SacredDestination.JOURNAL
                            },
                            isListeningVoice = isListeningVoice,
                            onSpeakSegment = { id, text, profile, onDone ->
                                audioManager.speak(id, text, profile, prefs.language, onFinished = onDone)
                            },
                            onStopSpeaking = { audioManager.stopSpeaking() },
                            onSaveBibleProgress = { dayIdx, segIdx ->
                                viewModel.saveDailyBibleProgress(dayIdx, segIdx)
                            },
                            onSelectReaderCharacter = { charKey ->
                                viewModel.setDailyBibleReaderCharacter(charKey)
                            },
                            onMarkDayCompleted = { dayIdx ->
                                viewModel.markDailyBibleDayCompleted(dayIdx)
                            },
                            onSelectWorldBible = { worldBibleId ->
                                viewModel.setSelectedWorldBibleId(worldBibleId)
                            },
                            onStartVoiceQuestion = { onTranscript ->
                                audioManager.refreshConnectedAudioDevice()
                                audioManager.startVoiceRecognition(prefs.language, onTranscript)
                            },
                            onStopVoiceQuestion = { audioManager.stopVoiceRecognition() },
                            requestedTab = requestedTreasuryTab,
                            onConsumeRequestedTab = { requestedTreasuryTab = null },
                            requestedCommunitySubTab = requestedCommunitySubTab,
                            onConsumeRequestedCommunitySubTab = { requestedCommunitySubTab = null },
                            onSaveCommunityWritingToJournal = { title, content, scriptureRef, isPrayer ->
                                viewModel.saveJournalEntry(
                                    existingId = null,
                                    title = title.take(120),
                                    content = content.take(5000),
                                    category = if (isPrayer) JournalCategory.PRAYER else JournalCategory.REFLECTION,
                                    mood = JournalMood.GRATEFUL,
                                    scriptureRef = scriptureRef?.take(120),
                                    familyShared = false,
                                    onSaved = {}
                                )
                            },
                            onRequestSignIn = onRequestSignIn,
                            onOpenKidsArtStudio = {
                                requestedKidsTab = 8
                                currentDestination = SacredDestination.KIDS
                            },
                            modifier = Modifier.fillMaxSize()
                        )

                        SacredDestination.KIDS -> KidsStoriesScreen(
                            prefs = prefs,
                            strings = strings,
                            earnedVirtues = earnedVirtues,
                            bookmarks = bookmarks,
                            speakingId = speakingId,
                            onToggleKidsMode = { viewModel.toggleKidsMode(it) },
                            onEarnVirtue = { viewModel.awardKidsVirtue(it) },
                            onSpeak = { id, text, profile ->
                                audioManager.speak(id, text, profile, prefs.language)
                            },
                            onToggleBookmark = { itemId, type, title, subtitle ->
                                viewModel.toggleBookmark(itemId, type, title, subtitle)
                            },
                            onAskCompanion = { prompt ->
                                currentDestination = SacredDestination.CONVERSE
                                viewModel.handleSpokenVoiceInput(prompt)
                            },
                            onAskTutorLive = { mode, prompt ->
                                viewModel.setCompanionMode(mode)
                                currentDestination = SacredDestination.CONVERSE
                                viewModel.handleSpokenVoiceInput(prompt)
                            },
                            onSelectHomeschoolGrade = { gradeIdx ->
                                viewModel.setSelectedHomeschoolGrade(gradeIdx)
                            },
                            onToggleHomeschoolLesson = { lessonId ->
                                viewModel.toggleHomeschoolLessonCompleted(lessonId)
                            },
                            requestedTab = requestedKidsTab,
                            onConsumeRequestedTab = { requestedKidsTab = null },
                            onRecordArcadeProgress = { gameId, pointsEarned, runTotalScore, stageCleared ->
                                viewModel.recordArcadeProgress(
                                    gameId = gameId,
                                    pointsEarned = pointsEarned,
                                    runTotalScore = runTotalScore,
                                    stageCleared = stageCleared
                                )
                            },
                            onOpenStudio = { showStudioSheet = true },
                            onRequestSignIn = onRequestSignIn,
                            modifier = Modifier.fillMaxSize()
                        )

                        SacredDestination.JOURNAL -> JournalScreen(
                            journalState = journalState,
                            bookmarksState = bookmarksState,
                            strings = strings,
                            prefillDraft = pendingJournalDraft,
                            speakingId = speakingId,
                            onConsumePrefill = { pendingJournalDraft = null },
                            onSaveEntry = { existingId, title, content, cat, mood, ref, shared, onDone ->
                                viewModel.saveJournalEntry(
                                    existingId = existingId,
                                    title = title,
                                    content = content,
                                    category = cat,
                                    mood = mood,
                                    scriptureRef = ref,
                                    familyShared = shared,
                                    onSaved = onDone
                                )
                            },
                            onDeleteEntry = { viewModel.deleteJournalEntry(it) },
                            onRemoveBookmark = { bm ->
                                viewModel.toggleBookmark(
                                    itemId = bm.itemId,
                                    itemType = BookmarkType.fromName(bm.itemType),
                                    title = bm.title,
                                    subtitle = bm.subtitle
                                )
                            },
                            onSpeak = { id, text, profile ->
                                audioManager.speak(id, text, profile, prefs.language)
                            },
                            onAskCompanionAboutEntry = { entry ->
                                currentDestination = SacredDestination.CONVERSE
                                val prompt = if (strings.isEs) {
                                    "Escribí una reflexión en mi diario titulada '${entry.title}': \"${entry.content.take(400)}\". Jesús y Madre María, ¿podrían compartir una palabra tierna de consuelo y paz sobre esto?"
                                } else {
                                    "I wrote a journal reflection titled '${entry.title}': \"${entry.content.take(400)}\". Jesus and Mother Mary, could you share a gentle word of encouragement and peace about this?"
                                }
                                viewModel.sendChatMessage(prompt)
                            },
                            onRequestSignIn = onRequestSignIn,
                            onOpenCommunityPrayers = {
                                requestedTreasuryTab = 21
                                requestedCommunitySubTab = 5
                                currentDestination = SacredDestination.TREASURY
                            },
                            modifier = Modifier.fillMaxSize()
                        )

                        SacredDestination.SETTINGS -> StudioPreferencesSheet(
                            prefs = prefs,
                            speakingId = speakingId,
                            onDismiss = { currentDestination = homeDestination },
                            onSelectLanguage = { viewModel.setLanguage(it) },
                            onSelectTranslation = { viewModel.setTranslation(it) },
                            onSelectInterpretation = { viewModel.setInterpretationLens(it) },
                            onSelectJesusVoice = { viewModel.setJesusVoice(it) },
                            onSelectMaryVoice = { viewModel.setMaryVoice(it) },
                            onToggleSubtitles = { viewModel.toggleSubtitles(it) },
                            onToggleSignLanguage = { viewModel.toggleSignLanguage(it) },
                            onSelectSignLanguageAvatar = { viewModel.setSignLanguageAvatar(it) },
                            onToggleAutoSpeak = { viewModel.toggleAutoSpeak(it) },
                            onToggleContinuousListening = { viewModel.toggleContinuousListening(it) },
                            onToggleKidsMode = { viewModel.toggleKidsMode(it) },
                            onToggleKidsOnlyMode = { enabled ->
                                viewModel.setKidsOnlyMode(enabled)
                                if (enabled) {
                                    currentDestination = SacredDestination.KIDS
                                }
                            },
                            onSelectAgeGroup = { viewModel.setUserAgeGroup(it) },
                            onSetDailyReminder = { enabled, hour, minute ->
                                viewModel.setDailyReminder(enabled, hour, minute)
                            },
                            availableDeviceVoices = audioManager.availableVoicesFor(prefs.language),
                            onSetCustomVoiceOverride = { charKey, lang, voiceId ->
                                viewModel.setCustomVoiceOverride(charKey, lang, voiceId)
                            },
                            isOnline = isOnline,
                            onToggleAutoCheckUpdates = { viewModel.setAutoCheckUpdatesOnline(it) },
                            onToggleAutoUpdate = { viewModel.setAutoUpdateEnabled(it) },
                            onOpenWhatsNew = { showWhatsNewManual = true },
                            onSelectThemeStyle = { viewModel.setThemeStyle(it) },
                            onSelectGuiLayout = { viewModel.setGuiLayout(it) },
                            onToggleFeatureModule = { featureId, enabled ->
                                viewModel.setFeatureEnabled(featureId, enabled)
                            },
                            onApplyCustomizationPreset = { preset ->
                                viewModel.applyCustomizationPreset(preset)
                            },
                            onToggleShowSectionLiaisons = { enabled ->
                                viewModel.setShowSectionLiaisons(enabled)
                            },
                            onToggleLiaison = { liaisonId, enabled ->
                                viewModel.setLiaisonEnabled(liaisonId, enabled)
                            },
                            onReplayTutorial = { showOnboardingReplay = true },
                            onPreviewVoice = { id, text, profile, lang ->
                                audioManager.speak(id, text, profile, lang)
                            },
                            asBottomSheet = false
                        )
                    }

                    // Active Floating Interactive Tutorial Guide Overlay (Mary/Sarah in Sanctuary; Charlie/Mike in Kids Mode)
                    com.example.ui.components.FloatingInteractiveGuideOverlay(
                        guideState = floatingGuideState,
                        isKidsContext = isKidsCartoon || currentDestination == SacredDestination.KIDS,
                        activeSectionKey = currentDestination.guideSectionKey,
                        isEs = strings.isEs,
                        speakingId = speakingId,
                        onSpeak = { id, text, profile ->
                            audioManager.speak(id, text, profile, prefs.language)
                        },
                        onSwitchGuide = { newGuideId ->
                            if (isKidsCartoon || currentDestination == SacredDestination.KIDS) {
                                com.example.data.repository.FloatingGuideAndParentalStore.setKidsCherub(context, newGuideId)
                            } else {
                                com.example.data.repository.FloatingGuideAndParentalStore.setMainGuide(context, newGuideId)
                            }
                        },
                        onTogglePinned = { pinned ->
                            com.example.data.repository.FloatingGuideAndParentalStore.setFloatingGuidePinned(context, pinned)
                        },
                        onHideGuide = {
                            com.example.data.repository.FloatingGuideAndParentalStore.setFloatingGuideEnabled(context, false)
                        },
                        onChatWithGuide = { guidePersona ->
                            currentDestination = SacredDestination.CONVERSE
                            val prompt = if (strings.isEs) {
                                "¡Hola ${guidePersona.nameEs}! ¿Puedes darme una palabra de luz y guía para hoy?"
                            } else {
                                "Hello ${guidePersona.nameEn}! Could you share a gentle word of light and guidance for today?"
                            }
                            viewModel.handleSpokenVoiceInput(prompt)
                        },
                        modifier = Modifier.fillMaxSize()
                    )

                    // Live synchronized subtitles & Sign Language Companion Avatar dock
                    LiveSubtitlesAndSignOverlay(
                        subtitleState = subtitleState,
                        subtitlesEnabled = prefs.subtitlesEnabled,
                        signLanguageEnabled = prefs.signLanguageEnabled,
                        language = prefs.language,
                        onStopAudio = { audioManager.stopSpeaking() },
                        selectedAvatarId = prefs.signLanguageAvatarId,
                        onSelectSignAvatar = { viewModel.setSignLanguageAvatar(it) },
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = if (currentDestination == SacredDestination.CONVERSE) 72.dp else 4.dp)
                    )
                }
                }
            }
        }

        if (showOnboardingReplay) {
            OnboardingTutorialOverlay(
                initialPrefs = prefs,
                onSkip = {
                    showOnboardingReplay = false
                    viewModel.skipOnboarding()
                },
                onComplete = { lang, ageGroup, kidsOnly, subtitles, signLang, reminderOn, remHour, remMin ->
                    showOnboardingReplay = false
                    viewModel.completeOnboarding(
                        language = lang,
                        ageGroup = ageGroup,
                        kidsOnlyMode = kidsOnly,
                        subtitlesEnabled = subtitles,
                        signLanguageEnabled = signLang,
                        dailyReminderEnabled = reminderOn,
                        dailyReminderHour = remHour,
                        dailyReminderMinute = remMin
                    )
                    currentDestination = if (kidsOnly) SacredDestination.KIDS else SacredDestination.TODAY
                }
            )
        }

        val shouldShowAutoWhatsNew = isPreferencesLoaded &&
            !showOnboardingReplay &&
            prefs.shouldShowWhatsNew(BuildConfig.VERSION_CODE)

        if (showWhatsNewManual || shouldShowAutoWhatsNew) {
            WhatsNewUpdateDialog(
                isEs = strings.isEs,
                autoUpdateEnabled = prefs.autoUpdateEnabled,
                onToggleAutoUpdate = { viewModel.setAutoUpdateEnabled(it) },
                onDismiss = {
                    showWhatsNewManual = false
                    if (prefs.lastSeenAppVersionCode < BuildConfig.VERSION_CODE) {
                        viewModel.markWhatsNewSeen()
                    }
                }
            )
        }
    }
}

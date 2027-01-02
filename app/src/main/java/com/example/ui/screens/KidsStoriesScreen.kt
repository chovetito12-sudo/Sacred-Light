package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.example.data.ai.GeneratedStoryAudience
import com.example.data.ai.WeeklyAutoStoryRepository
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.MarianIndigo
import com.example.data.model.AppFeatureModule
import com.example.data.model.BookmarkType
import com.example.data.model.CompanionMode
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.PanDirection
import com.example.data.model.SavedBookmark
import com.example.data.model.StoryChoice
import com.example.data.model.UserPreferencesState
import com.example.data.offline.AppStrings
import com.example.data.offline.OfflineBundledArtResolver
import com.example.data.offline.OfflineKidsFaithBooksData
import com.example.data.offline.OfflineKidsGardenData
import com.example.media.SacredMusicTrack
import com.example.media.VoiceProfile
import com.example.ui.components.ActiveHd2dGame
import com.example.ui.components.AnimatedArtStage
import com.example.ui.components.BundledOfflineAssetImage
import com.example.ui.components.CartoonyBiblePuzzleSuiteScreen
import com.example.ui.components.CartoonyBibleQuizAdventureScreen
import com.example.ui.components.CompactMoodMusicBar
import com.example.ui.components.EncyclopediaFactItem
import com.example.ui.components.FullEncyclopediaHistoryPanel
import com.example.ui.components.GardenFriendsAndAngelsStrip
import com.example.ui.components.Hd2dSideScrollerGamePlay
import com.example.ui.components.Hd2dTopDownRpgPlay
import com.example.ui.components.HomeschoolAcademySection
import com.example.ui.components.InteractiveQuizCard
import com.example.ui.components.KidsBibleLessonCard
import com.example.ui.components.KidsFaithBooksSection
import com.example.data.offline.OfflineKidsPrayersAndSongsData
import com.example.ui.components.KidsHd2dArcadeHub
import com.example.ui.components.KidsMoviesEbooksCraftsHub
import com.example.ui.components.KidsPrayersGardenSection
import com.example.ui.components.KidsSingAlongSongsSection
import com.example.ui.components.KidsWebAppGamesSuiteSection
import com.example.ui.components.KidsWebAppStoriesAndAngelsSection
import com.example.ui.components.KnownArtworkGalleryPanel
import com.example.data.kids.V34KidsContentLoader
import com.example.ui.components.AutoRevolvingSacredArtBanner
import com.example.ui.components.ContextualVideoRail
import com.example.data.music.UserCreatedMusicRepository
import com.example.ui.components.KidsArtStudioScreen
import com.example.ui.components.KidsEightFaithArcadeGamesHub
import com.example.ui.components.KidsInteractiveMusicStudioScreen
import com.example.ui.components.MidiSequencerStudioPanel
import com.example.ui.components.SacredLiaisonId
import com.example.ui.components.SectionLiaisonCard
import com.example.ui.components.VirtueMatchMemoryGame
import com.example.ui.theme.SectionAtmosphere
import com.example.ui.theme.SectionAtmosphereContainer
import com.example.ui.theme.SectionAtmosphereCrestBanner

@Composable
fun KidsStoriesScreen(
    prefs: UserPreferencesState,
    strings: AppStrings,
    earnedVirtues: Set<String>,
    bookmarks: List<SavedBookmark>,
    speakingId: String?,
    onToggleKidsMode: (Boolean) -> Unit,
    onEarnVirtue: (String) -> Unit,
    onRecordArcadeProgress: (gameId: String, pointsEarned: Int, runTotalScore: Int, stageCleared: Int) -> Unit = { _, _, _, _ -> },
    onSelectHomeschoolGrade: (Int) -> Unit = {},
    onToggleHomeschoolLesson: (String) -> Unit = {},
    onAskTutorLive: (CompanionMode, String) -> Unit = { _, prompt -> },
    requestedTab: Int? = null,
    onConsumeRequestedTab: () -> Unit = {},
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCompanion: (String) -> Unit,
    onOpenStudio: () -> Unit = {},
    onRequestSignIn: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isEs = strings.isEs
    var weeklyKidsRecords by remember {
        mutableStateOf(
            WeeklyAutoStoryRepository.loadAllStoredStories(context)
                .filter { it.audience == GeneratedStoryAudience.KIDS }
        )
    }
    var isGeneratingWeeklyKids by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isGeneratingWeeklyKids = true
        weeklyKidsRecords = WeeklyAutoStoryRepository.ensureWeeklyStoryForAudience(
            context = context,
            audience = GeneratedStoryAudience.KIDS
        )
        isGeneratingWeeklyKids = false
    }

    val weeklyKidsArtById = remember(weeklyKidsRecords) {
        weeklyKidsRecords.associate { it.id to it.artPathOrUri }
    }
    val stories = remember(prefs.language, weeklyKidsRecords, context) {
        weeklyKidsRecords.map { WeeklyAutoStoryRepository.toKidsStory(it, isEs) } +
            V34KidsContentLoader.loadAllKidsStories66(context, prefs.language)
    }
    val kidsSongsCount = remember(context) { V34KidsContentLoader.loadAllSingAlongSongs28(context).size }
    var selectedTab by remember { mutableIntStateOf(0) }
    var activeStoryId by remember { mutableStateOf<String?>(null) }
    var activeHd2dGame by remember { mutableStateOf<ActiveHd2dGame?>(null) }

    LaunchedEffect(requestedTab) {
        if (requestedTab != null) {
            selectedTab = requestedTab.coerceIn(0, 10)
            activeStoryId = null
            activeHd2dGame = null
            onConsumeRequestedTab()
        }
    }

    val currentStory = remember(activeStoryId, stories) {
        stories.firstOrNull { it.id == activeStoryId }
    }

    val savedKeys = remember(bookmarks) {
        bookmarks.map { "${it.itemType}:${it.itemId}" }.toSet()
    }

    var isFullScreenMode by remember(activeStoryId, activeHd2dGame) { mutableStateOf(true) }

    if (activeHd2dGame != null) {
        val currentGame = activeHd2dGame!!
        val renderGameContent: @Composable (Boolean) -> Unit = { fullScreen ->
            Surface(
                color = MaterialTheme.colorScheme.background,
                modifier = Modifier
                    .fillMaxSize()
                    .then(if (fullScreen) Modifier.windowInsetsPadding(WindowInsets.safeDrawing) else Modifier)
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Only show an external top bar when NOT in fullScreen mode; in fullScreen mode
                    // each game renders edge-to-edge with its own sleek floating HUD & Back button so
                    // rotating to landscape NEVER cuts off the top of the screen!
                    if (!fullScreen) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            FilledTonalButton(
                                onClick = { isFullScreenMode = true },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.testTag("game_fullscreen_toggle_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Fullscreen,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Pantalla Completa" else "Full Screen")
                            }
                            OutlinedButton(
                                onClick = { activeHd2dGame = null },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.testTag("game_exit_to_garden_button")
                            ) {
                                Icon(Icons.Rounded.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Cerrar Juego" else "Close Game")
                            }
                        }
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            when (currentGame) {
                                is ActiveHd2dGame.SideScroller -> Hd2dSideScrollerGamePlay(
                                    adventure = currentGame.game,
                                    isEs = isEs,
                                    onStageClearedPoints = onRecordArcadeProgress,
                                    onWinVirtue = onEarnVirtue,
                                    onClose = { activeHd2dGame = null }
                                )
                                is ActiveHd2dGame.TopDownRpg -> Hd2dTopDownRpgPlay(
                                    adventure = currentGame.game,
                                    isEs = isEs,
                                    onStageClearedPoints = onRecordArcadeProgress,
                                    onWinVirtue = onEarnVirtue,
                                    onClose = { activeHd2dGame = null }
                                )
                                is ActiveHd2dGame.CartoonyBiblePuzzleSuite -> CartoonyBiblePuzzleSuiteScreen(
                                    isEs = isEs,
                                    onStageClearedPoints = onRecordArcadeProgress,
                                    onWinVirtue = onEarnVirtue,
                                    onClose = { activeHd2dGame = null }
                                )
                                is ActiveHd2dGame.CartoonyBibleQuizAdventure -> CartoonyBibleQuizAdventureScreen(
                                    isEs = isEs,
                                    onStageClearedPoints = onRecordArcadeProgress,
                                    onWinVirtue = onEarnVirtue,
                                    onClose = { activeHd2dGame = null }
                                )
                            }
                        }
                    }
                }
            }
        }

        if (isFullScreenMode) {
            Dialog(
                onDismissRequest = { activeHd2dGame = null },
                properties = DialogProperties(
                    usePlatformDefaultWidth = false,
                    decorFitsSystemWindows = false
                )
            ) {
                renderGameContent(true)
            }
        } else {
            BackHandler { activeHd2dGame = null }
            Box(modifier = modifier.fillMaxSize()) {
                renderGameContent(false)
            }
        }
    } else if (currentStory != null) {
        val renderStoryContent: @Composable (Boolean) -> Unit = { fullScreen ->
            SectionAtmosphereContainer(
                atmosphere = SectionAtmosphere.CARTOONY_KIDS_GARDEN,
                modifier = Modifier
                    .fillMaxSize()
                    .then(if (fullScreen) Modifier.windowInsetsPadding(WindowInsets.safeDrawing) else Modifier)
            ) {
                InteractiveStoryPlayer(
                    story = currentStory,
                    strings = strings,
                    speakingId = speakingId,
                    isFullScreen = fullScreen,
                    onToggleFullScreen = { isFullScreenMode = !fullScreen },
                    onBack = { activeStoryId = null },
                    onEarnVirtue = onEarnVirtue,
                    onSpeak = onSpeak,
                    onAskCompanion = { prompt ->
                        activeStoryId = null
                        onAskCompanion(prompt)
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        if (isFullScreenMode) {
            Dialog(
                onDismissRequest = { activeStoryId = null },
                properties = DialogProperties(
                    usePlatformDefaultWidth = false,
                    decorFitsSystemWindows = false
                )
            ) {
                renderStoryContent(true)
            }
        } else {
            BackHandler { activeStoryId = null }
            Box(modifier = modifier.fillMaxSize()) {
                renderStoryContent(false)
            }
        }
    } else {
        val activeKidsAtmosphere = if (
            selectedTab == 3 && prefs.isLiaisonEnabled(SacredLiaisonId.ST_THERESE_LISIEUX.id)
        ) {
            SectionAtmosphere.THERESE_HOMESCHOOL
        } else {
            SectionAtmosphere.CARTOONY_KIDS_GARDEN
        }
        SectionAtmosphereContainer(
            atmosphere = activeKidsAtmosphere,
            modifier = modifier
        ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
            ) {
                val visibleKidsTabs = remember(isEs, stories.size, kidsSongsCount, prefs.disabledFeatures) {
                    data class KidsTabSpec(val id: Int, val label: String, val tag: String, val visible: Boolean)
                    val booksCount = OfflineKidsFaithBooksData.allBooks.size
                    val kidsPrayersCount = OfflineKidsPrayersAndSongsData.kidsPrayers.size
                    val homeschoolCount = com.example.data.offline.SacredLightCatalogMetrics.homeschoolLessonsCount
                    listOf(
                        KidsTabSpec(0, if (isEs) "Historias (${stories.size})" else "Stories (${stories.size})", "garden_tab_stories", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(8, if (isEs) "🎨 Arte y Animación (50+)" else "🎨 Art & Animation (50+)", "garden_tab_art_studio", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(9, if (isEs) "🎹 Estudio Musical (96)" else "🎹 Music Studio (96)", "garden_tab_music_studio", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(10, if (isEs) "🎼 Secuenciador 64-Pasos" else "🎼 64-Step Sequencer", "garden_tab_midi_sequencer", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(1, if (isEs) "🎮 Juegos y Carreras (33+)" else "🎮 Games & Racing (33+)", "garden_tab_games", prefs.isFeatureEnabled(AppFeatureModule.ARCADE_GAMES)),
                        KidsTabSpec(7, if (isEs) "🎬 Películas, Quiz y Manualidades" else "🎬 Movies, Quizzes & Crafts", "garden_tab_movies_crafts", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(5, if (isEs) "Oraciones ($kidsPrayersCount)" else "Kids Prayers ($kidsPrayersCount)", "garden_tab_prayers", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(6, if (isEs) "Cantos y Tabs ($kidsSongsCount)" else "Sing-Along ($kidsSongsCount)", "garden_tab_singalong", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(4, if (isEs) "Libros de Fe ($booksCount)" else "Faith Books ($booksCount)", "garden_tab_faith_books", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(2, if (isEs) "Biblia y Ángeles (48+)" else "Bible & Angels (48+)", "garden_tab_lessons", prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)),
                        KidsTabSpec(3, if (isEs) "Escuela K–6 ($homeschoolCount)" else "K–6 Homeschool ($homeschoolCount)", "garden_tab_homeschool", prefs.isFeatureEnabled(AppFeatureModule.HOMESCHOOL))
                    ).filter { it.visible }.ifEmpty {
                        listOf(KidsTabSpec(0, if (isEs) "Historias (${stories.size})" else "Stories (${stories.size})", "garden_tab_stories", true))
                    }
                }
                val activeKidsTabIdx = remember(selectedTab, visibleKidsTabs) {
                    val idx = visibleKidsTabs.indexOfFirst { it.id == selectedTab }
                    if (idx >= 0) idx else 0
                }
                LaunchedEffect(visibleKidsTabs) {
                    if (visibleKidsTabs.none { it.id == selectedTab }) {
                        selectedTab = visibleKidsTabs.first().id
                    }
                }
                PrimaryScrollableTabRow(
                    selectedTabIndex = activeKidsTabIdx,
                    edgePadding = 12.dp,
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f)
                ) {
                    visibleKidsTabs.forEach { tabSpec ->
                        Tab(
                            selected = selectedTab == tabSpec.id,
                            onClick = { selectedTab = tabSpec.id },
                            text = { Text(tabSpec.label) },
                            modifier = Modifier.testTag(tabSpec.tag)
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        SectionAtmosphereCrestBanner(
                            atmosphere = activeKidsAtmosphere,
                            isEs = isEs
                        )
                    }

                    // Sacred Liaison: St. Thérèse of Lisieux on K-6 Homeschool tab; Infant Jesus on Kids Garden tabs
                    item(key = "kids_liaison_${if (selectedTab == 3) "therese" else "infant_jesus"}") {
                        SectionLiaisonCard(
                            liaison = if (selectedTab == 3) {
                                SacredLiaisonId.ST_THERESE_LISIEUX
                            } else {
                                SacredLiaisonId.INFANT_JESUS
                            },
                            prefs = prefs,
                            isEs = isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onAskCompanion = onAskCompanion,
                            onOpenSettings = onOpenStudio
                        )
                    }

                    // Saint Juan Diego's Kids Garden Storybook Hero Card (Matches Play Console Kids Garden Visuals)
                    item {
                        Card(
                            shape = RoundedCornerShape(28.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(2.dp, CandleGoldBright.copy(alpha = 0.85f)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(198.dp)
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.img_juan_diego_garden_1798037980907),
                                        contentDescription = "Saint Juan Diego holding roses with diverse children, cherubim, and seraphim angels in a sunlit garden",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    Surface(
                                        color = CandleGoldBright,
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(14.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Star,
                                                contentDescription = null,
                                                tint = MarianIndigo,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Text(
                                                text = if (isEs) "Jardín Infantil" else "Kids Garden",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = MarianIndigo
                                            )
                                        }
                                    }
                                }
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(18.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "Jardín Infantil de San Juan Diego" else "Saint Juan Diego's Kids Garden",
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (isEs) {
                                            "Historias animadas, cantos con bolita saltarina, juegos bíblicos, escuela K–6 y lenguaje de señas."
                                        } else {
                                            "Interactive animated stories, sing-along songs, Bible games, K–6 homeschool & sign language avatar!"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    val welcomeId = "juan_diego_garden_welcome"
                                    val isWelcoming = speakingId == welcomeId
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Button(
                                            onClick = {
                                                val juan = OfflineKidsGardenData.gardenCompanions.first()
                                                onSpeak(
                                                    welcomeId,
                                                    if (isEs) juan.greetingEs else juan.greetingEn,
                                                    OfflineKidsGardenData.juanDiegoVoice
                                                )
                                            },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = CandleGoldBright,
                                                contentColor = MarianIndigo
                                            ),
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier.testTag("juan_diego_welcome_voice_button")
                                        ) {
                                            Icon(
                                                imageVector = if (isWelcoming) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = if (isWelcoming) {
                                                    strings.stop
                                                } else if (isEs) {
                                                    "Escuchar Historia"
                                                } else {
                                                    "Play Story Voice"
                                                },
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                val prompt = if (isEs) {
                                                    "¡Hola, San Juan Diego! ¡Por favor recíbenos en el Jardín Infantil con nuestros amigos y los ángeles!"
                                                } else {
                                                    "Hola, Saint Juan Diego! Please welcome us into Saint Juan Diego's Kids Garden with our friends and the angels!"
                                                }
                                                onAskCompanion(prompt)
                                            },
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier.testTag("juan_diego_chat_live_button")
                                        ) {
                                            Text(if (isEs) "Hablar en Vivo" else "Chat Live")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Interactive Cast Strip (St. Juan Diego, Seraphim, Cherubim, Archangels, Guardian Angel & Kid Friends)
                    item {
                        GardenFriendsAndAngelsStrip(
                            isEs = isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak
                        )
                    }

                    // All 9 Kids Garden AI Avatar Friends (incl. Priscilly Lilly, Rosita Axolotl, Leo & Maya in joyful wheelchairs)
                    item(key = "kids_garden_friends_bar_9") {
                        com.example.ui.components.KidsGardenFriendsBar(
                            isEs = isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onChatWithFriend = { persona ->
                                val prompt = if (isEs) {
                                    "¡Hola ${persona.nameEs}! ¿Me cuentas algo alegre y amable hoy?"
                                } else {
                                    "Hi ${persona.nameEn}! Can you share something joyful and kind with me today?"
                                }
                                onAskCompanion(prompt)
                            }
                        )
                    }

                    if (earnedVirtues.isNotEmpty()) {
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = strings.virtueStarsEarned,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(earnedVirtues.toList()) { virtue ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.tertiaryContainer,
                                            shape = RoundedCornerShape(50)
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Star,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.secondary,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Text(
                                                    text = virtue,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    when (selectedTab) {
                        0 -> {
                            item {
                                Card(
                                    shape = RoundedCornerShape(20.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = strings.kidsModeAcrossApp,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                            Text(
                                                text = strings.kidsModeAcrossDesc,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        }
                                        Switch(
                                            checked = prefs.kidsMode,
                                            onCheckedChange = onToggleKidsMode,
                                            modifier = Modifier.testTag("kids_mode_switch")
                                        )
                                    }
                                }
                            }

                            item {
                                AutoRevolvingSacredArtBanner(
                                    isEs = isEs,
                                    kidsStorybookMode = true,
                                    matchQuery = "noah angels shepherd garden mary jesus"
                                )
                            }

                            item {
                                ContextualVideoRail(
                                    sectionTag = "stories",
                                    isEs = isEs,
                                    kidsOnly = true,
                                    titleEn = "Kid-Safe Bible Cartoons & Animated Stories",
                                    titleEs = "Caricaturas Bíblicas e Historias Animadas para Niños"
                                )
                            }

                            item {
                                Card(
                                    shape = RoundedCornerShape(22.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                    ),
                                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("kids_weekly_stories_banner")
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = if (isEs) {
                                                        "Club Semanal de Cuentos de Santos y la Biblia (${weeklyKidsRecords.size} guardados)"
                                                    } else {
                                                        "Weekly Kids Saint & Bible Story Club (${weeklyKidsRecords.size} saved)"
                                                    },
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                                )
                                                Text(
                                                    text = if (isEs) {
                                                        "¡Un cuento nuevo con voz y arte sagrado cada semana! Todos los cuentos anteriores se quedan guardados aquí."
                                                    } else {
                                                        "A brand-new voiced Bible or Saint adventure with fresh artwork arrives every week—and all older stories stay right here!"
                                                    },
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                                                )
                                            }
                                            if (isGeneratingWeeklyKids) {
                                                CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
                                            }
                                        }
                                        FilledTonalButton(
                                            onClick = {
                                                if (!isGeneratingWeeklyKids) {
                                                    scope.launch {
                                                        isGeneratingWeeklyKids = true
                                                        weeklyKidsRecords = WeeklyAutoStoryRepository.generateAndAppendStory(
                                                            context = context,
                                                            audience = GeneratedStoryAudience.KIDS
                                                        ).filter { it.audience == GeneratedStoryAudience.KIDS }
                                                        isGeneratingWeeklyKids = false
                                                    }
                                                }
                                            },
                                            enabled = !isGeneratingWeeklyKids,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("kids_generate_weekly_story_button")
                                        ) {
                                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                if (isGeneratingWeeklyKids) {
                                                    if (isEs) "Creando cuento semanal..." else "Creating weekly story..."
                                                } else if (isEs) {
                                                    "Crear Nuevo Cuento Infantil Ahora"
                                                } else {
                                                    "Generate New Kids Story Now"
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            items(stories, key = { it.id }) { story ->
                                val isSaved = savedKeys.contains("${BookmarkType.KIDS_STORY.name}:${story.id}")
                                val artRes = OfflineKidsGardenData.storyArtworkFor(story.id)
                                val artUrl = remember(story.id, weeklyKidsArtById) {
                                    weeklyKidsArtById[story.id]?.takeIf { it.isNotBlank() }
                                        ?: OfflineBundledArtResolver.kidsStoryAssetUri(context, story.id)
                                        ?: OfflineKidsGardenData.storyArtworkUrlFor(story.id)
                                }
                                Card(
                                    shape = RoundedCornerShape(22.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { activeStoryId = story.id }
                                        .testTag("kids_story_card_${story.id}")
                                ) {
                                    Column {
                                        BundledOfflineAssetImage(
                                            imageUriOrPath = artUrl,
                                            fallbackDrawableRes = artRes,
                                            contentDescription = story.title,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(152.dp)
                                        )
                                        Column(
                                            modifier = Modifier.padding(16.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                    Surface(
                                                        color = MaterialTheme.colorScheme.primaryContainer,
                                                        shape = RoundedCornerShape(50)
                                                    ) {
                                                        Text(
                                                            text = story.ageTag,
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                                        )
                                                    }
                                                    Surface(
                                                        color = MaterialTheme.colorScheme.tertiaryContainer,
                                                        shape = RoundedCornerShape(50)
                                                    ) {
                                                        Text(
                                                            text = story.virtueFocus,
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                                        )
                                                    }
                                                }
                                                IconButton(
                                                    onClick = {
                                                        onToggleBookmark(
                                                            story.id,
                                                            BookmarkType.KIDS_STORY,
                                                            story.title,
                                                            story.scriptureOrSaintRef
                                                        )
                                                    }
                                                ) {
                                                    Icon(
                                                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                                        contentDescription = if (isSaved) "Remove bookmark" else "Save story",
                                                        tint = MaterialTheme.colorScheme.secondary
                                                    )
                                                }
                                            }
                                            Text(
                                                text = story.title,
                                                style = MaterialTheme.typography.headlineSmall,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = story.subtitle,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = story.scriptureOrSaintRef,
                                                        style = MaterialTheme.typography.labelMedium,
                                                        color = MaterialTheme.colorScheme.primary
                                                    )
                                                    Text(
                                                        text = if (isEs) "${story.scenes.size} escenas animadas" else "${story.scenes.size} animated scenes",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = MaterialTheme.colorScheme.secondary
                                                    )
                                                }
                                                FilledTonalButton(onClick = { activeStoryId = story.id }) {
                                                    Text(strings.readAndPlay)
                                                    Spacer(Modifier.width(4.dp))
                                                    Icon(
                                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                                        contentDescription = null,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        1 -> {
                            item(key = "kids_coaster_and_gokart_games") {
                                com.example.ui.components.KidsRollerCoasterAndGoKartShowcase(
                                    isEs = isEs,
                                    onScoreSaved = { gameId, pts, score, stage ->
                                        onRecordArcadeProgress(gameId, pts, score, stage)
                                        onEarnVirtue(if (isEs) "Campeón Alegre" else "Joyful Racer")
                                    }
                                )
                            }
                            item {
                                KidsEightFaithArcadeGamesHub(
                                    isEs = isEs,
                                    onEarnVirtue = onEarnVirtue,
                                    onRecordPoints = onRecordArcadeProgress
                                )
                            }
                            item {
                                KidsHd2dArcadeHub(
                                    isEs = isEs,
                                    totalPoints = prefs.arcadeTotalPoints,
                                    bestScores = prefs.arcadeBestScores,
                                    highestStages = prefs.arcadeHighestStages,
                                    onLaunchGame = { game -> activeHd2dGame = game }
                                )
                            }
                            item {
                                KidsWebAppGamesSuiteSection(
                                    isEs = isEs,
                                    onEarnVirtue = onEarnVirtue,
                                    onRecordPoints = onRecordArcadeProgress
                                )
                            }
                            item {
                                VirtueMatchMemoryGame(
                                    isEs = isEs,
                                    onWinVirtueStar = onEarnVirtue,
                                    onSpeak = onSpeak
                                )
                            }
                            item {
                                InteractiveQuizCard(
                                    title = if (isEs) "Reto Bíblico del Jardín" else "Kids Bible Adventure Quiz",
                                    subtitle = if (isEs) {
                                        "Juega con San Juan Diego, Lumi el Querubín y Mateo"
                                    } else {
                                        "Play along with St. Juan Diego, Lumi the Cherub & Mateo"
                                    },
                                    questions = OfflineKidsGardenData.kidsQuizQuestions,
                                    isEs = isEs,
                                    hostVoice = OfflineKidsGardenData.juanDiegoVoice,
                                    onSpeak = onSpeak,
                                    onCompleteAward = {
                                        onEarnVirtue(if (isEs) "Explorador Bíblico" else "Bible Quiz Explorer")
                                    },
                                    testTagPrefix = "kids_quiz"
                                )
                            }
                        }

                        2 -> {
                            item {
                                AnimatedArtStage(
                                    artworkRes = R.drawable.img_kids_angels_chorus_1798052168993,
                                    contentDescription = if (isEs) "Querubines, Serafines y Ángeles con niños en el Jardín" else "Cherubim, Seraphim and Angels celebrating with children in the garden",
                                    panDirection = PanDirection.PAN_UP_TO_LIGHT,
                                    isKidsStyle = true,
                                    badgeLabel = if (isEs) "Querubines, Serafines y Clases Bíblicas" else "Cherubim, Seraphim & Kids Bible Lessons",
                                    sceneHeading = if (isEs) "Ángeles, Serafines y Querubines Cantando" else "Angels, Seraphim & Cherubim Singing",
                                    sceneText = if (isEs) "Ángeles, Serafines, Querubines, niños Maya Mateo Amara y música celestial en el jardín de rosas." else "Angels, Seraphim, Cherubim, Maya Mateo Amara and singing stars in the rose garden.",
                                    isEs = isEs,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(176.dp)
                                )
                            }
                            item {
                                KidsWebAppStoriesAndAngelsSection(
                                    isEs = isEs,
                                    speakingId = speakingId,
                                    onSpeak = onSpeak,
                                    onEarnVirtue = onEarnVirtue
                                )
                            }
                            items(OfflineKidsGardenData.kidsBibleLessons, key = { it.id }) { lesson ->
                                KidsBibleLessonCard(
                                    lesson = lesson,
                                    isEs = isEs,
                                    speakingId = speakingId,
                                    onSpeak = onSpeak
                                )
                            }
                        }

                        3 -> {
                            item {
                                ContextualVideoRail(
                                    sectionTag = "homeschool",
                                    isEs = isEs,
                                    kidsOnly = true,
                                    titleEn = "Homeschool & Faith Learning Videos (Ad-Free)",
                                    titleEs = "Videos Educativos y Escuela en Casa (Sin Anuncios)"
                                )
                            }
                            item {
                                HomeschoolAcademySection(
                                    isEs = isEs,
                                    selectedGradeIndex = prefs.selectedHomeschoolGrade,
                                    completedLessonIds = prefs.completedHomeschoolLessons,
                                    speakingId = speakingId,
                                    onSelectGrade = onSelectHomeschoolGrade,
                                    onToggleLessonCompleted = onToggleHomeschoolLesson,
                                    onSpeak = onSpeak,
                                    onAskTutorLive = onAskTutorLive
                                )
                            }
                        }

                        4 -> {
                            item {
                                KidsFaithBooksSection(
                                    isEs = isEs,
                                    speakingId = speakingId,
                                    onSpeak = onSpeak,
                                    onAskCompanion = onAskCompanion
                                )
                            }
                        }

                        5 -> {
                            item {
                                KidsPrayersGardenSection(
                                    isEs = isEs,
                                    speakingId = speakingId,
                                    onSpeak = onSpeak
                                )
                            }
                        }

                        6 -> {
                            item {
                                KidsSingAlongSongsSection(
                                    isEs = isEs
                                )
                            }
                        }

                        7 -> {
                            item {
                                KidsMoviesEbooksCraftsHub(
                                    isEs = isEs,
                                    speakingId = speakingId,
                                    onSpeak = { id, text ->
                                        onSpeak(id, text, OfflineKidsGardenData.juanDiegoVoice)
                                    },
                                    onStopSpeak = {
                                        speakingId?.let { active ->
                                            onSpeak(active, "", OfflineKidsGardenData.juanDiegoVoice)
                                        }
                                    }
                                )
                            }
                        }

                        8 -> {
                            item(key = "kids_art_and_animation_switcher") {
                                var artSubMode by remember { mutableIntStateOf(0) }
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        FilterChip(
                                            selected = artSubMode == 0,
                                            onClick = { artSubMode = 0 },
                                            label = { Text(if (isEs) "🎨 Dibujo y Coloreo" else "🎨 Drawing & Coloring") },
                                            modifier = Modifier.testTag("kids_art_mode_draw")
                                        )
                                        FilterChip(
                                            selected = artSubMode == 1,
                                            onClick = { artSubMode = 1 },
                                            label = { Text(if (isEs) "🎬 Estudio de Animación" else "🎬 Frame Animation Studio") },
                                            modifier = Modifier.testTag("kids_art_mode_animate")
                                        )
                                    }
                                    if (artSubMode == 0) {
                                        KidsArtStudioScreen(
                                            isEs = isEs,
                                            openDirectlyFullscreen = true,
                                            onRequestSignIn = onRequestSignIn,
                                            onExitStudio = { selectedTab = 0 }
                                        )
                                    } else {
                                        com.example.ui.components.KidsFrameAnimationStudio(
                                            isEs = isEs
                                        )
                                    }
                                }
                            }
                        }

                        9 -> {
                            item {
                                KidsInteractiveMusicStudioScreen(
                                    isEs = isEs,
                                    speakingId = speakingId,
                                    onSpeak = onSpeak,
                                    onRequestSignIn = onRequestSignIn
                                )
                            }
                        }

                        10 -> {
                            item {
                                MidiSequencerStudioPanel(
                                    isEs = isEs,
                                    onArrangementSaved = { savedSong ->
                                        UserCreatedMusicRepository.saveSong(context, savedSong)
                                    }
                                )
                            }
                        }
                    }

                    item { Spacer(Modifier.height(100.dp)) }
                }
            }
        }
        }
    }
}

@Composable
private fun InteractiveStoryPlayer(
    story: InteractiveKidsStory,
    strings: AppStrings,
    speakingId: String?,
    isFullScreen: Boolean,
    onToggleFullScreen: () -> Unit,
    onBack: () -> Unit,
    onEarnVirtue: (String) -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var playerTab by remember(story.id) { mutableIntStateOf(0) }
    var sceneIndex by remember(story.id) { mutableIntStateOf(0) }
    var chosenOption by remember(story.id, sceneIndex) { mutableStateOf<StoryChoice?>(null) }

    val context = LocalContext.current
    val scene = story.scenes[sceneIndex]
    val progress = (sceneIndex + 1).toFloat() / story.scenes.size.toFloat()
    val audioId = "kids_${story.id}_$sceneIndex"
    val isSpeaking = speakingId == audioId
    val artRes = OfflineKidsGardenData.storyArtworkFor(story.id)
    val artUrl = remember(story.id) {
        OfflineBundledArtResolver.kidsStoryAssetUri(context, story.id)
            ?: OfflineKidsGardenData.storyArtworkUrlFor(story.id)
    }
    val pan = when (sceneIndex % 3) {
        0 -> PanDirection.ZOOM_IN_CENTER
        1 -> PanDirection.PAN_LEFT_TO_RIGHT
        else -> PanDirection.PAN_UP_TO_LIGHT
    }

    val wikiTopicSlugEn = remember(story.id, story.title) {
        val low = "${story.id} ${story.title}".lowercase()
        when {
            "noah" in low || "ark" in low || "noé" in low -> "Noah's_Ark"
            "jonah" in low || "jonás" in low -> "Jonah"
            "daniel" in low -> "Daniel_in_the_lions'_den"
            "david" in low -> "David"
            "moses" in low || "red sea" in low || "moisés" in low -> "Crossing_the_Red_Sea"
            "creation" in low || "creación" in low -> "Genesis_creation_narrative"
            "nativity" in low || "bethlehem" in low || "belén" in low -> "Nativity_of_Jesus"
            "samaritan" in low -> "Parable_of_the_Good_Samaritan"
            "prodigal" in low || "pródigo" in low -> "Parable_of_the_Prodigal_Son"
            "loaves" in low || "fishes" in low || "panes" in low -> "Feeding_the_multitude"
            "zacchaeus" in low || "zaqueo" in low -> "Zacchaeus"
            "francis" in low || "francisco" in low -> "Francis_of_Assisi"
            "juan diego" in low || "guadalupe" in low -> "Juan_Diego"
            "bernadette" in low || "lourdes" in low -> "Bernadette_Soubirous"
            "joan" in low || "juana" in low -> "Joan_of_Arc"
            "patrick" in low || "patricio" in low -> "Saint_Patrick"
            "nicholas" in low || "nicolás" in low -> "Saint_Nicholas"
            "esther" in low || "ester" in low -> "Esther"
            "ruth" in low || "rut" in low -> "Ruth_(biblical_figure)"
            "joseph" in low || "josé" in low -> "Joseph_(Genesis)"
            "pentecost" in low || "pentecostés" in low -> "Pentecost"
            "shepherd" in low || "pastor" in low -> "Parable_of_the_Lost_Sheep"
            "storm" in low || "tormenta" in low -> "Calming_the_storm"
            "sower" in low || "sembrador" in low -> "Parable_of_the_Sower"
            "lazarus" in low || "lázaro" in low -> "Raising_of_Lazarus"
            "elijah" in low || "elías" in low -> "Elijah"
            "martin" in low || "martín" in low -> "Martin_de_Porres"
            "therese" in low || "teresa" in low -> "Thérèse_of_Lisieux"
            "kateri" in low -> "Kateri_Tekakwitha"
            "bakhita" in low -> "Josephine_Bakhita"
            "clare" in low || "clara" in low -> "Clare_of_Assisi"
            "nephi" in low || "nefi" in low -> "Nephi,_son_of_Lehi"
            "mormon" in low || "mormón" in low -> "Book_of_Mormon"
            else -> story.title.replace(" ", "_")
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("kids_story_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = if (strings.isEs) "Volver al Jardín" else "Back to Kids Garden"
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = story.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (strings.isEs) {
                            "Escena ${sceneIndex + 1} de ${story.scenes.size} • San Juan Diego"
                        } else {
                            "Scene ${sceneIndex + 1} of ${story.scenes.size} • St. Juan Diego"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleFullScreen,
                        modifier = Modifier.testTag("kids_story_fullscreen_toggle")
                    ) {
                        Icon(
                            imageVector = if (isFullScreen) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
                            contentDescription = if (isFullScreen) {
                                if (strings.isEs) "Salir de pantalla completa" else "Exit full screen"
                            } else {
                                if (strings.isEs) "Pantalla completa" else "Full screen"
                            },
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                    IconButton(
                        onClick = {
                            val readText = "${scene.heading}. ${scene.narration} ${scene.speakerNote}"
                            onSpeak(audioId, readText, OfflineKidsGardenData.juanDiegoVoice)
                        },
                        modifier = Modifier.testTag("kids_story_audio_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isSpeaking) strings.stop else strings.listen,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // 3-Tab Switcher: Interactive Story | Full History & Encyclopedia | Known Artwork
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = playerTab == 0,
                        onClick = { playerTab = 0 },
                        label = { Text(if (strings.isEs) "Historia Interactiva" else "Interactive Story") },
                        modifier = Modifier.testTag("kids_story_tab_story")
                    )
                }
                item {
                    FilterChip(
                        selected = playerTab == 1,
                        onClick = { playerTab = 1 },
                        label = { Text(if (strings.isEs) "Historia Completa y Datos" else "Full History & Data") },
                        modifier = Modifier.testTag("kids_story_tab_encyclopedia")
                    )
                }
                item {
                    FilterChip(
                        selected = playerTab == 2,
                        onClick = { playerTab = 2 },
                        label = { Text(if (strings.isEs) "Arte Clásico" else "Known Artwork") },
                        modifier = Modifier.testTag("kids_story_tab_artwork")
                    )
                }
            }

            if (playerTab == 1) {
                val combinedScenes = remember(story.id) {
                    story.scenes.mapIndexed { idx, sc ->
                        "${idx + 1}. ${sc.heading}\n${sc.narration}\n${sc.speakerNote}"
                    }.joinToString("\n\n")
                }
                val facts = remember(story.id, strings.isEs) {
                    listOf(
                        EncyclopediaFactItem("Story", "Historia", story.title),
                        EncyclopediaFactItem("Reference", "Referencia", story.scriptureOrSaintRef),
                        EncyclopediaFactItem("Virtue Focus", "Virtud", story.virtueFocus),
                        EncyclopediaFactItem("Family Question", "Pregunta Familiar", story.familyDiscussionQuestion)
                    )
                }
                FullEncyclopediaHistoryPanel(
                    cacheKey = "kids_${story.id}",
                    subjectTitle = story.title,
                    wikiSlugEn = wikiTopicSlugEn,
                    wikiSlugEs = wikiTopicSlugEn,
                    isEs = strings.isEs,
                    facts = facts,
                    offlineFallbackDeepNotes = combinedScenes,
                    audioId = "encyclopedia_kids_${story.id}",
                    voiceProfile = OfflineKidsGardenData.juanDiegoVoice,
                    speakingId = speakingId,
                    onSpeak = onSpeak
                )
            } else if (playerTab == 2) {
                KnownArtworkGalleryPanel(
                    cacheKey = "kids_${story.id}",
                    subjectNameEn = wikiTopicSlugEn.replace("_", " "),
                    subjectDisplayName = story.title,
                    primaryArtworkUrl = artUrl,
                    bundledFallbackRes = artRes,
                    isEs = strings.isEs,
                    kidSafeOnly = true
                )
            } else {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                )

                // Living Story-Reactive Animated Storybook Stage (larger in Full Screen!)
                AnimatedArtStage(
                    artworkRes = artRes,
                    artworkUrl = artUrl,
                    contentDescription = story.title,
                    panDirection = pan,
                    isKidsStyle = true,
                    badgeLabel = story.scriptureOrSaintRef,
                    sceneHeading = scene.heading,
                    sceneText = "${story.title}. ${scene.narration} ${scene.speakerNote}",
                    isSpeaking = isSpeaking,
                    isEs = strings.isEs,
                    modifier = if (isFullScreen) Modifier.height(276.dp) else Modifier
                )

                CompactMoodMusicBar(
                    recommendedTrack = SacredMusicTrack.forStoryOrMood(
                        "${story.title} ${scene.heading} ${scene.narration}",
                        isKids = true
                    ),
                    isEs = strings.isEs
                )

            val matchedStoryVoice = remember(story.id, story.title) {
                val low = "${story.id} ${story.title}".lowercase()
                when {
                    "mary" in low || "maría" in low || "esther" in low || "ruth" in low || "therese" in low || "clare" in low || "joan" in low || "bernadette" in low ->
                        VoiceProfile.Character(
                            speakerLabelEn = "Storyteller Mary",
                            speakerLabelEs = "Narradora María",
                            voiceTagEn = "Warm Storyteller",
                            voiceTagEs = "Narradora Cálida",
                            pitch = 1.12f,
                            rate = 0.93f,
                            preferFemale = true
                        )
                    "angel" in low || "ángel" in low || "gabriel" in low || "michael" in low || "seraph" in low ->
                        VoiceProfile.Character(
                            speakerLabelEn = "Guardian Angel",
                            speakerLabelEs = "Ángel de la Guarda",
                            voiceTagEn = "Bright Angelic Voice",
                            voiceTagEs = "Voz Angelical Alegre",
                            pitch = 1.20f,
                            rate = 0.95f,
                            preferFemale = true,
                            isChildVoice = true
                        )
                    "david" in low || "samuel" in low || "boy" in low || "niño" in low || "zacchaeus" in low ->
                        VoiceProfile.Character(
                            speakerLabelEn = "Young Storyteller",
                            speakerLabelEs = "Pequeño Narrador",
                            voiceTagEn = "Lively Boy Voice",
                            voiceTagEs = "Voz Alegre de Niño",
                            pitch = 1.24f,
                            rate = 0.98f,
                            preferFemale = false,
                            isChildVoice = true,
                            isChildBoyVoice = true
                        )
                    else -> OfflineKidsGardenData.juanDiegoVoice
                }
            }
            val fullStoryAudioId = "kids_full_story_${story.id}"
            val isSpeakingFull = speakingId == fullStoryAudioId
            val fullStoryScript = remember(story.id, story.title, story.scenes) {
                buildString {
                    append(story.title).append(". ")
                    story.scenes.forEach { sc ->
                        append(sc.heading).append(". ")
                        append(sc.narration).append(" ")
                        if (sc.speakerNote.isNotBlank()) append(sc.speakerNote).append(" ")
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = scene.heading,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = scene.narration,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = scene.speakerNote,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                val readText = "${scene.heading}. ${scene.narration} ${scene.speakerNote}"
                                onSpeak(audioId, readText, matchedStoryVoice)
                            },
                            modifier = Modifier.weight(1f).testTag("kids_story_read_chapter_btn")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isSpeaking) strings.stop else if (strings.isEs) "Leer Capítulo" else "Read Chapter")
                        }
                        Button(
                            onClick = { onSpeak(fullStoryAudioId, fullStoryScript, matchedStoryVoice) },
                            modifier = Modifier.weight(1f).testTag("kids_story_read_full_btn")
                        ) {
                            Icon(
                                imageVector = if (isSpeakingFull) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isSpeakingFull) strings.stop else if (strings.isEs) "Leer Historia Completa" else "Read Full Story")
                        }
                    }
                }
            }

            if (scene.choices.isNotEmpty()) {
                Text(
                    text = strings.whatKindChoice,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                scene.choices.forEachIndexed { idx, choice ->
                    val isSelected = chosenOption == choice
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) {
                                MaterialTheme.colorScheme.tertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.tertiary
                            } else {
                                MaterialTheme.colorScheme.outline
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                chosenOption = choice
                                onEarnVirtue(choice.virtueAwarded)
                            }
                            .testTag("story_choice_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = if (isSelected) Icons.Rounded.CheckCircle else Icons.Rounded.Star,
                                contentDescription = null,
                                tint = if (isSelected) {
                                    MaterialTheme.colorScheme.tertiary
                                } else {
                                    MaterialTheme.colorScheme.secondary
                                }
                            )
                            Text(
                                text = choice.label,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                AnimatedVisibility(visible = chosenOption != null) {
                    val picked = chosenOption
                    if (picked != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (strings.isEs) {
                                        "Estrella de Virtud Ganada: ${picked.virtueAwarded}"
                                    } else {
                                        "Virtue Star Earned: ${picked.virtueAwarded}"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                                Text(
                                    text = picked.response,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }
                    }
                }
            }

            if (sceneIndex == story.scenes.lastIndex) {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.FamilyRestroom,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = strings.familyQuestionTitle,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = story.familyDiscussionQuestion,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        FilledTonalButton(
                            onClick = {
                                val prompt = if (strings.isEs) {
                                    "¡Acabamos de leer '${story.title}' en el Jardín Infantil de San Juan Diego! Jesús y Madre María, ¿pueden compartir un mensaje alegre sobre ${story.virtueFocus}?"
                                } else {
                                    "We just read '${story.title}' in Saint Juan Diego's Kids Garden! Jesus and Mother Mary, can you share a joyful thought about ${story.virtueFocus}?"
                                }
                                onAskCompanion(prompt)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                if (strings.isEs) {
                                    "Preguntar a Jesús y María Sobre Esta Historia"
                                } else {
                                    "Ask Jesus & Mary About This Story"
                                }
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (sceneIndex > 0) {
                    OutlinedButton(
                        onClick = { sceneIndex -= 1 },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(strings.prevPage)
                    }
                }
                Button(
                    onClick = {
                        if (sceneIndex < story.scenes.lastIndex) {
                            sceneIndex += 1
                        } else {
                            onBack()
                        }
                    },
                    enabled = scene.choices.isEmpty() || chosenOption != null,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("story_next_button")
                ) {
                    Text(if (sceneIndex < story.scenes.lastIndex) strings.nextPage else strings.finishStory)
                }
            }
            }
            Spacer(Modifier.height(96.dp))
        }
    }
}

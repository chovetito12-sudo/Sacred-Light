package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.SectionAtmosphere
import com.example.ui.theme.SectionAtmosphereContainer
import com.example.ui.theme.SectionAtmosphereCrestBanner
import com.example.data.model.AppFeatureModule
import com.example.data.model.BibleTranslation
import com.example.data.model.BookmarkType
import com.example.data.model.CompanionMode
import com.example.data.model.MarianApparition
import com.example.data.model.SaintBiography
import com.example.data.model.SaintVoiceCatalog
import com.example.data.model.SavedBookmark
import com.example.data.model.ScripturePassage
import com.example.data.model.ScriptureTheme
import com.example.data.model.UserPreferencesState
import com.example.data.offline.AppStrings
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineCatechismAndStoriesData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineSaintsCompendium
import com.example.data.offline.OfflineScriptureData
import com.example.data.offline.OfflineSpanishTraditionData
import com.example.data.offline.OfflineTranslationsData
import com.example.data.offline.SacredLightCatalogMetrics
import com.example.media.VoiceProfile
import com.example.ui.components.ApparitionsCompendiumSection
import com.example.ui.components.CatechismAndAdultQuizContent
import com.example.ui.components.ClassicalAnimatedStoriesContent
import com.example.ui.components.DailyBibleReadingPlanSection
import com.example.ui.components.DailyMassMissalAndResearchSection
import com.example.ui.components.ExternalResourcesContent
import com.example.ui.components.HistoricalManuscriptsSection
import com.example.ui.components.LifeMomentsScriptureSection
import com.example.ui.components.LocalChurchesSection
import com.example.ui.components.PrayersRosaryNovenaContent
import com.example.ui.components.SacramentsPrepSection
import com.example.ui.components.SacredArtMuseumSection
import com.example.ui.components.SacredLiteratureLibrarySection
import com.example.ui.components.SacredMusicSanctuarySection
import com.example.ui.components.SaintsCompendiumAndSantoralSection
import com.example.data.offline.OfflineIntercessorGuideData
import com.example.data.offline.OfflineReligiousGlossaryData
import com.example.ui.components.AngelsSanctuarySection
import com.example.ui.components.CommunityBoardAndChatSection
import com.example.ui.components.DualLibraryLiaisonsCard
import com.example.ui.components.EarthStewardshipSection
import com.example.ui.components.FamilyHomeAndHowToSection
import com.example.ui.components.IntercessorGuideSection
import com.example.ui.components.ReligiousGlossarySection
import com.example.ui.components.SacredLiaisonId
import com.example.ui.components.SacredNewsHubSection
import com.example.ui.components.SectionLiaisonCard
import com.example.data.offline.OfflineKidsGardenData
import com.example.ui.components.DeepScriptureStudySuiteSection
import com.example.ui.components.KidsMoviesEbooksCraftsHub
import com.example.ui.components.MultiFaithTraditionsHubSection
import com.example.ui.components.SacredEncyclopediaExpansionSection
import com.example.ui.components.WorldBiblesAndHistorySection

private sealed interface TreasuryReaderItem {
    data class Scripture(val item: ScripturePassage) : TreasuryReaderItem
    data class Saint(val item: SaintBiography) : TreasuryReaderItem
    data class Apparition(val item: MarianApparition) : TreasuryReaderItem
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TreasuryScreen(
    bookmarks: List<SavedBookmark>,
    prefs: UserPreferencesState,
    strings: AppStrings,
    speakingId: String?,
    onSelectTranslation: (BibleTranslation) -> Unit,
    onOpenStudio: () -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCompanion: (String) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit = { _, prompt -> onAskCompanion(prompt) },
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit,
    isListeningVoice: Boolean = false,
    onSpeakSegment: (id: String, text: String, profile: VoiceProfile, onFinished: (() -> Unit)?) -> Unit = { id, text, profile, _ -> onSpeak(id, text, profile) },
    onStopSpeaking: () -> Unit = {},
    onSaveBibleProgress: (dayIndex: Int, segmentIndex: Int) -> Unit = { _, _ -> },
    onSelectReaderCharacter: (String) -> Unit = {},
    onMarkDayCompleted: (dayIndex: Int) -> Unit = {},
    onSelectWorldBible: (String) -> Unit = {},
    onStartVoiceQuestion: (onFinalTranscript: (String) -> Unit) -> Unit = {},
    onStopVoiceQuestion: () -> Unit = {},
    requestedTab: Int? = null,
    onConsumeRequestedTab: () -> Unit = {},
    requestedCommunitySubTab: Int? = null,
    onConsumeRequestedCommunitySubTab: () -> Unit = {},
    onSaveCommunityWritingToJournal: (title: String, content: String, scriptureRef: String?, isPrayer: Boolean) -> Unit = { _, _, _, _ -> },
    onRequestSignIn: () -> Unit = {},
    onOpenKidsArtStudio: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val liveChronoSaintsCount = remember(context) { SacredLightCatalogMetrics.chronologicalSaintsCount(context) }
    val liveMuseumArtCount = remember(context) { SacredLightCatalogMetrics.offlineMuseumArtworksCount(context) }
    val liveEbooksCount = remember(context) { SacredLightCatalogMetrics.curatedEbooksCatalogCount(context) }

    var selectedTab by remember { mutableIntStateOf(0) }
    var musicInitialSubTab by remember { mutableIntStateOf(0) }
    var communityInitialSubTab by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedTheme by remember { mutableStateOf(ScriptureTheme.ALL) }
    var readerItem by remember { mutableStateOf<TreasuryReaderItem?>(null) }

    var requestedCatechismSectionId by remember { mutableStateOf<String?>(null) }

    val isKidsCartoonMode = prefs.kidsMode || prefs.kidsOnlyMode

    LaunchedEffect(requestedTab) {
        if (requestedTab != null) {
            selectedTab = requestedTab.coerceIn(0, 29)
            onConsumeRequestedTab()
        }
    }

    LaunchedEffect(requestedCommunitySubTab) {
        if (requestedCommunitySubTab != null) {
            communityInitialSubTab = requestedCommunitySubTab
            onConsumeRequestedCommunitySubTab()
        }
    }

    val availableTranslations = remember(prefs.language) {
        BibleTranslation.forLanguage(prefs.language)
    }

    val savedKeys = remember(bookmarks) {
        bookmarks.map { "${it.itemType}:${it.itemId}" }.toSet()
    }

    val filteredScriptures = remember(searchQuery, selectedTheme, prefs.language, prefs.activeTranslation) {
        OfflineScriptureData.offlineScriptures.filter { passage ->
            val matchesTheme = selectedTheme == ScriptureTheme.ALL || passage.theme == selectedTheme
            val q = searchQuery.trim()
            val locTitle = OfflineTranslationsData.localizedTitle(passage, prefs.language)
            val locRef = OfflineTranslationsData.localizedReference(passage, prefs.language)
            val locText = OfflineTranslationsData.localizedPassageText(passage, prefs.activeTranslation)
            val matchesQuery = q.isEmpty() ||
                locTitle.contains(q, ignoreCase = true) ||
                locRef.contains(q, ignoreCase = true) ||
                locText.contains(q, ignoreCase = true)
            matchesTheme && matchesQuery
        }
    }

    val filteredSaints = remember(searchQuery, prefs.language) {
        val q = searchQuery.trim()
        OfflineSpanishTraditionData.saintsFor(prefs.language).filter { saint ->
            q.isEmpty() ||
                saint.name.contains(q, ignoreCase = true) ||
                saint.title.contains(q, ignoreCase = true) ||
                saint.biography.contains(q, ignoreCase = true) ||
                saint.virtues.any { it.contains(q, ignoreCase = true) }
        }
    }

    val filteredApparitions = remember(searchQuery, prefs.language) {
        val q = searchQuery.trim()
        OfflineSpanishTraditionData.apparitionsFor(prefs.language).filter { app ->
            q.isEmpty() ||
                app.title.contains(q, ignoreCase = true) ||
                app.locationAndYear.contains(q, ignoreCase = true) ||
                app.messageOfMary.contains(q, ignoreCase = true)
        }
    }

    val activeAtmosphere = if (isKidsCartoonMode) {
        SectionAtmosphere.CARTOONY_KIDS_GARDEN
    } else when (selectedTab) {
        1 -> if (prefs.isLiaisonEnabled(SacredLiaisonId.ST_MARY_MAGDALENE.id)) {
            SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM
        } else {
            SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY
        }
        5, 10, 14 -> if (
            prefs.isLiaisonEnabled(SacredLiaisonId.ST_ODILIA.id) ||
            prefs.isLiaisonEnabled(SacredLiaisonId.ST_CLARE_ASSISI.id)
        ) {
            SectionAtmosphere.ODILIA_CLARE_CATHEDRAL_LIBRARY
        } else {
            SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY
        }
        12 -> if (prefs.isLiaisonEnabled(SacredLiaisonId.OUR_LADY_GUADALUPE.id)) {
            SectionAtmosphere.GUADALUPE_CATECHISM
        } else {
            SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY
        }
        19 -> if (prefs.isLiaisonEnabled(SacredLiaisonId.ST_BENEDICT_LABRE.id)) {
            SectionAtmosphere.LABRE_PILGRIM_EARTH
        } else {
            SectionAtmosphere.MAJESTIC_CREATION_EARTH
        }
        22 -> if (prefs.isLiaisonEnabled(SacredLiaisonId.ST_BRIDGET_SWEDEN.id)) {
            SectionAtmosphere.BRIDGET_NORDIC_HOME
        } else {
            SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY
        }
        24 -> SectionAtmosphere.HEAVENLY_ANGELS_SANCTUARY
        else -> SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY
    }

    SectionAtmosphereContainer(
        atmosphere = activeAtmosphere,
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
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.treasuryTitle,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontFamily = FontFamily.Serif
                                ),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = if (strings.isEs) {
                                    "$liveChronoSaintsCount Santos • ${SacredLightCatalogMetrics.offlineBiblesCount} Biblias • $liveMuseumArtCount Obras • ${SacredLightCatalogMetrics.prayersCount} Oraciones"
                                } else {
                                    "$liveChronoSaintsCount Saints • ${SacredLightCatalogMetrics.offlineBiblesCount} Bibles • $liveMuseumArtCount Artworks • ${SacredLightCatalogMetrics.prayersCount} Prayers"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(
                            onClick = onOpenStudio,
                            modifier = Modifier.testTag("treasury_studio_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Tune,
                                contentDescription = strings.studioAndAccess,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

            val allTreasuryTabs = remember(strings.isEs, prefs.disabledFeatures, liveChronoSaintsCount, liveMuseumArtCount, liveEbooksCount, isKidsCartoonMode) {
                data class TreasuryTabSpec(val id: Int, val label: String, val tag: String, val visible: Boolean)
                val m = SacredLightCatalogMetrics
                val baseTabs = listOf(
                    TreasuryTabSpec(27, if (strings.isEs) "🎬 Cine, Quiz y Manualidades" else "🎬 Kids Movies, Quizzes & Crafts", "treasury_tab_kids_cinema", isKidsCartoonMode),
                    TreasuryTabSpec(0, if (strings.isEs) "Santoral (${m.santoralSaintsCount})" else "Santoral (${m.santoralSaintsCount})", "treasury_tab_saints", prefs.isFeatureEnabled(AppFeatureModule.SAINTS_COMPENDIUM)),
                    TreasuryTabSpec(28, if (strings.isEs) "🎬 Cine Familiar y Tutoriales (61+)" else "🎬 Family Cinema & Tutorials (61+)", "treasury_tab_family_cinema", true),
                    TreasuryTabSpec(29, if (strings.isEs) "🎮 Videojuegos de Fe (115+)" else "🎮 Faith Video Games (115+)", "treasury_tab_faith_video_games", !isKidsCartoonMode),
                    TreasuryTabSpec(26, if (strings.isEs) "✦ Reliquias, Autores y Acordes" else "✦ Relics, Authors & Chords", "treasury_tab_encyclopedia_v33", true),
                    TreasuryTabSpec(25, if (strings.isEs) "✦ Todas las Tradiciones (10)" else "✦ All Faiths Hub (10)", "treasury_tab_all_faiths_hub", true),
                    TreasuryTabSpec(20, if (strings.isEs) "★ Noticias Diarias • Fe y Tierra" else "★ Daily Faith & Earth News", "treasury_tab_sacred_news", !isKidsCartoonMode),
                    TreasuryTabSpec(21, if (strings.isEs) "Comunidad y Chat de Fe" else "Community Board & Chat", "treasury_tab_community_board", !isKidsCartoonMode),
                    TreasuryTabSpec(18, if (strings.isEs) "Cronología Santos ($liveChronoSaintsCount)" else "Saints Timeline ($liveChronoSaintsCount)", "treasury_tab_saints_timeline", prefs.isFeatureEnabled(AppFeatureModule.SAINTS_COMPENDIUM)),
                    TreasuryTabSpec(1, if (strings.isEs) "Museo de Arte y Reliquias ($liveMuseumArtCount)" else "Art Museum & Relics ($liveMuseumArtCount)", "treasury_tab_art_museum", prefs.isFeatureEnabled(AppFeatureModule.ART_MUSEUM)),
                    TreasuryTabSpec(2, if (strings.isEs) "Manuscritos y Códices (${m.manuscriptsCount})" else "Historic Manuscripts (${m.manuscriptsCount})", "treasury_tab_manuscripts", prefs.isFeatureEnabled(AppFeatureModule.MANUSCRIPTS)),
                    TreasuryTabSpec(3, if (strings.isEs) "${m.offlineBiblesCount} Biblias Offline e Historia" else "${m.offlineBiblesCount} Offline Bibles & History", "treasury_tab_world_bibles", prefs.isFeatureEnabled(AppFeatureModule.WORLD_BIBLES)),
                    TreasuryTabSpec(4, if (strings.isEs) "Plan Bíblico (${m.dailyBiblePlanDaysCount} Días)" else "Daily Bible Plan (${m.dailyBiblePlanDaysCount} Days)", "treasury_tab_daily_bible_plan", true),
                    TreasuryTabSpec(5, if (strings.isEs) "Biblioteca de Santos (${m.sacredClassicBooksCount})" else "Saints & Classics (${m.sacredClassicBooksCount})", "treasury_tab_sacred_library", prefs.isFeatureEnabled(AppFeatureModule.OFFLINE_LIBRARY)),
                    TreasuryTabSpec(6, if (strings.isEs) "Salmos y Emociones (${m.lifeMomentsPsalmsCount})" else "Psalms & Feelings (${m.lifeMomentsPsalmsCount})", "treasury_tab_life_moments", true),
                    TreasuryTabSpec(7, if (strings.isEs) "Apariciones (${m.apparitionsCount}) y Estigmas (${m.stigmataCount})" else "Apparitions (${m.apparitionsCount}) & Stigmata (${m.stigmataCount})", "treasury_tab_apparitions", !isKidsCartoonMode && prefs.isFeatureEnabled(AppFeatureModule.APPARITIONS)),
                    TreasuryTabSpec(8, if (strings.isEs) "Oraciones (${m.prayersCount}) y Novenas (${m.novenasCount})" else "Prayers (${m.prayersCount}) & Novenas (${m.novenasCount})", "treasury_tab_prayers_rosary", prefs.isFeatureEnabled(AppFeatureModule.PRAYERS_ROSARY)),
                    TreasuryTabSpec(23, if (strings.isEs) "Intercesores y Santos (${m.intercessorPetitionsCount})" else "Intercessors & Saints (${m.intercessorPetitionsCount})", "treasury_tab_intercessors", true),
                    TreasuryTabSpec(24, if (strings.isEs) "✦ Ángeles y 9 Coros (${m.angelsCompendiumCount})" else "✦ Angels & 9 Choirs (${m.angelsCompendiumCount})", "treasury_tab_angels", true),
                    TreasuryTabSpec(9, if (strings.isEs) "Historias Clásicas (${m.classicalStoriesCount})" else "Classical Stories (${m.classicalStoriesCount})", "treasury_tab_classical_stories", true),
                    TreasuryTabSpec(10, if (strings.isEs) "Misal y Ebooks ($liveEbooksCount)" else "Missal & Ebooks ($liveEbooksCount)", "treasury_tab_missal_downloads", prefs.isFeatureEnabled(AppFeatureModule.OFFLINE_LIBRARY)),
                    TreasuryTabSpec(11, "${strings.tabScriptures} (${m.scripturesPassagesCount})", "treasury_tab_scriptures", true),
                    TreasuryTabSpec(12, if (strings.isEs) "Catecismo Completo y Quiz" else "Full Catechism & Quiz", "treasury_tab_catechism", true),
                    TreasuryTabSpec(13, if (strings.isEs) "Iglesias Locales" else "Local Churches", "treasury_tab_local_churches", prefs.isFeatureEnabled(AppFeatureModule.SACRAMENTS_CHURCHES)),
                    TreasuryTabSpec(14, if (strings.isEs) "Gutenberg, Archive y Enlaces" else "Gutenberg, Archive & Links", "treasury_tab_resources", !isKidsCartoonMode && prefs.isFeatureEnabled(AppFeatureModule.OFFLINE_LIBRARY)),
                    TreasuryTabSpec(15, if (strings.isEs) "Bautismo, Comunión, Conf. y Matrimonio" else "Baptism, Communion, Conf. & Marriage", "treasury_tab_sacraments_prep", prefs.isFeatureEnabled(AppFeatureModule.SACRAMENTS_CHURCHES)),
                    TreasuryTabSpec(16, if (strings.isEs) "Música Sagrada (${m.totalMusicWorksCount})" else "Sacred Music (${m.totalMusicWorksCount})", "treasury_tab_sacred_music", prefs.isFeatureEnabled(AppFeatureModule.SACRED_MUSIC)),
                    TreasuryTabSpec(17, if (strings.isEs) "Glosario (${m.glossaryTermsCount}) y Mapas (${m.biblicalMapsCount})" else "Glossary (${m.glossaryTermsCount}) & Maps (${m.biblicalMapsCount})", "treasury_tab_glossary", true),
                    TreasuryTabSpec(19, if (strings.isEs) "Tierra, Clima y Medicina (${m.earthStewardshipTopicsCount})" else "Earth, Climate & Medicine (${m.earthStewardshipTopicsCount})", "treasury_tab_earth_stewardship", true),
                    TreasuryTabSpec(22, if (strings.isEs) "Hogar, Cómo Hacer (${m.familyHowToGuidesCount}) y Manuales (${m.familyHowToHandbooksCount})" else "Home How-To (${m.familyHowToGuidesCount}) & Handbooks (${m.familyHowToHandbooksCount})", "treasury_tab_family_home_howto", true)
                )
                baseTabs.filter { it.visible }
            }

            val selectedVisibleIndex = remember(selectedTab, allTreasuryTabs) {
                val idx = allTreasuryTabs.indexOfFirst { it.id == selectedTab }
                if (idx >= 0) idx else 0
            }

            LaunchedEffect(allTreasuryTabs) {
                if (allTreasuryTabs.none { it.id == selectedTab } && allTreasuryTabs.isNotEmpty()) {
                    selectedTab = allTreasuryTabs.first().id
                }
            }

            PrimaryScrollableTabRow(
                selectedTabIndex = selectedVisibleIndex,
                edgePadding = 12.dp,
                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.86f)
            ) {
                allTreasuryTabs.forEach { tabSpec ->
                    val isNewsTab = tabSpec.id == 20
                    Tab(
                        selected = selectedTab == tabSpec.id,
                        onClick = { selectedTab = tabSpec.id },
                        text = {
                            if (isNewsTab) {
                                Surface(
                                    color = if (selectedTab == 20) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.primaryContainer
                                    },
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = tabSpec.label,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (selectedTab == 20) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.onPrimaryContainer
                                        },
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                    )
                                }
                            } else {
                                Text(tabSpec.label)
                            }
                        },
                        modifier = Modifier.testTag(tabSpec.tag)
                    )
                }
            }

            if (selectedTab == 29 && !isKidsCartoonMode) {
                com.example.ui.components.FaithVideoGamesArchiveSection(
                    isEs = strings.isEs,
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onAskCompanion = onAskCompanion,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                )
            } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 10.dp,
                    bottom = 132.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item(key = "treasury_atmosphere_crest") {
                    SectionAtmosphereCrestBanner(
                        atmosphere = activeAtmosphere,
                        isEs = strings.isEs
                    )
                }

                // Sacred Section Liaisons (removable individually or globally in Settings)
                when (selectedTab) {
                    1 -> item(key = "liaison_art_museum") {
                        SectionLiaisonCard(
                            liaison = SacredLiaisonId.ST_MARY_MAGDALENE,
                            prefs = prefs,
                            isEs = strings.isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onAskCompanion = onAskCompanion,
                            onOpenSettings = onOpenStudio
                        )
                    }
                    5, 10, 14 -> item(key = "liaison_library_dual_$selectedTab") {
                        DualLibraryLiaisonsCard(
                            prefs = prefs,
                            isEs = strings.isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onAskCompanion = onAskCompanion,
                            onOpenSettings = onOpenStudio
                        )
                    }
                    12 -> item(key = "liaison_catechism_guadalupe") {
                        SectionLiaisonCard(
                            liaison = SacredLiaisonId.OUR_LADY_GUADALUPE,
                            prefs = prefs,
                            isEs = strings.isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onAskCompanion = onAskCompanion,
                            onOpenSettings = onOpenStudio
                        )
                    }
                    19 -> item(key = "liaison_earth_labre") {
                        SectionLiaisonCard(
                            liaison = SacredLiaisonId.ST_BENEDICT_LABRE,
                            prefs = prefs,
                            isEs = strings.isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onAskCompanion = onAskCompanion,
                            onOpenSettings = onOpenStudio
                        )
                    }
                    22 -> item(key = "liaison_home_bridget") {
                        SectionLiaisonCard(
                            liaison = SacredLiaisonId.ST_BRIDGET_SWEDEN,
                            prefs = prefs,
                            isEs = strings.isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onAskCompanion = onAskCompanion,
                            onOpenSettings = onOpenStudio
                        )
                    }
                    24 -> item(key = "liaison_angels_gabriel") {
                        SectionLiaisonCard(
                            liaison = SacredLiaisonId.ARCHANGEL_GABRIEL_ANGELS,
                            prefs = prefs,
                            isEs = strings.isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak,
                            onAskCompanion = onAskCompanion,
                            onOpenSettings = onOpenStudio
                        )
                    }
                }

                when (selectedTab) {
                    0 -> {
                        item {
                            SaintsCompendiumAndSantoralSection(
                                isEs = strings.isEs,
                                savedKeys = savedKeys,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark,
                                onAskCompanion = onAskCompanion,
                                onReflectInJournal = onReflectInJournal
                            )
                        }
                    }

                    1 -> {
                        item {
                            SacredArtMuseumSection(
                                isEs = strings.isEs,
                                savedKeys = savedKeys,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark,
                                onAskCompanion = onAskCompanion
                            )
                        }
                    }

                    2 -> {
                        item {
                            HistoricalManuscriptsSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCompanion = onAskCompanion
                            )
                        }
                    }

                    3 -> {
                        item {
                            WorldBiblesAndHistorySection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                selectedWorldBibleId = prefs.selectedWorldBibleId,
                                onSelectWorldBible = onSelectWorldBible,
                                onSpeak = onSpeak,
                                onAskCharacterLive = onAskCharacterLive
                            )
                        }
                    }

                    4 -> {
                        item {
                            DailyBibleReadingPlanSection(
                                prefs = prefs,
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                isListeningVoice = isListeningVoice,
                                onSpeakSegment = onSpeakSegment,
                                onStopSpeaking = onStopSpeaking,
                                onSaveBibleProgress = onSaveBibleProgress,
                                onSelectReaderCharacter = onSelectReaderCharacter,
                                onMarkDayCompleted = onMarkDayCompleted,
                                onAskCharacterLive = onAskCharacterLive,
                                onStartVoiceQuestion = onStartVoiceQuestion,
                                onStopVoiceQuestion = onStopVoiceQuestion
                            )
                        }
                    }

                    5 -> {
                        item {
                            SacredLiteratureLibrarySection(
                                isEs = strings.isEs,
                                savedKeys = savedKeys,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark,
                                onAskCharacterLive = onAskCharacterLive
                            )
                        }
                    }

                    6 -> {
                        item {
                            LifeMomentsScriptureSection(
                                prefs = prefs,
                                isEs = strings.isEs,
                                savedKeys = savedKeys,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark,
                                onAskCompanion = onAskCompanion,
                                onReflectInJournal = onReflectInJournal
                            )
                        }
                    }

                    7 -> {
                        item {
                            ApparitionsCompendiumSection(
                                isEs = strings.isEs,
                                maryVoicePreset = prefs.maryVoice,
                                savedKeys = savedKeys,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark,
                                onAskCompanion = onAskCompanion,
                                onReflectInJournal = onReflectInJournal
                            )
                        }
                    }

                    8 -> {
                        item {
                            PrayersRosaryNovenaContent(
                                prefs = prefs,
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak
                            )
                        }
                        item(key = "rosary_video_rail") {
                            com.example.ui.components.ContextualVideoRail(
                                sectionTag = "rosary",
                                titleEn = "Rosary & Prayer Films (Ad-Free)",
                                titleEs = "Videos del Rosario y Oración (Sin Anuncios)",
                                isEs = strings.isEs,
                                kidsOnly = isKidsCartoonMode
                            )
                        }
                    }

                    9 -> {
                        item {
                            ClassicalAnimatedStoriesContent(
                                prefs = prefs,
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCompanion = onAskCompanion
                            )
                        }
                    }

                    10 -> {
                        item {
                            DailyMassMissalAndResearchSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak
                            )
                        }
                    }

                    11 -> {
                        item(key = "deep_scripture_study_suite_item") {
                            DeepScriptureStudySuiteSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onReflectInJournal = onReflectInJournal
                            )
                        }

                        item(key = "scriptures_controls_header") {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    placeholder = { Text(strings.searchTreasuryHint) },
                                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                                    trailingIcon = {
                                        if (searchQuery.isNotEmpty()) {
                                            IconButton(onClick = { searchQuery = "" }) {
                                                Icon(
                                                    Icons.Rounded.Close,
                                                    contentDescription = if (strings.isEs) "Limpiar búsqueda" else "Clear search"
                                                )
                                            }
                                        }
                                    },
                                    singleLine = true,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("treasury_search_input")
                                )

                                // Quick Bible Version Switcher right inside scrollable Scriptures feed
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(availableTranslations) { translation ->
                                        FilterChip(
                                            selected = prefs.activeTranslation == translation,
                                            onClick = { onSelectTranslation(translation) },
                                            label = { Text("${translation.shortCode} • ${translation.displayName.substringBefore(" (")}") },
                                            modifier = Modifier.testTag("treasury_version_${translation.shortCode.lowercase()}")
                                        )
                                    }
                                }

                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(ScriptureTheme.entries) { theme ->
                                        FilterChip(
                                            selected = selectedTheme == theme,
                                            onClick = { selectedTheme = theme },
                                            label = { Text(strings.scriptureThemeLabel(theme)) }
                                        )
                                    }
                                }

                                Text(
                                    text = if (strings.isEs) {
                                        "Mostrando ${filteredScriptures.size} de ${OfflineScriptureData.offlineScriptures.size} pasajes (${prefs.activeTranslation.displayName})"
                                    } else {
                                        "Showing ${filteredScriptures.size} of ${OfflineScriptureData.offlineScriptures.size} passages (${prefs.activeTranslation.displayName})"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        if (filteredScriptures.isEmpty()) {
                            item {
                                Text(
                                    text = if (strings.isEs) {
                                        "Ningún pasaje coincidió con tu búsqueda. Prueba otra palabra o tema."
                                    } else {
                                        "No passages matched your search. Try another word or theme."
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        } else {
                            items(filteredScriptures, key = { it.id }) { passage ->
                                val isSaved = savedKeys.contains("${BookmarkType.SCRIPTURE.name}:${passage.id}")
                                val locTitle = OfflineTranslationsData.localizedTitle(passage, prefs.language)
                                val locRef = OfflineTranslationsData.localizedReference(passage, prefs.language)
                                val locText = OfflineTranslationsData.localizedPassageText(passage, prefs.activeTranslation)
                                TreasuryCard(
                                    badge = "${strings.scriptureThemeLabel(passage.theme)} • ${prefs.activeTranslation.shortCode}",
                                    title = locTitle,
                                    subtitle = locRef,
                                    preview = locText,
                                    voiceNote = null,
                                    isSaved = isSaved,
                                    strings = strings,
                                    onBookmarkClick = {
                                        onToggleBookmark(
                                            passage.id,
                                            BookmarkType.SCRIPTURE,
                                            locTitle,
                                            "$locRef (${prefs.activeTranslation.shortCode})"
                                        )
                                    },
                                    onClick = { readerItem = TreasuryReaderItem.Scripture(passage) }
                                )
                            }
                        }
                    }

                    12 -> {
                        item {
                            CatechismAndAdultQuizContent(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                requestedSectionId = requestedCatechismSectionId,
                                onConsumeRequestedSection = { requestedCatechismSectionId = null }
                            )
                        }
                    }

                    13 -> {
                        item {
                            LocalChurchesSection(isEs = strings.isEs)
                        }
                    }

                    14 -> {
                        item {
                            ExternalResourcesContent(isEs = strings.isEs)
                        }
                    }

                    15 -> {
                        item {
                            SacramentsPrepSection(
                                prefs = prefs,
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCharacterLive = onAskCharacterLive,
                                onOpenCatechismSection = { sectionId ->
                                    requestedCatechismSectionId = sectionId
                                    selectedTab = 12
                                }
                            )
                        }
                    }

                    16 -> {
                        item {
                            SacredMusicSanctuarySection(
                                isEs = strings.isEs,
                                onRequestSignIn = onRequestSignIn,
                                initialSubTab = musicInitialSubTab,
                                onOpenCommunitySharedMusic = {
                                    communityInitialSubTab = 4
                                    selectedTab = 21
                                }
                            )
                        }
                        item(key = "music_video_rail") {
                            com.example.ui.components.ContextualVideoRail(
                                sectionTag = "music",
                                titleEn = "Sacred Concerts & Guitar Tutorials",
                                titleEs = "Conciertos Sagrados y Tutoriales de Guitarra",
                                isEs = strings.isEs,
                                kidsOnly = isKidsCartoonMode
                            )
                        }
                    }

                    17 -> {
                        item {
                            ReligiousGlossarySection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCompanion = onAskCompanion
                            )
                        }
                    }

                    18 -> {
                        item {
                            SaintsCompendiumAndSantoralSection(
                                isEs = strings.isEs,
                                savedKeys = savedKeys,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark,
                                onAskCompanion = onAskCompanion,
                                onReflectInJournal = onReflectInJournal,
                                initialViewMode = 2
                            )
                        }
                        item(key = "saints_video_rail") {
                            com.example.ui.components.ContextualVideoRail(
                                sectionTag = "saints",
                                titleEn = "Saints & Faith Documentaries",
                                titleEs = "Documentales de Santos y Fe",
                                isEs = strings.isEs,
                                kidsOnly = isKidsCartoonMode
                            )
                        }
                    }

                    19 -> {
                        item {
                            EarthStewardshipSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCompanion = onAskCompanion,
                                onOpenDailyNews = { selectedTab = 20 }
                            )
                        }
                        item(key = "earth_video_rail") {
                            com.example.ui.components.ContextualVideoRail(
                                sectionTag = "earth",
                                titleEn = "Permaculture, Gardens & Earth-Care Tutorials",
                                titleEs = "Tutoriales de Permacultura y Cuidado de la Tierra",
                                isEs = strings.isEs,
                                kidsOnly = isKidsCartoonMode
                            )
                        }
                    }

                    20 -> {
                        item {
                            SacredNewsHubSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak
                            )
                        }
                    }

                    21 -> {
                        item {
                            CommunityBoardAndChatSection(
                                isEs = strings.isEs,
                                onRequestSignIn = onRequestSignIn,
                                initialSubTab = communityInitialSubTab,
                                onSaveWritingToJournal = onSaveCommunityWritingToJournal,
                                onOpenMusicCreator = {
                                    musicInitialSubTab = 3
                                    selectedTab = 16
                                },
                                onOpenKidsArtStudio = onOpenKidsArtStudio
                            )
                        }
                    }

                    22 -> {
                        item {
                            FamilyHomeAndHowToSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCompanion = onAskCompanion
                            )
                        }
                        item(key = "home_video_rail") {
                            com.example.ui.components.ContextualVideoRail(
                                sectionTag = "home",
                                titleEn = "Practical Home, First Aid & Sewing Tutorials",
                                titleEs = "Tutoriales Prácticos del Hogar, Primeros Auxilios y Costura",
                                isEs = strings.isEs,
                                kidsOnly = isKidsCartoonMode
                            )
                        }
                    }

                    23 -> {
                        item {
                            IntercessorGuideSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCompanion = onAskCompanion,
                                onReflectInJournal = onReflectInJournal,
                                onOpenSaintsCompendium = { selectedTab = 0 },
                                onOpenCommunityPrayersBoard = {
                                    communityInitialSubTab = 5
                                    selectedTab = 21
                                }
                            )
                        }
                    }

                    24 -> {
                        item {
                            AngelsSanctuarySection(
                                isEs = strings.isEs,
                                savedKeys = savedKeys,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark,
                                onAskCompanion = onAskCompanion
                            )
                        }
                    }

                    25 -> {
                        item {
                            MultiFaithTraditionsHubSection(
                                isEs = strings.isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak,
                                onAskCompanion = onAskCompanion
                            )
                        }
                    }

                    26 -> {
                        item {
                            SacredEncyclopediaExpansionSection(
                                isEs = strings.isEs,
                                onSpeak = { id, text ->
                                    onSpeak(id, text, VoiceProfile.Narrator)
                                }
                            )
                        }
                    }

                    27 -> {
                        item {
                            KidsMoviesEbooksCraftsHub(
                                isEs = strings.isEs,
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

                    28 -> {
                        item {
                            com.example.ui.components.FamilyCinemaSection(
                                isEs = strings.isEs,
                                kidsOnly = isKidsCartoonMode
                            )
                        }
                    }
                }
            }
            }
        }
    }

    val activeItem = readerItem
    if (activeItem != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { readerItem = null },
            sheetState = sheetState
        ) {
            TreasuryReaderSheetContent(
                item = activeItem,
                prefs = prefs,
                strings = strings,
                availableTranslations = availableTranslations,
                speakingId = speakingId,
                onSelectTranslation = onSelectTranslation,
                onOpenStudio = {
                    readerItem = null
                    onOpenStudio()
                },
                onSpeak = onSpeak,
                onAskCompanion = { question ->
                    readerItem = null
                    onAskCompanion(question)
                },
                onReflectInJournal = { ref, title ->
                    readerItem = null
                    onReflectInJournal(ref, title)
                }
            )
        }
    }
    }
}

@Composable
private fun TreasuryCard(
    badge: String,
    title: String,
    subtitle: String,
    preview: String,
    voiceNote: String?,
    isSaved: Boolean,
    strings: AppStrings,
    onBookmarkClick: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                IconButton(onClick = onBookmarkClick) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (isSaved) {
                            if (strings.isEs) "Quitar guardado" else "Remove bookmark"
                        } else {
                            if (strings.isEs) "Guardar" else "Save bookmark"
                        },
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            if (!voiceNote.isNullOrBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RecordVoiceOver,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = voiceNote,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            Text(
                text = preview,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun TreasuryReaderSheetContent(
    item: TreasuryReaderItem,
    prefs: UserPreferencesState,
    strings: AppStrings,
    availableTranslations: List<BibleTranslation>,
    speakingId: String?,
    onSelectTranslation: (BibleTranslation) -> Unit,
    onOpenStudio: () -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        when (item) {
            is TreasuryReaderItem.Scripture -> {
                val p = item.item
                val locTitle = OfflineTranslationsData.localizedTitle(p, prefs.language)
                val locRef = OfflineTranslationsData.localizedReference(p, prefs.language)
                val locText = OfflineTranslationsData.localizedPassageText(p, prefs.activeTranslation)
                val locInsight = OfflineTranslationsData.localizedInsight(p, prefs.language)
                val locFamily = OfflineTranslationsData.localizedFamilyApplication(p, prefs.language)
                val lensNote = OfflineTranslationsData.interpretationNote(prefs.interpretationLens, prefs.language)
                val audioId = "reader_${p.id}_${prefs.activeTranslation.name}"
                val isSpeaking = speakingId == audioId

                ReaderHeaderRow(
                    title = locTitle,
                    subtitle = "$locRef • ${prefs.activeTranslation.displayName}",
                    isSpeaking = isSpeaking,
                    strings = strings,
                    onToggleAudio = {
                        onSpeak(
                            audioId,
                            "$locTitle, $locRef. $locText $locInsight",
                            VoiceProfile.Narrator
                        )
                    }
                )

                // Live multi-translation switcher right inside reader
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (strings.isEs) "Comparar Traducciones:" else "Compare Translations:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(availableTranslations) { translation ->
                            FilterChip(
                                selected = prefs.activeTranslation == translation,
                                onClick = { onSelectTranslation(translation) },
                                label = { Text(translation.shortCode) }
                            )
                        }
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = locText,
                            style = MaterialTheme.typography.bodyLarge,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${prefs.activeTranslation.displayName} — ${if (strings.isEs) prefs.activeTranslation.styleDescriptionEs else prefs.activeTranslation.styleDescriptionEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }

                // Active Interpretation Perspective card
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = if (strings.isEs) prefs.interpretationLens.labelEs else prefs.interpretationLens.labelEn,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            TextButton(onClick = onOpenStudio) {
                                Text(if (strings.isEs) "Cambiar" else "Change")
                            }
                        }
                        Text(
                            text = lensNote,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                ReaderSection(if (strings.isEs) "Sabiduría Espiritual" else "Spiritual Insight", locInsight)
                ReaderSection(if (strings.isEs) "Para la Familia y el Día a Día" else "For Family & Daily Life", locFamily)
                ReaderActionsRow(
                    strings = strings,
                    onAsk = {
                        val prompt = if (strings.isEs) {
                            "¿Pueden Jesús y Madre María ayudarme a comprender $locTitle ($locRef) en la versión ${prefs.activeTranslation.displayName} con una perspectiva ${prefs.interpretationLens.labelEs}?"
                        } else {
                            "Can Jesus and Mother Mary help me understand $locTitle ($locRef) in the ${prefs.activeTranslation.displayName} style through a ${prefs.interpretationLens.labelEn} lens?"
                        }
                        onAskCompanion(prompt)
                    },
                    onJournal = { onReflectInJournal(locRef, locTitle) }
                )
            }

            is TreasuryReaderItem.Saint -> {
                val s = item.item
                val voiceSig = SaintVoiceCatalog.forSaint(s.id)
                val voiceProfile = VoiceProfile.Saint(voiceSig, s.name)
                val voiceLabel = if (strings.isEs) voiceSig.voiceLabelEs else voiceSig.voiceLabelEn
                val audioId = "reader_${s.id}"
                val isSpeaking = speakingId == audioId

                ReaderHeaderRow(
                    title = s.name,
                    subtitle = "${s.title} • ${s.eraAndPlace}",
                    isSpeaking = isSpeaking,
                    strings = strings,
                    onToggleAudio = {
                        val narration = if (strings.isEs) {
                            "Soy ${s.name}. ${s.biography} Visión espiritual: ${s.visionOrMysticalInsight} ${s.quote}"
                        } else {
                            "I am ${s.name}. ${s.biography} Vision and mystical insight: ${s.visionOrMysticalInsight} ${s.quote}"
                        }
                        onSpeak(audioId, narration, voiceProfile)
                    }
                )

                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RecordVoiceOver,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (strings.isEs) {
                                "Voz propia del santo: $voiceLabel"
                            } else {
                                "Distinct saint voice: $voiceLabel"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(s.virtues) { virtue ->
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = virtue,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
                ReaderSection(if (strings.isEs) "Vida y Testimonio" else "Life & Witness", s.biography)
                ReaderSection(if (strings.isEs) "Visión e Inspiración Mística" else "Vision & Mystical Insight", s.visionOrMysticalInsight)
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "“${s.quote}”",
                        style = MaterialTheme.typography.titleLarge,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier.padding(14.dp)
                    )
                }
                ReaderSection(if (strings.isEs) "Enseñanza Universal" else "Universal Lesson for All", s.universalLesson)
                ReaderActionsRow(
                    strings = strings,
                    onAsk = {
                        val prompt = if (strings.isEs) {
                            "Cuéntenme más sobre ${s.name} y cómo nuestra familia puede vivir sus virtudes hoy."
                        } else {
                            "Tell me more about ${s.name} and how our family can live their virtues today."
                        }
                        onAskCompanion(prompt)
                    },
                    onJournal = {
                        val title = if (strings.isEs) "Inspirado por ${s.name}" else "Inspired by ${s.name}"
                        onReflectInJournal(s.name, title)
                    }
                )
            }

            is TreasuryReaderItem.Apparition -> {
                val a = item.item
                val audioId = "reader_${a.id}"
                val isSpeaking = speakingId == audioId
                ReaderHeaderRow(
                    title = a.title,
                    subtitle = "${a.locationAndYear} • ${a.visionary}",
                    isSpeaking = isSpeaking,
                    strings = strings,
                    onToggleAudio = {
                        val narration = if (strings.isEs) {
                            "${a.title}, ${a.locationAndYear}. ${a.summary} Mensaje de la Santísima Madre María: ${a.messageOfMary} ${a.keyQuote}"
                        } else {
                            "${a.title}, ${a.locationAndYear}. ${a.summary} Message of Holy Mother Mary: ${a.messageOfMary} ${a.keyQuote}"
                        }
                        onSpeak(audioId, narration, VoiceProfile.Mary(prefs.maryVoice))
                    }
                )
                ReaderSection(if (strings.isEs) "El Encuentro" else "The Encounter", a.summary)
                ReaderSection(if (strings.isEs) "Mensaje de la Santísima Madre María" else "Message of Holy Mother Mary", a.messageOfMary)
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "“${a.keyQuote}”",
                        style = MaterialTheme.typography.titleLarge,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier.padding(14.dp)
                    )
                }
                ReaderSection(if (strings.isEs) "Vivir Esta Gracia Hoy" else "Living This Grace Today", a.livingVirtue)
                ReaderActionsRow(
                    strings = strings,
                    onAsk = {
                        val prompt = if (strings.isEs) {
                            "Santísima Madre María y Jesús, compartan conmigo el corazón de ${a.title} y su mensaje de paz."
                        } else {
                            "Holy Mother Mary and Jesus, share with me the heart of ${a.title} and its message of peace."
                        }
                        onAskCompanion(prompt)
                    },
                    onJournal = {
                        val title = if (strings.isEs) "Reflexión sobre ${a.title}" else "Reflection on ${a.title}"
                        onReflectInJournal(a.title, title)
                    }
                )
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun ReaderHeaderRow(
    title: String,
    subtitle: String,
    isSpeaking: Boolean,
    strings: AppStrings,
    onToggleAudio: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        FilledTonalButton(onClick = onToggleAudio) {
            Icon(
                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(if (isSpeaking) strings.stop else strings.listen)
        }
    }
}

@Composable
private fun ReaderSection(heading: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = heading,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.secondary
        )
        Text(
            text = body,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun ReaderActionsRow(
    strings: AppStrings,
    onAsk: () -> Unit,
    onJournal: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Button(
            onClick = onAsk,
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(strings.discussWithAi)
        }
        FilledTonalButton(
            onClick = onJournal,
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Rounded.EditNote, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(strings.navJournal)
        }
    }
}

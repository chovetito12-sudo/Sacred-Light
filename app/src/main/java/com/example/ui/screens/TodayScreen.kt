package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.Church
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Museum
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SignLanguage
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.MarianIndigo
import com.example.ui.theme.SanctuaryBorderGold
import com.example.BuildConfig
import com.example.R
import com.example.util.AppUpdateAndSupportHelper
import com.example.data.model.AppFeatureModule
import com.example.data.model.AppGuiLayout
import com.example.data.model.DailyDevotional
import com.example.data.model.UserPreferencesState
import com.example.data.offline.AppStrings
import com.example.data.offline.BibleReaderCharacter
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineCatechismAndStoriesData
import com.example.data.offline.SacredLightCatalogMetrics
import com.example.data.offline.OfflineDailyBiblePlanData
import com.example.data.offline.OfflineKidsGardenData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineSaintsCompendium
import com.example.media.SacredMusicTrack
import com.example.media.VoiceProfile
import com.example.ui.components.CompactMoodMusicBar
import com.example.ui.components.CoreFaithAndLovePrimerCard
import com.example.ui.components.FrontPageDailyNewsPreviewCard
import com.example.ui.components.PrivacyPolicyDialog

private val aiDevotionalThemesEn = listOf(
    "Family Harmony & Forgiveness",
    "Caring for God's Earth & Creatures",
    "Respect & Love for All Peoples",
    "Peace When Worried",
    "Gratitude & Humility"
)

private val aiDevotionalThemesEs = listOf(
    "Armonía Familiar y Perdón",
    "Cuidado de la Tierra y los Animales",
    "Amor y Respeto Para Todos los Pueblos",
    "Paz Ante la Preocupación",
    "Gratitud y Humildad"
)

@Composable
fun TodayScreen(
    devotional: DailyDevotional,
    prefs: UserPreferencesState,
    strings: AppStrings,
    isGeneratingDevotional: Boolean,
    devotionalError: String?,
    isBookmarked: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onNextOfflineDevotional: () -> Unit,
    onGenerateAiDevotional: (String) -> Unit,
    onToggleBookmark: () -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit,
    onOpenConverse: () -> Unit,
    onOpenKidsStories: () -> Unit,
    onOpenKidsTab: (Int) -> Unit = { onOpenKidsStories() },
    onOpenHomeschoolAcademy: () -> Unit = onOpenKidsStories,
    onOpenTreasuryTab: (Int) -> Unit,
    onOpenStudio: () -> Unit,
    onSwitchKidsOnlyMode: (Boolean) -> Unit,
    onAskCompanionPrompt: (String) -> Unit = { onOpenConverse() },
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val liveMuseumArtCount = remember(context) { SacredLightCatalogMetrics.offlineMuseumArtworksCount(context) }
    val liveChronoSaintsCount = remember(context) { SacredLightCatalogMetrics.chronologicalSaintsCount(context) }
    val audioId = "devotional_${devotional.id}"
    val isSpeaking = speakingId == audioId
    val kidsMode = prefs.kidsMode
    val themes = if (strings.isEs) aiDevotionalThemesEs else aiDevotionalThemesEn
    var showPrivacyPolicy by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (kidsMode || prefs.kidsOnlyMode) {
                item(key = "today_kids_cartoon_adventure_card") {
                    var starKindWord by remember { mutableStateOf(false) }
                    var starHelpFamily by remember { mutableStateOf(false) }
                    var starThankGod by remember { mutableStateOf(false) }
                    val earnedCount = listOf(starKindWord, starHelpFamily, starThankGod).count { it }
                    val kidVerseEn = "“Be kind and loving to one another, forgiving each other, just as God loves you!” — Ephesians 4:32"
                    val kidVerseEs = "“¡Sean amables y cariñosos unos con otros, perdonándose como Dios los ama!” — Efesios 4:32"
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9E6)),
                        border = BorderStroke(3.dp, Color(0xFF2D2A5E)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("today_kids_cartoon_adventure_card")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0xFFFFF2B2), Color(0xFFFFE5EE), Color(0xFFE0F6FF))
                                    )
                                )
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (strings.isEs) "🌈 ¡Hola, Súper Explorador!" else "🌈 Hi, Super Faith Explorer!",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF2D2A5E)
                                )
                                Surface(
                                    color = Color(0xFFFFB703),
                                    shape = RoundedCornerShape(50),
                                    border = BorderStroke(2.dp, Color(0xFF2D2A5E))
                                ) {
                                    Text(
                                        text = "⭐ $earnedCount/3",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFF2D2A5E),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Surface(
                                color = Color.White,
                                shape = RoundedCornerShape(18.dp),
                                border = BorderStroke(2.dp, Color(0xFF38BDF8)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = if (strings.isEs) kidVerseEs else kidVerseEn,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF2D2A5E),
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = {
                                            onSpeak(
                                                "kids_daily_verse",
                                                if (strings.isEs) kidVerseEs else kidVerseEn,
                                                OfflineKidsGardenData.juanDiegoVoice
                                            )
                                        },
                                        modifier = Modifier.testTag("kids_daily_verse_speak_btn")
                                    ) {
                                        Icon(
                                            imageVector = if (speakingId == "kids_daily_verse") Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = if (strings.isEs) "Escuchar versículo" else "Listen to verse",
                                            tint = Color(0xFFFF5E7E)
                                        )
                                    }
                                }
                            }
                            Text(
                                text = if (strings.isEs) "✨ Misiones de Bondad de Hoy (Toca para ganar estrellas):" else "✨ Today's Kindness Star Missions (Tap to collect!):",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2D2A5E)
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                item {
                                    AssistChip(
                                        onClick = { starKindWord = !starKindWord },
                                        label = {
                                            Text(
                                                if (starKindWord) (if (strings.isEs) "⭐ ¡Palabra Amable!" else "⭐ Kind Word!")
                                                else (if (strings.isEs) "💛 Decir algo amable" else "💛 Say a kind word")
                                            )
                                        },
                                        modifier = Modifier.testTag("kids_mission_kind_word")
                                    )
                                }
                                item {
                                    AssistChip(
                                        onClick = { starHelpFamily = !starHelpFamily },
                                        label = {
                                            Text(
                                                if (starHelpFamily) (if (strings.isEs) "⭐ ¡Ayudé en Casa!" else "⭐ Helped Family!")
                                                else (if (strings.isEs) "🏡 Ayudar a mi familia" else "🏡 Help my family")
                                            )
                                        },
                                        modifier = Modifier.testTag("kids_mission_help_family")
                                    )
                                }
                                item {
                                    AssistChip(
                                        onClick = { starThankGod = !starThankGod },
                                        label = {
                                            Text(
                                                if (starThankGod) (if (strings.isEs) "⭐ ¡Gracias Dios!" else "⭐ Thanked God!")
                                                else (if (strings.isEs) "🙏 Dar gracias a Dios" else "🙏 Say thank-you prayer")
                                            )
                                        },
                                        modifier = Modifier.testTag("kids_mission_thank_god")
                                    )
                                }
                            }
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                item {
                                    Button(
                                        onClick = onOpenKidsStories,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFFFF5E7E),
                                            contentColor = Color.White
                                        ),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("kids_today_movies_btn")
                                    ) {
                                        Text(if (strings.isEs) "🎬 Películas, Juegos y Cantos" else "🎬 Movies, Games & Sing-Alongs")
                                    }
                                }
                                item {
                                    Button(
                                        onClick = onOpenConverse,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF10B981),
                                            contentColor = Color.White
                                        ),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("kids_today_chat_btn")
                                    ) {
                                        Text(if (strings.isEs) "💬 Hablar con Amigos" else "💬 Talk to Friends")
                                    }
                                }
                                item {
                                    Button(
                                        onClick = onOpenHomeschoolAcademy,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF38BDF8),
                                            contentColor = Color(0xFF2D2A5E)
                                        ),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("kids_today_school_btn")
                                    ) {
                                        Text(if (strings.isEs) "🏫 Escuela Divertida K–6" else "🏫 Fun K–6 Academy")
                                    }
                                }
                            }
                        }
                    }
                }
                item(key = "today_kids_garden_friends_bar") {
                    com.example.ui.components.KidsGardenFriendsBar(
                        isEs = strings.isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak,
                        onChatWithFriend = { persona ->
                            val prompt = if (strings.isEs) {
                                "¡Hola ${persona.nameEs}! ¿Me das un mensaje alegre para hoy?"
                            } else {
                                "Hi ${persona.nameEn}! Can you share a cheerful message for today?"
                            }
                            onAskCompanionPrompt(prompt)
                        }
                    )
                }
            }

            // Front-Page Quick-Launch Buttons Hub (1-Tap access to every flagship v36.0 studio & treasury wing)
            item(key = "v36_front_page_quick_launch_hub") {
                val isEs = strings.isEs
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    border = BorderStroke(1.5.dp, SanctuaryBorderGold.copy(alpha = 0.65f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("front_page_quick_launch_hub")
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = if (isEs) "⚡ Acceso Rápido al Santuario" else "⚡ Quick-Launch Sanctuary Hub",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "v${BuildConfig.VERSION_NAME}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        val quickLinks = remember(isEs) {
                            listOf(
                                Triple(if (isEs) "🕊️ Oraciones y Latín" else "🕊️ Original & Latin Prayers", "ql_prayers") { onOpenTreasuryTab(8) },
                                Triple(if (isEs) "🏛️ Museo y 36 Amuletos" else "🏛️ Museum & 36 Amulets", "ql_museum_amulets") { onOpenTreasuryTab(1) },
                                Triple(if (isEs) "🎨 Arte Infantil (50)" else "🎨 Kids Art Studio (50)", "ql_kids_art") { onOpenKidsTab(8) },
                                Triple(if (isEs) "🎹 Estudio Musical (96)" else "🎹 Kids Music Studio (96)", "ql_kids_music") { onOpenKidsTab(9) },
                                Triple(if (isEs) "🏁 31 Juegos y Carreras" else "🏁 31 Games & Racing", "ql_kids_games") { onOpenKidsTab(1) },
                                Triple(if (isEs) "🏫 Escuela K–6 + PDFs" else "🏫 K–6 Homeschool + PDFs", "ql_homeschool") { onOpenKidsTab(3) },
                                Triple(if (isEs) "🎬 Cine Familiar (61+)" else "🎬 Family Cinema (61+)", "ql_cinema") { onOpenTreasuryTab(28) },
                                Triple(if (isEs) "🎵 Música y 52 Coros" else "🎵 Sacred Music & 52 Choirs", "ql_music") { onOpenTreasuryTab(16) },
                                Triple(if (isEs) "📖 229 Biblias Offline" else "📖 229 Offline Bibles", "ql_bibles") { onOpenTreasuryTab(3) },
                                Triple(if (isEs) "✨ Santos y Ángeles" else "✨ Saints & Angels", "ql_saints") { onOpenTreasuryTab(0) },
                                Triple(if (isEs) "💬 Comunidad y Chat" else "💬 Kindness Community", "ql_community") { onOpenTreasuryTab(21) },
                                Triple(if (isEs) "🎼 Secuenciador 64-Pasos" else "🎼 64-Step Sequencer", "ql_sequencer") { onOpenKidsTab(10) }
                            )
                        }
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(quickLinks) { (label, tag, action) ->
                                FilledTonalButton(
                                    onClick = action,
                                    shape = RoundedCornerShape(16.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                    modifier = Modifier.testTag(tag)
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(196.dp)
                        ) {
                            Image(
                                painter = painterResource(
                                    id = if (kidsMode) {
                                        R.drawable.img_kids_stories_banner_1798035484369
                                    } else {
                                        R.drawable.img_hero_sanctuary_1798035482719
                                    }
                                ),
                                contentDescription = if (kidsMode) {
                                    "Cheerful meadow with lambs and rainbow"
                                } else {
                                    "Sunlit Galilee hillside overlooking calm waters"
                                },
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color(0x14000000),
                                                Color(0x66192A4C)
                                            )
                                        )
                                    )
                            )
                            Surface(
                                color = MarianIndigo.copy(alpha = 0.88f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, CandleGoldBright.copy(alpha = 0.7f)),
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(14.dp)
                                    .testTag("today_hero_version_badge")
                            ) {
                                Text(
                                    text = if (strings.isEs) "v${BuildConfig.VERSION_NAME} • Compendio" else "v${BuildConfig.VERSION_NAME} • Compendium",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFF5DC),
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                                )
                            }
                            Surface(
                                color = CandleGoldLight.copy(alpha = 0.94f),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(14.dp)
                            ) {
                                Text(
                                    text = if (kidsMode) {
                                        if (strings.isEs) "Paz Infantil y Familiar" else "Kids & Family Peace"
                                    } else {
                                        devotional.timeLabel
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MarianIndigo,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = if (kidsMode) {
                                    strings.heroTitleKids
                                } else if (strings.isEs) {
                                    "Evangelio Diario y Reflexión"
                                } else {
                                    "Daily Gospel & Reflection"
                                },
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "“${devotional.scriptureVerse}”",
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "— ${devotional.scriptureReference}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Surface(
                                        onClick = {
                                            val speech = "${devotional.title}. ${devotional.scriptureReference}. ${devotional.scriptureVerse} ${devotional.reflection}"
                                            onSpeak(audioId, speech, VoiceProfile.Narrator)
                                        },
                                        shape = RoundedCornerShape(50),
                                        color = CandleGoldBright,
                                        modifier = Modifier.testTag("today_hero_listen_pill")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                                        ) {
                                            Icon(
                                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = if (strings.isEs) "Escuchar Evangelio" else "Listen to Daily Gospel",
                                                tint = MarianIndigo,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Text(
                                                text = if (isSpeaking) {
                                                    if (strings.isEs) "Detener" else "Stop"
                                                } else if (strings.isEs) "Escuchar" else "Listen",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = MarianIndigo
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Front-of-App Core Faith & Universal Love Primer (Latria, Dulia, Hyperdulia, Catholic, Ecumenism & Names of God)
            if (!prefs.kidsOnlyMode) {
                item {
                    CoreFaithAndLovePrimerCard(
                        isEs = strings.isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak,
                        onOpenEarthCare = { onOpenTreasuryTab(19) },
                        onOpenConverse = onOpenConverse
                    )
                }

                // Revolving Daily Prayer, Devotional & Reflection Card (rotates automatically every day)
                item {
                    com.example.ui.components.FrontPageRevolvingDailyDevotionCard(
                        isEs = strings.isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak,
                        onReflectInJournal = onReflectInJournal,
                        onOpenConverse = onOpenConverse
                    )
                }

                // Daily Gospel Reading & Reflection Card (Matthew, Mark, Luke & John — rotates daily)
                item {
                    com.example.ui.components.FrontPageDailyGospelCard(
                        isEs = strings.isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak,
                        onReflectInJournal = { title, body, ref ->
                            onReflectInJournal(title, "$body\n\n— $ref")
                        },
                        onOpenConverse = onOpenConverse
                    )
                }

                // Auto-Revolving Story-Matched Sacred Artwork Banner (2,564+ Grand Museum Archive)
                item {
                    com.example.ui.components.AutoRevolvingSacredArtBanner(
                        isEs = strings.isEs,
                        matchQuery = "${devotional.title} ${devotional.scriptureReference}",
                        kidsStorybookMode = false,
                        onOpenMuseum = { onOpenTreasuryTab(1) }
                    )
                }

                // Front-Page Daily News Preview (Earth, Science, Space & Multi-Perspective Faith News)
                item {
                    FrontPageDailyNewsPreviewCard(
                        isEs = strings.isEs,
                        onOpenFullNews = { onOpenTreasuryTab(20) }
                    )
                }
            }

            // Today's Saint(s) of the Day — Santoral Spotlight (hidden if user disabled Saints or chose Simple & Calm)
            if (!prefs.kidsOnlyMode &&
                prefs.isFeatureEnabled(AppFeatureModule.SAINTS_COMPENDIUM) &&
                prefs.guiLayout != AppGuiLayout.SIMPLE_CALM
            ) {
                item {
                    val todaysSaints = OfflineSaintsCompendium.todaysSaints()
                    val firstSaint = todaysSaints.firstOrNull()
                    if (firstSaint != null) {
                        val todayDateLabel = OfflineSaintsCompendium.formatFeastDate(
                            firstSaint.month,
                            firstSaint.day,
                            strings.isEs
                        )
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (strings.isEs) {
                                                "Santoral de Hoy • $todayDateLabel (${OfflineSaintsCompendium.allSaints.size} Santos)"
                                            } else {
                                                "Today's Santoral • $todayDateLabel (${OfflineSaintsCompendium.allSaints.size} Saints)"
                                            },
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = if (todaysSaints.size > 1) {
                                                if (strings.isEs) "${todaysSaints.size} Santos Celebrados Hoy" else "${todaysSaints.size} Saints Celebrated Today"
                                            } else {
                                                firstSaint.displayName(strings.isEs)
                                            },
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                    }
                                    FilledTonalButton(
                                        onClick = { onOpenTreasuryTab(0) },
                                        modifier = Modifier.testTag("today_open_santoral_button")
                                    ) {
                                        Text(if (strings.isEs) "Ver Santoral" else "Santoral")
                                    }
                                }

                                todaysSaints.forEach { saint ->
                                    val sAudioId = "today_saint_${saint.id}"
                                    val sSpeaking = speakingId == sAudioId
                                    val voiceProf = OfflineSaintsCompendium.voiceProfileFor(saint, strings.isEs)
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { onOpenTreasuryTab(0) }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            Image(
                                                painter = painterResource(id = saint.artworkRes),
                                                contentDescription = saint.displayName(strings.isEs),
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .size(54.dp)
                                                    .clip(RoundedCornerShape(12.dp))
                                            )
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = saint.displayName(strings.isEs),
                                                    style = MaterialTheme.typography.titleSmall
                                                )
                                                Text(
                                                    text = saint.displayTitle(strings.isEs),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                                Text(
                                                    text = saint.displayBio(strings.isEs),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 2
                                                )
                                            }
                                            IconButton(
                                                onClick = {
                                                    val narration = if (strings.isEs) {
                                                        "Santo del día, $todayDateLabel: ${saint.nameEs}. ${saint.bioEs} ${saint.quoteEs}"
                                                    } else {
                                                        "Saint of the day, $todayDateLabel: ${saint.nameEn}. ${saint.bioEn} ${saint.quoteEn}"
                                                    }
                                                    onSpeak(sAudioId, narration, voiceProf)
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = if (sSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                    contentDescription = if (strings.isEs) "Escuchar historia del santo" else "Listen to saint story",
                                                    tint = MaterialTheme.colorScheme.primary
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

            // Quick-Explore Grid (or Kids-Only Garden Banner when in Kids-Only Edition)
            item {
                if (prefs.kidsOnlyMode) {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ChildCare,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(26.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (strings.isEs) "Edición Solo Niños Activa" else "Kids-Only Garden Edition Active",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                    Text(
                                        text = if (strings.isEs) {
                                            "Enfocada en el Jardín de San Juan Diego, juegos, cuentos, ángeles y voz infantil."
                                        } else {
                                            "Focused on Saint Juan Diego's Kids Garden, stories, games, angels & kids chat."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = onOpenKidsStories,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("today_kids_only_open_garden")
                                ) {
                                    Text(if (strings.isEs) "Ir al Jardín" else "Open Kids Garden")
                                }
                                OutlinedButton(
                                    onClick = { onSwitchKidsOnlyMode(false) },
                                    modifier = Modifier.testTag("today_switch_to_full_edition")
                                ) {
                                    Text(if (strings.isEs) "Versión Completa" else "Full Edition")
                                }
                            }
                        }
                    }
                } else {
                    val saintsCount = OfflineSaintsCompendium.allSaints.size
                    val momentsCount = OfflineLifeMomentsScriptureData.entries.size
                    val apparitionsCount = OfflineApparitionsCompendiumData.allApparitions.size
                    val prayersCount = OfflinePrayersAndRosaryData.prayers.size
                    val novenasCount = OfflinePrayersAndRosaryData.novenas.size
                    val classicalCount = OfflineCatechismAndStoriesData.classicalAnimatedStories.size
                    val kidsStoriesCount = OfflineKidsGardenData.allKidsStoriesFor(prefs.language).size
                    val plan = OfflineDailyBiblePlanData.readingPlan
                    val savedDay = plan[prefs.dailyBibleDayIndex.coerceIn(0, plan.lastIndex)]
                    val savedChar = BibleReaderCharacter.fromKey(prefs.dailyBibleReaderCharacter)

                    data class HomeFeatureTileSpec(
                        val tag: String,
                        val title: String,
                        val subtitle: String,
                        val icon: ImageVector,
                        val color: Color,
                        val fullWidth: Boolean = false,
                        val onClick: () -> Unit
                    )

                    val enabledTiles = buildList {
                        add(
                            HomeFeatureTileSpec(
                                tag = "today_tile_daily_bible_plan",
                                title = if (strings.isEs) {
                                    "Lectura Bíblica Diaria • Día ${savedDay.dayNumber}"
                                } else {
                                    "Daily Bible Reading • Day ${savedDay.dayNumber}"
                                },
                                subtitle = if (strings.isEs) {
                                    "Continúa Parte ${prefs.dailyBibleSegmentIndex + 1} con ${savedChar.labelEs}"
                                } else {
                                    "Resume Part ${prefs.dailyBibleSegmentIndex + 1} with ${savedChar.labelEn}"
                                },
                                icon = Icons.AutoMirrored.Rounded.MenuBook,
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
                                fullWidth = prefs.guiLayout != AppGuiLayout.VISUAL_TILE_HUB,
                                onClick = { onOpenTreasuryTab(4) }
                            )
                        )
                        if (prefs.guiLayout == AppGuiLayout.SIMPLE_CALM) {
                            if (prefs.isFeatureEnabled(AppFeatureModule.PRAYERS_ROSARY)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_rosary",
                                        title = if (strings.isEs) "Oraciones y Rosario" else "Prayers & Rosary",
                                        subtitle = if (strings.isEs) "$prayersCount oraciones • $novenasCount novenas" else "$prayersCount prayers • $novenasCount novenas",
                                        icon = Icons.Rounded.Spa,
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.78f),
                                        fullWidth = true,
                                        onClick = { onOpenTreasuryTab(8) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.SACRED_MUSIC)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_sacred_music",
                                        title = if (strings.isEs) "Música Sagrada Offline" else "Offline Sacred Music",
                                        subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.offlineMusicTracksCount} pistas • ${SacredLightCatalogMetrics.hymnsCount} himnos • ${SacredLightCatalogMetrics.midiWorksCount} MIDIs" else "${SacredLightCatalogMetrics.offlineMusicTracksCount} tracks • ${SacredLightCatalogMetrics.hymnsCount} hymns • ${SacredLightCatalogMetrics.midiWorksCount} MIDIs",
                                        icon = Icons.Rounded.MusicNote,
                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.80f),
                                        fullWidth = true,
                                        onClick = { onOpenTreasuryTab(16) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.CONVERSE_AI)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_simple_converse",
                                        title = if (strings.isEs) "Conversar con Jesús y María" else "Talk with Jesus & Mary",
                                        subtitle = if (strings.isEs) "Charla por voz y texto (incluso sin internet)" else "Voice & text companion (works offline too)",
                                        icon = Icons.Rounded.RecordVoiceOver,
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                                        fullWidth = true,
                                        onClick = onOpenConverse
                                    )
                                )
                            }
                        } else {
                            if (prefs.isFeatureEnabled(AppFeatureModule.WORLD_BIBLES)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_world_bibles",
                                        title = if (strings.isEs) "${SacredLightCatalogMetrics.offlineBiblesCount} Biblias 100% Offline" else "${SacredLightCatalogMetrics.offlineBiblesCount} Offline Bibles",
                                        subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.bibleHistoryChaptersCount} cap. Historia Bíblica • ${SacredLightCatalogMetrics.interpretationPerspectivesCount} perspectivas" else "${SacredLightCatalogMetrics.bibleHistoryChaptersCount}-ch Bible History • ${SacredLightCatalogMetrics.interpretationPerspectivesCount} perspectives",
                                        icon = Icons.AutoMirrored.Rounded.MenuBook,
                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.88f),
                                        onClick = { onOpenTreasuryTab(3) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.HOMESCHOOL)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_homeschool_academy",
                                        title = if (strings.isEs) "Escuela K–6 en Casa" else "K–6 Faith Homeschool",
                                        subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.homeschoolLessonsCount} lecciones offline • 7 materias y tutores IA" else "${SacredLightCatalogMetrics.homeschoolLessonsCount} offline lessons • 7 subjects & AI tutors",
                                        icon = Icons.Rounded.School,
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.88f),
                                        onClick = onOpenHomeschoolAcademy
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.ART_MUSEUM)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_art_museum",
                                        title = if (strings.isEs) "Museo de Arte y Reliquias" else "Art Museum & Relics",
                                        subtitle = if (strings.isEs) "$liveMuseumArtCount obras offline, estatuas y reliquias" else "$liveMuseumArtCount offline artworks, statues & relics",
                                        icon = Icons.Rounded.Museum,
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.82f),
                                        onClick = { onOpenTreasuryTab(1) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.MANUSCRIPTS)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_manuscripts",
                                        title = if (strings.isEs) "Códices y Manuscritos" else "Historic Manuscripts",
                                        subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.manuscriptsCount} códices originales 100% offline" else "${SacredLightCatalogMetrics.manuscriptsCount} original codices 100% offline",
                                        icon = Icons.Rounded.HistoryEdu,
                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.82f),
                                        onClick = { onOpenTreasuryTab(2) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.OFFLINE_LIBRARY)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_sacred_library",
                                        title = if (strings.isEs) "Biblioteca de Santos (${SacredLightCatalogMetrics.sacredClassicBooksCount})" else "Saints & Classics (${SacredLightCatalogMetrics.sacredClassicBooksCount})",
                                        subtitle = if (strings.isEs) "Agustín, Tomás, Teresa, Francisco y Enoc offline" else "Augustine, Aquinas, Teresa, Francis & 1 Enoch",
                                        icon = Icons.Rounded.HistoryEdu,
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                                        onClick = { onOpenTreasuryTab(5) }
                                    )
                                )
                            }
                            add(
                                HomeFeatureTileSpec(
                                    tag = "today_tile_life_moments",
                                    title = if (strings.isEs) "Salmos y Emociones ($momentsCount)" else "Psalms & Feelings ($momentsCount)",
                                    subtitle = if (strings.isEs) "Adicciones, depresión, ansiedad, duelo y paz" else "Addiction, depression, anxiety, grief & hope",
                                    icon = Icons.Rounded.Favorite,
                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                                    onClick = { onOpenTreasuryTab(6) }
                                )
                            )
                            if (prefs.isFeatureEnabled(AppFeatureModule.SAINTS_COMPENDIUM)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_santoral",
                                        title = if (strings.isEs) "Santoral y Cronología" else "Santoral & Timeline",
                                        subtitle = if (strings.isEs) "$saintsCount crónicas • $liveChronoSaintsCount en cronología" else "$saintsCount chronicles • $liveChronoSaintsCount timeline",
                                        icon = Icons.Rounded.CalendarMonth,
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f),
                                        onClick = { onOpenTreasuryTab(0) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.APPARITIONS)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_apparitions",
                                        title = if (strings.isEs) "Apariciones y Estigmas" else "Apparitions & Stigmata",
                                        subtitle = if (strings.isEs) "$apparitionsCount apariciones • ${SacredLightCatalogMetrics.stigmataCount} estigmas" else "$apparitionsCount apparitions • ${SacredLightCatalogMetrics.stigmataCount} stigmata",
                                        icon = Icons.Rounded.AutoAwesome,
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                                        onClick = { onOpenTreasuryTab(7) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.PRAYERS_ROSARY)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_rosary",
                                        title = if (strings.isEs) "Oraciones y Rosario" else "Prayers & Rosary",
                                        subtitle = if (strings.isEs) "$prayersCount oraciones • $novenasCount novenas" else "$prayersCount prayers • $novenasCount novenas",
                                        icon = Icons.Rounded.Spa,
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                        onClick = { onOpenTreasuryTab(8) }
                                    )
                                )
                            }
                            add(
                                HomeFeatureTileSpec(
                                    tag = "today_tile_intercessors",
                                    title = if (strings.isEs) "Intercesores y Santos" else "Intercessors & Saints",
                                    subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.intercessorPetitionsCount} peticiones con oraciones y patronos" else "${SacredLightCatalogMetrics.intercessorPetitionsCount} life needs with prayers & saints",
                                    icon = Icons.Rounded.Favorite,
                                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.78f),
                                    onClick = { onOpenTreasuryTab(23) }
                                )
                            )
                            add(
                                HomeFeatureTileSpec(
                                    tag = "today_tile_angels_sanctuary",
                                    title = if (strings.isEs) "Santuario de Ángeles" else "Angels Sanctuary",
                                    subtitle = if (strings.isEs) "9 coros • 14 conocidos • 12 bíblicos + arte" else "9 choirs • 14 named • 12 unnamed + art",
                                    icon = Icons.Rounded.AutoAwesome,
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.84f),
                                    onClick = { onOpenTreasuryTab(24) }
                                )
                            )
                            add(
                                HomeFeatureTileSpec(
                                    tag = "today_tile_classical_stories",
                                    title = if (strings.isEs) "Historias Clásicas" else "Classical Stories",
                                    subtitle = if (strings.isEs) "$classicalCount historias detalladas + semanales" else "$classicalCount detailed stories + weekly",
                                    icon = Icons.Rounded.Museum,
                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                                    onClick = { onOpenTreasuryTab(9) }
                                )
                            )
                            if (prefs.isFeatureEnabled(AppFeatureModule.KIDS_GARDEN)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_kids_garden",
                                        title = if (strings.isEs) "Jardín San Juan Diego" else "St. Juan Diego Garden",
                                        subtitle = if (strings.isEs) "$kidsStoriesCount cuentos • ${SacredLightCatalogMetrics.kidsSingAlongSongsCount} cantos • ${SacredLightCatalogMetrics.kidsFaithBooksCount} libros" else "$kidsStoriesCount stories • ${SacredLightCatalogMetrics.kidsSingAlongSongsCount} songs • ${SacredLightCatalogMetrics.kidsFaithBooksCount} books",
                                        icon = Icons.Rounded.ChildCare,
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.85f),
                                        onClick = onOpenKidsStories
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.SACRED_MUSIC)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_sacred_music",
                                        title = if (strings.isEs) "Música Sagrada (${SacredLightCatalogMetrics.totalMusicWorksCount})" else "Sacred Music (${SacredLightCatalogMetrics.totalMusicWorksCount})",
                                        subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.offlineMusicTracksCount} pistas • ${SacredLightCatalogMetrics.hymnsCount} himnos • ${SacredLightCatalogMetrics.midiWorksCount} MIDIs" else "${SacredLightCatalogMetrics.offlineMusicTracksCount} tracks • ${SacredLightCatalogMetrics.hymnsCount} hymns • ${SacredLightCatalogMetrics.midiWorksCount} MIDIs",
                                        icon = Icons.Rounded.MusicNote,
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.76f),
                                        onClick = { onOpenTreasuryTab(16) }
                                    )
                                )
                            }
                            if (prefs.isFeatureEnabled(AppFeatureModule.SACRAMENTS_CHURCHES)) {
                                add(
                                    HomeFeatureTileSpec(
                                        tag = "today_tile_local_churches",
                                        title = if (strings.isEs) "Iglesias y Sacramentos" else "Churches & Sacraments",
                                        subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.sacramentLessonsCount} lecciones • Parroquias y Comunión" else "${SacredLightCatalogMetrics.sacramentLessonsCount} lessons • Parishes & Sacraments",
                                        icon = Icons.Rounded.Church,
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.75f),
                                        onClick = { onOpenTreasuryTab(13) }
                                    )
                                )
                            }
                            add(
                                HomeFeatureTileSpec(
                                    tag = "today_tile_earth_stewardship",
                                    title = if (strings.isEs) "Tierra, Clima y Medicina (${SacredLightCatalogMetrics.earthStewardshipTopicsCount})" else "Earth, Climate & Medicine (${SacredLightCatalogMetrics.earthStewardshipTopicsCount})",
                                    subtitle = if (strings.isEs) "Ecología, clima, energía limpia, medicina y espacio" else "Ecology, climate, clean energy, medicine & space",
                                    icon = Icons.Rounded.Eco,
                                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.85f),
                                    onClick = { onOpenTreasuryTab(19) }
                                )
                            )
                            add(
                                HomeFeatureTileSpec(
                                    tag = "today_tile_family_howto",
                                    title = if (strings.isEs) "Hogar y «Cómo Hacer»" else "Family & Home How-To",
                                    subtitle = if (strings.isEs) "${SacredLightCatalogMetrics.familyHowToGuidesCount} guías detalladas • ${SacredLightCatalogMetrics.familyHowToHandbooksCount} manuales" else "${SacredLightCatalogMetrics.familyHowToGuidesCount} detailed guides • ${SacredLightCatalogMetrics.familyHowToHandbooksCount} handbooks",
                                    icon = Icons.Rounded.AutoAwesome,
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                                    onClick = { onOpenTreasuryTab(22) }
                                )
                            )
                            add(
                                HomeFeatureTileSpec(
                                    tag = "today_tile_sacred_news",
                                    title = if (strings.isEs) "Noticias Fe y Tierra" else "Daily Faith & Earth News",
                                    subtitle = if (strings.isEs) "Noticias diarias, caché offline, guardar e historial" else "Daily Earth, Space & multi-faith news + history",
                                    icon = Icons.Rounded.Newspaper,
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.80f),
                                    onClick = { onOpenTreasuryTab(20) }
                                )
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        val fullWidthTiles = enabledTiles.filter { it.fullWidth }
                        val gridTiles = enabledTiles.filterNot { it.fullWidth }

                        fullWidthTiles.forEach { spec ->
                            QuickExploreTile(
                                title = spec.title,
                                subtitle = spec.subtitle,
                                icon = spec.icon,
                                containerColor = spec.color,
                                onClick = spec.onClick,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag(spec.tag)
                            )
                        }

                        gridTiles.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                pair.forEach { spec ->
                                    QuickExploreTile(
                                        title = spec.title,
                                        subtitle = spec.subtitle,
                                        icon = spec.icon,
                                        containerColor = spec.color,
                                        onClick = spec.onClick,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag(spec.tag)
                                    )
                                }
                                if (pair.size == 1) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            // Quick Bilingual Bible, Voice Studio & Accessibility Pill Card
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "${prefs.language.nativeLabel} • ${prefs.activeTranslation.displayName}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = buildString {
                                    append(if (strings.isEs) prefs.interpretationLens.labelEs else prefs.interpretationLens.labelEn)
                                    if (prefs.subtitlesEnabled) append(" • CC")
                                    if (prefs.signLanguageEnabled) append(if (strings.isEs) " • LSM/ASL" else " • ASL/LSM")
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CloudDone,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (strings.isEs) {
                                        "Biblias, cuentos, juegos, audio y señas listos sin internet"
                                    } else {
                                        "Bibles, stories, games, audio & sign avatar ready offline"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        FilledTonalButton(
                            onClick = onOpenStudio,
                            modifier = Modifier.testTag("today_open_studio_button")
                        ) {
                            Icon(
                                imageVector = if (prefs.signLanguageEnabled) Icons.Rounded.SignLanguage else Icons.Rounded.RecordVoiceOver,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (strings.isEs) "Voces y Biblia" else "Voices & Bible")
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = devotional.virtueTag.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = devotional.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = {
                                        val fullSpeech = if (strings.isEs) {
                                            "${devotional.title}. ${devotional.scriptureReference}. ${devotional.scriptureVerse} ${devotional.reflection} Oremos. ${devotional.prayer}"
                                        } else {
                                            "${devotional.title}. From ${devotional.scriptureReference}. ${devotional.scriptureVerse} ${devotional.reflection} Let us pray. ${devotional.prayer}"
                                        }
                                        onSpeak(audioId, fullSpeech, VoiceProfile.Narrator)
                                    },
                                    modifier = Modifier.testTag("devotional_listen_button")
                                ) {
                                    Icon(
                                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = if (isSpeaking) strings.stop else strings.listen,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(
                                    onClick = onToggleBookmark,
                                    modifier = Modifier.testTag("devotional_bookmark_button")
                                ) {
                                    Icon(
                                        imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = if (isBookmarked) {
                                            if (strings.isEs) "Quitar guardado" else "Remove bookmark"
                                        } else {
                                            if (strings.isEs) "Guardar devocional" else "Save devotional"
                                        },
                                        tint = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }

                        CompactMoodMusicBar(
                            recommendedTrack = SacredMusicTrack.forStoryOrMood(
                                "${devotional.title} ${devotional.virtueTag} ${devotional.reflection}",
                                isKids = prefs.kidsMode
                            ),
                            isEs = strings.isEs
                        )

                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "“${devotional.scriptureVerse}”",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "— ${devotional.scriptureReference}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }

                        Text(
                            text = devotional.reflection,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = strings.dailyPrayer,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = devotional.prayer,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            FilledTonalButton(
                                onClick = {
                                    val prefix = if (strings.isEs) "Reflexión" else "Reflection"
                                    onReflectInJournal(
                                        devotional.scriptureReference,
                                        "$prefix: ${devotional.title}"
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("reflect_in_journal_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EditNote,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(strings.navJournal)
                            }
                            OutlinedButton(
                                onClick = onNextOfflineDevotional,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("next_offline_devotional_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(strings.nextOffline)
                            }
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.craftAiDevotional,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (isGeneratingDevotional) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp
                            )
                        }
                    }

                    AnimatedVisibility(visible = devotionalError != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = devotionalError.orEmpty(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(themes) { theme ->
                            AssistChip(
                                onClick = { onGenerateAiDevotional(theme) },
                                enabled = !isGeneratingDevotional,
                                label = { Text(theme) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_earth_garden_1798035484558),
                                contentDescription = "St. Francis caring for a fawn and birds in a sunlit garden",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Eco,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = strings.caringForEarth,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = devotional.earthCareAction,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }

                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.secondaryContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.FamilyRestroom,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = strings.familyPracticeTitle,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        text = devotional.familyPractice,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = R.drawable.img_sacred_hearth_1798035481162),
                            contentDescription = "Sunlit chapel windowsill with brass lantern, white lilies, and open scripture",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(136.dp)
                        )
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = strings.sitTogetherTitle,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = strings.sitTogetherBody,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = onOpenConverse,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("today_start_converse_button")
                                ) {
                                    Text(strings.startConversation)
                                    Spacer(Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                FilledTonalButton(
                                    onClick = onOpenKidsStories,
                                    modifier = Modifier.testTag("today_kids_stories_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.ChildCare,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(strings.navKids)
                                }
                            }
                        }
                    }
                }
            }

            item {
                val context = LocalContext.current
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (strings.isEs) {
                                "Actualizaciones y Contacto • v${BuildConfig.VERSION_NAME}"
                            } else {
                                "App Updates & Creator Contact • v${BuildConfig.VERSION_NAME}"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (strings.isEs) {
                                "Soporte y sugerencias: ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}"
                            } else {
                                "Support & feedback: ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilledTonalButton(
                                onClick = {
                                    AppUpdateAndSupportHelper.openPlayStoreUpdatePage(context, strings.isEs)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_check_updates_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SystemUpdate,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (strings.isEs) "Actualizar" else "Update App")
                            }
                            OutlinedButton(
                                onClick = {
                                    AppUpdateAndSupportHelper.emailDeveloperSupport(context, strings.isEs)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_contact_email_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Email,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (strings.isEs) "Correo" else "Email Us")
                            }
                        }
                        FilledTonalButton(
                            onClick = {
                                AppUpdateAndSupportHelper.openDeveloperFacebook(context, strings.isEs)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("today_contact_facebook_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (strings.isEs) "Facebook del Creador" else "Creator Facebook Profile")
                        }
                        OutlinedButton(
                            onClick = { showPrivacyPolicy = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("today_privacy_policy_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PrivacyTip,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (strings.isEs) "Política de Privacidad" else "Privacy Policy")
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(96.dp)) }
        }
    }

    if (showPrivacyPolicy) {
        PrivacyPolicyDialog(
            isEs = strings.isEs,
            onDismiss = { showPrivacyPolicy = false }
        )
    }
}

@Composable
private fun QuickExploreTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = containerColor.copy(alpha = 0.48f),
                border = BorderStroke(1.dp, CandleGold.copy(alpha = 0.35f)),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

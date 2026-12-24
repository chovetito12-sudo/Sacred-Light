package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SignLanguage
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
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
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
import com.example.util.AppUpdateAndSupportHelper
import com.example.data.model.DailyDevotional
import com.example.data.model.UserPreferencesState
import com.example.data.offline.AppStrings
import com.example.data.offline.BibleReaderCharacter
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineCatechismAndStoriesData
import com.example.data.offline.OfflineDailyBiblePlanData
import com.example.data.offline.OfflineKidsGardenData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineSaintsCompendium
import com.example.media.SacredMusicTrack
import com.example.media.VoiceProfile
import com.example.ui.components.CompactMoodMusicBar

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
    onOpenHomeschoolAcademy: () -> Unit = onOpenKidsStories,
    onOpenTreasuryTab: (Int) -> Unit,
    onOpenStudio: () -> Unit,
    onSwitchKidsOnlyMode: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val audioId = "devotional_${devotional.id}"
    val isSpeaking = speakingId == audioId
    val kidsMode = prefs.kidsMode
    val themes = if (strings.isEs) aiDevotionalThemesEs else aiDevotionalThemesEn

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
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(196.dp)
                        .clip(RoundedCornerShape(26.dp))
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
                                        Color(0x22000000),
                                        Color(0xC0132640)
                                    )
                                )
                            )
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.92f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(14.dp)
                            .testTag("today_hero_version_badge")
                    ) {
                        Text(
                            text = if (strings.isEs) "v${BuildConfig.VERSION_NAME} • Edición Compendio" else "v${BuildConfig.VERSION_NAME} • Compendium",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.92f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (kidsMode) {
                                    if (strings.isEs) "Paz Infantil y Familiar" else "Kids & Family Peace"
                                } else {
                                    devotional.timeLabel
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = if (kidsMode) strings.heroTitleKids else strings.heroTitleAdult,
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.White
                        )
                        Text(
                            text = strings.heroSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF3ECE1)
                        )
                    }
                }
            }

            // Today's Saint(s) of the Day — Santoral Spotlight (Front-and-center directly beneath hero!)
            if (!prefs.kidsOnlyMode) {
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

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        // Daily Bible Reading (Pause & Continue Later) Spotlight Banner
                        val plan = OfflineDailyBiblePlanData.readingPlan
                        val savedDay = plan[prefs.dailyBibleDayIndex.coerceIn(0, plan.lastIndex)]
                        val savedChar = BibleReaderCharacter.fromKey(prefs.dailyBibleReaderCharacter)
                        QuickExploreTile(
                            title = if (strings.isEs) {
                                "Lectura Bíblica Diaria • Día ${savedDay.dayNumber}: ${savedDay.titleEs}"
                            } else {
                                "Daily Bible Reading • Day ${savedDay.dayNumber}: ${savedDay.titleEn}"
                            },
                            subtitle = if (strings.isEs) {
                                "Continúa en Parte ${prefs.dailyBibleSegmentIndex + 1} con ${savedChar.labelEs} • Oración, reflexión y voz IA"
                            } else {
                                "Continue at Part ${prefs.dailyBibleSegmentIndex + 1} with ${savedChar.labelEn} • Pause/resume, prayers & AI voice Q&A"
                            },
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
                            onClick = { onOpenTreasuryTab(4) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("today_tile_daily_bible_plan")
                        )

                        // v2.5 Spotlight Row: 96+ World Bibles & History + K–6 Faith Homeschool Academy
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            QuickExploreTile(
                                title = if (strings.isEs) "96+ Biblias e Historia" else "96+ World Bibles & History",
                                subtitle = if (strings.isEs) "55 EN, 32 ES, Arameo, Griego, Latín, Etíope y Mormón" else "55 EN, 32 ES, Aramaic, Greek, Latin, Ethiopian & LDS",
                                icon = Icons.AutoMirrored.Rounded.MenuBook,
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.88f),
                                onClick = { onOpenTreasuryTab(3) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_world_bibles")
                            )
                            QuickExploreTile(
                                title = if (strings.isEs) "Escuela K–6 en Casa" else "K–6 Faith Homeschool",
                                subtitle = if (strings.isEs) "49 lecciones offline • 7 materias y tutores IA" else "49 offline lessons • 7 subjects & live AI tutors",
                                icon = Icons.Rounded.School,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.88f),
                                onClick = onOpenHomeschoolAcademy,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_homeschool_academy")
                            )
                        }

                        // v2.5 Saints & Christian Classics Offline Library (30 Books)
                        QuickExploreTile(
                            title = if (strings.isEs) "Biblioteca de Santos y Clásicos Cristianos (30 Libros Offline)" else "Saints & Christian Classics Library (30 Offline Books)",
                            subtitle = if (strings.isEs) {
                                "San Agustín, Santo Tomás, Santa Teresa, San Francisco, Kempis, Enoc, PDFs/EPUB y exportación TXT"
                            } else {
                                "St. Augustine, Aquinas, Kempis, St. Francis, St. Teresa, 1 Enoch, free PDF/EPUB ebooks & TXT export"
                            },
                            icon = Icons.Rounded.HistoryEdu,
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                            onClick = { onOpenTreasuryTab(5) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("today_tile_sacred_library")
                        )

                        // Art Museum & Historic Manuscripts Spotlight Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            QuickExploreTile(
                                title = if (strings.isEs) "Museo de Arte y Reliquias" else "Art Museum & Relics",
                                subtitle = if (strings.isEs) "Miles de obras, reliquias y estatuas" else "Thousands of artworks, relics & statues",
                                icon = Icons.Rounded.Museum,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.82f),
                                onClick = { onOpenTreasuryTab(1) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_art_museum")
                            )
                            QuickExploreTile(
                                title = if (strings.isEs) "Códices y Manuscritos" else "Historic Manuscripts",
                                subtitle = if (strings.isEs) "18 códices originales (Arameo, Griego, Latín, Etíope)" else "18 original codices (Aramaic, Greek, Latin, Ge'ez)",
                                icon = Icons.Rounded.HistoryEdu,
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.82f),
                                onClick = { onOpenTreasuryTab(2) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_manuscripts")
                            )
                        }

                        QuickExploreTile(
                            title = if (strings.isEs) "Salmos, Proverbios y Emociones ($momentsCount)" else "Psalms, Proverbs & Feelings ($momentsCount)",
                            subtitle = if (strings.isEs) {
                                "Consuelo profundo para adicciones, depresión, ansiedad, duelo y cada emoción del corazón"
                            } else {
                                "Deep comfort for addiction recovery, depression, anxiety, grief & every feeling of the heart"
                            },
                            icon = Icons.Rounded.Favorite,
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                            onClick = { onOpenTreasuryTab(6) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("today_tile_life_moments")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            QuickExploreTile(
                                title = if (strings.isEs) "Santoral y Santos" else "Santoral & Saints",
                                subtitle = if (strings.isEs) "$saintsCount santos y mártires" else "$saintsCount saints & martyrs",
                                icon = Icons.Rounded.CalendarMonth,
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f),
                                onClick = { onOpenTreasuryTab(0) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_santoral")
                            )
                            QuickExploreTile(
                                title = if (strings.isEs) "Apariciones" else "Apparitions",
                                subtitle = if (strings.isEs) "$apparitionsCount oficiales y reportadas" else "$apparitionsCount official & reported",
                                icon = Icons.Rounded.AutoAwesome,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                                onClick = { onOpenTreasuryTab(7) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_apparitions")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            QuickExploreTile(
                                title = if (strings.isEs) "Oraciones y Rosario" else "Prayers & Rosary",
                                subtitle = if (strings.isEs) "$prayersCount oraciones • $novenasCount novenas" else "$prayersCount prayers • $novenasCount novenas",
                                icon = Icons.Rounded.Spa,
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                onClick = { onOpenTreasuryTab(8) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_rosary")
                            )
                            QuickExploreTile(
                                title = if (strings.isEs) "Historias Clásicas" else "Classical Stories",
                                subtitle = if (strings.isEs) "$classicalCount historias animadas" else "$classicalCount animated stories",
                                icon = Icons.Rounded.Museum,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                                onClick = { onOpenTreasuryTab(9) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_classical_stories")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            QuickExploreTile(
                                title = if (strings.isEs) "Misal y PDFs" else "Mass Missal & PDF",
                                subtitle = if (strings.isEs) "Misa, Archive y Gutenberg" else "Mass, Archive & Ebooks",
                                icon = Icons.Rounded.CloudDownload,
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f),
                                onClick = { onOpenTreasuryTab(10) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_missal_downloads")
                            )
                            QuickExploreTile(
                                title = if (strings.isEs) "Jardín San Juan Diego" else "St. Juan Diego Garden",
                                subtitle = if (strings.isEs) "$kidsStoriesCount cuentos, juegos y K–6" else "$kidsStoriesCount stories, games & K–6",
                                icon = Icons.Rounded.ChildCare,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.85f),
                                onClick = onOpenKidsStories,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_kids_garden")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            QuickExploreTile(
                                title = if (strings.isEs) "Catecismo y Quiz" else "Catechism & Quiz",
                                subtitle = if (strings.isEs) "Formación para adultos" else "Adult study & quizzes",
                                icon = Icons.Rounded.School,
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.62f),
                                onClick = { onOpenTreasuryTab(12) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_catechism")
                            )
                            QuickExploreTile(
                                title = if (strings.isEs) "Iglesias Locales" else "Local Churches",
                                subtitle = if (strings.isEs) "Mapas y parroquias cercanas" else "Maps & nearby parishes",
                                icon = Icons.Rounded.Church,
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.75f),
                                onClick = { onOpenTreasuryTab(13) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_local_churches")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            QuickExploreTile(
                                title = if (strings.isEs) "Comunión y Confirmación" else "Communion & Confirmation",
                                subtitle = if (strings.isEs) "Lecciones, quiz y guía en vivo" else "Prep lessons, quizzes & live chat",
                                icon = Icons.Rounded.LocalFireDepartment,
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                                onClick = { onOpenTreasuryTab(15) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_sacraments_prep")
                            )
                            QuickExploreTile(
                                title = if (strings.isEs) "Música Sagrada" else "Sacred Music",
                                subtitle = if (strings.isEs) "14 pistas offline y 24 himnos" else "14 offline tracks & 24 free hymns",
                                icon = Icons.Rounded.MusicNote,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.76f),
                                onClick = { onOpenTreasuryTab(16) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_tile_sacred_music")
                            )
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
                                Text(if (strings.isEs) "Contacto" else "Email Us")
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(96.dp)) }
        }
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
        colors = CardDefaults.cardColors(containerColor = containerColor),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

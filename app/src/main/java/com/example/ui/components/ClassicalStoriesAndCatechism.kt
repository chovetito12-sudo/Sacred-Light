package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.Museum
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.SmartDisplay
import androidx.compose.material.icons.rounded.Stop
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.material3.CircularProgressIndicator
import com.example.data.ai.GeneratedStoryAudience
import com.example.data.ai.WeeklyAutoStoryRepository
import com.example.data.ai.WeeklyGeneratedStoryRecord
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.example.data.model.ClassicalAnimatedStory
import com.example.data.model.ExternalResourceType
import com.example.data.model.UserPreferencesState
import com.example.data.offline.OfflineBundledArtResolver
import com.example.data.offline.OfflineCatechismAndStoriesData
import com.example.data.offline.OfflineClassicalMegaStories
import com.example.data.offline.PublicDomainArtEntry
import com.example.data.offline.UniqueSacredArtworkResolver
import com.example.media.SacredMusicTrack
import com.example.media.VoiceProfile

fun openSafeExternalUrl(context: Context, url: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassicalAnimatedStoriesContent(
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeStory by remember { mutableStateOf<ClassicalAnimatedStory?>(null) }
    var activeGalleryArt by remember { mutableStateOf<PublicDomainArtEntry?>(null) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var weeklyRecords by remember {
        mutableStateOf(
            WeeklyAutoStoryRepository.loadAllStoredStories(context)
                .filter { it.audience == GeneratedStoryAudience.CLASSICAL }
        )
    }
    var isGeneratingWeekly by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isGeneratingWeekly = true
        weeklyRecords = WeeklyAutoStoryRepository.ensureWeeklyStoryForAudience(
            context = context,
            audience = GeneratedStoryAudience.CLASSICAL
        )
        isGeneratingWeekly = false
    }

    val weeklyArtById = remember(weeklyRecords) {
        weeklyRecords.associate { it.id to it.artPathOrUri }
    }
    val classicalStories = remember(weeklyRecords) {
        weeklyRecords.map { WeeklyAutoStoryRepository.toClassicalStory(it) } +
            OfflineCatechismAndStoriesData.classicalAnimatedStories
    }
    val publicGallery = OfflineClassicalMegaStories.publicDomainMasterworks

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Weekly Auto-Generated Saint & Bible Stories Card (keeps all past stories permanently!)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.58f)
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("classical_weekly_stories_banner")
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
                                "Historias Semanales Auto-Generadas de Santos y la Biblia (${weeklyRecords.size} guardadas)"
                            } else {
                                "Weekly Auto-Generated Saint & Bible Stories (${weeklyRecords.size} archived)"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Cada semana se crea una historia nueva con audio y pintura del museo (descarga arte nuevo si no está en la app). Todas las historias anteriores permanecen en la lista."
                            } else {
                                "A new story with audio & matched sacred art arrives every week (downloading fresh public-domain paintings when needed). All older stories stay permanently in your list."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                        )
                    }
                    if (isGeneratingWeekly) {
                        CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
                    }
                }
                FilledTonalButton(
                    onClick = {
                        if (!isGeneratingWeekly) {
                            scope.launch {
                                isGeneratingWeekly = true
                                weeklyRecords = WeeklyAutoStoryRepository.generateAndAppendStory(
                                    context = context,
                                    audience = GeneratedStoryAudience.CLASSICAL
                                ).filter { it.audience == GeneratedStoryAudience.CLASSICAL }
                                isGeneratingWeekly = false
                            }
                        }
                    },
                    enabled = !isGeneratingWeekly,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("classical_generate_weekly_story_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isGeneratingWeekly) {
                            if (isEs) "Creando historia y buscando arte..." else "Generating story & artwork..."
                        } else if (isEs) {
                            "Generar Nueva Historia de Santo/Biblia Ahora"
                        } else {
                            "Generate New Saint/Bible Story Now"
                        }
                    )
                }
            }
        }
        // Public-Domain Museum Sacred Art Gallery (Free Open-Access Masterworks)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Museum,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = if (isEs) {
                            "Galería Pública de Museos (${publicGallery.size})"
                        } else {
                            "Public-Domain Museum Art Gallery (${publicGallery.size})"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
            Text(
                text = if (isEs) {
                    "Obras maestras de acceso público gratuito (Prado, Louvre, Vaticano, National Gallery, Met Open Access y Wikimedia Commons) junto a pinturas originales de Sacred Light."
                } else {
                    "Free public-access museum masterworks (Prado, Louvre, Vatican, National Gallery, Met Open Access & Wikimedia Commons) paired with original Sacred Light artwork."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(publicGallery, key = { it.id }) { art ->
                    val artTitle = if (isEs) art.titleEs else art.titleEn
                    val artMuseum = if (isEs) art.museumEs else art.museumEn
                    val artNote = if (isEs) art.storyNoteEs else art.storyNoteEn
                    val offlineArtUri = remember(art.id) {
                        OfflineBundledArtResolver.museumAssetUri(context, art.id)
                    }
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .width(248.dp)
                            .clickable { activeGalleryArt = art }
                            .testTag("museum_art_card_${art.id}")
                    ) {
                        Column {
                            if (offlineArtUri != null) {
                                AsyncImage(
                                    model = OfflineBundledArtResolver.buildSacredImageRequest(context, offlineArtUri),
                                    placeholder = painterResource(id = art.previewArtRes),
                                    error = painterResource(id = art.previewArtRes),
                                    fallback = painterResource(id = art.previewArtRes),
                                    contentDescription = artTitle,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(136.dp)
                                )
                            } else {
                                Image(
                                    painter = painterResource(id = art.previewArtRes),
                                    contentDescription = artTitle,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(136.dp)
                                )
                            }
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = artMuseum,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = artTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = art.artistAndYear,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = artNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 3
                                )
                                FilledTonalButton(
                                    onClick = { activeGalleryArt = art },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 4.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "Ver Obra Offline" else "Inspect Offline Art",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // In-App Offline HD Artwork Viewer Dialog for Public-Domain Museum Masterworks
        activeGalleryArt?.let { art ->
            val artTitle = if (isEs) art.titleEs else art.titleEn
            val artMuseum = if (isEs) art.museumEs else art.museumEn
            val artNote = if (isEs) art.storyNoteEs else art.storyNoteEn
            val offlineArtUri = remember(art.id) {
                OfflineBundledArtResolver.museumAssetUri(context, art.id)
            }
            val audioId = "classical_gallery_${art.id}"
            val isSpeaking = speakingId == audioId
            Dialog(
                onDismissRequest = { activeGalleryArt = null },
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = artTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { activeGalleryArt = null }) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = if (isEs) "Cerrar" else "Close"
                                )
                            }
                        }
                        if (offlineArtUri != null) {
                            AsyncImage(
                                model = OfflineBundledArtResolver.buildSacredImageRequest(context, offlineArtUri),
                                placeholder = painterResource(id = art.previewArtRes),
                                error = painterResource(id = art.previewArtRes),
                                fallback = painterResource(id = art.previewArtRes),
                                contentDescription = artTitle,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(300.dp)
                            )
                        } else {
                            Image(
                                painter = painterResource(id = art.previewArtRes),
                                contentDescription = artTitle,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(300.dp)
                            )
                        }
                        Text(
                            text = "${art.artistAndYear} • $artMuseum",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = artNote,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilledTonalButton(
                                onClick = {
                                    onSpeak(
                                        audioId,
                                        "$artTitle. ${art.artistAndYear}. $artNote",
                                        VoiceProfile.Narrator
                                    )
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                            }
                            OutlinedButton(
                                onClick = { openSafeExternalUrl(context, art.publicAccessUrl) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(if (isEs) "Archivo Web" else "Web Archive")
                                Spacer(Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        Text(
            text = if (isEs) {
                "Historias Bíblicas Animadas con Arte Original y Clásico (${classicalStories.size})"
            } else {
                "Animated Bible Stories with Original & Classical Art (${classicalStories.size})"
            },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        classicalStories.forEach { story ->
            val title = if (isEs) story.titleEs else story.titleEn
            val subtitle = if (isEs) story.subtitleEs else story.subtitleEn
            val artRef = if (isEs) story.classicalReferenceEs else story.classicalReferenceEn

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { activeStory = story }
                    .testTag("classical_story_card_${story.id}")
            ) {
                Column {
                    val uniqueStoryArt = remember(story.id, weeklyArtById) {
                        weeklyArtById[story.id]?.takeIf { it.isNotBlank() }
                            ?: UniqueSacredArtworkResolver.uniqueArtForStory(context, story.id)
                    }
                    BundledOfflineAssetImage(
                        imageUriOrPath = uniqueStoryArt,
                        fallbackDrawableRes = story.artworkRes,
                        contentDescription = title,
                        contentScale = ContentScale.Crop,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = title,
                        fullscreenSubtitle = subtitle,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(164.dp)
                    )
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = if (isEs) "${story.scenes.size} escenas animadas" else "${story.scenes.size} animated scenes",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(
                            text = title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = artRef,
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FilledTonalButton(
                            onClick = { activeStory = story },
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Ver Historia Animada" else "Watch Animated Story")
                        }
                    }
                }
            }
        }
    }

    val selected = activeStory
    if (selected != null) {
        var isFullScreen by remember(selected.id) { mutableStateOf(true) }
        if (isFullScreen) {
            androidx.compose.ui.window.Dialog(
                onDismissRequest = { activeStory = null },
                properties = androidx.compose.ui.window.DialogProperties(
                    usePlatformDefaultWidth = false,
                    decorFitsSystemWindows = false
                )
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.background,
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(androidx.compose.foundation.layout.WindowInsets.safeDrawing)
                ) {
                    ClassicalStoryTheaterSheet(
                        story = selected,
                        prefs = prefs,
                        isEs = isEs,
                        speakingId = speakingId,
                        isFullScreen = true,
                        onToggleFullScreen = { isFullScreen = false },
                        onClose = { activeStory = null },
                        onSpeak = onSpeak,
                        onAskCompanion = { prompt ->
                            activeStory = null
                            onAskCompanion(prompt)
                        }
                    )
                }
            }
        } else {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { activeStory = null },
                sheetState = sheetState
            ) {
                ClassicalStoryTheaterSheet(
                    story = selected,
                    prefs = prefs,
                    isEs = isEs,
                    speakingId = speakingId,
                    isFullScreen = false,
                    onToggleFullScreen = { isFullScreen = true },
                    onClose = { activeStory = null },
                    onSpeak = onSpeak,
                    onAskCompanion = { prompt ->
                        activeStory = null
                        onAskCompanion(prompt)
                    }
                )
            }
        }
    }
}

@Composable
private fun ClassicalStoryTheaterSheet(
    story: ClassicalAnimatedStory,
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    isFullScreen: Boolean = true,
    onToggleFullScreen: () -> Unit = {},
    onClose: () -> Unit = {},
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit
) {
    val context = LocalContext.current
    var storyTab by remember(story.id) { mutableIntStateOf(0) }
    var sceneIdx by remember(story.id) { mutableIntStateOf(0) }
    val scene = story.scenes[sceneIdx]
    val title = if (isEs) story.titleEs else story.titleEn
    val heading = if (isEs) scene.headingEs else scene.headingEn
    val narration = remember(story.id, sceneIdx, isEs) {
        com.example.data.offline.OfflineDeepStoriesExpansion.deepenClassicalSceneText(
            story = story,
            scene = scene,
            sceneIdx = sceneIdx,
            isEs = isEs
        )
    }
    val artRef = if (isEs) story.classicalReferenceEs else story.classicalReferenceEn
    val museumLabel = if (isEs) story.museumLabelEs else story.museumLabelEn

    val voiceProfile = when (scene.speakerHint) {
        "JESUS" -> VoiceProfile.Jesus(prefs.jesusVoice)
        "MARY" -> VoiceProfile.Mary(prefs.maryVoice)
        else -> VoiceProfile.Narrator
    }
    val audioId = "classical_${story.id}_$sceneIdx"
    val isSpeaking = speakingId == audioId

    val wikiTopicSlugEn = remember(story.id, story.titleEn) {
        val low = "${story.id} ${story.titleEn}".lowercase()
        when {
            "annunciation" in low -> "Annunciation"
            "shepherd" in low -> "Good_Shepherd"
            "storm" in low -> "Calming_the_storm"
            "guadalupe" in low -> "Our_Lady_of_Guadalupe"
            "lourdes" in low -> "Our_Lady_of_Lourdes"
            "prodigal" in low -> "Parable_of_the_Prodigal_Son"
            "pentecost" in low -> "Pentecost"
            "samaritan" in low -> "Parable_of_the_Good_Samaritan"
            "nativity" in low || "bethlehem" in low -> "Nativity_of_Jesus"
            "stephen" in low -> "Saint_Stephen"
            "perpetua" in low -> "Perpetua_and_Felicity"
            "david" in low -> "David"
            "daniel" in low -> "Daniel_in_the_lions'_den"
            "esther" in low -> "Esther"
            "ruth" in low -> "Ruth_(biblical_figure)"
            "moses" in low || "exodus" in low || "red sea" in low -> "Crossing_the_Red_Sea"
            "jonah" in low -> "Jonah"
            "noah" in low || "ark" in low -> "Noah's_Ark"
            "loaves" in low || "fishes" in low -> "Feeding_the_multitude"
            "zacchaeus" in low -> "Zacchaeus"
            "paul" in low -> "Paul_the_Apostle"
            "peter" in low -> "Saint_Peter"
            "francis" in low -> "Francis_of_Assisi"
            "elijah" in low -> "Elijah"
            "job" in low -> "Book_of_Job"
            "joseph" in low -> "Joseph_(Genesis)"
            "mass" in low || "eucharist" in low -> "Eucharist"
            else -> story.titleEn.replace(" ", "_")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            FilledTonalButton(
                onClick = onToggleFullScreen,
                modifier = Modifier.testTag("classical_story_fullscreen_toggle")
            ) {
                Text(
                    if (isFullScreen) {
                        if (isEs) "Salir Pantalla Completa" else "Exit Full Screen"
                    } else {
                        if (isEs) "Pantalla Completa" else "Full Screen"
                    }
                )
            }
            OutlinedButton(
                onClick = onClose,
                modifier = Modifier.testTag("classical_story_close_button")
            ) {
                Text(if (isEs) "Cerrar" else "Close")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.headlineSmall)
                Text(
                    text = "${scene.scriptureRef} • ${if (isEs) "Escena ${sceneIdx + 1} de ${story.scenes.size}" else "Scene ${sceneIdx + 1} of ${story.scenes.size}"}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            FilledTonalButton(
                onClick = { onSpeak(audioId, "$heading. $narration", voiceProfile) }
            ) {
                Icon(
                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Narrar" else "Narrate"))
            }
        }

        // 3-Tab Switcher: Animated Story | Full History & Encyclopedia | Known Artwork
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = storyTab == 0,
                    onClick = { storyTab = 0 },
                    label = { Text(if (isEs) "Historia Animada" else "Animated Story") },
                    modifier = Modifier.testTag("classical_tab_story")
                )
            }
            item {
                FilterChip(
                    selected = storyTab == 1,
                    onClick = { storyTab = 1 },
                    label = { Text(if (isEs) "Historia Completa y Datos" else "Full History & Data") },
                    modifier = Modifier.testTag("classical_tab_encyclopedia")
                )
            }
            item {
                FilterChip(
                    selected = storyTab == 2,
                    onClick = { storyTab = 2 },
                    label = { Text(if (isEs) "Obras Clásicas" else "Known Artwork") },
                    modifier = Modifier.testTag("classical_tab_artwork")
                )
            }
        }

        when (storyTab) {
            0 -> {
                AnimatedArtStage(
                    artworkRes = story.artworkRes,
                    contentDescription = title,
                    panDirection = scene.panDirection,
                    isKidsStyle = false,
                    badgeLabel = scene.scriptureRef,
                    sceneHeading = heading,
                    sceneText = "$title. $narration",
                    speakerHint = scene.speakerHint,
                    isSpeaking = isSpeaking,
                    isEs = isEs,
                    modifier = if (isFullScreen) Modifier.height(280.dp) else Modifier
                )

                CompactMoodMusicBar(
                    recommendedTrack = SacredMusicTrack.forStoryOrMood(
                        "$title $heading $narration",
                        isKids = false
                    ),
                    isEs = isEs
                )

                Text(
                    text = heading,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = narration,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (sceneIdx > 0) sceneIdx -= 1 },
                        enabled = sceneIdx > 0,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (isEs) "Anterior" else "Previous")
                    }
                    Button(
                        onClick = { sceneIdx = (sceneIdx + 1) % story.scenes.size },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            if (sceneIdx < story.scenes.lastIndex) {
                                if (isEs) "Siguiente Escena" else "Next Scene"
                            } else {
                                if (isEs) "Repetir Historia" else "Replay Story"
                            }
                        )
                    }
                }

                // Classical Artwork Provenance & Museum Link
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.Museum, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp))
                            Text(
                                text = if (isEs) "Inspiración en Pintura Clásica" else "Classical Painting Reference",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Text(
                            text = artRef,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        OutlinedButton(
                            onClick = { openSafeExternalUrl(context, story.museumUrl) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(museumLabel, modifier = Modifier.weight(1f))
                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            1 -> {
                val allScenesSummary = remember(story.id, isEs) {
                    story.scenes.mapIndexed { idx, sc ->
                        val h = if (isEs) sc.headingEs else sc.headingEn
                        val body = com.example.data.offline.OfflineDeepStoriesExpansion.deepenClassicalSceneText(
                            story = story,
                            scene = sc,
                            sceneIdx = idx,
                            isEs = isEs
                        )
                        "${idx + 1}. $h (${sc.scriptureRef})\n$body"
                    }.joinToString("\n\n")
                }
                val facts = remember(story.id, isEs) {
                    listOf(
                        EncyclopediaFactItem("Subject", "Tema", title),
                        EncyclopediaFactItem("Scripture Reference", "Referencia Bíblica", story.scenes.map { it.scriptureRef }.distinct().joinToString(" • ")),
                        EncyclopediaFactItem("Overview", "Resumen", if (isEs) story.subtitleEs else story.subtitleEn),
                        EncyclopediaFactItem("Classical Art Reference", "Obra Clásica", artRef),
                        EncyclopediaFactItem("Museum Heritage", "Museo", museumLabel)
                    )
                }
                FullEncyclopediaHistoryPanel(
                    cacheKey = "classical_${story.id}",
                    subjectTitle = title,
                    wikiSlugEn = wikiTopicSlugEn,
                    wikiSlugEs = wikiTopicSlugEn,
                    isEs = isEs,
                    facts = facts,
                    offlineFallbackDeepNotes = allScenesSummary,
                    audioId = "encyclopedia_classical_${story.id}",
                    voiceProfile = VoiceProfile.Narrator,
                    speakingId = speakingId,
                    onSpeak = onSpeak
                )
            }

            2 -> {
                KnownArtworkGalleryPanel(
                    cacheKey = "classical_${story.id}",
                    subjectNameEn = wikiTopicSlugEn.replace("_", " "),
                    subjectDisplayName = title,
                    primaryArtworkUrl = null,
                    bundledFallbackRes = story.artworkRes,
                    isEs = isEs
                )
            }
        }

        Button(
            onClick = {
                val prompt = if (isEs) {
                    "Acabo de contemplar la historia animada '$title' (${scene.scriptureRef}). Jesús y Madre María, ¿qué enseñanza de amor y paz podemos llevar hoy?"
                } else {
                    "I just watched the classical animated story '$title' (${scene.scriptureRef}). Jesus and Mother Mary, what lesson of love and peace can we live today?"
                }
                onAskCompanion(prompt)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(if (isEs) "Reflexionar con Jesús y Madre María" else "Reflect with Jesus & Mother Mary")
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun CatechismAndAdultQuizContent(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    requestedSectionId: String? = null,
    onConsumeRequestedSection: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        FullCatechismExplorerSection(
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak,
            requestedSectionId = requestedSectionId,
            onConsumeRequestedSection = onConsumeRequestedSection
        )

        Text(
            text = if (isEs) "Capítulos de Estudio y Puentes Ecuménicos" else "Foundational Study Chapters & Inclusive Bridges",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        OfflineCatechismAndStoriesData.catechismChapters.forEach { chapter ->
            var expanded by remember(chapter.id) { mutableStateOf(chapter.numberLabel == "01") }
            val title = if (isEs) chapter.titleEs else chapter.titleEn
            val summary = if (isEs) chapter.summaryEs else chapter.summaryEn
            val points = if (isEs) chapter.keyPointsEs else chapter.keyPointsEn
            val bridge = if (isEs) chapter.inclusiveBridgeEs else chapter.inclusiveBridgeEn
            val audioId = "catechism_${chapter.id}"
            val isSpeaking = speakingId == audioId

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .clickable { expanded = !expanded }
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = chapter.numberLabel,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = chapter.scriptureAnchor,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Icon(
                            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AnimatedVisibility(visible = expanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = summary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            points.forEach { pt ->
                                Text(
                                    text = "• $pt",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = bridge,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            FilledTonalButton(
                                onClick = {
                                    val full = "$title. $summary ${points.joinToString(" ")} $bridge"
                                    onSpeak(audioId, full, VoiceProfile.Narrator)
                                }
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isSpeaking) (if (isEs) "Detener Audio" else "Stop Audio") else (if (isEs) "Escuchar Capítulo" else "Listen to Chapter"))
                            }
                        }
                    }
                }
            }
        }

        InteractiveQuizCard(
            title = if (isEs) "Quiz de Biblia y Catecismo (Adultos)" else "Adult Scripture & Catechism Quiz",
            subtitle = if (isEs) {
                "Explora el Evangelio, el Rosario, los Ángeles, el Arte Clásico y el Respeto Universal"
            } else {
                "Explore the Gospels, Rosary, Angels, Classical Art & Universal Respect"
            },
            questions = OfflineCatechismAndStoriesData.adultQuizQuestions,
            isEs = isEs,
            hostVoice = VoiceProfile.Narrator,
            onSpeak = onSpeak,
            testTagPrefix = "adult_quiz"
        )
    }
}

@Composable
fun ExternalResourcesContent(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedType by remember { mutableStateOf<ExternalResourceType?>(null) }
    val filtered = remember(selectedType) {
        OfflineCatechismAndStoriesData.externalResources.filter {
            selectedType == null || it.type == selectedType
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (isEs) {
                "Enlaces Externos Recomendados: Videos, Películas, Museos y Estudio"
            } else {
                "Curated External Links: Webpages, Videos, Films & Museums"
            },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedType == null,
                    onClick = { selectedType = null },
                    label = { Text(if (isEs) "Todos" else "All") }
                )
            }
            items(ExternalResourceType.entries) { type ->
                FilterChip(
                    selected = selectedType == type,
                    onClick = { selectedType = if (selectedType == type) null else type },
                    label = { Text(if (isEs) type.labelEs else type.labelEn) }
                )
            }
        }

        filtered.forEach { res ->
            var showOfflineNote by remember(res.id) { mutableStateOf(false) }
            val title = if (isEs) res.titleEs else res.titleEn
            val desc = if (isEs) res.descriptionEs else res.descriptionEn
            val fallbackThumbRes = if (res.thumbnailRes != 0) {
                res.thumbnailRes
            } else {
                when (res.type) {
                    ExternalResourceType.GUTENBERG_ARCHIVE -> com.example.R.drawable.img_sacred_library_banner
                    ExternalResourceType.VIDEO_FILM -> com.example.R.drawable.img_classical_calming_storm_1798037956329
                    ExternalResourceType.ART_MUSEUM -> com.example.R.drawable.img_museum_marble_pieta_statue
                    ExternalResourceType.INTERFAITH_EARTH -> com.example.R.drawable.img_earth_garden_1798035484558
                    ExternalResourceType.WEBPAGE -> com.example.R.drawable.img_ancient_bibles_codex
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showOfflineNote = !showOfflineNote }
                    .testTag("external_resource_${res.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = null,
                            fallbackDrawableRes = fallbackThumbRes,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = title,
                            fullscreenSubtitle = res.sourceName,
                            modifier = Modifier
                                .size(76.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = res.sourceName.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = if (isEs) "Guía Offline" else "Offline Guide",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = desc,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { openSafeExternalUrl(context, res.url) }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                contentDescription = if (isEs) "Abrir enlace externo" else "Open external link",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    AnimatedVisibility(visible = showOfflineNote) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isEs) {
                                        "Resumen Integrado Sin Internet (${res.sourceName})"
                                    } else {
                                        "Built-In Offline Study Summary (${res.sourceName})"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) {
                                        "$desc — Este recurso está incluido en tu biblioteca desde la instalación para consulta rápida offline. También puedes abrir la fuente completa cuando tengas conexión a internet."
                                    } else {
                                        "$desc — Included directly inside Sacred Light from installation for instant offline study, and paired with direct free web access whenever you go online."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                OutlinedButton(
                                    onClick = { openSafeExternalUrl(context, res.url) },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isEs) "Abrir Fuente en Línea" else "Open Full Online Source")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

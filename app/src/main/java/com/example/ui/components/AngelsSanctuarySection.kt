package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.model.BookmarkType
import com.example.data.offline.AngelArtworkEntry
import com.example.data.offline.AngelCompendiumEntry
import com.example.data.offline.AngelEntryGroup
import com.example.data.offline.OfflineAngelsCompendiumData
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.MarianIndigo

private const val WIKIMEDIA_ART_USER_AGENT =
    "SacredLightAndroid/30.0 (https://sacredlight.app; mailto:chovetito12@gmail.com)"

@Composable
fun AngelsSanctuarySection(
    isEs: Boolean,
    savedKeys: Set<String>,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedGroup by remember { mutableStateOf(AngelEntryGroup.NINE_CHOIRS) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(OfflineAngelsCompendiumData.allEntries.first().id) }
    var fullscreenArt by remember { mutableStateOf<Triple<String, Any, String>?>(null) } // title, model, caption

    val angelVoice = remember(isEs) { SacredLiaisonId.ARCHANGEL_GABRIEL_ANGELS.toVoiceProfile(isEs) }
    val context = LocalContext.current

    val filteredEntries = remember(selectedGroup, searchQuery) {
        val q = searchQuery.trim()
        val base = if (q.isNotEmpty()) {
            OfflineAngelsCompendiumData.allEntries
        } else {
            OfflineAngelsCompendiumData.allEntries.filter { it.group == selectedGroup }
        }
        base.filter { e ->
            q.isEmpty() ||
                e.nameEn.contains(q, ignoreCase = true) ||
                e.nameEs.contains(q, ignoreCase = true) ||
                e.descriptionEn.contains(q, ignoreCase = true) ||
                e.descriptionEs.contains(q, ignoreCase = true) ||
                e.fullStoryEn.contains(q, ignoreCase = true) ||
                e.scriptureAndTraditionRefs.contains(q, ignoreCase = true)
        }
    }

    val filteredArt = remember(searchQuery) {
        val q = searchQuery.trim()
        OfflineAngelsCompendiumData.angelArtworks.filter { a ->
            q.isEmpty() ||
                a.titleEn.contains(q, ignoreCase = true) ||
                a.titleEs.contains(q, ignoreCase = true) ||
                a.artistAndYear.contains(q, ignoreCase = true) ||
                a.descriptionEn.contains(q, ignoreCase = true)
        }
    }

    fullscreenArt?.let { (title, model, caption) ->
        Dialog(
            onDismissRequest = { fullscreenArt = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                color = Color(0xF00A1224),
                modifier = Modifier.fillMaxSize()
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = model,
                        contentDescription = title,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    )
                    IconButton(
                        onClick = { fullscreenArt = null },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp)
                            .testTag("angel_art_fullscreen_close")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar imagen" else "Close fullscreen artwork",
                            tint = Color.White
                        )
                    }
                    Surface(
                        color = Color(0xCC0D182F),
                        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif),
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = caption,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFD6E4FF)
                            )
                        }
                    }
                }
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Luminous Editorial Sanctuary Header with Classical Angels Art Strip
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.2.dp, CandleGold.copy(alpha = 0.65f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(id = R.drawable.img_angel_seven_archangels),
                    contentDescription = if (isEs) "Santuario Celestial de los Ángeles" else "Angels Sanctuary Classical Artwork",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(132.dp)
                )
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = CandleGold
                        )
                        Text(
                            text = if (isEs) {
                                "Santuario de los Ángeles (${OfflineAngelsCompendiumData.totalItemsCount})"
                            } else {
                                "Angels Sanctuary (${OfflineAngelsCompendiumData.totalItemsCount})"
                            },
                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = FontFamily.Serif),
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = if (isEs) {
                            "${OfflineAngelsCompendiumData.choirsCount} Coros Celestiales • ${OfflineAngelsCompendiumData.knownNamedCount} Ángeles con Nombre • ${OfflineAngelsCompendiumData.unnamedBiblicalCount} Ángeles Bíblicos • ${OfflineAngelsCompendiumData.artworksCount} Obras Clásicas."
                        } else {
                            "${OfflineAngelsCompendiumData.choirsCount} Heavenly Choirs • ${OfflineAngelsCompendiumData.knownNamedCount} Named Angels • ${OfflineAngelsCompendiumData.unnamedBiblicalCount} Biblical Angels • ${OfflineAngelsCompendiumData.artworksCount} Masterpiece Artworks."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Category Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(AngelEntryGroup.entries) { group ->
                val count = when (group) {
                    AngelEntryGroup.NINE_CHOIRS -> OfflineAngelsCompendiumData.choirsCount
                    AngelEntryGroup.KNOWN_NAMED -> OfflineAngelsCompendiumData.knownNamedCount
                    AngelEntryGroup.UNNAMED_BIBLICAL -> OfflineAngelsCompendiumData.unnamedBiblicalCount
                    AngelEntryGroup.ARTWORK_GALLERY -> OfflineAngelsCompendiumData.artworksCount
                }
                FilterChip(
                    selected = selectedGroup == group,
                    onClick = { selectedGroup = group },
                    label = {
                        Text(
                            text = "${if (isEs) group.labelEs else group.labelEn} ($count)",
                            fontWeight = if (selectedGroup == group) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    modifier = Modifier.testTag("angels_group_chip_${group.name.lowercase()}")
                )
            }
        }

        // Search
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            singleLine = true,
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar búsqueda" else "Clear search")
                    }
                }
            },
            label = {
                Text(
                    if (isEs) "Buscar coro, nombre de ángel, historia o cita bíblica..."
                    else "Search choir, angel name, biblical story, or verse..."
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("angels_search_input")
        )

        if (selectedGroup == AngelEntryGroup.ARTWORK_GALLERY && searchQuery.isBlank()) {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val useTwoColumns = maxWidth >= 640.dp
                if (useTwoColumns) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        filteredArt.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                pair.forEach { art ->
                                    Box(modifier = Modifier.weight(1f)) {
                                        AngelArtworkCard(
                                            art = art,
                                            isEs = isEs,
                                            speakingId = speakingId,
                                            angelVoice = angelVoice,
                                            onSpeak = onSpeak,
                                            onOpenFullscreen = {
                                                val model: Any = art.remoteImageUrl?.let { url ->
                                                    ImageRequest.Builder(context)
                                                        .data(url)
                                                        .addHeader("User-Agent", WIKIMEDIA_ART_USER_AGENT)
                                                        .fallback(art.localFallbackRes)
                                                        .error(art.localFallbackRes)
                                                        .placeholder(art.localFallbackRes)
                                                        .crossfade(true)
                                                        .build()
                                                } ?: art.localFallbackRes
                                                fullscreenArt = Triple(
                                                    if (isEs) art.titleEs else art.titleEn,
                                                    model,
                                                    "${art.artistAndYear} • ${art.scriptureRef}\n${if (isEs) art.descriptionEs else art.descriptionEn}"
                                                )
                                            }
                                        )
                                    }
                                }
                                if (pair.size == 1) Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        filteredArt.forEach { art ->
                            AngelArtworkCard(
                                art = art,
                                isEs = isEs,
                                speakingId = speakingId,
                                angelVoice = angelVoice,
                                onSpeak = onSpeak,
                                onOpenFullscreen = {
                                    val model: Any = art.remoteImageUrl?.let { url ->
                                        ImageRequest.Builder(context)
                                            .data(url)
                                            .addHeader("User-Agent", WIKIMEDIA_ART_USER_AGENT)
                                            .fallback(art.localFallbackRes)
                                            .error(art.localFallbackRes)
                                            .placeholder(art.localFallbackRes)
                                            .crossfade(true)
                                            .build()
                                    } ?: art.localFallbackRes
                                    fullscreenArt = Triple(
                                        if (isEs) art.titleEs else art.titleEn,
                                        model,
                                        "${art.artistAndYear} • ${art.scriptureRef}\n${if (isEs) art.descriptionEs else art.descriptionEn}"
                                    )
                                }
                            )
                        }
                    }
                }
            }
        } else {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val useSplitDetail = maxWidth >= 660.dp && filteredEntries.isNotEmpty()
                if (useSplitDetail) {
                    val activeEntry = filteredEntries.firstOrNull { it.id == expandedId } ?: filteredEntries.first()
                    val activeBookmarkKey = "${BookmarkType.DEVOTIONAL.name}:${activeEntry.id}"
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(
                            modifier = Modifier.weight(0.44f),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            filteredEntries.forEach { entry ->
                                val selected = entry.id == activeEntry.id
                                Card(
                                    shape = RoundedCornerShape(18.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (selected) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                                        else MaterialTheme.colorScheme.surface
                                    ),
                                    border = BorderStroke(
                                        width = if (selected) 1.5.dp else 1.dp,
                                        color = if (selected) CandleGold else MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { expandedId = entry.id }
                                        .testTag("angel_card_${entry.id}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Image(
                                            painter = painterResource(entry.localArtRes),
                                            contentDescription = if (isEs) entry.nameEs else entry.nameEn,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .size(52.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (isEs) entry.nameEs else entry.nameEn,
                                                style = MaterialTheme.typography.titleSmall.copy(fontFamily = FontFamily.Serif),
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = if (isEs) entry.subtitleEs else entry.subtitleEn,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        Box(modifier = Modifier.weight(0.56f)) {
                            AngelDetailCard(
                                entry = activeEntry,
                                isEs = isEs,
                                isExpanded = true,
                                isSaved = activeBookmarkKey in savedKeys,
                                speakingId = speakingId,
                                angelVoice = angelVoice,
                                onToggleExpand = {},
                                onSpeak = onSpeak,
                                onToggleBookmark = {
                                    onToggleBookmark(
                                        activeEntry.id,
                                        BookmarkType.DEVOTIONAL,
                                        if (isEs) activeEntry.nameEs else activeEntry.nameEn,
                                        activeEntry.scriptureAndTraditionRefs
                                    )
                                },
                                onAskCompanion = onAskCompanion,
                                onOpenFullscreen = {
                                    val model: Any = activeEntry.remoteArtUrl?.let { url ->
                                        ImageRequest.Builder(context)
                                            .data(url)
                                            .addHeader("User-Agent", WIKIMEDIA_ART_USER_AGENT)
                                            .fallback(activeEntry.localArtRes)
                                            .error(activeEntry.localArtRes)
                                            .placeholder(activeEntry.localArtRes)
                                            .crossfade(true)
                                            .build()
                                    } ?: activeEntry.localArtRes
                                    fullscreenArt = Triple(
                                        if (isEs) activeEntry.nameEs else activeEntry.nameEn,
                                        model,
                                        "${if (isEs) activeEntry.artCreditEs else activeEntry.artCreditEn} • ${activeEntry.scriptureAndTraditionRefs}"
                                    )
                                }
                            )
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        filteredEntries.forEach { entry ->
                            val isExpanded = expandedId == entry.id
                            val bookmarkKey = "${BookmarkType.DEVOTIONAL.name}:${entry.id}"
                            val isSaved = bookmarkKey in savedKeys
                            AngelDetailCard(
                                entry = entry,
                                isEs = isEs,
                                isExpanded = isExpanded,
                                isSaved = isSaved,
                                speakingId = speakingId,
                                angelVoice = angelVoice,
                                onToggleExpand = { expandedId = if (isExpanded) null else entry.id },
                                onSpeak = onSpeak,
                                onToggleBookmark = {
                                    onToggleBookmark(
                                        entry.id,
                                        BookmarkType.DEVOTIONAL,
                                        if (isEs) entry.nameEs else entry.nameEn,
                                        entry.scriptureAndTraditionRefs
                                    )
                                },
                                onAskCompanion = onAskCompanion,
                                onOpenFullscreen = {
                                    val model: Any = entry.remoteArtUrl?.let { url ->
                                        ImageRequest.Builder(context)
                                            .data(url)
                                            .addHeader("User-Agent", WIKIMEDIA_ART_USER_AGENT)
                                            .fallback(entry.localArtRes)
                                            .error(entry.localArtRes)
                                            .placeholder(entry.localArtRes)
                                            .crossfade(true)
                                            .build()
                                    } ?: entry.localArtRes
                                    fullscreenArt = Triple(
                                        if (isEs) entry.nameEs else entry.nameEn,
                                        model,
                                        "${if (isEs) entry.artCreditEs else entry.artCreditEn} • ${entry.scriptureAndTraditionRefs}"
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AngelDetailCard(
    entry: AngelCompendiumEntry,
    isEs: Boolean,
    isExpanded: Boolean,
    isSaved: Boolean,
    speakingId: String?,
    angelVoice: VoiceProfile,
    onToggleExpand: () -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: () -> Unit,
    onAskCompanion: (String) -> Unit,
    onOpenFullscreen: () -> Unit
) {
    val context = LocalContext.current
    val name = if (isEs) entry.nameEs else entry.nameEn
    val subtitle = if (isEs) entry.subtitleEs else entry.subtitleEn
    val meaning = if (isEs) entry.meaningOrRankEs else entry.meaningOrRankEn
    val desc = if (isEs) entry.descriptionEs else entry.descriptionEn
    val fullStory = if (isEs) entry.fullStoryEs else entry.fullStoryEn
    val prayer = if (isEs) entry.prayerOrReflectionEs else entry.prayerOrReflectionEn
    val speakKey = "angel_entry_${entry.id}"
    val isSpeaking = speakingId == speakKey
    val previewPainter = if (LocalInspectionMode.current) painterResource(entry.localArtRes) else null

    val imageModel: Any = remember(entry.id, entry.remoteArtUrl) {
        entry.remoteArtUrl?.let { url ->
            ImageRequest.Builder(context)
                .data(url)
                .addHeader("User-Agent", WIKIMEDIA_ART_USER_AGENT)
                .fallback(entry.localArtRes)
                .error(entry.localArtRes)
                .placeholder(entry.localArtRes)
                .crossfade(true)
                .build()
        } ?: entry.localArtRes
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)),
        border = BorderStroke(
            width = if (isExpanded) 1.5.dp else 1.dp,
            color = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("angel_card_${entry.id}")
    ) {
        Column(
            modifier = Modifier
                .clickable { onToggleExpand() }
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onOpenFullscreen() }
                ) {
                    AsyncImage(
                        model = imageModel,
                        contentDescription = name,
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = entry.scriptureAndTraditionRefs,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("angel_bookmark_${entry.id}")
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (isEs) "Guardar" else "Bookmark",
                        tint = if (isSaved) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = meaning,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }

            Text(
                text = desc,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (isExpanded) {
                HorizontalDivider()
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 10f)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onOpenFullscreen() }
                ) {
                    AsyncImage(
                        model = imageModel,
                        contentDescription = name,
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Surface(
                        color = Color(0xB30B1426),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Fullscreen, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                            Text(
                                text = if (isEs) "Pantalla Completa" else "Fullscreen Art",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }
                Text(
                    text = if (isEs) entry.artCreditEs else entry.artCreditEn,
                    style = MaterialTheme.typography.labelSmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = if (isEs) "Historia Completa y Enseñanza" else "Full Story & Sacred Tradition",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = fullStory,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isEs) "Oración y Reflexión" else "Prayer & Reflection",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = prayer,
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            onSpeak(
                                speakKey,
                                "$name. $desc $fullStory $prayer",
                                angelVoice
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CandleGoldBright,
                            contentColor = MarianIndigo
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("angel_speak_${entry.id}")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isSpeaking) {
                                if (isEs) "Detener" else "Stop"
                            } else {
                                if (isEs) "Escuchar" else "Play"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            val prompt = if (isEs) {
                                "Cuéntame más sobre $name (${entry.scriptureAndTraditionRefs}) y cómo fortalece mi fe hoy."
                            } else {
                                "Tell me more about $name (${entry.scriptureAndTraditionRefs}) and how this heavenly messenger encourages my faith today."
                            }
                            onAskCompanion(prompt)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("angel_ask_${entry.id}")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Preguntar" else "Ask AI")
                    }
                }
            } else {
                Text(
                    text = if (isEs) "Toca para leer historia completa, obra de arte y oración ▾" else "Tap to read full story, artwork & prayer ▾",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun AngelArtworkCard(
    art: AngelArtworkEntry,
    isEs: Boolean,
    speakingId: String?,
    angelVoice: VoiceProfile,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onOpenFullscreen: () -> Unit
) {
    val context = LocalContext.current
    val title = if (isEs) art.titleEs else art.titleEn
    val desc = if (isEs) art.descriptionEs else art.descriptionEn
    val previewPainter = if (LocalInspectionMode.current) painterResource(art.localFallbackRes) else null
    val speakKey = "angel_art_${art.id}"
    val isSpeaking = speakingId == speakKey

    val model: Any = remember(art.id, art.remoteImageUrl) {
        art.remoteImageUrl?.let { url ->
            ImageRequest.Builder(context)
                .data(url)
                .addHeader("User-Agent", WIKIMEDIA_ART_USER_AGENT)
                .fallback(art.localFallbackRes)
                .error(art.localFallbackRes)
                .placeholder(art.localFallbackRes)
                .crossfade(true)
                .build()
        } ?: art.localFallbackRes
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("angel_art_card_${art.id}")
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clickable { onOpenFullscreen() }
            ) {
                AsyncImage(
                    model = model,
                    contentDescription = title,
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    color = Color(0xB30B1426),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.Fullscreen, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Text(
                            text = if (isEs) "Ampliar" else "Fullscreen",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White
                        )
                    }
                }
            }
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${art.artistAndYear} • ${art.scriptureRef}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(2.dp))
                Button(
                    onClick = { onSpeak(speakKey, "$title. ${art.scriptureRef}. $desc", angelVoice) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CandleGoldBright,
                        contentColor = MarianIndigo
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("angel_art_speak_${art.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Historia" else "Play Story"),
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(4.dp))
            }
        }
    }
}

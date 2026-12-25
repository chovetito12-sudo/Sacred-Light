package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import coil.compose.AsyncImage
import com.example.data.encyclopedia.FullEncyclopediaArticle
import com.example.data.encyclopedia.KnownSacredArtwork
import com.example.data.encyclopedia.SacredEncyclopediaService
import com.example.data.network.PublicDomainDownloader
import com.example.media.VoiceProfile

data class EncyclopediaFactItem(
    val labelEn: String,
    val labelEs: String,
    val value: String
)

/**
 * Reusable Wikipedia-grade "Full Encyclopedia, History & Data" tab panel used across:
 * - Saints, Martyrs, Beatified & Venerables
 * - Marian & Sacred Apparitions
 * - Classical Animated Bible Stories
 * - Kids Garden Bible Stories
 *
 * Displays structured historical facts immediately (100% offline), the bundled offline
 * Wikipedia historical dossier, AND automatically fetches & caches the complete multi-section
 * Wikipedia article on disk so every section stays available offline thereafter.
 */
@Composable
fun FullEncyclopediaHistoryPanel(
    cacheKey: String,
    subjectTitle: String,
    wikiSlugEn: String,
    wikiSlugEs: String,
    isEs: Boolean,
    facts: List<EncyclopediaFactItem>,
    offlineFallbackDeepNotes: String,
    entryIdForOfflineAsset: String? = null,
    audioId: String,
    voiceProfile: VoiceProfile,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var article by remember(cacheKey, isEs) { mutableStateOf<FullEncyclopediaArticle?>(null) }
    var isLoading by remember(cacheKey, isEs) { mutableStateOf(true) }
    var reloadNonce by remember(cacheKey) { mutableIntStateOf(0) }

    LaunchedEffect(cacheKey, isEs, reloadNonce) {
        isLoading = true
        article = SacredEncyclopediaService.loadFullArticle(
            context = context,
            cacheKey = cacheKey,
            wikiSlugEn = wikiSlugEn,
            wikiSlugEs = wikiSlugEs,
            fallbackTitle = subjectTitle,
            isEs = isEs,
            entryIdForOfflineAsset = entryIdForOfflineAsset,
            forceRefresh = reloadNonce > 0
        )
        isLoading = false
    }

    val isSpeaking = speakingId == audioId

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Structured Historical Infobox / Fact Sheet
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f)),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.HistoryEdu,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = if (isEs) "Ficha Histórica y Datos Clave" else "Historical Infobox & Key Data",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                facts.filter { it.value.isNotBlank() }.forEach { fact ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = if (isEs) "${fact.labelEs}:" else "${fact.labelEn}:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.weight(0.36f)
                        )
                        Text(
                            text = fact.value,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(0.64f)
                        )
                    }
                }
            }
        }

        // Audio narration button for the entire full encyclopedia entry
        val loaded = article
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledTonalButton(
                onClick = {
                    val fullSpeech = buildString {
                        append(subjectTitle).append(". ")
                        if (loaded != null && loaded.leadSummary.isNotBlank()) {
                            append(loaded.leadSummary).append(" ")
                            loaded.sections.take(6).forEach { sec ->
                                append(sec.heading).append(". ").append(sec.body).append(" ")
                            }
                        } else {
                            append(offlineFallbackDeepNotes)
                        }
                    }.take(7500)
                    onSpeak(audioId, fullSpeech, voiceProfile)
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("encyclopedia_listen_${cacheKey}")
            ) {
                Icon(
                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    if (isSpeaking) (if (isEs) "Detener Lectura" else "Stop Reading")
                    else (if (isEs) "Escuchar Enciclopedia" else "Listen Full History")
                )
            }
            OutlinedButton(
                onClick = { reloadNonce += 1 },
                modifier = Modifier.testTag("encyclopedia_refresh_${cacheKey}")
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = if (isEs) "Actualizar" else "Refresh", modifier = Modifier.size(18.dp))
            }
        }

        if (isLoading) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = if (isEs) "Cargando artículo histórico completo..." else "Loading complete historical encyclopedia article...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (loaded != null) {
            // Status pill showing full article / offline cached state
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Rounded.OfflinePin, contentDescription = null, modifier = Modifier.size(14.dp))
                    Text(
                        text = when {
                            loaded.isFullLiveArticle && loaded.sections.isNotEmpty() ->
                                if (isEs) "Artículo completo guardado offline (${loaded.sections.size + 1} secciones)"
                                else "Complete Wikipedia article cached offline (${loaded.sections.size + 1} sections)"
                            loaded.leadSummary.isNotBlank() ->
                                if (isEs) "Archivo enciclopédico offline integrado"
                                else "Built-in offline encyclopedic archive"
                            else ->
                                if (isEs) "Crónica histórica profunda offline"
                                else "Deep offline historical chronicle"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }

            // Lead comprehensive overview
            if (loaded.leadSummary.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (isEs) "Biografía e Historia General" else "Encyclopedic Overview & Life History",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = loaded.leadSummary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // All full historical sections (Early life, Ministry, Martyrdom, Theology, Veneration, Legacy...)
            loaded.sections.forEach { sec ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = sec.heading,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = sec.body,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Always also include our curated offline devotional & historical commentary below
        if (offlineFallbackDeepNotes.isNotBlank()) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.28f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (isEs) "Contexto Espiritual y Archivo Offline de Sacred Light" else "Sacred Light Offline Spiritual & Historical Chronicle",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = offlineFallbackDeepNotes,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // CC BY-SA attribution + direct open-in-browser link
        if (loaded != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isEs) "Fuente enciclopédica: Wikipedia (CC BY-SA 4.0)" else "Encyclopedia source: Wikipedia (CC BY-SA 4.0)",
                    style = MaterialTheme.typography.labelSmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                OutlinedButton(
                    onClick = { PublicDomainDownloader.openInBrowser(context, loaded.wikipediaUrl) }
                ) {
                    Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Wikipedia")
                }
            }
        }
    }
}

/**
 * Displays authentic known historic paintings, icons, statues, stained glass, and archival
 * photographs for a specific Saint, Martyr, Apparition, or Bible Story from Wikimedia Commons,
 * with graceful fallback to bespoke bundled classical sacred artwork when offline.
 */
@Composable
fun KnownArtworkGalleryPanel(
    cacheKey: String,
    subjectNameEn: String,
    subjectDisplayName: String,
    primaryArtworkUrl: String?,
    @DrawableRes bundledFallbackRes: Int,
    isEs: Boolean,
    kidSafeOnly: Boolean = false,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val initialOfflineArt = remember(cacheKey, subjectDisplayName, primaryArtworkUrl, kidSafeOnly) {
        if (!primaryArtworkUrl.isNullOrBlank()) {
            listOf(
                KnownSacredArtwork(
                    id = "${cacheKey}_primary_offline",
                    title = subjectDisplayName,
                    artistAndDate = if (kidSafeOnly) {
                        if (isEs) "Ilustración Infantil Segura Incluida Offline" else "Kid-Safe Storybook Illustration (Offline)"
                    } else {
                        if (isEs) "Obra Histórica / Retrato Incluido Offline" else "Bundled Offline Historic Painting / Portrait"
                    },
                    description = if (kidSafeOnly) {
                        if (isEs) {
                            "Ilustración infantil 100% apta para toda la familia de $subjectDisplayName, verificada e incluida sin conexión en el Jardín Infantil de San Juan Diego."
                        } else {
                            "100% family-friendly, kid-safe storybook illustration of $subjectDisplayName verified and bundled offline inside Saint Juan Diego's Kids Garden."
                        }
                    } else if (isEs) {
                        "Pintura clásica, ícono o retrato histórico de archivo de $subjectDisplayName incluido dentro de la app para consulta 100% sin conexión."
                    } else {
                        "Verified public-domain historic painting, statue, icon, or archival portrait of $subjectDisplayName bundled directly inside the app for 100% offline viewing."
                    },
                    imageUrl = primaryArtworkUrl,
                    sourcePageUrl = "https://commons.wikimedia.org/w/index.php?search=${java.net.URLEncoder.encode(subjectNameEn, "UTF-8")}"
                )
            )
        } else {
            emptyList()
        }
    }
    var artworks by remember(cacheKey) { mutableStateOf(initialOfflineArt) }
    var isLoading by remember(cacheKey) { mutableStateOf(!kidSafeOnly) }

    LaunchedEffect(cacheKey, subjectNameEn, primaryArtworkUrl, kidSafeOnly) {
        if (kidSafeOnly) {
            isLoading = false
            return@LaunchedEffect
        }
        isLoading = true
        val loaded = SacredEncyclopediaService.loadKnownArtworks(
            context = context,
            cacheKey = cacheKey,
            searchSubjectEn = subjectNameEn,
            primaryImageUrl = primaryArtworkUrl
        )
        if (loaded.isNotEmpty()) {
            artworks = loaded
        }
        isLoading = false
    }

    val fallbackPainter = painterResource(id = bundledFallbackRes)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Collections,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Column {
                Text(
                    text = if (isEs) "Obras de Arte y Retratos Históricos" else "Known Paintings, Statues & Historic Portraits",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEs) {
                        "Pinturas clásicas de museos, íconos, estatuas y retratos de archivo de $subjectDisplayName"
                    } else {
                        "Famous masterwork paintings, statues, icons & archival portraits depicting $subjectDisplayName"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.5.dp)
            }
        }

        if (artworks.isEmpty() && !isLoading) {
            // Always show the bundled high-res classical portrait offline
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column {
                    BundledOfflineAssetImage(
                        imageUriOrPath = null,
                        fallbackDrawableRes = bundledFallbackRes,
                        contentDescription = subjectDisplayName,
                        contentScale = ContentScale.Fit,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = subjectDisplayName,
                        fullscreenSubtitle = if (isEs) "Arte Sagrado Clásico" else "Classical Sacred Artwork",
                        showFullscreenBadge = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .background(androidx.compose.ui.graphics.Color(0xFF14110E))
                            .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                    )
                    Text(
                        text = if (isEs) {
                            "Toca la pintura para verla en pantalla completa sin cortes. Arte sagrado incluido offline para $subjectDisplayName."
                        } else {
                            "Tap the painting to open full screen without cropping. Bundled classical sacred artwork for $subjectDisplayName."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        } else {
            artworks.forEach { art ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        BundledOfflineAssetImage(
                            imageUriOrPath = art.imageUrl,
                            fallbackDrawableRes = bundledFallbackRes,
                            contentDescription = art.title,
                            contentScale = ContentScale.Fit,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = art.title,
                            fullscreenSubtitle = art.artistAndDate,
                            showFullscreenBadge = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f)
                                .background(androidx.compose.ui.graphics.Color(0xFF14110E))
                                .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                        )
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = art.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = art.artistAndDate,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = art.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(
                                onClick = { PublicDomainDownloader.openInBrowser(context, art.sourcePageUrl) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Ver Obra Original en Archivo" else "Inspect Archival Source")
                            }
                        }
                    }
                }
            }
        }
    }
}

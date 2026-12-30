package com.example.ui.components

import android.content.Context
import android.graphics.BitmapFactory
import android.util.Base64
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.community.CommunityBoardPost
import com.example.data.community.CommunityBoardRepository
import com.example.data.community.CommunityContentModerator
import com.example.data.community.CommunityPostEncouragement
import com.example.ui.theme.CandleGoldBright
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch

private object LocalHiddenPostsStore {
    private const val PREFS = "sacred_light_hidden_community_posts"
    private const val KEY = "hidden_ids"

    fun loadHiddenIds(context: Context): Set<String> =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getStringSet(KEY, emptySet()) ?: emptySet()

    fun hidePost(context: Context, postId: String): Set<String> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val updated = (prefs.getStringSet(KEY, emptySet()) ?: emptySet()) + postId
        prefs.edit().putStringSet(KEY, updated).apply()
        return updated
    }
}

private fun decodeDataUrlBitmap(dataUrl: String?): ImageBitmap? {
    if (dataUrl.isNullOrBlank()) return null
    return runCatching {
        val b64 = dataUrl.substringAfter("base64,", dataUrl)
        val bytes = Base64.decode(b64, Base64.DEFAULT)
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap()
    }.getOrNull()
}

/**
 * Real-Time Web+Android Parity Community Board for Kids Art, Prayers, Testimonies & Music
 * backed by Firestore `/communityPosts`, `/amens`, `/encouragements`, and `/communityReports`,
 * with 10 One-Tap Bilingual Positive Cheer Stickers, 1 Thess 5:11 Kindness Coaching,
 * Fullscreen Artwork Lightbox, and Calm "Hide & Flag for Kindness Review".
 */
@Composable
fun KindnessCommunityPostsTab(
    posts: List<CommunityBoardPost>,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onOpenKidsArtStudio: () -> Unit,
    onNotice: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val myEmail = Firebase.auth.currentUser?.email.orEmpty()
    val isAdmin = myEmail.equals("chovetito12@gmail.com", ignoreCase = true)

    var filterType by remember { mutableStateOf("all") } // all, kids-art, prayer, testimony, music
    var hiddenPostIds by remember(context) { mutableStateOf(LocalHiddenPostsStore.loadHiddenIds(context)) }
    var showComposer by remember { mutableStateOf(false) }
    var lightboxPost by remember { mutableStateOf<CommunityBoardPost?>(null) }
    var cheerTargetPost by remember { mutableStateOf<CommunityBoardPost?>(null) }
    var flagTargetPost by remember { mutableStateOf<CommunityBoardPost?>(null) }

    val visiblePosts = remember(posts, filterType, hiddenPostIds) {
        posts.filter { p ->
            p.id !in hiddenPostIds && (filterType == "all" || p.type == filterType)
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Quick Action Row: Paint & Share Kids Art + New Kindness Post
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
            border = BorderStroke(1.dp, CandleGoldBright.copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "🎨 Arte Infantil y Tablón de Bondad (Web + Android en Vivo)" else "🎨 Kids Art & Kindness Community Board (Live Web + Android)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = if (isEs) {
                        "«Anímense unos a otros y edifíquense mutuamente.» (1 Tes 5:11) • Comparte dibujos de niños, oraciones, testimonios y stickers positivos."
                    } else {
                        "\"Encourage one another and build each other up.\" (1 Thess 5:11) • Share kids' paintings, prayers, testimonies, and positive cheer stickers!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onOpenKidsArtStudio,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("community_paint_share_kids_art_btn")
                    ) {
                        Icon(Icons.Rounded.Brush, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isEs) "Pintar y Compartir" else "Paint & Share Art",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    FilledTonalButton(
                        onClick = { showComposer = !showComposer },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("community_new_kindness_post_btn")
                    ) {
                        Text(
                            text = if (showComposer) {
                                if (isEs) "Cerrar" else "Close"
                            } else if (isEs) {
                                "+ Nueva Publicación"
                            } else {
                                "+ Share Prayer/Note"
                            },
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // Inline Composer for Prayers / Testimonies / Music Notes
        if (showComposer) {
            var postType by remember { mutableStateOf("prayer") }
            var title by remember { mutableStateOf("") }
            var body by remember { mutableStateOf("") }
            var scriptureRef by remember { mutableStateOf("") }
            var localError by remember { mutableStateOf<String?>(null) }
            var isSubmitting by remember { mutableStateOf(false) }

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        val types = listOf(
                            "prayer" to (if (isEs) "🙏 Oración" else "🙏 Prayer"),
                            "testimony" to (if (isEs) "✨ Testimonio" else "✨ Testimony"),
                            "music" to (if (isEs) "🎵 Música" else "🎵 Music")
                        )
                        items(types) { (tId, label) ->
                            FilterChip(
                                selected = postType == tId,
                                onClick = { postType = tId },
                                label = { Text(label) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it.take(160); localError = null },
                        label = { Text(if (isEs) "Título" else "Title") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = body,
                        onValueChange = { body = it.take(2000); localError = null },
                        label = { Text(if (isEs) "Mensaje amable o petición" else "Kind message or prayer") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = scriptureRef,
                        onValueChange = { scriptureRef = it.take(120) },
                        label = { Text(if (isEs) "Cita Bíblica (opcional)" else "Scripture Ref (optional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    localError?.let { err ->
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = err,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                    Button(
                        enabled = !isSubmitting,
                        onClick = {
                            scope.launch {
                                isSubmitting = true
                                val res = repo.publishCommunityPost(
                                    type = postType,
                                    title = title,
                                    content = body,
                                    scriptureRef = scriptureRef,
                                    ageGroup = "family",
                                    isEs = isEs
                                )
                                isSubmitting = false
                                res.onSuccess {
                                    title = ""; body = ""; scriptureRef = ""; showComposer = false
                                    onNotice(if (isEs) "¡Publicado con éxito en la comunidad!" else "Shared to the Kindness Community Board!", false)
                                }.onFailure { e ->
                                    localError = e.message
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Publicar en Comunidad" else "Publish to Board")
                    }
                }
            }
        }

        // Category Filter Chips (including "🎨 Kids Art")
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.testTag("kindness_board_filter_row")
        ) {
            val filters = listOf(
                "all" to (if (isEs) "Todo (${posts.size})" else "All (${posts.size})"),
                "kids-art" to (if (isEs) "🎨 Arte Infantil" else "🎨 Kids Art"),
                "prayer" to (if (isEs) "🙏 Oraciones" else "🙏 Prayers"),
                "testimony" to (if (isEs) "✨ Testimonios" else "✨ Testimonies"),
                "music" to (if (isEs) "🎵 Música" else "🎵 Music")
            )
            items(filters) { (id, label) ->
                FilterChip(
                    selected = filterType == id,
                    onClick = { filterType = id },
                    label = { Text(label) },
                    modifier = Modifier.testTag("kindness_filter_$id")
                )
            }
        }

        if (visiblePosts.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isEs) "Aún no hay publicaciones aquí. ¡Sé el primero en compartir un dibujo infantil o una oración!" else "No posts in this filter yet. Be the first to share a kids' painting or prayer!",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    FilledTonalButton(onClick = onOpenKidsArtStudio) {
                        Text(if (isEs) "🎨 Abrir Estudio de Arte Infantil" else "🎨 Open Kids Art Studio")
                    }
                }
            }
        }

        visiblePosts.forEach { post ->
            KindnessBoardPostCard(
                post = post,
                myUid = myUid,
                isAdmin = isAdmin,
                repo = repo,
                isEs = isEs,
                onOpenLightbox = { lightboxPost = post },
                onOpenCheerDialog = { cheerTargetPost = post },
                onFlagPost = { flagTargetPost = post },
                onNotice = onNotice
            )
        }
    }

    // Fullscreen Artwork Zoom Lightbox (1x-5x)
    lightboxPost?.let { post ->
        val bmp = remember(post.artworkDataUrl) { decodeDataUrlBitmap(post.artworkDataUrl) }
        var scale by remember { mutableFloatStateOf(1f) }
        UniversalFullscreenStageDialog(
            title = post.title,
            subtitle = "${post.authorName} • ${post.artworkSummary}",
            isEs = isEs,
            darkBackdrop = true,
            onDismiss = { lightboxPost = null },
            testTagPrefix = "kids_art_lightbox"
        ) { _, _ ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTransformGestures { _, _, zoom, _ ->
                            scale = (scale * zoom).coerceIn(1f, 5f)
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                if (bmp != null) {
                    Image(
                        bitmap = bmp,
                        contentDescription = post.title,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .graphicsLayer(scaleX = scale, scaleY = scale)
                    )
                }
            }
        }
    }

    // 10 One-Tap Bilingual Positive Cheer Stickers + Guided Kind Note Dialog
    cheerTargetPost?.let { target ->
        var selectedCheerId by remember(target.id) { mutableStateOf(CommunityContentModerator.cheerStickers.first().id) }
        var noteText by remember(target.id) { mutableStateOf("") }
        var coachMsg by remember(target.id) { mutableStateOf<String?>(null) }
        var sending by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { cheerTargetPost = null },
            title = {
                Text(
                    text = if (isEs) "💛 Enviar Ánimo a ${target.authorName}" else "💛 Encourage ${target.authorName}",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isEs) "1. Elige un sticker positivo (1 toque):" else "1. Pick a positive cheer sticker (1-tap):",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(CommunityContentModerator.cheerStickers) { st ->
                            FilterChip(
                                selected = selectedCheerId == st.id,
                                onClick = { selectedCheerId = st.id },
                                label = { Text("${st.emoji} ${if (isEs) st.labelEs else st.labelEn}") },
                                modifier = Modifier.testTag("cheer_sticker_${st.id}")
                            )
                        }
                    }
                    Text(
                        text = if (isEs) "2. Nota amable opcional (máx. 180 caracteres):" else "2. Optional kind note (max 180 chars):",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        val starters = if (isEs) CommunityContentModerator.kindWordStarterChipsEs else CommunityContentModerator.kindWordStarterChipsEn
                        items(starters) { chip ->
                            OutlinedButton(
                                onClick = { noteText = chip; coachMsg = null },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(chip, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                    OutlinedTextField(
                        value = noteText,
                        onValueChange = { noteText = it.take(180); coachMsg = null },
                        placeholder = { Text(if (isEs) "Escribe palabras que animen..." else "Write uplifting, kind words...") },
                        supportingText = { Text("${noteText.length}/180") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("cheer_kind_note_input")
                    )
                    coachMsg?.let { coach ->
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = coach,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    enabled = !sending,
                    onClick = {
                        scope.launch {
                            sending = true
                            val res = repo.sendPostEncouragement(
                                postId = target.id,
                                cheerId = selectedCheerId,
                                message = noteText,
                                isEs = isEs
                            )
                            sending = false
                            res.onSuccess {
                                cheerTargetPost = null
                                onNotice(if (isEs) "¡Ánimo enviado con cariño!" else "Encouragement sent with love!", false)
                            }.onFailure { e ->
                                coachMsg = e.message
                            }
                        }
                    },
                    modifier = Modifier.testTag("cheer_send_confirm_btn")
                ) {
                    Text(if (isEs) "Enviar Ánimo" else "Send Cheer")
                }
            },
            dismissButton = {
                TextButton(onClick = { cheerTargetPost = null }) {
                    Text(if (isEs) "Cancelar" else "Cancel")
                }
            }
        )
    }

    // Calm "Hide & Flag for Kindness Review" Dialog
    flagTargetPost?.let { target ->
        var reason by remember(target.id) { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { flagTargetPost = null },
            title = {
                Text(if (isEs) "Ocultar y Reportar para Revisión de Bondad" else "Hide & Flag for Kindness Review")
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isEs) {
                            "Esta publicación se ocultará inmediatamente en tu dispositivo y se enviará a revisión para mantener un espacio seguro y bondadoso."
                        } else {
                            "This post will be hidden immediately on your device and flagged for kindness review so our community stays gentle and family-safe."
                        },
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedTextField(
                        value = reason,
                        onValueChange = { reason = it.take(240) },
                        label = { Text(if (isEs) "Motivo (opcional)" else "Reason (optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        hiddenPostIds = LocalHiddenPostsStore.hidePost(context, target.id)
                        scope.launch {
                            repo.reportCommunityPost(target.id, reason)
                        }
                        flagTargetPost = null
                        onNotice(
                            if (isEs) "Publicación ocultada y enviada a revisión de bondad." else "Post hidden and flagged for kindness review.",
                            false
                        )
                    },
                    modifier = Modifier.testTag("confirm_flag_kindness_btn")
                ) {
                    Text(if (isEs) "Ocultar y Reportar" else "Hide & Flag")
                }
            },
            dismissButton = {
                TextButton(onClick = { flagTargetPost = null }) {
                    Text(if (isEs) "Cancelar" else "Cancel")
                }
            }
        )
    }
}

@Composable
private fun KindnessBoardPostCard(
    post: CommunityBoardPost,
    myUid: String,
    isAdmin: Boolean,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onOpenLightbox: () -> Unit,
    onOpenCheerDialog: () -> Unit,
    onFlagPost: () -> Unit,
    onNotice: (String, Boolean) -> Unit
) {
    val scope = rememberCoroutineScope()
    val artworkBitmap = remember(post.artworkDataUrl) { decodeDataUrlBitmap(post.artworkDataUrl) }
    var encouragements by remember(post.id) { mutableStateOf<List<CommunityPostEncouragement>>(emptyList()) }
    var showEncouragements by remember(post.id) { mutableStateOf(false) }

    LaunchedEffect(post.id, showEncouragements) {
        if (showEncouragements) {
            repo.observePostEncouragements(post.id).collect { res ->
                res.onSuccess { encouragements = it }
            }
        }
    }

    val typeBadge = when (post.type) {
        "kids-art" -> if (isEs) "🎨 Arte Infantil" else "🎨 Kids Art"
        "testimony" -> if (isEs) "✨ Testimonio" else "✨ Testimony"
        "music" -> if (isEs) "🎵 Música" else "🎵 Music"
        else -> if (isEs) "🙏 Oración" else "🙏 Prayer"
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (post.type == "kids-art") 1.5.dp else 1.dp,
            color = if (post.type == "kids-art") CandleGoldBright else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("kindness_post_card_${post.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = typeBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = post.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${post.authorName}${if (post.artworkSummary.isNotBlank()) " • ${post.artworkSummary}" else ""}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (post.authorId == myUid || isAdmin) {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    repo.deleteCommunityPost(post.id)
                                        .onSuccess {
                                            onNotice(if (isEs) "Publicación eliminada." else "Post removed.", false)
                                        }
                                }
                            }
                        ) {
                            Icon(Icons.Rounded.Delete, contentDescription = "Delete post", tint = MaterialTheme.colorScheme.error)
                        }
                    } else {
                        IconButton(onClick = onFlagPost) {
                            Icon(
                                Icons.Rounded.Flag,
                                contentDescription = if (isEs) "Ocultar y reportar" else "Hide & Flag for Kindness Review",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            if (artworkBitmap != null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White)
                        .clickable { onOpenLightbox() }
                ) {
                    Image(
                        bitmap = artworkBitmap,
                        contentDescription = post.title,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                    Surface(
                        color = Color(0xAA0F172A),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Fullscreen, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                            Text(if (isEs) "Ampliar" else "Zoom", style = MaterialTheme.typography.labelSmall, color = Color.White)
                        }
                    }
                }
            }

            if (post.content.isNotBlank() && post.content != post.title) {
                Text(
                    text = post.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Action Bar: Amen + Send Positive Cheer + View Cheers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalButton(
                    onClick = {
                        scope.launch {
                            repo.prayAmenOnPost(post.id)
                                .onSuccess { onNotice(if (isEs) "🙏 ¡Amén registrado!" else "🙏 Amen prayed!", false) }
                        }
                    },
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Icon(Icons.Rounded.VolunteerActivism, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("🙏 ${post.amenCount}")
                }
                Button(
                    onClick = onOpenCheerDialog,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Icon(Icons.Rounded.Favorite, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Animar (${post.encouragementCount})" else "Cheer (${post.encouragementCount})")
                }
                OutlinedButton(
                    onClick = { showEncouragements = !showEncouragements },
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(if (showEncouragements) (if (isEs) "Ocultar" else "Hide") else (if (isEs) "Ver" else "View"))
                }
            }

            if (showEncouragements) {
                if (encouragements.isEmpty()) {
                    Text(
                        text = if (isEs) "Sé el primero en dejar un sticker positivo." else "Be the first to leave a positive cheer sticker!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        encouragements.forEach { enc ->
                            val sticker = CommunityContentModerator.cheerStickers.firstOrNull { it.id == enc.cheerId }
                                ?: CommunityContentModerator.cheerStickers.first()
                            val canDeleteEnc = enc.userId == myUid || post.authorId == myUid || isAdmin
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${sticker.emoji} ${if (isEs) sticker.labelEs else sticker.labelEn} — ${enc.authorName}",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        if (enc.message.isNotBlank()) {
                                            Text(
                                                text = enc.message,
                                                style = MaterialTheme.typography.bodySmall
                                            )
                                        }
                                    }
                                    if (canDeleteEnc) {
                                        IconButton(
                                            onClick = {
                                                scope.launch {
                                                    repo.deletePostEncouragement(post.id, enc.userId)
                                                }
                                            }
                                        ) {
                                            Icon(Icons.Rounded.Delete, contentDescription = "Remove encouragement", modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

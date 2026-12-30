package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Login
import androidx.compose.material.icons.rounded.Poll
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Shield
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.material.icons.rounded.Brush
import com.example.data.community.CommunityBoardPost
import com.example.data.community.CommunityBoardRepository
import com.example.data.community.CommunityCategory
import com.example.data.community.CommunityChatMessage
import com.example.data.community.CommunityChatRoom
import com.example.data.community.CommunityReply
import com.example.data.community.CommunitySharedSong
import com.example.data.community.CommunitySuggestion
import com.example.data.community.CommunityTopic
import com.example.data.community.CommunityWriting
import com.example.data.music.UserCreatedMusicRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch

@Composable
fun CommunityBoardAndChatSection(
    isEs: Boolean,
    onRequestSignIn: () -> Unit,
    onOpenMusicCreator: () -> Unit = {},
    onOpenKidsArtStudio: () -> Unit = {},
    onSaveWritingToJournal: (title: String, content: String, scriptureRef: String?, isPrayer: Boolean) -> Unit = { _, _, _, _ -> },
    initialSubTab: Int = 6,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val currentUser = Firebase.auth.currentUser
    val repo = remember(context) { CommunityBoardRepository(context) }

    var subTab by remember(initialSubTab) { mutableIntStateOf(initialSubTab) } // 6 = Kids Art & Kindness Board (Web+Android Live), 0..5 existing tabs
    var statusNotice by remember { mutableStateOf<String?>(null) }
    var isErrorNotice by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Strict Auto-Moderation Safety Shield Header
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("community_safety_banner")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Comunidad de Fe • Tablón y Chat en Vivo (Moderación Automática)"
                        else "Faith Community Board & In-App Chat (Auto-Moderated)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) "Publica peticiones de oración, comparte estudio bíblico, conversa con otros fieles y envía mensajes directos. Nuestro filtro automático verifica cada texto ANTES de subirlo: cero contenido sexual, explícito, grosero o ajeno a la fe."
                    else "Post prayer requests, share Scripture & Earth-care reflections, join Fellowship Rooms, or chat 1-on-1 with fellow believers. Automated safety checks scan every message BEFORE upload—strictly blocking explicit, sexual, abusive, or non-faith content.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        if (currentUser == null) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("community_signin_gate_card")
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        Icons.Rounded.Forum,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(40.dp)
                    )
                    Text(
                        text = if (isEs) "Inicia Sesión con Google para Participar" else "Sign In with Google to Join the Community",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) "El inicio de sesión con Google mantiene el Tablón de Fe y el Chat seguros, respetuosos y protegidos para todas las familias."
                        else "Google Sign-In keeps the Faith Bulletin Board and 1-on-1 Chat safe, authentic, and family-friendly for everyone.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = onRequestSignIn,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("community_google_signin_button")
                    ) {
                        Icon(Icons.Rounded.Login, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (isEs) "Iniciar Sesión con Google" else "Sign In with Google")
                    }
                }
            }
            return
        }

        val myUid = currentUser.uid

        // Live Firestore Collections
        var kindnessPosts by remember(myUid) { mutableStateOf<List<CommunityBoardPost>>(emptyList()) }
        var topics by remember(myUid) { mutableStateOf<List<CommunityTopic>>(emptyList()) }
        var writings by remember(myUid) { mutableStateOf<List<CommunityWriting>>(emptyList()) }
        var sharedSongs by remember(myUid) { mutableStateOf<List<CommunitySharedSong>>(emptyList()) }
        var suggestions by remember(myUid) { mutableStateOf<List<CommunitySuggestion>>(emptyList()) }
        var publicRooms by remember(myUid) { mutableStateOf<List<CommunityChatRoom>>(emptyList()) }
        var directRooms by remember(myUid) { mutableStateOf<List<CommunityChatRoom>>(emptyList()) }
        var activeTopic by remember { mutableStateOf<CommunityTopic?>(null) }
        var activeChatRoom by remember { mutableStateOf<CommunityChatRoom?>(null) }
        val localSongs by UserCreatedMusicRepository.songs.collectAsStateWithLifecycle()

        LaunchedEffect(context) {
            UserCreatedMusicRepository.ensureLoaded(context)
        }

        LaunchedEffect(myUid) {
            launch {
                repo.observeCommunityPosts().collect { res ->
                    res.onSuccess { kindnessPosts = it }
                }
            }
            launch {
                repo.observeTopics().collect { res ->
                    res.onSuccess { topics = it }
                }
            }
            launch {
                repo.observeWritings().collect { res ->
                    res.onSuccess { writings = it }
                }
            }
            launch {
                repo.observeSharedSongs().collect { res ->
                    res.onSuccess { sharedSongs = it }
                }
            }
            launch {
                repo.observeSuggestions().collect { res ->
                    res.onSuccess { suggestions = it }
                }
            }
            launch {
                repo.observePublicFellowshipRooms().collect { res ->
                    res.onSuccess { publicRooms = it }
                }
            }
            launch {
                repo.observeMyDirectChatRooms(myUid).collect { res ->
                    res.onSuccess { directRooms = it }
                }
            }
        }

        statusNotice?.let { msg ->
            Surface(
                color = if (isErrorNotice) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("community_moderation_feedback")
            ) {
                Text(
                    text = msg,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isErrorNotice) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = subTab == 6,
                    onClick = {
                        subTab = 6
                        activeTopic = null
                        activeChatRoom = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.Brush, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "🎨 Arte Infantil y Bondad (${kindnessPosts.size})" else "🎨 Kids Art & Kindness (${kindnessPosts.size})") },
                    modifier = Modifier.testTag("community_subtab_kids_art_kindness")
                )
            }
            item {
                FilterChip(
                    selected = subTab == 0,
                    onClick = {
                        subTab = 0
                        activeChatRoom = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Tablón (${topics.size})" else "Bulletin Board (${topics.size})") },
                    modifier = Modifier.testTag("community_subtab_board")
                )
            }
            item {
                FilterChip(
                    selected = subTab == 5,
                    onClick = {
                        subTab = 5
                        activeTopic = null
                        activeChatRoom = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.AutoStories, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Oraciones y Testimonios (${writings.size})" else "Prayers & Testimonies (${writings.size})") },
                    modifier = Modifier.testTag("community_subtab_prayers_writings")
                )
            }
            item {
                FilterChip(
                    selected = subTab == 4,
                    onClick = {
                        subTab = 4
                        activeTopic = null
                        activeChatRoom = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Música Compartida (${sharedSongs.size})" else "Shared Music (${sharedSongs.size})") },
                    modifier = Modifier.testTag("community_subtab_shared_music")
                )
            }
            item {
                FilterChip(
                    selected = subTab == 3,
                    onClick = {
                        subTab = 3
                        activeTopic = null
                        activeChatRoom = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.Poll, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Sugerencias y Encuestas (${suggestions.size})" else "Feedback & Polls (${suggestions.size})") },
                    modifier = Modifier.testTag("community_subtab_feedback_polls")
                )
            }
            item {
                FilterChip(
                    selected = subTab == 1,
                    onClick = {
                        subTab = 1
                        activeTopic = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.Groups, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Salas de Fe (${publicRooms.size})" else "Fellowship Rooms (${publicRooms.size})") },
                    modifier = Modifier.testTag("community_subtab_rooms")
                )
            }
            item {
                FilterChip(
                    selected = subTab == 2,
                    onClick = {
                        subTab = 2
                        activeTopic = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Chat Directo (${directRooms.size})" else "Direct Chat (${directRooms.size})") },
                    modifier = Modifier.testTag("community_subtab_dm")
                )
            }
        }

        if (activeChatRoom != null) {
            CommunityLiveChatRoomView(
                room = activeChatRoom!!,
                myUid = myUid,
                repo = repo,
                isEs = isEs,
                onBack = { activeChatRoom = null },
                onNotice = { msg, err ->
                    statusNotice = msg
                    isErrorNotice = err
                }
            )
            return
        }

        if (subTab == 0 && activeTopic != null) {
            CommunityTopicDetailView(
                topic = activeTopic!!,
                myUid = myUid,
                repo = repo,
                isEs = isEs,
                onBack = { activeTopic = null },
                onStartDirectChat = { otherUid, otherName ->
                    scope.launch {
                        repo.openOrCreateDirectChat(otherUid, otherName)
                            .onSuccess { dmRoom ->
                                activeTopic = null
                                subTab = 2
                                activeChatRoom = dmRoom
                            }
                            .onFailure { e ->
                                statusNotice = e.message
                                isErrorNotice = true
                            }
                    }
                },
                onNotice = { msg, err ->
                    statusNotice = msg
                    isErrorNotice = err
                }
            )
            return
        }

        when (subTab) {
            6 -> {
                KindnessCommunityPostsTab(
                    posts = kindnessPosts,
                    myUid = myUid,
                    repo = repo,
                    isEs = isEs,
                    onOpenKidsArtStudio = onOpenKidsArtStudio,
                    onNotice = { msg, err ->
                        statusNotice = msg
                        isErrorNotice = err
                    }
                )
            }

            5 -> {
                CommunityPrayersAndWritingsView(
                    writings = writings,
                    myUid = myUid,
                    repo = repo,
                    isEs = isEs,
                    onStartDirectChat = { otherUid, otherName ->
                        scope.launch {
                            repo.openOrCreateDirectChat(otherUid, otherName)
                                .onSuccess { dm ->
                                    subTab = 2
                                    activeChatRoom = dm
                                }
                                .onFailure { e ->
                                    statusNotice = e.message
                                    isErrorNotice = true
                                }
                        }
                    },
                    onNotice = { msg, err ->
                        statusNotice = msg
                        isErrorNotice = err
                    },
                    onSaveToJournal = onSaveWritingToJournal
                )
            }

            4 -> {
                CommunitySharedMusicBoardView(
                    sharedSongs = sharedSongs,
                    myUid = myUid,
                    repo = repo,
                    isEs = isEs,
                    onOpenMusicCreator = onOpenMusicCreator,
                    onStartDirectChat = { otherUid, otherName ->
                        scope.launch {
                            repo.openOrCreateDirectChat(otherUid, otherName)
                                .onSuccess { dm ->
                                    subTab = 2
                                    activeChatRoom = dm
                                }
                                .onFailure { e ->
                                    statusNotice = e.message
                                    isErrorNotice = true
                                }
                        }
                    },
                    onNotice = { msg, err ->
                        statusNotice = msg
                        isErrorNotice = err
                    }
                )
            }

            3 -> {
                PermanentFeedbackAndPollsView(
                    suggestions = suggestions,
                    myUid = myUid,
                    repo = repo,
                    isEs = isEs,
                    showBackHeader = true,
                    onBack = { subTab = 0 },
                    onStartDirectChat = { otherUid, otherName ->
                        scope.launch {
                            repo.openOrCreateDirectChat(otherUid, otherName)
                                .onSuccess { dm ->
                                    subTab = 2
                                    activeChatRoom = dm
                                }
                                .onFailure { e ->
                                    statusNotice = e.message
                                    isErrorNotice = true
                                }
                        }
                    },
                    onNotice = { msg, err ->
                        statusNotice = msg
                        isErrorNotice = err
                    }
                )
            }

            0 -> {
                // PERMANENT PINNED TOPIC: Official App Feedback, Suggestions & Feature Petition Polls
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f)
                    ),
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { subTab = 3 }
                        .testTag("pinned_feedback_suggestions_topic_card")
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
                            Surface(
                                color = MaterialTheme.colorScheme.tertiary,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.PushPin,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onTertiary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = if (isEs) "TEMA PERMANENTE FIJADO" else "PERMANENT PINNED TOPIC",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onTertiary
                                    )
                                }
                            }
                            Text(
                                text = if (isEs) "${suggestions.size} peticiones" else "${suggestions.size} petitions",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                        Text(
                            text = if (isEs) "Comentarios, Sugerencias y Peticiones de Funciones (Con Encuestas en Vivo)"
                            else "App Feedback, Suggestions & Feature Petitions (With Live Community Polls)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = if (isEs) "¿Quieres proponer una nueva función, oración, canción, santo o juego para Luz Sagrada? Publica tu petición aquí y deja que toda la comunidad vote en su encuesta."
                            else "Have an idea or petition for a new addition to Sacred Light? Post your suggestion inside this permanent topic—every suggestion gets its own live community poll!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        FilledTonalButton(
                            onClick = { subTab = 3 },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("open_permanent_feedback_polls_button")
                        ) {
                            Icon(Icons.Rounded.Poll, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                if (isEs) "Abrir Peticiones y Votar en Encuestas"
                                else "Open Feature Petitions & Vote in Polls"
                            )
                        }
                    }
                }

                // New Faith Topic Composer
                var topicTitle by remember { mutableStateOf("") }
                var topicBody by remember { mutableStateOf("") }
                var selectedCategory by remember { mutableStateOf(CommunityCategory.PRAYER_REQUEST) }

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (isEs) "Publicar Nuevo Tema de Fe" else "Post a New Faith Topic",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(CommunityCategory.entries) { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) }
                                )
                            }
                        }
                        OutlinedTextField(
                            value = topicTitle,
                            onValueChange = { topicTitle = it },
                            label = { Text(if (isEs) "Título (ej. Oración por la paz familiar)" else "Topic Title (e.g., Prayer request for peace & healing)") },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("community_topic_title_input")
                        )
                        OutlinedTextField(
                            value = topicBody,
                            onValueChange = { topicBody = it },
                            label = { Text(if (isEs) "Tu mensaje de fe, oración o reflexión..." else "Share your faith message, prayer request, or Scripture reflection...") },
                            minLines = 2,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("community_topic_body_input")
                        )
                        Button(
                            onClick = {
                                scope.launch {
                                    repo.createTopic(topicTitle, topicBody, selectedCategory, isEs)
                                        .onSuccess {
                                            topicTitle = ""
                                            topicBody = ""
                                            statusNotice = if (isEs) "✓ Verificado por Moderación Automática y publicado en la comunidad." else "✓ Passed Auto-Moderation and published to the Faith Board!"
                                            isErrorNotice = false
                                        }
                                        .onFailure { e ->
                                            statusNotice = e.message ?: "Blocked by moderation."
                                            isErrorNotice = true
                                        }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("community_post_topic_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Verificar y Publicar Tema" else "Auto-Check & Post Topic")
                        }
                    }
                }

                if (sharedSongs.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (isEs) "♪ Canciones Compartidas Recientes (Escucha y Descarga)"
                            else "♪ Latest Shared Music Posts (Preview & Download)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        FilledTonalButton(onClick = { subTab = 4 }) {
                            Text(if (isEs) "Ver Todas (${sharedSongs.size})" else "All (${sharedSongs.size})")
                        }
                    }
                    sharedSongs.take(2).forEach { song ->
                        CommunitySharedMusicPostCard(
                            song = song,
                            myUid = myUid,
                            isAlreadyDownloaded = localSongs.any { it.sharedPostId == song.id },
                            isEs = isEs,
                            onDownloadToApp = {
                                UserCreatedMusicRepository.downloadSharedSongToApp(
                                    context = context,
                                    postId = song.id,
                                    title = song.title,
                                    authorName = song.authorName,
                                    lyrics = song.lyrics,
                                    instrument = song.instrument,
                                    secondaryInstruments = song.secondaryInstruments,
                                    bpm = song.bpm,
                                    keySignature = song.keySignature,
                                    chordsLine = song.chordsLine,
                                    tablature = song.tablature,
                                    melodyNotes = song.melodyNotes
                                )
                                statusNotice = if (isEs) {
                                    "✓ «${song.title}» descargada a tu app sin conexión."
                                } else {
                                    "✓ Downloaded \"${song.title}\" into your app for offline play!"
                                }
                                isErrorNotice = false
                            },
                            onStartDirectChat = {
                                scope.launch {
                                    repo.openOrCreateDirectChat(song.authorId, song.authorName)
                                        .onSuccess { dm ->
                                            subTab = 2
                                            activeChatRoom = dm
                                        }
                                }
                            },
                            onDelete = {
                                scope.launch { repo.deleteSharedSong(song.id) }
                            }
                        )
                    }
                }

                if (topics.isEmpty()) {
                    Text(
                        text = if (isEs) "Sé el primero en compartir una petición de oración o reflexión bíblica hoy."
                        else "Be the first to share a prayer request, Scripture reflection, or Earth-care blessing today!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                topics.forEach { topic ->
                    val cat = CommunityCategory.entries.firstOrNull { it.name == topic.category }
                        ?: CommunityCategory.PRAYER_REQUEST
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activeTopic = topic }
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = if (isEs) cat.labelEs else cat.labelEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                if (topic.authorId == myUid) {
                                    IconButton(
                                        onClick = {
                                            scope.launch {
                                                repo.deleteTopic(topic.id)
                                            }
                                        }
                                    ) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Delete topic")
                                    }
                                }
                            }
                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = topic.body,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${if (isEs) "Por" else "By"} ${topic.authorName}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    if (topic.authorId != myUid) {
                                        OutlinedButton(
                                            onClick = {
                                                scope.launch {
                                                    repo.openOrCreateDirectChat(topic.authorId, topic.authorName)
                                                        .onSuccess { dm ->
                                                            subTab = 2
                                                            activeChatRoom = dm
                                                        }
                                                }
                                            }
                                        ) {
                                            Text(if (isEs) "Mensaje" else "Chat 1-on-1")
                                        }
                                    }
                                    FilledTonalButton(onClick = { activeTopic = topic }) {
                                        Text(if (isEs) "Respuestas" else "Replies")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            1 -> {
                var newRoomName by remember { mutableStateOf("") }
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (isEs) "Crear Sala Pública de Comunión y Oración" else "Start a Public Faith Fellowship Room",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        OutlinedTextField(
                            value = newRoomName,
                            onValueChange = { newRoomName = it },
                            label = { Text(if (isEs) "Nombre de la sala (ej. Rosario en Vivo, Estudio de Salmos)" else "Room name (e.g., Evening Rosary Circle, Earth Care Friends)") },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = {
                                scope.launch {
                                    repo.createPublicFellowshipRoom(newRoomName, isEs)
                                        .onSuccess {
                                            newRoomName = ""
                                            statusNotice = if (isEs) "✓ Sala de fe creada." else "✓ Faith Fellowship Room created!"
                                            isErrorNotice = false
                                        }
                                        .onFailure { e ->
                                            statusNotice = e.message
                                            isErrorNotice = true
                                        }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (isEs) "Crear Sala Moderada" else "Create Moderated Room")
                        }
                    }
                }

                publicRooms.forEach { room ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activeChatRoom = room }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(room.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    text = if (isEs) "Sala Pública Moderada • Toca para chatear" else "Moderated Public Fellowship Room • Tap to join chat",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            FilledTonalButton(onClick = { activeChatRoom = room }) {
                                Text(if (isEs) "Entrar" else "Enter")
                            }
                        }
                    }
                }
            }

            else -> {
                Text(
                    text = if (isEs) "Tus Chats Directos Privados (Toca «Mensaje» en cualquier publicación del Tablón para iniciar un chat 1-a-1 moderado)"
                    else "Your Private 1-on-1 Faith Chats (Tap 'Chat 1-on-1' on any Bulletin Board post to message a community member directly)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                directRooms.forEach { room ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activeChatRoom = room }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(room.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    text = if (isEs) "Chat Directo 1-a-1 Seguro y Moderado" else "Private 1-on-1 Auto-Moderated Chat",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            FilledTonalButton(onClick = { activeChatRoom = room }) {
                                Text(if (isEs) "Abrir" else "Open")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CommunityTopicDetailView(
    topic: CommunityTopic,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onBack: () -> Unit,
    onStartDirectChat: (otherUid: String, otherName: String) -> Unit,
    onNotice: (String, Boolean) -> Unit
) {
    val scope = rememberCoroutineScope()
    var replies by remember(topic.id) { mutableStateOf<List<CommunityReply>>(emptyList()) }
    var replyDraft by remember { mutableStateOf("") }

    LaunchedEffect(topic.id) {
        repo.observeReplies(topic.id).collect { res ->
            res.onSuccess { replies = it }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to board")
            }
            Text(topic.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            if (topic.authorId != myUid) {
                OutlinedButton(onClick = { onStartDirectChat(topic.authorId, topic.authorName) }) {
                    Text(if (isEs) "Chat 1-a-1" else "Chat 1-on-1")
                }
            }
        }
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(topic.authorName, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(topic.body, style = MaterialTheme.typography.bodyMedium)
            }
        }

        replies.forEach { rep ->
            Surface(
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(rep.authorName, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                        if (rep.authorId != myUid) {
                            OutlinedButton(onClick = { onStartDirectChat(rep.authorId, rep.authorName) }) {
                                Text(if (isEs) "Mensaje" else "DM")
                            }
                        }
                    }
                    Text(rep.body, style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = replyDraft,
                onValueChange = { replyDraft = it },
                placeholder = { Text(if (isEs) "Escribe una respuesta de fe y ánimo..." else "Write an encouraging faith reply...") },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f)
            )
            FilledTonalButton(
                onClick = {
                    scope.launch {
                        repo.postReply(topic.id, replyDraft, isEs)
                            .onSuccess {
                                replyDraft = ""
                                onNotice(if (isEs) "✓ Respuesta publicada." else "✓ Reply posted!", false)
                            }
                            .onFailure { e ->
                                onNotice(e.message ?: "Blocked by moderation.", true)
                            }
                    }
                }
            ) {
                Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send reply", modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun CommunityLiveChatRoomView(
    room: CommunityChatRoom,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onBack: () -> Unit,
    onNotice: (String, Boolean) -> Unit
) {
    val scope = rememberCoroutineScope()
    var messages by remember(room.id) { mutableStateOf<List<CommunityChatMessage>>(emptyList()) }
    var draft by remember { mutableStateOf("") }

    LaunchedEffect(room.id) {
        repo.observeChatMessages(room, myUid).collect { res ->
            res.onSuccess { messages = it }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to rooms")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(room.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    text = if (room.roomType == "DIRECT_MESSAGE") {
                        if (isEs) "Chat Directo Privado • Moderación Automática Activa" else "Private 1-on-1 Chat • Auto-Moderation Active"
                    } else {
                        if (isEs) "Sala Pública de Fe • Moderación Automática Activa" else "Public Faith Fellowship • Auto-Moderation Active"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        if (messages.isEmpty()) {
            Text(
                text = if (isEs) "Aún no hay mensajes. ¡Saluda con paz y alegría!" else "No messages yet. Say hello with peace and kindness!",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        messages.forEach { msg ->
            val isMine = msg.senderId == myUid
            Surface(
                color = if (isMine) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = msg.senderName,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = msg.body,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = draft,
                onValueChange = { draft = it },
                placeholder = { Text(if (isEs) "Mensaje respetuoso de fe..." else "Send a respectful faith message...") },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("community_chat_input")
            )
            Button(
                onClick = {
                    scope.launch {
                        repo.sendChatMessage(room, draft, isEs)
                            .onSuccess {
                                draft = ""
                                onNotice(if (isEs) "✓ Mensaje verificado y enviado." else "✓ Message verified and sent!", false)
                            }
                            .onFailure { e ->
                                onNotice(e.message ?: "Blocked by moderation.", true)
                            }
                    }
                },
                modifier = Modifier.testTag("community_chat_send_button")
            ) {
                Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send", modifier = Modifier.size(18.dp))
            }
        }
    }
}

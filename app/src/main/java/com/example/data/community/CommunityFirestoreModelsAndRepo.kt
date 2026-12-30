package com.example.data.community

import android.content.Context
import android.util.Log
import androidx.annotation.Keep
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.util.UUID

enum class CommunityCategory(
    val labelEn: String,
    val labelEs: String
) {
    PRAYER_REQUEST("Prayer Requests", "Peticiones de Oración"),
    SCRIPTURE_STUDY("Bible & Scripture", "Estudio Bíblico"),
    SAINTS_APPARITIONS("Saints & Apparitions", "Santos y Apariciones"),
    EARTH_CARE("Earth & Creation Care", "Cuidado de la Tierra"),
    FAMILY_HOMESCHOOL("Family & Homeschool", "Familia y Educación"),
    SACRED_MUSIC_ART("Sacred Music & Art", "Música y Arte Sagrado")
}

@Keep
@IgnoreExtraProperties
data class CommunityTopic(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val title: String = "",
    val body: String = "",
    val category: String = CommunityCategory.PRAYER_REQUEST.name,
    val moderationPassed: Boolean = true,
    val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CommunityReply(
    @DocumentId val id: String = "",
    val topicId: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val body: String = "",
    val moderationPassed: Boolean = true,
    val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CommunityChatRoom(
    @DocumentId val id: String = "",
    val title: String = "",
    val roomType: String = "FELLOWSHIP_PUBLIC",
    val memberUids: List<String> = emptyList(),
    val memberNames: List<String> = emptyList(),
    val createdBy: String = "",
    val moderationPassed: Boolean = true,
    val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CommunityChatMessage(
    @DocumentId val id: String = "",
    val roomId: String = "",
    val roomType: String = "FELLOWSHIP_PUBLIC",
    val memberUids: List<String> = emptyList(),
    val senderId: String = "",
    val senderName: String = "",
    val body: String = "",
    val moderationPassed: Boolean = true,
    val createdAt: Timestamp? = null
)

class CommunityBoardRepository(context: Context) {

    private val db: FirebaseFirestore = FirebaseFirestore.getInstance(
        context.applicationContext.getString(R.string.firestore_database_id)
    )

    private fun requireUid(): String {
        return Firebase.auth.currentUser?.uid
            ?: throw IllegalStateException("Please sign in with Google to join the Community Board & Chat.")
    }

    private fun currentDisplayName(): String {
        val user = Firebase.auth.currentUser
        val raw = user?.displayName?.trim().orEmpty()
        return when {
            raw.isNotBlank() -> raw.take(50)
            !user?.email.isNullOrBlank() -> user!!.email!!.substringBefore("@").take(40)
            else -> "Faith Friend"
        }
    }

    fun observeTopics(): Flow<Result<List<CommunityTopic>>> = callbackFlow {
        val reg = db.collection("communityTopics")
            .whereEqualTo("moderationPassed", true)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(60)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeTopics error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityTopic::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    fun observeReplies(topicId: String): Flow<Result<List<CommunityReply>>> = callbackFlow {
        val reg = db.collection("communityTopics")
            .document(topicId)
            .collection("replies")
            .whereEqualTo("moderationPassed", true)
            .orderBy("createdAt", Query.Direction.ASCENDING)
            .limit(100)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeReplies error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityReply::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    fun observePublicFellowshipRooms(): Flow<Result<List<CommunityChatRoom>>> = callbackFlow {
        val reg = db.collection("communityChats")
            .whereEqualTo("moderationPassed", true)
            .whereEqualTo("roomType", "FELLOWSHIP_PUBLIC")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(30)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observePublicRooms error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityChatRoom::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    fun observeMyDirectChatRooms(myUid: String): Flow<Result<List<CommunityChatRoom>>> = callbackFlow {
        val reg = db.collection("communityChats")
            .whereEqualTo("moderationPassed", true)
            .whereEqualTo("roomType", "DIRECT_MESSAGE")
            .whereArrayContains("memberUids", myUid)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(40)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeDirectRooms error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityChatRoom::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    fun observeChatMessages(room: CommunityChatRoom, myUid: String): Flow<Result<List<CommunityChatMessage>>> = callbackFlow {
        var query: Query = db.collection("communityChats")
            .document(room.id)
            .collection("messages")
            .whereEqualTo("moderationPassed", true)
            .whereEqualTo("roomType", room.roomType)
        if (room.roomType == "DIRECT_MESSAGE") {
            query = query.whereArrayContains("memberUids", myUid)
        }
        val reg = query
            .orderBy("createdAt", Query.Direction.ASCENDING)
            .limit(120)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeChatMessages error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityChatMessage::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    suspend fun createTopic(
        title: String,
        body: String,
        category: CommunityCategory,
        isEs: Boolean
    ): Result<String> {
        val check = CommunityContentModerator.moderateTopic(title, body)
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val docId = "topic_${UUID.randomUUID().toString().replace("-", "").take(16)}"
            val data = hashMapOf<String, Any>(
                "authorId" to uid,
                "authorName" to currentDisplayName(),
                "title" to title.trim(),
                "body" to body.trim(),
                "category" to category.name,
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            db.collection("communityTopics").document(docId).set(data).await()
            docId
        }
    }

    suspend fun deleteTopic(topicId: String): Result<Unit> = runCatching {
        requireUid()
        db.collection("communityTopics").document(topicId).delete().await()
    }

    suspend fun postReply(topicId: String, body: String, isEs: Boolean): Result<String> {
        val check = CommunityContentModerator.moderateMessageOrReply(body)
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val replyId = "rep_${UUID.randomUUID().toString().replace("-", "").take(16)}"
            val data = hashMapOf<String, Any>(
                "topicId" to topicId,
                "authorId" to uid,
                "authorName" to currentDisplayName(),
                "body" to body.trim(),
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            db.collection("communityTopics").document(topicId).collection("replies").document(replyId).set(data).await()
            replyId
        }
    }

    suspend fun createPublicFellowshipRoom(title: String, isEs: Boolean): Result<String> {
        val check = CommunityContentModerator.moderateTopic(title, "$title faith prayer fellowship")
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val roomId = "pub_${UUID.randomUUID().toString().replace("-", "").take(16)}"
            val data = hashMapOf<String, Any>(
                "title" to title.trim().take(80),
                "roomType" to "FELLOWSHIP_PUBLIC",
                "memberUids" to emptyList<String>(),
                "memberNames" to listOf(currentDisplayName()),
                "createdBy" to uid,
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            db.collection("communityChats").document(roomId).set(data).await()
            roomId
        }
    }

    suspend fun openOrCreateDirectChat(otherUid: String, otherName: String): Result<CommunityChatRoom> = runCatching {
        val myUid = requireUid()
        require(otherUid.isNotBlank() && otherUid != myUid) { "Select another community member to start a direct chat." }
        val sortedUids = listOf(myUid, otherUid).sorted()
        val roomId = "dm_${sortedUids[0].take(14)}_${sortedUids[1].take(14)}".replace(Regex("[^a-zA-Z0-9_\\-]"), "")
        val docRef = db.collection("communityChats").document(roomId)
        val snap = runCatching { docRef.get().await() }.getOrNull()
        if (snap != null && snap.exists()) {
            snap.toObject(CommunityChatRoom::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                ?: CommunityChatRoom(
                    id = roomId,
                    title = "${currentDisplayName()} & ${otherName.take(30)}",
                    roomType = "DIRECT_MESSAGE",
                    memberUids = sortedUids,
                    memberNames = listOf(currentDisplayName(), otherName.take(30)),
                    createdBy = myUid,
                    moderationPassed = true
                )
        } else {
            val cleanTitle = "${currentDisplayName().take(28)} & ${otherName.take(28)}"
            val data = hashMapOf<String, Any>(
                "title" to cleanTitle,
                "roomType" to "DIRECT_MESSAGE",
                "memberUids" to sortedUids,
                "memberNames" to listOf(currentDisplayName().take(30), otherName.take(30)),
                "createdBy" to myUid,
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(data).await()
            CommunityChatRoom(
                id = roomId,
                title = cleanTitle,
                roomType = "DIRECT_MESSAGE",
                memberUids = sortedUids,
                memberNames = listOf(currentDisplayName().take(30), otherName.take(30)),
                createdBy = myUid,
                moderationPassed = true
            )
        }
    }

    suspend fun sendChatMessage(room: CommunityChatRoom, body: String, isEs: Boolean): Result<String> {
        val check = CommunityContentModerator.moderateMessageOrReply(body)
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val msgId = "cmsg_${UUID.randomUUID().toString().replace("-", "").take(16)}"
            val data = hashMapOf<String, Any>(
                "roomId" to room.id,
                "roomType" to room.roomType,
                "memberUids" to if (room.roomType == "DIRECT_MESSAGE") room.memberUids else emptyList(),
                "senderId" to uid,
                "senderName" to currentDisplayName(),
                "body" to body.trim(),
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            db.collection("communityChats").document(room.id).collection("messages").document(msgId).set(data).await()
            msgId
        }
    }

    // --- PERMANENT FEEDBACK, SUGGESTIONS & FEATURE PETITION POLLS ---

    fun observeSuggestions(): Flow<Result<List<CommunitySuggestion>>> = callbackFlow {
        val reg = db.collection("communitySuggestions")
            .whereEqualTo("moderationPassed", true)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(80)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeSuggestions error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunitySuggestion::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    fun observeSuggestionVotes(suggestionId: String): Flow<Result<List<SuggestionPollVote>>> = callbackFlow {
        val reg = db.collection("communitySuggestions")
            .document(suggestionId)
            .collection("votes")
            .limit(500)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeSuggestionVotes error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(SuggestionPollVote::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    suspend fun createSuggestion(
        title: String,
        body: String,
        category: SuggestionCategory,
        isEs: Boolean
    ): Result<String> {
        val check = CommunityContentModerator.moderateSuggestion(title, body)
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val sugId = "sug_${UUID.randomUUID().toString().replace("-", "").take(16)}"
            val data = hashMapOf<String, Any>(
                "authorId" to uid,
                "authorName" to currentDisplayName(),
                "title" to title.trim(),
                "body" to body.trim(),
                "category" to category.name,
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            db.collection("communitySuggestions").document(sugId).set(data).await()
            sugId
        }
    }

    suspend fun castSuggestionVote(suggestionId: String, choice: PollVoteChoice): Result<Unit> = runCatching {
        val uid = requireUid()
        val data = hashMapOf<String, Any>(
            "suggestionId" to suggestionId,
            "voterId" to uid,
            "choice" to choice.name,
            "updatedAt" to FieldValue.serverTimestamp()
        )
        db.collection("communitySuggestions")
            .document(suggestionId)
            .collection("votes")
            .document(uid)
            .set(data)
            .await()
    }

    suspend fun deleteSuggestion(suggestionId: String): Result<Unit> = runCatching {
        requireUid()
        db.collection("communitySuggestions").document(suggestionId).delete().await()
    }

    // --- COMMUNITY SHARED USER-CREATED MUSIC (PREVIEW ON POST + DOWNLOAD TO APP) ---

    fun observeSharedSongs(): Flow<Result<List<CommunitySharedSong>>> = callbackFlow {
        val reg = db.collection("communitySharedSongs")
            .whereEqualTo("moderationPassed", true)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(80)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeSharedSongs error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunitySharedSong::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    suspend fun shareMusicPost(
        title: String,
        description: String,
        lyrics: String,
        instrument: String,
        secondaryInstruments: List<String>,
        bpm: Int,
        keySignature: String,
        chordsLine: String,
        tablature: String,
        melodyNotes: String,
        isEs: Boolean
    ): Result<String> {
        val safeTab = tablature.trim().ifBlank { "Chords: ${chordsLine.trim().ifBlank { "C - G - Am - F" }}" }
        val safeNotes = melodyNotes.trim().ifBlank { "C4 E4 G4 A4 G4 E4 D4 C4" }
        val check = CommunityContentModerator.moderateSharedSong(
            title = title,
            description = description,
            lyrics = lyrics,
            chordsLine = chordsLine,
            tablature = safeTab,
            melodyNotes = safeNotes
        )
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val songId = "song_${UUID.randomUUID().toString().replace("-", "").take(16)}"
            val validInstrument = com.example.media.MidiInstrument.entries
                .firstOrNull { it.name == instrument }?.name ?: com.example.media.MidiInstrument.ACOUSTIC_GUITAR.name
            val cleanSecondary = secondaryInstruments
                .filter { code -> com.example.media.MidiInstrument.entries.any { it.name == code } && code != validInstrument }
                .distinct()
                .take(4)
            val data = hashMapOf<String, Any>(
                "authorId" to uid,
                "authorName" to currentDisplayName(),
                "title" to title.trim().take(120),
                "description" to description.trim().take(600),
                "lyrics" to lyrics.trim().take(2400),
                "instrument" to validInstrument,
                "secondaryInstruments" to cleanSecondary,
                "bpm" to bpm.coerceIn(50, 180),
                "keySignature" to keySignature.trim().ifBlank { "C Major" }.take(24),
                "chordsLine" to chordsLine.trim().take(240),
                "tablature" to safeTab.take(2400),
                "melodyNotes" to safeNotes.take(1200),
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            db.collection("communitySharedSongs").document(songId).set(data).await()
            songId
        }
    }

    suspend fun deleteSharedSong(songId: String): Result<Unit> = runCatching {
        requireUid()
        db.collection("communitySharedSongs").document(songId).delete().await()
    }

    // --- COMMUNITY PRAYERS, WRITINGS, TESTIMONIES & FAITH EXPERIENCES ---

    fun observeWritings(): Flow<Result<List<CommunityWriting>>> = callbackFlow {
        val reg = db.collection("communityWritings")
            .whereEqualTo("moderationPassed", true)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(80)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeWritings error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityWriting::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    fun observeWritingAmens(writingId: String): Flow<Result<List<CommunityWritingAmen>>> = callbackFlow {
        val reg = db.collection("communityWritings")
            .document(writingId)
            .collection("amens")
            .limit(500)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeWritingAmens error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityWritingAmen::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    suspend fun postWriting(
        writingType: CommunityWritingType,
        title: String,
        body: String,
        scriptureRef: String,
        isEs: Boolean
    ): Result<String> {
        val check = CommunityContentModerator.moderatePrayerOrWriting(title, body, scriptureRef)
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val writingId = "wrt_${UUID.randomUUID().toString().replace("-", "").take(16)}"
            val data = hashMapOf<String, Any>(
                "authorId" to uid,
                "authorName" to currentDisplayName(),
                "writingType" to writingType.name,
                "title" to title.trim().take(120),
                "body" to body.trim().take(3000),
                "scriptureRef" to scriptureRef.trim().take(100),
                "moderationPassed" to true,
                "createdAt" to FieldValue.serverTimestamp()
            )
            db.collection("communityWritings").document(writingId).set(data).await()
            writingId
        }
    }

    suspend fun deleteWriting(writingId: String): Result<Unit> = runCatching {
        requireUid()
        db.collection("communityWritings").document(writingId).delete().await()
    }

    suspend fun toggleWritingAmen(writingId: String, currentlyPrayed: Boolean): Result<Unit> = runCatching {
        val uid = requireUid()
        val amenRef = db.collection("communityWritings")
            .document(writingId)
            .collection("amens")
            .document(uid)
        if (currentlyPrayed) {
            amenRef.delete().await()
        } else {
            val data = hashMapOf<String, Any>(
                "writingId" to writingId,
                "voterId" to uid,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            amenRef.set(data).await()
        }
    }

    // --- V34.1 REAL-TIME WEB+ANDROID PARITY: /communityPosts, /amens, /encouragements, /communityReports ---

    fun observeCommunityPosts(): Flow<Result<List<CommunityBoardPost>>> = callbackFlow {
        val reg = db.collection("communityPosts")
            .whereEqualTo("visibility", "public")
            .whereEqualTo("moderationStatus", "approved")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(80)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observeCommunityPosts error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    CommunityBoardPost.fromDocument(doc)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    fun observePostEncouragements(postId: String): Flow<Result<List<CommunityPostEncouragement>>> = callbackFlow {
        val reg = db.collection("communityPosts")
            .document(postId)
            .collection("encouragements")
            .whereEqualTo("moderationStatus", "approved")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(60)
            .addSnapshotListener { snap, err ->
                if (err != null) {
                    Log.e("CommunityRepo", "observePostEncouragements error: ${err.message}", err)
                    trySend(Result.failure(err))
                    return@addSnapshotListener
                }
                val list = snap?.documents?.mapNotNull { doc ->
                    CommunityPostEncouragement.fromDocument(doc)
                } ?: emptyList()
                trySend(Result.success(list))
            }
        awaitClose { reg.remove() }
    }

    suspend fun publishCommunityPost(
        type: String,
        title: String,
        content: String,
        artistNickname: String = "",
        artworkDataUrl: String? = null,
        artworkSummary: String? = null,
        scriptureRef: String? = null,
        ageGroup: String = "family",
        isEs: Boolean = false
    ): Result<String> {
        val displayAuthor = CommunityContentModerator.sanitizePublicDisplayName(
            artistNickname.ifBlank { currentDisplayName() },
            isEs = isEs
        ).take(80)
        val check = if (type == "kids-art") {
            CommunityContentModerator.moderateKidsArtworkPost(title, content, displayAuthor)
        } else {
            CommunityContentModerator.moderateKindnessPost(type, title, content, displayAuthor)
        }
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        if (artworkDataUrl != null && artworkDataUrl.length > 180_000) {
            return Result.failure(IllegalArgumentException(if (isEs) "La imagen es demasiado grande." else "Artwork image exceeds size limit."))
        }
        return runCatching {
            val uid = requireUid()
            val postId = "post_${UUID.randomUUID().toString().replace("-", "").take(18)}"
            val safeAgeGroup = if (ageGroup == "kids") "kids" else "family"
            val data = hashMapOf<String, Any>(
                "id" to postId,
                "authorId" to uid,
                "authorName" to displayAuthor,
                "type" to type,
                "title" to title.trim().take(160),
                "content" to content.trim().ifBlank { title.trim() }.take(6000),
                "moderationStatus" to "approved",
                "ageGroup" to safeAgeGroup,
                "amenCount" to 0,
                "encouragementCount" to 0,
                "visibility" to "public",
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            scriptureRef?.trim()?.takeIf { it.isNotBlank() }?.let {
                data["scriptureRef"] = it.take(120)
            }
            artworkDataUrl?.takeIf { it.isNotBlank() }?.let {
                data["artworkDataUrl"] = it
            }
            artworkSummary?.trim()?.takeIf { it.isNotBlank() }?.let {
                data["artworkSummary"] = it.take(160)
            }
            db.collection("communityPosts").document(postId).set(data).await()
            postId
        }
    }

    suspend fun prayAmenOnPost(postId: String): Result<Unit> = runCatching {
        val uid = requireUid()
        val postRef = db.collection("communityPosts").document(postId)
        val amenRef = postRef.collection("amens").document(uid)
        val existingAmen = runCatching { amenRef.get().await() }.getOrNull()
        if (existingAmen != null && existingAmen.exists()) {
            return@runCatching
        }
        val batch = db.batch()
        batch.set(
            amenRef,
            hashMapOf<String, Any>(
                "userId" to uid,
                "postId" to postId,
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
        batch.update(
            postRef,
            mapOf(
                "amenCount" to FieldValue.increment(1),
                "updatedAt" to FieldValue.serverTimestamp()
            )
        )
        batch.commit().await()
    }

    suspend fun sendPostEncouragement(
        postId: String,
        cheerId: String,
        message: String,
        isEs: Boolean
    ): Result<Unit> {
        val check = CommunityContentModerator.moderateEncouragement(cheerId, message)
        if (!check.allowed) {
            return Result.failure(IllegalArgumentException(if (isEs) check.reasonEs else check.reasonEn))
        }
        return runCatching {
            val uid = requireUid()
            val postRef = db.collection("communityPosts").document(postId)
            val encRef = postRef.collection("encouragements").document(uid)
            val existed = runCatching { encRef.get().await().exists() }.getOrDefault(false)
            val authorName = CommunityContentModerator.sanitizePublicDisplayName(currentDisplayName(), isEs).take(48)
            val payload = hashMapOf<String, Any>(
                "userId" to uid,
                "postId" to postId,
                "authorName" to authorName,
                "cheerId" to cheerId,
                "message" to message.trim().take(180),
                "moderationStatus" to "approved",
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existed) {
                encRef.set(payload).await()
            } else {
                val batch = db.batch()
                batch.set(encRef, payload)
                batch.update(
                    postRef,
                    mapOf(
                        "encouragementCount" to FieldValue.increment(1),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                batch.commit().await()
            }
        }
    }

    suspend fun deletePostEncouragement(postId: String, targetUserId: String): Result<Unit> = runCatching {
        requireUid()
        db.collection("communityPosts")
            .document(postId)
            .collection("encouragements")
            .document(targetUserId)
            .delete()
            .await()
    }

    suspend fun deleteCommunityPost(postId: String): Result<Unit> = runCatching {
        requireUid()
        db.collection("communityPosts").document(postId).delete().await()
    }

    suspend fun reportCommunityPost(postId: String, reason: String): Result<String> = runCatching {
        val uid = requireUid()
        val reportId = "rep_${UUID.randomUUID().toString().replace("-", "").take(18)}"
        val data = hashMapOf<String, Any>(
            "id" to reportId,
            "reporterId" to uid,
            "postId" to postId,
            "targetType" to "post",
            "reason" to reason.trim().ifBlank { "Flagged for Kindness Review" }.take(240),
            "status" to "pending",
            "createdAt" to FieldValue.serverTimestamp()
        )
        db.collection("communityReports").document(reportId).set(data).await()
        reportId
    }
}

/**
 * Manually parsed from DocumentSnapshot (NO @DocumentId) so Web v34.1 documents containing
 * an explicit "id" field never collide with CustomClassMapper!
 */
data class CommunityBoardPost(
    val id: String,
    val authorId: String,
    val authorName: String,
    val type: String, // "prayer" | "testimony" | "music" | "kids-art"
    val title: String,
    val content: String,
    val moderationStatus: String,
    val ageGroup: String,
    val amenCount: Int,
    val encouragementCount: Int,
    val visibility: String,
    val scriptureRef: String = "",
    val artworkDataUrl: String? = null,
    val artworkSummary: String = "",
    val createdAt: Timestamp? = null
) {
    companion object {
        fun fromDocument(doc: DocumentSnapshot): CommunityBoardPost? {
            if (!doc.exists()) return null
            val title = doc.getString("title").orEmpty()
            val content = doc.getString("content").orEmpty()
            if (title.isBlank() && content.isBlank()) return null
            return CommunityBoardPost(
                id = doc.id,
                authorId = doc.getString("authorId").orEmpty(),
                authorName = CommunityContentModerator.sanitizePublicDisplayName(doc.getString("authorName")),
                type = doc.getString("type") ?: "prayer",
                title = title,
                content = content,
                moderationStatus = doc.getString("moderationStatus") ?: "approved",
                ageGroup = doc.getString("ageGroup") ?: "family",
                amenCount = (doc.getLong("amenCount") ?: 0L).toInt().coerceAtLeast(0),
                encouragementCount = (doc.getLong("encouragementCount") ?: 0L).toInt().coerceAtLeast(0),
                visibility = doc.getString("visibility") ?: "public",
                scriptureRef = doc.getString("scriptureRef").orEmpty(),
                artworkDataUrl = doc.getString("artworkDataUrl"),
                artworkSummary = doc.getString("artworkSummary").orEmpty(),
                createdAt = doc.getTimestamp("createdAt", DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            )
        }
    }
}

data class CommunityPostEncouragement(
    val userId: String,
    val postId: String,
    val authorName: String,
    val cheerId: String,
    val message: String,
    val createdAt: Timestamp? = null
) {
    companion object {
        fun fromDocument(doc: DocumentSnapshot): CommunityPostEncouragement? {
            if (!doc.exists()) return null
            return CommunityPostEncouragement(
                userId = doc.getString("userId") ?: doc.id,
                postId = doc.getString("postId").orEmpty(),
                authorName = CommunityContentModerator.sanitizePublicDisplayName(doc.getString("authorName")),
                cheerId = doc.getString("cheerId") ?: "bless",
                message = doc.getString("message").orEmpty(),
                createdAt = doc.getTimestamp("createdAt", DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            )
        }
    }
}

enum class SuggestionCategory(
    val labelEn: String,
    val labelEs: String
) {
    NEW_FEATURE("New Feature", "Nueva Función"),
    PRAYERS_DEVOTIONS("Prayers & Devotions", "Oraciones y Devociones"),
    BIBLE_STUDY("Bible & Saints", "Biblia y Santos"),
    KIDS_GAMES("Kids & Games", "Niños y Juegos"),
    MUSIC_ART("Music & Sacred Art", "Música y Arte Sagrado"),
    EARTH_CARE("Earth & Science", "Tierra y Ciencia"),
    IMPROVEMENT("App Improvement", "Mejora de la App")
}

enum class PollVoteChoice(
    val labelEn: String,
    val labelEs: String
) {
    YES("Support / Add This", "Apoyo / Agregar"),
    MAYBE("Needs Discussion", "Necesita Diálogo"),
    NO("Not Needed", "No Es Necesario")
}

@Keep
@IgnoreExtraProperties
data class CommunitySuggestion(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val title: String = "",
    val body: String = "",
    val category: String = SuggestionCategory.NEW_FEATURE.name,
    val moderationPassed: Boolean = true,
    val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SuggestionPollVote(
    @DocumentId val id: String = "",
    val suggestionId: String = "",
    val voterId: String = "",
    val choice: String = PollVoteChoice.YES.name,
    val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CommunitySharedSong(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val title: String = "",
    val description: String = "",
    val lyrics: String = "",
    val instrument: String = "ACOUSTIC_GUITAR",
    val secondaryInstruments: List<String> = emptyList(),
    val bpm: Int = 98,
    val keySignature: String = "C Major",
    val chordsLine: String = "",
    val tablature: String = "",
    val melodyNotes: String = "",
    val moderationPassed: Boolean = true,
    val createdAt: Timestamp? = null
)

enum class CommunityWritingType(
    val labelEn: String,
    val labelEs: String
) {
    PERSONAL_PRAYER("My Prayer", "Mi Oración"),
    TESTIMONY_MIRACLE("Testimony & Miracle", "Testimonio y Milagro"),
    SPIRITUAL_WRITING("Spiritual Writing / Poem", "Escrito / Poema"),
    FAITH_EXPERIENCE("Faith Experience", "Experiencia de Fe"),
    INTERCESSION_REQUEST("Intercession Request", "Petición de Intercesión")
}

@Keep
@IgnoreExtraProperties
data class CommunityWriting(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val writingType: String = CommunityWritingType.PERSONAL_PRAYER.name,
    val title: String = "",
    val body: String = "",
    val scriptureRef: String = "",
    val moderationPassed: Boolean = true,
    val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CommunityWritingAmen(
    @DocumentId val id: String = "",
    val writingId: String = "",
    val voterId: String = "",
    val updatedAt: Timestamp? = null
)

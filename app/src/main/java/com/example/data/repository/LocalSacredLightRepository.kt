package com.example.data.repository

import android.content.Context
import android.util.Log
import com.example.data.model.BookmarkType
import com.example.data.model.ChatMessageRecord
import com.example.data.model.CompanionMode
import com.example.data.model.JournalCategory
import com.example.data.model.JournalEntry
import com.example.data.model.JournalMood
import com.example.data.model.MessageSender
import com.example.data.model.SavedBookmark
import com.google.firebase.Timestamp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.Date
import java.util.UUID

interface SacredDataRepository {
    fun observeJournalEntries(userId: String): Flow<List<JournalEntry>>
    suspend fun addJournalEntry(
        userId: String,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean
    ): Result<Unit>

    suspend fun updateJournalEntry(
        userId: String,
        entryId: String,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean
    ): Result<Unit>

    suspend fun deleteJournalEntry(userId: String, entryId: String): Result<Unit>

    fun observeChatMessages(userId: String): Flow<List<ChatMessageRecord>>
    suspend fun addChatMessage(
        userId: String,
        sender: MessageSender,
        text: String,
        mode: CompanionMode,
        scriptureRef: String?,
        kidsFriendly: Boolean
    ): Result<Unit>

    suspend fun clearChatHistory(userId: String): Result<Unit>

    fun observeBookmarks(userId: String): Flow<List<SavedBookmark>>
    suspend fun toggleBookmark(
        userId: String,
        itemId: String,
        itemType: BookmarkType,
        title: String,
        subtitle: String,
        currentlySaved: Boolean
    ): Result<Unit>
}

private const val LOCAL_REPO_TAG = "LocalSacredRepo"

/**
 * Purely on-device repository used when the user chooses to use Sacred Light without signing in.
 * Never touches FirebaseFirestore or FirebaseAuth — all journal reflections, chat history, and
 * bookmarks are persisted locally in private app storage.
 */
class LocalSacredLightRepository(context: Context) : SacredDataRepository {

    private val appContext = context.applicationContext
    private val mutex = Mutex()

    private val journalFile: File get() = File(appContext.filesDir, "sacred_local_journal.json")
    private val chatFile: File get() = File(appContext.filesDir, "sacred_local_chat.json")
    private val bookmarksFile: File get() = File(appContext.filesDir, "sacred_local_bookmarks.json")

    private val _journalEntries = MutableStateFlow(loadJournalEntriesFromDisk())
    private val _chatMessages = MutableStateFlow(loadChatMessagesFromDisk())
    private val _bookmarks = MutableStateFlow(loadBookmarksFromDisk())

    override fun observeJournalEntries(userId: String): Flow<List<JournalEntry>> =
        _journalEntries.asStateFlow()

    override suspend fun addJournalEntry(
        userId: String,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean
    ): Result<Unit> = runLocalMutation {
        val cleanTitle = title.trim().take(120)
        val cleanContent = content.trim().take(5000)
        require(cleanTitle.isNotEmpty()) { "Please enter a title for your journal entry." }
        require(cleanContent.isNotEmpty()) { "Please write a few words for your reflection." }
        val cleanRef = scriptureRef?.trim()?.take(120)?.takeIf { it.isNotEmpty() }
        val now = Timestamp(Date())
        val entry = JournalEntry(
            id = "local_${UUID.randomUUID().toString().replace("-", "").take(16)}",
            userId = userId,
            title = cleanTitle,
            content = cleanContent,
            category = category.name,
            mood = mood.name,
            scriptureRef = cleanRef,
            familyShared = familyShared,
            createdAt = now,
            updatedAt = now
        )
        val updated = listOf(entry) + _journalEntries.value
        saveJournalEntriesToDisk(updated)
        _journalEntries.value = updated
    }

    override suspend fun updateJournalEntry(
        userId: String,
        entryId: String,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean
    ): Result<Unit> = runLocalMutation {
        require(entryId.isNotBlank()) { "Journal entry ID is required for update." }
        val cleanTitle = title.trim().take(120)
        val cleanContent = content.trim().take(5000)
        require(cleanTitle.isNotEmpty()) { "Please enter a title for your journal entry." }
        require(cleanContent.isNotEmpty()) { "Please write a few words for your reflection." }
        val cleanRef = scriptureRef?.trim()?.take(120)?.takeIf { it.isNotEmpty() }
        val now = Timestamp(Date())
        val updated = _journalEntries.value.map { existing ->
            if (existing.id == entryId) {
                existing.copy(
                    title = cleanTitle,
                    content = cleanContent,
                    category = category.name,
                    mood = mood.name,
                    scriptureRef = cleanRef,
                    familyShared = familyShared,
                    updatedAt = now
                )
            } else {
                existing
            }
        }
        saveJournalEntriesToDisk(updated)
        _journalEntries.value = updated
    }

    override suspend fun deleteJournalEntry(userId: String, entryId: String): Result<Unit> =
        runLocalMutation {
            val updated = _journalEntries.value.filterNot { it.id == entryId }
            saveJournalEntriesToDisk(updated)
            _journalEntries.value = updated
        }

    override fun observeChatMessages(userId: String): Flow<List<ChatMessageRecord>> =
        _chatMessages.asStateFlow()

    override suspend fun addChatMessage(
        userId: String,
        sender: MessageSender,
        text: String,
        mode: CompanionMode,
        scriptureRef: String?,
        kidsFriendly: Boolean
    ): Result<Unit> = runLocalMutation {
        val cleanText = text.trim().take(6000)
        require(cleanText.isNotEmpty()) { "Message text cannot be empty." }
        val cleanRef = scriptureRef?.trim()?.take(160)?.takeIf { it.isNotEmpty() }
        val record = ChatMessageRecord(
            id = "msg_${UUID.randomUUID().toString().replace("-", "").take(16)}",
            userId = userId,
            sender = sender.name,
            text = cleanText,
            conversationMode = mode.name,
            scriptureRef = cleanRef,
            kidsFriendly = kidsFriendly,
            createdAt = Timestamp(Date())
        )
        val updated = (_chatMessages.value + record).takeLast(200)
        saveChatMessagesToDisk(updated)
        _chatMessages.value = updated
    }

    override suspend fun clearChatHistory(userId: String): Result<Unit> = runLocalMutation {
        saveChatMessagesToDisk(emptyList())
        _chatMessages.value = emptyList()
    }

    override fun observeBookmarks(userId: String): Flow<List<SavedBookmark>> =
        _bookmarks.asStateFlow()

    override suspend fun toggleBookmark(
        userId: String,
        itemId: String,
        itemType: BookmarkType,
        title: String,
        subtitle: String,
        currentlySaved: Boolean
    ): Result<Unit> = runLocalMutation {
        val safeDocId =
            "${itemType.name.lowercase()}_${itemId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")}".take(100)
        val updated = if (currentlySaved) {
            _bookmarks.value.filterNot { it.itemId == itemId && it.itemType == itemType.name }
        } else {
            val fresh = SavedBookmark(
                id = safeDocId,
                userId = userId,
                itemId = itemId.take(100),
                itemType = itemType.name,
                title = title.trim().take(160).ifEmpty { "Saved Item" },
                subtitle = subtitle.trim().take(240),
                createdAt = Timestamp(Date())
            )
            listOf(fresh) + _bookmarks.value.filterNot {
                it.itemId == itemId && it.itemType == itemType.name
            }
        }
        saveBookmarksToDisk(updated)
        _bookmarks.value = updated
    }

    private suspend fun runLocalMutation(block: () -> Unit): Result<Unit> {
        return try {
            withContext(Dispatchers.IO) {
                mutex.withLock { block() }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(LOCAL_REPO_TAG, "Local storage operation failed", e)
            Result.failure(e)
        }
    }

    private fun loadJournalEntriesFromDisk(): List<JournalEntry> {
        return try {
            if (!journalFile.exists()) return emptyList()
            val arr = JSONArray(journalFile.readText())
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    add(
                        JournalEntry(
                            id = obj.optString("id"),
                            userId = obj.optString("userId", "local_guest"),
                            title = obj.optString("title"),
                            content = obj.optString("content"),
                            category = obj.optString("category", JournalCategory.REFLECTION.name),
                            mood = obj.optString("mood", JournalMood.PEACEFUL.name),
                            scriptureRef = obj.optString("scriptureRef").takeIf { it.isNotBlank() },
                            familyShared = obj.optBoolean("familyShared", false),
                            createdAt = Timestamp(Date(obj.optLong("createdAtMs", System.currentTimeMillis()))),
                            updatedAt = Timestamp(Date(obj.optLong("updatedAtMs", System.currentTimeMillis())))
                        )
                    )
                }
            }
        } catch (e: Exception) {
            Log.w(LOCAL_REPO_TAG, "Failed to read local journal entries", e)
            emptyList()
        }
    }

    private fun saveJournalEntriesToDisk(entries: List<JournalEntry>) {
        val arr = JSONArray()
        entries.forEach { entry ->
            arr.put(
                JSONObject().apply {
                    put("id", entry.id)
                    put("userId", entry.userId)
                    put("title", entry.title)
                    put("content", entry.content)
                    put("category", entry.category)
                    put("mood", entry.mood)
                    put("scriptureRef", entry.scriptureRef.orEmpty())
                    put("familyShared", entry.familyShared)
                    put("createdAtMs", entry.createdAt?.toDate()?.time ?: System.currentTimeMillis())
                    put("updatedAtMs", entry.updatedAt?.toDate()?.time ?: System.currentTimeMillis())
                }
            )
        }
        writeAtomically(journalFile, arr.toString())
    }

    private fun loadChatMessagesFromDisk(): List<ChatMessageRecord> {
        return try {
            if (!chatFile.exists()) return emptyList()
            val arr = JSONArray(chatFile.readText())
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    add(
                        ChatMessageRecord(
                            id = obj.optString("id"),
                            userId = obj.optString("userId", "local_guest"),
                            sender = obj.optString("sender", MessageSender.USER.name),
                            text = obj.optString("text"),
                            conversationMode = obj.optString("conversationMode", CompanionMode.BOTH.name),
                            scriptureRef = obj.optString("scriptureRef").takeIf { it.isNotBlank() },
                            kidsFriendly = obj.optBoolean("kidsFriendly", false),
                            createdAt = Timestamp(Date(obj.optLong("createdAtMs", System.currentTimeMillis())))
                        )
                    )
                }
            }
        } catch (e: Exception) {
            Log.w(LOCAL_REPO_TAG, "Failed to read local chat messages", e)
            emptyList()
        }
    }

    private fun saveChatMessagesToDisk(messages: List<ChatMessageRecord>) {
        val arr = JSONArray()
        messages.forEach { msg ->
            arr.put(
                JSONObject().apply {
                    put("id", msg.id)
                    put("userId", msg.userId)
                    put("sender", msg.sender)
                    put("text", msg.text)
                    put("conversationMode", msg.conversationMode)
                    put("scriptureRef", msg.scriptureRef.orEmpty())
                    put("kidsFriendly", msg.kidsFriendly)
                    put("createdAtMs", msg.createdAt?.toDate()?.time ?: System.currentTimeMillis())
                }
            )
        }
        writeAtomically(chatFile, arr.toString())
    }

    private fun loadBookmarksFromDisk(): List<SavedBookmark> {
        return try {
            if (!bookmarksFile.exists()) return emptyList()
            val arr = JSONArray(bookmarksFile.readText())
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    add(
                        SavedBookmark(
                            id = obj.optString("id"),
                            userId = obj.optString("userId", "local_guest"),
                            itemId = obj.optString("itemId"),
                            itemType = obj.optString("itemType", BookmarkType.SCRIPTURE.name),
                            title = obj.optString("title"),
                            subtitle = obj.optString("subtitle"),
                            createdAt = Timestamp(Date(obj.optLong("createdAtMs", System.currentTimeMillis())))
                        )
                    )
                }
            }
        } catch (e: Exception) {
            Log.w(LOCAL_REPO_TAG, "Failed to read local bookmarks", e)
            emptyList()
        }
    }

    private fun saveBookmarksToDisk(bookmarks: List<SavedBookmark>) {
        val arr = JSONArray()
        bookmarks.forEach { bm ->
            arr.put(
                JSONObject().apply {
                    put("id", bm.id)
                    put("userId", bm.userId)
                    put("itemId", bm.itemId)
                    put("itemType", bm.itemType)
                    put("title", bm.title)
                    put("subtitle", bm.subtitle)
                    put("createdAtMs", bm.createdAt?.toDate()?.time ?: System.currentTimeMillis())
                }
            )
        }
        writeAtomically(bookmarksFile, arr.toString())
    }

    private fun writeAtomically(target: File, content: String) {
        val tmp = File(target.parentFile, "${target.name}.tmp")
        tmp.writeText(content)
        if (!tmp.renameTo(target)) {
            target.writeText(content)
            tmp.delete()
        }
    }
}

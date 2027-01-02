package com.example.data

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID

class DocumentRepository(private val db: FirebaseFirestore) {

    private val stories = db.collection(COLLECTION_STORIES)
    private val auth = Firebase.auth

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("Please sign in with Google to access your WaveWeaver library.")
    }

    fun observePublished(): Flow<List<StoryDocument>> {
        val path = COLLECTION_STORIES
        return stories
            .whereEqualTo("published", true)
            .limit(40)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(StoryDocument::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    .sortedByDescending { it.updatedAt?.toDate()?.time ?: 0L }
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val toLog = firestoreError ?: (error as? Exception)
                if (toLog != null) handleFirestoreError(toLog, OperationType.LIST, path)
                throw error
            }
    }

    fun observeMyDocuments(userId: String): Flow<List<StoryDocument>> = flow {
        if (userId.isBlank()) {
            emit(emptyList())
            return@flow
        }
        val path = COLLECTION_STORIES
        emitAll(
            stories
                .whereEqualTo("userId", userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(StoryDocument::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.lastOpened?.toDate()?.time ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val toLog = firestoreError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun getDocument(id: String): Result<StoryDocument?> {
        val path = "$COLLECTION_STORIES/$id"
        return try {
            require(id.isNotBlank() && isValidDocId(id)) { "Invalid story ID." }
            val snap = stories.document(id).get().await()
            val doc = snap.toObject(StoryDocument::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            Result.success(doc)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, path)
            Result.failure(e)
        }
    }

    suspend fun createDocument(
        title: String,
        content: String,
        template: String
    ): Result<StoryDocument> {
        val docId = UUID.randomUUID().toString()
        val path = "$COLLECTION_STORIES/$docId"
        return try {
            val uid = requireUserId()
            val safeTitle = title.take(MAX_TITLE_LEN)
            val safeContent = content.take(MAX_CONTENT_LEN)
            val safeTemplate = template.take(40)
            val words = TextUtils.countWordsFromHtml(safeContent).coerceIn(0, MAX_WORD_COUNT)
            val payload = hashMapOf<String, Any>(
                "userId" to uid,
                "title" to safeTitle,
                "content" to safeContent,
                "template" to safeTemplate,
                "wordCount" to words,
                "starred" to false,
                "description" to "",
                "language" to "English",
                "storyType" to "",
                "tags" to "",
                "copyright" to "All Rights Reserved",
                "mature" to false,
                "completed" to false,
                "published" to false,
                "authorName" to (auth.currentUser?.displayName ?: "").take(MAX_AUTHOR_LEN),
                "coverUrl" to "",
                "parts" to emptyList<Map<String, String>>(),
                "lastOpened" to FieldValue.serverTimestamp(),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            stories.document(docId).set(payload).await()
            Result.success(
                StoryDocument(
                    id = docId,
                    userId = uid,
                    title = safeTitle,
                    content = safeContent,
                    template = safeTemplate,
                    wordCount = words,
                    authorName = (auth.currentUser?.displayName ?: "").take(MAX_AUTHOR_LEN)
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun duplicateDocument(source: StoryDocument): Result<StoryDocument> {
        val baseTitle = source.title.ifBlank { "Untitled document" }
        return createDocument(
            title = "$baseTitle (copy)".take(MAX_TITLE_LEN),
            content = source.content,
            template = source.template
        )
    }

    suspend fun saveStoryInfo(
        existingId: String?,
        title: String,
        description: String,
        language: String,
        storyType: String,
        tags: String,
        copyright: String,
        mature: Boolean,
        completed: Boolean,
        published: Boolean,
        coverUrl: String,
        authorName: String,
        parts: List<StoryPart>
    ): Result<String> {
        val docId = existingId?.takeIf { it.isNotBlank() } ?: UUID.randomUUID().toString()
        val path = "$COLLECTION_STORIES/$docId"
        return try {
            val uid = requireUserId()
            val trimmedCover = coverUrl.trim()
            if (trimmedCover.isNotEmpty() && !trimmedCover.startsWith("https://")) {
                throw IllegalArgumentException("Cover image must be a public https:// link so readers online can view it.")
            }
            val safeTitle = title.trim().take(MAX_TITLE_LEN)
            val safeDesc = description.trim().take(MAX_DESC_LEN)
            val safeLang = language.trim().ifBlank { "English" }.take(40)
            val safeType = storyType.trim().take(40)
            val safeTags = tags.trim().take(500)
            val safeCopy = copyright.trim().ifBlank { "All Rights Reserved" }.take(200)
            val safeAuthor = authorName.trim().ifBlank { "WaveWeaver author" }.take(MAX_AUTHOR_LEN)
            val safeParts = parts.take(100).map { part ->
                mapOf(
                    "title" to part.title.trim().take(200),
                    "updatedAt" to part.updatedAt.take(40)
                )
            }

            if (existingId.isNullOrBlank()) {
                val createPayload = hashMapOf<String, Any>(
                    "userId" to uid,
                    "title" to safeTitle,
                    "content" to "",
                    "template" to "story",
                    "wordCount" to 0,
                    "starred" to false,
                    "description" to safeDesc,
                    "language" to safeLang,
                    "storyType" to safeType,
                    "tags" to safeTags,
                    "copyright" to safeCopy,
                    "mature" to mature,
                    "completed" to completed,
                    "published" to published,
                    "authorName" to safeAuthor,
                    "coverUrl" to trimmedCover.take(1000),
                    "parts" to safeParts,
                    "lastOpened" to FieldValue.serverTimestamp(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                stories.document(docId).set(createPayload).await()
            } else {
                val updatePayload = hashMapOf<String, Any>(
                    "title" to safeTitle,
                    "description" to safeDesc,
                    "language" to safeLang,
                    "storyType" to safeType,
                    "tags" to safeTags,
                    "copyright" to safeCopy,
                    "mature" to mature,
                    "completed" to completed,
                    "published" to published,
                    "authorName" to safeAuthor,
                    "coverUrl" to trimmedCover.take(1000),
                    "parts" to safeParts,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                stories.document(docId).update(updatePayload).await()
            }
            Result.success(docId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val op = if (existingId.isNullOrBlank()) OperationType.CREATE else OperationType.UPDATE
            handleFirestoreError(e, op, path)
            Result.failure(e)
        }
    }

    suspend fun saveContent(id: String, title: String, content: String, wordCount: Int): Result<Unit> {
        val path = "$COLLECTION_STORIES/$id"
        return try {
            requireUserId()
            require(isValidDocId(id)) { "Invalid story ID." }
            stories.document(id).update(
                mapOf(
                    "title" to title.ifBlank { "Untitled document" }.take(MAX_TITLE_LEN),
                    "content" to content.take(MAX_CONTENT_LEN),
                    "wordCount" to wordCount.coerceIn(0, MAX_WORD_COUNT),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun rename(id: String, title: String): Result<Unit> {
        val path = "$COLLECTION_STORIES/$id"
        return try {
            requireUserId()
            require(isValidDocId(id)) { "Invalid story ID." }
            stories.document(id).update(
                mapOf(
                    "title" to title.trim().ifBlank { "Untitled document" }.take(MAX_TITLE_LEN),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun setStarred(id: String, starred: Boolean): Result<Unit> {
        val path = "$COLLECTION_STORIES/$id"
        return try {
            requireUserId()
            require(isValidDocId(id)) { "Invalid story ID." }
            stories.document(id).update(
                mapOf(
                    "starred" to starred,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun touchLastOpened(id: String): Result<Unit> {
        val path = "$COLLECTION_STORIES/$id"
        return try {
            requireUserId()
            require(isValidDocId(id)) { "Invalid story ID." }
            stories.document(id).update(
                mapOf("lastOpened" to FieldValue.serverTimestamp())
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun delete(id: String): Result<Unit> {
        val path = "$COLLECTION_STORIES/$id"
        return try {
            requireUserId()
            require(isValidDocId(id)) { "Invalid story ID." }
            stories.document(id).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    private fun isValidDocId(id: String): Boolean {
        return id.length in 1..128 && id.matches(DOC_ID_REGEX)
    }

    companion object {
        const val COLLECTION_STORIES = "stories"
        private const val MAX_TITLE_LEN = 200
        private const val MAX_CONTENT_LEN = 800_000
        private const val MAX_DESC_LEN = 2_000
        private const val MAX_AUTHOR_LEN = 120
        private const val MAX_WORD_COUNT = 500_000
        private val DOC_ID_REGEX = Regex("^[a-zA-Z0-9_\\-]+$")
    }
}

object TextUtils {
    private val tagRegex = Regex("<[^>]+>")
    private val whitespaceRegex = Regex("\\s+")

    fun stripHtml(html: String): String {
        return html
            .replace(Regex("<br\\s*/?>", RegexOption.IGNORE_CASE), "\n")
            .replace(Regex("</(p|h1|h2|h3|h4|li|blockquote|div)>", RegexOption.IGNORE_CASE), "\n")
            .replace(tagRegex, " ")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .trim()
    }

    fun countWords(text: String): Int {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return 0
        return trimmed.split(whitespaceRegex).count { it.isNotBlank() }
    }

    fun countWordsFromHtml(html: String): Int = countWords(stripHtml(html))

    fun countCharacters(text: String): Int = text.replace("\n", "").length

    fun countParagraphs(text: String): Int {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return 0
        return trimmed.split(Regex("\\n+")).count { it.isNotBlank() }
    }

    fun escapeHtml(value: String): String = buildString(value.length) {
        for (ch in value) {
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&#39;")
                else -> append(ch)
            }
        }
    }

    fun buildExportHtml(title: String, bodyHtml: String): String {
        val safeTitle = escapeHtml(title.ifBlank { "Untitled document" })
        val cleanBody = bodyHtml
            .replace(Regex("<script[\\s\\S]*?</script>", RegexOption.IGNORE_CASE), "")
            .replace(Regex("<iframe[\\s\\S]*?</iframe>", RegexOption.IGNORE_CASE), "")
            .replace(Regex("on\\w+\\s*=\\s*\"[^\"]*\"", RegexOption.IGNORE_CASE), "")
            .replace(Regex("on\\w+\\s*=\\s*'[^']*'", RegexOption.IGNORE_CASE), "")
        return """
            <!doctype html>
            <html lang="en">
            <head>
              <meta charset="utf-8">
              <meta name="viewport" content="width=device-width, initial-scale=1">
              <title>$safeTitle</title>
              <style>
                body{margin:0;padding:40px 20px;background:#fff;color:#222;font:16px/1.65 Georgia,serif}
                main{max-width:760px;margin:0 auto}
                h1{font-size:1.8rem;line-height:1.25;margin:0 0 1.5rem}
                h2{font-size:1.35rem;margin:1.4rem 0 0.7rem}
                blockquote{border-left:3px solid #666;padding-left:14px;color:#444;margin:1rem 0}
                hr{border:0;border-top:1px solid #ccc;margin:1.5rem 0}
              </style>
            </head>
            <body>
              <main>
                <h1>$safeTitle</h1>
                $cleanBody
              </main>
            </body>
            </html>
        """.trimIndent()
    }
}

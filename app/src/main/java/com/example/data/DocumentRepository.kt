package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.UUID

class DocumentRepository(private val dao: DocumentDao) {

    private val json = Json { ignoreUnknownKeys = true }

    val allDocuments: Flow<List<DocumentEntity>> = dao.observeAll()
    val publishedDocuments: Flow<List<DocumentEntity>> = dao.observePublished()

    fun observeDocument(id: String): Flow<DocumentEntity?> = dao.observeById(id)

    suspend fun getDocument(id: String): DocumentEntity? = dao.getById(id)

    suspend fun createDocument(
        title: String,
        content: String,
        template: String
    ): DocumentEntity {
        val now = System.currentTimeMillis()
        val entity = DocumentEntity(
            id = UUID.randomUUID().toString(),
            title = title,
            content = content,
            template = template,
            wordCount = TextUtils.countWordsFromHtml(content),
            starred = false,
            lastOpened = now,
            updatedAt = now
        )
        dao.insert(entity)
        return entity
    }

    suspend fun duplicateDocument(source: DocumentEntity): DocumentEntity {
        val now = System.currentTimeMillis()
        val copy = source.copy(
            id = UUID.randomUUID().toString(),
            title = "${source.title.ifBlank { "Untitled document" }} (copy)",
            starred = false,
            published = false,
            lastOpened = now,
            updatedAt = now
        )
        dao.insert(copy)
        return copy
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
    ): DocumentEntity {
        val now = System.currentTimeMillis()
        val existing = existingId?.let { dao.getById(it) }
        val encodedParts = encodeParts(parts)
        val entity = if (existing != null) {
            existing.copy(
                title = title,
                description = description,
                language = language,
                storyType = storyType,
                tags = tags,
                copyright = copyright,
                mature = mature,
                completed = completed,
                published = published,
                coverUrl = coverUrl,
                authorName = if (published) authorName.ifBlank { "WaveWeaver author" } else existing.authorName,
                partsJson = encodedParts,
                updatedAt = now
            )
        } else {
            DocumentEntity(
                id = UUID.randomUUID().toString(),
                title = title,
                description = description,
                language = language,
                storyType = storyType,
                tags = tags,
                copyright = copyright,
                mature = mature,
                completed = completed,
                published = published,
                coverUrl = coverUrl,
                authorName = if (published) authorName.ifBlank { "WaveWeaver author" } else "",
                partsJson = encodedParts,
                template = "story",
                lastOpened = now,
                updatedAt = now
            )
        }
        dao.insert(entity)
        return entity
    }

    suspend fun rename(id: String, title: String) {
        dao.rename(id, title, System.currentTimeMillis())
    }

    suspend fun setStarred(id: String, starred: Boolean) {
        dao.setStarred(id, starred, System.currentTimeMillis())
    }

    suspend fun saveContent(id: String, content: String, wordCount: Int) {
        dao.saveContent(id, content, wordCount, System.currentTimeMillis())
    }

    suspend fun touchLastOpened(id: String) {
        dao.touchLastOpened(id, System.currentTimeMillis())
    }

    suspend fun delete(id: String) {
        dao.deleteById(id)
    }

    fun decodeParts(partsJson: String): List<StoryPart> {
        return runCatching { json.decodeFromString<List<StoryPart>>(partsJson) }
            .getOrDefault(emptyList())
    }

    fun encodeParts(parts: List<StoryPart>): String {
        return runCatching { json.encodeToString(parts) }.getOrDefault("[]")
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

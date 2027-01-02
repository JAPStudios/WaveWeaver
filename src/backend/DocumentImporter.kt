package com.example.data

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Xml
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.xmlpull.v1.XmlPullParser
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.util.zip.ZipInputStream

data class ImportedDocument(
    val title: String,
    val htmlContent: String
)

object DocumentImporter {

    private const val MAX_FILE_BYTES = 10L * 1024L * 1024L

    suspend fun importFromUri(context: Context, uri: Uri): Result<ImportedDocument> =
        withContext(Dispatchers.IO) {
            runCatching {
                val displayName = resolveFileName(context, uri)
                val extension = displayName.substringAfterLast('.', "").lowercase()
                if (extension in setOf("mobi", "azw", "azw3")) {
                    throw IllegalArgumentException(
                        "Kindle MOBI/AZW/AZW3 files must first be unpacked if non-DRM and imported as HTML or EPUB."
                    )
                }
                if (extension == "pdf") {
                    throw IllegalArgumentException(
                        "PDF text extraction requires cloud conversion. Export the PDF as TXT, Markdown, or DOCX and import it here."
                    )
                }

                val bytes = context.contentResolver.openInputStream(uri)?.use { input ->
                    val out = ByteArrayOutputStream()
                    val buf = ByteArray(8192)
                    var total = 0L
                    while (true) {
                        val read = input.read(buf)
                        if (read < 0) break
                        total += read
                        if (total > MAX_FILE_BYTES) {
                            throw IllegalArgumentException("The selected file exceeds the 10 MB import limit.")
                        }
                        out.write(buf, 0, read)
                    }
                    out.toByteArray()
                } ?: throw IllegalArgumentException("Could not open the selected file.")

                val html = when (extension) {
                    "txt" -> plainTextToHtml(bytes.toString(Charsets.UTF_8))
                    "md", "markdown" -> markdownToHtml(bytes.toString(Charsets.UTF_8))
                    "html", "htm" -> sanitizeHtml(bytes.toString(Charsets.UTF_8))
                    "docx" -> importDocx(bytes)
                    "odt" -> importOdt(bytes)
                    "epub" -> importEpub(bytes)
                    else -> throw IllegalArgumentException(
                        "Supported files: TXT, Markdown, HTML, EPUB, DOCX, and ODT."
                    )
                }

                if (TextUtils.stripHtml(html).isBlank()) {
                    throw IllegalArgumentException("The selected file contains no readable text content.")
                }

                val title = displayName
                    .substringBeforeLast('.')
                    .replace(Regex("[_-]+"), " ")
                    .trim()
                    .ifBlank { "Imported document" }

                ImportedDocument(title = title, htmlContent = html)
            }
        }

    private fun resolveFileName(context: Context, uri: Uri): String {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
            ?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (idx >= 0) {
                        val name = cursor.getString(idx)
                        if (!name.isNullOrBlank()) return name
                    }
                }
            }
        return uri.lastPathSegment ?: "imported_document.txt"
    }

    private fun plainTextToHtml(text: String): String {
        return text
            .replace("\r\n", "\n")
            .replace('\r', '\n')
            .split(Regex("\\n{2,}"))
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .joinToString("") { p ->
                "<p>${TextUtils.escapeHtml(p).replace("\n", "<br>")}</p>"
            }
    }

    private fun markdownToHtml(markdown: String): String {
        val lines = markdown.replace("\r\n", "\n").replace('\r', '\n').split('\n')
        val out = StringBuilder()
        val paragraph = mutableListOf<String>()
        var listTag: String? = null

        fun inline(raw: String): String {
            return TextUtils.escapeHtml(raw)
                .replace(Regex("\\*\\*(.+?)\\*\\*"), "<strong>$1</strong>")
                .replace(Regex("\\*(.+?)\\*"), "<em>$1</em>")
                .replace(Regex("`(.+?)`"), "<code>$1</code>")
        }

        fun flushParagraph() {
            if (paragraph.isNotEmpty()) {
                out.append("<p>").append(inline(paragraph.joinToString(" "))).append("</p>")
                paragraph.clear()
            }
        }

        fun closeList() {
            listTag?.let { out.append("</").append(it).append(">") }
            listTag = null
        }

        for (line in lines) {
            val heading = Regex("^(#{1,3})\\s+(.+)$").find(line)
            val ul = Regex("^\\s*[-*+]\\s+(.+)$").find(line)
            val ol = Regex("^\\s*\\d+[.)]\\s+(.+)$").find(line)
            when {
                line.isBlank() -> {
                    flushParagraph()
                    closeList()
                }
                heading != null -> {
                    flushParagraph()
                    closeList()
                    val level = heading.groupValues[1].length
                    out.append("<h$level>").append(inline(heading.groupValues[2])).append("</h$level>")
                }
                ul != null || ol != null -> {
                    flushParagraph()
                    val next = if (ul != null) "ul" else "ol"
                    if (listTag != next) {
                        closeList()
                        out.append("<$next>")
                        listTag = next
                    }
                    val itemText = (ul ?: ol)!!.groupValues[1]
                    out.append("<li>").append(inline(itemText)).append("</li>")
                }
                else -> {
                    closeList()
                    paragraph.add(line.trim())
                }
            }
        }
        flushParagraph()
        closeList()
        return out.toString()
    }

    private fun sanitizeHtml(source: String): String {
        val bodyMatch = Regex("<body[^>]*>([\\s\\S]*?)</body>", RegexOption.IGNORE_CASE).find(source)
        val raw = bodyMatch?.groupValues?.get(1) ?: source
        return raw
            .replace(Regex("<script[\\s\\S]*?</script>", RegexOption.IGNORE_CASE), "")
            .replace(Regex("<style[\\s\\S]*?</style>", RegexOption.IGNORE_CASE), "")
            .replace(Regex("<iframe[\\s\\S]*?</iframe>", RegexOption.IGNORE_CASE), "")
            .replace(Regex("on\\w+\\s*=\\s*\"[^\"]*\"", RegexOption.IGNORE_CASE), "")
            .replace(Regex("on\\w+\\s*=\\s*'[^']*'", RegexOption.IGNORE_CASE), "")
            .trim()
    }

    private fun unzipEntries(bytes: ByteArray): Map<String, ByteArray> {
        val map = mutableMapOf<String, ByteArray>()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zis ->
            while (true) {
                val entry = zis.nextEntry ?: break
                if (!entry.isDirectory) {
                    val out = ByteArrayOutputStream()
                    val buf = ByteArray(4096)
                    var count = 0
                    while (true) {
                        val read = zis.read(buf)
                        if (read < 0) break
                        count += read
                        if (count > 6 * 1024 * 1024) break
                        out.write(buf, 0, read)
                    }
                    map[entry.name] = out.toByteArray()
                }
                zis.closeEntry()
            }
        }
        return map
    }

    private fun importDocx(bytes: ByteArray): String {
        val entries = unzipEntries(bytes)
        val xmlBytes = entries["word/document.xml"]
            ?: throw IllegalArgumentException("The Word document has no readable content.")
        val parser = Xml.newPullParser()
        parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, true)
        parser.setInput(ByteArrayInputStream(xmlBytes), "UTF-8")

        val paragraphs = mutableListOf<String>()
        val current = StringBuilder()
        var inParagraph = false
        var inText = false

        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            when (event) {
                XmlPullParser.START_TAG -> when (parser.name) {
                    "p" -> {
                        inParagraph = true
                        current.clear()
                    }
                    "t" -> if (inParagraph) inText = true
                    "br" -> if (inParagraph) current.append("<br>")
                    "tab" -> if (inParagraph) current.append("    ")
                }
                XmlPullParser.TEXT -> if (inText) {
                    current.append(TextUtils.escapeHtml(parser.text ?: ""))
                }
                XmlPullParser.END_TAG -> when (parser.name) {
                    "t" -> inText = false
                    "p" -> {
                        if (current.isNotBlank()) paragraphs.add("<p>$current</p>")
                        inParagraph = false
                    }
                }
            }
            event = parser.next()
        }
        return paragraphs.joinToString("")
    }

    private fun importOdt(bytes: ByteArray): String {
        val entries = unzipEntries(bytes)
        val xmlBytes = entries["content.xml"]
            ?: throw IllegalArgumentException("The OpenDocument file has no readable content.")
        val parser = Xml.newPullParser()
        parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, true)
        parser.setInput(ByteArrayInputStream(xmlBytes), "UTF-8")

        val blocks = mutableListOf<String>()
        val current = StringBuilder()
        var activeTag: String? = null

        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            when (event) {
                XmlPullParser.START_TAG -> when (parser.name) {
                    "p" -> {
                        activeTag = "p"
                        current.clear()
                    }
                    "h" -> {
                        activeTag = "h2"
                        current.clear()
                    }
                }
                XmlPullParser.TEXT -> if (activeTag != null) {
                    current.append(TextUtils.escapeHtml(parser.text ?: ""))
                }
                XmlPullParser.END_TAG -> {
                    if (parser.name == "p" || parser.name == "h") {
                        val tag = activeTag ?: "p"
                        if (current.isNotBlank()) blocks.add("<$tag>$current</$tag>")
                        activeTag = null
                    }
                }
            }
            event = parser.next()
        }
        return blocks.joinToString("")
    }

    private fun importEpub(bytes: ByteArray): String {
        val entries = unzipEntries(bytes)
        val htmlEntries = entries.entries
            .filter { (name, _) ->
                name.endsWith(".xhtml", true) ||
                    name.endsWith(".html", true) ||
                    name.endsWith(".htm", true)
            }
            .sortedBy { it.key }
        if (htmlEntries.isEmpty()) {
            throw IllegalArgumentException("No readable chapters were found in this EPUB.")
        }
        return htmlEntries
            .map { sanitizeHtml(it.value.toString(Charsets.UTF_8)) }
            .filter { it.isNotBlank() }
            .joinToString("<hr>")
    }
}

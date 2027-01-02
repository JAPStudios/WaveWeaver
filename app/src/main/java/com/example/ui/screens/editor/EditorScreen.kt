package com.example.ui.screens.editor

import android.content.Context
import android.content.Intent
import android.graphics.Typeface
import android.text.Editable
import android.text.Layout
import android.text.Spannable
import android.text.TextWatcher
import android.text.style.AlignmentSpan
import android.text.style.BackgroundColorSpan
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import android.text.style.StyleSpan
import android.text.style.TypefaceSpan
import android.text.style.UnderlineSpan
import android.util.TypedValue
import android.view.Gravity
import android.widget.EditText
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.FormatAlignLeft
import androidx.compose.material.icons.automirrored.rounded.FormatAlignRight
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.automirrored.rounded.Redo
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.CloudUpload
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.FormatAlignCenter
import androidx.compose.material.icons.rounded.FormatBold
import androidx.compose.material.icons.rounded.FormatClear
import androidx.compose.material.icons.rounded.FormatColorText
import androidx.compose.material.icons.rounded.FormatItalic
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.FormatUnderlined
import androidx.compose.material.icons.rounded.Highlight
import androidx.compose.material.icons.rounded.HorizontalRule
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Title
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.text.HtmlCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.TextUtils
import com.example.ui.components.ConfirmDeleteDialog
import com.example.ui.components.WaveWeaverLogo
import com.example.ui.theme.BorderMuted
import com.example.ui.theme.DestructiveRed
import com.example.ui.theme.DialogSurface
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.DocsBackground
import com.example.ui.theme.DocsBlue
import com.example.ui.theme.DocsOnPrimary
import com.example.ui.theme.EditorPaper
import com.example.ui.theme.StarYellow
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch

private val TEXT_COLORS = listOf(
    Color(0xFFE3E3E3), Color(0xFF9AA0A6), Color(0xFFF28B82), Color(0xFFFDD663),
    Color(0xFF81C995), Color(0xFF8AB4F8), Color(0xFFC58AF9), Color(0xFF131314)
)

private val HIGHLIGHT_COLORS = listOf(
    Color(0xFFFDD663), Color(0xFF81C995), Color(0xFF8AB4F8), Color(0xFFF28B82),
    Color(0xFFC58AF9), Color(0xFFFFFFFF), Color(0xFF3C4043), Color(0xFF1F1F1F)
)

private enum class EditorDialogMode { WORD_COUNT, ABOUT, ACCESS, DELETE }

@Composable
fun EditorScreen(
    viewModel: EditorViewModel,
    onBack: () -> Unit,
    onOpenEditor: (String) -> Unit,
    onOpenStoryInfo: (String) -> Unit,
    onDeleted: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var editTextRef by remember { mutableStateOf<EditText?>(null) }
    var initializedForDoc by remember { mutableStateOf<String?>(null) }
    var isInternalEdit by remember { mutableStateOf(false) }

    val undoStack = remember { mutableStateListOf<String>() }
    val redoStack = remember { mutableStateListOf<String>() }

    var overflowExpanded by remember { mutableStateOf(false) }
    var styleMenuExpanded by remember { mutableStateOf(false) }
    var fontMenuExpanded by remember { mutableStateOf(false) }
    var textColorExpanded by remember { mutableStateOf(false) }
    var highlightExpanded by remember { mutableStateOf(false) }
    var activeDialog by remember { mutableStateOf<EditorDialogMode?>(null) }

    // Flush pending edits when leaving screen
    DisposableEffect(Unit) {
        onDispose {
            scope.launch(NonCancellable) { viewModel.flushNow() }
        }
    }

    fun emitSnapshot(et: EditText, recordUndo: Boolean = false) {
        val html = HtmlCompat.toHtml(et.text, HtmlCompat.TO_HTML_PARAGRAPH_LINES_CONSECUTIVE)
        val plain = et.text.toString()
        if (recordUndo && (undoStack.isEmpty() || undoStack.last() != html)) {
            undoStack.add(html)
            if (undoStack.size > 40) undoStack.removeAt(0)
            redoStack.clear()
        }
        viewModel.onContentChanged(html, plain)
    }

    fun applyStyleSpan(style: Int) {
        val et = editTextRef ?: return
        val start = et.selectionStart.coerceAtLeast(0)
        val end = et.selectionEnd.coerceAtLeast(0)
        if (start == end) return
        val lo = minOf(start, end)
        val hi = maxOf(start, end)
        val editable = et.text
        val existing = editable.getSpans(lo, hi, StyleSpan::class.java).filter { it.style == style }
        if (existing.isNotEmpty()) {
            existing.forEach { editable.removeSpan(it) }
        } else {
            editable.setSpan(StyleSpan(style), lo, hi, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        emitSnapshot(et, recordUndo = true)
    }

    fun applyUnderline() {
        val et = editTextRef ?: return
        val lo = minOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        val hi = maxOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        if (lo == hi) return
        val editable = et.text
        val existing = editable.getSpans(lo, hi, UnderlineSpan::class.java)
        if (existing.isNotEmpty()) {
            existing.forEach { editable.removeSpan(it) }
        } else {
            editable.setSpan(UnderlineSpan(), lo, hi, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        emitSnapshot(et, recordUndo = true)
    }

    fun applyTextColor(color: Color) {
        val et = editTextRef ?: return
        val lo = minOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        val hi = maxOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        if (lo == hi) return
        val editable = et.text
        editable.getSpans(lo, hi, ForegroundColorSpan::class.java).forEach { editable.removeSpan(it) }
        editable.setSpan(ForegroundColorSpan(color.toArgb()), lo, hi, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        emitSnapshot(et, recordUndo = true)
    }

    fun applyHighlight(color: Color) {
        val et = editTextRef ?: return
        val lo = minOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        val hi = maxOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        if (lo == hi) return
        val editable = et.text
        editable.getSpans(lo, hi, BackgroundColorSpan::class.java).forEach { editable.removeSpan(it) }
        if (color != EditorPaper) {
            editable.setSpan(BackgroundColorSpan(color.toArgb()), lo, hi, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        emitSnapshot(et, recordUndo = true)
    }

    fun applyBlockStyle(scale: Float, bold: Boolean) {
        val et = editTextRef ?: return
        val text = et.text
        val cursor = et.selectionStart.coerceAtLeast(0)
        val lineStart = text.lastIndexOf('\n', (cursor - 1).coerceAtLeast(0)).let { if (it < 0) 0 else it + 1 }
        val lineEnd = text.indexOf('\n', cursor).let { if (it < 0) text.length else it }
        if (lineStart >= lineEnd) return
        text.getSpans(lineStart, lineEnd, RelativeSizeSpan::class.java).forEach { text.removeSpan(it) }
        if (scale != 1.0f) {
            text.setSpan(RelativeSizeSpan(scale), lineStart, lineEnd, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        if (bold) {
            text.setSpan(StyleSpan(Typeface.BOLD), lineStart, lineEnd, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        emitSnapshot(et, recordUndo = true)
    }

    fun applyFont(family: String) {
        val et = editTextRef ?: return
        val lo = minOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        val hi = maxOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        if (lo == hi) {
            et.typeface = when (family) {
                "serif" -> Typeface.SERIF
                "monospace" -> Typeface.MONOSPACE
                else -> Typeface.SANS_SERIF
            }
            return
        }
        et.text.getSpans(lo, hi, TypefaceSpan::class.java).forEach { et.text.removeSpan(it) }
        et.text.setSpan(TypefaceSpan(family), lo, hi, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        emitSnapshot(et, recordUndo = true)
    }

    fun applyAlignment(alignment: Layout.Alignment) {
        val et = editTextRef ?: return
        val text = et.text
        val cursor = et.selectionStart.coerceAtLeast(0)
        val lineStart = text.lastIndexOf('\n', (cursor - 1).coerceAtLeast(0)).let { if (it < 0) 0 else it + 1 }
        val lineEnd = text.indexOf('\n', cursor).let { if (it < 0) text.length else it }
        text.getSpans(lineStart, lineEnd, AlignmentSpan::class.java).forEach { text.removeSpan(it) }
        text.setSpan(AlignmentSpan.Standard(alignment), lineStart, lineEnd.coerceAtLeast(lineStart), Spannable.SPAN_INCLUSIVE_INCLUSIVE)
        emitSnapshot(et, recordUndo = true)
    }

    fun insertLinePrefix(numbered: Boolean) {
        val et = editTextRef ?: return
        val cursor = et.selectionStart.coerceAtLeast(0)
        val text = et.text
        val lineStart = text.lastIndexOf('\n', (cursor - 1).coerceAtLeast(0)).let { if (it < 0) 0 else it + 1 }
        val prefix = if (numbered) "1. " else "• "
        text.insert(lineStart, prefix)
        emitSnapshot(et, recordUndo = true)
    }

    fun insertDivider() {
        val et = editTextRef ?: return
        val pos = et.selectionStart.coerceAtLeast(0)
        et.text.insert(pos, "\n──────────\n")
        emitSnapshot(et, recordUndo = true)
    }

    fun clearFormatting() {
        val et = editTextRef ?: return
        val lo = minOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        val hi = maxOf(et.selectionStart, et.selectionEnd).coerceAtLeast(0)
        if (lo == hi) return
        val ed = et.text
        ed.getSpans(lo, hi, StyleSpan::class.java).forEach { ed.removeSpan(it) }
        ed.getSpans(lo, hi, UnderlineSpan::class.java).forEach { ed.removeSpan(it) }
        ed.getSpans(lo, hi, ForegroundColorSpan::class.java).forEach { ed.removeSpan(it) }
        ed.getSpans(lo, hi, BackgroundColorSpan::class.java).forEach { ed.removeSpan(it) }
        ed.getSpans(lo, hi, RelativeSizeSpan::class.java).forEach { ed.removeSpan(it) }
        ed.getSpans(lo, hi, TypefaceSpan::class.java).forEach { ed.removeSpan(it) }
        emitSnapshot(et, recordUndo = true)
    }

    fun performUndo() {
        val et = editTextRef ?: return
        if (undoStack.size <= 1) return
        val current = undoStack.removeAt(undoStack.lastIndex)
        redoStack.add(current)
        val prev = undoStack.last()
        isInternalEdit = true
        et.setText(HtmlCompat.fromHtml(prev, HtmlCompat.FROM_HTML_MODE_COMPACT))
        et.setSelection(et.text.length)
        isInternalEdit = false
        viewModel.onContentChanged(prev, et.text.toString())
    }

    fun performRedo() {
        val et = editTextRef ?: return
        if (redoStack.isEmpty()) return
        val next = redoStack.removeAt(redoStack.lastIndex)
        undoStack.add(next)
        isInternalEdit = true
        et.setText(HtmlCompat.fromHtml(next, HtmlCompat.FROM_HTML_MODE_COMPACT))
        et.setSelection(et.text.length)
        isInternalEdit = false
        viewModel.onContentChanged(next, et.text.toString())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DocsBackground)
            .navigationBarsPadding()
            .imePadding()
    ) {
        // Editor Header
        Surface(color = DocsBackground, modifier = Modifier.fillMaxWidth()) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .height(56.dp)
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            scope.launch {
                                viewModel.flushNow()
                                onBack()
                            }
                        },
                        modifier = Modifier.testTag("editor_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, stringResource(R.string.cd_back), tint = TextSecondary)
                    }
                    WaveWeaverLogo(size = 22.dp)
                    Spacer(Modifier.width(8.dp))
                    BasicTextField(
                        value = state.title,
                        onValueChange = viewModel::onTitleChanged,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.titleMedium.copy(color = TextPrimary),
                        cursorBrush = SolidColor(DocsBlue),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("editor_title_input")
                    )
                    IconButton(
                        onClick = { if (state.status == SaveStatus.ERROR) viewModel.retrySave() },
                        modifier = Modifier.testTag("editor_save_status_button")
                    ) {
                        Icon(
                            imageVector = when (state.status) {
                                SaveStatus.SAVING -> Icons.Rounded.CloudUpload
                                SaveStatus.ERROR -> Icons.Rounded.CloudOff
                                SaveStatus.SAVED -> Icons.Rounded.CloudDone
                            },
                            contentDescription = when (state.status) {
                                SaveStatus.SAVING -> stringResource(R.string.editor_status_saving)
                                SaveStatus.ERROR -> "Save failed, tap to retry"
                                SaveStatus.SAVED -> stringResource(R.string.editor_status_saved)
                            },
                            tint = when (state.status) {
                                SaveStatus.SAVING -> DocsBlue
                                SaveStatus.ERROR -> DestructiveRed
                                SaveStatus.SAVED -> TextMuted
                            },
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = viewModel::toggleStar,
                        modifier = Modifier.testTag("editor_star_button")
                    ) {
                        Icon(
                            imageVector = if (state.starred) Icons.Rounded.Star else Icons.Outlined.StarOutline,
                            contentDescription = stringResource(R.string.cd_star),
                            tint = if (state.starred) StarYellow else TextSecondary
                        )
                    }
                    Box {
                        IconButton(
                            onClick = { overflowExpanded = true },
                            modifier = Modifier.testTag("editor_more_button")
                        ) {
                            Icon(Icons.Rounded.MoreVert, stringResource(R.string.cd_more_actions), tint = TextSecondary)
                        }
                        DropdownMenu(
                            expanded = overflowExpanded,
                            onDismissRequest = { overflowExpanded = false },
                            containerColor = DialogSurface
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.action_story_info), color = TextPrimary) },
                                leadingIcon = { Icon(Icons.Rounded.Info, null, tint = DocsBlue) },
                                onClick = {
                                    overflowExpanded = false
                                    scope.launch {
                                        viewModel.flushNow()
                                        onOpenStoryInfo(state.docId)
                                    }
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.action_new_doc), color = TextPrimary) },
                                leadingIcon = { Icon(Icons.Rounded.Add, null, tint = TextSecondary) },
                                onClick = {
                                    overflowExpanded = false
                                    viewModel.createNewDocument(onOpenEditor)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.action_duplicate), color = TextPrimary) },
                                leadingIcon = { Icon(Icons.Rounded.ContentCopy, null, tint = TextSecondary) },
                                onClick = {
                                    overflowExpanded = false
                                    viewModel.duplicateDocument(onOpenEditor)
                                }
                            )
                            HorizontalDivider(color = BorderMuted)
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.action_export_txt), color = TextPrimary) },
                                leadingIcon = { Icon(Icons.Rounded.Share, null, tint = TextSecondary) },
                                onClick = {
                                    overflowExpanded = false
                                    shareText(context, state.title, "${state.title}\n\n${state.currentPlainText}", "text/plain")
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.action_export_html), color = TextPrimary) },
                                leadingIcon = { Icon(Icons.Rounded.Share, null, tint = TextSecondary) },
                                onClick = {
                                    overflowExpanded = false
                                    val html = TextUtils.buildExportHtml(state.title, state.currentHtml)
                                    shareText(context, state.title, html, "text/html")
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Word count", color = TextPrimary) },
                                onClick = {
                                    overflowExpanded = false
                                    activeDialog = EditorDialogMode.WORD_COUNT
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Document access", color = TextPrimary) },
                                onClick = {
                                    overflowExpanded = false
                                    activeDialog = EditorDialogMode.ACCESS
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("About WaveWeaver Docs", color = TextPrimary) },
                                onClick = {
                                    overflowExpanded = false
                                    activeDialog = EditorDialogMode.ABOUT
                                }
                            )
                            HorizontalDivider(color = BorderMuted)
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.action_delete), color = DestructiveRed) },
                                leadingIcon = { Icon(Icons.Rounded.Delete, null, tint = DestructiveRed) },
                                onClick = {
                                    overflowExpanded = false
                                    activeDialog = EditorDialogMode.DELETE
                                }
                            )
                        }
                    }
                }
                HorizontalDivider(color = DividerSubtle)
            }
        }

        // Formatting Toolbar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceElevated)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 6.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { performUndo() }) {
                Icon(Icons.AutoMirrored.Rounded.Undo, "Undo", tint = if (undoStack.size > 1) TextSecondary else BorderMuted)
            }
            IconButton(onClick = { performRedo() }) {
                Icon(Icons.AutoMirrored.Rounded.Redo, "Redo", tint = if (redoStack.isNotEmpty()) TextSecondary else BorderMuted)
            }

            ToolbarDivider()

            Box {
                IconButton(onClick = { styleMenuExpanded = true }) {
                    Icon(Icons.Rounded.Title, "Paragraph style", tint = TextSecondary)
                }
                DropdownMenu(
                    expanded = styleMenuExpanded,
                    onDismissRequest = { styleMenuExpanded = false },
                    containerColor = DialogSurface
                ) {
                    DropdownMenuItem(
                        text = { Text("Normal text", color = TextPrimary) },
                        onClick = { applyBlockStyle(1.0f, false); styleMenuExpanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Title", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold) },
                        onClick = { applyBlockStyle(1.65f, true); styleMenuExpanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Heading 1", color = TextPrimary, fontSize = 17.sp, fontWeight = FontWeight.SemiBold) },
                        onClick = { applyBlockStyle(1.35f, true); styleMenuExpanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Heading 2", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold) },
                        onClick = { applyBlockStyle(1.15f, true); styleMenuExpanded = false }
                    )
                }
            }

            Box {
                TextButton(onClick = { fontMenuExpanded = true }) {
                    Text("Font", color = TextSecondary, style = MaterialTheme.typography.labelLarge)
                }
                DropdownMenu(
                    expanded = fontMenuExpanded,
                    onDismissRequest = { fontMenuExpanded = false },
                    containerColor = DialogSurface
                ) {
                    DropdownMenuItem(text = { Text("Sans-serif", color = TextPrimary) }, onClick = { applyFont("sans-serif"); fontMenuExpanded = false })
                    DropdownMenuItem(text = { Text("Serif", color = TextPrimary) }, onClick = { applyFont("serif"); fontMenuExpanded = false })
                    DropdownMenuItem(text = { Text("Monospace", color = TextPrimary) }, onClick = { applyFont("monospace"); fontMenuExpanded = false })
                }
            }

            ToolbarDivider()

            IconButton(onClick = { applyStyleSpan(Typeface.BOLD) }) {
                Icon(Icons.Rounded.FormatBold, "Bold", tint = TextSecondary)
            }
            IconButton(onClick = { applyStyleSpan(Typeface.ITALIC) }) {
                Icon(Icons.Rounded.FormatItalic, "Italic", tint = TextSecondary)
            }
            IconButton(onClick = { applyUnderline() }) {
                Icon(Icons.Rounded.FormatUnderlined, "Underline", tint = TextSecondary)
            }

            Box {
                IconButton(onClick = { textColorExpanded = true }) {
                    Icon(Icons.Rounded.FormatColorText, "Text color", tint = TextSecondary)
                }
                DropdownMenu(
                    expanded = textColorExpanded,
                    onDismissRequest = { textColorExpanded = false },
                    containerColor = DialogSurface
                ) {
                    ColorSwatchGrid(
                        colors = TEXT_COLORS,
                        onPick = {
                            applyTextColor(it)
                            textColorExpanded = false
                        }
                    )
                }
            }

            Box {
                IconButton(onClick = { highlightExpanded = true }) {
                    Icon(Icons.Rounded.Highlight, "Highlight color", tint = StarYellow)
                }
                DropdownMenu(
                    expanded = highlightExpanded,
                    onDismissRequest = { highlightExpanded = false },
                    containerColor = DialogSurface
                ) {
                    ColorSwatchGrid(
                        colors = HIGHLIGHT_COLORS,
                        onPick = {
                            applyHighlight(it)
                            highlightExpanded = false
                        }
                    )
                }
            }

            ToolbarDivider()

            IconButton(onClick = { applyAlignment(Layout.Alignment.ALIGN_NORMAL) }) {
                Icon(Icons.AutoMirrored.Rounded.FormatAlignLeft, "Align left", tint = TextSecondary)
            }
            IconButton(onClick = { applyAlignment(Layout.Alignment.ALIGN_CENTER) }) {
                Icon(Icons.Rounded.FormatAlignCenter, "Align center", tint = TextSecondary)
            }
            IconButton(onClick = { applyAlignment(Layout.Alignment.ALIGN_OPPOSITE) }) {
                Icon(Icons.AutoMirrored.Rounded.FormatAlignRight, "Align right", tint = TextSecondary)
            }

            ToolbarDivider()

            IconButton(onClick = { insertLinePrefix(numbered = false) }) {
                Icon(Icons.AutoMirrored.Rounded.FormatListBulleted, "Bulleted list", tint = TextSecondary)
            }
            IconButton(onClick = { insertLinePrefix(numbered = true) }) {
                Icon(Icons.Rounded.FormatListNumbered, "Numbered list", tint = TextSecondary)
            }
            IconButton(onClick = { insertDivider() }) {
                Icon(Icons.Rounded.HorizontalRule, "Insert divider", tint = TextSecondary)
            }
            IconButton(onClick = { clearFormatting() }) {
                Icon(Icons.Rounded.FormatClear, "Clear formatting", tint = TextSecondary)
            }
        }
        HorizontalDivider(color = DividerSubtle)

        if (!state.errorMessage.isNullOrBlank() && !state.missing) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DestructiveRed.copy(alpha = 0.14f))
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = state.errorMessage ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    color = DestructiveRed,
                    modifier = Modifier.weight(1f)
                )
                if (state.status == SaveStatus.ERROR) {
                    TextButton(onClick = viewModel::retrySave) {
                        Text("Retry", color = DocsBlue, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }

        // Body
        when {
            state.loading -> {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = DocsBlue)
                }
            }

            state.missing -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = state.errorMessage ?: "This document isn’t available",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(containerColor = DocsBlue, contentColor = DocsOnPrimary)
                    ) {
                        Text("Back to Library")
                    }
                }
            }

            else -> {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 12.dp, vertical = 16.dp),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Surface(
                        color = EditorPaper,
                        shape = RoundedCornerShape(4.dp),
                        tonalElevation = 2.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 816.dp)
                            .border(1.dp, DividerSubtle, RoundedCornerShape(4.dp))
                    ) {
                        val textArgb = TextPrimary.toArgb()
                        val hintArgb = TextMuted.toArgb()
                        val placeholderText = stringResource(R.string.editor_placeholder)
                        AndroidView(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 28.dp)
                                .testTag("editor_canvas"),
                            factory = { ctx ->
                                EditText(ctx).apply {
                                    background = null
                                    gravity = Gravity.TOP or Gravity.START
                                    minLines = 24
                                    setTextColor(textArgb)
                                    setHintTextColor(hintArgb)
                                    hint = placeholderText
                                    setTextSize(TypedValue.COMPLEX_UNIT_SP, 15.5f)
                                    setLineSpacing(0f, 1.55f)
                                    editTextRef = this
                                    addTextChangedListener(object : TextWatcher {
                                        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                                        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                                        override fun afterTextChanged(s: Editable?) {
                                            if (isInternalEdit) return
                                            emitSnapshot(this@apply, recordUndo = false)
                                        }
                                    })
                                }
                            },
                            update = { et ->
                                editTextRef = et
                                if (initializedForDoc != state.docId) {
                                    isInternalEdit = true
                                    et.setText(HtmlCompat.fromHtml(state.initialHtml, HtmlCompat.FROM_HTML_MODE_COMPACT))
                                    val snapshot = HtmlCompat.toHtml(et.text, HtmlCompat.TO_HTML_PARAGRAPH_LINES_CONSECUTIVE)
                                    undoStack.clear()
                                    redoStack.clear()
                                    undoStack.add(snapshot)
                                    initializedForDoc = state.docId
                                    isInternalEdit = false
                                }
                            }
                        )
                    }
                }
            }
        }

        // Bottom status footer
        HorizontalDivider(color = DividerSubtle)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .background(SurfaceElevated)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.editor_docs_label),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
            TextButton(
                onClick = { activeDialog = EditorDialogMode.WORD_COUNT },
                modifier = Modifier.testTag("editor_word_count_button")
            ) {
                Text(
                    text = "${state.wordCount} ${if (state.wordCount == 1) "word" else "words"}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
    }

    when (activeDialog) {
        EditorDialogMode.WORD_COUNT -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            containerColor = DialogSurface,
            titleContentColor = TextPrimary,
            title = { Text("Word count", style = MaterialTheme.typography.titleMedium) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatRow("Words", state.wordCount.toString())
                    HorizontalDivider(color = BorderMuted)
                    StatRow("Characters", state.charCount.toString())
                    HorizontalDivider(color = BorderMuted)
                    StatRow("Paragraphs", state.paragraphCount.toString())
                }
            },
            confirmButton = {
                Button(
                    onClick = { activeDialog = null },
                    colors = ButtonDefaults.buttonColors(containerColor = DocsBlue, contentColor = DocsOnPrimary)
                ) {
                    Text(stringResource(R.string.action_close))
                }
            }
        )

        EditorDialogMode.ABOUT -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            containerColor = DialogSurface,
            titleContentColor = TextPrimary,
            textContentColor = TextMuted,
            title = { Text(stringResource(R.string.editor_about_title), style = MaterialTheme.typography.titleMedium) },
            text = { Text(stringResource(R.string.editor_about_desc), style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                Button(
                    onClick = { activeDialog = null },
                    colors = ButtonDefaults.buttonColors(containerColor = DocsBlue, contentColor = DocsOnPrimary)
                ) {
                    Text(stringResource(R.string.action_close))
                }
            }
        )

        EditorDialogMode.ACCESS -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            containerColor = DialogSurface,
            titleContentColor = TextPrimary,
            textContentColor = TextMuted,
            title = { Text(stringResource(R.string.editor_share_title), style = MaterialTheme.typography.titleMedium) },
            text = { Text(stringResource(R.string.editor_share_desc), style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                Button(
                    onClick = { activeDialog = null },
                    colors = ButtonDefaults.buttonColors(containerColor = DocsBlue, contentColor = DocsOnPrimary)
                ) {
                    Text(stringResource(R.string.action_got_it))
                }
            }
        )

        EditorDialogMode.DELETE -> ConfirmDeleteDialog(
            title = "Delete “${state.title.ifBlank { "Untitled document" }}”?",
            description = "This document will be permanently deleted from your library.",
            onDismiss = { activeDialog = null },
            onConfirm = {
                activeDialog = null
                viewModel.deleteDocument(onDeleted)
            }
        )

        null -> Unit
    }
}

@Composable
private fun ToolbarDivider() {
    Box(
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .width(1.dp)
            .height(22.dp)
            .background(BorderMuted)
    )
}

@Composable
private fun ColorSwatchGrid(
    colors: List<Color>,
    onPick: (Color) -> Unit
) {
    Row(
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        colors.forEach { color ->
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(color)
                    .border(1.dp, Color.White.copy(alpha = 0.25f), CircleShape)
                    .clickable { onPick(color) }
            )
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, fontWeight = FontWeight.Medium)
    }
}

private fun shareText(context: Context, title: String, content: String, mimeType: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = mimeType
        putExtra(Intent.EXTRA_SUBJECT, title.ifBlank { "Untitled document" })
        putExtra(Intent.EXTRA_TEXT, content)
    }
    context.startActivity(Intent.createChooser(intent, "Export document"))
}

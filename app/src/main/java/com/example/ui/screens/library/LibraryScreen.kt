package com.example.ui.screens.library

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.UploadFile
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.DocTemplate
import com.example.data.DocTemplates
import com.example.data.StoryDocument
import com.example.ui.components.ConfirmDeleteDialog
import com.example.ui.components.WaveWeaverLogo
import com.example.ui.theme.BorderMuted
import com.example.ui.theme.DestructiveRed
import com.example.ui.theme.DialogSurface
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.DocsBackground
import com.example.ui.theme.DocsBlue
import com.example.ui.theme.DocsOnPrimary
import com.example.ui.theme.IconMuted
import com.example.ui.theme.StarYellow
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LibraryScreen(
    viewModel: LibraryViewModel,
    onOpenEditor: (String) -> Unit,
    onOpenStoryInfo: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var showImportDialog by remember { mutableStateOf(false) }
    var renamingDoc by remember { mutableStateOf<StoryDocument?>(null) }
    var deletingDoc by remember { mutableStateOf<StoryDocument?>(null) }

    val filePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            viewModel.importFile(context, uri) { newId ->
                showImportDialog = false
                onOpenEditor(newId)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DocsBackground)
    ) {
        // Top Docs bar with search and Import
        Surface(
            color = DocsBackground,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    WaveWeaverLogo(size = 24.dp)

                    OutlinedTextField(
                        value = state.query,
                        onValueChange = viewModel::setQuery,
                        placeholder = {
                            Text(
                                text = stringResource(R.string.library_search_hint),
                                color = TextMuted,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        leadingIcon = {
                            Icon(Icons.Rounded.Search, contentDescription = null, tint = TextMuted)
                        },
                        trailingIcon = {
                            if (state.query.isNotEmpty()) {
                                IconButton(onClick = { viewModel.setQuery("") }) {
                                    Icon(Icons.Rounded.Close, contentDescription = "Clear search", tint = TextMuted)
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(50),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = DocsBlue,
                            unfocusedBorderColor = BorderMuted,
                            focusedContainerColor = SurfaceElevated,
                            unfocusedContainerColor = SurfaceElevated,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            cursorColor = DocsBlue
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("library_search_input")
                    )

                    IconButton(
                        onClick = {
                            viewModel.clearImportError()
                            showImportDialog = true
                        },
                        modifier = Modifier.testTag("library_import_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.UploadFile,
                            contentDescription = stringResource(R.string.action_import),
                            tint = DocsBlue
                        )
                    }
                }
                HorizontalDivider(color = DividerSubtle)
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 960.dp),
                contentPadding = PaddingValues(bottom = 96.dp)
            ) {
                item(key = "templates_header") {
                    Text(
                        text = stringResource(R.string.library_start_new),
                        style = MaterialTheme.typography.titleSmall,
                        color = TextPrimary,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 12.dp)
                    )
                }

                item(key = "templates_strip") {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(items = DocTemplates.all, key = { it.id }) { template ->
                            TemplateCard(
                                template = template,
                                onClick = {
                                    viewModel.createFromTemplate(template, onOpenEditor)
                                }
                            )
                        }
                    }
                }

                item(key = "docs_filter_bar") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, top = 26.dp, bottom = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = when {
                                state.query.isNotBlank() -> stringResource(R.string.library_search_results)
                                state.filter == LibraryFilter.STARRED -> stringResource(R.string.library_starred_docs)
                                else -> stringResource(R.string.library_recent_docs)
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )

                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(SurfaceElevated)
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FilterPill(
                                label = stringResource(R.string.library_filter_all),
                                active = state.filter == LibraryFilter.ALL,
                                onClick = { viewModel.setFilter(LibraryFilter.ALL) },
                                tag = "filter_all_chip"
                            )
                            FilterPill(
                                label = stringResource(R.string.library_filter_starred),
                                active = state.filter == LibraryFilter.STARRED,
                                onClick = { viewModel.setFilter(LibraryFilter.STARRED) },
                                tag = "filter_starred_chip"
                            )
                        }
                    }
                }

                if (!state.errorMessage.isNullOrBlank()) {
                    item(key = "library_error") {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(DestructiveRed.copy(alpha = 0.14f))
                                .border(1.dp, DestructiveRed.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                                .padding(start = 12.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = state.errorMessage ?: "",
                                style = MaterialTheme.typography.bodySmall,
                                color = DestructiveRed,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = viewModel::clearError) {
                                Icon(Icons.Rounded.Close, contentDescription = "Dismiss error", tint = DestructiveRed)
                            }
                        }
                    }
                }

                if (state.loading) {
                    item(key = "loading_state") {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = DocsBlue)
                        }
                    }
                } else if (state.documents.isEmpty()) {
                    item(key = "empty_state") {
                        LibraryEmptyState(
                            label = if (state.query.isNotBlank()) {
                                stringResource(R.string.library_empty_search)
                            } else {
                                stringResource(R.string.library_empty_default)
                            },
                            onCreateBlank = {
                                viewModel.createFromTemplate(DocTemplates.all.first(), onOpenEditor)
                            }
                        )
                    }
                } else {
                    items(items = state.documents, key = { it.id }) { doc ->
                        DocumentListRow(
                            doc = doc,
                            onOpen = { onOpenEditor(doc.id) },
                            onOpenStoryInfo = { onOpenStoryInfo(doc.id) },
                            onToggleStar = { viewModel.toggleStar(doc) },
                            onRename = { renamingDoc = doc },
                            onDelete = { deletingDoc = doc }
                        )
                    }
                }
            }
        }
    }

    if (showImportDialog) {
        ImportDocumentDialog(
            busy = state.importing,
            error = state.importError,
            onBrowse = { filePicker.launch(arrayOf("*/*")) },
            onDismiss = {
                if (!state.importing) {
                    viewModel.clearImportError()
                    showImportDialog = false
                }
            }
        )
    }

    renamingDoc?.let { doc ->
        RenameDocDialog(
            currentTitle = doc.title,
            onDismiss = { renamingDoc = null },
            onConfirm = { newTitle ->
                viewModel.renameDocument(doc.id, newTitle)
                renamingDoc = null
            }
        )
    }

    deletingDoc?.let { doc ->
        ConfirmDeleteDialog(
            title = "Remove “${doc.title.ifBlank { "Untitled document" }}”?",
            description = "This document will be permanently deleted.",
            confirmLabel = stringResource(R.string.action_remove),
            onDismiss = { deletingDoc = null },
            onConfirm = {
                viewModel.deleteDocument(doc.id)
                deletingDoc = null
            }
        )
    }
}

@Composable
private fun TemplateCard(
    template: DocTemplate,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(126.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .testTag("template_card_${template.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(146.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SurfaceElevated)
                .border(1.dp, BorderMuted, RoundedCornerShape(10.dp))
                .padding(10.dp)
        ) {
            if (template.previewLineWidths.isEmpty()) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .align(Alignment.Center)
                        .clip(CircleShape)
                        .background(DialogSurface)
                        .border(1.dp, BorderMuted, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, tint = DocsBlue, modifier = Modifier.size(26.dp))
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(4.dp))
                        .background(DialogSurface)
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.66f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(DocsBlue.copy(alpha = 0.8f))
                    )
                    template.previewLineWidths.forEach { frac ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(frac)
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(IconMuted)
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Description,
                contentDescription = null,
                tint = DocsBlue,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = template.label,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun FilterPill(
    label: String,
    active: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (active) DocsBlue else SurfaceElevated,
        modifier = Modifier
            .height(34.dp)
            .testTag(tag)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 14.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (active) DocsOnPrimary else TextSecondary
            )
        }
    }
}

@Composable
private fun DocumentListRow(
    doc: StoryDocument,
    onOpen: () -> Unit,
    onOpenStoryInfo: () -> Unit,
    onToggleStar: () -> Unit,
    onRename: () -> Unit,
    onDelete: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val dateFormatter = remember { SimpleDateFormat("MMM d, yyyy", Locale.getDefault()) }
    val formattedDate = remember(doc.lastOpened) {
        doc.lastOpened?.toDate()?.let { dateFormatter.format(it) } ?: "Just now"
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 2.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onOpen)
            .padding(start = 10.dp, end = 4.dp, top = 8.dp, bottom = 8.dp)
            .testTag("doc_row_${doc.id}"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(DialogSurface),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Description,
                contentDescription = null,
                tint = DocsBlue,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = doc.title.ifBlank { "Untitled document" },
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                if (doc.published) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(DocsBlue.copy(alpha = 0.16f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "Published",
                            style = MaterialTheme.typography.labelSmall,
                            color = DocsBlue
                        )
                    }
                }
            }
            Text(
                text = "$formattedDate · ${doc.wordCount} ${if (doc.wordCount == 1) "word" else "words"}",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }

        IconButton(
            onClick = onToggleStar,
            modifier = Modifier.testTag("star_doc_${doc.id}")
        ) {
            Icon(
                imageVector = if (doc.starred) Icons.Rounded.Star else Icons.Outlined.StarOutline,
                contentDescription = stringResource(R.string.cd_star),
                tint = if (doc.starred) StarYellow else TextMuted
            )
        }

        Box {
            IconButton(
                onClick = { menuExpanded = true },
                modifier = Modifier.testTag("more_doc_${doc.id}")
            ) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = stringResource(R.string.cd_more_actions),
                    tint = TextSecondary
                )
            }
            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false },
                containerColor = DialogSurface
            ) {
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.action_open_editor), color = TextPrimary) },
                    leadingIcon = { Icon(Icons.Rounded.Edit, null, tint = TextSecondary) },
                    onClick = {
                        menuExpanded = false
                        onOpen()
                    }
                )
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.action_story_info), color = TextPrimary) },
                    leadingIcon = { Icon(Icons.Rounded.Info, null, tint = TextSecondary) },
                    onClick = {
                        menuExpanded = false
                        onOpenStoryInfo()
                    }
                )
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.action_rename), color = TextPrimary) },
                    leadingIcon = { Icon(Icons.Rounded.Edit, null, tint = TextSecondary) },
                    onClick = {
                        menuExpanded = false
                        onRename()
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text(
                            if (doc.starred) "Remove from starred" else "Add to starred",
                            color = TextPrimary
                        )
                    },
                    leadingIcon = { Icon(Icons.Rounded.Star, null, tint = if (doc.starred) StarYellow else TextSecondary) },
                    onClick = {
                        menuExpanded = false
                        onToggleStar()
                    }
                )
                HorizontalDivider(color = BorderMuted)
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.action_remove), color = DestructiveRed) },
                    leadingIcon = { Icon(Icons.Rounded.Delete, null, tint = DestructiveRed) },
                    onClick = {
                        menuExpanded = false
                        onDelete()
                    }
                )
            }
        }
    }
}

@Composable
private fun LibraryEmptyState(
    label: String,
    onCreateBlank: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 20.dp)
            .border(1.dp, BorderMuted, RoundedCornerShape(12.dp))
            .padding(horizontal = 24.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.Description,
            contentDescription = null,
            tint = IconMuted,
            modifier = Modifier.size(44.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )
        Text(
            text = stringResource(R.string.library_empty_tip),
            style = MaterialTheme.typography.bodySmall,
            color = TextMuted,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(6.dp))
        Button(
            onClick = onCreateBlank,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = DocsBlue,
                contentColor = DocsOnPrimary
            ),
            modifier = Modifier.testTag("empty_create_blank_button")
        ) {
            Text(stringResource(R.string.action_blank_document))
        }
    }
}

@Composable
private fun ImportDocumentDialog(
    busy: Boolean,
    error: String?,
    onBrowse: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DialogSurface,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = { Text(stringResource(R.string.import_dialog_title), style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = stringResource(R.string.import_dialog_desc),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderMuted, RoundedCornerShape(10.dp))
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (busy) {
                        CircularProgressIndicator(color = DocsBlue, modifier = Modifier.size(28.dp))
                        Text("Reading document…", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                    } else {
                        Icon(Icons.Rounded.UploadFile, contentDescription = null, tint = DocsBlue, modifier = Modifier.size(32.dp))
                        Button(
                            onClick = onBrowse,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DocsBlue,
                                contentColor = DocsOnPrimary
                            ),
                            modifier = Modifier.testTag("import_browse_button")
                        ) {
                            Text("Browse files")
                        }
                    }
                }
                Text(
                    text = stringResource(R.string.import_drm_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
                if (!error.isNullOrBlank()) {
                    Text(
                        text = error,
                        style = MaterialTheme.typography.bodySmall,
                        color = DestructiveRed
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss, enabled = !busy) {
                Text(stringResource(R.string.action_close), color = TextSecondary)
            }
        }
    )
}

@Composable
private fun RenameDocDialog(
    currentTitle: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var draft by remember(currentTitle) { mutableStateOf(currentTitle) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DialogSurface,
        titleContentColor = TextPrimary,
        title = { Text("Rename document", style = MaterialTheme.typography.titleMedium) },
        text = {
            OutlinedTextField(
                value = draft,
                onValueChange = { draft = it },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = DocsBlue,
                    unfocusedBorderColor = BorderMuted,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    cursorColor = DocsBlue,
                    focusedContainerColor = SurfaceElevated,
                    unfocusedContainerColor = SurfaceElevated
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("rename_doc_input")
            )
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel), color = TextSecondary)
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(draft) },
                enabled = draft.trim().isNotEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DocsBlue,
                    contentColor = DocsOnPrimary
                ),
                modifier = Modifier.testTag("confirm_rename_button")
            ) {
                Text(stringResource(R.string.action_save))
            }
        }
    )
}

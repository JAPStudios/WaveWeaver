package com.example.ui.screens.story

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.R
import com.example.data.DocTemplates
import com.example.ui.components.ConfirmDeleteDialog
import com.example.ui.theme.BorderMuted
import com.example.ui.theme.DestructiveRed
import com.example.ui.theme.DialogSurface
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.DocsBackground
import com.example.ui.theme.DocsBlue
import com.example.ui.theme.DocsOnPrimary
import com.example.ui.theme.IconMuted
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryInfoScreen(
    viewModel: StoryInfoViewModel,
    onBack: () -> Unit,
    onOpenEditor: (String) -> Unit,
    onDeleted: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    var showCoverDialog by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var languageExpanded by remember { mutableStateOf(false) }
    var typeExpanded by remember { mutableStateOf(false) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            viewModel.importCoverFromGallery(context, uri)
            showCoverDialog = false
        }
    }

    LaunchedEffect(state.savedMessage) {
        val msg = state.savedMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearMessage()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DocsBackground)
            .navigationBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Surface(color = DocsBackground, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .statusBarsPadding()
                            .height(56.dp)
                            .padding(horizontal = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("story_info_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(R.string.cd_back),
                                tint = TextSecondary
                            )
                        }
                        Text(
                            text = if (state.storyId == null) "Add Story Info" else "Story Info",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        if (state.storyId != null) {
                            IconButton(
                                onClick = { showDeleteConfirm = true },
                                modifier = Modifier.testTag("story_info_delete_button")
                            ) {
                                Icon(Icons.Rounded.Delete, contentDescription = "Delete story", tint = TextMuted)
                            }
                            IconButton(
                                onClick = { state.storyId?.let(onOpenEditor) },
                                modifier = Modifier.testTag("story_info_open_editor_button")
                            ) {
                                Icon(Icons.Rounded.Edit, contentDescription = "Open editor", tint = DocsBlue)
                            }
                        }
                        Button(
                            onClick = { viewModel.save() },
                            enabled = !state.saving,
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DocsBlue,
                                contentColor = DocsOnPrimary
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                            modifier = Modifier
                                .padding(end = 6.dp)
                                .testTag("story_info_save_button")
                        ) {
                            Text(if (state.saving) "Saving…" else stringResource(R.string.action_save))
                        }
                    }
                    HorizontalDivider(color = DividerSubtle)
                }
            }

            if (state.loading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = DocsBlue)
                }
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 720.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Cover picker row
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(88.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(SurfaceElevated)
                                    .border(1.dp, BorderMuted, RoundedCornerShape(8.dp))
                                    .clickable { showCoverDialog = true }
                                    .testTag("story_cover_button"),
                                contentAlignment = Alignment.Center
                            ) {
                                if (state.coverUrl.isNotBlank()) {
                                    AsyncImage(
                                        model = state.coverUrl,
                                        contentDescription = "Story cover",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                } else {
                                    Icon(Icons.Rounded.Add, contentDescription = stringResource(R.string.cd_add_cover), tint = TextMuted)
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                TextButton(
                                    onClick = { showCoverDialog = true },
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text(
                                        text = if (state.coverUrl.isNotBlank()) "Change cover" else "Add a cover",
                                        color = TextPrimary,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                                if (state.coverUrl.isNotBlank()) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .clickable { viewModel.updateField { it.copy(coverUrl = "") } }
                                            .padding(vertical = 4.dp)
                                    ) {
                                        Icon(Icons.Rounded.Close, contentDescription = null, tint = DestructiveRed, modifier = Modifier.size(14.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Remove", style = MaterialTheme.typography.bodySmall, color = TextMuted)
                                    }
                                } else {
                                    Text(
                                        text = "Pick from photos or paste an image link.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextMuted
                                    )
                                }
                            }
                        }

                        HorizontalDivider(color = DividerSubtle)

                        // Fields
                        StoryFieldText(
                            label = "Story Title",
                            required = true,
                            value = state.title,
                            placeholder = "Default Title - Write Your Own",
                            onValueChange = { v -> viewModel.updateField { it.copy(title = v) } },
                            tag = "story_title_input"
                        )

                        StoryFieldText(
                            label = "Story Description",
                            required = true,
                            value = state.description,
                            placeholder = "What is your story about?",
                            singleLine = false,
                            onValueChange = { v -> viewModel.updateField { it.copy(description = v) } },
                            tag = "story_description_input"
                        )

                        // Language Dropdown
                        ExposedDropdownMenuBox(
                            expanded = languageExpanded,
                            onExpandedChange = { languageExpanded = it }
                        ) {
                            OutlinedTextField(
                                value = state.language,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Language") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = languageExpanded) },
                                colors = storyFieldColors(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .testTag("story_language_dropdown")
                            )
                            ExposedDropdownMenu(
                                expanded = languageExpanded,
                                onDismissRequest = { languageExpanded = false },
                                containerColor = DialogSurface
                            ) {
                                DocTemplates.languages.forEach { lang ->
                                    DropdownMenuItem(
                                        text = { Text(lang, color = TextPrimary) },
                                        onClick = {
                                            viewModel.updateField { it.copy(language = lang) }
                                            languageExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        // Story Type Dropdown
                        ExposedDropdownMenuBox(
                            expanded = typeExpanded,
                            onExpandedChange = { typeExpanded = it }
                        ) {
                            OutlinedTextField(
                                value = state.storyType.ifBlank { "Choose a type" },
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Story type *") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = typeExpanded) },
                                colors = storyFieldColors(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .testTag("story_type_dropdown")
                            )
                            ExposedDropdownMenu(
                                expanded = typeExpanded,
                                onDismissRequest = { typeExpanded = false },
                                containerColor = DialogSurface
                            ) {
                                DocTemplates.storyTypes.forEach { type ->
                                    DropdownMenuItem(
                                        text = { Text(type, color = TextPrimary) },
                                        onClick = {
                                            viewModel.updateField { it.copy(storyType = type) }
                                            typeExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        StoryFieldText(
                            label = "Tags",
                            required = true,
                            value = state.tags,
                            placeholder = "Add tags separated by commas",
                            onValueChange = { v -> viewModel.updateField { it.copy(tags = v) } },
                            tag = "story_tags_input"
                        )

                        StoryFieldText(
                            label = "Copyright",
                            required = false,
                            value = state.copyright,
                            placeholder = "All Rights Reserved",
                            onValueChange = { v -> viewModel.updateField { it.copy(copyright = v) } },
                            tag = "story_copyright_input"
                        )

                        HorizontalDivider(color = DividerSubtle)

                        // Toggles
                        StoryToggleRow(
                            title = stringResource(R.string.story_mature_title),
                            description = stringResource(R.string.story_mature_desc),
                            checked = state.mature,
                            onCheckedChange = { c -> viewModel.updateField { it.copy(mature = c) } },
                            tag = "story_mature_toggle"
                        )
                        HorizontalDivider(color = DividerSubtle)
                        StoryToggleRow(
                            title = stringResource(R.string.story_completed_title),
                            description = null,
                            checked = state.completed,
                            onCheckedChange = { c -> viewModel.updateField { it.copy(completed = c) } },
                            tag = "story_completed_toggle"
                        )
                        HorizontalDivider(color = DividerSubtle)
                        StoryToggleRow(
                            title = stringResource(R.string.story_published_title),
                            description = stringResource(R.string.story_published_desc),
                            checked = state.published,
                            onCheckedChange = { c -> viewModel.updateField { it.copy(published = c) } },
                            tag = "story_published_toggle"
                        )

                        HorizontalDivider(color = DividerSubtle)

                        // Table of Contents
                        Text(
                            text = stringResource(R.string.story_toc_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            state.parts.forEachIndexed { index, part ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    OutlinedTextField(
                                        value = part.title,
                                        onValueChange = { viewModel.renamePart(index, it) },
                                        label = { Text("Part ${index + 1}") },
                                        singleLine = true,
                                        colors = storyFieldColors(),
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = { viewModel.removePart(index) },
                                        modifier = Modifier.testTag("remove_part_$index")
                                    ) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Remove part", tint = TextMuted)
                                    }
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = viewModel::addPart,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("add_part_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, tint = DocsBlue)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.story_add_part),
                                color = DocsBlue,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        if (!state.error.isNullOrBlank()) {
                            Text(
                                text = state.error ?: "",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DestructiveRed
                            )
                        }

                        Spacer(Modifier.height(32.dp))
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        )
    }

    if (showCoverDialog) {
        CoverPickerDialog(
            initialUrl = if (state.coverUrl.startsWith("http")) state.coverUrl else "",
            onPickPhoto = {
                photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            },
            onApplyUrl = { url ->
                viewModel.updateField { it.copy(coverUrl = url.trim()) }
                showCoverDialog = false
            },
            onDismiss = { showCoverDialog = false }
        )
    }

    if (showDeleteConfirm) {
        ConfirmDeleteDialog(
            title = "Delete “${state.title.ifBlank { "Untitled story" }}”?",
            description = "This story will be permanently deleted from your library.",
            onDismiss = { showDeleteConfirm = false },
            onConfirm = {
                showDeleteConfirm = false
                viewModel.deleteStory(onDeleted)
            }
        )
    }
}

@Composable
private fun StoryFieldText(
    label: String,
    required: Boolean,
    value: String,
    placeholder: String,
    singleLine: Boolean = true,
    onValueChange: (String) -> Unit,
    tag: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(if (required) "$label *" else label) },
        placeholder = { Text(placeholder, color = IconMuted) },
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 3,
        colors = storyFieldColors(),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(tag)
    )
}

@Composable
private fun storyFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = DocsBlue,
    unfocusedBorderColor = BorderMuted,
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    focusedLabelColor = DocsBlue,
    unfocusedLabelColor = TextMuted,
    cursorColor = DocsBlue,
    focusedContainerColor = SurfaceElevated,
    unfocusedContainerColor = SurfaceElevated
)

@Composable
private fun StoryToggleRow(
    title: String,
    description: String?,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary
            )
            if (!description.isNullOrBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = TextPrimary,
                checkedTrackColor = DocsBlue,
                uncheckedThumbColor = TextPrimary,
                uncheckedTrackColor = IconMuted
            ),
            modifier = Modifier.testTag(tag)
        )
    }
}

@Composable
private fun CoverPickerDialog(
    initialUrl: String,
    onPickPhoto: () -> Unit,
    onApplyUrl: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var urlDraft by remember(initialUrl) { mutableStateOf(initialUrl) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DialogSurface,
        titleContentColor = TextPrimary,
        title = { Text("Add a cover", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                OutlinedButton(
                    onClick = onPickPhoto,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("pick_cover_photo_button")
                ) {
                    Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, tint = DocsBlue)
                    Spacer(Modifier.width(8.dp))
                    Text("Choose from device photos", color = DocsBlue)
                }
                HorizontalDivider(color = BorderMuted)
                OutlinedTextField(
                    value = urlDraft,
                    onValueChange = { urlDraft = it },
                    label = { Text("Or paste image URL") },
                    placeholder = { Text("https://example.com/cover.jpg", color = IconMuted) },
                    singleLine = true,
                    colors = storyFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel), color = TextSecondary)
            }
        },
        confirmButton = {
            Button(
                onClick = { onApplyUrl(urlDraft) },
                enabled = urlDraft.trim().isNotEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DocsBlue,
                    contentColor = DocsOnPrimary
                )
            ) {
                Text("Use link")
            }
        }
    )
}

package com.example.ui.screens.story

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AuthorPreferences
import com.example.data.DocumentRepository
import com.example.data.StoryPart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class StoryInfoUiState(
    val storyId: String? = null,
    val title: String = "",
    val description: String = "",
    val language: String = "English",
    val storyType: String = "",
    val tags: String = "",
    val copyright: String = "All Rights Reserved",
    val mature: Boolean = false,
    val completed: Boolean = false,
    val published: Boolean = false,
    val coverUrl: String = "",
    val parts: List<StoryPart> = listOf(StoryPart("Untitled Story Part", isoNow())),
    val loading: Boolean = false,
    val saving: Boolean = false,
    val error: String? = null,
    val savedMessage: String? = null
)

private fun isoNow(): String {
    return SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).format(Date())
}

class StoryInfoViewModel(
    private val initialDocId: String?,
    private val repository: DocumentRepository,
    private val authorPreferences: AuthorPreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow(StoryInfoUiState(storyId = initialDocId, loading = initialDocId != null))
    val uiState: StateFlow<StoryInfoUiState> = _uiState.asStateFlow()

    init {
        if (initialDocId != null) {
            viewModelScope.launch {
                val doc = repository.getDocument(initialDocId)
                if (doc != null) {
                    val decodedParts = repository.decodeParts(doc.partsJson)
                    _uiState.value = StoryInfoUiState(
                        storyId = doc.id,
                        title = doc.title,
                        description = doc.description,
                        language = doc.language.ifBlank { "English" },
                        storyType = doc.storyType,
                        tags = doc.tags,
                        copyright = doc.copyright.ifBlank { "All Rights Reserved" },
                        mature = doc.mature,
                        completed = doc.completed,
                        published = doc.published,
                        coverUrl = doc.coverUrl,
                        parts = decodedParts.ifEmpty { listOf(StoryPart("Untitled Story Part", isoNow())) },
                        loading = false
                    )
                } else {
                    _uiState.update { it.copy(loading = false, error = "This story could not be loaded.") }
                }
            }
        }
    }

    fun updateField(transform: (StoryInfoUiState) -> StoryInfoUiState) {
        _uiState.update { transform(it).copy(error = null, savedMessage = null) }
    }

    fun addPart() {
        _uiState.update { state ->
            state.copy(
                parts = state.parts + StoryPart("Untitled Story Part", isoNow()),
                savedMessage = null
            )
        }
    }

    fun renamePart(index: Int, newTitle: String) {
        _uiState.update { state ->
            val updated = state.parts.mapIndexed { i, part ->
                if (i == index) part.copy(title = newTitle, updatedAt = isoNow()) else part
            }
            state.copy(parts = updated, savedMessage = null)
        }
    }

    fun removePart(index: Int) {
        _uiState.update { state ->
            state.copy(parts = state.parts.filterIndexed { i, _ -> i != index }, savedMessage = null)
        }
    }

    fun importCoverFromGallery(context: Context, uri: Uri) {
        viewModelScope.launch {
            val savedPath = withContext(Dispatchers.IO) {
                runCatching {
                    val dir = File(context.filesDir, "covers").apply { mkdirs() }
                    val target = File(dir, "cover_${UUID.randomUUID()}.jpg")
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        target.outputStream().use { output -> input.copyTo(output) }
                    }
                    Uri.fromFile(target).toString()
                }.getOrNull()
            }
            if (savedPath != null) {
                updateField { it.copy(coverUrl = savedPath) }
            } else {
                _uiState.update { it.copy(error = "Could not load selected cover image.") }
            }
        }
    }

    fun save(onSaved: ((String) -> Unit)? = null) {
        val current = _uiState.value
        val trimmedTitle = current.title.trim()
        if (trimmedTitle.isEmpty()) {
            _uiState.update { it.copy(error = "Give your story a title before saving.") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(saving = true, error = null, savedMessage = null) }
            val profile = authorPreferences.profile.first()
            val saved = repository.saveStoryInfo(
                existingId = current.storyId,
                title = trimmedTitle,
                description = current.description.trim(),
                language = current.language,
                storyType = current.storyType,
                tags = current.tags.trim(),
                copyright = current.copyright.trim().ifBlank { "All Rights Reserved" },
                mature = current.mature,
                completed = current.completed,
                published = current.published,
                coverUrl = current.coverUrl.trim(),
                authorName = profile.displayName.ifBlank { profile.email }.ifBlank { "WaveWeaver author" },
                parts = current.parts
            )
            _uiState.update {
                it.copy(
                    storyId = saved.id,
                    saving = false,
                    savedMessage = "Story info saved"
                )
            }
            onSaved?.invoke(saved.id)
        }
    }

    fun deleteStory(onDeleted: () -> Unit) {
        val id = _uiState.value.storyId ?: return
        viewModelScope.launch {
            repository.delete(id)
            onDeleted()
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(savedMessage = null) }
    }

    class Factory(
        private val docId: String?,
        private val repository: DocumentRepository,
        private val authorPreferences: AuthorPreferences
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return StoryInfoViewModel(docId, repository, authorPreferences) as T
        }
    }
}

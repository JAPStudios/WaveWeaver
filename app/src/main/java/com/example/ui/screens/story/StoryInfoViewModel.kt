package com.example.ui.screens.story

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DocumentRepository
import com.example.data.StoryPart
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
    private val repository: DocumentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StoryInfoUiState(storyId = initialDocId, loading = initialDocId != null))
    val uiState: StateFlow<StoryInfoUiState> = _uiState.asStateFlow()

    init {
        if (initialDocId != null) {
            viewModelScope.launch {
                repository.getDocument(initialDocId)
                    .onSuccess { doc ->
                        if (doc != null) {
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
                                parts = doc.parts.ifEmpty { listOf(StoryPart("Untitled Story Part", isoNow())) },
                                loading = false
                            )
                        } else {
                            _uiState.update { it.copy(loading = false, error = "This story could not be found.") }
                        }
                    }
                    .onFailure { err ->
                        _uiState.update {
                            it.copy(
                                loading = false,
                                error = err.localizedMessage ?: "This story could not be loaded."
                            )
                        }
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

    fun save(onSaved: ((String) -> Unit)? = null) {
        val current = _uiState.value
        val trimmedTitle = current.title.trim()
        if (trimmedTitle.isEmpty()) {
            _uiState.update { it.copy(error = "Give your story a title before saving.") }
            return
        }
        val trimmedCover = current.coverUrl.trim()
        if (trimmedCover.isNotEmpty() && !trimmedCover.startsWith("https://")) {
            _uiState.update { it.copy(error = "Cover URL must start with https:// so readers online can view it.") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(saving = true, error = null, savedMessage = null) }
            val user = Firebase.auth.currentUser
            val authorName = user?.displayName?.takeIf { it.isNotBlank() }
                ?: user?.email?.takeIf { it.isNotBlank() }
                ?: "WaveWeaver author"
            repository.saveStoryInfo(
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
                coverUrl = trimmedCover,
                authorName = authorName,
                parts = current.parts
            ).onSuccess { savedId ->
                val message = if (current.published) "Published online to WaveWeaver" else "Story info saved to cloud"
                _uiState.update {
                    it.copy(
                        storyId = savedId,
                        saving = false,
                        savedMessage = message
                    )
                }
                onSaved?.invoke(savedId)
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        saving = false,
                        error = err.localizedMessage ?: "Could not save story info."
                    )
                }
            }
        }
    }

    fun deleteStory(onDeleted: () -> Unit) {
        val id = _uiState.value.storyId ?: return
        viewModelScope.launch {
            repository.delete(id)
                .onSuccess { onDeleted() }
                .onFailure { err ->
                    _uiState.update {
                        it.copy(error = err.localizedMessage ?: "Could not delete story.")
                    }
                }
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(savedMessage = null) }
    }

    class Factory(
        private val docId: String?,
        private val repository: DocumentRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return StoryInfoViewModel(docId, repository) as T
        }
    }
}

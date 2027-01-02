package com.example.ui.screens.read

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DocumentRepository
import com.example.data.LiteratureCatalog
import com.example.data.StoryPart
import com.example.data.WorkItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ReadUiState {
    data object Loading : ReadUiState
    data class Classic(val work: WorkItem) : ReadUiState
    data class UserStory(
        val work: WorkItem,
        val ownerId: String,
        val htmlContent: String,
        val completed: Boolean,
        val storyType: String,
        val parts: List<StoryPart>
    ) : ReadUiState
    data class Error(val message: String) : ReadUiState
    data object NotFound : ReadUiState
}

class ReadViewModel(
    private val workId: String,
    private val repository: DocumentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ReadUiState>(ReadUiState.Loading)
    val uiState: StateFlow<ReadUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        val classic = LiteratureCatalog.findClassic(workId)
        if (classic != null) {
            _uiState.value = ReadUiState.Classic(classic)
            return
        }
        _uiState.value = ReadUiState.Loading
        viewModelScope.launch {
            repository.getDocument(workId)
                .onSuccess { doc ->
                    _uiState.value = if (doc != null) {
                        ReadUiState.UserStory(
                            work = WorkItem(
                                id = doc.id,
                                title = doc.title.ifBlank { "Untitled story" },
                                author = doc.authorName.ifBlank { "WaveWeaver author" },
                                blurb = doc.description,
                                genres = listOfNotNull(doc.storyType.takeIf { it.isNotBlank() }),
                                paletteStart = Color(0xFF2F3A4A),
                                paletteEnd = Color(0xFF0E1116),
                                coverUrl = doc.coverUrl,
                                isClassic = false
                            ),
                            ownerId = doc.userId,
                            htmlContent = doc.content,
                            completed = doc.completed,
                            storyType = doc.storyType,
                            parts = doc.parts
                        )
                    } else {
                        ReadUiState.NotFound
                    }
                }
                .onFailure { err ->
                    _uiState.value = ReadUiState.Error(
                        err.localizedMessage ?: "Could not load this story right now."
                    )
                }
        }
    }

    class Factory(
        private val workId: String,
        private val repository: DocumentRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ReadViewModel(workId, repository) as T
        }
    }
}

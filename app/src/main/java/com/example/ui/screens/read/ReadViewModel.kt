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
        val htmlContent: String,
        val completed: Boolean,
        val storyType: String,
        val parts: List<StoryPart>
    ) : ReadUiState
    data object NotFound : ReadUiState
}

class ReadViewModel(
    private val workId: String,
    private val repository: DocumentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ReadUiState>(ReadUiState.Loading)
    val uiState: StateFlow<ReadUiState> = _uiState.asStateFlow()

    init {
        val classic = LiteratureCatalog.findClassic(workId)
        if (classic != null) {
            _uiState.value = ReadUiState.Classic(classic)
        } else {
            viewModelScope.launch {
                val doc = repository.getDocument(workId)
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
                        htmlContent = doc.content,
                        completed = doc.completed,
                        storyType = doc.storyType,
                        parts = repository.decodeParts(doc.partsJson)
                    )
                } else {
                    ReadUiState.NotFound
                }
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

package com.example.ui.screens.home

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DocumentRepository
import com.example.data.LiteratureCatalog
import com.example.data.StoryDocument
import com.example.data.WorkItem
import com.example.data.WorkShelf
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val featured: WorkItem = LiteratureCatalog.featured,
    val shelves: List<WorkShelf> = LiteratureCatalog.classicShelves,
    val publishedError: String? = null
)

class HomeViewModel(
    private val repository: DocumentRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = repository.observePublished()
        .map { publishedDocs ->
            Result.success(publishedDocs)
        }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            emit(Result.failure<List<StoryDocument>>(firestoreError ?: error))
        }
        .map { result ->
            val publishedDocs = result.getOrDefault(emptyList())
            val errorMsg = result.exceptionOrNull()?.let {
                "Could not load published community stories right now."
            }
            val publishedShelf = if (publishedDocs.isNotEmpty()) {
                WorkShelf(
                    id = "waveweaver-stories",
                    label = "Published on WaveWeaver",
                    works = publishedDocs.map { doc ->
                        WorkItem(
                            id = doc.id,
                            title = doc.title.ifBlank { "Untitled story" },
                            author = doc.authorName.ifBlank { "WaveWeaver author" },
                            genres = listOfNotNull(doc.storyType.takeIf { it.isNotBlank() }),
                            blurb = doc.description,
                            paletteStart = Color(0xFF2F3A4A),
                            paletteEnd = Color(0xFF0E1116),
                            coverUrl = doc.coverUrl,
                            isClassic = false
                        )
                    }
                )
            } else null

            val allShelves = buildList {
                if (publishedShelf != null) add(publishedShelf)
                addAll(LiteratureCatalog.classicShelves)
            }

            HomeUiState(
                featured = LiteratureCatalog.featured,
                shelves = allShelves,
                publishedError = errorMsg
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState()
        )

    class Factory(
        private val repository: DocumentRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(repository) as T
        }
    }
}

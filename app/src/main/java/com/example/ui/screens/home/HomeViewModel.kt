package com.example.ui.screens.home

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AuthorPreferences
import com.example.data.AuthorProfile
import com.example.data.DocumentRepository
import com.example.data.LiteratureCatalog
import com.example.data.WorkItem
import com.example.data.WorkShelf
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HomeUiState(
    val featured: WorkItem = LiteratureCatalog.featured,
    val shelves: List<WorkShelf> = LiteratureCatalog.classicShelves,
    val authorProfile: AuthorProfile = AuthorProfile()
)

class HomeViewModel(
    private val repository: DocumentRepository,
    private val authorPreferences: AuthorPreferences
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        repository.publishedDocuments,
        authorPreferences.profile
    ) { publishedDocs, profile ->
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
            authorProfile = profile
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    fun signIn(name: String, email: String) {
        viewModelScope.launch {
            authorPreferences.signIn(name, email)
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authorPreferences.signOut()
        }
    }

    class Factory(
        private val repository: DocumentRepository,
        private val authorPreferences: AuthorPreferences
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(repository, authorPreferences) as T
        }
    }
}

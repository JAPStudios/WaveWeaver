package com.example.ui.screens.library

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DocTemplate
import com.example.data.DocTemplates
import com.example.data.DocumentImporter
import com.example.data.DocumentRepository
import com.example.data.StoryDocument
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class LibraryFilter { ALL, STARRED }

data class LibraryUiState(
    val documents: List<StoryDocument> = emptyList(),
    val query: String = "",
    val filter: LibraryFilter = LibraryFilter.ALL,
    val loading: Boolean = true,
    val importing: Boolean = false,
    val importError: String? = null,
    val errorMessage: String? = null
)

class LibraryViewModel(
    private val userId: String,
    private val repository: DocumentRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _filter = MutableStateFlow(LibraryFilter.ALL)
    private val _importing = MutableStateFlow(false)
    private val _importError = MutableStateFlow<String?>(null)
    private val _actionError = MutableStateFlow<String?>(null)

    private val documentsStream = repository.observeMyDocuments(userId)
        .map { Result.success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            emit(Result.failure<List<StoryDocument>>(firestoreError ?: error))
        }

    val uiState: StateFlow<LibraryUiState> = combine(
        documentsStream,
        _query,
        _filter,
        _importing,
        combine(_importError, _actionError) { imp, act -> imp to act }
    ) { docsResult, query, filter, importing, (importError, actionError) ->
        val docs = docsResult.getOrDefault(emptyList())
        val loadError = docsResult.exceptionOrNull()?.let {
            it.localizedMessage ?: "Could not load your documents from WaveWeaver."
        }
        val normalized = query.trim().lowercase()
        val filtered = docs
            .filter { if (filter == LibraryFilter.STARRED) it.starred else true }
            .filter { if (normalized.isNotEmpty()) it.title.lowercase().contains(normalized) else true }
        LibraryUiState(
            documents = filtered,
            query = query,
            filter = filter,
            loading = false,
            importing = importing,
            importError = importError,
            errorMessage = actionError ?: loadError
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = LibraryUiState()
    )

    fun setQuery(value: String) {
        _query.value = value
    }

    fun setFilter(filter: LibraryFilter) {
        _filter.value = filter
    }

    fun clearError() {
        _actionError.value = null
    }

    fun createFromTemplate(template: DocTemplate = DocTemplates.all.first(), onCreated: (String) -> Unit) {
        viewModelScope.launch {
            _actionError.value = null
            repository.createDocument(
                title = template.title,
                content = template.html,
                template = template.id
            ).onSuccess { doc ->
                onCreated(doc.id)
            }.onFailure { err ->
                _actionError.value = err.localizedMessage ?: "Could not create document."
            }
        }
    }

    fun importFile(context: Context, uri: Uri, onImported: (String) -> Unit) {
        viewModelScope.launch {
            _importing.value = true
            _importError.value = null
            val result = DocumentImporter.importFromUri(context, uri)
            result.onSuccess { imported ->
                repository.createDocument(
                    title = imported.title,
                    content = imported.htmlContent,
                    template = "imported"
                ).onSuccess { created ->
                    _importing.value = false
                    onImported(created.id)
                }.onFailure { err ->
                    _importing.value = false
                    _importError.value = err.localizedMessage ?: "Could not upload imported document."
                }
            }.onFailure { err ->
                _importing.value = false
                _importError.value = err.message ?: "The file could not be imported."
            }
        }
    }

    fun clearImportError() {
        _importError.value = null
    }

    fun renameDocument(id: String, newTitle: String) {
        val trimmed = newTitle.trim()
        if (trimmed.isEmpty()) return
        viewModelScope.launch {
            repository.rename(id, trimmed).onFailure { err ->
                _actionError.value = err.localizedMessage ?: "Could not rename document."
            }
        }
    }

    fun toggleStar(doc: StoryDocument) {
        viewModelScope.launch {
            repository.setStarred(doc.id, !doc.starred).onFailure { err ->
                _actionError.value = err.localizedMessage ?: "Could not update star status."
            }
        }
    }

    fun deleteDocument(id: String) {
        viewModelScope.launch {
            repository.delete(id).onFailure { err ->
                _actionError.value = err.localizedMessage ?: "Could not delete document."
            }
        }
    }

    class Factory(
        private val userId: String,
        private val repository: DocumentRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LibraryViewModel(userId, repository) as T
        }
    }
}

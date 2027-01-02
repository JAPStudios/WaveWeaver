package com.example.ui.screens.library

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DocTemplate
import com.example.data.DocTemplates
import com.example.data.DocumentEntity
import com.example.data.DocumentImporter
import com.example.data.DocumentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class LibraryFilter { ALL, STARRED }

data class LibraryUiState(
    val documents: List<DocumentEntity> = emptyList(),
    val query: String = "",
    val filter: LibraryFilter = LibraryFilter.ALL,
    val importing: Boolean = false,
    val importError: String? = null
)

class LibraryViewModel(
    private val repository: DocumentRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _filter = MutableStateFlow(LibraryFilter.ALL)
    private val _importing = MutableStateFlow(false)
    private val _importError = MutableStateFlow<String?>(null)

    val uiState: StateFlow<LibraryUiState> = combine(
        repository.allDocuments,
        _query,
        _filter,
        _importing,
        _importError
    ) { docs, query, filter, importing, importError ->
        val normalized = query.trim().lowercase()
        val filtered = docs
            .filter { if (filter == LibraryFilter.STARRED) it.starred else true }
            .filter { if (normalized.isNotEmpty()) it.title.lowercase().contains(normalized) else true }
        LibraryUiState(
            documents = filtered,
            query = query,
            filter = filter,
            importing = importing,
            importError = importError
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

    fun createFromTemplate(template: DocTemplate = DocTemplates.all.first(), onCreated: (String) -> Unit) {
        viewModelScope.launch {
            val doc = repository.createDocument(
                title = template.title,
                content = template.html,
                template = template.id
            )
            onCreated(doc.id)
        }
    }

    fun importFile(context: Context, uri: Uri, onImported: (String) -> Unit) {
        viewModelScope.launch {
            _importing.value = true
            _importError.value = null
            val result = DocumentImporter.importFromUri(context, uri)
            _importing.value = false
            result.onSuccess { imported ->
                val created = repository.createDocument(
                    title = imported.title,
                    content = imported.htmlContent,
                    template = "imported"
                )
                onImported(created.id)
            }.onFailure { err ->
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
            repository.rename(id, trimmed)
        }
    }

    fun toggleStar(doc: DocumentEntity) {
        viewModelScope.launch {
            repository.setStarred(doc.id, !doc.starred)
        }
    }

    fun deleteDocument(id: String) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }

    class Factory(
        private val repository: DocumentRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LibraryViewModel(repository) as T
        }
    }
}

package com.example.ui.screens.editor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DocumentRepository
import com.example.data.StoryDocument
import com.example.data.TextUtils
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class SaveStatus { SAVED, SAVING, ERROR }

data class EditorUiState(
    val docId: String = "",
    val title: String = "Untitled document",
    val initialHtml: String = "",
    val currentHtml: String = "",
    val currentPlainText: String = "",
    val starred: Boolean = false,
    val wordCount: Int = 0,
    val charCount: Int = 0,
    val paragraphCount: Int = 0,
    val status: SaveStatus = SaveStatus.SAVED,
    val errorMessage: String? = null,
    val loading: Boolean = true,
    val missing: Boolean = false
)

class EditorViewModel(
    private val docId: String,
    private val repository: DocumentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditorUiState(docId = docId))
    val uiState: StateFlow<EditorUiState> = _uiState.asStateFlow()

    private var saveJob: Job? = null
    private var loadedEntity: StoryDocument? = null
    private var dirty: Boolean = false

    init {
        viewModelScope.launch {
            repository.getDocument(docId)
                .onSuccess { found ->
                    if (found == null) {
                        _uiState.update { it.copy(loading = false, missing = true) }
                    } else {
                        loadedEntity = found
                        val plain = TextUtils.stripHtml(found.content)
                        _uiState.value = EditorUiState(
                            docId = found.id,
                            title = found.title.ifBlank { "Untitled document" },
                            initialHtml = found.content,
                            currentHtml = found.content,
                            currentPlainText = plain,
                            starred = found.starred,
                            wordCount = TextUtils.countWords(plain),
                            charCount = TextUtils.countCharacters(plain),
                            paragraphCount = TextUtils.countParagraphs(plain),
                            status = SaveStatus.SAVED,
                            loading = false,
                            missing = false
                        )
                        repository.touchLastOpened(docId)
                    }
                }
                .onFailure { err ->
                    _uiState.update {
                        it.copy(
                            loading = false,
                            missing = true,
                            errorMessage = err.localizedMessage ?: "Could not load document."
                        )
                    }
                }
        }
    }

    fun onTitleChanged(newTitle: String) {
        dirty = true
        _uiState.update { it.copy(title = newTitle, status = SaveStatus.SAVING, errorMessage = null) }
        scheduleSave()
    }

    fun onContentChanged(html: String, plainText: String) {
        val words = TextUtils.countWords(plainText)
        val chars = TextUtils.countCharacters(plainText)
        val paragraphs = TextUtils.countParagraphs(plainText)
        dirty = true
        _uiState.update {
            it.copy(
                currentHtml = html,
                currentPlainText = plainText,
                wordCount = words,
                charCount = chars,
                paragraphCount = paragraphs,
                status = SaveStatus.SAVING,
                errorMessage = null
            )
        }
        scheduleSave()
    }

    private fun scheduleSave() {
        saveJob?.cancel()
        saveJob = viewModelScope.launch {
            delay(900L)
            flushNow()
        }
    }

    fun retrySave() {
        viewModelScope.launch {
            flushNow(force = true)
        }
    }

    suspend fun flushNow(force: Boolean = false) {
        val s = _uiState.value
        if (s.loading || s.missing) return
        if (!dirty && !force) return
        _uiState.update { it.copy(status = SaveStatus.SAVING, errorMessage = null) }
        repository.saveContent(
            id = s.docId,
            title = s.title.ifBlank { "Untitled document" },
            content = s.currentHtml,
            wordCount = s.wordCount
        ).onSuccess {
            dirty = false
            _uiState.update { it.copy(status = SaveStatus.SAVED, errorMessage = null) }
        }.onFailure { err ->
            _uiState.update {
                it.copy(
                    status = SaveStatus.ERROR,
                    errorMessage = err.localizedMessage ?: "Cloud save failed. Tap cloud icon to retry."
                )
            }
        }
    }

    fun toggleStar() {
        val next = !_uiState.value.starred
        _uiState.update { it.copy(starred = next) }
        viewModelScope.launch {
            repository.setStarred(docId, next).onFailure { err ->
                _uiState.update {
                    it.copy(starred = !next, errorMessage = err.localizedMessage ?: "Could not update star.")
                }
            }
        }
    }

    fun createNewDocument(onCreated: (String) -> Unit) {
        viewModelScope.launch {
            flushNow()
            repository.createDocument("Untitled document", "", "blank")
                .onSuccess { created -> onCreated(created.id) }
                .onFailure { err ->
                    _uiState.update { it.copy(errorMessage = err.localizedMessage ?: "Could not create document.") }
                }
        }
    }

    fun duplicateDocument(onCreated: (String) -> Unit) {
        viewModelScope.launch {
            flushNow()
            val current = _uiState.value
            val base = loadedEntity ?: repository.getDocument(docId).getOrNull() ?: return@launch
            repository.duplicateDocument(
                base.copy(title = current.title, content = current.currentHtml, wordCount = current.wordCount)
            ).onSuccess { copy ->
                onCreated(copy.id)
            }.onFailure { err ->
                _uiState.update { it.copy(errorMessage = err.localizedMessage ?: "Could not duplicate document.") }
            }
        }
    }

    fun deleteDocument(onDeleted: () -> Unit) {
        saveJob?.cancel()
        dirty = false
        viewModelScope.launch {
            repository.delete(docId)
                .onSuccess { onDeleted() }
                .onFailure { err ->
                    _uiState.update { it.copy(errorMessage = err.localizedMessage ?: "Could not delete document.") }
                }
        }
    }

    override fun onCleared() {
        saveJob?.cancel()
        super.onCleared()
    }

    class Factory(
        private val docId: String,
        private val repository: DocumentRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return EditorViewModel(docId, repository) as T
        }
    }
}

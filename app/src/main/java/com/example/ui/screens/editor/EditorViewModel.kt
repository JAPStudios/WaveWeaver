package com.example.ui.screens.editor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DocumentEntity
import com.example.data.DocumentRepository
import com.example.data.TextUtils
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class SaveStatus { SAVED, SAVING }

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
    private var loadedEntity: DocumentEntity? = null

    init {
        viewModelScope.launch {
            val found = repository.getDocument(docId)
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
    }

    fun onTitleChanged(newTitle: String) {
        _uiState.update { it.copy(title = newTitle, status = SaveStatus.SAVING) }
        scheduleSave()
    }

    fun onContentChanged(html: String, plainText: String) {
        val words = TextUtils.countWords(plainText)
        val chars = TextUtils.countCharacters(plainText)
        val paragraphs = TextUtils.countParagraphs(plainText)
        _uiState.update {
            it.copy(
                currentHtml = html,
                currentPlainText = plainText,
                wordCount = words,
                charCount = chars,
                paragraphCount = paragraphs,
                status = SaveStatus.SAVING
            )
        }
        scheduleSave()
    }

    private fun scheduleSave() {
        saveJob?.cancel()
        saveJob = viewModelScope.launch {
            delay(700L)
            flushNow()
        }
    }

    suspend fun flushNow() {
        val s = _uiState.value
        if (s.loading || s.missing) return
        repository.rename(s.docId, s.title.ifBlank { "Untitled document" })
        repository.saveContent(s.docId, s.currentHtml, s.wordCount)
        _uiState.update { it.copy(status = SaveStatus.SAVED) }
    }

    fun toggleStar() {
        val next = !_uiState.value.starred
        _uiState.update { it.copy(starred = next) }
        viewModelScope.launch {
            repository.setStarred(docId, next)
        }
    }

    fun createNewDocument(onCreated: (String) -> Unit) {
        viewModelScope.launch {
            flushNow()
            val created = repository.createDocument("Untitled document", "", "blank")
            onCreated(created.id)
        }
    }

    fun duplicateDocument(onCreated: (String) -> Unit) {
        viewModelScope.launch {
            flushNow()
            val current = _uiState.value
            val base = (loadedEntity ?: repository.getDocument(docId)) ?: return@launch
            val copy = repository.duplicateDocument(
                base.copy(title = current.title, content = current.currentHtml, wordCount = current.wordCount)
            )
            onCreated(copy.id)
        }
    }

    fun deleteDocument(onDeleted: () -> Unit) {
        saveJob?.cancel()
        viewModelScope.launch {
            repository.delete(docId)
            onDeleted()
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

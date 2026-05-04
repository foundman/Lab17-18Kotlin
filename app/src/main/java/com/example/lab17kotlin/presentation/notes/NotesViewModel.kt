package com.example.lab17kotlin.presentation.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab17kotlin.di.IoDispatcher
import com.example.lab17kotlin.domain.model.Note
import com.example.lab17kotlin.domain.usecase.AddNoteUseCase
import com.example.lab17kotlin.domain.usecase.GetNotesUseCase
import com.example.lab17kotlin.di.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val getNotesUseCase: GetNotesUseCase,
    private val addNoteUseCase: AddNoteUseCase,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    private val logger: Logger
) : ViewModel() {

    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    fun loadNotes() {
        _uiState.update { currentState -> currentState.copy(isLoading = true, error = null) }

        viewModelScope.launch(ioDispatcher) {
            logger.log("HiltLab", "Загрузка заметок запущена")

            getNotesUseCase()
                .onSuccess { notesList ->
                    _uiState.update { currentState ->
                        currentState.copy(notes = notesList, isLoading = false)
                    }
                }
                .onFailure { error ->
                    _uiState.update { currentState ->
                        currentState.copy(isLoading = false, error = error.message ?: "Ошибка загрузки")
                    }
                }
        }
    }

    fun addNote(title: String, content: String) {
        viewModelScope.launch(ioDispatcher) {
            val note = Note(id = System.currentTimeMillis(), title = title, content = content)

            addNoteUseCase(note)
                .onSuccess {
                    logger.log("HiltLab", "Заметка добавлена")
                    loadNotes()
                    _uiState.update { currentState ->
                        currentState.copy(isDialogOpen = false)
                    }
                }
                .onFailure { error ->
                    _uiState.update { currentState ->
                        currentState.copy(error = error.message)
                    }
                }
        }
    }

    fun toggleDialog(show: Boolean) {
        _uiState.update { currentState -> currentState.copy(isDialogOpen = show) }
    }

    fun clearError() {
        _uiState.update { currentState -> currentState.copy(error = null) }
    }
}
package com.example.lab17kotlin.presentation.notes

import com.example.lab17kotlin.domain.model.Note

data class NotesUiState(
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isDialogOpen: Boolean = false
)
package com.example.lab17kotlin.domain.repository

import com.example.lab17kotlin.domain.model.Note

/**
 * Репозиторий объединяет источники данных.
 * DIP: UseCase зависят от этого интерфейса, а не от конкретных реализаций.
 */
interface NotesRepository {
    suspend fun getNotes(): Result<List<Note>>
    suspend fun addNote(note: Note): Result<Unit>
}
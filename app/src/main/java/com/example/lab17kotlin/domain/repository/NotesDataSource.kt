package com.example.lab17kotlin.domain.repository

import com.example.lab17kotlin.domain.model.Note

/**
 * ISP: узкий контракт для работы с заметками.
 * Используется для демонстрации квалификаторов (Lab 18).
 */
interface NotesDataSource {
    suspend fun getNotes(): Result<List<Note>>
    suspend fun saveNote(note: Note): Result<Unit>
}
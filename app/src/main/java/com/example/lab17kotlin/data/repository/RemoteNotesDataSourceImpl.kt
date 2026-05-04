package com.example.lab17kotlin.data.repository

import com.example.lab17kotlin.data.remote.api.NoteApi
import com.example.lab17kotlin.data.remote.mapper.toDomain
import com.example.lab17kotlin.domain.model.Note
import com.example.lab17kotlin.domain.repository.NotesDataSource
import javax.inject.Inject

class RemoteNotesDataSourceImpl @Inject constructor(
        private val api: NoteApi
) : NotesDataSource {
    override suspend fun getNotes(): Result<List<Note>> = try {
        Result.success(api.getPosts().map { it.toDomain() })
    } catch (e: Exception) { Result.failure(e) }

    // JSONPlaceholder не поддерживает POST, эмулируем успех
    override suspend fun saveNote(note: Note): Result<Unit> = Result.success(Unit)
}
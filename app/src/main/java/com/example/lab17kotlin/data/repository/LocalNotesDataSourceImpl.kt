package com.example.lab17kotlin.data.repository

import com.example.lab17kotlin.data.local.dao.NoteDao
import com.example.lab17kotlin.data.local.mapper.toDomain
import com.example.lab17kotlin.data.local.mapper.toEntity
import com.example.lab17kotlin.domain.model.Note
import com.example.lab17kotlin.domain.repository.NotesDataSource
import javax.inject.Inject

class LocalNotesDataSourceImpl @Inject constructor(
    private val dao: NoteDao
) : NotesDataSource {
    override suspend fun getNotes(): Result<List<Note>> = try {
        Result.success(dao.getAll().map { it.toDomain() })
    } catch (e: Exception) { Result.failure(e) }

    override suspend fun saveNote(note: Note): Result<Unit> = try {
        dao.insert(note.toEntity())
        Result.success(Unit)
    } catch (e: Exception) { Result.failure(e) }
}
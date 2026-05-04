package com.example.lab17kotlin.data.repository

import com.example.lab17kotlin.domain.model.Note
import com.example.lab17kotlin.domain.repository.NotesDataSource
import com.example.lab17kotlin.domain.repository.NotesRepository
import com.example.lab17kotlin.di.LocalDataSource
import com.example.lab17kotlin.di.RemoteDataSource
import javax.inject.Inject

/**
 * SRP: координирует источники данных.
 * DIP: получает реализации через конструктор (внедрение Hilt).
 */
class NotesRepositoryImpl @Inject constructor(
    @LocalDataSource private val local: NotesDataSource,
    @RemoteDataSource private val remote: NotesDataSource
) : NotesRepository {

    override suspend fun getNotes(): Result<List<Note>> {
        // Стратегия: сначала сеть, при ошибке — локальный кэш
        return remote.getNotes().fold(
            onSuccess = { Result.success(it) },
            onFailure = { local.getNotes() }
        )
    }

    override suspend fun addNote(note: Note): Result<Unit> {
        // Сохраняем в оба источника
        val localResult = local.saveNote(note)
        val remoteResult = remote.saveNote(note)

        return if (localResult.isSuccess || remoteResult.isSuccess) Result.success(Unit)
        else Result.failure(Exception("Не удалось сохранить ни в одном источнике"))
    }
}
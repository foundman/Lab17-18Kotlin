package com.example.lab17kotlin.domain.usecase

import com.example.lab17kotlin.domain.model.Note
import com.example.lab17kotlin.domain.repository.NotesRepository
import javax.inject.Inject

class AddNoteUseCase @Inject constructor(
    private val repository: NotesRepository
) {
    suspend operator fun invoke(note: Note): Result<Unit> {
        if (note.title.isBlank()) return Result.failure(IllegalArgumentException("Заголовок пуст"))
        return repository.addNote(note)
    }
}
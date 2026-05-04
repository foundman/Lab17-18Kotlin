package com.example.lab17kotlin.domain.usecase

import com.example.lab17kotlin.domain.model.Note
import com.example.lab17kotlin.domain.repository.NotesRepository
import javax.inject.Inject

class GetNotesUseCase @Inject constructor(
    private val repository: NotesRepository
) {
    suspend operator fun invoke(): Result<List<Note>> = repository.getNotes()
}
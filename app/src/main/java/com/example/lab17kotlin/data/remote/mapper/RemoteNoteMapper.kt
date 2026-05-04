package com.example.lab17kotlin.data.remote.mapper

import com.example.lab17kotlin.data.remote.dto.NoteDto
import com.example.lab17kotlin.domain.model.Note

fun NoteDto.toDomain() = Note(id = id, title = title, content = body, createdAt = System.currentTimeMillis())
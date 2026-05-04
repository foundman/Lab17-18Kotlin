package com.example.lab17kotlin.data.local.mapper

import com.example.lab17kotlin.data.local.entity.NoteEntity
import com.example.lab17kotlin.domain.model.Note

fun NoteEntity.toDomain() = Note(id = id, title = title, content = content, createdAt = createdAt)
fun Note.toEntity() = NoteEntity(id = id, title = title, content = content, createdAt = createdAt)
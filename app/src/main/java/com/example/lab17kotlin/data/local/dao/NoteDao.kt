package com.example.lab17kotlin.data.local.dao

import androidx.room.*
import com.example.lab17kotlin.data.local.entity.NoteEntity

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY createdAt DESC")
    suspend fun getAll(): List<NoteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note: NoteEntity)

    @Query("DELETE FROM notes")
    suspend fun deleteAll()
}
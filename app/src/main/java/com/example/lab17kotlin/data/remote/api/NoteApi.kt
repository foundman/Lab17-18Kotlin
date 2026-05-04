package com.example.lab17kotlin.data.remote.api

import com.example.lab17kotlin.data.remote.dto.NoteDto
import retrofit2.http.GET
import retrofit2.http.Query

interface NoteApi {
    @GET("posts")
    suspend fun getPosts(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 10
    ): List<NoteDto>
}
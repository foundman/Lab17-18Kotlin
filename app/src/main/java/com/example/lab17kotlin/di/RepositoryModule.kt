package com.example.lab17kotlin.di

import com.example.lab17kotlin.data.repository.LocalNotesDataSourceImpl
import com.example.lab17kotlin.data.repository.NotesRepositoryImpl
import com.example.lab17kotlin.data.repository.RemoteNotesDataSourceImpl
import com.example.lab17kotlin.domain.repository.NotesDataSource
import com.example.lab17kotlin.domain.repository.NotesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module @InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @LocalDataSource @Binds abstract fun bindLocalDataSource(impl: LocalNotesDataSourceImpl): NotesDataSource
    @RemoteDataSource @Binds abstract fun bindRemoteDataSource(impl: RemoteNotesDataSourceImpl): NotesDataSource
    @Binds @Singleton abstract fun bindRepository(impl: NotesRepositoryImpl): NotesRepository
}
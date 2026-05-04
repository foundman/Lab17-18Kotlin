package com.example.lab17kotlin.di

import android.util.Log
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject
import javax.inject.Singleton

interface Logger { fun log(tag: String, msg: String) }

class AndroidLogger @Inject constructor() : Logger {
    override fun log(tag: String, msg: String) { Log.d(tag, msg) }
}

@Module
@InstallIn(SingletonComponent::class)
object LoggerModule {
    @Provides
    @Singleton
    fun provideLogger(): Logger = AndroidLogger()
}
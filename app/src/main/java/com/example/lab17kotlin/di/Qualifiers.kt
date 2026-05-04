package com.example.lab17kotlin.di

import javax.inject.Qualifier

@Qualifier @Retention(AnnotationRetention.BINARY) annotation class LocalDataSource
@Qualifier @Retention(AnnotationRetention.BINARY) annotation class RemoteDataSource
@Qualifier @Retention(AnnotationRetention.BINARY) annotation class IoDispatcher
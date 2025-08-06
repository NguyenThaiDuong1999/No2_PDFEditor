package com.pdfeditor.readdocument.filereader.di

import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository
import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Singleton
    @Binds
    abstract fun bindTaskRepository(repository: FilesRepositoryImpl): FilesRepository
}
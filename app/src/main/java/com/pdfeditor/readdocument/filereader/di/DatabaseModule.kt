package com.pdfeditor.readdocument.filereader.di

import android.content.Context
import androidx.room.Room
import com.pdfeditor.readdocument.filereader.data.database.AppDatabase
import com.pdfeditor.readdocument.filereader.data.database.dao.FilesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, "AppDatabase").build()
    }

    @Provides
    fun provideFilesDao(appDatabase: AppDatabase): FilesDao {
        return appDatabase.filesDao()
    }
}
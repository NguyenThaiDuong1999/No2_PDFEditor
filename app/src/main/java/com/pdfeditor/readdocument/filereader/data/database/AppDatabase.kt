package com.pdfeditor.readdocument.filereader.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.pdfeditor.readdocument.filereader.data.database.dao.FilesDao
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel

@Database(entities = [FilesModel::class],version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun filesDao(): FilesDao
}
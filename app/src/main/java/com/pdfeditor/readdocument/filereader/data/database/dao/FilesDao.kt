package com.pdfeditor.readdocument.filereader.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import kotlinx.coroutines.flow.Flow

@Dao
interface FilesDao {
    @Insert
    suspend fun insertFiles(files: List<FilesModel>)

    @Update
    suspend fun updateFiles(file: FilesModel)

    @Delete
    suspend fun deleteFiles(files: List<FilesModel>)

    @Query("SELECT * FROM FilesModel")
    suspend fun getAllFiles(): List<FilesModel>

    @Query("SELECT * FROM FilesModel")
    fun getAllFilesFlow(): Flow<List<FilesModel>>

}
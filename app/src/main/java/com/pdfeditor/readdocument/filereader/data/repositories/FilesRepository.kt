package com.pdfeditor.readdocument.filereader.data.repositories

import com.pdfeditor.readdocument.filereader.data.result.FilesResult
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.ImageModel
import kotlinx.coroutines.flow.Flow

interface FilesRepository {
    suspend fun getAllFilesInDevice(): FilesResult<List<FilesModel>>
    suspend fun getAllImagesInDevice(): FilesResult<List<ImageModel>>
    suspend fun getAllFilesFlow(): Flow<List<FilesModel>>
    suspend fun getAllFilesInDatabase(): List<FilesModel>
    suspend fun insertFiles(files: List<FilesModel>)
    suspend fun deleteFiles(files: List<FilesModel>)
    suspend fun updateFile(files: FilesModel)
}
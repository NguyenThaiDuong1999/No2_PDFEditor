package com.pdfeditor.readdocument.filereader.data.services

import com.pdfeditor.readdocument.filereader.data.database.dao.FilesDao
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FilesLocalService @Inject constructor(private val filesDao: FilesDao) {
    fun getAllFilesFlow(): Flow<List<FilesModel>> {
        return filesDao.getAllFilesFlow()
    }

    suspend fun getAllFiles(): List<FilesModel> {
        return filesDao.getAllFiles()
    }

    suspend fun insertFiles(files: List<FilesModel>){
        filesDao.insertFiles(files)
    }

    suspend fun deleteFiles(files: List<FilesModel>){
        filesDao.deleteFiles(files)
    }

    suspend fun updateFile(file: FilesModel){
        filesDao.updateFiles(file)
    }

}
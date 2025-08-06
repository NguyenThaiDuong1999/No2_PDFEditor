package com.pdfeditor.readdocument.filereader.ui.feature.main.files

import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.model.FilesTypeModel

sealed class FilesUiIntent {
    object InsertListType: FilesUiIntent()
    object InsertListFiles: FilesUiIntent()
    data class SelectType(val filesType: FilesTypeModel): FilesUiIntent()
    data class Sort(val type: String): FilesUiIntent()
    data class Rename(val newName: String, val files: FilesModel): FilesUiIntent()
    data class Delete(val files: FilesModel): FilesUiIntent()
    data class Update(val files: FilesModel): FilesUiIntent()
}
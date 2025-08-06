package com.pdfeditor.readdocument.filereader.ui.feature.select_file

import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.ALL

data class SelectFileUiState (
    var listFiles: List<FilesModel> = emptyList(),
    val listFilesFiltered: List<FilesModel> = emptyList(),
    val searchQuery: String = "",
    val typeFilter: String = ALL
)
package com.pdfeditor.readdocument.filereader.ui.feature.search

import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel

data class SearchUiState (
    var listFiles: List<FilesModel> = emptyList(),
    val listFilesFiltered: List<FilesModel> = emptyList(),
    val searchQuery: String = ""
)
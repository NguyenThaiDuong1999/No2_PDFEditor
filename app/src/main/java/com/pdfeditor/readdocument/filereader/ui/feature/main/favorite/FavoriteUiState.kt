package com.pdfeditor.readdocument.filereader.ui.feature.main.favorite

import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.value.Default.NEW_TO_OLD

data class FavoriteUiState (
    var sortType: String = NEW_TO_OLD,
    var listFavoriteFiles: List<FilesModel> = emptyList()
)
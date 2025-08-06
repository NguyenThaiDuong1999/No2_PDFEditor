package com.pdfeditor.readdocument.filereader.ui.feature.main.files

import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.model.FilesTypeModel
import com.pdfeditor.readdocument.filereader.value.Default.A_TO_Z

data class FilesUiState (
    var listType: List<FilesTypeModel> = emptyList(),
    var listFiles: List<FilesModel> = emptyList(),
    var listFilesFiltered: List<FilesModel> = emptyList(),
    var sortType: String = A_TO_Z,
    var filesTypeSelected: String = ALL
) {
    companion object {
        const val ALL = "All"
        const val PDF = "Pdf"
        const val WORD = "Word"
        const val EXCEL = "Excel"
        const val PPT = "Ppt"
        const val RECENT = "Recent"
    }
}
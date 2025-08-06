package com.pdfeditor.readdocument.filereader.model

data class FilesTypeModel (
    var isSelected: Boolean = false,
    var name: Int,
    var type: String,
    var isSelectedRecentFiles: Boolean = false
)
package com.pdfeditor.readdocument.filereader.data.result

sealed class FilesResult<out T: Any> {
    data class Success<out T : Any>(val data: T) : FilesResult<T>()
    data class Error(val exception: Exception) : FilesResult<Nothing>()
}

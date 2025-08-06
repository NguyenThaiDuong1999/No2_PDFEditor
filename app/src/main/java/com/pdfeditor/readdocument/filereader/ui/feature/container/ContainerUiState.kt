package com.pdfeditor.readdocument.filereader.ui.feature.container

import com.pdfeditor.readdocument.filereader.ui.feature.select_image.ImageModel

data class ContainerUiState (
     val listImageSelected: List<ImageModel> = emptyList(),
     var isInsertedFiles: Boolean = false,
     var isRefreshData: Boolean = false,
)
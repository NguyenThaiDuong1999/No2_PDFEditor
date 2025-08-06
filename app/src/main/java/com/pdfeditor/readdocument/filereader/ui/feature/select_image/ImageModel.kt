package com.pdfeditor.readdocument.filereader.ui.feature.select_image

data class ImageModel (
    val id : String, // phải dùng id để sắp xếp vì path được phép trùng
    val path: String,
    var isSelected: Boolean = false,
    var count: Int = 0
)
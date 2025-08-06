package com.pdfeditor.readdocument.filereader.data.database.entities

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Entity
@Parcelize
data class FilesModel(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var type: String = "",
    var name: String = "",
    var path: String = "",
    var date: String = "",
    var size: String = "",
    var isFav: Boolean = false,
    var isRecentFiles: Boolean = false,
    @Ignore var isSelected: Boolean = false
) : Parcelable {
    constructor() : this(0, "", "", "", "", "", false, false, false)
}
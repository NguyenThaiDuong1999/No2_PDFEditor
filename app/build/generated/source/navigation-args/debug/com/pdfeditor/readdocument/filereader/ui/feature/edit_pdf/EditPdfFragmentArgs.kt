package com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf

import android.os.Bundle
import android.os.Parcelable
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel
import java.io.Serializable
import java.lang.IllegalArgumentException
import java.lang.UnsupportedOperationException
import kotlin.Suppress
import kotlin.jvm.JvmStatic

public data class EditPdfFragmentArgs(
  public val fileModel: FilesModel,
) : NavArgs {
  @Suppress("CAST_NEVER_SUCCEEDS")
  public fun toBundle(): Bundle {
    val result = Bundle()
    if (Parcelable::class.java.isAssignableFrom(FilesModel::class.java)) {
      result.putParcelable("fileModel", this.fileModel as Parcelable)
    } else if (Serializable::class.java.isAssignableFrom(FilesModel::class.java)) {
      result.putSerializable("fileModel", this.fileModel as Serializable)
    } else {
      throw UnsupportedOperationException(FilesModel::class.java.name + " must implement Parcelable or Serializable or must be an Enum.")
    }
    return result
  }

  @Suppress("CAST_NEVER_SUCCEEDS")
  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    if (Parcelable::class.java.isAssignableFrom(FilesModel::class.java)) {
      result.set("fileModel", this.fileModel as Parcelable)
    } else if (Serializable::class.java.isAssignableFrom(FilesModel::class.java)) {
      result.set("fileModel", this.fileModel as Serializable)
    } else {
      throw UnsupportedOperationException(FilesModel::class.java.name + " must implement Parcelable or Serializable or must be an Enum.")
    }
    return result
  }

  public companion object {
    @JvmStatic
    @Suppress("DEPRECATION")
    public fun fromBundle(bundle: Bundle): EditPdfFragmentArgs {
      bundle.setClassLoader(EditPdfFragmentArgs::class.java.classLoader)
      val __fileModel : FilesModel?
      if (bundle.containsKey("fileModel")) {
        if (Parcelable::class.java.isAssignableFrom(FilesModel::class.java) || Serializable::class.java.isAssignableFrom(FilesModel::class.java)) {
          __fileModel = bundle.get("fileModel") as FilesModel?
        } else {
          throw UnsupportedOperationException(FilesModel::class.java.name + " must implement Parcelable or Serializable or must be an Enum.")
        }
        if (__fileModel == null) {
          throw IllegalArgumentException("Argument \"fileModel\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"fileModel\" is missing and does not have an android:defaultValue")
      }
      return EditPdfFragmentArgs(__fileModel)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): EditPdfFragmentArgs {
      val __fileModel : FilesModel?
      if (savedStateHandle.contains("fileModel")) {
        if (Parcelable::class.java.isAssignableFrom(FilesModel::class.java) || Serializable::class.java.isAssignableFrom(FilesModel::class.java)) {
          __fileModel = savedStateHandle.get<FilesModel?>("fileModel")
        } else {
          throw UnsupportedOperationException(FilesModel::class.java.name + " must implement Parcelable or Serializable or must be an Enum.")
        }
        if (__fileModel == null) {
          throw IllegalArgumentException("Argument \"fileModel\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"fileModel\" is missing and does not have an android:defaultValue")
      }
      return EditPdfFragmentArgs(__fileModel)
    }
  }
}

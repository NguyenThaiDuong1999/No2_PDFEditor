package com.pdfeditor.readdocument.filereader.ui.feature.success

import android.os.Bundle
import android.os.Parcelable
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel
import java.io.Serializable
import java.lang.IllegalArgumentException
import java.lang.UnsupportedOperationException
import kotlin.Boolean
import kotlin.Suppress
import kotlin.jvm.JvmStatic

public data class SuccessFragmentArgs(
  public val fileModel: FilesModel,
  public val isConverted: Boolean = true,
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
    result.putBoolean("isConverted", this.isConverted)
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
    result.set("isConverted", this.isConverted)
    return result
  }

  public companion object {
    @JvmStatic
    @Suppress("DEPRECATION")
    public fun fromBundle(bundle: Bundle): SuccessFragmentArgs {
      bundle.setClassLoader(SuccessFragmentArgs::class.java.classLoader)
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
      val __isConverted : Boolean
      if (bundle.containsKey("isConverted")) {
        __isConverted = bundle.getBoolean("isConverted")
      } else {
        __isConverted = true
      }
      return SuccessFragmentArgs(__fileModel, __isConverted)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): SuccessFragmentArgs {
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
      val __isConverted : Boolean?
      if (savedStateHandle.contains("isConverted")) {
        __isConverted = savedStateHandle["isConverted"]
        if (__isConverted == null) {
          throw IllegalArgumentException("Argument \"isConverted\" of type boolean does not support null values")
        }
      } else {
        __isConverted = true
      }
      return SuccessFragmentArgs(__fileModel, __isConverted)
    }
  }
}

package com.pdfeditor.readdocument.filereader.ui.feature.crop_image

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class CropImageFragmentArgs(
  public val pathImage: String,
  public val idImage: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("pathImage", this.pathImage)
    result.putString("idImage", this.idImage)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("pathImage", this.pathImage)
    result.set("idImage", this.idImage)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): CropImageFragmentArgs {
      bundle.setClassLoader(CropImageFragmentArgs::class.java.classLoader)
      val __pathImage : String?
      if (bundle.containsKey("pathImage")) {
        __pathImage = bundle.getString("pathImage")
        if (__pathImage == null) {
          throw IllegalArgumentException("Argument \"pathImage\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"pathImage\" is missing and does not have an android:defaultValue")
      }
      val __idImage : String?
      if (bundle.containsKey("idImage")) {
        __idImage = bundle.getString("idImage")
        if (__idImage == null) {
          throw IllegalArgumentException("Argument \"idImage\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"idImage\" is missing and does not have an android:defaultValue")
      }
      return CropImageFragmentArgs(__pathImage, __idImage)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): CropImageFragmentArgs {
      val __pathImage : String?
      if (savedStateHandle.contains("pathImage")) {
        __pathImage = savedStateHandle["pathImage"]
        if (__pathImage == null) {
          throw IllegalArgumentException("Argument \"pathImage\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"pathImage\" is missing and does not have an android:defaultValue")
      }
      val __idImage : String?
      if (savedStateHandle.contains("idImage")) {
        __idImage = savedStateHandle["idImage"]
        if (__idImage == null) {
          throw IllegalArgumentException("Argument \"idImage\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"idImage\" is missing and does not have an android:defaultValue")
      }
      return CropImageFragmentArgs(__pathImage, __idImage)
    }
  }
}

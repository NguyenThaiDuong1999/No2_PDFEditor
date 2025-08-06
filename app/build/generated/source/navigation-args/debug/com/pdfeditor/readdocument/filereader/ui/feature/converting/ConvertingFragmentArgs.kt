package com.pdfeditor.readdocument.filereader.ui.feature.converting

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Array
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ConvertingFragmentArgs(
  public val typeConvert: String,
  public val filePath: String,
  public val arrayPathPdf: Array<String>? = null,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("typeConvert", this.typeConvert)
    result.putString("filePath", this.filePath)
    result.putStringArray("arrayPathPdf", this.arrayPathPdf)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("typeConvert", this.typeConvert)
    result.set("filePath", this.filePath)
    result.set("arrayPathPdf", this.arrayPathPdf)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ConvertingFragmentArgs {
      bundle.setClassLoader(ConvertingFragmentArgs::class.java.classLoader)
      val __typeConvert : String?
      if (bundle.containsKey("typeConvert")) {
        __typeConvert = bundle.getString("typeConvert")
        if (__typeConvert == null) {
          throw IllegalArgumentException("Argument \"typeConvert\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"typeConvert\" is missing and does not have an android:defaultValue")
      }
      val __filePath : String?
      if (bundle.containsKey("filePath")) {
        __filePath = bundle.getString("filePath")
        if (__filePath == null) {
          throw IllegalArgumentException("Argument \"filePath\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"filePath\" is missing and does not have an android:defaultValue")
      }
      val __arrayPathPdf : Array<String>?
      if (bundle.containsKey("arrayPathPdf")) {
        __arrayPathPdf = bundle.getStringArray("arrayPathPdf")
      } else {
        __arrayPathPdf = null
      }
      return ConvertingFragmentArgs(__typeConvert, __filePath, __arrayPathPdf)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ConvertingFragmentArgs {
      val __typeConvert : String?
      if (savedStateHandle.contains("typeConvert")) {
        __typeConvert = savedStateHandle["typeConvert"]
        if (__typeConvert == null) {
          throw IllegalArgumentException("Argument \"typeConvert\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"typeConvert\" is missing and does not have an android:defaultValue")
      }
      val __filePath : String?
      if (savedStateHandle.contains("filePath")) {
        __filePath = savedStateHandle["filePath"]
        if (__filePath == null) {
          throw IllegalArgumentException("Argument \"filePath\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"filePath\" is missing and does not have an android:defaultValue")
      }
      val __arrayPathPdf : Array<String>?
      if (savedStateHandle.contains("arrayPathPdf")) {
        __arrayPathPdf = savedStateHandle["arrayPathPdf"]
      } else {
        __arrayPathPdf = null
      }
      return ConvertingFragmentArgs(__typeConvert, __filePath, __arrayPathPdf)
    }
  }
}

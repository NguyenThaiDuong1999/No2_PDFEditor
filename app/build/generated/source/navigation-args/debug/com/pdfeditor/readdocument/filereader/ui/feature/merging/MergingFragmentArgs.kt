package com.pdfeditor.readdocument.filereader.ui.feature.merging

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Array
import kotlin.String
import kotlin.jvm.JvmStatic

public data class MergingFragmentArgs(
  public val arrayPathPdf: Array<String>,
  public val pathFilePdfMerge: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putStringArray("arrayPathPdf", this.arrayPathPdf)
    result.putString("pathFilePdfMerge", this.pathFilePdfMerge)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("arrayPathPdf", this.arrayPathPdf)
    result.set("pathFilePdfMerge", this.pathFilePdfMerge)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): MergingFragmentArgs {
      bundle.setClassLoader(MergingFragmentArgs::class.java.classLoader)
      val __arrayPathPdf : Array<String>?
      if (bundle.containsKey("arrayPathPdf")) {
        __arrayPathPdf = bundle.getStringArray("arrayPathPdf")
        if (__arrayPathPdf == null) {
          throw IllegalArgumentException("Argument \"arrayPathPdf\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"arrayPathPdf\" is missing and does not have an android:defaultValue")
      }
      val __pathFilePdfMerge : String?
      if (bundle.containsKey("pathFilePdfMerge")) {
        __pathFilePdfMerge = bundle.getString("pathFilePdfMerge")
        if (__pathFilePdfMerge == null) {
          throw IllegalArgumentException("Argument \"pathFilePdfMerge\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"pathFilePdfMerge\" is missing and does not have an android:defaultValue")
      }
      return MergingFragmentArgs(__arrayPathPdf, __pathFilePdfMerge)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): MergingFragmentArgs {
      val __arrayPathPdf : Array<String>?
      if (savedStateHandle.contains("arrayPathPdf")) {
        __arrayPathPdf = savedStateHandle["arrayPathPdf"]
        if (__arrayPathPdf == null) {
          throw IllegalArgumentException("Argument \"arrayPathPdf\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"arrayPathPdf\" is missing and does not have an android:defaultValue")
      }
      val __pathFilePdfMerge : String?
      if (savedStateHandle.contains("pathFilePdfMerge")) {
        __pathFilePdfMerge = savedStateHandle["pathFilePdfMerge"]
        if (__pathFilePdfMerge == null) {
          throw IllegalArgumentException("Argument \"pathFilePdfMerge\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"pathFilePdfMerge\" is missing and does not have an android:defaultValue")
      }
      return MergingFragmentArgs(__arrayPathPdf, __pathFilePdfMerge)
    }
  }
}

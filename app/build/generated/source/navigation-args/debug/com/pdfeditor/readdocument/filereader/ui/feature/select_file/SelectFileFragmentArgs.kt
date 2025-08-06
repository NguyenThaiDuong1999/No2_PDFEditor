package com.pdfeditor.readdocument.filereader.ui.feature.select_file

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class SelectFileFragmentArgs(
  public val option: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("option", this.option)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("option", this.option)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): SelectFileFragmentArgs {
      bundle.setClassLoader(SelectFileFragmentArgs::class.java.classLoader)
      val __option : String?
      if (bundle.containsKey("option")) {
        __option = bundle.getString("option")
        if (__option == null) {
          throw IllegalArgumentException("Argument \"option\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"option\" is missing and does not have an android:defaultValue")
      }
      return SelectFileFragmentArgs(__option)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): SelectFileFragmentArgs {
      val __option : String?
      if (savedStateHandle.contains("option")) {
        __option = savedStateHandle["option"]
        if (__option == null) {
          throw IllegalArgumentException("Argument \"option\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"option\" is missing and does not have an android:defaultValue")
      }
      return SelectFileFragmentArgs(__option)
    }
  }
}

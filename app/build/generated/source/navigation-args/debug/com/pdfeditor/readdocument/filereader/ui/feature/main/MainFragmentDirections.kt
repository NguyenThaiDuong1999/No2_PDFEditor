package com.pdfeditor.readdocument.filereader.ui.feature.main

import android.os.Bundle
import android.os.Parcelable
import androidx.`annotation`.CheckResult
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.pdfeditor.readdocument.filereader.NavGraphDirections
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel
import java.io.Serializable
import java.lang.UnsupportedOperationException
import kotlin.Int
import kotlin.String
import kotlin.Suppress

public class MainFragmentDirections private constructor() {
  private data class ActionMainFragmentToEditPdfFragment(
    public val fileModel: FilesModel,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_mainFragment_to_editPdfFragment

    public override val arguments: Bundle
      @Suppress("CAST_NEVER_SUCCEEDS")
      get() {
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
  }

  private data class ActionMainFragmentToSelectFileFragment(
    public val option: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_mainFragment_to_selectFileFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("option", this.option)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionMainFragmentToSearchFragment(): NavDirections = ActionOnlyNavDirections(R.id.action_mainFragment_to_searchFragment)

    @CheckResult
    public fun actionMainFragmentToEditPdfFragment(fileModel: FilesModel): NavDirections = ActionMainFragmentToEditPdfFragment(fileModel)

    @CheckResult
    public fun actionMainFragmentToSelectFileFragment(option: String): NavDirections = ActionMainFragmentToSelectFileFragment(option)

    @CheckResult
    public fun actionMainFragmentToLanguageFragment(): NavDirections = ActionOnlyNavDirections(R.id.action_mainFragment_to_languageFragment)

    @CheckResult
    public fun actionMainFragmentToSelectImageFragment(): NavDirections = ActionOnlyNavDirections(R.id.action_mainFragment_to_selectImageFragment)

    @CheckResult
    public fun globalActionToEditPdfFragment(fileModel: FilesModel): NavDirections = NavGraphDirections.globalActionToEditPdfFragment(fileModel)
  }
}

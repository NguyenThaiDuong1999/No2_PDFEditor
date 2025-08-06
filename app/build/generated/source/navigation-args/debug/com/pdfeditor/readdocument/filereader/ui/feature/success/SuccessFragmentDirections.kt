package com.pdfeditor.readdocument.filereader.ui.feature.success

import android.os.Bundle
import android.os.Parcelable
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.pdfeditor.readdocument.filereader.NavGraphDirections
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel
import java.io.Serializable
import java.lang.UnsupportedOperationException
import kotlin.Int
import kotlin.Suppress

public class SuccessFragmentDirections private constructor() {
  private data class ActionSuccessFragmentToEditPdfFragment(
    public val fileModel: FilesModel,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_successFragment_to_editPdfFragment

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

  public companion object {
    @CheckResult
    public fun actionSuccessFragmentToEditPdfFragment(fileModel: FilesModel): NavDirections = ActionSuccessFragmentToEditPdfFragment(fileModel)

    @CheckResult
    public fun globalActionToEditPdfFragment(fileModel: FilesModel): NavDirections = NavGraphDirections.globalActionToEditPdfFragment(fileModel)
  }
}

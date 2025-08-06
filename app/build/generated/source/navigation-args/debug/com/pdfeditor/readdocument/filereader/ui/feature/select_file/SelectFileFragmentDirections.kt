package com.pdfeditor.readdocument.filereader.ui.feature.select_file

import android.os.Bundle
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.pdfeditor.readdocument.filereader.NavGraphDirections
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel
import kotlin.Array
import kotlin.Int
import kotlin.String

public class SelectFileFragmentDirections private constructor() {
  private data class ActionSelectFileFragmentToConvertingFragment(
    public val typeConvert: String,
    public val filePath: String,
    public val arrayPathPdf: Array<String>? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_selectFileFragment_to_convertingFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("typeConvert", this.typeConvert)
        result.putString("filePath", this.filePath)
        result.putStringArray("arrayPathPdf", this.arrayPathPdf)
        return result
      }
  }

  private data class ActionSelectFileFragmentToFragmentMerging(
    public val arrayPathPdf: Array<String>,
    public val pathFilePdfMerge: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_selectFileFragment_to_fragmentMerging

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putStringArray("arrayPathPdf", this.arrayPathPdf)
        result.putString("pathFilePdfMerge", this.pathFilePdfMerge)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionSelectFileFragmentToConvertingFragment(
      typeConvert: String,
      filePath: String,
      arrayPathPdf: Array<String>? = null,
    ): NavDirections = ActionSelectFileFragmentToConvertingFragment(typeConvert, filePath, arrayPathPdf)

    @CheckResult
    public fun actionSelectFileFragmentToFragmentMerging(arrayPathPdf: Array<String>, pathFilePdfMerge: String): NavDirections = ActionSelectFileFragmentToFragmentMerging(arrayPathPdf, pathFilePdfMerge)

    @CheckResult
    public fun globalActionToEditPdfFragment(fileModel: FilesModel): NavDirections = NavGraphDirections.globalActionToEditPdfFragment(fileModel)
  }
}

package com.pdfeditor.readdocument.filereader.ui.feature.image_selected

import android.os.Bundle
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.pdfeditor.readdocument.filereader.NavGraphDirections
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel
import kotlin.Array
import kotlin.Int
import kotlin.String

public class ImageSelectedFragmentDirections private constructor() {
  private data class ActionImageSelectedFragmentToConvertingFragment(
    public val typeConvert: String,
    public val filePath: String,
    public val arrayPathPdf: Array<String>? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_imageSelectedFragment_to_convertingFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("typeConvert", this.typeConvert)
        result.putString("filePath", this.filePath)
        result.putStringArray("arrayPathPdf", this.arrayPathPdf)
        return result
      }
  }

  private data class ActionImageSelectedFragmentToCropImageFragment(
    public val pathImage: String,
    public val idImage: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_imageSelectedFragment_to_cropImageFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("pathImage", this.pathImage)
        result.putString("idImage", this.idImage)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionImageSelectedFragmentToConvertingFragment(
      typeConvert: String,
      filePath: String,
      arrayPathPdf: Array<String>? = null,
    ): NavDirections = ActionImageSelectedFragmentToConvertingFragment(typeConvert, filePath, arrayPathPdf)

    @CheckResult
    public fun actionImageSelectedFragmentToCropImageFragment(pathImage: String, idImage: String): NavDirections = ActionImageSelectedFragmentToCropImageFragment(pathImage, idImage)

    @CheckResult
    public fun globalActionToEditPdfFragment(fileModel: FilesModel): NavDirections = NavGraphDirections.globalActionToEditPdfFragment(fileModel)
  }
}

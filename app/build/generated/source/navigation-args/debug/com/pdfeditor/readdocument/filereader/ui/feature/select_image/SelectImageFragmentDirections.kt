package com.pdfeditor.readdocument.filereader.ui.feature.select_image

import androidx.`annotation`.CheckResult
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.pdfeditor.readdocument.filereader.NavGraphDirections
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel

public class SelectImageFragmentDirections private constructor() {
  public companion object {
    @CheckResult
    public fun actionSelectImageFragmentToImageSelectedFragment(): NavDirections = ActionOnlyNavDirections(R.id.action_selectImageFragment_to_imageSelectedFragment)

    @CheckResult
    public fun globalActionToEditPdfFragment(fileModel: FilesModel): NavDirections = NavGraphDirections.globalActionToEditPdfFragment(fileModel)
  }
}

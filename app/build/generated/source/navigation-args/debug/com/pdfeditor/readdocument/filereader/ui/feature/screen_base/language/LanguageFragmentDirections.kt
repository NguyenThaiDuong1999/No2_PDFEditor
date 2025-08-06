package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language

import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.pdfeditor.readdocument.filereader.NavGraphDirections
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel

public class LanguageFragmentDirections private constructor() {
  public companion object {
    @CheckResult
    public fun globalActionToEditPdfFragment(fileModel: FilesModel): NavDirections = NavGraphDirections.globalActionToEditPdfFragment(fileModel)
  }
}

package com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf

import com.pdfeditor.readdocument.filereader.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EditViewModel @Inject constructor() : BaseViewModel<EditUiState>() {
    override fun initState(): EditUiState {
        return EditUiState()
    }

    fun setStateEditMode() {
        dispatchStateUi(currentState.copy(isEnableEditMode = !currentState.isEnableEditMode))
    }

    fun setStateUseDraw() {
        dispatchStateUi(currentState.copy(isUseDraw = !currentState.isUseDraw))
    }
}
package com.pdfeditor.readdocument.filereader.ui.feature.main

import com.pdfeditor.readdocument.filereader.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(): BaseViewModel<MainUiState>() {
    override fun initState(): MainUiState {
        return MainUiState()
    }

    fun setSelectedFragment(nameFragment: String) {
        dispatchStateUi(currentState.copy(fragmentSelected = nameFragment))
    }
}
package com.pdfeditor.readdocument.filereader.ui.feature.container

import com.pdfeditor.readdocument.filereader.base.BaseViewModel
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.ImageModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ContainerViewModel @Inject constructor(): BaseViewModel<ContainerUiState>() {
    override fun initState(): ContainerUiState {
        return ContainerUiState()
    }

    fun setStateRefreshData(isRefresh: Boolean) {
        dispatchStateUi(currentState.copy(isRefreshData = isRefresh))
    }

    fun setStateInsertedFiles() {
        dispatchStateUi(currentState.copy(isInsertedFiles = true))
    }

    fun insertListImage(listImage: List<ImageModel>) {
        val newList = (currentState.listImageSelected + listImage).distinctBy { it.id }
            .mapIndexed { index, image ->
                image.copy(count = index + 1, isSelected = true)
            }

        dispatchStateUi(currentState.copy(listImageSelected = newList))
    }

    fun updateListImage(listImage: List<ImageModel>) {
        val newList = listImage.distinctBy { it.id }
            .mapIndexed { index, image ->
                image.copy(count = index + 1, isSelected = true)
            }

        dispatchStateUi(currentState.copy(listImageSelected = newList))
    }

    fun deleteImage(image: ImageModel) {
        val updatedList = currentState.listImageSelected
            .filterNot { it.id == image.id }
            .mapIndexed { index, img ->
                img.copy(count = index + 1)
            }

        dispatchStateUi(currentState.copy(listImageSelected = updatedList))
    }

    fun deleteAllImage() {
        dispatchStateUi(currentState.copy(listImageSelected = emptyList()))
    }
}
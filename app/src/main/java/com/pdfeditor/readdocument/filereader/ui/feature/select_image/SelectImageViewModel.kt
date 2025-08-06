package com.pdfeditor.readdocument.filereader.ui.feature.select_image

import androidx.lifecycle.viewModelScope
import com.pdfeditor.readdocument.filereader.base.BaseViewModel
import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository
import com.pdfeditor.readdocument.filereader.data.result.FilesResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class SelectImageViewModel @Inject constructor(
    private val filesRepository: FilesRepository
) : BaseViewModel<SelectImageUiState>() {
    override fun initState(): SelectImageUiState {
        return SelectImageUiState()
    }

    private val selectedImages = mutableListOf<String>()

    fun unselectAllImage(){
        viewModelScope.launch(exceptionHandler) {
            dispatchStateLoading(true)
            val updatedList = currentState.listImageInDevice.map {
                it.copy(id = UUID.randomUUID().toString(), isSelected = false)
            }
            selectedImages.clear()
            dispatchStateUi(currentState.copy(listImageInDevice = updatedList))
            dispatchStateLoading(false)
        }
    }

    fun getAllImageInDevice() {
        viewModelScope.launch(exceptionHandler) {
            dispatchStateLoading(true)
            selectedImages.clear()
            when (val result = filesRepository.getAllImagesInDevice()) {
                is FilesResult.Success -> {
                    val listImageInDevice = result.data.toMutableList()
                        .apply { add(0, ImageModel(id = UUID.randomUUID().toString(), path = "", isSelected = false)) }
                    dispatchStateUi(currentState.copy(listImageInDevice = listImageInDevice))
                }

                is FilesResult.Error -> {
                    dispatchError(error = result.exception)
                }
            }
            dispatchStateLoading(false)
        }
    }

    fun handleSelectImage(image: ImageModel) {

        if (image.isSelected) {
            selectedImages.remove(image.id)
        } else {
            selectedImages.add(image.id)
        }

        val updatedList = currentState.listImageInDevice.map { img ->
            if (selectedImages.contains(img.id)) {
                val index = selectedImages.indexOf(img.id)
                img.copy(isSelected = true, count = index + 1)
            } else {
                img.copy(isSelected = false, count = 0)
            }
        }

        dispatchStateUi(currentState.copy(listImageInDevice = updatedList))
    }
}
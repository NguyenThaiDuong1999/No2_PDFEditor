package com.pdfeditor.readdocument.filereader.ui.feature.main.favorite

import androidx.lifecycle.viewModelScope
import com.pdfeditor.readdocument.filereader.base.BaseViewModel
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository
import com.pdfeditor.readdocument.filereader.di.IoDispatcher
import com.pdfeditor.readdocument.filereader.utils.FilesUtils.convertArabicNumbers
import com.pdfeditor.readdocument.filereader.value.Default.A_TO_Z
import com.pdfeditor.readdocument.filereader.value.Default.NEW_TO_OLD
import com.pdfeditor.readdocument.filereader.value.Default.OLD_TO_NEW
import com.pdfeditor.readdocument.filereader.value.Default.Z_TO_A
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.launch
import java.io.File
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val allFilesRepository: FilesRepository,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
): BaseViewModel<FavoriteUiState>() {
    private val dateFormatter by lazy { DateTimeFormatter.ofPattern("dd-MM-yyyy") }


    init {
        viewModelScope.launch(exceptionHandler) {
            allFilesRepository.getAllFilesFlow().collect {
                dispatchStateUi(currentState.copy(listFavoriteFiles = it.filter { file -> file.isFav }))
            }
        }
    }

    fun updateFile(file: FilesModel) {
        viewModelScope.launch(exceptionHandler) {
            allFilesRepository.updateFile(file)
        }
    }

    fun updateSortType(type: String) {
        viewModelScope.launch(exceptionHandler + ioDispatcher) {
            dispatchStateUi(currentState.copy(sortType = type))
        }
    }

    fun listSorted(): List<FilesModel> {
        val listFilesFiltered = currentState.listFavoriteFiles

        return when(currentState.sortType) {
            NEW_TO_OLD -> {
                listFilesFiltered.sortedByDescending { file ->
                    LocalDate.parse(convertArabicNumbers(file.date), dateFormatter)
                }
            }
            OLD_TO_NEW -> {
                listFilesFiltered.sortedBy { file ->
                    LocalDate.parse(convertArabicNumbers(file.date), dateFormatter)
                }
            }
            A_TO_Z -> {
                listFilesFiltered.sortedBy { file -> file.name.lowercase() }
            }
            Z_TO_A -> {
                listFilesFiltered.sortedByDescending { file -> file.name.lowercase() }
            }

            else -> {
                listFilesFiltered
            }
        }
    }

    fun renameFile(newName: String, fileRename: FilesModel) {
        viewModelScope.launch(exceptionHandler + ioDispatcher) {
            val file = File(fileRename.path)
            val newFile = File(file.parent, newName)
            val isSuccess = file.renameTo(newFile)

            if (isSuccess) {
                updateFile(fileRename.copy(name = newFile.name, path = newFile.absolutePath))
            } else {
                dispatchError(Throwable("Cannot rename file!"))
            }
        }
    }

    fun deleteFile(file: FilesModel){
        viewModelScope.launch(exceptionHandler + ioDispatcher) {
            val isDeleted = File(file.path).delete()
            if (isDeleted) {
                allFilesRepository.deleteFiles(listOf(file))
            } else {
                dispatchError(Throwable("Cannot delete file!"))
            }
        }
    }


    override fun initState(): FavoriteUiState {
        return FavoriteUiState()
    }
}
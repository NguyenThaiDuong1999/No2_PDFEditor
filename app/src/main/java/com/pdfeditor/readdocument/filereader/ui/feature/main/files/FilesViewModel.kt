package com.pdfeditor.readdocument.filereader.ui.feature.main.files

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseViewModelNew
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository
import com.pdfeditor.readdocument.filereader.data.result.FilesResult
import com.pdfeditor.readdocument.filereader.di.IoDispatcher
import com.pdfeditor.readdocument.filereader.model.FilesTypeModel
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.ALL
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.EXCEL
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.PDF
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.PPT
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.RECENT
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.WORD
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
class FilesViewModel @Inject constructor(
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    private val allFilesRepository: FilesRepository
): BaseViewModelNew<FilesUiState, FilesUiIntent>() {
    override fun initState(): FilesUiState = FilesUiState()

    private val dateFormatter by lazy { DateTimeFormatter.ofPattern("dd-MM-yyyy") }

    init {
        viewModelScope.launch(exceptionHandler) {
            allFilesRepository.getAllFilesFlow().collect {
                var listFilesFiltered = emptyList<FilesModel>()
                if (it.isNotEmpty()) {
                    when(currentState.filesTypeSelected) {
                        ALL -> {
                            listFilesFiltered = it
                        }
                        PDF -> {
                            listFilesFiltered = it.filter { file -> file.type == "pdf" }
                        }
                        PPT -> {
                            listFilesFiltered = it.filter { file -> file.type in listOf("ppt", "pptx") }
                        }
                        WORD -> {
                            listFilesFiltered = it.filter { file -> file.type in listOf("doc", "docx") }
                        }
                        EXCEL -> {
                            listFilesFiltered = it.filter { file -> file.type in listOf("xls", "xlsx") }
                        }
                        RECENT -> {
                            listFilesFiltered = it.filter { file -> file.isRecentFiles }
                        }
                    }
                    dispatchStateUi(currentState.copy(listFilesFiltered = listFilesFiltered, listFiles = it))
                }
            }
        }
    }

    fun listSorted(): List<FilesModel> {
        val listFilesFiltered = currentState.listFilesFiltered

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

    override fun processIntent(intent: FilesUiIntent) {
        when(intent) {
            is FilesUiIntent.InsertListType -> {
                insertListType()
            }
            is FilesUiIntent.InsertListFiles -> {
                insertListFiles()
            }
            is FilesUiIntent.Sort -> {
                updateSortType(intent.type)
            }
            is FilesUiIntent.Update -> {
                updateFile(intent.files)
            }
            is FilesUiIntent.SelectType -> {
                updateTypeSelected(intent.filesType)
            }
            is FilesUiIntent.Rename -> {
                renameFile(intent.newName, intent.files)
            }
            is FilesUiIntent.Delete -> {
                deleteFile(intent.files)
            }
        }
    }

    private fun insertListFiles() {
        viewModelScope.launch(exceptionHandler) {
            dispatchStateLoading(true)
            when(val result = allFilesRepository.getAllFilesInDevice()) {
                is FilesResult.Success -> {
                    val listFilesInDevice = result.data
                    Log.d("djfhdjfhdjfhdjf", "insertListFiles: $listFilesInDevice")
                    val listFilesInDatabase = allFilesRepository.getAllFilesInDatabase()
                    when {
                        listFilesInDatabase.isEmpty() && listFilesInDevice.isNotEmpty() -> {
                            allFilesRepository.insertFiles(listFilesInDevice)
                        }
                        else -> {
                            val devicePaths = listFilesInDevice.map { it.path }.toSet()
                            val dbPaths = listFilesInDatabase.map { it.path }.toSet()

                            val newFiles = listFilesInDevice.filter { it.path !in dbPaths }
                            val deletedFiles = listFilesInDatabase.filter { it.path !in devicePaths }

                            if (newFiles.isNotEmpty()) {
                                allFilesRepository.insertFiles(newFiles)
                            }
                            if (deletedFiles.isNotEmpty()) {
                                allFilesRepository.deleteFiles(deletedFiles)
                            }
                        }
                    }
                }
                is FilesResult.Error -> {
                    dispatchError(error = Throwable(result.exception.message))
                }
            }
            dispatchStateLoading(false)
        }
    }

    private fun insertListType() {
        viewModelScope.launch(ioDispatcher + exceptionHandler) {
            val listType = mutableListOf<FilesTypeModel>().apply {
                add(FilesTypeModel(type = ALL, name = R.string.all, isSelected = true))
                add(FilesTypeModel(type = PDF, name = R.string.pdf))
                add(FilesTypeModel(type = WORD, name = R.string.word))
                add(FilesTypeModel(type = EXCEL, name = R.string.excel))
                add(FilesTypeModel(type = PPT, name = R.string.ppt))
                add(FilesTypeModel(type = RECENT, name = R.string.app_name_original))
            }
            dispatchStateUi(currentState.copy(listType = listType))
        }
    }

    private fun updateTypeSelected(typeModel: FilesTypeModel) {
        viewModelScope.launch(ioDispatcher + exceptionHandler) {
            val listTypeUpdated = currentState.listType.map {
                it.copy(isSelected = typeModel.type == it.type, isSelectedRecentFiles = typeModel.type == RECENT)
            }
            var listFiles = currentState.listFiles
            if (listFiles.isNotEmpty()) {
                when(typeModel.type) {
                    PDF -> {
                        listFiles = listFiles.filter { file -> file.type == "pdf" }
                    }
                    PPT -> {
                        listFiles = listFiles.filter { file -> file.type in listOf("ppt", "pptx") }
                    }
                    WORD -> {
                        listFiles = listFiles.filter { file -> file.type in listOf("doc", "docx") }
                    }
                    EXCEL -> {
                        listFiles = listFiles.filter { file -> file.type in listOf("xls", "xlsx") }
                    }
                    RECENT -> {
                        listFiles = listFiles.filter { file -> file.isRecentFiles }
                    }
                }
                dispatchStateUi(currentState.copy(listFilesFiltered = listFiles))
            }
            dispatchStateUi(currentState.copy(listType = listTypeUpdated, filesTypeSelected = typeModel.type))
        }
    }

    private fun updateSortType(type: String) {
        viewModelScope.launch(exceptionHandler + ioDispatcher) {
            dispatchStateUi(currentState.copy(sortType = type))
        }
    }

    private fun updateFile(file: FilesModel) {
        viewModelScope.launch(exceptionHandler) {
            allFilesRepository.updateFile(file)
        }
    }

    private fun renameFile(newName: String, fileRename: FilesModel) {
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

    private fun deleteFile(file: FilesModel){
        viewModelScope.launch(exceptionHandler + ioDispatcher) {
            val isDeleted = File(file.path).delete()
            if (isDeleted) {
                allFilesRepository.deleteFiles(listOf(file))
            } else {
                dispatchError(Throwable("Cannot delete file!"))
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        Log.d("hieunt1999999", "onCleared: ")
    }

}
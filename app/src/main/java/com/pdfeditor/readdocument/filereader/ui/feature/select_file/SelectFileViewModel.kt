package com.pdfeditor.readdocument.filereader.ui.feature.select_file

import androidx.lifecycle.viewModelScope
import com.pdfeditor.readdocument.filereader.base.BaseViewModel
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository
import com.pdfeditor.readdocument.filereader.di.IoDispatcher
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.ALL
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.EXCEL
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.PDF
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.WORD
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(kotlinx.coroutines.FlowPreview::class)
@HiltViewModel
class SelectFileViewModel @Inject constructor(
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    private val allFilesRepository: FilesRepository
): BaseViewModel<SelectFileUiState>() {
    override fun initState(): SelectFileUiState {
        return SelectFileUiState()
    }
    
    private val _searchQuery = MutableStateFlow("")

    init {
        viewModelScope.launch(Dispatchers.IO + exceptionHandler) {
            launch {
                _searchQuery
                    .debounce(500)
                    .collect { query ->
                        filterApps(query)
                    }
            }
            launch {
                val listAllFiles = allFilesRepository.getAllFilesInDatabase()
                var listFilesNeeded = emptyList<FilesModel>()
                if (listAllFiles.isNotEmpty()) {
                    when(currentState.typeFilter) {
                        ALL -> {
                            listFilesNeeded = listAllFiles
                        }

                        PDF -> {
                            listFilesNeeded = listAllFiles.filter { file -> file.type == "pdf" }
                        }

                        WORD -> {
                            listFilesNeeded = listAllFiles.filter { file -> file.type in listOf("doc", "docx") }
                        }

                        EXCEL -> {
                            listFilesNeeded = listAllFiles.filter { file -> file.type in listOf("xls", "xlsx") }
                        }
                    }
                    dispatchStateUi(currentState.copy(listFiles = listFilesNeeded))
                }
                filterApps(currentState.searchQuery)
            }
        }
    }

    fun updateStateFile(file: FilesModel) {
        viewModelScope.launch(ioDispatcher + exceptionHandler) {
            val updatedListAll = currentState.listFiles.map {
                if (it.path == file.path) it.copy(isSelected = !file.isSelected) else it
            }

            val updatedListFiltered = currentState.listFiles.map {
                if (it.path == file.path) it.copy(isSelected = !file.isSelected) else it
            }
            dispatchStateUi(
                currentState.copy(
                    listFilesFiltered = updatedListFiltered,
                    listFiles = updatedListAll
                )
            )
        }
    }

    fun setTypeFilter(type: String) {
        dispatchStateUi(currentState.copy(typeFilter = type))
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    private fun filterApps(query: String) {
        viewModelScope.launch(ioDispatcher + exceptionHandler) {
            val listAppFiltered = if (query.isNotEmpty())
                currentState.listFiles.filter { it.name.contains(query, ignoreCase = true) }
            else
                emptyList()
            dispatchStateUi(
                currentState.copy(
                    listFilesFiltered = listAppFiltered,
                    searchQuery = query
                )
            )
        }
    }
}
package com.pdfeditor.readdocument.filereader.ui.feature.search

import androidx.lifecycle.viewModelScope
import com.pdfeditor.readdocument.filereader.base.BaseViewModel
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository
import com.pdfeditor.readdocument.filereader.di.IoDispatcher
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@OptIn(kotlinx.coroutines.FlowPreview::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    private val allFilesRepository: FilesRepository
) : BaseViewModel<SearchUiState>() {
    override fun initState(): SearchUiState {
        return SearchUiState()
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
                allFilesRepository.getAllFilesFlow().collect {
                    dispatchStateUi(currentState.copy(listFiles = it))
                    filterApps(currentState.searchQuery)
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateFile(file: FilesModel) {
        viewModelScope.launch(ioDispatcher + exceptionHandler) {
            allFilesRepository.updateFile(file)
        }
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
}
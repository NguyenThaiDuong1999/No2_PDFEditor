package com.pdfeditor.readdocument.filereader.ui.feature.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.data.result.FilesResult
import com.pdfeditor.readdocument.filereader.databinding.FragmentSearchBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.MoreActionBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.RenameBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.DeleteDialog
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.MoreInfoDialog
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesAdapter
import com.pdfeditor.readdocument.filereader.ui.feature.office_view.OfficeViewActivity
import com.pdfeditor.readdocument.filereader.utils.FilesUtils
import com.pdfeditor.readdocument.filereader.value.Default.IntentKeys.FILES_MODEL
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.io.File

@AndroidEntryPoint
class SearchFragment: BaseFragment<FragmentSearchBinding>() {
    private val viewmodel: SearchViewModel by viewModels()
    private lateinit var filesAdapter : FilesAdapter

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentSearchBinding {
        return FragmentSearchBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        filesAdapter = FilesAdapter(
            onItemClick = {
                if (!File(it.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }

                viewmodel.updateFile(it.copy(isRecentFiles = true))
                when (it.type) {
                    "pdf" -> {
                        safeNavigateParentNav(SearchFragmentDirections.actionSearchFragmentToEditPdfFragment(it))
                    }
                    else -> {
                        launchActivity(Bundle().apply { putParcelable(FILES_MODEL, it) }, OfficeViewActivity::class.java)
                    }
                }
            },
            onClickFavorite = {
                if (!File(it.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }
                viewmodel.updateFile(it.copy(isFav = !it.isFav))
            },
            onClickMoreAction = { fileInBottomSheet ->
                if (!File(fileInBottomSheet.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }
                MoreActionBottomSheet(
                    fileInBottomSheet,
                    onClickFavorite = { file, isFav ->
                        if (!File(fileInBottomSheet.path).exists()) {
                            toast(getString(R.string.file_not_found))
                            return@MoreActionBottomSheet
                        }
                        viewmodel.updateFile(file.copy(isFav = isFav))
                    },
                    onClickRename = { fileRename ->
                        RenameBottomSheet(fileRename, onClickRename = { newName ->
                            viewmodel.updateFile(fileRename.copy(name = newName))
                        }).show(childFragmentManager, "RenameBottomSheet")
                    },
                    onClickShare = { fileShare ->
                        when (val shareResult =
                            FilesUtils.shareFileWithPath(requireActivity(), fileShare.path)) {
                            is FilesResult.Success -> {
                                toast(getString(R.string.the_file_has_been_prepared))
                            }

                            is FilesResult.Error -> {
                                toast(shareResult.exception.message.toString())
                            }
                        }
                    },
                    onClickDelete = { fileDelete ->
                        DeleteDialog {
                            viewmodel.deleteFile(fileDelete)
                        }.show(childFragmentManager, "DeleteDialogFragment")
                    },
                    onClickMoreInfo = { fileInfo ->
                        MoreInfoDialog(fileInfo).show(childFragmentManager, "MoreInfoDialogFragment")
                    }
                ).show(childFragmentManager, "MoreActionBottomSheet")}
        )
        binding.rvFiles.adapter = filesAdapter

        binding.edSearch.addTextChangedListener {
            viewmodel.updateSearchQuery(it.toString().trim())
            binding.ivClearText.visibility = if (it.isNullOrEmpty()) View.INVISIBLE else View.VISIBLE
        }

        binding.ivClearText.setOnClickListener {
            viewmodel.updateSearchQuery("")
            binding.edSearch.text.clear()
            binding.edSearch.clearFocus()
        }

        binding.ivBack.tap {
            popBackStack()
        }
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {
        lifecycleScope.launch(exceptionHandler) {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewmodel.loadingState.collect {
                        if (it) showLoading() else dismissLoading()
                    }
                }
                launch {
                    viewmodel.uiStore.collect {
                        val isEmptyListFiltered = viewmodel.currentState.listFilesFiltered.isEmpty()
                        val isEmptyQuery = viewmodel.currentState.searchQuery.isEmpty()

                        binding.apply {
                            when {
                                it.listFiles.isEmpty() -> {
                                    llEmpty.visible()
                                    rvFiles.gone()
                                }

                                isEmptyListFiltered && isEmptyQuery -> {
                                    filesAdapter.submitList(viewmodel.currentState.listFiles)
                                    llEmpty.gone()
                                    rvFiles.visible()
                                }

                                isEmptyListFiltered && !isEmptyQuery -> {
                                    llEmpty.visible()
                                    rvFiles.gone()
                                }

                                else -> {
                                    filesAdapter.submitList(viewmodel.currentState.listFilesFiltered)
                                    llEmpty.gone()
                                    rvFiles.visible()
                                }
                            }
                        }
                    }
                }
                launch {
                    viewmodel.errorLiveEvent.observe(viewLifecycleOwner) {
                        toast(it.message.toString())
                    }
                }
            }
        }
    }
}
package com.pdfeditor.readdocument.filereader.ui.feature.main.favorite

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.transition.MaterialFadeThrough
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.data.result.FilesResult
import com.pdfeditor.readdocument.filereader.databinding.FragmentFavoriteBinding
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.MoreActionBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.RenameBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.SortBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.DeleteDialog
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.MoreInfoDialog
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainFragmentDirections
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
class FavoriteFragment : BaseFragment<FragmentFavoriteBinding>() {
    private lateinit var filesAdapter: FilesAdapter
    private val viewmodel: FavoriteViewModel by viewModels()
    private lateinit var renameBottomSheet : RenameBottomSheet

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentFavoriteBinding {
        return FragmentFavoriteBinding.inflate(inflater, container, false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enterTransition = MaterialFadeThrough().apply {
            duration = 350L
        }
        returnTransition = MaterialFadeThrough().apply {
            duration = 350L
        }
    }

    override fun initView() {
        filesAdapter = FilesAdapter(
            onItemClick = {
                if (!File(it.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }
                viewmodel.updateFile(file = it.copy(isRecentFiles = true))
                when (it.type) {
                    "pdf" -> {
                        safeNavigateParentNav(MainFragmentDirections.actionMainFragmentToEditPdfFragment(it))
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
            onClickMoreAction = {fileInBottomSheet ->
                if (!File(fileInBottomSheet.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }
                MoreActionBottomSheet(
                    fileInBottomSheet,
                    onClickFavorite = { file, isFav ->
                        if (!File(file.path).exists()) {
                            toast(getString(R.string.file_not_found))
                            return@MoreActionBottomSheet
                        }
                        viewmodel.updateFile(file.copy(isFav = isFav))
                    },
                    onClickRename = { fileRename ->
                        RenameBottomSheet(fileRename, onClickRename = { newName ->
                            viewmodel.renameFile(newName, fileRename)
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
                ).show(childFragmentManager, "MoreActionBottomSheet")
            }
        )
        binding.apply {
            rvFiles.adapter = filesAdapter

            listOf(ivArrowDown, tvSort).forEach {
                it.tap {
                    SortBottomSheet(viewmodel.currentState.sortType, onSelectTypeSort = { type ->
                        viewmodel.updateSortType(type)
                    }).show(childFragmentManager, "SortBottomSheet")
                }
            }
        }

    }

    override fun initClickListener() {

    }

    @SuppressLint("SetTextI18n")
    override fun dataCollect() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewmodel.uiStore.collect {
                    binding.tvCount.text = "${it.listFavoriteFiles.size} " + getString(R.string.files)
                    filesAdapter.submitList(viewmodel.listSorted())

                    if (it.listFavoriteFiles.isEmpty() || !permissionUtils.isGrantAllFilesPermissionStorage()) {
                        binding.rvFiles.gone()
                        binding.llCountAndSort.gone()
                        binding.llEmpty.visible()
                    } else {
                        binding.rvFiles.visible()
                        binding.llCountAndSort.visible()
                        binding.llEmpty.gone()
                    }
                }
            }
        }
    }
}
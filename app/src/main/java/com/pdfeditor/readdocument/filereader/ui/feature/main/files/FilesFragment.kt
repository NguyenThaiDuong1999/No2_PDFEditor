package com.pdfeditor.readdocument.filereader.ui.feature.main.files

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.data.result.FilesResult
import com.pdfeditor.readdocument.filereader.databinding.FragmentFilesBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.AdsHelper
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.MoreActionBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.RenameBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.SortBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.DeleteDialog
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.MoreInfoDialog
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.WarningPermissionDialogFragment
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainFragmentDirections
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.ALL
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.EXCEL
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.PDF
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.PPT
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.RECENT
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.WORD
import com.pdfeditor.readdocument.filereader.ui.feature.office_view.OfficeViewActivity
import com.pdfeditor.readdocument.filereader.utils.FilesUtils
import com.pdfeditor.readdocument.filereader.value.Default
import com.pdfeditor.readdocument.filereader.value.Default.IntentKeys.FILES_MODEL
import com.pdfeditor.readdocument.filereader.widget.animatedBackgroundChange
import com.pdfeditor.readdocument.filereader.widget.callMultiplePermissions
import com.pdfeditor.readdocument.filereader.widget.goToSetting
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.tapShort
import com.pdfeditor.readdocument.filereader.widget.toast
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.io.File

@AndroidEntryPoint
class FilesFragment : BaseFragment<FragmentFilesBinding>() {
    private lateinit var typeAdapter: FilesTypeAdapter
    private lateinit var filesAdapter: FilesAdapter
    private val viewmodel: FilesViewModel by viewModels()
    private val activityViewModel: ContainerViewModel by activityViewModels()
    private val callStoragePermission = callMultiplePermissions {}

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentFilesBinding {
        return FragmentFilesBinding.inflate(inflater, container, false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewmodel.processIntent(FilesUiIntent.InsertListType)
    }

    override fun initView() {
        typeAdapter = FilesTypeAdapter(onItemClick = {
            viewmodel.processIntent(FilesUiIntent.SelectType(it))
            when(it.type) {
                ALL -> {
                    requireContext().logEvent(EventName.home_all_click)
                }
                PDF -> {
                    requireContext().logEvent(EventName.home_PDF_click)
                }
                PPT -> {
                    requireContext().logEvent(EventName.home_PPT_click)
                }
                WORD -> {
                    requireContext().logEvent(EventName.home_word_click)
                }
                EXCEL -> {
                    requireContext().logEvent(EventName.home_exel_click)
                }
            }
        })

        filesAdapter = FilesAdapter(
            onItemClick = {
                requireContext().logEvent(EventName.file_click)

                if (!File(it.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }

                viewmodel.processIntent(FilesUiIntent.Update(it.copy(isRecentFiles = true)))
                when (it.type) {
                    "pdf" -> {
                        safeNavigateParentNav(
                            MainFragmentDirections.actionMainFragmentToEditPdfFragment(
                                it
                            )
                        )
                    }

                    else -> {
                        launchActivity(
                            Bundle().apply { putParcelable(FILES_MODEL, it) },
                            OfficeViewActivity::class.java
                        )
                    }
                }
            },
            onClickFavorite = {
                requireContext().logEvent(EventName.home_favorite_click)

                if (!File(it.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }
                viewmodel.processIntent(FilesUiIntent.Update(it.copy(isFav = !it.isFav)))
            },
            onClickMoreAction = { fileInBottomSheet ->
                if (!File(fileInBottomSheet.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }
                MoreActionBottomSheet(
                    fileInBottomSheet,
                    onClickFavorite = { file, isFav ->
                        viewmodel.processIntent(FilesUiIntent.Update(file.copy(isFav = isFav)))
                    },
                    onClickRename = { fileRename ->
                        requireContext().logEvent(EventName.rename_click)

                        RenameBottomSheet(fileRename, onClickRename = { newName ->
                            viewmodel.processIntent(FilesUiIntent.Rename(newName, fileRename))
                        }).show(childFragmentManager, "RenameBottomSheet")
                    },
                    onClickShare = { fileShare ->
                        requireContext().logEvent(EventName.share_file_click)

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
                        requireContext().logEvent(EventName.delete_file_click)

                        DeleteDialog {
                            viewmodel.processIntent(FilesUiIntent.Delete(fileDelete))
                        }.show(childFragmentManager, "DeleteDialogFragment")
                    },
                    onClickMoreInfo = { fileInfo ->
                        requireContext().logEvent(EventName.more_info_click)

                        MoreInfoDialog(fileInfo).show(
                            childFragmentManager,
                            "MoreInfoDialogFragment"
                        )
                    }
                ).show(childFragmentManager, "MoreActionBottomSheet")
            }
        )

        binding.apply {
            rvType.adapter = typeAdapter
            rvType.itemAnimator = null
            rvFiles.adapter = filesAdapter
            swipeRefresh.setOnRefreshListener {
                if (permissionUtils.isGrantAllFilesPermissionStorage()) {
                    viewmodel.processIntent(FilesUiIntent.InsertListFiles)
                } else {
                    binding.swipeRefresh.isRefreshing = false
                }
            }
            swipeRefresh.setColorSchemeResources(
                R.color.app_color
            )
        }
    }

    override fun initClickListener() {
        binding.apply {
            ivSearch.tap {
                requireContext().logEvent(EventName.home_search_click)
                safeNavigateParentNav(MainFragmentDirections.actionMainFragmentToSearchFragment())
            }
            listOf(ivArrowDown, tvSort).forEach {
                it.tapShort {
                    SortBottomSheet(viewmodel.currentState.sortType, onSelectTypeSort = { type ->
                        viewmodel.processIntent(FilesUiIntent.Sort(type))
                    }).show(childFragmentManager, "SortBottomSheet")
                }
            }
            tvAllow.tap {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    AdsHelper.disableResume(requireActivity())
                    val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
                    val uri = Uri.fromParts("package", requireContext().packageName, null)
                    intent.data = uri
                    if (intent.resolveActivity(requireContext().packageManager) != null) {
                        startActivity(intent)
                    }
                } else {
                    if (permissionUtils.canShowAllListPermissionDialogSystem(Default.STORAGE_PERMISSION_API_SMALLER_30)) {
                        WarningPermissionDialogFragment {
                            requireContext().goToSetting(requireActivity())
                        }.show(childFragmentManager, javaClass.name)
                    } else {
                        callStoragePermission.launch(Default.STORAGE_PERMISSION_API_SMALLER_30)
                    }
                }
            }
        }
    }

    @SuppressLint("SetTextI18n")
    override fun dataCollect() {
        lifecycleScope.launch {
            launch {
                repeatOnLifecycle(Lifecycle.State.RESUMED) {
                    if (permissionUtils.isGrantAllFilesPermissionStorage()) {
                        binding.apply {
                            llPermission.gone()
                            llCountAndSort.visible()
                            rvFiles.visible()
                        }
                    } else {
                        binding.apply {
                            llPermission.visible()
                            llCountAndSort.gone()
                            rvFiles.gone()
                        }
                    }
                }
            }

            launch {
                repeatOnLifecycle(Lifecycle.State.STARTED) {
                    if (permissionUtils.isGrantAllFilesPermissionStorage() && !activityViewModel.currentState.isInsertedFiles) {
                        viewmodel.processIntent(FilesUiIntent.InsertListFiles)
                        activityViewModel.setStateInsertedFiles()
                    }
                    launch {
                        activityViewModel.uiStore.collect {
                            if (permissionUtils.isGrantAllFilesPermissionStorage() && it.isRefreshData) {
                                viewmodel.processIntent(FilesUiIntent.InsertListFiles)
                                activityViewModel.setStateRefreshData(false)
                            }
                        }
                    }
                    launch {
                        viewmodel.uiStore.collect {
                            binding.tvCount.text =
                                "${it.listFilesFiltered.size} " + getString(R.string.files)

                            val drawableRes = when (it.filesTypeSelected) {
                                PPT -> R.drawable.banner_ppt
                                WORD -> R.drawable.banner_word
                                EXCEL -> R.drawable.banner_excel
                                RECENT -> R.drawable.banner_recent
                                else -> R.drawable.banner_pdf
                            }

                            binding.clTop.animatedBackgroundChange(drawableRes)

                            if (it.listFilesFiltered.isEmpty()) {
                                if (permissionUtils.isGrantAllFilesPermissionStorage()) {
                                    binding.llEmpty.visible()
                                }
                                binding.rvFiles.gone()
                                binding.llCountAndSort.gone()
                            } else {
                                binding.llEmpty.gone()
                                if (permissionUtils.isGrantAllFilesPermissionStorage()) {
                                    binding.rvFiles.visible()
                                    binding.llCountAndSort.visible()
                                }
                            }

                            typeAdapter.submitList(it.listType)
                            filesAdapter.submitList(viewmodel.listSorted())

                            if (it.filesTypeSelected == RECENT) {
                                binding.rvType.scrollToPosition(it.listType.size - 1)
                                binding.tvHeader.setTextColor(android.graphics.Color.parseColor("#374151"))
                                binding.ivSearch.setImageResource(R.drawable.ic_search_color_700)
                            } else {
                                binding.tvHeader.setTextColor(android.graphics.Color.parseColor("#FFFFFF"))
                                binding.ivSearch.setImageResource(R.drawable.ic_search_files)
                            }
                        }
                    }
                    launch {
                        viewmodel.loadingState.collect {
                            if (it) {
                                showLoading()
                            } else {
                                dismissLoading()
                                binding.swipeRefresh.isRefreshing = false
                            }
                        }
                    }
                    launch {
                        viewmodel.errorLiveEvent.observe(this@FilesFragment) {
                            toast(it.message.toString())
                        }
                    }
                }
            }
        }
    }
}
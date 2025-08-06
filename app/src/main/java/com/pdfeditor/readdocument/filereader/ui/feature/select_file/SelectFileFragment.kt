package com.pdfeditor.readdocument.filereader.ui.feature.select_file

import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.navArgs
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentSelectFileBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.RenameBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.SetNameBottomSheet
import com.pdfeditor.readdocument.filereader.ui.feature.image_selected.ImageSelectedFragmentDirections
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesAdapter
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.EXCEL
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.PDF
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesUiState.Companion.WORD
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_EXCEL_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_IMAGE_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_WORD_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.MERGE_PDF
import com.pdfeditor.readdocument.filereader.value.Default.SELECT_MULTIPLE_ITEM
import com.pdfeditor.readdocument.filereader.value.Default.SELECT_ONE_ITEM
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.io.File

@AndroidEntryPoint
class SelectFileFragment : BaseFragment<FragmentSelectFileBinding>() {
    private val viewmodel: SelectFileViewModel by viewModels()
    private val args: SelectFileFragmentArgs by navArgs()
    private lateinit var filesAdapter: FilesAdapter
    private lateinit var setNameBottomSheet : SetNameBottomSheet

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentSelectFileBinding {
        return FragmentSelectFileBinding.inflate(inflater, container, false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        when (args.option) {
            MERGE_PDF -> {
                viewmodel.setTypeFilter(PDF)
            }

            CONVERT_WORD_TO_PDF -> {
                viewmodel.setTypeFilter(WORD)
            }

            CONVERT_EXCEL_TO_PDF -> {
                viewmodel.setTypeFilter(EXCEL)
            }
        }

        setNameBottomSheet = SetNameBottomSheet(onClickSetName = {
            val listPath: List<String> = viewmodel.currentState.listFiles.filter { filesModel -> filesModel.isSelected }.map { filesModel -> filesModel.path }
            val arrayPath: Array<String> = listPath.toTypedArray()
            safeNavigate(SelectFileFragmentDirections.actionSelectFileFragmentToFragmentMerging(arrayPathPdf = arrayPath, pathFilePdfMerge =  it))
        })
    }

    override fun initView() {
        requireContext().logEvent(EventName.convert_select_file_view)

        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        if (args.option == MERGE_PDF) {
            binding.llMerge.visible()
        }

        filesAdapter = FilesAdapter(
            typeItemView = if (args.option == MERGE_PDF) SELECT_MULTIPLE_ITEM else SELECT_ONE_ITEM,
            onItemClick = {
                requireContext().logEvent(EventName.convert_select_flie_click)

                if (!File(it.path).exists()) {
                    toast(getString(R.string.file_not_found))
                    return@FilesAdapter
                }
                when (args.option) {
                    MERGE_PDF -> {
                        viewmodel.updateStateFile(it)
                    }

                    CONVERT_WORD_TO_PDF -> {
                        safeNavigate(
                            SelectFileFragmentDirections.actionSelectFileFragmentToConvertingFragment(
                                CONVERT_WORD_TO_PDF,
                                it.path
                            )
                        )
                    }

                    CONVERT_EXCEL_TO_PDF -> {
                        safeNavigate(
                            SelectFileFragmentDirections.actionSelectFileFragmentToConvertingFragment(
                                CONVERT_EXCEL_TO_PDF,
                                it.path
                            )
                        )
                    }
                }
            }
        )

        binding.rvFiles.adapter = filesAdapter

        binding.edSearch.addTextChangedListener {
            viewmodel.updateSearchQuery(it.toString().trim())
            binding.ivClearText.visibility =
                if (it.isNullOrEmpty()) View.INVISIBLE else View.VISIBLE
        }

        binding.ivClearText.setOnClickListener {
            viewmodel.updateSearchQuery("")
            binding.edSearch.text.clear()
            binding.edSearch.clearFocus()
        }

        binding.ivBack.tap {
            popBackStack()
        }

        binding.tvMerge.tap {
            setNameBottomSheet.show(childFragmentManager, setNameBottomSheet.tag)
        }
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {
        lifecycleScope.launch(exceptionHandler) {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewmodel.uiStore.collect {
                    if (permissionUtils.isGrantAllFilesPermissionStorage()) {
                        val isEmptyListFiltered = viewmodel.currentState.listFilesFiltered.isEmpty()
                        val isEmptyQuery = viewmodel.currentState.searchQuery.isEmpty()
                        binding.apply {
                            if (args.option == MERGE_PDF) {
                                if (it.listFiles.filter { filesModel -> filesModel.isSelected }.size > 1) {
                                    tvMerge.isEnabled = true
                                    tvMerge.setBackgroundResource(R.drawable.bg_btn_app_gradient)
                                } else {
                                    tvMerge.isEnabled = false
                                    tvMerge.setBackgroundResource(R.drawable.bg_btn_disable)
                                }
                            }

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
                    } else {
                        binding.rvFiles.gone()
                        binding.llEmpty.visible()
                    }
                }
            }
        }
    }
}
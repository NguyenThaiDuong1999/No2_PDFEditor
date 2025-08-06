package com.pdfeditor.readdocument.filereader.ui.feature.main.tools

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import com.google.android.material.transition.MaterialFadeThrough
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentToolsBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainFragmentDirections
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_EXCEL_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_WORD_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.MERGE_PDF
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ToolsFragment: BaseFragment<FragmentToolsBinding>() {
    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentToolsBinding {
        return FragmentToolsBinding.inflate(inflater, container, false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        loadInter(RemoteName.CONVERT_FILE)
        enterTransition = MaterialFadeThrough().apply {
            duration = 350L
        }
        returnTransition = MaterialFadeThrough().apply {
            duration = 350L
        }
    }

    override fun initView() {
        binding.apply {
            clMergePdf.tap {
                showInter(RemoteName.CONVERT_FILE, isReloadAds = true) {
                    requireContext().logEvent(EventName.tool_merge_PDF_file_click)
                    safeNavigateParentNav(MainFragmentDirections.actionMainFragmentToSelectFileFragment(MERGE_PDF))
                }
            }
            clWordToPdf.tap {
                showInter(RemoteName.CONVERT_FILE, isReloadAds = true) {
                    requireContext().logEvent(EventName.tool_word_PDF_click)
                    safeNavigateParentNav(MainFragmentDirections.actionMainFragmentToSelectFileFragment(CONVERT_WORD_TO_PDF))
                }
            }
            clExcelToPdf.tap {
                showInter(RemoteName.CONVERT_FILE, isReloadAds = true) {
                    requireContext().logEvent(EventName.tool_elxel_PDF_click)
                    safeNavigateParentNav(MainFragmentDirections.actionMainFragmentToSelectFileFragment(CONVERT_EXCEL_TO_PDF))
                }
            }
            clImageToPdf.tap {
                showInter(RemoteName.CONVERT_FILE, isReloadAds = true) {
                    requireContext().logEvent(EventName.tool_image_click)
                    safeNavigateParentNav(MainFragmentDirections.actionMainFragmentToSelectImageFragment())
                }
            }
        }
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {

    }
}
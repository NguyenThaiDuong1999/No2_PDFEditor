package com.pdfeditor.readdocument.filereader.ui.components.dialogs

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseDialogFragment
import com.pdfeditor.readdocument.filereader.databinding.DialogSearchPageBinding
import com.pdfeditor.readdocument.filereader.widget.getTextEx
import com.pdfeditor.readdocument.filereader.widget.isNumber
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast

class SearchPageDialog(private val onSearch: (Int) -> Unit): BaseDialogFragment<DialogSearchPageBinding>(true) {
    override fun initView() {
        binding.apply {
            tvOk.tap {
                if (!edSearchPage.getTextEx().isNumber()) {
                    toast(getString(R.string.please_enter_number))
                    return@tap
                }
                dismiss()
                onSearch(edSearchPage.getTextEx().toInt())
            }
            tvCancel.tap {
                dismiss()
            }
        }
    }

    override fun dataCollect() {

    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): DialogSearchPageBinding {
        return DialogSearchPageBinding.inflate(inflater, container, false)
    }
}
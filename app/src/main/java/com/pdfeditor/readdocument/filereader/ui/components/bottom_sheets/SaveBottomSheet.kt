package com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.base.BaseBottomSheetDialog
import com.pdfeditor.readdocument.filereader.databinding.BottomSheetSaveBinding
import com.pdfeditor.readdocument.filereader.widget.tap

class SaveBottomSheet(
    private val onClickSave: () -> Unit,
    private val onClickSaveAs: () -> Unit,
): BaseBottomSheetDialog<BottomSheetSaveBinding>(true) {
    override fun initView() {
        binding.apply {
            tvSaveAs.tap {
                onClickSaveAs()
            }
            tvSave.tap {
                onClickSave()
            }
            tvCancel.tap {
                dismiss()
            }
        }
    }

    override fun initClickListener() {

    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): BottomSheetSaveBinding {
        return BottomSheetSaveBinding.inflate(inflater, container, false)
    }
}
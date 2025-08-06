package com.pdfeditor.readdocument.filereader.ui.components.dialogs

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.base.BaseDialogFragment
import com.pdfeditor.readdocument.filereader.databinding.DialogDeleteBinding
import com.pdfeditor.readdocument.filereader.widget.tap

class DeleteDialog(
    private val onClickDelete: () -> Unit
): BaseDialogFragment<DialogDeleteBinding>(true) {
    override fun initView() {
        binding.apply {
            tvDelete.tap {
                dismiss()
                onClickDelete()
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
        container: ViewGroup?
    ): DialogDeleteBinding {
        return DialogDeleteBinding.inflate(inflater, container, false)
    }
}
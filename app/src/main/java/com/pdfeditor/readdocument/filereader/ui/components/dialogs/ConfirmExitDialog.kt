package com.pdfeditor.readdocument.filereader.ui.components.dialogs

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.base.BaseDialogFragment
import com.pdfeditor.readdocument.filereader.databinding.DialogConfirmExitBinding
import com.pdfeditor.readdocument.filereader.widget.tap

class ConfirmExitDialog(private val onExit: () -> Unit): BaseDialogFragment<DialogConfirmExitBinding>(true) {
    override fun initView() {
        binding.tvExit.tap {
            dismiss()
            onExit()
        }
        binding.tvCancel.tap {
            dismiss()
        }
    }

    override fun dataCollect() {

    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): DialogConfirmExitBinding {
        return DialogConfirmExitBinding.inflate(inflater, container, false)
    }
}
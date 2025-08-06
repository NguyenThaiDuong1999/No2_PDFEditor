package com.pdfeditor.readdocument.filereader.ui.components.dialogs

import android.content.Context
import android.view.LayoutInflater
import com.pdfeditor.readdocument.filereader.base.BaseDialog
import com.pdfeditor.readdocument.filereader.databinding.DialogLoadingBinding

class LoadingDialog(context: Context) : BaseDialog<DialogLoadingBinding>(context, false) {
    override fun initView() {

    }

    override fun initClickListener() {

    }

    override fun setViewBinding(
        inflater: LayoutInflater,
    ): DialogLoadingBinding {
        return DialogLoadingBinding.inflate(inflater)
    }
}
package com.pdfeditor.readdocument.filereader.ui.components.dialogs

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseDialogFragment
import com.pdfeditor.readdocument.filereader.databinding.DialogConvertErrorBinding
import com.pdfeditor.readdocument.filereader.widget.tap

class ConvertErrorDialog(private val isConvert: Boolean = true, private val onTryAgain: () -> Unit): BaseDialogFragment<DialogConvertErrorBinding>(false) {
    override fun initView() {
        binding.apply {
            if (!isConvert) {
                tvContent.text = getString(R.string.we_couldn_t_merge_your_file_nplease_try_again)
            }
            tvTryAgain.tap {
                dismiss()
                onTryAgain()
            }
        }
    }

    override fun dataCollect() {

    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): DialogConvertErrorBinding {
        return DialogConvertErrorBinding.inflate(inflater, container, false)
    }
}
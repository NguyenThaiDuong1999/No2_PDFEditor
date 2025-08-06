package com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets

import android.os.Environment
import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseBottomSheetDialog
import com.pdfeditor.readdocument.filereader.databinding.BottomSheetSetNameBinding
import com.pdfeditor.readdocument.filereader.widget.getTextEx
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast
import java.io.File

class SetNameBottomSheet(
    private val onClickSetName: (String) -> Unit
): BaseBottomSheetDialog<BottomSheetSetNameBinding>(true) {

    override fun initView() {
        binding.apply {
            tvCancel.tap {
                dismiss()
            }

            tvOk.tap {
                val inputName = edRename.getTextEx()
                if (inputName.isNotEmpty()) {
                    val pathUserSet = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).toString() + "/" + inputName + ".pdf"
                    if (File(pathUserSet).exists()) {
                        toast(getString(R.string.file_name_already_exist))
                        return@tap
                    }
                    dismiss()
                    onClickSetName(pathUserSet)
                } else {
                    toast(getString(R.string.please_enter_your_file_name))
                }
            }
        }
    }

    override fun initClickListener() {

    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): BottomSheetSetNameBinding {
        return BottomSheetSetNameBinding.inflate(inflater, container, false)
    }

}
package com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseBottomSheetDialog
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.BottomSheetRenameBinding
import com.pdfeditor.readdocument.filereader.widget.getTextEx
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast
import java.io.File

class RenameBottomSheet(
    private val file: FilesModel,
    private val onClickRename: (String) -> Unit
): BaseBottomSheetDialog<BottomSheetRenameBinding>(true) {

    override fun initView() {
        binding.apply {
            val fileNameWithoutExtension = file.name.substringBeforeLast(".")

            edRename.setText(fileNameWithoutExtension)

            tvCancel.tap {
                dismiss()
            }

            tvOk.tap {
                val inputName = edRename.getTextEx()
                if (inputName.isNotEmpty()) {
                    if (inputName != fileNameWithoutExtension) {
                        val oldFile = File(file.path)
                        val newFile = File(oldFile.parent, inputName.trim() + file.type)

                        if (newFile.exists()) {
                            toast(getString(R.string.file_name_already_exist))
                            return@tap
                        }

                        onClickRename(inputName + "." + file.type)
                        toast(getString(R.string.rename_file_successfully))
                        dismiss()
                    } else {
                        toast(getString(R.string.please_enter_another_name))
                    }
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
        container: ViewGroup?
    ): BottomSheetRenameBinding {
        return BottomSheetRenameBinding.inflate(inflater, container, false)
    }
}
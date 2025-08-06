package com.pdfeditor.readdocument.filereader.ui.components.dialogs

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.base.BaseDialogFragment
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.DialogMoreInfoBinding
import com.pdfeditor.readdocument.filereader.widget.tap

class MoreInfoDialog(
    private val file: FilesModel
): BaseDialogFragment<DialogMoreInfoBinding>(true) {
    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): DialogMoreInfoBinding {
        return DialogMoreInfoBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        binding.apply {
            tvName.text = file.name
            tvDate.text = file.date
            tvSize.text = file.size
            tvStorage.text = file.path
            ivClose.tap {
                dismiss()
            }
        }
    }

    override fun dataCollect() {
    }
}
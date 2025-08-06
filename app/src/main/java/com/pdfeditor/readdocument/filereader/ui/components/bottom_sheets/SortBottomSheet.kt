package com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.base.BaseBottomSheetDialog
import com.pdfeditor.readdocument.filereader.databinding.BottomSheetShortBinding
import com.pdfeditor.readdocument.filereader.value.Default.A_TO_Z
import com.pdfeditor.readdocument.filereader.value.Default.NEW_TO_OLD
import com.pdfeditor.readdocument.filereader.value.Default.OLD_TO_NEW
import com.pdfeditor.readdocument.filereader.value.Default.Z_TO_A
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.visible

class SortBottomSheet(
    private val typeShort: String,
    private val onSelectTypeSort: (String) -> Unit
): BaseBottomSheetDialog<BottomSheetShortBinding>(true) {
    override fun initView() {
        goneAllImage()
        setSelectedImage()
    }

    private fun goneAllImage() {
        binding.apply {
            listOf(ivNewToOld, ivOldToNew, ivAToZ, ivZToA).forEach {
                it.gone()
            }
        }
    }

    private fun setSelectedImage(){
        binding.apply {
            when (typeShort) {
                NEW_TO_OLD -> {
                    ivNewToOld.visible()
                }
                OLD_TO_NEW -> {
                    ivOldToNew.visible()
                }
                A_TO_Z -> {
                    ivAToZ.visible()
                }
                Z_TO_A -> {
                    ivZToA.visible()
                }
            }
        }
    }

    override fun initClickListener() {
        binding.apply {
            clNewToOld.tap {
                dismiss()
                onSelectTypeSort(NEW_TO_OLD)
            }
            clOldToNew.tap {
                dismiss()
                onSelectTypeSort(OLD_TO_NEW)
            }
            clAToZ.tap {
                dismiss()
                onSelectTypeSort(A_TO_Z)
            }
            clZToA.tap {
                dismiss()
                onSelectTypeSort(Z_TO_A)
            }
        }
    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): BottomSheetShortBinding {
        return BottomSheetShortBinding.inflate(inflater, container, false)
    }
}
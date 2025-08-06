package com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets

import android.view.LayoutInflater
import android.view.ViewGroup
import com.ironsource.mediationsdk.f
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseBottomSheetDialog
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.BottomSheetMoreActionBinding
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.tapShort

class MoreActionBottomSheet(
    private val files: FilesModel,
    private val onClickFavorite: (FilesModel, Boolean) -> Unit,
    private val onClickRename: (FilesModel) -> Unit,
    private val onClickShare: (FilesModel) -> Unit,
    private val onClickDelete: (FilesModel) -> Unit,
    private val onClickMoreInfo: (FilesModel) -> Unit,
) : BaseBottomSheetDialog<BottomSheetMoreActionBinding>(true) {

    private var isFav = files.isFav

    override fun initView() {
        binding.apply {
            tvName.text = files.name
            tvDate.text = files.date
            tvSize.text = files.size
            ivFav.setImageResource(if (files.isFav) R.drawable.ic_fav_files_select else R.drawable.ic_fav_files)

            when(files.type) {
                "xlsx", "xls" -> {
                    ivFiles.setImageResource(R.drawable.ic_excel)
                }
                "pdf" -> {
                    ivFiles.setImageResource(R.drawable.ic_pdf)
                }
                "ppt", "pptx" -> {
                    ivFiles.setImageResource(R.drawable.ic_ppt)
                }
                "doc", "docx" -> {
                    ivFiles.setImageResource(R.drawable.ic_word)
                }
            }
        }
    }

    override fun initClickListener() {
        binding.apply {
            llRename.tap {
                dismiss()
                onClickRename(files)
            }
            llShare.tap {
                dismiss()
                onClickShare(files)
            }
            llDelete.tap {
                dismiss()
                onClickDelete(files)
            }
            llMoreInfo.tap {
                onClickMoreInfo(files)
            }
            ivFav.tapShort {
                isFav = !isFav
                onClickFavorite(files, isFav)
                ivFav.setImageResource(if (isFav) R.drawable.ic_fav_files_select else R.drawable.ic_fav_files)
            }
        }
    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): BottomSheetMoreActionBinding {
        return BottomSheetMoreActionBinding.inflate(inflater, container, false)
    }

}
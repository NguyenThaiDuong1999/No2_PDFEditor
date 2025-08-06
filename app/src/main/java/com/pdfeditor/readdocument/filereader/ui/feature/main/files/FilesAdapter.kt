package com.pdfeditor.readdocument.filereader.ui.feature.main.files

import android.graphics.Color
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseAdapter
import com.pdfeditor.readdocument.filereader.base.BaseViewHolder
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.ItemFilesBinding
import com.pdfeditor.readdocument.filereader.value.Default.NORMAL_ITEM
import com.pdfeditor.readdocument.filereader.value.Default.SELECT_MULTIPLE_ITEM
import com.pdfeditor.readdocument.filereader.value.Default.SELECT_ONE_ITEM
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.layoutInflate
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.visible

class FilesAdapter(
    private val typeItemView: String = NORMAL_ITEM,
    private val onItemClick: (FilesModel) -> Unit,
    private val onClickFavorite: (FilesModel) -> Unit = {},
    private val onClickMoreAction: (FilesModel) -> Unit = {}
) : BaseAdapter<FilesModel, FilesAdapter.FilesVH>() {
    inner class FilesVH(binding: ItemFilesBinding) :
        BaseViewHolder<FilesModel, ItemFilesBinding>(binding) {
        override fun bindData(data: FilesModel) {
            super.bindData(data)
            binding.apply {
                when(typeItemView) {
                    SELECT_ONE_ITEM -> {
                        ivFav.gone()
                        ivMore.gone()
                        ivSelect.gone()
                    }
                    SELECT_MULTIPLE_ITEM -> {
                        ivFav.gone()
                        ivMore.gone()
                        ivSelect.visible()
                        if (data.isSelected) {
                            ivSelect.setImageResource(R.drawable.checkbox_select)
                            tvName.setTextColor(Color.parseColor("#E42427"))
                        } else {
                            ivSelect.setImageResource(R.drawable.checkbox_normal)
                            tvName.setTextColor(Color.parseColor("#374151"))
                        }
                    }
                    NORMAL_ITEM -> {
                        ivFav.visible()
                        ivMore.visible()
                        ivSelect.gone()
                        ivFav.setImageResource(if (data.isFav) R.drawable.ic_fav_files_select else R.drawable.ic_fav_files)
                        ivFav.tap {
                            onClickFavorite(data)
                        }
                        ivMore.tap {
                            onClickMoreAction(data)
                        }
                    }
                }
                when (data.type) {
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
                tvName.text = data.name
                tvDate.text = data.date
                tvSize.text = data.size
            }
        }

        override fun onItemClickListener(data: FilesModel) {
            super.onItemClickListener(data)
            onItemClick(data)
        }
    }

    override fun viewHolder(viewType: Int, parent: ViewGroup): FilesVH {
        return FilesVH(ItemFilesBinding.inflate(parent.layoutInflate(), parent, false))
    }

    override fun layout(position: Int): Int {
        return R.layout.item_files
    }
}
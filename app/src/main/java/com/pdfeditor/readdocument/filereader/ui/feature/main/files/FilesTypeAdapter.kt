package com.pdfeditor.readdocument.filereader.ui.feature.main.files

import android.graphics.Color
import android.view.View.INVISIBLE
import android.view.View.VISIBLE
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseAdapter
import com.pdfeditor.readdocument.filereader.base.BaseViewHolder
import com.pdfeditor.readdocument.filereader.databinding.ItemTypeFilesBinding
import com.pdfeditor.readdocument.filereader.databinding.ItemTypeHistoryBinding
import com.pdfeditor.readdocument.filereader.model.FilesTypeModel
import com.pdfeditor.readdocument.filereader.widget.invisible
import com.pdfeditor.readdocument.filereader.widget.layoutInflate
import com.pdfeditor.readdocument.filereader.widget.visible

class FilesTypeAdapter(
    private val onItemClick: (FilesTypeModel) -> Unit
) : BaseAdapter<FilesTypeModel, BaseViewHolder<FilesTypeModel, *>>() {
    inner class FilesTypeViewHolder(binding: ItemTypeFilesBinding) :
        BaseViewHolder<FilesTypeModel, ItemTypeFilesBinding>(binding) {
        override fun bindData(data: FilesTypeModel) {
            super.bindData(data)
            binding.apply {
                tvName.text = context.getString(data.name)
                if (data.isSelected) {
                    vSelect.visible()
                    tvName.setTextColor(Color.parseColor("#FFFFFF"))
                } else {
                    vSelect.invisible()
                    tvName.setTextColor(Color.parseColor("#99FFFFFF"))
                }
                if (data.isSelectedRecentFiles) {
                    tvName.setTextColor(Color.parseColor("#9CA3AF"))
                }
            }
        }

        override fun onItemClickListener(data: FilesTypeModel) {
            super.onItemClickListener(data)
            onItemClick(data)
        }
    }

    inner class FilesTypeHistoryViewHolder(binding: ItemTypeHistoryBinding) :
        BaseViewHolder<FilesTypeModel, ItemTypeHistoryBinding>(binding) {
        override fun bindData(data: FilesTypeModel) {
            super.bindData(data)
            binding.apply {
                ivHistory.setImageResource(if (data.isSelected) R.drawable.ic_history_select else R.drawable.ic_history)
                vSelect.visibility = if (data.isSelected) VISIBLE else INVISIBLE
            }
        }

        override fun onItemClickListener(data: FilesTypeModel) {
            super.onItemClickListener(data)
            onItemClick(data)
        }
    }

    override fun viewHolder(viewType: Int, parent: ViewGroup): BaseViewHolder<FilesTypeModel, *> =
        if (viewType == R.layout.item_type_files) FilesTypeViewHolder(
            ItemTypeFilesBinding.inflate(
                parent.layoutInflate(),
                parent,
                false
            )
        ) else FilesTypeHistoryViewHolder(
            ItemTypeHistoryBinding.inflate(
                parent.layoutInflate(),
                parent,
                false
            )
        )

    override fun layout(position: Int): Int = if (listData.size - 1 == position) R.layout.item_type_history else R.layout.item_type_files
}
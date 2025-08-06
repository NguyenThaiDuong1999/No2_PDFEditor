package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall

import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseAdapter
import com.pdfeditor.readdocument.filereader.base.BaseViewHolder
import com.pdfeditor.readdocument.filereader.databinding.ItemAnswerBinding
import com.pdfeditor.readdocument.filereader.model.AnswerModel
import com.pdfeditor.readdocument.filereader.widget.layoutInflate

class UninstallAdapter(private val onClick: (AnswerModel, position: Int) -> Unit): BaseAdapter<AnswerModel, UninstallAdapter.AnswerVH>() {
    inner class AnswerVH(binding: ItemAnswerBinding): BaseViewHolder<AnswerModel, ItemAnswerBinding>(binding){
        override fun bindData(data: AnswerModel) {
            super.bindData(data)
            binding.apply {
                tvName.text = context.getString(data.name)
                if (data.isSelected) {
                    rdSelect.setImageResource(R.drawable.rd_select_why)
                } else {
                    rdSelect.setImageResource(R.drawable.rd_un_select_why)
                }
            }
        }

        override fun onItemClickListener(data: AnswerModel) {
            super.onItemClickListener(data)
            onClick(data.copy(isSelected = true), bindingAdapterPosition)
        }
    }

    override fun viewHolder(viewType: Int, parent: ViewGroup): AnswerVH {
        return AnswerVH(ItemAnswerBinding.inflate(parent.layoutInflate(), parent,false))
    }

    override fun layout(position: Int): Int {
        return R.layout.item_answer
    }
}
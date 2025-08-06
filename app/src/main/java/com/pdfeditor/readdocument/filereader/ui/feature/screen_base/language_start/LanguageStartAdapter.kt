package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start

import android.graphics.Color
import android.view.ViewGroup
import androidx.core.content.res.ResourcesCompat
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseAdapter
import com.pdfeditor.readdocument.filereader.base.BaseViewHolder
import com.pdfeditor.readdocument.filereader.databinding.ItemLanguageBinding
import com.pdfeditor.readdocument.filereader.model.LanguageModelNew
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.layoutInflate
import com.pdfeditor.readdocument.filereader.widget.visible

class LanguageStartAdapter(
    val onClick: (lang: LanguageModelNew) -> Unit
) : BaseAdapter<LanguageModelNew, LanguageStartAdapter.LanguageVH>() {

    inner class LanguageVH(binding: ItemLanguageBinding) :
        BaseViewHolder<LanguageModelNew, ItemLanguageBinding>(binding) {
        override fun bindData(data: LanguageModelNew) {
            super.bindData(data)
            binding.apply {
                data.image?.let { binding.civLogo.setImageResource(it) }
                binding.tvName.text = data.languageName

                binding.layoutItem.setOnClickListener { onClick(data) }

                if (data.isCheck) {
                    binding.layoutItem.setBackgroundResource(R.drawable.bg_item_language_select)
                    binding.tvName.typeface = ResourcesCompat.getFont(binding.root.context, R.font.poppins_semibold)
                    binding.tvName.setTextColor(Color.parseColor("#FFFFFF"))
                } else {
                    binding.layoutItem.setBackgroundResource(R.drawable.bg_item_language)
                    binding.tvName.typeface = ResourcesCompat.getFont(binding.root.context, R.font.poppins_semibold)
                    binding.tvName.setTextColor(Color.parseColor("#374151"))
                }

                if (data.isShowAnim) {
                    binding.animationView.visible()
                    binding.animationView.playAnimation()
                } else {
                    binding.animationView.gone()
                    binding.animationView.pauseAnimation()
                }
            }
        }

        override fun onItemClickListener(data: LanguageModelNew) {
            super.onItemClickListener(data)
            onClick.invoke(data)
        }
    }

    override fun viewHolder(viewType: Int, parent: ViewGroup): LanguageVH = LanguageVH(
        ItemLanguageBinding.inflate(parent.layoutInflate(), parent, false)
    )

    override fun layout(position: Int): Int = R.layout.item_language
}
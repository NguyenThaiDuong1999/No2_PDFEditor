package com.pdfeditor.readdocument.filereader.ui.feature.select_image

import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseAdapter
import com.pdfeditor.readdocument.filereader.base.BaseViewHolder
import com.pdfeditor.readdocument.filereader.databinding.ItemImageBinding
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.layoutInflate
import com.pdfeditor.readdocument.filereader.widget.loadImage
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.visible

class SelectImageAdapter(
    private val onItemClick: (ImageModel) -> Unit,
): BaseAdapter<ImageModel, SelectImageAdapter.ImageVH>() {
    inner class ImageVH(binding: ItemImageBinding): BaseViewHolder<ImageModel, ItemImageBinding>(binding) {
        override fun bindData(data: ImageModel) {
            super.bindData(data)
            binding.apply {
                if (data.path.isEmpty()) {
                    vSelect.gone()
                    tvCount.gone()
                    vStroke.gone()
                    ivImage.setImageResource(R.drawable.img_camera)
                } else {
                    loadImage(ivImage, data.path)
                    if (data.isSelected) {
                        tvCount.text = data.count.toString()
                        vSelect.gone()
                        vStroke.visible()
                        tvCount.visible()
                    } else {
                        vSelect.visible()
                        vStroke.gone()
                        tvCount.gone()
                    }
                }
            }
        }

        override fun onItemClickListener(data: ImageModel) {
            super.onItemClickListener(data)
            onItemClick(data)
        }
    }

    override fun viewHolder(viewType: Int, parent: ViewGroup): ImageVH {
        return ImageVH(ItemImageBinding.inflate(parent.layoutInflate(), parent, false))
    }

    override fun layout(position: Int): Int = R.layout.item_image


}
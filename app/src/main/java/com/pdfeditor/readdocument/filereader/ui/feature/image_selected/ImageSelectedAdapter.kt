package com.pdfeditor.readdocument.filereader.ui.feature.image_selected

import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseAdapter
import com.pdfeditor.readdocument.filereader.base.BaseViewHolder
import com.pdfeditor.readdocument.filereader.databinding.ItemImageSelectedBinding
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.ImageModel
import com.pdfeditor.readdocument.filereader.widget.layoutInflate
import com.pdfeditor.readdocument.filereader.widget.loadImage
import com.pdfeditor.readdocument.filereader.widget.tap

class ImageSelectedAdapter(
    private val onItemClick: (ImageModel) -> Unit,
    private val onDeleteImage: (ImageModel) -> Unit,
) : BaseAdapter<ImageModel, ImageSelectedAdapter.ImageSelectedVH>() {
    inner class ImageSelectedVH(binding: ItemImageSelectedBinding) :
        BaseViewHolder<ImageModel, ItemImageSelectedBinding>(binding) {
        override fun bindData(data: ImageModel) {
            super.bindData(data)
            binding.apply {
                loadImage(ivImage, data.path)
                tvCount.text = data.count.toString()
                ivDelete.tap {
                    onDeleteImage(data)
                }
            }
        }

        override fun onItemClickListener(data: ImageModel) {
            super.onItemClickListener(data)
            onItemClick(data)
        }
    }

    override fun viewHolder(viewType: Int, parent: ViewGroup): ImageSelectedVH {
        return ImageSelectedVH(
            ItemImageSelectedBinding.inflate(
                parent.layoutInflate(),
                parent,
                false
            )
        )
    }

    override fun layout(position: Int): Int = R.layout.item_image_selected
}
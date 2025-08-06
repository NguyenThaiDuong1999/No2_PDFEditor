package com.pdfeditor.readdocument.filereader.ui.components.views

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.databinding.BottomNavigationBinding
import com.pdfeditor.readdocument.filereader.value.Default.FAVORITE_FRAGMENT
import com.pdfeditor.readdocument.filereader.value.Default.FILES_FRAGMENT
import com.pdfeditor.readdocument.filereader.value.Default.SETTING_FRAGMENT
import com.pdfeditor.readdocument.filereader.value.Default.TOOLS_FRAGMENT
import com.pdfeditor.readdocument.filereader.widget.tap

class BottomNavView (context: Context, attrs: AttributeSet): LinearLayout(context,attrs) {

    var binding: BottomNavigationBinding?= null
    var onBottomClick: ((String) -> Unit) ?= null

    init {
        binding = BottomNavigationBinding.inflate(LayoutInflater.from(context), this, true)
        binding?.apply {
            llFiles.tap {
                unSelectAllItem()
                ivFiles.setImageResource(R.drawable.ic_files_select)
                tvFiles.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                onBottomClick?.invoke(FILES_FRAGMENT)
            }
            llFav.tap {
                unSelectAllItem()
                ivFav.setImageResource(R.drawable.ic_fav_select)
                tvFav.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                onBottomClick?.invoke(FAVORITE_FRAGMENT)
            }
            llTools.tap {
                unSelectAllItem()
                ivTools.setImageResource(R.drawable.ic_tools_select)
                tvTools.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                onBottomClick?.invoke(TOOLS_FRAGMENT)
            }
            llSettings.tap {
                unSelectAllItem()
                ivSetting.setImageResource(R.drawable.ic_settings_select)
                tvSetting.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                onBottomClick?.invoke(SETTING_FRAGMENT)
            }
        }
    }

    fun setSelected(name: String) {
        binding!!.apply {
            unSelectAllItem()
            when (name) {
                FILES_FRAGMENT -> {
                    ivFiles.setImageResource(R.drawable.ic_files_select)
                    tvFiles.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                }
                FAVORITE_FRAGMENT -> {
                    ivFav.setImageResource(R.drawable.ic_fav_select)
                    tvFav.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                }
                TOOLS_FRAGMENT -> {
                    ivTools.setImageResource(R.drawable.ic_tools_select)
                    tvTools.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                }
                SETTING_FRAGMENT -> {
                    ivSetting.setImageResource(R.drawable.ic_settings_select)
                    tvSetting.setTextColor(ContextCompat.getColor(context, R.color.app_color))
                }
            }
        }
    }

    private fun unSelectAllItem(){
        binding?.apply {
            ivFiles.setImageResource(R.drawable.ic_files)
            tvFiles.setTextColor(ContextCompat.getColor(context, R.color.color_300))
            ivFav.setImageResource(R.drawable.ic_fav)
            tvFav.setTextColor(ContextCompat.getColor(context, R.color.color_300))
            ivTools.setImageResource(R.drawable.ic_tools)
            tvTools.setTextColor(ContextCompat.getColor(context, R.color.color_300))
            ivSetting.setImageResource(R.drawable.ic_settings)
            tvSetting.setTextColor(ContextCompat.getColor(context, R.color.color_300))
        }
    }
}
package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.intro

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.databinding.ItemIntroAdsNativeBinding
import com.pdfeditor.readdocument.filereader.databinding.ItemIntroBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.AdsHelper
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName.NATIVE_INTRO_FULL
import com.pdfeditor.readdocument.filereader.model.IntroModel

class IntroAdapter(
    private val activity: AppCompatActivity,
    private val list: List<IntroModel> = emptyList(),
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    inner class IntroDefaultVH(val binding: ItemIntroBinding) :
        RecyclerView.ViewHolder(binding.root)

    inner class IntroAdsNativeVH(val binding: ItemIntroAdsNativeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            IntroType.DEFAULT.ordinal -> {
                val defaultBinding =
                    ItemIntroBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                IntroDefaultVH(defaultBinding)
            }

            IntroType.ADS.ordinal -> {
                val adsNativeBinding = ItemIntroAdsNativeBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                IntroAdsNativeVH(adsNativeBinding)
            }

            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun getItemViewType(position: Int): Int {
        return list[position].type.ordinal
    }

    @SuppressLint("InflateParams")
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val introModel: IntroModel = list[position]
        when (holder.itemViewType) {
            IntroType.DEFAULT.ordinal -> {
                val viewHolderDefault = holder as IntroDefaultVH
                viewHolderDefault.binding.apply {
                    ivIntro.setImageResource(introModel.image)
                    tvTitle.setText(introModel.title)
                    tvContent.setText(introModel.content)
                }
            }

            IntroType.ADS.ordinal -> {
                val viewHolderAdsNative = holder as IntroAdsNativeVH
                AdsHelper.loadNativeItem(activity, viewHolderAdsNative.binding.frAds, NATIVE_INTRO_FULL, R.layout.ads_shimmer_intro_full_screen, R.layout.ads_native_intro_full_screen){
                    notifyItemChanged(position)
                }
            }
        }
    }


}
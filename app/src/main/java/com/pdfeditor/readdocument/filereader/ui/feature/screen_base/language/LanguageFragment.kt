package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentLanguageBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity
import com.pdfeditor.readdocument.filereader.utils.SystemUtils
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LanguageFragment : BaseFragment<FragmentLanguageBinding>() {
    private lateinit var adapter: LanguageAdapter
    private var lang = "en"

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentLanguageBinding {
        return FragmentLanguageBinding.inflate(layoutInflater)
    }

    override fun initView() {

        adapter = LanguageAdapter(onClick = {
            lang = it.code
            adapter.setCheck(it.code)
            binding.ivCheck.visible()
        })

        binding.recyclerView.adapter = adapter
        binding.ivBack.tap {
            popBackStack()
        }
        binding.ivCheck.tap { selectLanguage() }
        val list = SystemUtils.listLanguage()
        Log.e("fjkdjfdksf", "getPreLanguage: ${SystemUtils.getPreLanguage(requireContext())}")
        list.forEach {
            if (it.code == SystemUtils.getPreLanguage(requireContext())) {
                lang = it.code
                it.active = true
                return@forEach
            }
        }
        adapter.addList(list)
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {

    }

    private fun selectLanguage() {
        SystemUtils.saveLocale(requireContext(), lang)
        launchActivity(ContainerActivity::class.java)
        requireActivity().finishAffinity()
    }
}
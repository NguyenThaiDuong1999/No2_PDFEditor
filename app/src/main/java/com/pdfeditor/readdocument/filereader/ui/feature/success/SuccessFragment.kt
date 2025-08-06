package com.pdfeditor.readdocument.filereader.ui.feature.success

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.setFragmentResult
import androidx.navigation.fragment.navArgs
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentSuccessBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.value.Default.KEY_REFRESH
import com.pdfeditor.readdocument.filereader.value.Default.REQUEST_KEY_REFRESH_IMAGE
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap

class SuccessFragment: BaseFragment<FragmentSuccessBinding>() {
    private val args: SuccessFragmentArgs by navArgs()

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentSuccessBinding {
        return FragmentSuccessBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        if (!args.isConverted) {
            binding.tvTitle.text = getString(R.string.successfully_merged)
            binding.tvContent.text = getString(R.string.the_file_has_been_successfully_merged_and_saved_to_your_device)
        } else {
            requireContext().logEvent(EventName.convert_success_view)
        }
        binding.apply {
            tvViewPdf.tap {
                requireContext().logEvent(EventName.convert_view_PDF_click)
                safeNavigate(SuccessFragmentDirections.actionSuccessFragmentToEditPdfFragment(args.fileModel))
            }
            tvBackToHome.tap {
                requireContext().logEvent(EventName.convert_backtohome_click)
                setFragmentResult(REQUEST_KEY_REFRESH_IMAGE, Bundle().apply {
                    putBoolean(KEY_REFRESH, true)
                })
                popBackStack(R.id.mainFragment)
            }
        }
    }

    override fun initClickListener() {
    }

    override fun dataCollect() {
    }
}
package com.pdfeditor.readdocument.filereader.ui.feature.merging

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.FragmentMergingBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.merge_pdf.MergeFilesListener
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.merge_pdf.MergePdf
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.ConvertErrorDialog
import com.pdfeditor.readdocument.filereader.widget.toast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MergingFragment: BaseFragment<FragmentMergingBinding>() {
    private val args: MergingFragmentArgs by navArgs()
    private lateinit var convertErrorDialog: ConvertErrorDialog

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentMergingBinding {
        return FragmentMergingBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        convertErrorDialog = ConvertErrorDialog {
            popBackStack()
        }

        val arrayPathPdf = args.arrayPathPdf
        val pathFilePdfMerge = args.pathFilePdfMerge
        val nameFilePdfMerge = pathFilePdfMerge.substringAfterLast("/")

        binding.tvName.text = nameFilePdfMerge

        MergePdf(
            pathFilePdfMerge,
            false,
            requireContext().getString(R.string.app_name_original),
            object : MergeFilesListener {
                override fun mergeFinished(isSuccess: Boolean, path: String) {
                    if (isSuccess) {
                        safeNavigate(MergingFragmentDirections.actionFragmentMergingToSuccessFragment(
                            isConverted = false,
                            fileModel = FilesModel(path = path, name = nameFilePdfMerge)
                        ))
                    } else {
                        convertErrorDialog.show(childFragmentManager, convertErrorDialog.tag)
                        toast(getString(R.string.pdf_merged_failed))
                    }
                }

                override fun mergeStarted() {

                }

                override fun onProgress(str: String) {
                    lifecycleScope.launch {
                        binding.progressBar.progress = str.toInt()
                    }
                }
            },
            requireContext().getString(R.string.app_name_original)
        ).execute(*arrayPathPdf)
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {

    }
}
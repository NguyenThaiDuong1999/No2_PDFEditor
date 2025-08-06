package com.pdfeditor.readdocument.filereader.ui.feature.image_selected

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.setFragmentResultListener
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentImageSelectedBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.components.bottom_sheets.SetNameBottomSheet
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.ConfirmExitDialog
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_IMAGE_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.ID_IMAGE
import com.pdfeditor.readdocument.filereader.value.Default.KEY_REFRESH
import com.pdfeditor.readdocument.filereader.value.Default.NEW_PATH
import com.pdfeditor.readdocument.filereader.value.Default.REQUEST_KEY_CROP_RESULT
import com.pdfeditor.readdocument.filereader.value.Default.REQUEST_KEY_REFRESH_IMAGE
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ImageSelectedFragment : BaseFragment<FragmentImageSelectedBinding>() {
    private lateinit var imageSelectedAdapter: ImageSelectedAdapter
    private val activityViewModel: ContainerViewModel by activityViewModels()

    private lateinit var setNameBottomSheet: SetNameBottomSheet

    private val confirmExitDialog by lazy {
        ConfirmExitDialog {
            activityViewModel.deleteAllImage()
            popBackStack(R.id.mainFragment)
        }
    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentImageSelectedBinding {
        return FragmentImageSelectedBinding.inflate(inflater, container, false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setNameBottomSheet = SetNameBottomSheet(onClickSetName = {
            requireContext().logEvent(EventName.merge_save_click)

            safeNavigate(
                ImageSelectedFragmentDirections.actionImageSelectedFragmentToConvertingFragment(
                    CONVERT_IMAGE_TO_PDF,
                    filePath = it,
                    arrayPathPdf = activityViewModel.currentState.listImageSelected.map { image -> image.path }.toTypedArray()
                )
            )
            activityViewModel.deleteAllImage()
        })
    }

    override fun initView() {
        requireContext().logEvent(EventName.merge_image_view)

        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        imageSelectedAdapter = ImageSelectedAdapter(
            onItemClick = {
                safeNavigate(
                    ImageSelectedFragmentDirections.actionImageSelectedFragmentToCropImageFragment(
                        pathImage = it.path,
                        idImage = it.id
                    )
                )
            },
            onDeleteImage = {
                activityViewModel.deleteImage(it)
            }
        )

        binding.rvImage.adapter = imageSelectedAdapter
        binding.rvImage.itemAnimator = null

    }

    override fun initClickListener() {
        binding.ivBack.tap {
            confirmExitDialog.show(childFragmentManager, confirmExitDialog.tag)
        }
        binding.ivAdd.tap {
            val result = Bundle().apply {
                putBoolean(KEY_REFRESH, true)
            }
            setFragmentResult(REQUEST_KEY_REFRESH_IMAGE, result)
            popBackStack()
        }
        binding.tvConvert.tap {
            requireContext().logEvent(EventName.merge_converttoPDF_click)

            val listPath =
                activityViewModel.currentState.listImageSelected.map { image -> image.path }
            if (listPath.isEmpty()) {
                toast(getString(R.string.please_select_image))
                return@tap
            }
            setNameBottomSheet.show(childFragmentManager, setNameBottomSheet.tag)
        }
    }

    override fun dataCollect() {
        setFragmentResultListener(REQUEST_KEY_CROP_RESULT) { _, bundle ->
            val newPath = bundle.getString(NEW_PATH)
            val id = bundle.getString(ID_IMAGE)

            if (!newPath.isNullOrEmpty() && !id.isNullOrEmpty()) {
                val updatedList = activityViewModel.currentState.listImageSelected.map {
                    if (it.id == id) it.copy(path = newPath) else it
                }
                activityViewModel.updateListImage(updatedList)
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                activityViewModel.uiStore.collect {
                    imageSelectedAdapter.submitList(it.listImageSelected)
                    if (it.listImageSelected.isEmpty()) {
                        binding.llEmpty.visible()
                    } else {
                        binding.llEmpty.gone()
                    }
                }
            }
        }
    }
}
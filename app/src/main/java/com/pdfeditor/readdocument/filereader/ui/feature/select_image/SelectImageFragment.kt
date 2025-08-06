package com.pdfeditor.readdocument.filereader.ui.feature.select_image

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentSelectImageBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.AdsHelper
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel
import com.pdfeditor.readdocument.filereader.utils.FilesUtils
import com.pdfeditor.readdocument.filereader.value.Default.KEY_REFRESH
import com.pdfeditor.readdocument.filereader.value.Default.REQUEST_KEY_REFRESH_IMAGE
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.UUID

@AndroidEntryPoint
class SelectImageFragment : BaseFragment<FragmentSelectImageBinding>() {
    private val viewmodel: SelectImageViewModel by viewModels()
    private val activityViewModel: ContainerViewModel by activityViewModels()

    private lateinit var selectImageAdapter: SelectImageAdapter
    private lateinit var takePhotoLauncher: ActivityResultLauncher<Intent>
    private var _pathImageCaptured: String? = null

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentSelectImageBinding {
        return FragmentSelectImageBinding.inflate(inflater, container, false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewmodel.getAllImageInDevice()

        takePhotoLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                _pathImageCaptured?.let {
                    activityViewModel.insertListImage(listOf(ImageModel(id = UUID.randomUUID().toString(), path = it)))
                    safeNavigate(SelectImageFragmentDirections.actionSelectImageFragmentToImageSelectedFragment())
                } ?: toast(getString(R.string.cannot_take_photo))
            }
        }
    }

    override fun initView() {
        requireContext().logEvent(EventName.merge_select_image_view)

        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        selectImageAdapter = SelectImageAdapter(
            onItemClick = {
                if (it.path.isEmpty()) {
                    AdsHelper.disableResume(requireActivity())
                    takePhotoLauncher.launch(Intent(MediaStore.ACTION_IMAGE_CAPTURE).apply {
                        val file = FilesUtils.createImageCrop(requireContext())
                        _pathImageCaptured = file.absolutePath
                        putExtra(MediaStore.EXTRA_OUTPUT, FilesUtils.getUriFromFilePath(requireContext(), file.absolutePath))
                    })
                } else {
                    requireContext().logEvent(EventName.merge_select_image_click)
                    viewmodel.handleSelectImage(it)
                }
            }
        )
        binding.ivBack.tap {
            popBackStack()
        }

        binding.rvImage.adapter = selectImageAdapter
        binding.rvImage.itemAnimator = null

        binding.tvImport.tap {
            requireContext().logEvent(EventName.merge_import_image_click)
            activityViewModel.insertListImage(listImage = viewmodel.currentState.listImageInDevice.filter { image -> image.isSelected })
            safeNavigate(SelectImageFragmentDirections.actionSelectImageFragmentToImageSelectedFragment())
        }
    }

    override fun initClickListener() {

    }

    @SuppressLint("SetTextI18n")
    override fun dataCollect() {
        setFragmentResultListener(REQUEST_KEY_REFRESH_IMAGE) { _, bundle ->
            val isRefresh = bundle.getBoolean(KEY_REFRESH)
            if (isRefresh) {
                viewmodel.unselectAllImage()
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewmodel.uiStore.collect {
                        selectImageAdapter.submitList(it.listImageInDevice)

                        val listImageSelected = it.listImageInDevice.filter { image -> image.isSelected }

                        binding.tvImport.apply {
                            text = getString(R.string.import_text) + " (${listImageSelected.size})"
                            if (listImageSelected.isEmpty()) {
                                isEnabled = false
                                setBackgroundResource(R.drawable.bg_btn_disable)
                            } else {
                                isEnabled = true
                                setBackgroundResource(R.drawable.bg_btn_app_gradient)
                            }
                        }
                    }
                }
                launch {
                    viewmodel.loadingState.collect {
                        if (it) { showLoading() } else { dismissLoading() }
                    }
                }
            }
        }
    }
}
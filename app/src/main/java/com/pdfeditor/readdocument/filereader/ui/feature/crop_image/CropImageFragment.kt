package com.pdfeditor.readdocument.filereader.ui.feature.crop_image

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.setFragmentResult
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import com.isseiaoki.simplecropview.callback.CropCallback
import com.isseiaoki.simplecropview.callback.LoadCallback
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentCropImageBinding
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.utils.FilesUtils
import com.pdfeditor.readdocument.filereader.value.Default.ID_IMAGE
import com.pdfeditor.readdocument.filereader.value.Default.NEW_PATH
import com.pdfeditor.readdocument.filereader.value.Default.REQUEST_KEY_CROP_RESULT
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.loadImage
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.saveToFile
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.toast
import com.pdfeditor.readdocument.filereader.widget.visible
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CropImageFragment: BaseFragment<FragmentCropImageBinding>() {
    private val args : CropImageFragmentArgs by navArgs()
    private var isUseCrop = false
    private lateinit var sourceUri: Uri

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentCropImageBinding {
        return FragmentCropImageBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        sourceUri = FilesUtils.getUriFromFilePath(requireContext(), args.pathImage)

        binding.apply {
            loadImage(ivImage, args.pathImage)
            cropImageView.load(sourceUri).execute(
                object : LoadCallback {
                    override fun onSuccess() {
                        // do nothing
                    }

                    override fun onError(e: Throwable?) {
                        toast(getString(R.string.fail_to_load_photo))
                    }
                },
            )
            tvSave.tap {
                lifecycleScope.launch {
                    showLoading()
                }
                cropImageView.crop(sourceUri).execute(
                    object : CropCallback {
                        override fun onError(e: Throwable?) {
                            toast(getString(R.string.fail_to_crop_photo))
                            Log.d(this.javaClass.simpleName, "onError: ${e?.message}")
                            lifecycleScope.launch {
                                dismissLoading()
                            }
                        }

                        override fun onSuccess(cropped: Bitmap?) {
                            if (cropped == null) {
                                toast(getString(R.string.fail_to_crop_photo))
                                lifecycleScope.launch {
                                    dismissLoading()
                                }
                                return
                            }
                            lifecycleScope.launch(Dispatchers.IO) {
                                try {
                                    val file = FilesUtils.createImageCrop(requireContext())
                                    val saved = cropped.saveToFile(file.absolutePath, maxSize = 300)
                                    dismissLoading()
                                    if (saved) {
                                        withContext(Dispatchers.Main) {
                                            val result = Bundle().apply {
                                                putString(NEW_PATH, file.absolutePath)
                                                putString(ID_IMAGE, arguments?.getString(ID_IMAGE))
                                            }
                                            setFragmentResult(REQUEST_KEY_CROP_RESULT, result)
                                            popBackStack()
                                        }
                                    } else {
                                        withContext(Dispatchers.Main) {
                                            toast(getString(R.string.fail_to_crop_photo))
                                        }
                                    }
                                } catch (e: Exception) {
                                    Log.d(this.javaClass.simpleName, "onSuccess: ${e.message}")
                                    dismissLoading()
                                    withContext(Dispatchers.Main) {
                                        toast(getString(R.string.fail_to_crop_photo))
                                    }
                                }
                            }
                        }
                    },
                )
            }
            ivCrop.tap {
                requireContext().logEvent(EventName.merge_cut_click)
                isUseCrop = true
                tvSave.visible()
                cropImageView.visible()
                ivImage.gone()
                ivCrop.gone()
            }
            ivBack.tap {
                if (isUseCrop) {
                    tvSave.gone()
                    cropImageView.gone()
                    ivCrop.visible()
                    ivImage.visible()
                } else {
                    popBackStack()
                }
            }
        }
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {

    }
}
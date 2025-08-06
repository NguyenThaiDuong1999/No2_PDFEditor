package com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.navArgs
import com.artifex.mupdfdemo.Annotation
import com.artifex.mupdfdemo.FilePicker
import com.artifex.mupdfdemo.Hit
import com.artifex.mupdfdemo.MuPDFCore
import com.artifex.mupdfdemo.MuPDFPageAdapter
import com.artifex.mupdfdemo.MuPDFReaderView
import com.artifex.mupdfdemo.MuPDFView
import com.artifex.mupdfdemo.SearchTask
import com.artifex.mupdfdemo.SearchTaskResult
import com.artifex.mupdfdemo.ViewMapper
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentEditPdfBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.ConfirmExitDialog
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.SearchPageDialog
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.invisible
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.tapShort
import com.pdfeditor.readdocument.filereader.widget.toast
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class EditPdfFragment: BaseFragment<FragmentEditPdfBinding>(), FilePicker.FilePickerSupport {
    private val args: EditPdfFragmentArgs by navArgs()
    private val viewmodel: EditViewModel by viewModels()
    private var core: MuPDFCore?= null
    private var mDocView: MuPDFReaderView? = null
    private var mSearchTask: SearchTask? = null

    private val confirmExitDialog by lazy {
        ConfirmExitDialog {
            popBackStack()
        }
    }

    enum class AcceptMode {
        Highlight,
        Underline,
        StrikeOut,
        Draw,
        CopyText,
        Eraser,
    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentEditPdfBinding {
        return FragmentEditPdfBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        requireContext().logEvent(EventName.read_file_view, bundle = Bundle().apply { putString("file_type", "pdf") })

        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        loadInter(RemoteName.INTER_FILE_BACK)

        binding.tvName.text = args.fileModel.name

        try {
            Log.d("openFileX", "path: ${args.fileModel.path}")
            core = openFileX(args.fileModel.path)
            val muPDFCore = core
            if (muPDFCore == null || !muPDFCore.needsPassword()) {
                val muPDFCore2 = core
                if (muPDFCore2 != null && muPDFCore2.countPages() == 0) {
                    core = null
                }
            }
            createUI()
            core?.canProof()
        } catch (e: Exception) {
            Log.e("openFileX", "Exception: ${e.message}")
        }
    }

    @SuppressLint("SetTextI18n")
    private fun createUI() {
        if (core != null) {
            binding.tvCount.text = "1 " + getString(R.string.of) + " ${core!!.countPages()}"

            val r0: MuPDFReaderView = object : MuPDFReaderView(requireContext()) {
                override fun onDocMotion() {
                }

                override fun onMoveToChild(i: Int) {
                    if (core != null) {
                        val i2 = i + 1
                        binding.tvCount.text = "$i2 " + getString(R.string.of) + " ${core!!.countPages()}"
                        super.onMoveToChild(i)
                    }
                }

                override fun onTapMainDocArea() {
                    
                }

                override fun onHit(hit: Hit?) {
                    
                }
            }

            mDocView = r0
            r0.adapter = MuPDFPageAdapter(requireContext(), this, core)

            mSearchTask = object : SearchTask(requireActivity(), core) {
                public override fun onTextFound(searchTaskResult: SearchTaskResult) {
                    SearchTaskResult.set(searchTaskResult)
                    mDocView?.displayedViewIndex = searchTaskResult.pageNumber
                    mDocView?.resetupChildren()
                }
            }

            MuPDFCore.gprfSupported()

            binding.rlViewPdf.addView(mDocView)
            mDocView?.setMode(MuPDFReaderView.Mode.Viewing)

            binding.tvCount.tap {
                mDocView?.refresh(false)
            }
        }
    }

    private fun openFileX(str: String): MuPDFCore? {
        val muPDFCore = MuPDFCore(requireActivity(), str)
        this.core = muPDFCore
        return muPDFCore
        /*try {
            val muPDFCore = MuPDFCore(requireActivity(), str)
            this.core = muPDFCore
            return muPDFCore
        } catch (e: Throwable) {
            Log.e("openFileXXXX", "openFileX: ", e)
            return null
        }*/
    }

    private fun onSaveOption(mode: AcceptMode) {
        mDocView?.let {
            val muPDFView = it.displayedView as MuPDFView
            val isSuccess: Boolean

            when (mode) {
                AcceptMode.Highlight -> {
                    isSuccess = muPDFView.markupSelection(Annotation.Type.HIGHLIGHT)
                    if (!isSuccess) {
                        toast(getString(R.string.please_select_text))
                    }
                }
                AcceptMode.Underline -> {
                    isSuccess = muPDFView.markupSelection(Annotation.Type.UNDERLINE)
                    if (!isSuccess) {
                        toast(getString(R.string.please_select_text))
                    }
                }
                AcceptMode.StrikeOut -> {
                    isSuccess = muPDFView.markupSelection(Annotation.Type.STRIKEOUT)
                    if (!isSuccess) {
                        toast(getString(R.string.please_select_text))
                    }
                }
                AcceptMode.Draw -> {
                    isSuccess = muPDFView.saveDraw()
                    if (!isSuccess) {
                        toast(getString(R.string.please_draw_anything))
                    } else {
                        viewmodel.setStateUseDraw()
                        mDocView?.setMode(MuPDFReaderView.Mode.Viewing)
                    }
                }
                AcceptMode.CopyText -> {
                    isSuccess = muPDFView.copySelection()
                    if (isSuccess) {
                        toast(getString(R.string.copied_to_clipboard))
                    } else {
                        toast(getString(R.string.please_select_text))
                    }
                }

                AcceptMode.Eraser -> {
                    isSuccess = true
                    muPDFView.deleteSelectedAnnotation()
                }
            }

            if (isSuccess) it.refresh(false)
        } ?: toast("Cannot edit files")
    }
    
    private fun onCancelDraw() {
        mDocView?.let {
            val muPDFView = it.displayedView as MuPDFView
            muPDFView.deselectText()
            muPDFView.cancelDraw()
            mDocView?.setMode(MuPDFReaderView.Mode.Viewing)
        }
    }

    private fun search(pageCount: Int) {
        hideSoftKeyboard()
        core?.let {
            if (pageCount > it.countPages() || pageCount == 0){
                toast(getString(R.string.page_not_found))
                return
            }
            this.mDocView?.displayedViewIndex = pageCount - 1
        } ?: toast(getString(R.string.page_not_found))
    }

    override fun initClickListener() {
        binding.apply {
            llHighlight.tap {
                requireContext().logEvent(EventName.PDF_hightlight_click)
                onSaveOption(AcceptMode.Highlight)
            }
            llUnderline.tap {
                requireContext().logEvent(EventName.PDF_underlight_click)
                onSaveOption(AcceptMode.Underline)
            }
            llStrikeOut.tap {
                requireContext().logEvent(EventName.PDF_strike_thought_click)
                onSaveOption(AcceptMode.StrikeOut)
            }
            llDraw.tap {
                requireContext().logEvent(EventName.PDF_draw_click)
                viewmodel.setStateUseDraw()
                mDocView?.setMode(MuPDFReaderView.Mode.Drawing)
            }
            llEraser.tap {
                requireContext().logEvent(EventName.PDF_earser_click)
                onSaveOption(AcceptMode.Eraser)
            }
            llCopy.tap {
                requireContext().logEvent(EventName.PDF_copy_click)
                onSaveOption(AcceptMode.CopyText)
            }
            ivBack.tapShort {
                when {
                    viewmodel.currentState.isUseDraw -> {
                        onCancelDraw()
                        viewmodel.setStateUseDraw()
                    }
                    viewmodel.currentState.isEnableEditMode -> {
                        val muPDFCore: MuPDFCore? = core
                        if (muPDFCore != null && muPDFCore.hasChanges()) {
                            confirmExitDialog.show(childFragmentManager, confirmExitDialog.tag)
                        } else {
                            viewmodel.setStateEditMode()
                        }
                    }
                    else -> {
                        showInter(RemoteName.INTER_FILE_BACK, isReloadAds = false) {
                            popBackStack()
                        }
                    }
                }
            }
            tvSave.tap {
                requireContext().logEvent(EventName.PDF_save_click)
                val muPDFCore: MuPDFCore? = core
                if (muPDFCore != null && muPDFCore.hasChanges()) {
                    lifecycleScope.launch(exceptionHandler) {
                        core?.save()
                    }
                }
                toast(getString(R.string.save_file_successfully))
                popBackStack()
            }
            ivAcceptDraw.tap {
                onSaveOption(AcceptMode.Draw)
            }
            ivEdit.tap {
                requireContext().logEvent(EventName.PDF_edit_click)
                viewmodel.setStateEditMode()
            }
            ivSearchPage.tap {
                requireContext().logEvent(EventName.PDF_search_page_click)
                SearchPageDialog {
                    search(it)
                }.show(childFragmentManager, "SearchPageDialog")
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mDocView?.applyToChildren(object : ViewMapper() {
            override fun applyToView(view: View) {
                (view as MuPDFView).releaseBitmaps()
            }
        })
        core?.onDestroy()
        core = null
    }

    override fun dataCollect() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewmodel.uiStore.collect {
                    binding.apply {
                        if (it.isUseDraw) {
                            ivSearchPage.gone()
                            tvName.invisible()
                            ivAcceptDraw.visible()
                        } else {
                            ivSearchPage.visible()
                            tvName.visible()
                            ivAcceptDraw.gone()
                        }

                        if (it.isEnableEditMode && !it.isUseDraw) {
                            tvSave.visible()
                            llToolBar.visible()
                            ivEdit.gone()
                        } else {
                            tvSave.gone()
                            llToolBar.gone()
                            if (!it.isUseDraw) {
                                ivEdit.visible()
                            }
                        }
                    }
                }
            }
        }
    }

    override fun performPickFor(picker: FilePicker?) {
        
    }

}
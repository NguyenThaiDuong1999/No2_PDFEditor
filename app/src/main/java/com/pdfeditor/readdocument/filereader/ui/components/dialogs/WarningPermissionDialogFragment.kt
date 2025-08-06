package com.pdfeditor.readdocument.filereader.ui.components.dialogs

import android.view.LayoutInflater
import android.view.ViewGroup
import com.pdfeditor.readdocument.filereader.base.BaseDialogFragment
import com.pdfeditor.readdocument.filereader.databinding.DialogWarningPermissionBinding
import com.pdfeditor.readdocument.filereader.widget.tap

class WarningPermissionDialogFragment(private val goToSettingAction: () -> Unit) : BaseDialogFragment<DialogWarningPermissionBinding>(true) {

    override fun setViewBinding(inflater: LayoutInflater, container: ViewGroup?): DialogWarningPermissionBinding =
        DialogWarningPermissionBinding.inflate(inflater, container, false)

    override fun initView() {
        binding.tvGoToSetting.tap {
            goToSettingAction.invoke()
            dismiss()
        }
    }

    override fun dataCollect() {

    }
}
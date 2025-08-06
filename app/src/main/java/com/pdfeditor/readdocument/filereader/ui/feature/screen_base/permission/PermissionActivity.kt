package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.permission

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseActivity
import com.pdfeditor.readdocument.filereader.databinding.ActivityPermissionBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.AdsHelper
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName.NATIVE_PERMISSION
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.WarningPermissionDialogFragment
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils
import com.pdfeditor.readdocument.filereader.value.Default
import com.pdfeditor.readdocument.filereader.widget.callMultiplePermissions
import com.pdfeditor.readdocument.filereader.widget.goToSetting
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PermissionActivity : BaseActivity<ActivityPermissionBinding>() {
    private val callStoragePermission = callMultiplePermissions {
        binding.ivSwitch.isChecked = true
        binding.ivSwitch.isEnabled = false
    }

    override fun setViewBinding(): ActivityPermissionBinding {
        return ActivityPermissionBinding.inflate(layoutInflater)
    }

    override fun initView() {
        logEvent(EventName.permission_open)
        loadNative(NATIVE_PERMISSION, R.layout.shimmer_native_large_language_custom, R.layout.native_large_language_custom)

        binding.ivSwitch.setOnCheckedChangeListener { _, isChecked ->
            logEvent(EventName.permission_allow_click)
            binding.ivSwitch.isEnabled = !isChecked
        }
        binding.ivSwitch.tap {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                AdsHelper.disableResume(this)
                val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
                val uri = Uri.fromParts("package", packageName, null)
                intent.data = uri
                if (intent.resolveActivity(packageManager) != null) {
                    startActivity(intent)
                }
            } else {
                if (permissionUtils.canShowAllListPermissionDialogSystem(Default.STORAGE_PERMISSION_API_SMALLER_30)) {
                    binding.ivSwitch.isChecked = false
                    WarningPermissionDialogFragment {
                        goToSetting(this)
                    }.show(supportFragmentManager, javaClass.name)
                } else {
                    callStoragePermission.launch(Default.STORAGE_PERMISSION_API_SMALLER_30)
                }
            }
        }
        binding.tvContinue.tap {
            logEvent(EventName.permission_continue_click)
            SharePrefUtils(this).isPassPermission = true
            launchActivity(ContainerActivity::class.java)
            finishAffinity()
        }
    }

    override fun dataCollect() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED){
                binding.ivSwitch.isChecked = permissionUtils.isGrantAllFilesPermissionStorage()
                binding.ivSwitch.isEnabled = !permissionUtils.isGrantAllFilesPermissionStorage()
            }
        }
    }

}
package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseActivity
import com.pdfeditor.readdocument.filereader.databinding.ActivityUninstallBinding
import com.pdfeditor.readdocument.filereader.di.IoDispatcher
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class UninstallActivity : BaseActivity<ActivityUninstallBinding>() {
    private val viewmodel: UninstallViewModel by viewModels()
    private lateinit var uninstallAdapter: UninstallAdapter

    @Inject
    @IoDispatcher
    lateinit var ioDispatcher: CoroutineDispatcher

    override fun setViewBinding(): ActivityUninstallBinding {
        return ActivityUninstallBinding.inflate(layoutInflater)
    }

    override fun initView() {
        binding.apply {
            uninstallAdapter = UninstallAdapter { data, pos ->
                viewmodel.updateListAnswer(data)
                if (pos == viewmodel.currentState.listAnswer.size - 1) {
                    edAnswer.visible()
                } else {
                    edAnswer.gone()
                }
            }

            rvAnswer.adapter = uninstallAdapter
            rvAnswer.itemAnimator = null

            tvUninstall.tap {
                lifecycleScope.launch(exceptionHandler + ioDispatcher) {
                    val answerResource = viewmodel.currentState.listAnswer.first{ answers -> answers.isSelected}.name
                    if (answerResource != R.string.others) {
                        logEvent(EventName.reason_uninstall, Bundle().apply { putString("reason", getString(answerResource))})
                    } else {
                        logEvent(EventName.reason_uninstall, Bundle().apply { putString("reason", edAnswer.text.toString())})
                    }
                }

                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.parse("package:$packageName")
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                startActivity(intent)
            }
            tvCancel.tap {
                logEvent(EventName.uninstall_canel_click)
                launchActivity(ContainerActivity::class.java)
                finishAffinity()
//                if (SystemUtils.haveNetworkConnection(this@UninstallActivity)){
//                    launchActivity(ContainerActivity::class.java)
//                    finishAffinity()
//                } else {
//                    launchActivity(Bundle().apply {
//                        putString(SCREEN, SPLASH_ACTIVITY)
//                    }, NoInternetActivity::class.java)
//                }
            }
            ivBack.tap {
                finish()
            }
        }
    }

    override fun dataCollect() {
        lifecycleScope.launch {
            viewmodel.uiStore.collect {
                uninstallAdapter.submitList(it.listAnswer)
            }
        }
    }

}
package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall

import com.pdfeditor.readdocument.filereader.base.BaseActivity
import com.pdfeditor.readdocument.filereader.databinding.ActivityProblemBinding
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProblemActivity : BaseActivity<ActivityProblemBinding>() {
    override fun setViewBinding(): ActivityProblemBinding {
        return ActivityProblemBinding.inflate(layoutInflater)
    }

    override fun initView() {
        binding.apply {
            listOf(tvExplore, tvTryAgain, noUninstall, ivBack).forEachIndexed { int, button ->
                button.tap {
                    when (int) {
                        0 -> logEvent(EventName.uninstall_explore_click)
                        1 -> logEvent(EventName.uninstall_try_again_click)
                        2 -> logEvent(EventName.dontuninstall_click)
                    }
                    launchActivity(ContainerActivity::class.java)
                    finishAffinity()
//                    if (SystemUtils.haveNetworkConnection(this@ProblemActivity)){
//                        launchActivity(ContainerActivity::class.java)
//                        finishAffinity()
//                    } else {
//                        launchActivity(Bundle().apply {
//                            putString(SCREEN, SPLASH_ACTIVITY)
//                        }, NoInternetActivity::class.java)
//                    }
                }
            }
            stillUninstall.tap {
                logEvent(EventName.still_want_uninstall_click)
                launchActivity(UninstallActivity::class.java)
            }
        }
    }

    override fun dataCollect() {

    }

}
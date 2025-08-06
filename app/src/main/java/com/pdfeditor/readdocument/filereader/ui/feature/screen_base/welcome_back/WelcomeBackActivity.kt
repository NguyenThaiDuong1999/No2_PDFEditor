package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.welcome_back

import com.amazic.library.ads.admob.Admob
import com.amazic.library.ads.admob.AdmobApi
import com.amazic.library.ads.app_open_ads.AppOpenManager
import com.amazic.library.ads.callback.AppOpenCallback
import com.amazic.library.ads.callback.BannerCallback
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseActivity
import com.pdfeditor.readdocument.filereader.databinding.ActivityWelcomeBackBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName.NATIVE_WB
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.tap
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class WelcomeBackActivity : BaseActivity<ActivityWelcomeBackBinding>() {

    override fun initView() {
        loadNative(NATIVE_WB, R.layout.ads_shimmer_large_button_above, R.layout.ads_native_large_button_above)
        Admob.getInstance().loadBannerAds(
            this,
            AdmobApi.getInstance().getListIDByName(RemoteName.BANNER_SETTING),
            binding.bannerSetting,
            object : BannerCallback() {},
            {},
            RemoteName.BANNER_SETTING
        )

        binding.tvContinue.tap {
            loadAndShowResumeAds()
        }

    }

    private fun loadAndShowResumeAds() {
        AppOpenManager.getInstance().showAdIfAvailableWelcomeBack(this, AdmobApi.getInstance().getListIDByName(RemoteName.RESUME_WB), object : AppOpenCallback() {
            override fun onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent()
                launchActivity(ContainerActivity::class.java)
                finishAffinity()
            }

            override fun onAdFailedToShowFullScreenContent() {
                super.onAdFailedToShowFullScreenContent()
                launchActivity(ContainerActivity::class.java)
                finishAffinity()
            }

            override fun onAdFailedToLoad() {
                super.onAdFailedToLoad()
                launchActivity(ContainerActivity::class.java)
                finishAffinity()
            }
        }, RemoteName.RESUME_WB)
        /*AppOpenManager.getInstance().loadAndShowResumeAds(this, AdmobApi.getInstance().getListIDByName(RemoteName.RESUME_WB), object : AppOpenCallback() {
            override fun onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent()
                launchActivity(ContainerActivity::class.java)
                finishAffinity()
            }

            override fun onAdFailedToShowFullScreenContent() {
                super.onAdFailedToShowFullScreenContent()
                launchActivity(ContainerActivity::class.java)
                finishAffinity()
            }

            override fun onAdFailedToLoad() {
                super.onAdFailedToLoad()
                launchActivity(ContainerActivity::class.java)
                finishAffinity()
            }
        }, RemoteName.RESUME_WB)*/
    }

    override fun dataCollect() {

    }

    override fun onBackPressedSystem() {
    }

    override fun setViewBinding(): ActivityWelcomeBackBinding = ActivityWelcomeBackBinding.inflate(layoutInflater)
}
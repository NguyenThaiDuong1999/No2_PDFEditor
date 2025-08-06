package com.pdfeditor.readdocument.filereader.application

import android.os.Environment
import com.amazic.library.ads.app_open_ads.AppOpenManager
import com.amazic.library.application.AdsApplication
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.welcome_back.WelcomeBackActivity
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : AdsApplication() {

    override fun getAppTokenAdjust(): String {
        return getString(R.string.adjust_key)
    }

    override fun getFacebookID(): String {
        return getString(R.string.facebook_id)
    }

    override fun onCreate() {
        super.onCreate()
        AppOpenManager.getInstance().disableAppResumeWithActivity(SplashActivity::class.java)
        //AppOpenManager.getInstance().disableAppResumeWithActivity(WelcomeBackActivity::class.java)
        val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
        if (!dir.exists()) {
            dir.mkdirs()
        }
    }

}
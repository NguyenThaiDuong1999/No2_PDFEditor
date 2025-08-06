package com.pdfeditor.readdocument.filereader.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity.Companion.appUpdateManager
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity.Companion.installStateUpdatedListener
import com.pdfeditor.readdocument.filereader.value.Default.IntentKeys.INTENT_UPDATE_APP_COMPLETE
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UpdateAppReceiver: BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == INTENT_UPDATE_APP_COMPLETE) {
            Log.d("jksdhfjsdkfh", "onReceive appUpdateManager. ${appUpdateManager}_$installStateUpdatedListener")
            installStateUpdatedListener?.let { appUpdateManager?.unregisterListener(it) }
        }
    }
}
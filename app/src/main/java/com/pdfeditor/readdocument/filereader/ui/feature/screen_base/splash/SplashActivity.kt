package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.util.Log
import androidx.lifecycle.lifecycleScope
import com.amazic.library.Utils.RemoteConfigHelper
import com.amazic.library.ads.callback.AppOpenCallback
import com.amazic.library.ads.callback.InterCallback
import com.amazic.library.ads.splash_ads.AsyncSplash
import com.amazic.library.update_app.UpdateApplicationManager
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.InstallStatus
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseActivity
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.ActivitySplashBinding
import com.pdfeditor.readdocument.filereader.di.IoDispatcher
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName.TURN_OFF_CONFIGS
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity
import com.pdfeditor.readdocument.filereader.ui.feature.office_view.OfficeViewActivity
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartActivity
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.ProblemActivity
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.welcome_back.WelcomeBackActivity
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils
import com.pdfeditor.readdocument.filereader.value.Default.IntentKeys.FILES_MODEL
import com.pdfeditor.readdocument.filereader.value.Default.IntentKeys.INTENT_UPDATE_APP_COMPLETE
import com.pdfeditor.readdocument.filereader.widget.launchActivity
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.toast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import javax.inject.Inject

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : BaseActivity<ActivitySplashBinding>() {
    @Inject
    lateinit var sharePref: SharePrefUtils

    @Inject
    @IoDispatcher
    lateinit var ioDispatcher: CoroutineDispatcher

    private var isHandleAsyncSplash = false

    companion object {
        var isOpenSplash = false
        var isOpenByAnotherApp = false
        var isOpenByUnInstall = false
        var appUpdateManager: AppUpdateManager? = null
        var installStateUpdatedListener: InstallStateUpdatedListener? = null
    }

    private val interCallback = object : InterCallback() {
        override fun onNextAction() {
            super.onNextAction()
            startNextScreen()
        }
    }

    private val openCallback = object : AppOpenCallback() {
        override fun onNextAction() {
            super.onNextAction()
            startNextScreen()
        }
    }

    private fun startNextScreen() {
        if (Intent.ACTION_VIEW == intent.action) {
            val uri = intent.data
            if (uri != null) {
                lifecycleScope.launch {
                    try {
                        val file = fileFromContentUri(this@SplashActivity, uri)

                        val bundle = Bundle().apply {
                            putParcelable(
                                FILES_MODEL,
                                FilesModel(name = file.name, path = file.path)
                            )
                        }

                        if (file.path.endsWith(".pdf", ignoreCase = true)) {
                            launchActivity(bundle, ContainerActivity::class.java)
                        } else {
                            launchActivity(bundle, OfficeViewActivity::class.java)
                        }

                        finishAffinity()
                    } catch (e: IOException) {
                        e.printStackTrace()
                        handleTestFlowNextScreen()
                    }
                }
            } else {
                launchActivity(ProblemActivity::class.java)
                finishAffinity()
            }
        } else {
            handleTestFlowNextScreen()
        }
    }

    private fun handleTestFlowNextScreen() {
        if (RemoteConfigHelper.getInstance().get_config(
                this@SplashActivity,
                RemoteName.TEST_FLOW
            ) && sharePref.countOpenAppTestFlow >= 1
        ) {
            launchActivity(WelcomeBackActivity::class.java)
        } else {
            launchActivity(LanguageStartActivity::class.java)
        }
        finishAffinity()
    }

    private suspend fun fileFromContentUri(context: Context, contentUri: Uri): File =
        withContext(ioDispatcher) {
            val fileName = getFileName(context, contentUri) ?: "temp_file"
            val fileExtension = fileName.substringAfterLast('.', "")

            val prefixRaw = fileName.substringBeforeLast('.', fileName)
            val prefix = if (prefixRaw.length >= 3) prefixRaw else "tmp$prefixRaw"

            val inputStream = context.contentResolver.openInputStream(contentUri)
                ?: throw IOException("Unable to open input stream from URI")

            val tempFile = File.createTempFile(
                prefix,
                if (fileExtension.isNotEmpty()) ".$fileExtension" else null,
                context.cacheDir
            )
            inputStream.use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            tempFile
        }

    private fun getFileName(context: Context, uri: Uri): String? {
        if (uri.scheme == "content") {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor?.use {
                if (it.moveToFirst()) {
                    val index = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (index >= 0) {
                        return it.getString(index)
                    }
                }
            }
        }
        return uri.path?.substringAfterLast('/')
    }


    override fun setViewBinding(): ActivitySplashBinding =
        ActivitySplashBinding.inflate(layoutInflater)

    @SuppressLint("SetTextI18n")
    override fun initView() {
        if (!isTaskRoot
            && intent.hasCategory(Intent.CATEGORY_LAUNCHER)
            && intent.action != null && intent.action.equals(Intent.ACTION_MAIN)
        ) {
            finish()
            return
        }
        logEvent(EventName.splash_open)
        sharePref.countOpenApp += 1
        if (sharePref.countOpenApp <= 10) {
            isOpenSplash = true
            logEvent(EventName.splash_open + "_" + sharePref.countOpenApp)
        }
        isOpenByAnotherApp = false
        isOpenByUnInstall = false

        if (Intent.ACTION_VIEW == intent.action) {
            if (intent.data != null) {
                //mở file từ app khác
                isOpenByAnotherApp = true
            } else {
                logEvent(EventName.uninstall_click)
                isOpenByUnInstall = true
            }
            handleAsync()
        } else {
            UpdateApplicationManager.getInstance()
                .init(this, object : UpdateApplicationManager.IonUpdateApplication {
                    override fun onUpdateApplicationFail() {
                        toast(getString(R.string.update_application_fail))
                        handleAsync()
                    }

                    override fun onUpdateApplicationSuccess() {

                    }

                    override fun onMustNotUpdateApplication() {
                        handleAsync()
                    }

                    override fun requestUpdateFail() {
                        handleAsync()
                    }
                })

            UpdateApplicationManager.getInstance().setUseFlexibleUpdate()
            appUpdateManager = UpdateApplicationManager.getInstance().checkVersionPlayStore(
                this,
                true,
                false,
                getString(R.string.new_update_available),
                getString(R.string.upgrade_now_for_a_smoother_experience_bug_fixes_for_better_performance),
                getString(R.string.update_now),
                getString(R.string.no)
            )
            installStateUpdatedListener = InstallStateUpdatedListener { state ->
                Log.d("jksdhfjsdkfh", "installStateUpdatedListener: $state")
                if (state.installStatus() == InstallStatus.DOWNLOADING ||
                    state.installStatus() == InstallStatus.FAILED ||
                    state.installStatus() == InstallStatus.CANCELED ||
                    state.installStatus() == InstallStatus.UNKNOWN
                ) {
                    Log.d("jksdhfjsdkfh", "handleAsync in installStateUpdatedListener: $state")
                    handleAsync()
                } else if (state.installStatus() == InstallStatus.DOWNLOADED) {
                    Log.d("jksdhfjsdkfh", "completeUpdate")
                    toast(getString(R.string.updated_and_ready_welcome_back))
                    sendBroadcast(Intent(INTENT_UPDATE_APP_COMPLETE))
                    appUpdateManager?.completeUpdate()
                }
            }
            Log.d("jksdhfjsdkfh", "initViewXXX ${appUpdateManager}_$installStateUpdatedListener")
            installStateUpdatedListener?.let { appUpdateManager?.registerListener(it) }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun handleAsync() {
        if (!isHandleAsyncSplash) {
            lifecycleScope.launch {
                for (i in 1..100) {
                    binding.progressBar.progress = i
                    binding.tvProgress.text = getString(R.string.loading) + " ($i)%"
                    delay(30)
                }
            }
            AsyncSplash.getInstance().init(
                activity = this,
                appOpenCallback = openCallback,
                interCallback = interCallback,
                adjustKey = getString(R.string.adjust_key),
                linkServer = getString(R.string.link_server),
                appId = getString(R.string.app_id),
                jsonIdAdsDefault = ""
            )
            AsyncSplash.getInstance().setDebug(true)
            AsyncSplash.getInstance().setListTurnOffRemoteKeys(TURN_OFF_CONFIGS)
            AsyncSplash.getInstance().setInitWelcomeBackBelowResumeAds(WelcomeBackActivity::class.java)
            AsyncSplash.getInstance().setOnPrepareLoadInterOpenSplashAds {
                if (isOpenByUnInstall || isOpenByAnotherApp || !RemoteConfigHelper.getInstance()
                        .get_config(this@SplashActivity, RemoteName.TEST_FLOW)
                ) {
                    RemoteConfigHelper.getInstance()
                        .set_config(this@SplashActivity, RemoteName.OPEN_SPLASH, false)
                    RemoteConfigHelper.getInstance()
                        .set_config(this@SplashActivity, RemoteName.INTER_SPLASH, false)
                }
            }
            AsyncSplash.getInstance()
                .handleAsync(
                    this,
                    this,
                    lifecycleScope,
                    onNoInternetAction = {
                        interCallback.onNextAction()
                    },
                    onAsyncSplashDone = {

                    },
                )
            AsyncSplash.getInstance().setShowBannerSplash(
                binding.frBanner,
                mutableListOf(""),
                RemoteName.BANNER_SPLASH
            )
            isHandleAsyncSplash = true
        }
    }

    override fun dataCollect() {

    }

    override fun onResume() {
        super.onResume()
        AsyncSplash.getInstance().checkShowSplashWhenFail()
    }

    override fun onBackPressedSystem() {

    }
}
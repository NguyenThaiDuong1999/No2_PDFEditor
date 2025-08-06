package com.pdfeditor.readdocument.filereader.ui.feature.container

import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.pdfeditor.readdocument.filereader.NavGraphDirections
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseActivity
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.ActivityContainerBinding
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.ConfirmExitDialog
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.RatingDialogFragment
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils
import com.pdfeditor.readdocument.filereader.value.Default.IntentKeys.FILES_MODEL
import com.pdfeditor.readdocument.filereader.widget.currentParcelable
import com.pdfeditor.readdocument.filereader.widget.logEvent
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ContainerActivity : BaseActivity<ActivityContainerBinding>() {
    private val viewmodel: ContainerViewModel by viewModels()

    @Inject
    lateinit var sharePref: SharePrefUtils

    companion object {
        var isOpenHome = false
    }

    private val confirmExitDialog by lazy {
        ConfirmExitDialog {
            viewmodel.deleteAllImage()
            popBackStack(R.id.mainFragment)
        }
    }

    override fun setViewBinding(): ActivityContainerBinding = ActivityContainerBinding.inflate(layoutInflater)

    override fun initView() {
        logEvent(EventName.home_open)
        if (sharePref.countOpenApp <= 10 && !isOpenHome) {
            isOpenHome = true
            logEvent(EventName.home_open + "_" + sharePref.countOpenApp)
        }
        sharePref.countOpenHome += 1
        if (sharePref.countOpenHome in listOf(3, 5, 9)) {
            RatingDialogFragment(onClickRate = {}, isFinishActivity = false).show(supportFragmentManager, "RatingDialogFragment")
        }

        val fileModel = currentParcelable<FilesModel>(FILES_MODEL)

        if (SplashActivity.isOpenByAnotherApp && fileModel != null) {
            val navHostFragment = supportFragmentManager.findFragmentById(R.id.fcv_app) as NavHostFragment
            val navController = navHostFragment.navController
            navController.navigate(NavGraphDirections.globalActionToEditPdfFragment(fileModel))
        }
    }

    override fun onResume() {
        super.onResume()
        logEvent(EventName.home_view)
    }

    override fun dataCollect() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewmodel.uiStore.collect {

                }
            }
        }
    }

    override fun onBackPressedSystem() {
        val navController = findNavController(R.id.fcv_app)
        val currentFragment = navController.currentDestination?.id
        when(currentFragment) {
            R.id.mainFragment -> {
                finishAffinity()
            }

            R.id.imageSelectedFragment -> {
                confirmExitDialog.show(supportFragmentManager, confirmExitDialog.tag)
            }

            R.id.convertingFragment, R.id.successFragment -> {

            }

            else -> {
                popBackStack()
            }
        }
    }

    private fun popBackStack(
        destinationId: Int? = null,
        inclusive: Boolean = false
    ) {
        if (destinationId != null) {
            findNavController(R.id.fcv_app).popBackStack(destinationId, inclusive)
        } else {
            findNavController(R.id.fcv_app).popBackStack()
        }
    }
}
package com.pdfeditor.readdocument.filereader.ui.feature.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentMainBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel
import com.pdfeditor.readdocument.filereader.value.Default.FAVORITE_FRAGMENT
import com.pdfeditor.readdocument.filereader.value.Default.FILES_FRAGMENT
import com.pdfeditor.readdocument.filereader.value.Default.KEY_REFRESH
import com.pdfeditor.readdocument.filereader.value.Default.REQUEST_KEY_REFRESH_IMAGE
import com.pdfeditor.readdocument.filereader.value.Default.SETTING_FRAGMENT
import com.pdfeditor.readdocument.filereader.value.Default.TOOLS_FRAGMENT
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainFragment : BaseFragment<FragmentMainBinding>() {
    private val viewmodel: MainViewModel by viewModels()
    private val activityViewModel: ContainerViewModel by activityViewModels()

    private val navController by lazy {
        childFragmentManager
            .findFragmentById(R.id.fcv_main)
            ?.findNavController()
    }

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentMainBinding {
        return FragmentMainBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        binding.apply {
            bottomNav.onBottomClick = {
                when (it) {
                    FILES_FRAGMENT -> safeNavigateMain(navController, R.id.filesFragment)
                    FAVORITE_FRAGMENT -> safeNavigateMain(navController, R.id.favoriteFragment)
                    TOOLS_FRAGMENT -> safeNavigateMain(navController, R.id.toolsFragment)
                    SETTING_FRAGMENT -> safeNavigateMain(navController, R.id.settingsFragment)
                }
                viewmodel.setSelectedFragment(it)
            }
        }
    }

    private fun safeNavigateMain(navController: NavController?, destinationId: Int) {
        navController?.let {
            if (it.currentDestination?.id != destinationId) {
                it.navigate(destinationId)
            }
        }
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {
        setFragmentResultListener(REQUEST_KEY_REFRESH_IMAGE) { _, bundle ->
            val isRefresh = bundle.getBoolean(KEY_REFRESH)
            if (isRefresh) {
                activityViewModel.setStateRefreshData(true)
            }
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewmodel.uiStore.collect {
                    binding.bottomNav.setSelected(it.fragmentSelected)
                    if (it.fragmentSelected == SETTING_FRAGMENT) {
                        binding.frAds.gone()
                    } else {
                        binding.frAds.visible()
                    }
                }
            }
        }
    }

}
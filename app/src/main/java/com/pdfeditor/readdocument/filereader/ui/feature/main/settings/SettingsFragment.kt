package com.pdfeditor.readdocument.filereader.ui.feature.main.settings

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.transition.MaterialFadeThrough
import com.pdfeditor.readdocument.filereader.BuildConfig
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.databinding.FragmentSettingsBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.AdsHelper
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.RatingDialogFragment
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainFragmentDirections
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils
import com.pdfeditor.readdocument.filereader.value.Default.PRIVACY_POLICY
import com.pdfeditor.readdocument.filereader.widget.gone
import com.pdfeditor.readdocument.filereader.widget.logEvent
import com.pdfeditor.readdocument.filereader.widget.tap
import com.pdfeditor.readdocument.filereader.widget.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SettingsFragment: BaseFragment<FragmentSettingsBinding>() {
    @Inject
    lateinit var sharePref: SharePrefUtils

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentSettingsBinding {
        return FragmentSettingsBinding.inflate(inflater, container, false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enterTransition = MaterialFadeThrough().apply {
            duration = 350L
        }
        returnTransition = MaterialFadeThrough().apply {
            duration = 350L
        }
    }

    @SuppressLint("SetTextI18n")
    override fun initView() {
        requireContext().logEvent(EventName.setting_view)

        binding.apply {
            binding.tvAppVersion.text = "version ${BuildConfig.VERSION_NAME}"

            llLanguage.tap {
                requireContext().logEvent(EventName.setting_lang_click)
                safeNavigateParentNav(MainFragmentDirections.actionMainFragmentToLanguageFragment())
            }
            llShare.tap {
                AdsHelper.disableResume(requireActivity())
                requireContext().logEvent(EventName.setting_share_click)
                val intentShare = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name_original))
                    putExtra(Intent.EXTRA_TEXT, """     ${getString(R.string.app_name_original)}  https://play.google.com/store/apps/details?id=${requireContext().packageName}  """.trimIndent())
                }
                startActivity(Intent.createChooser(intentShare, "Share"))
            }
            llRate.tap {
                if (!sharePref.isRated) {
                    val rateDialog = RatingDialogFragment(false){
                        llRate.gone()
                        vRate.gone()
                    }
                    rateDialog.show(childFragmentManager, "RatingDialog")
                }
            }
            llPolicy.tap {
                AdsHelper.disableResume(requireActivity())
                requireContext().logEvent(EventName.setting_policy_click)
                val browserIntent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(PRIVACY_POLICY)
                )
                startActivity(browserIntent)
            }
        }
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED){
                binding.apply {
                    if (sharePref.isRated) {
                        vRate.gone()
                        llRate.gone()
                    } else {
                        vRate.visible()
                        llRate.visible()
                    }
                }
            }
        }
    }
}
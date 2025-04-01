package com.codesroots.doctors.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.ui.home.viewmodel.HomeIntent
import com.codesroots.doctors.ui.home.viewmodel.HomeViewModel
import kotlinx.coroutines.launch

class HomeFragment : BaseFragment(true) {

    private var _binding: HomeFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = HomeFragmentBinding.inflate(inflater, container, false)


        setupUI()


        // Example to reset to Step 1


        return binding.root
    }


    private fun setupUI() {
        binding.apply {
            notifications.setOnClickListener { navigateTo(R.id.action_home_to_notifications) }
            cardViewVitals.setOnClickListener { navigateTo(R.id.action_home_to_reports) }
            cardViewMedications.setOnClickListener { navigateTo(R.id.action_home_to_medication) }
            cardViewImages.setOnClickListener { navigateTo(R.id.action_home_to_images) }
          //  cardViewAppointments.setOnClickListener { navigateTo(R.id.aaction_home_to_appointments) }
            cardViewLabs.setOnClickListener { navigateTo(R.id.action_home_to_labs) }
            cardViewReports.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            cardView.setOnClickListener{navigateTo(R.id.action_home_to_patient_info)}
            bpLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            hrLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            wtLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            rbsLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            fbLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            satsLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }

        }
    }

    private fun navigateTo(actionId: Int) {
        findNavController().navigate(actionId)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getAllData()
        observeUiState()
    }

    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(HomeIntent.HomeReports(prefUtil.getUserID() ?: "0"))
            viewModel.intentChannel.send(HomeIntent.UserInfo(prefUtil.getUserID() ?: "0"))
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.uiState.collect { state ->
                when {
                    state.isLoadingFullScreen -> {
                        onFullScreenLoading(true)
                    }
                    state.isLoading -> {
                        onLoading(true)
                    }
                    state.message != null -> {
                        onMessageError(state.message)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                    state.userInfoData != null && state.data != null -> {
                        // Both userInfoData and data exist, so display them together
                        observeUserInfoResponse(state.userInfoData)
                        observeReportsResponse(state.data)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                    state.userInfoData != null -> {
                        observeUserInfoResponse(state.userInfoData)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                    state.data != null -> {
                        observeReportsResponse(state.data)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                    state.userMessage?.errorEntity != null -> {
                        handleError(state.userMessage.errorEntity)?.let {
                            lifecycleScope.launch {
                                viewModel.intentChannel.send(HomeIntent.UserMessageShown)
                            }
                        }
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                    else -> {
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                }
            }
        }
    }


    private fun observeReportsResponse(data: HomeReportResponse?) {
        data?.let {
            binding.homeReportsData = data.data


        } ?: run {
            showToast("Failed to load reports data")
        }
    }

    private fun observeUserInfoResponse(data: List<UserInfoModel>?) {
        data?.firstOrNull()?.let {
            binding.userInfoData = it


        } ?: run {
            showToast("Failed to load user info data")
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

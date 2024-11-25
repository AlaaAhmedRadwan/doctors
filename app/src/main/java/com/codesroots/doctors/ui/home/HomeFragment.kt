package com.codesroots.doctors.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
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
        // Example to activate Step 2
        activateStep(binding.step1)

        // Example to reset to Step 1
        resetSteps()
        activateStep(binding.step2)
        return binding.root
    }
    private fun activateStep(step: LinearLayout) {
        val circle = step.findViewById<TextView>(R.id.step1_circle)
        val label = step.findViewById<TextView>(R.id.step1_label)

        circle.setBackgroundResource(R.drawable.step_active)
        label.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary_color))
    }
    private fun resetSteps() {
        listOf(R.id.step1, R.id.step2, R.id.step3).forEach { id ->
            val step = requireActivity().findViewById<LinearLayout>(id)
            val circle = step.findViewById<TextView>(R.id.step1_circle)
            val label = step.findViewById<TextView>(R.id.step1_label)

            circle.setBackgroundResource(R.drawable.step_inactive)
            label.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.black))
        }
    }
    private fun setupUI() {
        binding.apply {
            notifications.setOnClickListener { navigateTo(R.id.action_home_to_notifications) }
            cardViewVitals.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            cardViewMedications.setOnClickListener { navigateTo(R.id.action_home_to_medication) }
            cardViewImages.setOnClickListener { navigateTo(R.id.action_home_to_images) }
            cardViewAppointments.setOnClickListener { navigateTo(R.id.action_home_to_appointments) }
            cardViewLabs.setOnClickListener { navigateTo(R.id.action_home_to_labs) }
            cardViewReports.setOnClickListener { navigateTo(R.id.action_home_to_reports) }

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
                    state.data != null -> {
                        observeReportsResponse(state.data)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                    state.userInfoData != null -> {
                        observeUserInfoResponse(state.userInfoData)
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
            binding.homeReportsData = it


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

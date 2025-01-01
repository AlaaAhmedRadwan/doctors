package com.codesroots.doctors.ui.addpatient

import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.ui.addpatient.Diagnosis
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.AddPatientFragmentBinding
import com.codesroots.doctors.ui.addpatient.viewmodel.AddPatientViewModel
import com.codesroots.doctors.ui.addpatient.viewmodel.addPatientIntent
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class AddPatientFragment : BaseFragment(false) {

    private var _binding: AddPatientFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AddPatientViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AddPatientFragmentBinding.inflate(inflater, container, false)
        setupUI()
        observeUiState()
        return binding.root
    }

    private fun setupUI() {
        binding.apply {
            patientFieldsObservable = AddPatientFieldsObservable()
            save.setOnClickListener { addPatient() }
            ivBack.setOnClickListener { findNavController().popBackStack() }

            // Setup spinners
            setupSpinner(
                spinner = spinnerMaritalState,
                items = listOf("Single", "Married", "Divorced", "Widowed")
            )
            setupSpinner(
                spinner = spinnerLanguage,
                items = listOf("English", "Arabic", "French", "Spanish")
            )
        }
    }

    private fun setupSpinner(spinner: android.widget.Spinner, items: List<String>) {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            items
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        spinner.adapter = adapter
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { uiState ->
                    onLoading(uiState.isLoading)
                    onFullScreenLoading(uiState.isLoadingFullScreen)
                    onMessageError(uiState.message)
                    handleUserMessage(uiState.userMessage?.message)
                    observeResponse(uiState.data)
                }
            }
        }
    }

    private fun handleUserMessage(errorEntity: String?) {
        errorEntity?.let {
            lifecycleScope.launch {
                viewModel.intentChannel.send(addPatientIntent.UserMessageShown)
            }
        }
    }

    private fun observeResponse(data: List<Diagnosis>?) {
        data?.let {
            if (it.isNotEmpty()) {
                navigateToNextFragment()
                showSnackbar("Data loaded successfully")
            } else {
                showToast("No data available")
            }
        }
    }

    private fun navigateToNextFragment() {
        findNavController().navigate(R.id.action_AddPatientFragment_to_NextAddPatientFragment)
    }



    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    private fun addPatient() {
        binding.patientFieldsObservable?.apply {
            val firstName = getFirstName()?.trim()
            val height = getHeight()?.trim()
            val weight = getWeight()?.trim()

            var isValid = true

            // Validate First Name
            if (firstName.isNullOrBlank()) {
                binding.textInputLayoutFirstName.error = "First Name is required"
                if (isValid) {
                    binding.scrollView.smoothScrollTo(0, binding.textInputLayoutFirstName.top)
                    binding.textInputLayoutFirstName.requestFocus()
                }
                isValid = false
            } else if (firstName.length < 3) {
                binding.textInputLayoutFirstName.error =
                    "The first name cannot be less than three letters"
                if (isValid) {
                    binding.scrollView.smoothScrollTo(0, binding.textInputLayoutFirstName.top)
                    binding.textInputLayoutFirstName.requestFocus()
                }
                isValid = false
            } else {
                binding.textInputLayoutFirstName.error = null // Clear error
            }


            // Proceed if all fields are valid
            if (isValid) {
                sendAddPatientIntent(height, weight, firstName)
            }
        }
    }


    private fun clearValidationErrors() {
        binding.apply {
            textInputLayoutFirstName.error = null
            textInputLayoutHeight.error = null
            textInputLayoutWeight.error = null
        }
    }

    private fun sendAddPatientIntent(height: String?, weight: String?, firstName: String?) {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                addPatientIntent.AddPatient(
                    id = prefUtil.getUserID() ?: "",
                    tall = height?.toIntOrNull() ?: 0,
                    weight = weight?.toIntOrNull() ?: 0,
                    pmi = "50",
                    age =  0,
                    patient = prefUtil.getUserID() ?: "",
                    basic_diagnosis = "",
                    secondary_diagnosis = ""
                )
            )
        }
        navigateToNextFragment()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

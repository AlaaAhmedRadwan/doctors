package com.codesroots.doctors.ui.addpatient

import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.addpatient.getpatient.Data
import com.codesroots.data.models.response.addpatient.getpatient.User
import com.codesroots.data.models.ui.addpatient.Diagnosis
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.AddPatientFragmentBinding
import com.codesroots.doctors.ui.addpatient.viewmodel.AddPatientViewModel
import com.codesroots.doctors.ui.addpatient.viewmodel.addPatientIntent
import com.codesroots.doctors.ui.medicinedetailsfragment.MedicineDetailsFragmentDirections
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
class AddPatientFragment : BaseFragment(false) {

    private var _binding: AddPatientFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AddPatientViewModel by activityViewModels()
    private var patientData: User? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AddPatientFragmentBinding.inflate(inflater, container, false)
        setupUI()
        observeUiState()
        fetchPatientData()
        return binding.root
    }

    private fun fetchPatientData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.intentChannel.send(addPatientIntent.GetPatientData(prefUtil.getUserID()!!))
        }
    }

    private fun setupUI() {
        binding.apply {
            patientFieldsObservable = AddPatientFieldsObservable()
            ivBack.setOnClickListener { findNavController().popBackStack() }
            setupSpinners()
        }
    }

    private fun setupSpinners() {
        setupSpinner(binding.spinnerMaritalState, listOf("Single", "Married", "Divorced", "Widowed"))
        setupSpinner(binding.spinnerGender, listOf("Male", "Female"))

        setupSpinner(binding.spinnerLanguage, listOf("English", "Arabic", "French", "Spanish"))
    }

    private fun setupSpinner(spinner: Spinner, items: List<String>) {
        spinner.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_item, items
        ).apply { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { uiState ->
                    handleLoading(uiState.isLoading, uiState.isLoadingFullScreen)
                    handleMessages(uiState.message, uiState.userMessage?.message)
                    updatePatientData(uiState.patientData)
                }
            }
        }
    }

    private fun handleLoading(isLoading: Boolean, isFullScreen: Boolean) {
        if (isLoading) showToast("Loading...")
        if (isFullScreen) showSnackbar("Full screen loading...")
    }

    private fun handleMessages(message: String?, userMessage: String?) {
        message?.let { showToast(it) }
        userMessage?.let {
            lifecycleScope.launch { viewModel.intentChannel.send(addPatientIntent.UserMessageShown) }
        }
    }

    private fun updatePatientData(data: List<User>?) {
        data?.firstOrNull()?.let {
            patientData = it
            binding.data = it
            binding.save.setOnClickListener { prepareAndSendUpdatedData() }
        }
    }

    private fun prepareAndSendUpdatedData() {
        patientData?.let { oldData ->
            val updatedData = oldData.copy(
                first_name = getUpdatedValue(binding.editTextFirstName.text.toString(), oldData.first_name),
                last_name = getUpdatedValue(binding.editTextLastName.text.toString(), oldData.last_name),
                email = getUpdatedValue(binding.enterEmail.text.toString(), oldData.email),
                mobile = getUpdatedValue(binding.enterMobile.text.toString(), oldData.mobile),
                age = getUpdatedValue(binding.editTextAge.text.toString(), oldData.age),
                address = getUpdatedValue(binding.editTextAddress.text.toString(), oldData.address),
                gender = getUpdatedValue(binding.spinnerGender.selectedItem.toString(), oldData.gender),
                weight = getUpdatedValue(binding.editTextWeight.text.toString(), oldData.weight),
                height = getUpdatedValue(binding.editTextHeight.text.toString(), oldData.height),
                race = getUpdatedValue(binding.editTextRace.text.toString(), oldData.race),
                bsa = getUpdatedValue(binding.editTextBSA.text.toString(), oldData.bsa),
                bmi = getUpdatedValue(binding.editTextBMI.text.toString(), oldData.bmi)
            )

            navigateToNextFragment(updatedData)
        } ?: showToast("No patient data available")
    }

    private fun getUpdatedValue(newValue: String, oldValue: String?): String {
        return if (newValue.isNotEmpty()) newValue else oldValue ?: ""
    }

    private fun navigateToNextFragment(patientData: User) {
        val action = AddPatientFragmentDirections.actionAddPatientFragmentToNextAddPatientFragment(patientData)
        findNavController().navigate(action)
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

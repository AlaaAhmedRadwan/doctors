package com.codesroots.doctors.ui.addpatient

import android.annotation.SuppressLint
import android.content.ContentValues
import android.icu.lang.UCharacter.getAge
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.ui.addpatient.Diagnosis
import com.codesroots.data.models.ui.images.FileItem
import com.codesroots.data.models.ui.images.Xray
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.AddPatientFragmentBinding
import com.codesroots.doctors.databinding.AddPatientFragmentStep2Binding
import com.codesroots.doctors.databinding.OtpFragmentBinding
import com.codesroots.doctors.ui.addpatient.viewmodel.AddPatientViewModel
import com.codesroots.doctors.ui.addpatient.viewmodel.addPatientIntent
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesIntent
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesViewModel
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFragmentDirections
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpIntent
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch


class NextAddPatientFragment : BaseFragment(false) {

    private var _binding: AddPatientFragmentStep2Binding? = null

    private var countDownTimer: CountDownTimer? = null
    private val viewModel: AddPatientViewModel by viewModels()

    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = AddPatientFragmentStep2Binding.inflate(inflater, container, false)

        binding.apply {
            patientFieldsObservable = AddPatientFieldsObservable()
            save.setOnClickListener {
                findNavController().navigate(R.id.action_NextAddPatientFragment_to_CompleteAddPatientFragment)
            }
            ivBack.setOnClickListener {
                findNavController().popBackStack()

            }
        }


        val maritalStates = listOf("Single", "Married", "Divorced", "Widowed")
        val languages = listOf("English", "Arabic", "French", "Spanish")

// Marital State Spinner
        val maritalAdapter =
            ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                maritalStates
            ).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
        binding.spinnerPrimary.adapter = maritalAdapter

// Language Spinner
        val languageAdapter =
            ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, languages).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
        binding.spinnerSecondary.adapter = languageAdapter
        binding.spinnerTertiary.adapter = languageAdapter

        observeUiState()

        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect {
                    onLoading(it.isLoading)
                    onFullScreenLoading(it.isLoadingFullScreen)
                    onMessageError(it.message)
                    handleError(it.userMessage?.errorEntity)?.let {
                        lifecycleScope.launch {
                            viewModel.intentChannel.send(addPatientIntent.UserMessageShown)
                        }
                    }
                    Log.i(ContentValues.TAG, "observeUiState: ${it.message}")
                    observeResponse(it.data)

                }
            }
        }
    }

    private fun observeResponse(data: List<Diagnosis>?) {
        data?.let {
            if (it.isNotEmpty()) {
                findNavController().navigate(R.id.action_NextAddPatientFragment_to_CompleteAddPatientFragment)
                view?.let { view ->
                    Snackbar.make(view, "Data loaded successfully", Snackbar.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show()
            }
        }
    }


    private fun addPatient() {
        binding.patientFieldsObservable?.apply {
            val birthDay = getBirthDay()?.trim()
            val mitralStatus = getMitralStatus()?.trim()
            val height = getHeight()?.trim()
            val weight = getWeight()?.trim()
            val pmi = getPmi()?.trim()
            val basicDiagnosis = getBasicDiagnosis()?.trim()
            val secondaryDiagnosis = getSecondaryDiagnosis()?.trim()

            if (birthDay.isNullOrBlank()) {
                //      binding.textInputLayoutBirthDate.error = "Birth date is required"
                //     binding.textInputLayoutBirthDate.requestFocus()
                return
            } else {
                //   binding.textInputLayoutBirthDate.error = null
            }


            if (height.isNullOrBlank()) {
           //     binding.textInputLayoutHeight.error = "Height is required"
                //      binding.textInputLayoutHeight.requestFocus()
                return
            } else {
                //            binding.textInputLayoutHeight.error = null
            }

            if (weight.isNullOrBlank()) {
                //              binding.textInputLayoutWeight.error = "Weight is required"
                //               binding.textInputLayoutWeight.requestFocus()
                return
            } else {
                //          binding.textInputLayoutWeight.error = null
            }

//            if (pmi.isNullOrBlank()) {
//                // Assuming PMI is optional or has a default value
//                binding.inputLayoutPmi.error = "PMI is required"
//                binding.inputLayoutPmi.requestFocus()
//                return
//            } else {
//                binding.inputLayoutPmi.error = null
//            }

            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    addPatientIntent.AddPatient(
                        id = prefUtil.getUserID() ?: "",
                        tall = height.toIntOrNull() ?: 0,
                        weight = weight.toIntOrNull() ?: 0,
                        pmi = pmi ?: "50",
                        age = birthDay.toIntOrNull() ?: 0,
                        patient = prefUtil.getUserID() ?: "",
                        basic_diagnosis = basicDiagnosis ?: "",
                        secondary_diagnosis = secondaryDiagnosis ?: ""
                    )
                )
            }
        }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()

        _binding = null
    }
}
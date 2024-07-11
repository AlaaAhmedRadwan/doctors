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


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class AddPatientFragment : BaseFragment(false) {

    private var _binding: AddPatientFragmentBinding? = null

    private var countDownTimer: CountDownTimer? = null
    private val viewModel: AddPatientViewModel by viewModels()

    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = AddPatientFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            patientFieldsObservable = AddPatientFieldsObservable()
            save.setOnClickListener {
                addPatient()
            }
        }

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

                view?.let { view ->
                    Snackbar.make(view, "Data loaded successfully", Snackbar.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show()
            }
        }
    }

    @SuppressLint("HardwareIds")
    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(addPatientIntent.AddPatient("65327a67bdf268f7e2363be7",50,50,"asd",50,"65327a67bdf268f7e2363be7","basic_diagnosis","secondary_diagnosis"))

        }
    }

    private fun addPatient() {
        binding.patientFieldsObservable?.apply {
            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    addPatientIntent.AddPatient(
                        id = "65327a67bdf268f7e2363be7", // You can change this to the actual value
                        tall = getHeight()?.trim()?.toIntOrNull() ?: 50,
                        weight = getWeight()?.trim()?.toIntOrNull() ?: 50,
                        pmi = getPmi()?.trim() ?: "50",
                        age = getBirthDay()?.trim()?.toIntOrNull() ?: 50,
                        patient = getPatient()?.trim() ?: "65327a67bdf268f7e2363be7",
                        basic_diagnosis = getBasicDiagnosis()?.trim() ?: "",
                        secondary_diagnosis = getSecondaryDiagnosis()?.trim() ?: ""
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
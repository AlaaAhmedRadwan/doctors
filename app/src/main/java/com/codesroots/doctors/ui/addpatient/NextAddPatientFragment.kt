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
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.addpatient.getpatient.User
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
import com.codesroots.doctors.ui.medicinedetailsfragment.MedicineDetailsFragmentArgs
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFragmentDirections
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpIntent
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch


class NextAddPatientFragment : BaseFragment(false) {

    private var _binding: AddPatientFragmentStep2Binding? = null
    private var selectedPrimaryDiagnosisId: String? = null
    private var selectedSecondaryDiagnosisId: String? = null
    private var selectedTertiaryDiagnosisId: String? = null
     private  var patientdata:User? = null
    private var countDownTimer: CountDownTimer? = null
    private val viewModel: AddPatientViewModel by viewModels()

    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = AddPatientFragmentStep2Binding.inflate(inflater, container, false)
        arguments?.let {
            patientdata = NextAddPatientFragmentArgs.fromBundle(it).patientData
        }
        patientdata?.let {
            binding.data = it  // Ensure binding only if data is not null
        } ?: showToast("No patient data received")



        binding.apply {
            patientFieldsObservable = AddPatientFieldsObservable()
            save.setOnClickListener {
                addPatient()
            }
            ivBack.setOnClickListener {
                findNavController().popBackStack()
            }
        }

        getDiagnosisData()


        val languages = listOf("English", "Arabic", "French", "Spanish")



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
                    observeGetDiagnosisResponse(it.diagnosisData)
                    observePatientDataResponse(it.patientData)

                }
            }
        }
    }

    private fun observePatientDataResponse(data: List<User>?) {
        data?.let {
            if (it.isNotEmpty()) {
                showSnackbar("Data loaded successfully")
            } else {
            }
        }
    }
    private fun observeResponse(data: List<User>?) {
        data?.let {
            if (it.isNotEmpty()) {
                try {
                    if (findNavController().currentDestination?.id == R.id.NextAddPatientFragment) {
                        findNavController().navigate(R.id.action_NextAddPatientFragment_to_CompleteAddPatientFragment)
                    }
                } catch (e: IllegalArgumentException) {
                    Log.e("NavigationError", "Navigation failed: ${e.message}")
                }
                view?.let { view ->
                    Snackbar.make(view, "Data loaded successfully", Snackbar.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun getDiagnosisData(){
        lifecycleScope.launch {
            viewModel.intentChannel.send(addPatientIntent.GetDiagnosis())
        }
    }

    private fun addPatient() {
        binding.patientFieldsObservable?.apply {
            val basicDiagnosis = selectedPrimaryDiagnosisId ?: getBasicDiagnosis()?.trim().orEmpty()
            val secondaryDiagnosis = selectedSecondaryDiagnosisId ?: getSecondaryDiagnosis()?.trim().orEmpty()
            val tertiaryDiagnosis = selectedTertiaryDiagnosisId ?: getTertiaryDiagnosis()?.trim().orEmpty()

            val firstName = patientdata?.first_name.orEmpty()
            val lastName = patientdata?.last_name.orEmpty()
            val email = patientdata?.email.orEmpty()
            val mobile = patientdata?.mobile.orEmpty()
            val age = patientdata?.age.orEmpty()
            val address = patientdata?.address.orEmpty()
            val gender = patientdata?.gender.orEmpty()
            val weight = patientdata?.weight.orEmpty()
            val height = patientdata?.height.orEmpty()
            val race = patientdata?.race.orEmpty()
            val bsa = patientdata?.bsa.orEmpty()
            val bmi = patientdata?.bmi.orEmpty()
            val nextOfKin = binding.editTextNextOfKinName.text.toString().trim()
            val nextOfKinNumber = binding.enterMobile.text.toString().trim()
            val clinicName = binding.editTextClinicName.text.toString().trim()
            val teamName = binding.editTextTeamName.text.toString().trim()
            val nurseName = binding.editTextNurseName.text.toString().trim()

            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    addPatientIntent.AddPatient(
                        id = prefUtil.getUserID().orEmpty(),
                        patient = prefUtil.getUserID().orEmpty(),
                        basic_diagnosis = basicDiagnosis,
                        secondary_diagnosis = secondaryDiagnosis,
                        tertiary_diagnosis = tertiaryDiagnosis,
                        name_kin = nextOfKin,
                        team_name = teamName,
                        nurse_name = nurseName,
                        first_name = firstName,
                        last_name = lastName,
                        email = email,
                        mobile = mobile,
                        age = age,
                        address = address,
                        gender = gender,
                        weight = weight,
                        height = height,
                        race = race,
                        bsa = bsa,
                        bmi = bmi
                    )
                )
            }
        }

    }
    private fun observeGetDiagnosisResponse(data: List<com.codesroots.data.models.response.diagnosis.Diagnosis>?) {
        data?.let {
            val validDiagnoses = it.filter { diagnosis -> !diagnosis.name.isNullOrEmpty() }

            if (validDiagnoses.isNotEmpty()) {
                val diagnosisNames = validDiagnoses.map { it.name!! }

                setupSpinner(binding.spinnerPrimary, diagnosisNames) { position ->
                    selectedPrimaryDiagnosisId = validDiagnoses[position].id
                    binding.patientFieldsObservable?.setBasicDiagnosis(selectedPrimaryDiagnosisId.orEmpty())
                }

                setupSpinner(binding.spinnerSecondary, diagnosisNames) { position ->
                    selectedSecondaryDiagnosisId = validDiagnoses[position].id
                    binding.patientFieldsObservable?.setSecondaryDiagnosis(selectedSecondaryDiagnosisId.orEmpty())
                }

                setupSpinner(binding.spinnerTertiary, diagnosisNames) { position ->
                    selectedTertiaryDiagnosisId = validDiagnoses[position].id
                    binding.patientFieldsObservable?.setTertiaryDiagnosis(selectedTertiaryDiagnosisId.orEmpty())
                }

                with(binding.patientFieldsObservable) {
                    this?.setNextOfKin(binding.editTextNextOfKinName.text.toString().trim())
                    this?.setNextOfKinNumber(binding.enterMobile.text.toString().trim())
                    this?.setClinicName(binding.editTextClinicName.text.toString().trim())
                    this?.setTeamName(binding.editTextTeamName.text.toString().trim())
                    this?.setNurseName(binding.editTextNurseName.text.toString().trim())
                }
            } else {
                showToast("No valid diagnoses available")
            }

        } ?: showToast("No data found")
    }

    private fun setupSpinner(spinner: Spinner, items: List<String>, onItemSelected: (Int) -> Unit) {
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                onItemSelected(position)  // Trigger the callback with the selected position
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Optional: Handle if needed
            }
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()

        _binding = null
    }
    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }
}
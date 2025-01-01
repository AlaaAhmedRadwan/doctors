package com.codesroots.doctors.ui.medicationfragments



import android.R
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medicine_details.MedicineDetailsData
import com.codesroots.data.models.response.medicine_list.MedicineListData
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentAddMedicineReminderBinding
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import com.codesroots.doctors.util.FileUtils
import com.codesroots.doctors.util.image.bindImage
import kotlinx.coroutines.launch


class EditMedicineReminderFragment constructor() : BaseFragment(true) {
    private lateinit var spinnerRoute: Spinner
    private lateinit var spinnerDose: Spinner
    private lateinit var spinnerFrequency: Spinner
    private val selectedTimes = mutableListOf<String>()

    private lateinit var spinnerDuration: Spinner
    private lateinit var spinnerForm: Spinner
    private var _binding: FragmentAddMedicineReminderBinding? = null
    private val binding get() = _binding!!
    private val PICK_IMAGE_REQUEST = 1

    private lateinit var medicineDetailsModel: MedicineDetailsData
    val autoCompleteMedicineName: AutoCompleteTextView = binding.autoCompleteMedicineName
    val medicineNames =
        listOf("Paracetamol", "Ibuprofen", "Amoxicillin", "Cough Syrup", "Vitamin C")

    private var photoUri: Uri? = null
    private val viewModel: MedicineViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddMedicineReminderBinding.inflate(inflater, container, false)
        spinnerRoute = binding.spinnerRoute
        spinnerForm = binding.spinnerForm
        spinnerDose = binding.spinnerDose
        spinnerFrequency = binding.spinnerFrequency

        spinnerDuration = binding.spinnerDuration
        arguments?.let {
            medicineDetailsModel = EditMedicineReminderFragmentArgs.fromBundle(it).medicineModel
        }
        setUIData(binding)
        observeUiState()
        setupSpinners()

// Attach Adapter
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            medicineNames
        )
        autoCompleteMedicineName.setAdapter(adapter)

// Show dropdown on focus or click
        autoCompleteMedicineName.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                autoCompleteMedicineName.showDropDown()
            }
        }

        autoCompleteMedicineName.setOnClickListener {
            autoCompleteMedicineName.showDropDown()
        }
        binding.textViewImageUpload.setOnClickListener {
            openImagePicker()
        }
        binding.tvMedicineName.setText(medicineDetailsModel.name)
        binding.buttonAddRecord.setOnClickListener {
            if (photoUri != null) {
                editMedicine()
            } else {
                Toast.makeText(
                    requireContext(),
                    "No valid files selected for upload",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        return binding.root
    }

    private fun openImagePicker() {
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST)
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.uiState.collect { state ->
                onLoading(state.isLoading)
                onFullScreenLoading(state.isLoadingFullScreen)
                onMessageError(state.message)
                handleError(state.userMessage?.errorEntity)?.let {
                    lifecycleScope.launch {
                        viewModel.intentChannel.send(MedicineIntent.UserMessageShown)
                    }
                }
                observeResponse(state.addMedicineData)
            }
        }
    }


    private fun setUIData(binding: FragmentAddMedicineReminderBinding){
        binding.autoCompleteMedicineName.setText(medicineDetailsModel.name)
        bindImage(binding.imageViewUploaded,medicineDetailsModel.photo)
    }

    private fun observeResponse(data: AddMedicineResponse?) {
        data?.let {
            if (it.data != null) {
                lifecycleScope.launch {
                    viewModel.intentChannel.send(MedicineIntent.Medicine)
                }
            } else {
                Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun editMedicine() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                MedicineIntent.AddMedicine(
                    "",
                    name = binding.tvMedicineName.text.toString(),
                    amount = 1,
                    duration = 1,
                    alarm = 1,
                    repeat = 3,
                    weeklyrepeat = 1,
                    form = "1",
                    dosesTimes = listOf("12","24"),
                    medicationtimes = "1",
                    dailyrepeat = 1,
                    notes = binding.editTextNotes.text.toString(),
                    photo = FileUtils.uriToFile(requireContext(), photoUri!!)

                )
            )
        }
    }


    private fun setupSpinners() {
        val routeOptions = listOf(
            "PO (oral)",
            "SC (subcutaneous)",
            "IV ( intravenous)",
            "IM ( intramuscular)",
            "PR ( per rectum"
        )
        val formOptions = listOf("Oral", "Injection", "IV", "Topical")
        val doseOptions = listOf("1 Dose", "2 Doses", "3 Doses")
        val frequencyOptions =
            listOf("Once daily", "Twice daily", "Three times daily", "Every 6 hours")

        val durationOptions = listOf("3 days", "5 days", "7 days", "10 days", "1 month")

        setupSpinner(spinnerRoute, routeOptions)
        setupSpinner(spinnerForm, formOptions)
        setupSpinner(spinnerDose, doseOptions)
        setupSpinner(spinnerFrequency, frequencyOptions)
        setupSpinner(spinnerDuration, durationOptions)
    }

    private fun setupSpinner(spinner: Spinner, data: List<String>) {
        val adapter = ArrayAdapter(requireContext(), R.layout.simple_spinner_item, data)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null && data.data != null) {
            val uri: Uri = data.data!!
            photoUri = data.data!!
            try {
                val bitmap: Bitmap =
                    MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, uri)
                // Display the selected image in the ImageView
                binding.imageViewUploaded.setImageBitmap(bitmap)
                binding.imageViewUploaded.visibility = View.VISIBLE
                binding.textViewImageUpload.visibility = View.GONE
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

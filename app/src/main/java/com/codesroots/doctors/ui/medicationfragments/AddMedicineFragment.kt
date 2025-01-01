package com.codesroots.doctors.ui.medicationfragments

// AddMedicineReminderFragment.kt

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
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.doctors.base.BaseBottomSheetFragment
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentAddMedicineReminderBinding
import com.codesroots.doctors.ui.medicationfragments.IntegerSpinnerAdapter
import com.codesroots.doctors.ui.medicationfragments.MedicineSpinnerAdapter
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import com.codesroots.doctors.util.FileUtils
import kotlinx.coroutines.launch
import java.util.Calendar
import android.app.TimePickerDialog


class AddMedicineReminderFragment : BaseFragment(true) {
    private lateinit var spinnerRoute: Spinner
    private lateinit var spinnerDose: Spinner
    private lateinit var spinnerFrequency: Spinner
    private val selectedTimes = mutableListOf<String>()

    private lateinit var spinnerDuration: Spinner
    private lateinit var spinnerForm: Spinner

    private var _binding: FragmentAddMedicineReminderBinding? = null
    private val binding get() = _binding!!
    private val PICK_IMAGE_REQUEST = 1

    private var photoUri: Uri? = null
    private val viewModel: MedicineViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddMedicineReminderBinding.inflate(inflater, container, false)

        spinnerRoute = binding.spinnerRoute
        spinnerForm = binding.spinnerForm
        spinnerDose = binding.spinnerDose
        spinnerFrequency = binding.spinnerFrequency

        spinnerDuration = binding.spinnerDuration
        observeUiState()
        setupSpinners()
        binding.imageUpload.setOnClickListener {
            openImagePicker()
        }

        binding.buttonAddRecord.setOnClickListener {
            if (photoUri != null) {
                addMedicine()
            } else {
                Toast.makeText(
                    requireContext(), "No valid files selected for upload", Toast.LENGTH_SHORT
                ).show()
            }
        }
        val medicineNames =
            listOf("Paracetamol", "Ibuprofen", "Amoxicillin", "Cough Syrup", "Vitamin C")

        val autoCompleteMedicineName: AutoCompleteTextView = binding.autoCompleteMedicineName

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

        spinnerRoute.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View,
                position: Int,
                id: Long
            ) {
//                val selectedRoute = parent.getItemAtPosition(position).toString()
//                Toast.makeText(
//                    requireContext(),
//                    "Selected Route: $selectedRoute",
//                    Toast.LENGTH_SHORT
//                ).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        spinnerDose.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View,
                position: Int,
                id: Long
            ) {
//                val selectedDose = parent.getItemAtPosition(position).toString()
//                Toast.makeText(requireContext(), "Selected Dose: $selectedDose", Toast.LENGTH_SHORT)
//                    .show()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        binding.spinnerDose.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedDoseCount = position + 1

                // Clear previously selected times
                selectedTimes.clear()

                // Reset visibility for all dose TextViews
                binding.dose1TextView.visibility = View.GONE
                binding.dose2TextView.visibility = View.GONE
                binding.dose3TextView.visibility = View.GONE

                // Show and set up click listeners for the relevant number of dose TextViews
                if (selectedDoseCount >= 1) {
                    binding.dose1TextView.visibility = View.VISIBLE
                    setUpDoseTextView(binding.dose1TextView, 0)
                }
                if (selectedDoseCount >= 2) {
                    binding.dose2TextView.visibility = View.VISIBLE
                    setUpDoseTextView(binding.dose2TextView, 1)
                }
                if (selectedDoseCount >= 3) {
                    binding.dose3TextView.visibility = View.VISIBLE
                    setUpDoseTextView(binding.dose3TextView, 2)
                }

            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }


        return binding.root
    }

    private fun openImagePicker() {
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST)
    }

    private fun setUpDoseTextView(textView: TextView, index: Int) {
        textView.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            TimePickerDialog(
                requireContext(),
                { _, selectedHour, selectedMinute ->
                    // Format the selected time and set it on the TextView
                    val formattedTime = String.format("%02d:%02d %s",
                        if (selectedHour > 12) selectedHour - 12 else selectedHour,
                        selectedMinute,
                        if (selectedHour >= 12) "PM" else "AM"
                    )
                    textView.text = formattedTime

                    // Update selectedTimes array
                    val timeIn24Hour = String.format("%02d:%02d", selectedHour, selectedMinute)
                    if (index < selectedTimes.size) {
                        selectedTimes[index] = timeIn24Hour
                    } else {
                        selectedTimes.add(timeIn24Hour)
                    }
                },
                hour,
                minute,
                false // Use 12-hour format; set to true for 24-hour format
            ).show()
        }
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

    private fun addMedicine() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                MedicineIntent.AddMedicine(
                    "6534e0d1290137a889a7c78e",
                    name = binding.autoCompleteMedicineName.text.toString(),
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
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, data)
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
                binding.imageUpload.visibility = View.GONE
                binding.textViewFormImageUpload.visibility = View.GONE
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

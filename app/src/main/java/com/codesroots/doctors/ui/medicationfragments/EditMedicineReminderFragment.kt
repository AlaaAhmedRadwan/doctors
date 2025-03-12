package com.codesroots.doctors.ui.medicationfragments



import android.R
import android.app.Activity
import android.app.DatePickerDialog
import android.app.TimePickerDialog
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
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medications_time.Medicationtime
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
import java.util.Calendar


class EditMedicineReminderFragment constructor() : BaseFragment(true) {
    private lateinit var spinnerRoute: Spinner
    private lateinit var spinnerDose: Spinner


    private lateinit var spinnerDuration: Spinner
    private lateinit var spinnerForm: Spinner
    private var _binding: FragmentAddMedicineReminderBinding? = null
    private val binding get() = _binding!!

    private val PICK_IMAGE_REQUEST = 1
    private var photoUri: Uri? = null
    private val selectedTimes = mutableListOf<String>()

    private lateinit var formList: List<String>
    private var selectedForm: String = ""
    private var selectedRoute: String = ""
    private var selectedDose: String = ""
    private var selectedAmount: Int = 1
    private var selectedDuration: Int = 1
    private var selectedStartDate: String = ""
    private var selectedMedicationTimeID: String = ""
    private var selectedMedicationID: String = ""

    private lateinit var medicineDetailsModel: MedicineDetailsData

    private val viewModel: MedicineViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddMedicineReminderBinding.inflate(inflater, container, false)
        spinnerRoute = binding.spinnerRoute
        spinnerForm = binding.spinnerForm
        spinnerDose = binding.spinnerDose

        arguments?.let {
            medicineDetailsModel = EditMedicineReminderFragmentArgs.fromBundle(it).medicineModel
        }
        setupMedicationTimeSpinner(medicineDetailsModel.medicationtimes!!)
        setUIData(binding)
        observeUiState()
        setupSpinners()
        setupRouteSpinner()
// Attach Adapter
        binding.backIcon.setOnClickListener { findNavController().popBackStack() }

        binding.textViewImageUpload.setOnClickListener {
            openImagePicker()
        }


        return binding.root
    }
    private fun setupRouteSpinner() {
        val routeOptions = listOf("Oral", "Injection", "Topical", "Inhalation") // Example options

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, routeOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerRoute.adapter = adapter

        binding.spinnerRoute.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                selectedRoute = routeOptions[position]  // Store the selected route
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                selectedRoute = routeOptions[0]  // Default to the first option if nothing is selected
            }
        }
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
    private fun setupSpinners() {
        val doseOptions = listOf("1 Dose", "2 Doses", "3 Doses")
        val routeOptions = listOf("Oral", "Injection", "Topical", "Inhalation") // Example options
        formList = listOf("Tablet", "Capsule", "Liquid", "Injection") // Add your own items

        val formAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, formList)
        formAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerForm.adapter = formAdapter

        // Dose spinner setup
        val doseAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, doseOptions).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerDose.adapter = doseAdapter



        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, routeOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerRoute.adapter = adapter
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

                // Default dose times: 12 PM, 8 AM, 4 PM
                val defaultTimes = listOf("12:00 PM", "08:00 AM", "04:00 PM")
                val defaultTimes24 = listOf("12:00", "08:00", "16:00")

                // Show and set up click listeners for the relevant number of dose TextViews
                if (selectedDoseCount >= 1) {
                    binding.dose1TextView.visibility = View.VISIBLE
                    binding.dose1TextView.text = defaultTimes[0] // Set default time
                    selectedTimes.add(defaultTimes24[0]) // Add to selected times
                    setUpDoseTextView(binding.dose1TextView, 0)
                }
                if (selectedDoseCount >= 2) {
                    binding.dose2TextView.visibility = View.VISIBLE
                    binding.dose2TextView.text = defaultTimes[1] // Set default time
                    selectedTimes.add(defaultTimes24[1]) // Add to selected times
                    setUpDoseTextView(binding.dose2TextView, 1)
                }
                if (selectedDoseCount >= 3) {
                    binding.dose3TextView.visibility = View.VISIBLE
                    binding.dose3TextView.text = defaultTimes[2] // Set default time
                    selectedTimes.add(defaultTimes24[2]) // Add to selected times
                    setUpDoseTextView(binding.dose3TextView, 2)
                }
                selectedDose = doseOptions[position]

            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }



        // Handle frequency selection
        selectedAmount =   binding.selectedAmount.text.toString().toInt()

        // Handle duration selection
        binding.spinnerForm.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                selectedForm = formList[position]  // Store the selected item
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                selectedForm = ""
            }
        }
        binding.spinnerRoute.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                selectedRoute = routeOptions[position]  // Store the selected route
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                selectedRoute = routeOptions[0]  // Default to the first option if nothing is selected
            }
        }
        binding.linearStartDate.setOnClickListener {
            showDatePicker()
        }
        binding.buttonAddRecord.setOnClickListener {
            if (photoUri != null) {
                validateForm()
            } else {
                Toast.makeText(
                    requireContext(), "No valid files selected for upload", Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
    private fun setupDoseSelection() {
        binding.spinnerDose.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                handleDoseSelection(position + 1)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun handleDoseSelection(selectedDoseCount: Int) {
        selectedTimes.clear()
        val doseTextViews = listOf(binding.dose1TextView, binding.dose2TextView, binding.dose3TextView)
        val defaultTimes = listOf("12:00 PM", "08:00 AM", "04:00 PM")
        val defaultTimes24 = listOf("12:00", "08:00", "16:00")

        doseTextViews.forEach { it.visibility = View.GONE }

        for (i in 0 until selectedDoseCount) {
            doseTextViews[i].apply {
                visibility = View.VISIBLE
                text = defaultTimes[i]
                setUpDoseTextView(this, i)
                selectedTimes.add(defaultTimes24[i])
            }
        }
    }
    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(requireContext(), { _, selectedYear, selectedMonth, selectedDay ->
            val formattedDate = String.format("%04d-%02d-%02d", selectedYear, selectedMonth + 1, selectedDay)
            selectedStartDate = formattedDate
            binding.calendarStartDate.text = formattedDate // Update UI with selected date
        }, year, month, day)

        datePickerDialog.show()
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
                    val formattedTime = String.format(
                        "%02d:%02d %s",
                        if (selectedHour > 12) selectedHour - 12 else selectedHour,
                        selectedMinute,
                        if (selectedHour >= 12) "PM" else "AM"
                    )
                    textView.text = formattedTime

                    // Update selectedTimes array in 24-hour format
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
    private fun setupMedicationTimeSpinner(timeOptions: List<com.codesroots.data.models.response.medicine_details.Medicationtime>) {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            timeOptions.map { it.name }
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.medicationTimeSpinner.adapter = adapter

        binding.medicationTimeSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                selectedMedicationTimeID = timeOptions[position]._id!!
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun setUIData(binding: FragmentAddMedicineReminderBinding){
        binding.imageUpload.setOnClickListener { openImagePicker() }

        binding.autoCompleteMedicineName.setText(medicineDetailsModel.name)
        if (medicineDetailsModel.photo!=null){
            binding.imageViewUploaded.isVisible = true
            bindImage(binding.imageViewUploaded,medicineDetailsModel.photo)
        }
        setupDoseSelection()

    }
    private fun validateForm(): Boolean {
        var isValid = true

        // Validate Medicine Name
        val medicineName = binding.autoCompleteMedicineName.text.toString().trim()
        if (medicineName.isEmpty()) {
            binding.autoCompleteMedicineName.error = "Please enter medicine name"
            isValid = false
        } else {
            binding.autoCompleteMedicineName.error = null
        }

        // Validate Medication Time Selection
        if (selectedMedicationTimeID.isEmpty()) {
            Toast.makeText(requireContext(), "Please select a medication time", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Dose Selection
        if (selectedDose.isEmpty()) {
            Toast.makeText(requireContext(), "Please select a dose amount", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Amount
        val amountText = binding.selectedAmount.text.toString()
        if (amountText.isEmpty() || amountText.toIntOrNull() == null || amountText.toInt() <= 0) {
            binding.selectedAmount.error = "Enter a valid amount"
            isValid = false
        } else {
            binding.selectedAmount.error = null
            selectedAmount = amountText.toInt()
        }

        // Validate Duration
        val durationText = binding.spinnerDuration.text.toString()


        if (durationText.isEmpty() || durationText.toIntOrNull() == null || durationText.toInt() <= 0) {
            binding.spinnerDuration.error = "Enter a valid duration"
            isValid = false
        } else {
            binding.spinnerDuration.error = null
            selectedDuration = durationText.toInt()
        }

        // Validate Form Selection
        if (selectedForm.isEmpty()) {
            Toast.makeText(requireContext(), "Please select a medicine form", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Route Selection
        if (selectedRoute.isEmpty()) {
            Toast.makeText(requireContext(), "Please select a route of administration", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Start Date Selection
        if (selectedStartDate.isEmpty()) {
            Toast.makeText(requireContext(), "Please select a start date", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Selected Times
        if (selectedTimes.isEmpty()) {
            Toast.makeText(requireContext(), "Please select at least one dose time", Toast.LENGTH_SHORT).show()
            isValid = false
        }
        if (isValid){
            editMedicine()
        }

        return isValid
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
                    prefUtil.getUserID()?:"",
                    name = binding.autoCompleteMedicineName.text.toString(),
                    amount = selectedAmount,
                    duration = selectedDuration,
                    alarm = 1,
                    repeat = 3,
                    route = selectedRoute,
                    weeklyrepeat = 1,
                    form = selectedForm,
                    dosesTimes = selectedTimes,
                    nextDoseTime = selectedStartDate,
                    medicationList = selectedMedicationID,
                    medicationTimes = selectedMedicationTimeID,
                    dailyrepeat = 1,
                    notes = binding.editTextNotes.text.toString(),
                    photo = FileUtils.uriToFile(requireContext(), photoUri!!)
                )
            )
        }    }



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
                binding.imageUpload.visibility = View.GONE
                binding.textViewFormImageUpload.visibility = View.GONE

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    }
}

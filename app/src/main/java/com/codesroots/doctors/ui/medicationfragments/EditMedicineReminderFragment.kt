package com.codesroots.doctors.ui.medicationfragments// AddMedicineReminderFragment.kt

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentAddMedicineReminderBinding
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import com.codesroots.doctors.util.FileUtils
import kotlinx.coroutines.launch


class EditMedicineReminderFragment constructor() : BaseFragment(true) {
    private lateinit var spinnerMedicine: Spinner
    private lateinit var spinnerAmount: Spinner
    private lateinit var spinnerTime: Spinner
    private lateinit var spinnerRepeats: Spinner
    private var _binding: FragmentAddMedicineReminderBinding? = null
    private val binding get() = _binding!!
    private val PICK_IMAGE_REQUEST = 1
    private lateinit var medicineModel: MedicineModel

    private var photoUri: Uri? = null
    private val viewModel: MedicineViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddMedicineReminderBinding.inflate(inflater, container, false)

        spinnerMedicine = binding.spinnerMedicine
        spinnerAmount = binding.spinnerAmount
        spinnerTime = binding.spinnerDays
        spinnerRepeats = binding.spinnerRepeats
        arguments?.let {
            medicineModel = EditMedicineReminderFragmentArgs.fromBundle(it).medicineModel
        }
        observeUiState()
        setupSpinners()
        binding.textViewImageUpload.setOnClickListener {
            openImagePicker()
        }
        binding.medicineName.setText(medicineModel.name)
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
                    name = binding.medicineName.text.toString(),
                    amount = 1,
                    duration = 1,
                    alarm = 1,
                    repeat = 3,
                    weeklyrepeat = 1,
                    dailyrepeat = 1,
                    notes = binding.editTextNotes.text.toString(),
                    photo = FileUtils.uriToFile(requireContext(), photoUri!!)

                )
            )
        }
    }

    // val name: String, val amount: Int, val duration: Int,
//        val alarm: String,
//        val repeat: String,
//        val weeklyrepeat: String,
//        val dailyrepeat: String,
//        val notes: String,
//        val photo: File,
    private fun setupSpinners() {
        val medicines = listOf(
            Medicine("Medicine A"),
            Medicine("Medicine A"),
        )

        val repeats = listOf(
            1, 2, 3, 4, 5, 6, 7

        )

        val weeklyRepeats = listOf(
            1, 2, 3, 4, 5, 6, 7
        )

        val adapter = MedicineSpinnerAdapter(requireContext(), medicines)
        val adapterAmount = IntegerSpinnerAdapter(requireContext(), repeats)
        val adapterWeeklyRepeats = IntegerSpinnerAdapter(requireContext(), weeklyRepeats)
        spinnerMedicine.adapter = adapter
        spinnerAmount.adapter = adapterAmount
        spinnerTime.adapter = adapter
        spinnerTime.adapter = adapter
        spinnerRepeats.adapter = adapterWeeklyRepeats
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

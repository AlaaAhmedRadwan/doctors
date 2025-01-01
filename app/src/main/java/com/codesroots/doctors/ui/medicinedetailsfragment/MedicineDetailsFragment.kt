package com.codesroots.doctors.ui.medicinedetailsfragment// AddMedicineReminderFragment.kt


import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medicine_details.MedicineDetailsData
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel
import com.codesroots.data.models.response.medicine_list.MedicineListData
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.MedicineDetailsBinding
import com.codesroots.doctors.ui.medicationfragments.MedicationFragmentDirections
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import com.codesroots.doctors.util.image.bindImage

import kotlinx.coroutines.launch


class MedicineDetailsFragment constructor() : BaseFragment(true) {

    private var _binding: MedicineDetailsBinding? = null
    private val binding get() = _binding!!

    private lateinit var medicineModel: MedicineListData
    private lateinit var medicineDetailsModel: MedicineDetailsData

    private val viewModel: MedicineViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = MedicineDetailsBinding.inflate(inflater, container, false)

        arguments?.let {
            medicineModel = MedicineDetailsFragmentArgs.fromBundle(it).medicineModell
        }



        observeUiState()
        getAllData()

        updateDoseStatus(true, true, false, 3)

        return binding.root
    }


    private fun observeDeleteResponse(isDeleted: Boolean?) {
        isDeleted?.let {
            if (it) {
                Toast.makeText(requireContext(), getString(R.string.delete), Toast.LENGTH_SHORT)
                    .show()

                findNavController().popBackStack()
            }

        }
    }

    private fun observeCheckDoneResponse() {
        binding.checkDoneView.isVisible = true
        binding.checkDonBtn.isVisible = false
        binding.checkDoneView.isClickable = false
    }

    private fun deleteMedicine(medicineId: String) {
        lifecycleScope.launch {
            viewModel.intentChannel.send(MedicineIntent.DeleteMedicineReminder(medicineId))
        }
    }


    private fun editMedicineFragment(medicineModel:MedicineDetailsData) {
        val action =
            MedicineDetailsFragmentDirections.actionMedicationFragmentToEditMedicineReminderFragment(
                medicineModel
            )
        findNavController().navigate(action)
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

                if (state.deleteReminderResponse != null) {
                    observeDeleteResponse(state.deleteReminderResponse)
                }

                if (state.medicineDetails != null) {
                    val medicineId = state.medicineDetails.data[0]._id
                    medicineDetailsModel = state.medicineDetails.data[0]
                    binding.editIcon.setOnClickListener {
                        editMedicineFragment(medicineDetailsModel)
                    }

                    binding.data = state.medicineDetails.data[0]

                    binding.deleteIcon.setOnClickListener {
                        showDeleteConfirmationDialog(medicineId?:"")
                    }
                    binding.checkDonBtn.setOnClickListener {
                        lifecycleScope.launch {
                            viewModel.intentChannel.send(
                                MedicineIntent.CheckMedicine(
                                    medicineId?:"",
                                    "1"
                                )
                            )
                        }
                    }



                  if (state.medicineDetails.data[0].done == 0){
                      binding.checkDonBtn.isVisible = true
                      binding.checkDoneView.isVisible = false

                  }else{
                      binding.checkDoneView.isVisible = true
                      binding.checkDonBtn.isVisible = false

                  }

                }
                if (!state.checkMedicine?.data?.medications.isNullOrEmpty()) {
                    observeCheckDoneResponse()
                }

                observeResponse(state.addMedicineData)
            }
        }
    }
    private fun showDeleteConfirmationDialog(medicineId: String) {
        val builder = android.app.AlertDialog.Builder(requireContext())
        builder.setTitle(getString(R.string.confirm_deletion))
        builder.setMessage(getString(R.string.are_you_sure_you_want_to_delete))

        builder.setPositiveButton(getString(R.string.delete)) { _, _ ->
            // Perform delete action
            deleteMedicine(medicineId)

        }

        builder.setNegativeButton(getString(R.string.cancel)) { dialog, _ ->
            // Dismiss the dialog
            dialog.dismiss()
        }

        builder.show()
    }

    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                MedicineIntent.MedicineDetails(
                    medicineModel._id ?: "",
                    "6534e0d1290137a889a7c78e"
                )
            )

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


    // Sample function to update the UI based on backend data
    private fun updateDoseStatus(
        dose1Taken: Boolean,
        dose2Taken: Boolean,
        dose3Taken: Boolean,
        totalDoses: Int
    ) {
        // Define Colors
        val activeColor = Color.parseColor("#386DD8") // Active color for labels
        val inactiveColor = Color.parseColor("#BCC3CF") // Inactive color for labels
        // Handle different dose counts based on `totalDoses`

        // Step 1
        val step1Circle = binding.step1Circle
        val step1Label = binding.step1Label
        val step1Line = binding.step1LineComplete
        val stepOrangeLine = binding.step1LineOrange
        val stepGreyLine = binding.step1LineGrey

        // Step 2
        val step2Circle = binding.step2Circle
        val step2Label = binding.step2Label
        val step2Line = binding.step2Line
        val stepOrangeLine2 = binding.step2LineOrange
        val stepGreyLine2 = binding.step2LineGrey
        // Step 3
        val step3Circle = binding.step3Circle
        val step3Label = binding.step3Label
        when (totalDoses) {
            3 -> {
                // All 3 steps visible
                step3Circle.visibility = View.VISIBLE
                step3Label.visibility = View.VISIBLE
                step2Line.visibility = View.VISIBLE
            }

            2 -> {
                // Show only the first two steps, hide third step
                step3Circle.visibility = View.GONE
                step3Label.visibility = View.GONE
                step2Line.visibility = View.VISIBLE
            }

            1 -> {
                // Show only the first step, hide second and third steps
                step2Circle.visibility = View.GONE
                step2Label.visibility = View.GONE
                step3Circle.visibility = View.GONE
                step3Label.visibility = View.GONE
                step2Line.visibility = View.GONE
            }

            0 -> {
                // If no doses taken, hide everything
                step1Circle.visibility = View.GONE
                step1Label.visibility = View.GONE
                step2Circle.visibility = View.GONE
                step2Label.visibility = View.GONE
                step3Circle.visibility = View.GONE
                step3Label.visibility = View.GONE
                step2Line.visibility = View.GONE
            }
        }


        if (dose1Taken) {
            step1Circle.setBackgroundResource(R.drawable.check_dose_done) // Active circle style
            step1Label.setTextColor(activeColor) // Active color
            step1Circle.text = "" // Clear text inside circle
            step1Line.visibility = View.VISIBLE // Show the line after the first dose is taken
            stepOrangeLine.visibility = View.GONE
            stepGreyLine.visibility = View.GONE
        } else {
            step1Circle.setBackgroundResource(R.drawable.circle_frame_inactive) // Inactive circle style
            step1Label.setTextColor(inactiveColor) // Inactive color
            step1Line.visibility = View.GONE // Hide the line if the first dose isn't taken
        }



        if (dose2Taken) {
            step2Circle.setBackgroundResource(R.drawable.check_dose_done)
            step2Label.setTextColor(activeColor)
            step2Circle.text = "" // Clear text inside circle
            step2Line.visibility = View.VISIBLE // Hide the line after the second dose is taken
            stepOrangeLine2.visibility = View.GONE
            stepGreyLine2.visibility = View.GONE
            step3Circle.setBackgroundResource(R.drawable.circle_frame_primary)

        } else {
            step2Circle.setBackgroundResource(R.drawable.circle_frame_primary)
            step2Label.setTextColor(inactiveColor)
            step2Line.visibility = View.GONE // Ensure the regular line is hidden
            stepOrangeLine2.visibility = View.VISIBLE // Show orange line
            stepGreyLine2.visibility = View.VISIBLE // Show grey line
            step3Circle.setBackgroundResource(R.drawable.circle_frame_inactive)
        }


        if (dose3Taken) {
            step3Circle.setBackgroundResource(R.drawable.check_dose_done)
            step3Label.setTextColor(activeColor)
            step3Circle.text = "" // Clear text inside circle
        } else {

            step3Label.setTextColor(inactiveColor)
        }

    }


}

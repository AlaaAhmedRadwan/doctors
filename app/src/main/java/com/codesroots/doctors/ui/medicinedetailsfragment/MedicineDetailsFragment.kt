package com.codesroots.doctors.ui.medicinedetailsfragment// AddMedicineReminderFragment.kt


import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Build.*
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.checkSelfPermission
import androidx.core.content.ContextCompat.getSystemService
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.codesroots.core.utils.Constants.TAG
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
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging

import kotlinx.coroutines.launch


class MedicineDetailsFragment constructor() : BaseFragment(true) {

    private var _binding: MedicineDetailsBinding? = null
    private val binding get() = _binding!!

    private lateinit var medicineModel: MedicineListData
    private lateinit var medicineDetailsModel: MedicineDetailsData

    private val viewModel: MedicineViewModel by viewModels()
    @SuppressLint("StringFormatInvalid")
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


binding.backIcon.setOnClickListener { findNavController().navigateUp() }
        return binding.root
    }


    private fun observeDeleteResponse(isDeleted: Boolean?) {
        isDeleted?.let {
            if (it) {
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
        Log.d("editMedicineFragment", "MedicineModel: $medicineModel")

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

                    if (state.medicineDetails.data[0].matchingDoseTime.isNullOrEmpty()){
                        binding.checkDonBtn.isVisible = false
                        binding.checkDoneView.isVisible = true
                    }else{
                        binding.checkDoneView.isVisible = false
                        binding.checkDonBtn.isVisible = true
                    }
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

                        val action =
                            MedicineDetailsFragmentDirections.actionMedicationDetailsFragmentToReminderFragment(
                                medicineDetailsModel
                            )
                        findNavController().navigate(action)
//                        lifecycleScope.launch {
//                            viewModel.intentChannel.send(
//                                MedicineIntent.TakeMedicine(
//                                    medicineId?:"",prefUtil.getUserID()?:""
//                                )
//                            )
//                        }
                    }
                    val data = state.medicineDetails.data[0]
                    val took1 = data.took!! >= 1  // This sets took1 to true if data.took is 1 or less, otherwise false
                    val took2 = data.took !! >= 2  // This sets took1 to true if data.took == 1, otherwise false
                    val took3 = data.took !! >= 3 // This sets took1 to true if data.took == 1, otherwise false


                    updateDoseStatus(took1, took2, took3, state.medicineDetails.data[0].totalDoses!!)

                    val remainingDoses = ( state.medicineDetails.data[0].totalDoses ?: 0) - ( state.medicineDetails.data[0].dosesTaken ?: 0)
                    "$remainingDoses Capsules left".also { binding.tvRemainingCapsules.text = it }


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
                    prefUtil.getUserID()?:""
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
           //     Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
            }
        }
    }


    private fun updateDoseStatus(
        dose1Taken: Boolean,
        dose2Taken: Boolean,
        dose3Taken: Boolean,
        totalDoses: Int
    ) {
        binding.stepsTwoDoseView.isVisible = (totalDoses == 2)
        binding.stepsThreeDoseView.isVisible = (totalDoses == 3)

        when (totalDoses) {
            3 -> {
                binding.step3Circle.visibility = View.VISIBLE
                binding.step3Label.visibility = View.VISIBLE
                binding.step2Line.visibility = View.VISIBLE
            }

            2 -> {
                binding.step3Circle.visibility = View.GONE
                binding.step3Label.visibility = View.GONE
                binding.step2Line.visibility = View.VISIBLE
            }

            1 -> {
                binding.stepsThreeDoseView.isVisible = false
            }

            0 -> {
                binding.step1Circle.visibility = View.GONE
                binding.step1Label.visibility = View.GONE
                binding.step2Circle.visibility = View.GONE
                binding.step2Label.visibility = View.GONE
                binding.step3Circle.visibility = View.GONE
                binding.step3Label.visibility = View.GONE
                binding.step2Line.visibility = View.GONE
            }
        }


        // Step 1
        val step1Circle = binding.step1Circle
        val step1Label = binding.step1Text
        val step1Line = binding.step1LineComplete
        val stepOrangeLine = binding.step1LineOrange
        val stepGreyLine = binding.step1LineGrey

        // Step 2
        val step2Circle = binding.step2Circle
        val step2Label = binding.step2Text
        val step2Line = binding.step2Line
        val stepOrangeLine2 = binding.step2LineOrange
        val stepGreyLine2 = binding.step2LineGrey
        // Step 3
        val step3Circle = binding.step3Circle
        val step3Label = binding.step3Label

        // Define Colors
        val activeColor = Color.parseColor("#386DD8") // Active color for labels
        val inactiveColor = Color.parseColor("#BCC3CF") // Inactive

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

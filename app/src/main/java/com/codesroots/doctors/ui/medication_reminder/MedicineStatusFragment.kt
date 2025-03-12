package com.codesroots.doctors.ui.medication_reminder

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.medicine_details.MedicineDetailsData
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.MedicationReminderCardBinding
import com.codesroots.doctors.ui.medication_reminder.viewmodel.MedicineReminderIntent
import com.codesroots.doctors.ui.medication_reminder.viewmodel.ReminderViewModel
import com.codesroots.doctors.ui.medicationfragments.EditMedicineReminderFragmentArgs
import com.codesroots.doctors.ui.medicinedetailsfragment.MedicineDetailsFragmentArgs
import kotlinx.coroutines.launch


class MedicineStatusFragment : BaseFragment(true) {
    private val viewModel: ReminderViewModel by viewModels()
    private var _binding: MedicationReminderCardBinding? = null
    private var medicineID :String ?=""
    private var doseTime :String ?=""
    private var doseTimeID :String ?=""
    private val binding get() = _binding!!
    private lateinit var medicineDetailsModel: MedicineDetailsData

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = MedicationReminderCardBinding.inflate(inflater, container, false)
        arguments?.let {
            medicineDetailsModel = EditMedicineReminderFragmentArgs.fromBundle(it).medicineModel
        }
        // Get data from arguments

         medicineID= medicineDetailsModel._id
         doseTime=  medicineDetailsModel.dosetimes.toString()
         doseTimeID= medicineDetailsModel.dosetimes?.get(0)?._id

        // Display the data in the dialog
        binding.reminderTime.text = medicineDetailsModel.name
        binding.medicineDescription.text = medicineDetailsModel.notes

        observeUiState()
        getAllData()
        binding.remindMeButton.setOnClickListener {
            delayReminder(medicineID?:"",doseTimeID?:"")
        }
  binding.dismissButton.setOnClickListener {
findNavController().navigateUp()
  }


        binding.checkDoneButton.setOnClickListener {
            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    MedicineReminderIntent.TakeMedicine(
                        medicineID?:"",prefUtil.getUserID()?:"",doseTimeID?:""
                    )
                )
            }
        }

        return binding.root
    }

    private fun observeMedicineResponse(data: MedicineDetailsData?) {
        data?.let {
            if (it!=null) {
                // Set up click listeners

         binding.data = data

            } else {


            }
        }
    }

    private fun observeTakeMedicineResponse(data: TakeMedicineResponse?) {
        data?.let {
            if (it!=null) {
                findNavController().navigateUp()
            } else {

            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Log to ensure the method is called
        Log.d("ReminderPopupFragment", "onViewCreated called")

        // Now observe uiState safely
        observeUiState()
    }

    private fun observeUiState() {
        // Use viewLifecycleOwner to ensure it's lifecycle-aware
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.uiState.collect { state ->
                Log.d("ReminderPopupFragment", "UI State updated: $state")

                if (state.isLoadingFullScreen) {
                    onFullScreenLoading(true)
                } else {
                    onFullScreenLoading(false)
                }

                if (!state.message.isNullOrEmpty()) {
                    onMessageError(state.message)
                }
                if (!state.medicineDetailsData?.data.isNullOrEmpty()){
                    observeMedicineResponse(state.medicineDetailsData?.data?.get(0))
                }
                observeTakeMedicineResponse(state.takeMedicineData)
                state.medicineReminder?.data?.let { data ->
                    Log.d("ReminderPopupFragment", "Data received: $data")
                    if (data.acknowledged) {
findNavController().navigateUp()
                    }
                }
            }


        }
    }



    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                MedicineReminderIntent.MedicineDetails(
                    medicineID ?: "",
                    prefUtil.getUserID()?:""
                )
            )

        }


    }
    private fun delayReminder(medicineID:String,doseTimeID: String) {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                MedicineReminderIntent.DelayMedicineReminder(
                    medicineID,
                    doseTimeID
                )
            )
        }
    }
}

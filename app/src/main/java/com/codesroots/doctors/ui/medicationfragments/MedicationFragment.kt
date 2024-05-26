package com.codesroots.doctors.ui.medicationfragments

import AddMedicineReminderFragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.MedicationsFragmentBinding

class MedicationFragment  : Fragment() {

    private var _binding: MedicationsFragmentBinding? = null


    private val binding get() = _binding!!

    private lateinit var navController: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = MedicationsFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            reminderButton.setOnClickListener {
                openAddMedicineReminderFragment()

            }
        }




        return binding.root

    }
    private fun openAddMedicineReminderFragment() {
        val addMedicineReminderFragment = AddMedicineReminderFragment()
        addMedicineReminderFragment.show(childFragmentManager, "AddMedicineReminderFragment")
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }


    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

}
package com.codesroots.doctors.ui.medicationfragments

import AddMedicineReminderFragment
import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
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
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.MedicationsFragmentBinding
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import com.codesroots.doctors.ui.reportsfragment.ReportsAdapter
import com.codesroots.doctors.ui.reportsfragment.ReportsIntent
import com.codesroots.doctors.ui.reportsfragment.ReportsViewModel
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class MedicationFragment  : BaseFragment(true) {

    private var _binding: MedicationsFragmentBinding? = null

    private lateinit var adapter:MedicineAdapter

    private val binding get() = _binding!!

    private val viewModel: MedicineViewModel by viewModels()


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

        setupRecyclerView()
        observeUiState()
        getAllData()
        return binding.root

    }
    private fun openAddMedicineReminderFragment() {
        val addMedicineReminderFragment = AddMedicineReminderFragment()
        addMedicineReminderFragment.show(childFragmentManager, "AddMedicineReminderFragment")
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }
    @SuppressLint("HardwareIds")
    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(MedicineIntent.Medicine)

        }
    }
    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState
                    .collect {
                        onLoading(it.isLoading)
                        onFullScreenLoading(it.isLoadingFullScreen)
                        onMessageError(it.message)
                        handleError(it.userMessage?.errorEntity)?.let {
                            lifecycleScope.launch {
                                viewModel.intentChannel.send(MedicineIntent.UserMessageShown)
                            }
                        }
                        Log.i(
                            ContentValues.TAG,
                            "observeUiState: ${it.message}"
                        )
                        observeMedicineResponse(it.data)
                        observeDeleteResponse(it.deleteReminderResponse)
                    }
            }
        }
    }
    private fun observeMedicineResponse(data: List<MedicineModel>?) {
        data?.let {
            if (!it.isNullOrEmpty()) {
                adapter.submitList(data)

            } else {

                Toast.makeText(requireContext(),"failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun setupRecyclerView() {
        adapter = MedicineAdapter(
            onItemClick ={}
                ,
            onItemRemove ={
                lifecycleScope.launch {
                    viewModel.intentChannel.send(MedicineIntent.DeleteMedicineReminder(it.id!!))

                }
            }

        )
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@MedicationFragment.adapter
        }
    }
    private fun observeDeleteResponse(isDeleted: Boolean?) {
        isDeleted?.let {
            if (isDeleted) {
                Toast.makeText(requireContext(), getString(R.string.delete), Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

}
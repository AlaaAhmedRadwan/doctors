package com.codesroots.doctors.ui.medicationfragments

import AddMedicineReminderFragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.MedicationsFragmentBinding
import com.codesroots.doctors.ui.medicationfragments.viewmodel.EventObserver
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import kotlinx.coroutines.launch

class MedicationFragment : BaseFragment(true) {

    private var _binding: MedicationsFragmentBinding? = null
    private lateinit var adapter: MedicineAdapter
    private val binding get() = _binding!!
    private val viewModel: MedicineViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = MedicationsFragmentBinding.inflate(inflater, container, false)
        setupRecyclerView()
        observeDeleteEvent()
        observeUiState()

        binding.reminderButton.setOnClickListener {
            showAddMedicineFragment()
        }


        return binding.root
    }
    private fun showAddMedicineFragment() {
        val addMedicineFragment = AddMedicineReminderFragment()
        addMedicineFragment.show(childFragmentManager, "AddVitalSignsFragment")
    }


        private fun showEditMedicineFragment(medicine: MedicineModel) {
            val medicineModel = MedicineModel(
                alarm = medicine.alarm,
                notes = medicine.notes,
                name = medicine.name,
                duration =medicine.duration,
                id = medicine.id,
                photo = medicine.photo,
                lastalarmdate = medicine.lastalarmdate,
                took = medicine.took
            )

            val action = MedicationFragmentDirections.actionMedicationFragmentToEditMedicineReminderFragment(medicineModel)
            findNavController().navigate(action)
        }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (viewModel.uiState.value.data.isNullOrEmpty()) {
            getAllData()
        } else {
            adapter.submitList(viewModel.uiState.value.data)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(MedicineIntent.Medicine)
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
                observeMedicineResponse(state.data)
                observeDeleteResponse(state.deleteReminderResponse)
            }
        }
    }

    private fun observeMedicineResponse(data: List<MedicineModel>?) {
        data?.let {
            if (it.isNotEmpty()) {
                adapter.submitList(it)
                binding.recyclerView.smoothScrollToPosition(0)  // Optionally scroll to the top

            } else {
                Toast.makeText(requireContext(), "failed", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun observeDeleteResponse(isDeleted: Boolean?) {
        isDeleted?.let {
            if (it) {
                Toast.makeText(requireContext(), getString(R.string.delete), Toast.LENGTH_SHORT).show()
                getAllData()
            }
        }
    }

    private fun observeDeleteEvent() {
        viewModel.deleteEvent.observe(viewLifecycleOwner, EventObserver { isDeleted ->
            if (isDeleted) {
                Toast.makeText(requireContext(), getString(R.string.delete), Toast.LENGTH_SHORT).show()
                getAllData()
            }
        })
    }

    private fun setupRecyclerView() {
        adapter = MedicineAdapter(
            onItemClick = { /* handle item click */ },
            onItemRemove = { medicine ->
                lifecycleScope.launch {
                    viewModel.intentChannel.send(MedicineIntent.DeleteMedicineReminder(medicine.id!!))

                }
            },
            onItemEdit = {
                showEditMedicineFragment(medicine = it )
            }

        )
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@MedicationFragment.adapter
        }
    }
}



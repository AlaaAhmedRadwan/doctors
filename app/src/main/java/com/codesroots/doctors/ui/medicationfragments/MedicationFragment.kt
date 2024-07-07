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
import androidx.lifecycle.Observer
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
import com.codesroots.doctors.ui.medicationfragments.viewmodel.Event
import com.codesroots.doctors.ui.medicationfragments.viewmodel.EventObserver
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import com.codesroots.doctors.ui.reportsfragment.ReportsAdapter
import com.codesroots.doctors.ui.reportsfragment.ReportsIntent
import com.codesroots.doctors.ui.reportsfragment.ReportsViewModel
import com.google.android.material.snackbar.Snackbar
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
        return binding.root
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
            }
        }
    }

    private fun observeMedicineResponse(data: List<MedicineModel>?) {
        data?.let {
            if (it.isNotEmpty()) {
                adapter.submitList(it)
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
            }
        )
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@MedicationFragment.adapter
        }
    }
}



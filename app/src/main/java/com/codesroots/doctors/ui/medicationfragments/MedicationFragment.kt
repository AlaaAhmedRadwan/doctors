package com.codesroots.doctors.ui.medicationfragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.response.medications_time.Medicationtime
import com.codesroots.data.models.response.medicine_list.MedicineListData
import com.codesroots.data.models.response.medicine_list.MedicineListModel
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.MedicationsFragmentBinding
import com.codesroots.doctors.ui.medicationfragments.times_adapter.MedicineTimesAdapter
import com.codesroots.doctors.ui.medicationfragments.viewmodel.EventObserver
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineViewModel
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MedicationFragment : BaseFragment(true) {

    private var _binding: MedicationsFragmentBinding? = null
    private lateinit var adapter: MedicineAdapter
    private lateinit var timeAdapter: MedicineTimesAdapter
    private val binding get() = _binding!!
    private val viewModel: MedicineViewModel by viewModels()
    private val fullDataList = mutableListOf<MedicineListModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = MedicationsFragmentBinding.inflate(inflater, container, false)
        setupRecyclerView()

        observeUiState()
        setupTimeRecyclerView()
        binding.addMedicineIc.setOnClickListener {
            showAddMedicineFragment()
        }
        return binding.root
    }

    private fun showAddMedicineFragment() {
        val action =
            MedicationFragmentDirections.actionMedicationFragmentToAddMedicineFragment()
        findNavController().navigate(action)
    }




    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (viewModel.uiState.value.data.isNullOrEmpty()) {
            getAllData()
        } else {

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                MedicineIntent.MedicineList(
                    "",
                    "6534e0d1290137a889a7c78e"
                )
            )
            viewModel.intentChannel.send(MedicineIntent.MedicineTime)
        }
    }


    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            combine(
                viewModel.uiState.map { it.medicineList },  // Collect state.data
                viewModel.uiState.map { it.time }   // Collect state.time
            ) { data, time ->
                Pair(data, time)
            }.collect { (data, time) ->
                // Now you can safely observe both
                if (data != null) {

                    observeMedicineResponse(data)
                }
                if (time != null) {
                    observeMedicineTimesResponse(time)
                }
            }
        }
    }


    private fun observeMedicineResponse(data: MedicineListModel?) {
        data?.let {
            if (it.data.isNotEmpty()) {
                binding.emptyView.visibility = View.GONE
                adapter.submitList(it.data)
                binding.recyclerView.smoothScrollToPosition(0)  // Optionally scroll to the top

            } else {
                binding.emptyView.visibility = View.VISIBLE
            }
        }
    }

    private fun observeMedicineTimesResponse(data: List<Medicationtime>?) {
        data?.let {
            if (it.isNotEmpty()) {
                timeAdapter.setData(it)
            } else {
                Toast.makeText(requireContext(), "failed", Toast.LENGTH_SHORT).show()
            }
        }
    }



    private fun setupRecyclerView() {
        adapter = MedicineAdapter(
            onItemClick = {
                val medicineModel = MedicineListData(
                    alarm = it.alarm,
                    notes = it.notes,
                    name = it.name,
                    duration =it.duration,
                    _id = it._id,
                    photo = it.photo,
                    lastalarmdate = it.lastalarmdate,
                    took = it.took
                )

                val action = MedicationFragmentDirections.actionMedicationFragmentToMedicineDetailsFragment(medicineModel)
                findNavController().navigate(action)
                          },
            onItemRemove = { medicine ->
            },
            onItemEdit = {
            }
        )
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@MedicationFragment.adapter
        }
    }
    private fun setupTimeRecyclerView() {
        timeAdapter = MedicineTimesAdapter(
            onItemClick = {
                (binding.recyclerView.adapter as MedicineAdapter).submitList(emptyList())
                lifecycleScope.launch {
                    viewModel.intentChannel.send(
                        MedicineIntent.MedicineList(
                            it,
                            "6534e0d1290137a889a7c78e"
                        )
                    )
                }
            },
        )
        binding.recyclerViewFilter.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = timeAdapter
        }
    }
}



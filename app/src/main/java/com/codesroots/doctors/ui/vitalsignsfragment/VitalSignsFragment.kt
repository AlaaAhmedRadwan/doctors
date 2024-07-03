package com.codesroots.doctors.ui.vitalsignsfragment

import android.app.DatePickerDialog
import android.app.DatePickerDialog.OnDateSetListener
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.DatePicker
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.response.vitalsign.VitalSign
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.VitalSignsFragmentBinding
import com.codesroots.doctors.ui.reportsfragment.ReportsViewModel
import java.util.Calendar


class VitalSignsFragment : BaseFragment(true) {

    private lateinit var binding: VitalSignsFragmentBinding
    private val startDate = Calendar.getInstance()
    private val endDate = Calendar.getInstance()
    private lateinit var adapter: VitalSignsAdapter
    private val viewModel: ReportsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = VitalSignsFragmentBinding.inflate(inflater, container, false)

        setupRecyclerView()

 binding.textSelectDate.setOnClickListener {
     showStartDatePickerDialog()
 }
        return binding.root
    }


    private fun setupRecyclerView() {
        adapter = VitalSignsAdapter { vitalSign ->
            // Handle item click
            Toast.makeText(context, "Clicked on ${vitalSign.name}", Toast.LENGTH_SHORT).show()
        }
        val vitalSigns = listOf(
            VitalSign("HR", 100, 1, "Mg/hg", listOf("SAT", "SUN", "MON", "TUS", "WED", "THU", "FRI"), listOf(300, 200, 100, 400, 200, 300, 400), Color.parseColor("#EFEFEF")),
            VitalSign("BP", 150, 2, "Mg/hg", listOf("SAT", "SUN", "MON", "TUS", "WED", "THU", "FRI"), listOf(100, 200, 300, 400, 200, 300, 400), Color.parseColor("#FFF0F0")),
            // Add more items
        )

        adapter.submitList(vitalSigns)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@VitalSignsFragment.adapter
        }
    }

    private fun showStartDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                startDate.set(year, month, dayOfMonth)
                showEndDatePickerDialog()
            },
            startDate.get(Calendar.YEAR),
            startDate.get(Calendar.MONTH),
            startDate.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun showEndDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                endDate.set(year, month, dayOfMonth)
                updateDateRangeText()
            },
            endDate.get(Calendar.YEAR),
            endDate.get(Calendar.MONTH),
            endDate.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun updateDateRangeText() {
        val startDateString = "${startDate.get(Calendar.DAY_OF_MONTH)}/${startDate.get(Calendar.MONTH) + 1}/${startDate.get(Calendar.YEAR)}"
        val endDateString = "${endDate.get(Calendar.DAY_OF_MONTH)}/${endDate.get(Calendar.MONTH) + 1}/${endDate.get(Calendar.YEAR)}"
        binding.textSelectedDate.isVisible = true
        binding.textSelectedDate.text = "From ${" " + startDateString} to ${" " + endDateString}"
    }
}

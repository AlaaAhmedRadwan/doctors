package com.codesroots.doctors.ui.appointmentsfragment.filterfragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.response.appointments.CategoryItem
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI
import com.codesroots.doctors.base.BaseBottomSheetFragment
import com.codesroots.doctors.databinding.FilterDoctorFragmentBinding
import com.codesroots.doctors.ui.appointmentsfragment.AppointmentsFragmentDirections
import com.codesroots.doctors.ui.appointmentsfragment.DoctorsAppointmentAdapter
import com.codesroots.doctors.ui.appointmentsfragment.viewmodel.DoctorsIntent
import com.codesroots.doctors.ui.appointmentsfragment.viewmodel.DoctorsViewModel

import com.codesroots.doctors.ui.medicationfragments.MedicineSpinnerAdapter
import com.google.android.flexbox.AlignItems
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.slider.RangeSlider
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FilterDoctorsFragment : BaseBottomSheetFragment(true) {

    private val viewModel: DoctorsViewModel by viewModels({ requireParentFragment() })

    private var _binding: FilterDoctorFragmentBinding? = null
    private val binding get() = _binding!!
    private lateinit var spinnerAreas: Spinner

    private val categoriesAdapter by lazy {
        CategoriesFilterAdapter { categoryItem ->
            // Handle category item click
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FilterDoctorFragmentBinding.inflate(inflater, container, false)

        spinnerAreas = binding.spinnerLocation

        binding.apply {
            buttonApplyFilter.setOnClickListener {
                val categoryId = categoriesAdapter.getSelectedCategoryId() ?: ""
                val cityId =  "" // Get city ID from spinner
                val priceFrom = binding.rangeSlider.values[0].toInt()
                val priceTo = binding.rangeSlider.values[1].toInt()

                val filterRequestData = FilterRequestData(
                    category_id = categoryId,
                    city_id = cityId,
                    price_from = priceFrom,
                    price_to = priceTo
                )

                viewModel.intentChannel.trySend(DoctorsIntent.FilterDoctors(filterRequestData))

                dismiss() // Close the dialog after applying filter
            }
            closeBtn.setOnClickListener { dismiss() }
            clearFilter.setOnClickListener {
                // Reset all filters

                spinnerAreas.setSelection(0) // Reset spinner to default
                binding.rangeSlider.values = listOf(0f, 100000f) // Reset slider values
                binding.textViewMinPrice.text = "0.0"
                binding.textViewMaxPrice.text = "100000.0"
            }
        }

        setupSpinners()
        setupBottomSheetBehavior()

        val flexLayoutManager = FlexboxLayoutManager(context).apply {
            justifyContent = JustifyContent.CENTER
            alignItems = AlignItems.CENTER
            flexDirection = FlexDirection.ROW
            flexWrap = FlexWrap.WRAP
        }
        binding.categoriesRecyclerView.apply {
            adapter = categoriesAdapter
            layoutManager = flexLayoutManager
            isNestedScrollingEnabled = true
        }

        binding.rangeSlider.addOnSliderTouchListener(object : RangeSlider.OnSliderTouchListener {
            override fun onStartTrackingTouch(slider: RangeSlider) {
                // No implementation needed
            }

            override fun onStopTrackingTouch(slider: RangeSlider) {
                val values = binding.rangeSlider.values
                binding.textViewMinPrice.text = values[0].toString()
                binding.textViewMaxPrice.text = values[1].toString()
            }
        })

        return binding.root
    }

    fun setCategories(categories: List<CategoryItem>) {
        categoriesAdapter.submitList(categories)
    }

    private fun setupBottomSheetBehavior() {
        val bottomSheet = dialog?.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet)
        val behavior = bottomSheet?.let { BottomSheetBehavior.from(it) }

        behavior?.apply {
            isDraggable = true
            peekHeight = 800
            addBottomSheetCallback(object : BottomSheetBehavior.BottomSheetCallback() {
                override fun onStateChanged(bottomSheet: View, newState: Int) {
                    // Handle state changes if needed
                }

                override fun onSlide(bottomSheet: View, slideOffset: Float) {
                    // Optionally handle sliding events if needed
                }
            })
        }
    }

    private fun setupSpinners() {
        val cities = listOf(
            Medicine("Cairo"),
            Medicine("Giza"),
        )
        val adapter = MedicineSpinnerAdapter(requireContext(), cities)
        spinnerAreas.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

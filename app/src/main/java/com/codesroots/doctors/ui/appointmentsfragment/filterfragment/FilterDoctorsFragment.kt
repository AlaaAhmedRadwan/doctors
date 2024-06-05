// AddMedicineReminderFragment.kt
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Spinner
import android.widget.Toast
import com.codesroots.data.models.response.appointments.CategoryItem
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.FilterDoctorFragmentBinding
import com.codesroots.doctors.ui.appointmentsfragment.filterfragment.CategoriesFilterAdapter
import com.codesroots.doctors.ui.categoryfragment.CategoryAdapter

import com.codesroots.doctors.ui.medicationfragments.MedicineSpinnerAdapter
import com.google.android.flexbox.AlignItems
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.slider.RangeSlider

class FilterDoctorsFragment : BottomSheetDialogFragment() {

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

        setupCategoryData()
        setupSpinners()
        val flexLayoutManager = FlexboxLayoutManager(context).apply {
            justifyContent = JustifyContent.CENTER
            alignItems = AlignItems.CENTER
            flexDirection = FlexDirection.ROW
            flexWrap = FlexWrap.WRAP
        }
        binding.categoriesRecyclerView.apply {
            adapter = categoriesAdapter
            layoutManager = flexLayoutManager
        }

        binding.rangeSlider.addOnSliderTouchListener(object : RangeSlider.OnSliderTouchListener{
            override fun onStartTrackingTouch(slider: RangeSlider) {
                val values = binding.rangeSlider.values
                Log.d("onStartTrackingTouch From", values[0].toString())

                Log.d("onStartTrackingTouch T0", values[1].toString())
            }

            override fun onStopTrackingTouch(slider: RangeSlider) {
                val values = binding.rangeSlider.values
                binding.textViewMinPrice.text = values[0].toString()
                binding.textViewMaxPrice.text = values[1].toString()
                Log.d("onStopTrackingTouch From", values[0].toString())
                Log.d("onStopTrackingTouch T0", values[1].toString())
            }
        })
//        binding.buttonAddRecord.setOnClickListener {
//            Toast.makeText(requireContext(), "Record added successfully", Toast.LENGTH_SHORT).show()
//        }

        return binding.root
    }


    private fun setupCategoryData() {
        val medicines = listOf(
            CategoryItem(name="General cardiology"),
            CategoryItem(name="Intervention cardiology"),
            CategoryItem(name="Advanced heart failure and heart transplantation"),
            CategoryItem(name="Electrophysiology"),
        )
        categoriesAdapter.submitList(medicines)
    }
    private fun setupSpinners() {
        val medicines = listOf(
            Medicine("Cairo"),
            Medicine("Giza"),
        )



        val adapter = MedicineSpinnerAdapter(requireContext(), medicines)
        spinnerAreas.adapter = adapter

    }



}

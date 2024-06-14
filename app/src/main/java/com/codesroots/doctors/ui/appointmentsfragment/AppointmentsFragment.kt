package com.codesroots.doctors.ui.appointmentsfragment

import FilterDoctorsFragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Spinner
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.response.appointments.Category
import com.codesroots.data.models.response.appointments.CategoryItem
import com.codesroots.data.models.response.appointments.Data
import com.codesroots.data.models.response.appointments.DoctorsData
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.AppointmentsFragmentBinding
import com.codesroots.doctors.databinding.ContactUsFragmentBinding
import com.codesroots.doctors.ui.categoryfragment.CategoryAdapter
import com.codesroots.doctors.ui.categoryfragment.DoctorsAppointmentAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.google.gson.Gson
import com.zhpan.indicator.enums.IndicatorSlideMode
import com.zhpan.indicator.enums.IndicatorStyle

class AppointmentsFragment : BaseFragment(true) {
    private var _binding: AppointmentsFragmentBinding? = null

    private val categoryAdapter by lazy {
        CategoryAdapter { categoryItem ->
        }
    }

    private val doctorsAdapter by lazy {
        DoctorsAppointmentAdapter { categoryItem ->
            val doctorDetailsRequest = DoctorDetailsRequest("659dd73da053d5c2d12db6ce")
            val doctorDetailsRequestJson = Gson().toJson(doctorDetailsRequest)
            val action =
                AppointmentsFragmentDirections.actionDoctorListFragmentToDoctorDetailsFragment(doctorDetailsRequestJson)
            findNavController().navigate(action)
        }
    }

    private val binding get() = _binding!!

    private val images = listOf(
        R.drawable.slider_tes,
        R.drawable.slider_tes,
        R.drawable.slider_tes
    )

    val categories = listOf(
        CategoryItem(1, "General cardiology"),
        CategoryItem(2, "Category 2"),
        // Add more categories
    )

    val doctors = listOf(
        Doctorz(
            "Advanced Heart Failure and structural heart disease ", last_name = "Hossam",
        ),
        Doctorz("Advanced Heart Failure and structural heart disease ", last_name = "Alaa"),
        // Add more categories
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = AppointmentsFragmentBinding.inflate(inflater, container, false)

        val imageSliderAdapter = ImageSliderAdapter(images)
        binding.imageViewPager.adapter = imageSliderAdapter



        binding.indicator.apply {
            setSliderColor(R.color.unselected_background, R.color.selected_background)
            setSliderWidth(resources.getDimension(R.dimen.dp_10))
            setSliderHeight(resources.getDimension(R.dimen.dp_5))
            setSlideMode(IndicatorSlideMode.WORM)
            setIndicatorStyle(IndicatorStyle.CIRCLE)
            setPageSize(binding.imageViewPager.adapter!!.itemCount)
            notifyDataChanged()
        }
        binding.imageViewPager.registerOnPageChangeCallback(object :
            ViewPager2.OnPageChangeCallback() {
            override fun onPageScrolled(
                position: Int,
                positionOffset: Float,
                positionOffsetPixels: Int
            ) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels)
                binding.indicator.onPageScrolled(position, positionOffset, positionOffsetPixels)
            }

            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                binding.indicator.onPageSelected(position)
            }
        })

        categoryAdapter.submitList(categories)
        doctorsAdapter.submitList(doctors)

        binding.filterIcon.setOnClickListener {
            openFilterDoctorsFragment()
        }
        binding.categoryRecyclerView.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }

        binding.doctorsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
            adapter = doctorsAdapter
        }
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }


    fun openFilterDoctorsFragment() {
        val openFilterDoctorsFragment = FilterDoctorsFragment()
        openFilterDoctorsFragment.show(childFragmentManager, "openFilterDoctorsFragment")
    }


    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

}
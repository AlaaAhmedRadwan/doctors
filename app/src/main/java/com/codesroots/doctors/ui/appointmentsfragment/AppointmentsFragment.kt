package com.codesroots.doctors.ui.appointmentsfragment


import android.annotation.SuppressLint
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.codesroots.core.error.ErrorEntity
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.response.appointments.CategoryItem
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.AppointmentsFragmentBinding
import com.codesroots.doctors.ui.appointmentsfragment.filterfragment.FilterDoctorsFragment
import com.codesroots.doctors.ui.appointmentsfragment.viewmodel.DoctorsIntent
import com.codesroots.doctors.ui.appointmentsfragment.viewmodel.DoctorsViewModel
import com.google.gson.Gson
import com.zhpan.indicator.enums.IndicatorSlideMode
import com.zhpan.indicator.enums.IndicatorStyle
import kotlinx.coroutines.launch

class AppointmentsFragment : BaseFragment(true) {

    private var _binding: AppointmentsFragmentBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DoctorsViewModel by viewModels()
    private val fullDataList = mutableListOf<FilterDataUI>()
    private var currentCategoryId: String? = null


    private val categoryAdapter by lazy {
        CategoryAdapter { categoryId ->
            currentCategoryId = categoryId
            filterData(binding.searchEditText.text.toString())
        }
    }

    private val doctorsAdapter: DoctorsAppointmentAdapter by lazy {
        DoctorsAppointmentAdapter { doctorItem ->
            val doctorDetailsRequest = DoctorDetailsRequest("659dd73da053d5c2d12db6ce")
            val doctorDetailsRequestJson = Gson().toJson(doctorDetailsRequest)
            val action = AppointmentsFragmentDirections
                .actionDoctorListFragmentToDoctorDetailsFragment(doctorDetailsRequestJson)
            findNavController().navigate(action)
        }
    }

    private val images = listOf(
        R.drawable.slider_tes,
        R.drawable.slider_tes,
        R.drawable.slider_tes
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AppointmentsFragmentBinding.inflate(inflater, container, false)
        setupUI()
        getAllData()
        observeUiState()
        binding.backIcon.setOnClickListener {
            findNavController().navigateUp()
        }
        return binding.root
    }

    @SuppressLint("ResourceAsColor")
    private fun setupUI() {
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
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // No implementation needed
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterData(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {
                // No implementation needed
            }
        })
        binding.imageViewPager.registerOnPageChangeCallback(object :
            ViewPager2.OnPageChangeCallback() {
            override fun onPageScrolled(
                position: Int,
                positionOffset: Float,
                positionOffsetPixels: Int
            ) {
                binding.indicator.onPageScrolled(position, positionOffset, positionOffsetPixels)
            }

            override fun onPageSelected(position: Int) {
                binding.indicator.onPageSelected(position)
            }
        })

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
    }

    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(DoctorsIntent.Doctors("659c11de870fb96c7a2c0057"))
            viewModel.intentChannel.send(DoctorsIntent.DoctorsCategories(prefUtil.lang))
        }
    }
    private fun filterData(query: String) {
        val filteredList = fullDataList.filter { data ->
            val matchesCategory = currentCategoryId == null || data.category?.any { it._id == currentCategoryId } == true
            val matchesQuery = data.first_name?.contains(query, ignoreCase = true) == true
            matchesCategory && matchesQuery
        }
        doctorsAdapter.submitList(filteredList)
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.uiState.collect { state ->
                // Handling full screen loading
                if (state.isLoadingFullScreen) {
                    onFullScreenLoading(state.isLoadingFullScreen)
                } else {
                    onFullScreenLoading(false) // Hide full screen loading when not needed
                }

                // Handling error message
                if (state.message != null) {
                    onMessageError(state.message)
                } else {
                    onMessageError(null) // Clear error message if none
                }

                // Handle data (either original or filtered)
                val displayData = state.filteredData ?: state.data
                if (displayData != null) {

                    fullDataList.clear()
                    fullDataList.addAll(displayData)
                    observeResponse(displayData)
                }else{


                }

                // Handling categories
                if (state.categories != null) {
                    observeCategoriesResponse(state.categories)
                }
            }
        }
    }

    private fun handleErrorState(errorEntity: ErrorEntity) {
        handleError(errorEntity)?.let {
            lifecycleScope.launch {
                viewModel.intentChannel.send(DoctorsIntent.UserMessageShown)
            }
        }
    }

    private fun observeResponse(data: List<FilterDataUI>?) {
        data?.let {
            if (it.isNotEmpty()) {
                doctorsAdapter.submitList(it)
                onFullScreenLoading(false)
            }
        }
    }

    private fun observeCategoriesResponse(data: List<CategoryItemUI?>?) {
        data?.let {
            if (it.isNotEmpty()) {
                categoryAdapter.submitList(it)
                onFullScreenLoading(false)
            }
        }
    }

    private fun openFilterDoctorsFragment() {
        val filterDoctorsFragment = FilterDoctorsFragment().apply {
            setCategories(categoryAdapter.currentList.map { CategoryItem(name = it.name , id= it.id) }) // Convert to CategoryItem
        }
        filterDoctorsFragment.show(childFragmentManager, "openFilterDoctorsFragment")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

package com.codesroots.doctors.ui.appointmentsfragment.viewmodel

import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI


data class DoctorsUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: DoctorsMessageState? = null,
    val data:  List<FilterDataUI>? = null,
    val filteredData: List<FilterDataUI>? = null, // Add this line
    val categories: List<CategoryItemUI?>? = null,
)
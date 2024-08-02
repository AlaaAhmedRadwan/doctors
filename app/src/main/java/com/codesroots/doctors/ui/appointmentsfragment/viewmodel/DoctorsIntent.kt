package com.codesroots.doctors.ui.appointmentsfragment.viewmodel

import com.codesroots.data.models.request.categories.filter.FilterRequestData


sealed interface DoctorsIntent {
    data object UserMessageShown : DoctorsIntent
    data class Doctors(val id: String) : DoctorsIntent
    data class DoctorsCategories(val lang: String) : DoctorsIntent
    data class FilterDoctors(val filterRequestData: FilterRequestData) : DoctorsIntent // Add this line


}
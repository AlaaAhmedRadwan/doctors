package com.codesroots.doctors.ui.doctordetailsfragment

import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest


sealed interface DoctorDetailsIntent {
    object UserMessageShown : DoctorDetailsIntent
    data class DoctorDetails(val id: DoctorDetailsRequest) : DoctorDetailsIntent
}
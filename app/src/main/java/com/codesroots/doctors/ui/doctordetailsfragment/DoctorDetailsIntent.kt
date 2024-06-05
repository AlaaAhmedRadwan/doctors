package com.codesroots.doctors.ui.doctordetailsfragment


sealed interface DoctorDetailsIntent {
    object UserMessageShown : DoctorDetailsIntent
    data class DoctorDetails(val id: String) : DoctorDetailsIntent
}
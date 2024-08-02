package com.codesroots.doctors.ui.home.viewmodel


sealed interface HomeIntent {
    data object UserMessageShown : HomeIntent
    data class HomeReports(val patientID: String) : HomeIntent
    data class UserInfo(val patientID: String) : HomeIntent
}
package com.codesroots.doctors.ui.home.viewmodel

import com.codesroots.doctors.ui.labsfragment.viewmodel.LabsIntent
import java.io.File


sealed interface HomeIntent {
    data object UserMessageShown : HomeIntent
    data class HomeReports(val patientID: String) : HomeIntent
    data class UserInfo(val patientID: String) : HomeIntent
    data class ChangeProfileImage(val patientId: String, val photoFile:File) :
        HomeIntent

}
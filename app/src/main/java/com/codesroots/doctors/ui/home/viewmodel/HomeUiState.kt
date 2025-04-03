package com.codesroots.doctors.ui.home.viewmodel

import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.response.homereport.change_profile_image.ChangeProfileImageResponse
import com.codesroots.data.models.response.reports.VitalSignsData


data class HomeUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: HomeMessageState? = null,
    val data: HomeReportResponse? = null,
    val changeUserImage: ChangeProfileImageResponse? = null,
    val userInfoData: List<UserInfoModel>? = null,

    )
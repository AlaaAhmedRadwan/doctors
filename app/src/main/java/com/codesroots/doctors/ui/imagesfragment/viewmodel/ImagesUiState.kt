package com.codesroots.doctors.ui.imagesfragment.viewmodel

import com.codesroots.data.models.ui.images.Xray


data class ImagesUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: ImagesMessageState? = null,
    val data: List<Xray>? = null,
    val uploadData: com.codesroots.data.models.response.images.upload.Xray? = null
)
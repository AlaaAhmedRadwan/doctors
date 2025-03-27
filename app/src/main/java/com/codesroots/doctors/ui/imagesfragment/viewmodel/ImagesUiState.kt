package com.codesroots.doctors.ui.imagesfragment.viewmodel

import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponseX
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.images.xray.Data
import com.codesroots.data.models.ui.images.Xray


data class ImagesUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val deleteResponse: DeleteXrayResponse ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: ImagesMessageState? = null,
    val data: List<Data>? = null,
    val xrayCats: List<Raycat?>? = null,
    val uploadData: ImagesCategoryResponseX? = null,
    val selectedCategoryId: String = "all" // Default to show all

)
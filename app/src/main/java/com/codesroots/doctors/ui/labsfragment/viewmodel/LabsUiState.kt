package com.codesroots.doctors.ui.labsfragment.viewmodel

import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.labs.getlabs.Data
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.response.labs.upload.UploadFilesResponse


data class LabsUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val deleteResponse: DeleteXrayResponse ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: LabsMessageState? = null,
    val data: List<Data>? = null,
    val labCats: List<Labcat?>? = null,
    val uploadData: UploadFilesResponse? = null,
    val selectedCategoryId: String = "all" // Default to show all

)
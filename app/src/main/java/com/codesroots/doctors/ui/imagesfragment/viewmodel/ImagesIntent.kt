package com.codesroots.doctors.ui.imagesfragment.viewmodel

import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import java.io.File


sealed interface ImagesIntent {
    data object UserMessageShown : ImagesIntent
    data class Images(val id: String, val categoryId: String? = null) : ImagesIntent
    data class DeleteXrayData(val id: DeleteXrayRequest) : ImagesIntent
    data object XrayCats : ImagesIntent
    data class UploadImages(val patientId: String, val xRaycatID: String,val patient: String, val name: String, val photoFile: List<File>) : ImagesIntent

}
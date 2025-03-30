package com.codesroots.doctors.ui.labsfragment.viewmodel

import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import java.io.File


sealed interface LabsIntent {
    data object UserMessageShown : LabsIntent
    data class GetLabs(val id: String, val categoryId: String? = null) : LabsIntent
    data class DeleteLabsData(val id: DeleteXrayRequest) : LabsIntent
    data object LabsCats : LabsIntent
    data class UploadLabs(val patientId: String, val labCat: String,val patient: String, val name: String, val photoFile: List<File>) : LabsIntent

}
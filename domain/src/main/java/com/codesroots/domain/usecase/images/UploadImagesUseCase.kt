package com.codesroots.domain.usecase.images

import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.repo.images.ImagesDataSource
import com.codesroots.data.repo.images.ImagesRepository
import java.io.File

class UploadImagesUseCase(private val repository: ImagesDataSource) {
    suspend operator fun invoke(patientId: String,xRaycatID: String, patient: String, name: String, photoFiles: List<File>) =
        repository.uploadImage(patientId = patientId, name =  name, patient = patient, xRaycatID = xRaycatID, photoFiles =  photoFiles)
}

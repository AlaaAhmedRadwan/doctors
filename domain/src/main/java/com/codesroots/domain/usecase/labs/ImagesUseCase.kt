package com.codesroots.domain.usecase.labs

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.repo.images.ImagesDataSource
import com.codesroots.data.repo.labs.LabsDataSource
import com.codesroots.data.repo.labs.LabsRepository
import java.io.File

class LabsUseCase(private val repository: LabsRepository) {
    suspend operator fun invoke(requestBody: String) = repository.getLabs(requestBody)
}

class DeleteLabsUseCase(private val repository: LabsRepository) {
    suspend operator fun invoke(requestBody: DeleteXrayRequest) = repository.deleteLabs(requestBody)
}

class LabsCategoriesUseCase(private val repository: LabsRepository) {
    suspend operator fun invoke(requestBody: GraphqlQueryRequest) = repository.getLabsCategories(requestBody)
}
class UploadLabsUseCase(private val repository: LabsDataSource) {
    suspend operator fun invoke(patientId: String,xRaycatID: String, patient: String, name: String, photoFiles: List<File>) =
        repository.uploadFiles(patientId = patientId, name =  name, patient = patient, labcat = xRaycatID, photoFiles =  photoFiles)


}

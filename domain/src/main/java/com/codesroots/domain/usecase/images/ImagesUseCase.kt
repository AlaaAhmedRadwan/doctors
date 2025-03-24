package com.codesroots.domain.usecase.images

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.repo.images.ImagesRepository

class ImagesUseCase(private val repository: ImagesRepository) {
    suspend operator fun invoke(requestBody: String) = repository.getImages(requestBody)
}

class DeleteXrayUseCase(private val repository: ImagesRepository) {
    suspend operator fun invoke(requestBody: DeleteXrayRequest) = repository.deleteXray(requestBody)
}

class XrayCategoriesUseCase(private val repository: ImagesRepository) {
    suspend operator fun invoke(requestBody: GraphqlQueryRequest) = repository.getXrayCategories(requestBody)
}
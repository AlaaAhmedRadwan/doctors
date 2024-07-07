package com.codesroots.domain.usecase.images

import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.repo.images.ImagesRepository

class ImagesUseCase(private val repository: ImagesRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<GetImagesRequest>) = repository.getImages(requestBody)
}
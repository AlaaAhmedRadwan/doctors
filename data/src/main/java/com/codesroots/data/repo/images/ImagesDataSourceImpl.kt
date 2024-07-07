package com.codesroots.data.repo.images


import com.codesroots.data.models.request.images.GetImagesRequest
import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.images.ImagesMapper


import com.codesroots.data.models.ui.images.Xray
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class ImagesDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), ImagesDataSource {
    override suspend fun getImages(requestBody: GraphqlRequest<GetImagesRequest>): DataState<List<Xray>> =
        getResultRemote(ImagesMapper()) { apiService.getImages(body = requestBody) }

}
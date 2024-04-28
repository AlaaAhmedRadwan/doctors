package com.codesroots.data.repo


import android.content.Context
import com.apollographql.apollo3.ApolloClient
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.mapper.LoginMapper
import com.codesroots.data.models.LoginResponse
import com.codesroots.data.models.User
import com.codesroots.data.models.auth.LoginRequest
import com.codesroots.data.remote.ApiService
import com.codesroots.data.repositories.auth.IAuthDataSource
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AuthDataSourceImpl @Inject constructor(
    private val apolloClient: ApolloClient,
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), IAuthDataSource {

    override suspend fun login(requestBody: LoginRequest): DataState<LoginResponse> =
        getResultRemote(LoginMapper()) { apiService.login(body = requestBody) }

}
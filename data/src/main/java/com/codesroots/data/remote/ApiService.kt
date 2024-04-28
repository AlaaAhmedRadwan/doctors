package com.codesroots.data.remote


import com.codesroots.data.models.LoginResponse
import com.codesroots.data.models.auth.LoginRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Url

interface ApiService {
    @POST("orders/reOrder")
    suspend fun login(
        @Body body: LoginRequest
    ): Response<LoginResponse>

}
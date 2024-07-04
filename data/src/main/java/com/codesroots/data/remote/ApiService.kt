package com.codesroots.data.remote


import GetVitalRequest
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineRequest

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.imakeapp.core.models.ResponseGraph
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Url

interface ApiService {
    @POST("users/login")
    suspend fun login(
        @Body body: LoginRequest
    ): Response<LoginResponse>
    @POST("doctors/doctorDetails")
    suspend fun getDoctorDetails(@Body body:DoctorDetailsRequest
    ): Response<DoctorDetailsData>

    @POST("users/createUser")
    suspend fun signUp(
        @Body body: SignupRequest
    ): Response<SignupResponse>
    @POST("users/forgotPassword")
    suspend fun forgotPassword(
        @Body body: ForgotPasswordRequest
    ): Response<ForgotPasswordResponse>

    @POST
    suspend fun getVitals(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<GetVitalRequest>
    ): Response<VitalSignsData>

    @POST
    suspend fun getMedicine(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlQueryRequest
    ): Response<MedicationsModel>

    @POST
    suspend fun deleteMedicineReminder(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<DeleteMedicineReminder>
    ): Response<ResponseGraph<MedicationsModel>>

}
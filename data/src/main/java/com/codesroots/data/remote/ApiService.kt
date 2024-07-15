package com.codesroots.data.remote


import com.codesroots.data.models.request.images.GetImagesRequest
import GetVitalRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.google.GoogleLoginRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.resetpassword.ResetPasswordRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.response.addpatient.AddPatientResponse
import com.codesroots.data.models.response.auth.google_login.GoogleLoginResponse
import com.codesroots.data.models.response.auth.resetpassword.ResetPasswordResponse

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.data.models.response.images.ImagesModel
import com.codesroots.data.models.response.images.upload.UploadImageResponse
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.imakeapp.core.models.ResponseGraph
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Url

interface ApiService {
    @POST("users/login")
    suspend fun login(
        @Body body: LoginRequest
    ): Response<LoginResponse>

    @POST("users/googlelogin")
    suspend fun googleLogin(
        @Body body: GoogleLoginRequest
    ): Response<GoogleLoginResponse>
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
    @POST("users/resetPassword")
    suspend fun resetPassword(
        @Body body: ResetPasswordRequest
    ): Response<ResetPasswordResponse>
    @POST
    suspend fun addPatient(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddPatientRequest>
    ): Response<AddPatientResponse>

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


    @POST
    suspend fun getImages(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<GetImagesRequest>
    ): Response<ImagesModel>


    @Multipart
    @POST
    suspend fun uploadImage(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Part("query") query: RequestBody,
        @Part("variables") variables: RequestBody,
        @Part photo: List<MultipartBody.Part>
    ): Response<UploadImageResponse>

}

package com.codesroots.data.remote


import com.codesroots.data.models.request.images.GetImagesRequest
import GetVitalRequest
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.addpatient.GetPatientDataRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.google.GoogleLoginRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.resetpassword.ResetPasswordRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.chart.ChartRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.request.medicine.CheckMedicine
import com.codesroots.data.models.request.medicine.DelayMedicineRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineDetailsRequest
import com.codesroots.data.models.request.medicine.GetMedicineListRequest
import com.codesroots.data.models.request.medicine.takemedicine.TakeMedicineRequest
import com.codesroots.data.models.request.vital.addbeats.AddBeatsRecordRequest
import com.codesroots.data.models.request.vital.addbloodsugar.AddRBSRecordRequest
import com.codesroots.data.models.request.vital.addfluids.AddFluidsRecordRequest
import com.codesroots.data.models.request.vital.addoxygen.AddOxygenRecordRequest
import com.codesroots.data.models.request.vital.addpressurerecord.AddPressureRecordRequest
import com.codesroots.data.models.request.vital.weight.AddWeightRecordRequest
import com.codesroots.data.models.response.addpatient.AddPatientResponse
import com.codesroots.data.models.response.addpatient.getpatient.GetPatientResponse
import com.codesroots.data.models.response.appointments.DoctorsData
import com.codesroots.data.models.response.appointments.filter.FilterResponse
import com.codesroots.data.models.response.auth.google_login.GoogleLoginResponse
import com.codesroots.data.models.response.auth.resetpassword.ResetPasswordResponse

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.categories.DoctorsCategoriesResponse
import com.codesroots.data.models.response.chartdata.ChartDataResponse
import com.codesroots.data.models.response.delay_reminder.DelayReminderResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoResponse
import com.codesroots.data.models.response.homereport.change_profile_image.ChangeProfileImageResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponseX
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.images.upload.UploadImageResponse
import com.codesroots.data.models.response.images.xray.XrayModel
import com.codesroots.data.models.response.labs.LabsCategoriesResponse
import com.codesroots.data.models.response.labs.getlabs.LabsResponse
import com.codesroots.data.models.response.labs.upload.UploadFilesResponse
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medications.check_medicine.CheckMedicineResponse
import com.codesroots.data.models.response.medications_time.MedicationsTimeModel
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel
import com.codesroots.data.models.response.medicine_list.MedicineListModel
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse
import com.codesroots.data.models.response.vitalsign.addbeats.AddBeatsResponse
import com.codesroots.data.models.response.vitalsign.addpressure.AddPressureResponse
import com.codesroots.data.models.response.vitalsign.addweight.AddWeightResponse
import com.codesroots.data.models.response.vitalsign.alltabels.VitalTablesResponse
import com.codesroots.data.models.response.vitalsign.fluids.FluidsResponse
import com.codesroots.data.models.response.vitalsign.rbs.BloodSugarResponse
import com.codesroots.data.models.ui.vitalsigns.addoxygen.AddOxygenUi
import com.codesroots.imakeapp.core.models.ResponseGraph
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query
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

    @GET("vitals/getvitalsLastRecodrs")
    suspend fun homeReports(
        @Header("PatientId") patientId: String
    ): Response<HomeReportResponse>


    @POST
    suspend fun getHomeUserInfo(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<GetUserInfoRequest>
    ): Response<UserInfoResponse>

    @Multipart
    @POST("users/changePatientIamge")
    suspend fun changePatientImage(
        @Header("patientId") patientId: String,
        @Part photo:MultipartBody.Part// Accepts both PDFs and images
    ): Response<ChangeProfileImageResponse>

    @POST
    suspend fun addPatient(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddPatientRequest>
    ): Response<AddPatientResponse>

    @POST
    suspend fun getDiagnosis(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlQueryRequest
    ): Response<com.codesroots.data.models.response.diagnosis.DiagnosisResponse>


    @GET("vitals/getvitalstables")
    suspend fun getVitalTables(
        @Header("PatientId") patientId: String
    ): Response<VitalTablesResponse>

    @POST("vitals/getChartData")
    suspend fun getChartsData(
        @Header("PatientId") patientId: String,
        @Body body: ChartRequest
    ): Response<ChartDataResponse>

    @POST
    suspend fun getVitals(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<GetVitalRequest>
    ): Response<VitalSignsData>
    @GET
    suspend fun getReports(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<GetVitalRequest>
    ): Response<VitalSignsData>

    @POST
    suspend fun addPressureRecord(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddPressureRecordRequest>
    ): Response<AddPressureResponse>

    @POST
    suspend fun addBeatsRecord(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddBeatsRecordRequest>
    ): Response<AddBeatsResponse>

    @POST
    suspend fun addWeightRecord(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddWeightRecordRequest>
    ): Response<AddWeightResponse>

    @POST
    suspend fun addFluidsRecord(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddFluidsRecordRequest>
    ): Response<FluidsResponse>

    @POST
    suspend fun addRBSRecord(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddRBSRecordRequest>
    ): Response<BloodSugarResponse>

    @POST
    suspend fun addOxygenRecord(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<AddOxygenRecordRequest>
    ): Response<AddOxygenUi>


    @POST
    suspend fun getMedicine(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlQueryRequest
    ): Response<MedicationsModel>


    @POST("https://imake-app.com:4001/api/medicine/getMedicineList")
    suspend fun getMedicineList(
        @Body body: GetMedicineListRequest,
        @Header("PatientId") patientId: String
    ): Response<MedicineListModel>



    @POST("https://imake-app.com:4001/api/medicine/getMedicineDetailsList")
    suspend fun getMedicineDetails(
        @Body body: GetMedicineDetailsRequest,
        @Header("PatientId") patientId: String
    ): Response<MedicineDetailsModel>




    @POST("https://imake-app.com:4001/api/medicine/delayMedicine")
    suspend fun delayMedicineReminder(
        @Body body: DelayMedicineRequest,
    ): Response<DelayReminderResponse>


@POST("https://imake-app.com:4001/api/medicine/takeMedicine")
    suspend fun takeMedicine(
    @Header("PatientId") patientId: String,
    @Body body: TakeMedicineRequest,
    ): Response<TakeMedicineResponse>




  @POST
    suspend fun getMedicineTimes(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlQueryRequest
    ): Response<MedicationsTimeModel>

     @POST
    suspend fun checkMedicine(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<CheckMedicine>
    ): Response<CheckMedicineResponse>




    @POST
    suspend fun deleteMedicineReminder(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<DeleteMedicineReminder>
    ): Response<ResponseGraph<MedicationsModel>>

    @Multipart
    @POST("medicine/addMedicine")
    suspend fun addMedicine(
        @Header("PatientId") patientId: String,
        @Part("name") name: RequestBody?,
        @Part("id") id: RequestBody?,
        @Part("amount") amount: RequestBody?,
        @Part("duration") duration: RequestBody?,
        @Part("alarm") alarm: RequestBody?,
        @Part("repeat") repeat: RequestBody?,
        @Part("weeklyrepeat") weeklyrepeat: RequestBody?,
        @Part("dailyrepeat") dailyrepeat: RequestBody?,
        @Part("notes") notes: RequestBody?,
        @Part photo: MultipartBody.Part?,
        @Part("medicationTimes") medicationTimes: RequestBody?,
        @Part("form") form: RequestBody?,
        @Part("dosesTimes") dosesTimes: RequestBody?,
    ): Response<AddMedicineResponse>

    @POST
    suspend fun getImages(
        @Url url: String = "https://imake-app.com:4001/api/xrays/getXrays",
        @Header("PatientId") patientId: String
    ): Response<XrayModel>

    @POST
    suspend fun getLabs(
        @Url url: String = "https://imake-app.com:4001/api/labs/getLabs",
        @Header("PatientId") patientId: String
    ): Response<LabsResponse>



    @POST("doctors/doctorDetails")
    suspend fun getDoctorDetails(
        @Body body: DoctorDetailsRequest
    ): Response<DoctorDetailsData>

    @POST
    suspend fun getDoctors(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<GetDoctorsRequest>
    ): Response<DoctorsData>

    @POST
    suspend fun getPatientData(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlRequest<GetPatientDataRequest>
    ): Response<GetPatientResponse>

    @POST("doctors/doctorFilter")
    suspend fun doctorFilter(
        @Body body: FilterRequestData
    ): Response<FilterResponse>

    @POST
    suspend fun getDoctorsCategories(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlQueryRequest
    ): Response<DoctorsCategoriesResponse>


    @POST
    suspend fun getXrayCategories(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlQueryRequest
    ): Response<ImagesCategoryResponse>



    @Multipart
    @POST("xrays/AddXrays")
    suspend fun uploadXrays(
        @Header("PatientId") patientId: String,
        @Part("data") data: RequestBody,
        @Part photos: List<MultipartBody.Part> // Multiple images
    ): Response<ImagesCategoryResponseX>

    @POST("xrays/DeleteXrays")
    suspend fun deleteXray(@Body request: DeleteXrayRequest): Response<DeleteXrayResponse>


    @POST("labs/DeleteLabs")
    suspend fun deleteLabs(@Body request: DeleteXrayRequest): Response<DeleteXrayResponse>




    @POST
    suspend fun getLabsCategories(
        @Url url: String = "https://imake-app.com:4001/graphql",
        @Body body: GraphqlQueryRequest
    ): Response<LabsCategoriesResponse>


    @Multipart
    @POST("labs/AddLabs")
    suspend fun uploadLabs(
        @Header("patientId") patientId: String,
        @Part("data") data: RequestBody,
        @Part files: List<MultipartBody.Part> // Accepts both PDFs and images
    ): Response<UploadFilesResponse>



}



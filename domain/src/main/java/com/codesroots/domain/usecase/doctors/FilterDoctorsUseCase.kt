package com.codesroots.domain.usecase.doctors

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.repo.auth.IAuthRepository
import com.codesroots.data.repo.doctordetails.IDoctorDetailsRepository
import com.codesroots.data.repo.doctors.DoctorsRepository
import okhttp3.RequestBody


class FilterDoctorsUseCase(private val repository: DoctorsRepository) {
    suspend operator fun invoke(requestBody: FilterRequestData) = repository.doctorFilter(requestBody)
}
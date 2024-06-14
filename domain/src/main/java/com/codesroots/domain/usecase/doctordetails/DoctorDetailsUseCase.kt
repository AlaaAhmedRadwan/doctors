package com.codesroots.domain.usecase.doctordetails

import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.repo.auth.IAuthRepository
import com.codesroots.data.repo.doctordetails.IDoctorDetailsRepository


class DoctorDetailsUseCase(private val repository: IDoctorDetailsRepository) {
    suspend operator fun invoke(id: DoctorDetailsRequest) = repository.doctorDetails(id)
}
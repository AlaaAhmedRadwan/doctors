package com.codesroots.domain.usecase.category

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.categories.GetCategoriesRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.repo.doctordetails.IDoctorDetailsRepository
import com.codesroots.data.repo.doctors.DoctorsRepository



class DoctorCategoriesUseCase(private val repository: DoctorsRepository) {
    suspend operator fun invoke(requestBody: GraphqlQueryRequest) = repository.getDoctorsCategories(requestBody)
}
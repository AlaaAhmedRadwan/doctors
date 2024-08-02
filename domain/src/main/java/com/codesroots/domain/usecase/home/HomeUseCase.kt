package com.codesroots.domain.usecase.home


import com.codesroots.data.repo.home.HomeReportsRepository


class HomeUseCase(private val repository: HomeReportsRepository) {
    suspend operator fun invoke(patientID: String) = repository.getHomeReports(patientID)

}
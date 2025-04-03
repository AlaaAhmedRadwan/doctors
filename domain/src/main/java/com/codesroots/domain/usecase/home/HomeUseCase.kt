package com.codesroots.domain.usecase.home


import com.codesroots.data.repo.home.HomeDataSource
import com.codesroots.data.repo.home.HomeDataSourceImpl
import com.codesroots.data.repo.home.HomeReportsRepository
import com.codesroots.data.repo.home.HomeRepositoryImpl
import com.codesroots.data.repo.labs.LabsDataSource
import java.io.File


class HomeUseCase(private val repository: HomeReportsRepository) {
    suspend operator fun invoke(patientID: String) = repository.getHomeReports(patientID)

}
class ChangeProfileUseCase(private val repository: HomeDataSourceImpl) {
    suspend operator fun invoke(patientId: String, photoFiles: File) =
        repository.uploadProfileImage(patientId = patientId, photo =  photoFiles)
}
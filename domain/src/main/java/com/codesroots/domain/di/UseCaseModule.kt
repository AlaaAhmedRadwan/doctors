package com.codesroots.domain.di

import com.codesroots.data.repo.auth.AuthDataSourceImpl
import com.codesroots.data.repo.auth.AuthRepositoryImpl
import com.codesroots.data.repo.doctordetails.DoctorDetailsRepositoryImpl
import com.codesroots.data.repo.images.ImagesDataSource
import com.codesroots.data.repo.images.ImagesDataSourceImpl
import com.codesroots.data.repo.images.ImagesRepositoryImpl
import com.codesroots.data.repo.medicine.MedicineRepositoryImpl
import com.codesroots.data.repo.vital.VitalRepositoryImpl
import com.codesroots.domain.usecase.addpatient.AddPatientUseCase
import com.codesroots.domain.usecase.auth.ForgotPasswordUseCase
import com.codesroots.domain.usecase.auth.GoogleLoginUseCase
import com.codesroots.domain.usecase.auth.LoginUseCase
import com.codesroots.domain.usecase.auth.ResetPasswordUseCase
import com.codesroots.domain.usecase.auth.SignupUseCase
import com.codesroots.domain.usecase.doctordetails.DoctorDetailsUseCase
import com.codesroots.domain.usecase.images.ImagesUseCase
import com.codesroots.domain.usecase.images.UploadImagesUseCase
import com.codesroots.domain.usecase.medicine.DeleteMedicineReminderUseCase
import com.codesroots.domain.usecase.medicine.MedicineUseCase
import com.codesroots.domain.usecase.vital.VitalUseCase

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Singleton
    @Provides
    fun provideLoginUseCase(repository: AuthRepositoryImpl) =
        LoginUseCase(repository)
    @Singleton
    @Provides
    fun provideGoogleLoginUseCase(repository: AuthRepositoryImpl) =
        GoogleLoginUseCase(repository)

    @Singleton
    @Provides
    fun provideSignUpUseCase(repository: AuthRepositoryImpl) =
        SignupUseCase(repository)
 @Singleton
    @Provides
    fun provideVitalUseCase(repository: VitalRepositoryImpl) =
        VitalUseCase(repository)
 @Singleton
    @Provides
    fun provideDoctorDetailsUseCase(repository: DoctorDetailsRepositoryImpl) =
     DoctorDetailsUseCase(repository)
 @Singleton
    @Provides
    fun provideForgotPasswordUseCase(repository: AuthRepositoryImpl) =
     ForgotPasswordUseCase(repository)
 @Singleton
    @Provides
    fun provideResetPasswordUseCase(repository: AuthRepositoryImpl) =
     ResetPasswordUseCase(repository)
 @Singleton
    @Provides
    fun provideAddPatientUseCase(repository: AuthRepositoryImpl) =
     AddPatientUseCase(repository)

 @Singleton
    @Provides
    fun provideMedicineUseCase(repository: MedicineRepositoryImpl) =
     MedicineUseCase(repository)

 @Singleton
    @Provides
    fun provideDeleteMedicineUseCase(repository: MedicineRepositoryImpl) =
     DeleteMedicineReminderUseCase(repository)

 @Singleton
    @Provides
    fun provideImagesUseCase(repository: ImagesRepositoryImpl) =
     ImagesUseCase(repository)

 @Singleton
    @Provides
    fun provideUploadImagesUseCase(repository: ImagesDataSourceImpl) =
     UploadImagesUseCase(repository)


}
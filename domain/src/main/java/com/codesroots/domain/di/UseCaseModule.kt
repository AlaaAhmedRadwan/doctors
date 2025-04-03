package com.codesroots.domain.di

import com.codesroots.data.models.response.homereport.change_profile_image.ChangeProfileImageResponse
import com.codesroots.data.repo.auth.AuthDataSourceImpl
import com.codesroots.data.repo.auth.AuthRepositoryImpl
import com.codesroots.data.repo.doctordetails.DoctorDetailsRepositoryImpl
import com.codesroots.data.repo.doctors.DoctorsRepositoryImpl
import com.codesroots.data.repo.home.HomeDataSource
import com.codesroots.data.repo.home.HomeDataSourceImpl
import com.codesroots.data.repo.home.HomeRepositoryImpl
import com.codesroots.data.repo.images.ImagesDataSource
import com.codesroots.data.repo.images.ImagesDataSourceImpl
import com.codesroots.data.repo.images.ImagesRepositoryImpl
import com.codesroots.data.repo.labs.LabsDataSource
import com.codesroots.data.repo.labs.LabsDataSourceImpl
import com.codesroots.data.repo.labs.LabsRepositoryImpl
import com.codesroots.data.repo.medicine.MedicineRepositoryImpl
import com.codesroots.data.repo.vital.VitalRepositoryImpl
import com.codesroots.domain.usecase.addpatient.AddPatientUseCase
import com.codesroots.domain.usecase.addpatient.GetDiagnosisUseCase
import com.codesroots.domain.usecase.addpatient.GetPatientUseCase
import com.codesroots.domain.usecase.auth.ForgotPasswordUseCase
import com.codesroots.domain.usecase.auth.GoogleLoginUseCase
import com.codesroots.domain.usecase.auth.LoginUseCase
import com.codesroots.domain.usecase.auth.ResetPasswordUseCase
import com.codesroots.domain.usecase.auth.SignupUseCase
import com.codesroots.domain.usecase.category.DoctorCategoriesUseCase
import com.codesroots.domain.usecase.doctordetails.DoctorDetailsUseCase
import com.codesroots.domain.usecase.doctors.DoctorsUseCase
import com.codesroots.domain.usecase.doctors.FilterDoctorsUseCase
import com.codesroots.domain.usecase.home.ChangeProfileUseCase
import com.codesroots.domain.usecase.home.HomeUseCase
import com.codesroots.domain.usecase.home.UserInfoUseCase
import com.codesroots.domain.usecase.images.DeleteXrayUseCase
import com.codesroots.domain.usecase.images.ImagesUseCase
import com.codesroots.domain.usecase.images.UploadImagesUseCase
import com.codesroots.domain.usecase.images.XrayCategoriesUseCase
import com.codesroots.domain.usecase.labs.DeleteLabsUseCase
import com.codesroots.domain.usecase.labs.LabsCategoriesUseCase
import com.codesroots.domain.usecase.labs.LabsUseCase
import com.codesroots.domain.usecase.labs.UploadLabsUseCase
import com.codesroots.domain.usecase.medicine.DelayMedicineReminderUseCase
import com.codesroots.domain.usecase.medicine.DeleteMedicineReminderUseCase
import com.codesroots.domain.usecase.medicine.MedicineDetailsUseCase
import com.codesroots.domain.usecase.medicine.MedicineListUseCase
import com.codesroots.domain.usecase.medicine.MedicineUseCase
import com.codesroots.domain.usecase.medicine.TakeMedicineUseCase
import com.codesroots.domain.usecase.medicine.add.AddMedicineUseCase
import com.codesroots.domain.usecase.medicine.time.CheckUseCase
import com.codesroots.domain.usecase.medicine.time.MedicineTimeUseCase
import com.codesroots.domain.usecase.vital.ChartDataUseCase
import com.codesroots.domain.usecase.vital.VitalUseCase
import com.codesroots.domain.usecase.vital.VitalsTablesUseCase
import com.codesroots.domain.usecase.vital.beats.AddBeatsUseCase
import com.codesroots.domain.usecase.vital.fluid.AddFluidsRecordUseCase
import com.codesroots.domain.usecase.vital.oxyen.AddOxygenUseCase
import com.codesroots.domain.usecase.vital.pressures.AddPressureUseCase
import com.codesroots.domain.usecase.vital.rbs.AddRandomBloodSugarUseCase
import com.codesroots.domain.usecase.vital.weight.AddWeightUseCase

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
    fun provideVitalsTablesUseCase(repository: VitalRepositoryImpl) =
        VitalsTablesUseCase(repository)

    @Singleton
    @Provides
    fun provideChartDataUseCase(repository: VitalRepositoryImpl) =
        ChartDataUseCase(repository)


    @Singleton
    @Provides
    fun provideAddPressureUseCase(repository: VitalRepositoryImpl) =
        AddPressureUseCase(repository)
    @Singleton
    @Provides
    fun provideAddOxygenUseCase(repository: VitalRepositoryImpl) =
        AddOxygenUseCase(repository)

    @Singleton
    @Provides
    fun provideAddWeightUseCase(repository: VitalRepositoryImpl) =
        AddWeightUseCase(repository)
    @Singleton
    @Provides
    fun provideAddRandomBloodSugarUseCase(repository: VitalRepositoryImpl) =
        AddRandomBloodSugarUseCase(repository)
    @Singleton
    @Provides
    fun provideAddFluidsRecordUseCase(repository: VitalRepositoryImpl) =
        AddFluidsRecordUseCase(repository)
    @Singleton
    @Provides
    fun provideAddBeatsUseCase(repository: VitalRepositoryImpl) =
        AddBeatsUseCase(repository)
 @Singleton
    @Provides
    fun provideDoctorDetailsUseCase(repository: DoctorDetailsRepositoryImpl) =
     DoctorDetailsUseCase(repository)
    @Singleton
    @Provides
    fun provideDoctorsUseCase(repository: DoctorsRepositoryImpl) =
     DoctorsUseCase(repository)
   @Singleton
    @Provides
    fun provideFilterDoctorsUseCase(repository: DoctorsRepositoryImpl) =
       FilterDoctorsUseCase(repository)

    @Singleton
    @Provides
    fun provideDoctorCategoriesUseCase(repository: DoctorsRepositoryImpl) =
        DoctorCategoriesUseCase(repository)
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
    fun provideGetDiagnosisUseCase(repository: AuthRepositoryImpl) =
      GetDiagnosisUseCase(repository)

  @Singleton
    @Provides
    fun provideGetPatientUseCaseUseCase(repository: AuthRepositoryImpl) =
      GetPatientUseCase(repository)

 @Singleton
    @Provides
    fun provideMedicineUseCase(repository: MedicineRepositoryImpl) =
     MedicineUseCase(repository)

    @Singleton
    @Provides
    fun provideMedicineListUseCase(repository: MedicineRepositoryImpl) =
        MedicineListUseCase(repository)    @Singleton
    @Provides
    fun provideMedicineDetailsUseCase(repository: MedicineRepositoryImpl) =
        MedicineDetailsUseCase(repository)

    @Provides
    fun provideDelayMedicineReminderUseCase(repository: MedicineRepositoryImpl) =
        DelayMedicineReminderUseCase(repository)

      @Provides
    fun provideTakeMedicineUseCase(repository: MedicineRepositoryImpl) =
        TakeMedicineUseCase(repository)

    @Singleton
    @Provides
    fun provideMedicineTimeUseCase(repository: MedicineRepositoryImpl) =
     MedicineTimeUseCase(repository)
    @Singleton
    @Provides
    fun provideCheckUseCaseUseCase(repository: MedicineRepositoryImpl) =
        CheckUseCase(repository)
 @Singleton
    @Provides
    fun provideAddMedicineUseCase(repository: MedicineRepositoryImpl) =
     AddMedicineUseCase(repository)

 @Singleton
    @Provides
    fun provideDeleteMedicineUseCase(repository: MedicineRepositoryImpl) =
     DeleteMedicineReminderUseCase(repository)
 @Singleton
    @Provides
    fun provideHomeUseCase(repository: HomeRepositoryImpl) =
     HomeUseCase(repository)

    @Singleton
    @Provides
    fun provideChangeProfileUseCase(repository: HomeDataSourceImpl) =
     ChangeProfileUseCase(repository)

 @Singleton
    @Provides
    fun provideUserInfoUseCase(repository: HomeRepositoryImpl) =
     UserInfoUseCase(repository)

 @Singleton
    @Provides
    fun provideImagesUseCase(repository: ImagesRepositoryImpl) =
     ImagesUseCase(repository)
 @Singleton
    @Provides
    fun provideDeleteXrayUseCase(repository: ImagesRepositoryImpl) =
     DeleteXrayUseCase(repository)

 @Singleton
    @Provides
    fun provideUploadImagesUseCase(repository: ImagesDataSourceImpl) =
     UploadImagesUseCase(repository)

    @Singleton
    @Provides
    fun provideXrayCategoriesUseCase(repository: ImagesRepositoryImpl) =
        XrayCategoriesUseCase(repository)

 @Singleton
    @Provides
    fun provideLabsUseCase(repository: LabsRepositoryImpl) =
     LabsUseCase(repository)

 @Singleton
    @Provides
    fun provideDeleteLabsUseCase(repository: LabsRepositoryImpl) =
     DeleteLabsUseCase(repository)

 @Singleton
    @Provides
    fun provideUploadLabsUseCase(repository: LabsRepositoryImpl) =
     LabsCategoriesUseCase(repository)

    @Singleton
    @Provides
    fun provideLabsCategoriesUseCase(repository: LabsDataSourceImpl) =
        UploadLabsUseCase(repository)

}
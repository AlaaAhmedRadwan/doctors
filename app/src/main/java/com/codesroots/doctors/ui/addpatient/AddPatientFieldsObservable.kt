package com.codesroots.doctors.ui.addpatient

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.codesroots.doctors.BR

class AddPatientFieldsObservable : BaseObservable() {

    private var birthDay: String? = null
    private var mitralStatus: String? = null
    private var firstName: String? = null
    private var gender: String? = null
    private var height: String? = null
    private var address: String? = null
    // New fields and methods for addPatient
    private var tall: String? = null
    private var weight: String? = null
    private var pmi: String? = null
    private var age: String? = null
    private var patient: String? = null
    private var basicDiagnosis: String? = null
    private var secondaryDiagnosis: String? = null
    private var tertiaryDiagnosis: String? = null
    private var nextOfKin: String? = null
    private var nextOfKinNumber: String? = null
    private var clinicName: String? = null
    private var teamName: String? = null
    private var nurseName: String? = null

    private var birthDayError: String? = null
    private var mitralStatusError: String? = null
    private var genderError: String? = null
    private var heightError: String? = null
    private var weightError: String? = null
    private var addressError: String? = null

    @Bindable
    fun getFirstName(): String? {
        return firstName
    }
    fun setFirstName(firstName: String?) {
        this.firstName = firstName
        notifyPropertyChanged(BR.firstName)
    }

    @Bindable
    fun getBirthDay(): String? = birthDay

    fun setBirthDay(birthDay: String?) {
        this.birthDay = birthDay
        notifyPropertyChanged(BR.birthDay)
    }

    @Bindable
    fun getBirthDayError(): String? = birthDayError

    fun setBirthDayError(birthDayError: String?) {
        this.birthDayError = birthDayError
        notifyPropertyChanged(BR.birthDayError)
    }

    @Bindable
    fun getAddress(): String? = address

    fun setAddress(address: String?) {
        this.address = address
        notifyPropertyChanged(BR.address)
    }

    @Bindable
    fun getAddressError(): String? = addressError

    fun setAddressError(addressError: String?) {
        this.addressError = addressError
        notifyPropertyChanged(BR.addressError)
    }

    @Bindable
    fun getMitralStatus(): String? = mitralStatus

    fun setMitralStatus(mitralStatus: String?) {
        this.mitralStatus = mitralStatus
        notifyPropertyChanged(BR.mitralStatus)
    }

    @Bindable
    fun getMitralStatusError(): String? = mitralStatusError

    fun setMitralStatusError(mitralStatusError: String?) {
        this.mitralStatusError = mitralStatusError
        notifyPropertyChanged(BR.mitralStatusError)
    }

    @Bindable
    fun getGender(): String? = gender

    fun setGender(gender: String?) {
        this.gender = gender
        notifyPropertyChanged(BR.gender)
    }

    @Bindable
    fun getGenderError(): String? = genderError

    fun setGenderError(genderError: String?) {
        this.genderError = genderError
        notifyPropertyChanged(BR.genderError)
    }

    @Bindable
    fun getHeight(): String? = height

    fun setHeight(height: String?) {
        this.height = height
        notifyPropertyChanged(BR.height)
    }

    @Bindable
    fun getHeightError(): String? = heightError

    fun setHeightError(heightError: String?) {
        this.heightError = heightError
        notifyPropertyChanged(BR.heightError)
    }
    @Bindable
    fun getTall(): String? = tall
    fun setTall(value: String?) {
        tall = value
        notifyPropertyChanged(BR.tall)
    }

    @Bindable
    fun getWeight(): String? = weight
    fun setWeight(value: String?) {
        weight = value
        notifyPropertyChanged(BR.weight)
    }
    @Bindable
    fun getWeightError(): String? = weightError

    fun setWeightError(weightError: String?) {
        this.weightError = weightError
        notifyPropertyChanged(BR.weightError)
    }
    @Bindable
    fun getPmi(): String? = pmi
    fun setPmi(value: String?) {
        pmi = value
        notifyPropertyChanged(BR.pmi)
    }

    @Bindable
    fun getAge(): String? = age
    fun setAge(value: String?) {
        age = value
        notifyPropertyChanged(BR.age)
    }

    @Bindable
    fun getPatient(): String? = patient
    fun setPatient(value: String?) {
        patient = value
        notifyPropertyChanged(BR.patient)
    }

    @Bindable
    fun getBasicDiagnosis(): String? = basicDiagnosis

    @Bindable
    fun setBasicDiagnosis(value: String?) {
        basicDiagnosis = value
        notifyPropertyChanged(BR.basicDiagnosis)
    }

    @Bindable
    fun getSecondaryDiagnosis(): String? = secondaryDiagnosis
    fun setSecondaryDiagnosis(value: String?) {
        secondaryDiagnosis = value
        notifyPropertyChanged(BR.secondaryDiagnosis)
    }
    @Bindable
    fun getTertiaryDiagnosis(): String? = tertiaryDiagnosis
    fun setTertiaryDiagnosis(value: String?) {
        tertiaryDiagnosis = value
        notifyPropertyChanged(BR.tertiaryDiagnosis)
    }

    @Bindable
    fun getNextOfKin(): String? = nextOfKin
    fun setNextOfKin(value: String?) {
        nextOfKin = value
        notifyPropertyChanged(BR.nextOfKin)
    }

    @Bindable
    fun getNextOfKinNumber(): String? = nextOfKinNumber
    fun setNextOfKinNumber(value: String?) {
        nextOfKinNumber = value
        notifyPropertyChanged(BR.nextOfKinNumber)
    }

    @Bindable
    fun getClinicName(): String? = clinicName
    fun setClinicName(value: String?) {
        clinicName = value
        notifyPropertyChanged(BR.clinicName)
    }
    @Bindable
    fun getTeamName(): String? = teamName
    fun setTeamName(value: String?) {
        teamName = value
        notifyPropertyChanged(BR.teamName)
    }

    @Bindable
    fun getNurseName(): String? = nurseName
    fun setNurseName(value: String?) {
        nurseName = value
        notifyPropertyChanged(BR.nurseName)
    }

}

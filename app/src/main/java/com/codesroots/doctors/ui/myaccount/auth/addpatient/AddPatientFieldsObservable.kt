package com.codesroots.doctors.ui.myaccount.auth.addpatient

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.codesroots.doctors.BR

class AddPatientFieldsObservable : BaseObservable() {

    private var birthDay: String? = null
    private var mitralStatus: String? = null
    private var gender: String? = null
    private var height: String? = null
    private var address: String? = null

    private var birthDayError: String? = null
    private var mitralStatusError: String? = null
    private var genderError: String? = null
    private var heightError: String? = null
    private var addressError: String? = null




    @Bindable
    fun getBirthDay(): String? {
        return birthDay
    }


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
    fun getAddress(): String? {
        return address
    }


    fun setAddress(address: String?) {
        this.address = address
        notifyPropertyChanged(BR.email)
    }
    @Bindable
    fun getAddressError(): String? = addressError

    fun setAddressError(addressError: String?) {
        this.addressError = addressError
        notifyPropertyChanged(BR.addressError)
    }

    @Bindable
    fun getMitralStatus(): String? {
        return mitralStatus
    }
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
    fun getGender(): String? {
        return gender
    }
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
    fun getHeight(): String? {

        return height
    }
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
}
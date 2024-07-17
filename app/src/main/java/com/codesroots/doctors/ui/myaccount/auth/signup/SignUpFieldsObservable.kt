package com.codesroots.doctors.ui.myaccount.auth.signup

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.codesroots.doctors.BR

class SignUpFieldsObservable : BaseObservable() {
    private var username: String? = null
    private var firstName: String? = null
    private var lastName: String? = null
    private var mitralStatus: String? = null
    private var mobileNumber: String? = null
    private var email: String? = null
    private var address: String? = null
    private var password: String? = null
    private var rePassword: String? = null
    private var invitationCode: String? = null
    private var nationalID: String? = null
    private var userNameError: String? = null
    private var emailError: String? = null
    private var mobileError: String? = null
    private var id: String? = null

    @get:Bindable
    var countryCode: String? = null
        set(value) {
            field = value
            notifyPropertyChanged(BR.countryCode)
        }

    @Bindable
    fun getUserName(): String? {
        return username
    }

    @Bindable
    fun getID(): String? {
        return id
    }

    @Bindable
    fun getFirstName(): String? {
        return firstName
    }


    @Bindable
    fun getLastName(): String? {
        return lastName
    }

    @Bindable
    fun getMitralStatus(): String? {
        return mitralStatus
    }

    @Bindable
    fun getEmail(): String? {
        return email
    }

    @Bindable
    fun getAddress(): String? {
        return address
    }

    @Bindable
    fun getPassword(): String? {
        return password
    }

    @Bindable
    fun getRePassword(): String? {
        return rePassword
    }

    @Bindable
    fun getNationalID(): String? {
        return nationalID
    }

    fun setUserName(username: String?) {
        this.username = username
        notifyPropertyChanged(BR.userName)
    }

    fun setFirstName(firstName: String?) {
        this.firstName = firstName
        notifyPropertyChanged(BR.firstName)
    }

    fun setLastName(lastName: String?) {
        this.lastName = lastName
        notifyPropertyChanged(BR.lastName)
    }

    fun setEmail(email: String?) {
        this.email = email
        notifyPropertyChanged(BR.email)
    }

    fun setAddress(address: String?) {
        this.address = address
        notifyPropertyChanged(BR.email)
    }


    fun setPassword(password: String?) {
        this.password = password
        notifyPropertyChanged(BR.password)
    }

    fun setRePassword(rePassword: String?) {
        this.rePassword = rePassword
        notifyPropertyChanged(BR.rePassword)
    }

    fun setNationalID(nationalID: String?) {
        this.nationalID = nationalID
        notifyPropertyChanged(BR.nationalID)
    }

    @Bindable
    fun getMobileNumber(): String? {
        return mobileNumber
    }

    fun setMobileNumber(mobileNumber: String?) {
        this.mobileNumber = mobileNumber
        notifyPropertyChanged(BR.mobileNumber)
    }

    @Bindable
    fun getInvitationCode(): String? {
        return invitationCode
    }

    fun setInvitationCode(invitationCode: String?) {
        this.invitationCode = invitationCode
        notifyPropertyChanged(BR.invitationCode)
    }

    @Bindable
    fun getUserNameError(): String? = userNameError

    fun setUserNameError(usernameError: String?) {
        this.userNameError = usernameError
        notifyPropertyChanged(BR.userNameError)
    }

    @Bindable
    fun getEmailError(): String? = emailError

    @Bindable
    fun getMobileError(): String? = mobileError

    fun setEmailError(emailError: String?) {
        this.emailError = emailError
        notifyPropertyChanged(BR.emailError)
    }

    fun setMobileError(mobileError: String?) {
        this.mobileError = mobileError
        notifyPropertyChanged(BR.mobileError)
    }
}
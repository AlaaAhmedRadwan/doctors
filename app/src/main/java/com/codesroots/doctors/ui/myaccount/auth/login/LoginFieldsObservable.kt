package com.codesroots.doctors.ui.myaccount.auth.login

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.codesroots.doctors.BR
class LoginFieldsObservable: BaseObservable() {
    private var username: String? = null
    private var email: String? = null
    private var password: String? = null

    @Bindable
    fun getUsername(): String? {
        return username
    }

    fun setUsername(username: String?) {
        this.username = username
        notifyPropertyChanged(BR.username)
    }

    @Bindable
    fun getEmail(): String? {
        return email
    }

    fun setEmail(email: String?) {
        this.email = email
        notifyPropertyChanged(BR.email)
    }

    @Bindable
    fun getPassword(): String? {
        return password
    }

    fun setPassword(password: String?) {
        this.password = password
        notifyPropertyChanged(BR.password)
    }
}
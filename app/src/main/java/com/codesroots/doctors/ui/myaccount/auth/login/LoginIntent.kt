package com.codesroots.doctors.ui.myaccount.auth.login


sealed interface LoginIntent {

    object UserMessageShown : LoginIntent
    data class Login(val username: String, val password: String,val fcm_id:String) : LoginIntent
    data class ForgotPassword(val email: String) : LoginIntent
    data class ResetPassword(val otp:String,val email: String ,val password: String) : LoginIntent
    data class GoogleLogin(    val email: String?,
                               val first_name: String?,
                               val google_id: String?,
                               val last_name: String?,
                               val mobile: String?,
                               val nationalId: String?,
                               val password: String?,
                               val userGroup: String?,
                               val username: String?) : LoginIntent
}
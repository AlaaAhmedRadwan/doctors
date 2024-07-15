package com.codesroots.data.mapper.auth.google

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.auth.google_login.GoogleLoginResponse
import com.codesroots.data.models.response.auth.login.LoginResponse


class GoogleLoginMapper: Mapper<GoogleLoginResponse, GoogleLoginResponse> {
    override fun map(input: GoogleLoginResponse): GoogleLoginResponse = with(input){
        GoogleLoginResponse(
            data =  data,

        )
    }
}
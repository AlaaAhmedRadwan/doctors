package com.codesroots.data.mapper.auth

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.auth.signup.SignupResponse


class SignupMapper : Mapper<SignupResponse, SignupResponse> {
    override fun map(input: SignupResponse): SignupResponse = with(input){
        SignupResponse(
            data =  data,
            message = message,
            status = status
        )
    }
}
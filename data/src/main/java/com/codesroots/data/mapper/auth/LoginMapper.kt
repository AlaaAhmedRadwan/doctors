package com.codesroots.data.mapper.auth

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.auth.login.LoginResponse


class LoginMapper: Mapper<LoginResponse, LoginResponse> {
    override fun map(input: LoginResponse): LoginResponse = with(input){
        LoginResponse(
            data =  data,
            message = message,
            status = status
        )
    }
}
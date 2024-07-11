package com.codesroots.data.mapper.auth

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse


class ForgotPasswordMapper: Mapper<ForgotPasswordResponse, ForgotPasswordResponse> {


    override fun map(input: ForgotPasswordResponse): ForgotPasswordResponse = with(input){
        ForgotPasswordResponse(
            message = message,

            )
    }

}
package com.codesroots.data.mapper.auth

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.auth.resetpassword.ResetPasswordResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse


class ResetPasswordMapper: Mapper<ResetPasswordResponse, String> {
    override fun map(input: ResetPasswordResponse): String = input.message!!

}

package com.codesroots.data.mapper

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.LoginResponse
import com.codesroots.data.models.User


class LoginMapper: Mapper<LoginResponse, LoginResponse> {
    override fun map(input: LoginResponse): LoginResponse = with(input){
        LoginResponse(
            data =  data

        )
    }
}
package com.codesroots.data.mapper.home.userinfo

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.homereport.UserInfoModel


class UserInfoItemMapper : Mapper<UserInfoModel?, UserInfoModel?> {
    override fun map(input: UserInfoModel?): UserInfoModel? = input?.run {
        UserInfoModel(
            first_name = input.first_name,
            last_name = input.last_name,
            email = input.email,
            photo = input.photo,
            biography = input.biography,
            gender = input.gender,
            nationalId = input.nationalId,
            address = input.address,
            age = input.age,
            first_diagnosis = input.first_diagnosis
        )


    }
}

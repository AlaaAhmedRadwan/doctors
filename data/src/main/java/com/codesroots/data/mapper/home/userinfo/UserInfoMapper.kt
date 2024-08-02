package com.codesroots.data.mapper.home.userinfo

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.response.homereport.UserInfoResponse
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.ui.MedicineModel

class UserInfoMapper: Mapper<UserInfoResponse, List<UserInfoModel>> {
    override fun map(input: UserInfoResponse): List<UserInfoModel> {
            return input.data.users.map {
                UserInfoItemMapper().map(it)!!
            }
        }
    }

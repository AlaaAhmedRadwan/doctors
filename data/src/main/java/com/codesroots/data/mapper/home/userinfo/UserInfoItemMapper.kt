package com.codesroots.data.mapper.home.userinfo

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.response.homereport.UserInfoResponse
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.ui.MedicineModel

class UserInfoItemMapper : Mapper<UserInfoModel?, UserInfoModel?> {
    override fun map(input: UserInfoModel?): UserInfoModel? = input?.run {
        UserInfoModel(
            first_name, last_name, email, photo, biography, gender, nationalId, address
        )


    }
}

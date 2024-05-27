package com.codesroots.data.mapper

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.vitalsigns.VitalSignsData


class VitalSignMapper: Mapper<VitalSignsData, VitalSignsData> {
    override fun map(input: VitalSignsData): VitalSignsData = with(input){
        VitalSignsData(
            data =  data,
        )
    }
}
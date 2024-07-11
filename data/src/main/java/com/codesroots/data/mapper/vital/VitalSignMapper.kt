package com.codesroots.data.mapper.vital

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.reports.VitalSignsData


class VitalSignMapper: Mapper<VitalSignsData, VitalSignsData> {
    override fun map(input: VitalSignsData): VitalSignsData = with(input){
        VitalSignsData(
            data =  data,
        )
    }
}
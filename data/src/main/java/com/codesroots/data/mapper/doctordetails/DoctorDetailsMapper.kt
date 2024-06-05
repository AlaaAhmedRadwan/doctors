package com.codesroots.data.mapper.doctordetails

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.data.models.response.vitalsigns.VitalSignsData


class DoctorDetailsMapper: Mapper<DoctorDetailsData, DoctorDetailsData> {
    override fun map(input: DoctorDetailsData): DoctorDetailsData = with(input){
        DoctorDetailsData(
            data =  data,
        )
    }
}
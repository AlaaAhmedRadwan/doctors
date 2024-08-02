package com.codesroots.data.mapper.doctors

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.DoctorsData
import com.codesroots.data.models.response.images.ImagesModel
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI

class DoctorsMapper: Mapper<DoctorsData, List<FilterDataUI>> {
        override fun map(input: DoctorsData): List<FilterDataUI> {
            kotlin.io.println("Mapping Data: ${input.data.doctorz}")
            return input.data.doctorz.map {
                DoctorMapper().map(it)!!
            }
        }
    }

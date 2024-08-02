package com.codesroots.data.mapper.doctors.filter

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.DoctorsData
import com.codesroots.data.models.response.appointments.filter.FilterResponse
import com.codesroots.data.models.response.images.ImagesModel
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI

class FilterDoctorsMapper : Mapper<FilterResponse, List<FilterDataUI>> {
    override fun map(input: FilterResponse): List<FilterDataUI> {
        return input.data.mapNotNull { FilterDoctorMapper().map(it) }
    }
}

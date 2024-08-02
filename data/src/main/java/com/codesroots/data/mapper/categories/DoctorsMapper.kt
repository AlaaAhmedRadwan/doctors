package com.codesroots.data.mapper.categories

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.categories.DoctorCategory
import com.codesroots.data.models.response.categories.DoctorsCategoriesResponse
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse

class DoctorsCategoriesMapper : Mapper<DoctorsCategoriesResponse, List<CategoryItemUI?>> {
    override fun map(input: DoctorsCategoriesResponse): List<CategoryItemUI?> {
        kotlin.io.println("Mapping Data: ${input.data.categories}")
        return input.data.categories.map {
            CategoryMapper().map(it)
        }
    }
}



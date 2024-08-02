package com.codesroots.data.mapper.categories

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.categories.DoctorCategory
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse


class CategoryMapper : Mapper<DoctorCategory?, CategoryItemUI?> {


    override fun map(input: DoctorCategory?): CategoryItemUI? = input?.run {
        CategoryItemUI(
            name_ar = name_ar,
            name_en = name_en,
            name = name,
            id = id

            )
    }
}
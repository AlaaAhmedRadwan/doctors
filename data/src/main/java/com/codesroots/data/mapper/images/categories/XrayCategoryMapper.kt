package com.codesroots.data.mapper.images.categories

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.categories.DoctorCategory
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse


class XrayCategoryMapper : Mapper<Raycat?, Raycat?> {


    override fun map(input: Raycat?): Raycat? = input?.run {
        Raycat(

       name = name,
            count = count, id = id
            )
    }
}
package com.codesroots.data.mapper.doctors

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.Category
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.images.Xray
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterCategoryUi
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI


class DoctorMapper : Mapper<Doctorz?, FilterDataUI?> {

    override fun map(input: Doctorz?): FilterDataUI? = input?.run {
        FilterDataUI(
            _id = id ?: "",
            first_name = first_name ?: "Unknown",
            last_name = last_name ?: "Unknown",
            price = price ?: 0,
            biography = biography ?: "No biography available",
            // Map single Category to a list with default FilterCategoryUi
            category = category?.let { listOf(mapCategory(it)) } ?: emptyList()
        )
    }

    private fun mapCategory(category: Category): FilterCategoryUi {
        return FilterCategoryUi(
            __v = 0, // Default value
            _id = category.id,
            createdAt = "Unknown", // Default value
            name_ar = "No name in Arabic", // Default value
            name = "No name", // Default value
            name_en = "No name in English", // Default value
            updatedAt = "Unknown" // Default value
        )
    }
}

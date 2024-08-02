package com.codesroots.data.mapper.doctors.filter

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.appointments.filter.Category
import com.codesroots.data.models.response.appointments.filter.Data
import com.codesroots.data.models.response.images.Xray
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterCategoryUi
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI


class FilterDoctorMapper : Mapper<Data, FilterDataUI?> {
    override fun map(input: Data): FilterDataUI? {
        // Debug: Print out the input data
        println("Mapping data: $input")

        return FilterDataUI(
            __v = input.__v ?: 0,
            _id = input._id ?: "",
            address = input.address ?: "No address",
            biography = input.biography ?: "No biography available",
            cities = input.cities ?: "No city",
            category = input.category?.map { mapCategory(it) } ?: emptyList(), // Ensure category is mapped
            createdAt = input.createdAt ?: "Unknown",
            dateOfBirth = input.dateOfBirth ?: "Unknown",
            email = input.email ?: "No email",
            first_name = input.first_name ?: "Unknown",
            gender = input.gender ?: "Unknown",
            last_name = input.last_name ?: "Unknown",
            mobile = input.mobile ?: "No mobile",
            nationalId = input.nationalId ?: "No ID",
            password = input.password ?: "No password",
            price = input.price ?: 0,
            schedules = input.schedules ?: emptyList(),
            updatedAt = input.updatedAt ?: "Unknown"
        )
    }

    private fun mapCategory(category: Category): FilterCategoryUi {
        // Debug: Print out the category being mapped
        println("Mapping category: $category")

        return FilterCategoryUi(
            __v = category.__v,
            _id = category._id,
            createdAt = category.createdAt,
            name_ar = category.name_ar,
            name = category.name ?: category.name_ar ?: category.name_en, // Fallback to name_ar or name_en if name is null
            name_en = category.name_en,
            updatedAt = category.updatedAt
        )
    }
}


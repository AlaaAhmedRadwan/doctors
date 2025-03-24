package com.codesroots.data.mapper.images.categories

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.categories.DoctorCategory
import com.codesroots.data.models.response.categories.DoctorsCategoriesResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse

class XrayCatsMapper : Mapper<ImagesCategoryResponse, List<Raycat?>> {
    override fun map(input: ImagesCategoryResponse): List<Raycat?> {
        kotlin.io.println("Mapping Data: ${input.data.Raycat}")
        return input.data.Raycat.map {
            XrayCategoryMapper().map(it)
        }
    }
}


class DeleteXrayMapper : Mapper<DeleteXrayResponse, DeleteXrayResponse> {
    override fun map(input: DeleteXrayResponse): DeleteXrayResponse {
        return DeleteXrayResponse(message = input.message)
    }
}

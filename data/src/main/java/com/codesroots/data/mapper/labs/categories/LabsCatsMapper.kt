package com.codesroots.data.mapper.labs.categories

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.response.categories.DoctorCategory
import com.codesroots.data.models.response.categories.DoctorsCategoriesResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.response.labs.LabsCategoriesResponse
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse

class LabsCatsMapper : Mapper<LabsCategoriesResponse, List<Labcat?>> {
    override fun map(input: LabsCategoriesResponse): List<Labcat?> {
        kotlin.io.println("Mapping Data: ${input.data.labcats}")
        return input.data.labcats  .map {
            LabCatMapper().map(it)
        }
    }
}


class DeleteLabsMapper : Mapper<DeleteXrayResponse, DeleteXrayResponse> {
    override fun map(input: DeleteXrayResponse): DeleteXrayResponse {
        return DeleteXrayResponse(message = input.message)
    }
}

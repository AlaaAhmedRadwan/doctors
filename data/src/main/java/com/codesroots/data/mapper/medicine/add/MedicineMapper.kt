package com.codesroots.data.mapper.medicine.add

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse


class AddMedicineMapper: Mapper<AddMedicineResponse, AddMedicineResponse> {
    override fun map(input: AddMedicineResponse): AddMedicineResponse = with(input){
        AddMedicineResponse(
            data =  data,
            message = message,
            status = status
        )
    }
}
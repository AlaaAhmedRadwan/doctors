package com.codesroots.data.mapper.medicine_details

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.medications.check_medicine.CheckMedicineResponse

import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel

class CheckMedicineMapper: Mapper<CheckMedicineResponse, CheckMedicineResponse> {
    override fun map(input: CheckMedicineResponse): CheckMedicineResponse = with(input){
        CheckMedicineResponse(
            data =data ,
        )
    }
}
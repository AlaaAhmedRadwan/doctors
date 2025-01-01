package com.codesroots.data.mapper.medicine_details

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel

class MedicineDetailsMapper: Mapper<MedicineDetailsModel, MedicineDetailsModel> {
        override fun map(input: MedicineDetailsModel): MedicineDetailsModel = with(input){
            MedicineDetailsModel(
                data =data ,
                message = message,
                status = status)
            }
        }

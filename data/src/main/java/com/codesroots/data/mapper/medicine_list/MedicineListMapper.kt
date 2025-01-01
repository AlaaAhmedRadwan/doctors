package com.codesroots.data.mapper.medicine_list
import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.medicine_list.MedicineListModel

class MedicineListMapper: Mapper<MedicineListModel, MedicineListModel> {
        override fun map(input: MedicineListModel): MedicineListModel = with(input){
            MedicineListModel(
                data =data ,
                message = message,
                status = status)
            }
        }


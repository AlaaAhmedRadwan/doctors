package com.codesroots.data.mapper.medicine_details

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.delay_reminder.DelayReminderResponse
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse

class MedicineDetailsMapper: Mapper<MedicineDetailsModel, MedicineDetailsModel> {
        override fun map(input: MedicineDetailsModel): MedicineDetailsModel = with(input){
            MedicineDetailsModel(
                data =data ,
                message = message,
                status = status)
            }
        }
class DelayMedicineReminderMapper: Mapper<DelayReminderResponse, DelayReminderResponse> {
        override fun map(input: DelayReminderResponse): DelayReminderResponse = with(input){
            DelayReminderResponse(
                data =data ,
                message = message,
                status = status)
            }
        }
class TakeMedicineMapper: Mapper<TakeMedicineResponse, TakeMedicineResponse> {
        override fun map(input: TakeMedicineResponse): TakeMedicineResponse = with(input){
            TakeMedicineResponse()
            }
        }

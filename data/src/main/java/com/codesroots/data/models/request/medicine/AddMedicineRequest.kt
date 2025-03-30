package com.codesroots.data.models.request.medicine

import java.io.File

data class AddMedicineRequest(
    val name: String?,
    val id: String?,
    val amount: Int?,
    val duration: Int?,
    val alarm: Int?,
    val repeat: Int?,
    val route: String?,
    val weeklyrepeat: Int?,
    val dailyrepeat: Int?,
    val notes: String?="",
    val form: String?,
    val nextDoseTime: String?="",
    val medicationList: String?,
    val dosesTimes:List<String>?,
    val medicationTimes:  String?,
    val photo: File?,

    )


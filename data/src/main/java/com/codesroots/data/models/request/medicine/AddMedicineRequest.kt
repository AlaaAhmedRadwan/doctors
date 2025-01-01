package com.codesroots.data.models.request.medicine

import java.io.File

data class AddMedicineRequest(
    val name: String? = null,
    val amount: Int? = null,
    val duration: Int? = null,
    val alarm: Int? = null,
    val repeat: Int? = null,
    val weeklyrepeat: Int? = null,
    val dailyrepeat: Int? = null,
    val notes: String? = null,
    val form: String,
    val dosesTimes: List<String>,
    val medicationtimes: String,
    val photo: File? = null,

    )


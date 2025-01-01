package com.codesroots.data.models.ui.medicine_list

data class MedicineListData(
    val id: String,
    val alarm: String,
    val amount: Int,
    val createdAt: String,
    val dailyrepeat: String,
    val dosesTaken: Int,
    val duration: Int,
    val lastalarmdate: String,
    val name: String,
    val notes: String,
    val patient: String,
    val percentageTaken: Double,
    val photo: String,
    val repeat: String,
    val took: Int,
    val totalDoses: Int,
    val weeklyrepeat: String
)
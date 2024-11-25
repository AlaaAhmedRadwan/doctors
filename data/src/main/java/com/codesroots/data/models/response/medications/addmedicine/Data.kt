package com.codesroots.data.models.response.medications.addmedicine

data class Data(
    val __v: Int,
    val _id: String,
    val alarm: String,
    val amount: Int,
    val createdAt: String,
    val dailyrepeat: String,
    val dosesTaken: Int,
    val duration: Int,
    val name: String,
    val notes: String,
    val patient: String,
    val repeat: String,
    val totalDoses: Int,
    val updatedAt: String,
    val weeklyrepeat: String
)
package com.codesroots.data.models.response.medications.addmedicine

data class Data(
    val __v: Int,
    val _id: String,
    val alarm: String,
    val amount: Int,
    val createdAt: String,
    val dailyrepeat: String,
    val done: Int,
    val dosesTaken: Int,
    val dosesTimes: String,
    val duration: Int,
    val route: Int,
    val form: String,
    val medicationtimes: String,
    val name: String,
    val notes: String,
    val patient: String,
    val photo: Any,
    val repeat: String,
    val totalDoses: Int,
    val updatedAt: String,
    val weeklyrepeat: String
)
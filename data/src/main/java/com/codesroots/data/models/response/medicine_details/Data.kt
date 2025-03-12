package com.codesroots.data.models.response.medicine_details

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MedicineDetailsData(
    val _id: String?=null,
    val amount: Int?=null,
    val createdAt: String?=null,
    val done: Int?=null,
    val dosesTaken: Int?=null,
    val dosetimes: List<Dosetime>?=null,
    val duration: Int?=null,
    val form: String?=null,
    val matchingDoseTime: List<MatchingDoseTime>?=null,
    val medicationtimes: List<Medicationtime>?=null,
//    val medicineRecord: List<String>?=null,
    val name: String?=null,
//    val nextDoseTime: Any?=null,
    val notes: String?=null,
    val patient: String?=null,
    val percentageTaken: Double?=null,
    val photo: String?=null,
    val route: String?=null,
    var took: Int?=null,
    val totalDoses: Int?=1


): Parcelable
package com.codesroots.data.models.response.medicine_list

import android.os.Parcelable
import com.codesroots.data.models.response.medicine_details.DoseTimes
import com.codesroots.data.models.response.medicine_details.MatchingDoseTime
import com.codesroots.data.models.response.medicine_details.Medicationtime
import kotlinx.parcelize.Parcelize

@Parcelize
data class MedicineListData(
    val _id: String?=null,
    val alarm: String?=null,
    val amount: Int?=null,
    val done: Int?=null,
    val createdAt: String?=null,
    val dailyrepeat: String?=null,
    val dosesTaken: Int?=null,
    val duration: Int?=null,
    val lastalarmdate: String?=null,
    val dosetimes: List<DoseTimes>,
    val matchingDoseTime: List<MatchingDoseTime>,
    val medicationtimes: List<Medicationtime>,
    val name: String?=null,
    val route: String?=null,
    val description: String?=null,
    val notes: String?=null,
    val patient: String?=null,
    val percentageTaken: Double?=null,
    val photo: String?=null,
    val repeat: String?=null,
    val took: Int?=null,
    val totalDoses: Int?=null,
    val weeklyrepeat: String?=null,
) : Parcelable
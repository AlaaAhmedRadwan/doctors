package com.codesroots.data.models.response.medicine_details

data class MedicineDetailsModel(
    val `data`: List<MedicineDetailsData>,
    val message: String,
    val status: Int
)
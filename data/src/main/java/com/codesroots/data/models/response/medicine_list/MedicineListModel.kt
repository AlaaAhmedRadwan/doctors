package com.codesroots.data.models.response.medicine_list

data class MedicineListModel(
    val `data`: List<MedicineListData>,
    val message: String,
    val status: Int
)
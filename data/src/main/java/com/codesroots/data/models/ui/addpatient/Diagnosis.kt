package com.codesroots.data.models.ui.addpatient

data class Diagnosis(
    val id: String,
    val age: Int?,  // Nullable type
    val basic_diagnosis: String?,  // Nullable type
    val pmi: String?,  // Nullable type
    val secondary_diagnosis: String?,  // Nullable type
    val tall: Int?,  // Nullable type
    val weight: Int?  // Nullable type
)
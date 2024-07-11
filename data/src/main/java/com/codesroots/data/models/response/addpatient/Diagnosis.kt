package com.codesroots.data.models.response.addpatient

data class Diagnosis(
    val age: Int,
    val basic_diagnosis: String,
    val id: String,
    val pmi: String,
    val secondary_diagnosis: String,
    val tall: Int,
    val weight: Int
)
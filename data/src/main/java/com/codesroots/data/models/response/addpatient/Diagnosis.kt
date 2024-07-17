package com.codesroots.data.models.response.addpatient

data class DiagnosisResponse(
    val age: Int?=null,
    val basic_diagnosis: String?=null,
    val id: String?=null,
    val pmi: String?=null,
    val secondary_diagnosis: String?=null,
    val tall: Int?=null,
    val weight: Int?=null
)
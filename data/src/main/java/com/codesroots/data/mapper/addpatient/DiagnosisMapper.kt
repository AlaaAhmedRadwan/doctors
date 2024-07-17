package com.codesroots.data.mapper.addpatient

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.DiagnosisResponse
import com.codesroots.data.models.ui.addpatient.Diagnosis


class DiagnosisMapper : Mapper<DiagnosisResponse?, Diagnosis?> {
    override fun map(input: DiagnosisResponse?): Diagnosis? = input?.run {
        Diagnosis(
            id = id!!,
            age = age,
            basic_diagnosis = basic_diagnosis,
            pmi = pmi,
            secondary_diagnosis = secondary_diagnosis,
            tall = tall,
            weight = weight
        )
    }
}
package com.codesroots.data.mapper.addpatient

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.ui.addpatient.Diagnosis


class DiagnosisMapper : Mapper<com.codesroots.data.models.response.addpatient.Diagnosis?, Diagnosis?> {


    override fun map(input: com.codesroots.data.models.response.addpatient.Diagnosis?): Diagnosis? = input?.run {
        Diagnosis(
            age,
            basic_diagnosis,
            id,
            pmi,
            secondary_diagnosis,
            tall,
            weight)
    }
}
package com.codesroots.data.mapper.diagnosis

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.diagnosis.Data
import com.codesroots.data.models.response.diagnosis.Diagnosis
import com.codesroots.data.models.response.diagnosis.DiagnosisResponse

class DiagnosisDataMapper: Mapper<Diagnosis?, Diagnosis?> {
    override fun map(input: Diagnosis?): Diagnosis? = input?.run {
        Diagnosis(
            id = id?:"",
          name = name?:""
        )
    }
}
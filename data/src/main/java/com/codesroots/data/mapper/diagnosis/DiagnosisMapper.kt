package com.codesroots.data.mapper.diagnosis

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.mapper.diagnosis.DiagnosisMapper
import com.codesroots.data.models.response.addpatient.AddPatientResponse
import com.codesroots.data.models.response.diagnosis.Diagnosis
import com.codesroots.data.models.response.diagnosis.DiagnosisResponse

class DiagnosisMapper : Mapper<DiagnosisResponse, List<Diagnosis>> {
    override fun map(input: DiagnosisResponse): List<Diagnosis> {
        println("Mapping Data: ${input.data.Diagnosiss}")
        return input.data.Diagnosiss.map {
            DiagnosisDataMapper().map(it) ?: Diagnosis()
        }
    }
}
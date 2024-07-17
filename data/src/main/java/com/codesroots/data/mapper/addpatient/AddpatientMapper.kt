package com.codesroots.data.mapper.addpatient

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.AddPatientResponse
import com.codesroots.data.models.ui.addpatient.Diagnosis

class AddPatientMapper : Mapper<AddPatientResponse, List<Diagnosis>> {
    override fun map(input: AddPatientResponse): List<Diagnosis> {
        println("Mapping Data: ${input.data.Diagnosiss}")
        return input.data.Diagnosiss.map {
            DiagnosisMapper().map(it) ?: Diagnosis("", null, null, null, null, null, null)
        }
    }
}
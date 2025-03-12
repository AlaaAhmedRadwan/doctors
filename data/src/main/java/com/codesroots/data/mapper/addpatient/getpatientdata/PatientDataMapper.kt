package com.codesroots.data.mapper.addpatient.getpatientdata

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.mapper.diagnosis.DiagnosisMapper
import com.codesroots.data.models.response.addpatient.AddPatientResponse
import com.codesroots.data.models.response.addpatient.getpatient.Data
import com.codesroots.data.models.response.addpatient.getpatient.GetPatientResponse
import com.codesroots.data.models.response.addpatient.getpatient.User
import com.codesroots.data.models.response.diagnosis.Diagnosis
import com.codesroots.data.models.response.diagnosis.DiagnosisResponse




class PatientDataMapper : Mapper<GetPatientResponse, List<User>> {
    override fun map(input: GetPatientResponse): List<User> {
        return input.data?.users?.map { PatientDataUserMapper().map(it) ?: User() } ?: emptyList()
    }

}

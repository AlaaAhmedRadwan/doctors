package com.codesroots.data.mapper.addpatient

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.mapper.addpatient.getpatientdata.PatientDataUserMapper
import com.codesroots.data.models.response.addpatient.AddPatientResponse
import com.codesroots.data.models.response.addpatient.getpatient.User
import com.codesroots.data.models.ui.addpatient.Diagnosis

class AddPatientMapper : Mapper<AddPatientResponse, List<User>> {
    override fun map(input: AddPatientResponse):List<User> {
        println("Mapping Data: ${input.data.users}")
        return input.data.users.map {
            return input.data?.users?.map { PatientDataUserMapper().map(it) ?: User() } ?: emptyList()
        }
    }
}
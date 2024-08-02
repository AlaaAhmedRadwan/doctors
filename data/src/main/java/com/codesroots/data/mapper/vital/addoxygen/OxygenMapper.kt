package com.codesroots.data.mapper.vital.addoxygen
import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.vitalsign.addweight.AddWeightResponse
import com.codesroots.data.models.response.vitalsign.addweight.Weight
import com.codesroots.data.models.ui.vitalsigns.addoxygen.AddOxygenUi
import com.codesroots.data.models.ui.vitalsigns.addoxygen.OxygenUI

class OxygenMapper: Mapper<AddOxygenUi, List<OxygenUI>> {
    override fun map(input: AddOxygenUi): List<OxygenUI> {
        kotlin.io.println("Mapping Data: ${input.data?.oxygens}")
        return input.data?.oxygens!!.map {
            OxygenItemMapper().map(it)!!
        }
    }
}

class OxygenItemMapper :
    Mapper<OxygenUI, OxygenUI?> {
    override fun map(input: OxygenUI): OxygenUI?  = input?.run {
        OxygenUI(
            value = value,
            patientId = patientId,
            createdAt = createdAt
        )
    }
}


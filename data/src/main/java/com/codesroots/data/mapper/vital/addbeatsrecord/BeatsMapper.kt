package com.codesroots.data.mapper.vital.addbeatsrecord

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.vitalsign.addbeats.AddBeatsResponse
import com.codesroots.data.models.ui.vitalsigns.addbeats.Beat
import com.codesroots.data.models.ui.vitalsigns.addoxygen.AddOxygenUi
import com.codesroots.data.models.ui.vitalsigns.addoxygen.OxygenUI

class BeatsMapper: Mapper<AddBeatsResponse, List<Beat>> {
    override fun map(input: AddBeatsResponse): List<Beat> {
        kotlin.io.println("Mapping Data: ${input.data?.beats}")
        return input.data?.beats!!.map {
            BeatsItemMapper().map(it)!!
        }
    }
}

class BeatsItemMapper :
    Mapper<com.codesroots.data.models.response.vitalsign.addbeats.Beat?, Beat?> {
    override fun map(input: com.codesroots.data.models.response.vitalsign.addbeats.Beat?): Beat? = input?.run {
        Beat(
            average = average,
            value = value,
            patientId = patientId,

            )
    }
}

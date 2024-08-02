package com.codesroots.data.mapper.vital.rbs

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.vitalsign.addweight.AddWeightResponse
import com.codesroots.data.models.response.vitalsign.addweight.Weight
import com.codesroots.data.models.response.vitalsign.fluids.Fluid
import com.codesroots.data.models.response.vitalsign.fluids.FluidsResponse
import com.codesroots.data.models.response.vitalsign.rbs.BloodSugarResponse
import com.codesroots.data.models.response.vitalsign.rbs.Rb
class BloodSugarMapper: Mapper<BloodSugarResponse, List<Rb>> {
    override fun map(input: BloodSugarResponse): List<Rb> {
        kotlin.io.println("Mapping Data: ${input.data?.rbs}")
        return input.data?.rbs!!.map {
            BloodSugarItemMapper().map(it)!!
        }
    }
}

class BloodSugarItemMapper :
    Mapper<Rb, Rb?> {
    override fun map(input: Rb): Rb?  = input?.run {
        Rb(
            average= average,
            value= value
        )
    }
}


package com.codesroots.data.mapper.vital.fluids

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.vitalsign.addweight.AddWeightResponse
import com.codesroots.data.models.response.vitalsign.addweight.Weight
import com.codesroots.data.models.response.vitalsign.fluids.Fluid
import com.codesroots.data.models.response.vitalsign.fluids.FluidsResponse
import com.codesroots.data.models.response.vitalsign.rbs.BloodSugarResponse
import com.codesroots.data.models.response.vitalsign.rbs.Rb

class FluidMapper: Mapper<FluidsResponse, List<Fluid>> {
    override fun map(input: FluidsResponse): List<Fluid> {
        kotlin.io.println("Mapping Data: ${input.data?.fluids}")
        return input.data?.fluids!!.map {
            FluidItemMapper().map(it)!!
        }
    }
}

class FluidItemMapper :
    Mapper<Fluid, Fluid?> {
    override fun map(input: Fluid): Fluid?  = input?.run {
        Fluid(
            balance=balance,
            `in` = `in`,
            `out`= out
        )
    }
}
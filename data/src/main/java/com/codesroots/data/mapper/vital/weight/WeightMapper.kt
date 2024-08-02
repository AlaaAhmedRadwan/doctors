package com.codesroots.data.mapper.vital.weight

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.vitalsign.addweight.AddWeightResponse
import com.codesroots.data.models.response.vitalsign.addweight.Weight
import com.codesroots.data.models.response.vitalsign.fluids.Fluid
import com.codesroots.data.models.response.vitalsign.fluids.FluidsResponse

class WeightMapper: Mapper<AddWeightResponse, List<Weight>> {
    override fun map(input: AddWeightResponse): List<Weight> {
        kotlin.io.println("Mapping Data: ${input.data?.weights}")
        return input.data?.weights!!.map {
            WeightItemMapper().map(it)!!
        }
    }
}

class WeightItemMapper :
    Mapper<Weight, Weight?> {
    override fun map(input: Weight): Weight?  = input?.run {
        Weight(
            value = value,

            createdAt = createdAt
        )
    }
}

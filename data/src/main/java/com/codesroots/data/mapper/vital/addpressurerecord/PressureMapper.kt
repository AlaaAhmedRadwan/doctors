package com.codesroots.data.mapper.vital.addpressurerecord

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.vitalsign.addpressure.AddPressureResponse
import com.codesroots.data.models.ui.vitalsigns.addpressure.Pressure

class PressureMapper: Mapper<AddPressureResponse, List<Pressure>> {
    override fun map(input: AddPressureResponse): List<Pressure> {
        kotlin.io.println("Mapping Data: ${input.data?.pressures}")
        return input.data?.pressures!!.map {
            PressureItemMapper().map(it)!!
        }
    }
}

class PressureItemMapper :
    Mapper<com.codesroots.data.models.response.vitalsign.addpressure.Pressure?, Pressure?> {
    override fun map(input: com.codesroots.data.models.response.vitalsign.addpressure.Pressure?): Pressure? = input?.run {
        Pressure(
            avg = avg,
            dys = dys,
            mean = mean,
            sys = sys,

            )
    }
}


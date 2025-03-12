package com.codesroots.data.mapper.vital.vitaltables

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.vitalsign.alltabels.Data
import com.codesroots.data.models.response.vitalsign.alltabels.VitalTablesResponse

class VitalTablesMapper : Mapper<VitalTablesResponse, VitalTablesResponse> {

    override fun map(input: VitalTablesResponse): VitalTablesResponse = with(input) {
        VitalTablesResponse(
            data = Data(  // Correctly passing a Data object
                beats = data.beats,
                fluids = data.fluids,
                oxygen = data.oxygen,
                pressures = data.pressures,
                rbs = data.rbs,
                weight = data.weight
            )
        )
    }
}

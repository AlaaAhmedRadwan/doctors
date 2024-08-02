package com.codesroots.data.mapper.vital.vitaltables

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.response.vitalsign.alltabels.Rb
import com.codesroots.data.models.response.vitalsign.alltabels.VitalTabelsResponse

class VitalTablesMapper: Mapper<VitalTabelsResponse,VitalTabelsResponse> {

    override fun map(input: VitalTabelsResponse): VitalTabelsResponse = with(input){
        VitalTabelsResponse(
         beats, fluids, oxygen, pressures, rbs, weight
        )
    }
}

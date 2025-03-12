package com.codesroots.data.mapper.chartdata

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.chartdata.ChartData
import com.codesroots.data.models.response.chartdata.ChartDataResponse
import com.codesroots.data.models.response.chartdata.Data

class ChartDataMapper : Mapper<ChartDataResponse, ChartDataResponse> {

    override fun map(input: ChartDataResponse): ChartDataResponse = with(input) {
        ChartDataResponse(
            data = Data(
                beats = data.beats,
                chartData = ChartData(
                    latestBeats = data.chartData.latestBeats ?: emptyList(),
                    latestFluids = data.chartData.latestFluids ?: emptyList(),
                    latestOxygen = data.chartData.latestOxygen ?: emptyList(),
                    latestPressure = data.chartData.latestPressure ?: emptyList(),
                    latestRBS = data.chartData.latestRBS ?: emptyList(),
                    latestWeight = data.chartData.latestWeight ?: emptyList()
                ),
                fluids = data.fluids,
                oxygen = data.oxygen,
                pressures = data.pressures,
                rbs = data.rbs,
                weight = data.weight
            )
        )
    }
}

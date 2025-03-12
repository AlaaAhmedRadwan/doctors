package com.codesroots.doctors.ui.reportsfragment

//average:String,value:String,patientId:String
sealed interface ReportsIntent {
    data object UserMessageShown : ReportsIntent
    data class Vital(val dateFrom: String, val dateTo: String) : ReportsIntent
    data class VitalTables(val patientId:String) : ReportsIntent
    data class GetChartData(val patientId:String,val startDate:String,val endDate : String) : ReportsIntent
    data class AddPressure(val sys:String, val mean:String, val dys:String, val patientId:String) : ReportsIntent
    data class AddBeats(val average:String, val value:String,val patientId:String) : ReportsIntent
    data class AddOxygen(val value:String,  val patientId:String) : ReportsIntent
    data class AddWeight(val value:String,  val patientId:String) : ReportsIntent
    data class AddFluids(val inValue:String, val outValue:String, val balance:String, val patientId:String) : ReportsIntent
    data class AddRbs(val average:String, val value:String,val patientId:String) : ReportsIntent
}

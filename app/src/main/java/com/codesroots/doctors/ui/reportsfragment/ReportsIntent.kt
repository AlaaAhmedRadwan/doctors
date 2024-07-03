package com.codesroots.doctors.ui.reportsfragment


sealed interface ReportsIntent {
    data object UserMessageShown : ReportsIntent
    data class Vital(val dateFrom: String, val dateTo: String) : ReportsIntent
}
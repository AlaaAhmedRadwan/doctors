package com.codesroots.doctors.ui.vitalsignfragment


sealed interface VitalIntent {
    object UserMessageShown : VitalIntent
    data class Vital(val dateFrom: String, val dateTo: String) : VitalIntent
}
package com.codesroots.data.models.response.delay_reminder

data class DelayReminderResponse(
    val `data`: DelayReminder,
    val message: String,
    val status: Int
)
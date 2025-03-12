package com.codesroots.data.models.response.delay_reminder

data class DelayReminder(
    val acknowledged: Boolean,
    val matchedCount: Int,
    val modifiedCount: Int,
    val upsertedCount: Int,
    val upsertedId: Any
)
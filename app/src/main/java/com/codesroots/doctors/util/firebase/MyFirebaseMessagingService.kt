package com.codesroots.doctors.util.firebase

import android.Manifest
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage


import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.codesroots.doctors.MainActivity
import com.codesroots.doctors.R

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)



        // Handle data payload (if exists)
        if (remoteMessage.data.isNotEmpty()) {
            Log.d("FCM Data", "Message Data Payload: ${remoteMessage.data}")
            Log.d("FCM Data", "Message Notification: ${remoteMessage.notification}")

            val medicineId = remoteMessage.data["medicineid"]
            val doseTime = remoteMessage.data["dosetime"]
            val doseTimeId = remoteMessage.data["dosetimeId"]

            val title = remoteMessage.notification?.title ?: "Default Title"
            val body = remoteMessage.notification?.body ?: "Default Body"

            showNotification(title, body, medicineId, doseTime, doseTimeId)
        }
    }

    private fun showNotification(
        title: String?,
        body: String?,
        medicineId: String?,
        doseTime: String?,
        doseTimeId: String?
    ) {
        val channelId = "default_channel"
        val notificationId = System.currentTimeMillis().toInt() // Unique ID for each notification

        // Create notification channel for Android 8.0 and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Default Channel",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Default Channel for App Notifications"
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }

        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("open_fragment", "reminder_fragment") // Add this flag
            putExtra("title", title)
            putExtra("body", body)
            putExtra("medicineid", medicineId)
            putExtra("dosetime", doseTime)
            putExtra("dosetimeId", doseTimeId)
        }

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Build the notification
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.notification_ic) // Replace with your notification icon
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true) // Dismiss notification on click
            .build()

        // Check notification permission for Android 13 and above
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            Log.e("FCM Notification", "Notification permission not granted!")
            return
        }

        // Show the notification
        NotificationManagerCompat.from(this).notify(notificationId, notification)
    }
}

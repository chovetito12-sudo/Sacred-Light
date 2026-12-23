package com.example.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import java.util.Calendar

class DailyReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val isSpanish = intent.getBooleanExtra(EXTRA_IS_SPANISH, false)
        showReminderNotification(context = context, isSpanish = isSpanish, isTest = false)
    }

    companion object {
        const val CHANNEL_ID = "sacred_light_daily_reminder"
        const val NOTIFICATION_ID = 4077
        const val EXTRA_IS_SPANISH = "extra_is_spanish"

        private val englishReminders = listOf(
            "Peace be with you. Take a quiet minute for today's Gospel reflection and prayer.",
            "Holy Mother Mary gently invites you to pause, breathe, and pray with a grateful heart.",
            "Come to Me, all who are weary, and I will give you rest. (Matthew 11:28)",
            "May today bring kindness, patience, and reverence for every living creature on Earth.",
            "Saint Juan Diego says: Am I not here, who am your Mother? Open today's blessing."
        )

        private val spanishReminders = listOf(
            "La paz sea contigo. Toma un minuto de calma para la reflexión y oración de hoy.",
            "La Santísima Madre María te invita con ternura a pausar y orar con gratitud.",
            "Vengan a mí todos los que están cansados, y yo los aliviaré. (Mateo 11:28)",
            "Que hoy traiga bondad, paciencia y amor por toda la creación en la Tierra.",
            "San Juan Diego te recuerda: ¿No estoy yo aquí, que soy tu Madre? Abre tu bendición."
        )

        fun ensureChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(NotificationManager::class.java)
                val channel = NotificationChannel(
                    CHANNEL_ID,
                    "Daily Prayer Reminders",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Gentle daily devotional reflections, scripture readings, and prayer reminders."
                }
                manager?.createNotificationChannel(channel)
            }
        }

        fun showReminderNotification(
            context: Context,
            isSpanish: Boolean,
            isTest: Boolean
        ): Boolean {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) return false
            }

            ensureChannel(context)

            val launchIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                NOTIFICATION_ID,
                launchIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val dayIndex = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
            val messages = if (isSpanish) spanishReminders else englishReminders
            val body = if (isTest) {
                if (isSpanish) {
                    "Tus recordatorios diarios de oración están activos. Puedes apagarlos o cambiar la hora cuando gustes."
                } else {
                    "Your daily prayer reminders are active. You can change the time or turn them off anytime in Studio Settings."
                }
            } else {
                messages[dayIndex % messages.size]
            }

            val title = if (isSpanish) {
                if (isTest) "Luz Sagrada • Recordatorio Activo" else "Luz Sagrada • Momento de Oración"
            } else {
                if (isTest) "Sacred Light • Reminder Active" else "Sacred Light • Daily Moment of Grace"
            }

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(NotificationCompat.BigTextStyle().bigText(body))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build()

            return try {
                NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
                true
            } catch (_: SecurityException) {
                false
            }
        }
    }
}

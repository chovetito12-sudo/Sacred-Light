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
import com.example.data.offline.OfflineDailyRevolvingDevotionsData

class DailyReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        when (action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_LOCKED_BOOT_COMPLETED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED,
            Intent.ACTION_MY_PACKAGE_REPLACED -> {
                // Re-arm daily reminder automatically after reboot, clock change, or app update
                DailyReminderScheduler.rescheduleFromSavedPrefsIfEnabled(
                    context = context,
                    forceNextDay = false
                )
            }
            else -> {
                val isSpanish = intent.getBooleanExtra(EXTRA_IS_SPANISH, false)
                showReminderNotification(context = context, isSpanish = isSpanish, isTest = false)
                // Always schedule tomorrow's exact reminder immediately so it never stops firing
                DailyReminderScheduler.rescheduleFromSavedPrefsIfEnabled(
                    context = context,
                    forceNextDay = true
                )
            }
        }
    }

    companion object {
        // Fresh v2 high-importance channel ensures audible & visible delivery even if an older channel was muted
        const val CHANNEL_ID = "sacred_light_daily_reminder_v2"
        const val NOTIFICATION_ID = 4077
        const val EXTRA_IS_SPANISH = "extra_is_spanish"

        fun ensureChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(NotificationManager::class.java) ?: return
                val channel = NotificationChannel(
                    CHANNEL_ID,
                    "Daily Prayer & Devotional Reminders",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "Daily revolving prayer, devotional, and Scripture reflections from Sacred Light."
                    enableVibration(true)
                    setShowBadge(true)
                }
                manager.createNotificationChannel(channel)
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
            if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                return false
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

            val todaysDevotion = OfflineDailyRevolvingDevotionsData.entryForDayOfYear()
            val body = if (isTest) {
                if (isSpanish) {
                    "¡Tus notificaciones diarias están funcionando! Hoy: ${todaysDevotion.themeEs} — “${todaysDevotion.scriptureVerseEs}” (${todaysDevotion.scriptureRef})"
                } else {
                    "Your daily prayer notifications are working! Today: ${todaysDevotion.themeEn} — “${todaysDevotion.scriptureVerseEn}” (${todaysDevotion.scriptureRef})"
                }
            } else {
                if (isSpanish) {
                    "“${todaysDevotion.scriptureVerseEs}” (${todaysDevotion.scriptureRef}) • ${todaysDevotion.dailyPrayerEs}"
                } else {
                    "“${todaysDevotion.scriptureVerseEn}” (${todaysDevotion.scriptureRef}) • ${todaysDevotion.dailyPrayerEn}"
                }
            }

            val title = if (isSpanish) {
                if (isTest) "Luz Sagrada • Recordatorio Activo ✓"
                else "Luz Sagrada • ${todaysDevotion.themeEs}"
            } else {
                if (isTest) "Sacred Light • Daily Reminder Active ✓"
                else "Sacred Light • ${todaysDevotion.themeEn}"
            }

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification_sacred_light)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(NotificationCompat.BigTextStyle().bigText(body))
                .setCategory(NotificationCompat.CATEGORY_REMINDER)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setDefaults(NotificationCompat.DEFAULT_ALL)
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

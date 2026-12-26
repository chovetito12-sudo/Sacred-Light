package com.example.notifications

import android.Manifest
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import java.util.Calendar

/**
 * Reliable, Doze-aware, Play-compliant daily prayer notification scheduler:
 * - Persists enabled/hour/minute/language in SharedPreferences so BOOT_COMPLETED,
 *   TIME_SET, TIMEZONE_CHANGED, and app updates automatically re-arm the alarm.
 * - Uses AlarmManager.setAndAllowWhileIdle (zero restricted USE_EXACT_ALARM permission,
 *   wakes cleanly through Doze!) and DailyReminderReceiver re-schedules the next day
 *   every time it fires so reminders never silently stop or drift away.
 */
object DailyReminderScheduler {

    private const val REQUEST_CODE = 4078
    private const val PREFS_NAME = "sacred_light_daily_reminder_prefs"
    private const val KEY_ENABLED = "enabled"
    private const val KEY_HOUR = "hour"
    private const val KEY_MINUTE = "minute"
    private const val KEY_IS_SPANISH = "is_spanish"
    private const val KEY_NEXT_TRIGGER_MS = "next_trigger_ms"

    const val ACTION_DAILY_REMINDER = "com.aistudio.sacredlight.ACTION_DAILY_REMINDER"

    fun scheduleDailyReminder(
        context: Context,
        hour: Int,
        minute: Int,
        isSpanish: Boolean,
        forceNextDay: Boolean = false
    ): Long {
        val appCtx = context.applicationContext
        val safeHour = hour.coerceIn(0, 23)
        val safeMinute = minute.coerceIn(0, 59)

        DailyReminderReceiver.ensureChannel(appCtx)

        val target = computeNextTriggerCalendar(
            hour = safeHour,
            minute = safeMinute,
            forceNextDay = forceNextDay
        )

        appCtx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putBoolean(KEY_ENABLED, true)
            .putInt(KEY_HOUR, safeHour)
            .putInt(KEY_MINUTE, safeMinute)
            .putBoolean(KEY_IS_SPANISH, isSpanish)
            .putLong(KEY_NEXT_TRIGGER_MS, target.timeInMillis)
            .apply()

        val alarmManager = appCtx.getSystemService(Context.ALARM_SERVICE) as? AlarmManager
            ?: return target.timeInMillis
        val pendingIntent = buildPendingIntent(appCtx, isSpanish)

        alarmManager.cancel(pendingIntent)

        // setAndAllowWhileIdle wakes through Doze mode WITHOUT requiring restricted USE_EXACT_ALARM
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                target.timeInMillis,
                pendingIntent
            )
        } else {
            alarmManager.set(
                AlarmManager.RTC_WAKEUP,
                target.timeInMillis,
                pendingIntent
            )
        }

        return target.timeInMillis
    }

    fun rescheduleFromSavedPrefsIfEnabled(
        context: Context,
        forceNextDay: Boolean = false
    ): Boolean {
        val appCtx = context.applicationContext
        val prefs = appCtx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        if (!prefs.getBoolean(KEY_ENABLED, false)) return false
        val hour = prefs.getInt(KEY_HOUR, 8)
        val minute = prefs.getInt(KEY_MINUTE, 0)
        val isSpanish = prefs.getBoolean(KEY_IS_SPANISH, false)
        scheduleDailyReminder(
            context = appCtx,
            hour = hour,
            minute = minute,
            isSpanish = isSpanish,
            forceNextDay = forceNextDay
        )
        return true
    }

    fun cancelDailyReminder(context: Context) {
        val appCtx = context.applicationContext
        appCtx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putBoolean(KEY_ENABLED, false)
            .remove(KEY_NEXT_TRIGGER_MS)
            .apply()
        val alarmManager = appCtx.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val pendingIntent = buildPendingIntent(appCtx, isSpanish = false)
        alarmManager.cancel(pendingIntent)
        pendingIntent.cancel()
    }

    fun computeNextTriggerCalendar(
        hour: Int,
        minute: Int,
        nowMillis: Long = System.currentTimeMillis(),
        forceNextDay: Boolean = false
    ): Calendar {
        return Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.HOUR_OF_DAY, hour.coerceIn(0, 23))
            set(Calendar.MINUTE, minute.coerceIn(0, 59))
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (forceNextDay || timeInMillis <= nowMillis + 15_000L) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }
    }

    fun areNotificationsReady(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) return false
        }
        return NotificationManagerCompat.from(context).areNotificationsEnabled()
    }

    fun openAppNotificationSettings(context: Context) {
        val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
            }
        } else {
            Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = android.net.Uri.fromParts("package", context.packageName, null)
            }
        }.apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
    }

    private fun buildPendingIntent(context: Context, isSpanish: Boolean): PendingIntent {
        val intent = Intent(context, DailyReminderReceiver::class.java).apply {
            action = ACTION_DAILY_REMINDER
            putExtra(DailyReminderReceiver.EXTRA_IS_SPANISH, isSpanish)
        }
        return PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun formatReminderTime(hour: Int, minute: Int, isSpanish: Boolean): String {
        val h12 = when {
            hour == 0 -> 12
            hour > 12 -> hour - 12
            else -> hour
        }
        val suffix = if (hour < 12) {
            if (isSpanish) "a. m." else "AM"
        } else {
            if (isSpanish) "p. m." else "PM"
        }
        val minText = minute.toString().padStart(2, '0')
        return "$h12:$minText $suffix"
    }
}

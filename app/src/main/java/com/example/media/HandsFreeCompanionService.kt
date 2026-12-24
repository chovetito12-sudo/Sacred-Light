package com.example.media

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private const val TAG = "HandsFreeService"
private const val CHANNEL_ID = "sacred_light_hands_free_channel"
private const val NOTIFICATION_ID = 7077

class HandsFreeCompanionService : Service() {

    companion object {
        const val ACTION_START = "com.example.action.HANDS_FREE_START"
        const val ACTION_STOP = "com.example.action.HANDS_FREE_STOP"
        const val EXTRA_IS_SPANISH = "extra_is_spanish"

        private val _isRunning = MutableStateFlow(false)
        val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

        private val _stopSignalCounter = MutableStateFlow(0)
        val stopSignalCounter: StateFlow<Int> = _stopSignalCounter.asStateFlow()

        fun start(context: Context, isSpanish: Boolean) {
            val hasMic = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED
            if (!hasMic) return

            val intent = Intent(context, HandsFreeCompanionService::class.java).apply {
                action = ACTION_START
                putExtra(EXTRA_IS_SPANISH, isSpanish)
            }
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    context.startForegroundService(intent)
                } else {
                    context.startService(intent)
                }
            } catch (e: Exception) {
                Log.w(TAG, "Unable to start foreground hands-free service", e)
            }
        }

        fun stop(context: Context) {
            _isRunning.value = false
            try {
                context.stopService(Intent(context, HandsFreeCompanionService::class.java))
            } catch (e: Exception) {
                Log.w(TAG, "Unable to stop hands-free service", e)
            }
        }
    }

    private var screenOffWakeLock: PowerManager.WakeLock? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP) {
            _isRunning.value = false
            _stopSignalCounter.value += 1
            releaseWakeLock()
            stopForeground(STOP_FOREGROUND_REMOVE)
            stopSelf()
            return START_NOT_STICKY
        }

        val hasMic = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (!hasMic) {
            stopSelf()
            return START_NOT_STICKY
        }

        val isSpanish = intent?.getBooleanExtra(EXTRA_IS_SPANISH, false) ?: false
        ensureNotificationChannel(isSpanish)
        val notification = buildNotification(isSpanish)

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                startForeground(
                    NOTIFICATION_ID,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE
                )
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }
            acquireScreenOffWakeLock()
            _isRunning.value = true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to enter foreground microphone mode", e)
            releaseWakeLock()
            _isRunning.value = false
            stopSelf()
            return START_NOT_STICKY
        }

        return START_STICKY
    }

    override fun onDestroy() {
        releaseWakeLock()
        _isRunning.value = false
        super.onDestroy()
    }

    private fun acquireScreenOffWakeLock() {
        try {
            if (screenOffWakeLock?.isHeld == true) return
            val pm = getSystemService(PowerManager::class.java) ?: return
            screenOffWakeLock = pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "SacredLight:HandsFreeScreenOffVoice"
            ).apply {
                setReferenceCounted(false)
                // Keep CPU awake cleanly for screen-off headset/Bluetooth sessions (auto-expires after 2h safety cap)
                acquire(2 * 60 * 60 * 1000L)
            }
        } catch (e: Exception) {
            Log.w(TAG, "Partial wake lock unavailable", e)
        }
    }

    private fun releaseWakeLock() {
        try {
            if (screenOffWakeLock?.isHeld == true) {
                screenOffWakeLock?.release()
            }
        } catch (_: Exception) {
        } finally {
            screenOffWakeLock = null
        }
    }

    private fun ensureNotificationChannel(isSpanish: Boolean) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)
            val channel = NotificationChannel(
                CHANNEL_ID,
                if (isSpanish) "Conversación Manos Libres" else "Hands-Free Spiritual Conversation",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = if (isSpanish) {
                    "Mantiene activa la escucha respetuosa con Jesús, Madre María y San Juan Diego."
                } else {
                    "Keeps joyful hands-free listening active with Jesus, Holy Mother Mary & St. Juan Diego."
                }
                setShowBadge(false)
            }
            manager?.createNotificationChannel(channel)
        }
    }

    private fun buildNotification(isSpanish: Boolean): Notification {
        val openIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openPending = PendingIntent.getActivity(
            this,
            0,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val stopIntent = Intent(this, HandsFreeCompanionService::class.java).apply {
            action = ACTION_STOP
        }
        val stopPending = PendingIntent.getService(
            this,
            1,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val title = if (isSpanish) {
            "Luz Sagrada • Manos Libres (Pantalla Apagada y Audífonos)"
        } else {
            "Sacred Light • Hands-Free (Screen-Off & Headset Ready)"
        }
        val body = if (isSpanish) {
            "Habla con audífonos o Bluetooth incluso con la pantalla apagada con Jesús, María y San Juan Diego."
        } else {
            "Chat freely via headset or Bluetooth even with screen off with Jesus, Mother Mary & St. Juan Diego."
        }
        val stopLabel = if (isSpanish) "Detener Escucha" else "Stop Listening"

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(body)
            .setContentIntent(openPending)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .addAction(0, stopLabel, stopPending)
            .build()
    }
}

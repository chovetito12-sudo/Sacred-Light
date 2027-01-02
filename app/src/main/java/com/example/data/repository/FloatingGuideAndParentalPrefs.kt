package com.example.data.repository

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Calendar

data class FloatingGuideAndParentalState(
    val floatingGuideEnabled: Boolean = true,
    val floatingGuidePinned: Boolean = false,
    val selectedMainGuideId: String = "angel-mary",
    val selectedKidsCherubId: String = "cherub-charlie",
    val disabledExtendedLiaisons: Set<String> = emptySet(),
    val parentalPin: String = "",
    val parentalLockEnabled: Boolean = false,
    val dailyScreenLimitMinutes: Int = 60,
    val screenLimitEnabled: Boolean = false,
    val bedtimeQuietHoursEnabled: Boolean = false,
    val bedtimeStartHour: Int = 20,
    val bedtimeEndHour: Int = 7,
    val activeKidsPersonaId: String? = null
) {
    val hasParentalPin: Boolean
        get() = parentalPin.length == 4

    fun isInBedtimeQuietHours(nowHour: Int = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)): Boolean {
        if (!bedtimeQuietHoursEnabled) return false
        return if (bedtimeStartHour > bedtimeEndHour) {
            nowHour >= bedtimeStartHour || nowHour < bedtimeEndHour
        } else {
            nowHour in bedtimeStartHour until bedtimeEndHour
        }
    }

    fun isExtendedLiaisonEnabled(liaisonId: String): Boolean =
        liaisonId !in disabledExtendedLiaisons
}

/**
 * Reactive offline persistence store for:
 * - Active Floating Guardian Angels (Mary / Sarah) & Kids Cherubims (Charlie / Mike)
 * - Individual 30+ Section Liaison visibility toggles
 * - Parental Controls (4-digit PIN lock, daily screen-time limit, bedtime quiet hours)
 */
object FloatingGuideAndParentalStore {
    private const val PREFS_NAME = "sacred_light_v37_guides_parental"
    private const val KEY_GUIDE_ENABLED = "floating_guide_enabled"
    private const val KEY_GUIDE_PINNED = "floating_guide_pinned"
    private const val KEY_MAIN_GUIDE = "selected_main_guide_id"
    private const val KEY_KIDS_CHERUB = "selected_kids_cherub_id"
    private const val KEY_DISABLED_LIAISONS = "disabled_extended_liaisons"
    private const val KEY_PARENTAL_PIN = "parental_pin"
    private const val KEY_PARENTAL_LOCK = "parental_lock_enabled"
    private const val KEY_SCREEN_LIMIT_MIN = "daily_screen_limit_min"
    private const val KEY_SCREEN_LIMIT_ON = "screen_limit_enabled"
    private const val KEY_BEDTIME_ON = "bedtime_quiet_hours_on"
    private const val KEY_BEDTIME_START = "bedtime_start_hour"
    private const val KEY_BEDTIME_END = "bedtime_end_hour"

    private val _state = MutableStateFlow(FloatingGuideAndParentalState())
    val state: StateFlow<FloatingGuideAndParentalState> = _state.asStateFlow()

    @Volatile
    private var loaded = false

    fun load(context: Context): FloatingGuideAndParentalState {
        if (loaded) return _state.value
        val sp = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val restored = FloatingGuideAndParentalState(
            floatingGuideEnabled = sp.getBoolean(KEY_GUIDE_ENABLED, true),
            floatingGuidePinned = sp.getBoolean(KEY_GUIDE_PINNED, false),
            selectedMainGuideId = sp.getString(KEY_MAIN_GUIDE, "angel-mary") ?: "angel-mary",
            selectedKidsCherubId = sp.getString(KEY_KIDS_CHERUB, "cherub-charlie") ?: "cherub-charlie",
            disabledExtendedLiaisons = sp.getStringSet(KEY_DISABLED_LIAISONS, emptySet())?.toSet() ?: emptySet(),
            parentalPin = sp.getString(KEY_PARENTAL_PIN, "") ?: "",
            parentalLockEnabled = sp.getBoolean(KEY_PARENTAL_LOCK, false),
            dailyScreenLimitMinutes = sp.getInt(KEY_SCREEN_LIMIT_MIN, 60).coerceIn(15, 240),
            screenLimitEnabled = sp.getBoolean(KEY_SCREEN_LIMIT_ON, false),
            bedtimeQuietHoursEnabled = sp.getBoolean(KEY_BEDTIME_ON, false),
            bedtimeStartHour = sp.getInt(KEY_BEDTIME_START, 20).coerceIn(0, 23),
            bedtimeEndHour = sp.getInt(KEY_BEDTIME_END, 7).coerceIn(0, 23)
        )
        _state.value = restored
        loaded = true
        return restored
    }

    private fun update(context: Context, transform: (FloatingGuideAndParentalState) -> FloatingGuideAndParentalState) {
        val next = transform(_state.value)
        _state.value = next
        val sp = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        sp.edit()
            .putBoolean(KEY_GUIDE_ENABLED, next.floatingGuideEnabled)
            .putBoolean(KEY_GUIDE_PINNED, next.floatingGuidePinned)
            .putString(KEY_MAIN_GUIDE, next.selectedMainGuideId)
            .putString(KEY_KIDS_CHERUB, next.selectedKidsCherubId)
            .putStringSet(KEY_DISABLED_LIAISONS, next.disabledExtendedLiaisons)
            .putString(KEY_PARENTAL_PIN, next.parentalPin)
            .putBoolean(KEY_PARENTAL_LOCK, next.parentalLockEnabled)
            .putInt(KEY_SCREEN_LIMIT_MIN, next.dailyScreenLimitMinutes)
            .putBoolean(KEY_SCREEN_LIMIT_ON, next.screenLimitEnabled)
            .putBoolean(KEY_BEDTIME_ON, next.bedtimeQuietHoursEnabled)
            .putInt(KEY_BEDTIME_START, next.bedtimeStartHour)
            .putInt(KEY_BEDTIME_END, next.bedtimeEndHour)
            .apply()
    }

    fun setFloatingGuideEnabled(context: Context, enabled: Boolean) =
        update(context) { it.copy(floatingGuideEnabled = enabled) }

    fun setFloatingGuidePinned(context: Context, pinned: Boolean) =
        update(context) { it.copy(floatingGuidePinned = pinned) }

    fun setMainGuide(context: Context, guideId: String) =
        update(context) { it.copy(selectedMainGuideId = guideId) }

    fun setKidsCherub(context: Context, cherubId: String) =
        update(context) { it.copy(selectedKidsCherubId = cherubId) }

    fun toggleExtendedLiaison(context: Context, liaisonId: String, enabled: Boolean) =
        update(context) { cur ->
            val next = if (enabled) cur.disabledExtendedLiaisons - liaisonId else cur.disabledExtendedLiaisons + liaisonId
            cur.copy(disabledExtendedLiaisons = next)
        }

    fun setParentalPin(context: Context, pin: String) =
        update(context) { it.copy(parentalPin = pin.take(4), parentalLockEnabled = pin.length == 4) }

    fun setParentalLockEnabled(context: Context, enabled: Boolean) =
        update(context) { it.copy(parentalLockEnabled = enabled && it.parentalPin.length == 4) }

    fun setScreenLimit(context: Context, enabled: Boolean, minutes: Int) =
        update(context) { it.copy(screenLimitEnabled = enabled, dailyScreenLimitMinutes = minutes.coerceIn(15, 240)) }

    fun setBedtimeQuietHours(context: Context, enabled: Boolean, startHour: Int, endHour: Int) =
        update(context) {
            it.copy(
                bedtimeQuietHoursEnabled = enabled,
                bedtimeStartHour = startHour.coerceIn(0, 23),
                bedtimeEndHour = endHour.coerceIn(0, 23)
            )
        }

    fun verifyPin(candidate: String): Boolean =
        _state.value.parentalPin.isEmpty() || _state.value.parentalPin == candidate
}

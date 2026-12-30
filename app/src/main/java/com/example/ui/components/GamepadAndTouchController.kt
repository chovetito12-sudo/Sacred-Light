package com.example.ui.components

import android.content.Context
import android.hardware.input.InputManager
import android.view.InputDevice
import android.view.KeyEvent as AndroidKeyEvent
import android.view.MotionEvent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.abs

/**
 * Snapshot of merged multi-gamepad (up to 4 simultaneous Bluetooth/USB/HID controllers)
 * and universal on-screen touchscreen D-Pad + ABXY inputs.
 */
@Stable
class ArcadeControllerState {
    var left by mutableStateOf(false)
    var right by mutableStateOf(false)
    var up by mutableStateOf(false)
    var down by mutableStateOf(false)
    var buttonA by mutableStateOf(false)
    var buttonB by mutableStateOf(false)
    var buttonX by mutableStateOf(false)
    var buttonY by mutableStateOf(false)

    // Individual pulse callbacks for crisp rhythm/jump/shoot actions
    var onPressA: (() -> Unit)? = null
    var onPressB: (() -> Unit)? = null
    var onPressX: (() -> Unit)? = null
    var onPressY: (() -> Unit)? = null
    var onPressLane: ((Int) -> Unit)? = null

    var connectedGamepadNames by mutableStateOf<List<String>>(emptyList())

    // Track per-device pressed state so up to 4 simultaneous gamepads OR cleanly together
    private val deviceLeft = mutableSetOf<Int>()
    private val deviceRight = mutableSetOf<Int>()
    private val deviceUp = mutableSetOf<Int>()
    private val deviceDown = mutableSetOf<Int>()
    private val deviceA = mutableSetOf<Int>()
    private val deviceB = mutableSetOf<Int>()
    private val deviceX = mutableSetOf<Int>()
    private val deviceY = mutableSetOf<Int>()

    private fun syncFlags() {
        left = deviceLeft.isNotEmpty()
        right = deviceRight.isNotEmpty()
        up = deviceUp.isNotEmpty()
        down = deviceDown.isNotEmpty()
        buttonA = deviceA.isNotEmpty()
        buttonB = deviceB.isNotEmpty()
        buttonX = deviceX.isNotEmpty()
        buttonY = deviceY.isNotEmpty()
    }

    fun setTouchInput(
        slot: String,
        pressed: Boolean
    ) {
        val touchId = -99
        when (slot) {
            "left" -> {
                if (pressed) {
                    if (deviceLeft.add(touchId)) onPressLane?.invoke(0)
                } else deviceLeft.remove(touchId)
            }
            "right" -> {
                if (pressed) {
                    if (deviceRight.add(touchId)) onPressLane?.invoke(3)
                } else deviceRight.remove(touchId)
            }
            "up" -> {
                if (pressed) {
                    if (deviceUp.add(touchId)) onPressLane?.invoke(2)
                } else deviceUp.remove(touchId)
            }
            "down" -> {
                if (pressed) {
                    if (deviceDown.add(touchId)) onPressLane?.invoke(1)
                } else deviceDown.remove(touchId)
            }
            "a" -> {
                if (pressed) {
                    if (deviceA.add(touchId)) {
                        onPressA?.invoke()
                        onPressLane?.invoke(3)
                    }
                } else deviceA.remove(touchId)
            }
            "b" -> {
                if (pressed) {
                    if (deviceB.add(touchId)) {
                        onPressB?.invoke()
                        onPressLane?.invoke(2)
                    }
                } else deviceB.remove(touchId)
            }
            "x" -> {
                if (pressed) {
                    if (deviceX.add(touchId)) {
                        onPressX?.invoke()
                        onPressLane?.invoke(1)
                    }
                } else deviceX.remove(touchId)
            }
            "y" -> {
                if (pressed) {
                    if (deviceY.add(touchId)) {
                        onPressY?.invoke()
                        onPressLane?.invoke(0)
                    }
                } else deviceY.remove(touchId)
            }
        }
        syncFlags()
    }

    fun handleAndroidKeyEvent(event: AndroidKeyEvent): Boolean {
        val devId = event.deviceId
        val isDown = event.action == AndroidKeyEvent.ACTION_DOWN
        val isUp = event.action == AndroidKeyEvent.ACTION_UP
        if (!isDown && !isUp) return false

        when (event.keyCode) {
            AndroidKeyEvent.KEYCODE_DPAD_LEFT, AndroidKeyEvent.KEYCODE_A -> {
                if (isDown) {
                    if (deviceLeft.add(devId)) onPressLane?.invoke(0)
                } else deviceLeft.remove(devId)
            }
            AndroidKeyEvent.KEYCODE_DPAD_RIGHT, AndroidKeyEvent.KEYCODE_D -> {
                if (isDown) {
                    if (deviceRight.add(devId)) onPressLane?.invoke(3)
                } else deviceRight.remove(devId)
            }
            AndroidKeyEvent.KEYCODE_DPAD_UP, AndroidKeyEvent.KEYCODE_W -> {
                if (isDown) {
                    if (deviceUp.add(devId)) onPressLane?.invoke(2)
                } else deviceUp.remove(devId)
            }
            AndroidKeyEvent.KEYCODE_DPAD_DOWN, AndroidKeyEvent.KEYCODE_S -> {
                if (isDown) {
                    if (deviceDown.add(devId)) onPressLane?.invoke(1)
                } else deviceDown.remove(devId)
            }
            AndroidKeyEvent.KEYCODE_BUTTON_A,
            AndroidKeyEvent.KEYCODE_SPACE,
            AndroidKeyEvent.KEYCODE_ENTER,
            AndroidKeyEvent.KEYCODE_DPAD_CENTER -> {
                if (isDown) {
                    if (deviceA.add(devId)) {
                        onPressA?.invoke()
                        onPressLane?.invoke(3)
                    }
                } else deviceA.remove(devId)
            }
            AndroidKeyEvent.KEYCODE_BUTTON_B, AndroidKeyEvent.KEYCODE_BUTTON_R1 -> {
                if (isDown) {
                    if (deviceB.add(devId)) {
                        onPressB?.invoke()
                        onPressLane?.invoke(2)
                    }
                } else deviceB.remove(devId)
            }
            AndroidKeyEvent.KEYCODE_BUTTON_X, AndroidKeyEvent.KEYCODE_BUTTON_L1 -> {
                if (isDown) {
                    if (deviceX.add(devId)) {
                        onPressX?.invoke()
                        onPressLane?.invoke(1)
                    }
                } else deviceX.remove(devId)
            }
            AndroidKeyEvent.KEYCODE_BUTTON_Y -> {
                if (isDown) {
                    if (deviceY.add(devId)) {
                        onPressY?.invoke()
                        onPressLane?.invoke(0)
                    }
                } else deviceY.remove(devId)
            }
            else -> return false
        }
        syncFlags()
        return true
    }

    fun handleGenericMotionEvent(event: MotionEvent): Boolean {
        val isJoystick = (event.source and InputDevice.SOURCE_JOYSTICK) == InputDevice.SOURCE_JOYSTICK ||
            (event.source and InputDevice.SOURCE_GAMEPAD) == InputDevice.SOURCE_GAMEPAD
        if (!isJoystick || event.action != MotionEvent.ACTION_MOVE) return false

        val devId = event.deviceId + 10000
        val axisX = event.getAxisValue(MotionEvent.AXIS_X)
        val hatX = event.getAxisValue(MotionEvent.AXIS_HAT_X)
        val x = if (abs(hatX) > abs(axisX)) hatX else axisX

        val axisY = event.getAxisValue(MotionEvent.AXIS_Y)
        val hatY = event.getAxisValue(MotionEvent.AXIS_HAT_Y)
        val y = if (abs(hatY) > abs(axisY)) hatY else axisY

        val deadzone = 0.28f
        if (x < -deadzone) deviceLeft.add(devId) else deviceLeft.remove(devId)
        if (x > deadzone) deviceRight.add(devId) else deviceRight.remove(devId)
        if (y < -deadzone) deviceUp.add(devId) else deviceUp.remove(devId)
        if (y > deadzone) deviceDown.add(devId) else deviceDown.remove(devId)
        syncFlags()
        return true
    }

    fun resetAll() {
        deviceLeft.clear()
        deviceRight.clear()
        deviceUp.clear()
        deviceDown.clear()
        deviceA.clear()
        deviceB.clear()
        deviceX.clear()
        deviceY.clear()
        syncFlags()
    }
}

/**
 * Discovers up to 4 simultaneous Android Bluetooth/USB/Xbox/PlayStation/Switch/Backbone/Kishi
 * gamepads via InputManager & InputDevice, and registers live connect/disconnect & joystick listeners.
 */
@Composable
fun rememberMultiGamepadController(): ArcadeControllerState {
    val context = LocalContext.current
    val view = LocalView.current
    val state = remember { ArcadeControllerState() }

    fun scanGamepads(): List<String> {
        val names = mutableListOf<String>()
        val ids = InputDevice.getDeviceIds()
        for (id in ids) {
            val dev = InputDevice.getDevice(id) ?: continue
            val sources = dev.sources
            val isPad = (sources and InputDevice.SOURCE_GAMEPAD) == InputDevice.SOURCE_GAMEPAD ||
                (sources and InputDevice.SOURCE_JOYSTICK) == InputDevice.SOURCE_JOYSTICK
            if (isPad && !dev.isVirtual) {
                names.add(dev.name.ifBlank { "Gamepad #${names.size + 1}" })
                if (names.size >= 4) break
            }
        }
        return names
    }

    DisposableEffect(context, view) {
        state.connectedGamepadNames = scanGamepads()
        val inputManager = context.getSystemService(Context.INPUT_SERVICE) as? InputManager
        val listener = object : InputManager.InputDeviceListener {
            override fun onInputDeviceAdded(deviceId: Int) {
                state.connectedGamepadNames = scanGamepads()
            }
            override fun onInputDeviceRemoved(deviceId: Int) {
                state.connectedGamepadNames = scanGamepads()
            }
            override fun onInputDeviceChanged(deviceId: Int) {
                state.connectedGamepadNames = scanGamepads()
            }
        }
        inputManager?.registerInputDeviceListener(listener, null)

        val prevMotionListener = view.rootView
        prevMotionListener.setOnGenericMotionListener { _, event ->
            state.handleGenericMotionEvent(event)
        }

        onDispose {
            inputManager?.unregisterInputDeviceListener(listener)
            prevMotionListener.setOnGenericMotionListener(null)
            state.resetAll()
        }
    }

    return state
}

fun Modifier.bindArcadeHardwareGamepad(controller: ArcadeControllerState): Modifier =
    this.onPreviewKeyEvent { keyEvent: KeyEvent ->
        controller.handleAndroidKeyEvent(keyEvent.nativeKeyEvent)
    }

/**
 * Universal On-Screen Touchscreen D-Pad + ABXY Arcade Controller overlay with >= 48dp accessible
 * touch targets and live Multi-Gamepad (1–4 Bluetooth/USB controllers) indicator pill.
 */
@Composable
fun UniversalTouchGamepadOverlay(
    controller: ArcadeControllerState,
    isEs: Boolean,
    aLabel: String = "A",
    bLabel: String = "B",
    xLabel: String = "X",
    yLabel: String = "Y",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Connected Hardware Gamepad Status Pill (supports up to 4 simultaneous gamepads)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val count = controller.connectedGamepadNames.size
            Surface(
                shape = RoundedCornerShape(50),
                color = if (count > 0) Color(0xFF1B5E20).copy(alpha = 0.85f) else Color(0xAA0F172A),
                border = BorderStroke(1.dp, if (count > 0) Color(0xFF81C784) else Color(0x55FFFFFF))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SportsEsports,
                        contentDescription = null,
                        tint = if (count > 0) Color(0xFFA5D6A7) else Color(0xFFFFE082),
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = if (count > 0) {
                            if (isEs) "$count Mando(s) Conectado(s) • ${controller.connectedGamepadNames.first().take(18)}"
                            else "$count Gamepad(s) Connected • ${controller.connectedGamepadNames.first().take(18)}"
                        } else {
                            if (isEs) "Táctil D-Pad + ABXY • Listo para 1–4 Mandos BT/USB"
                            else "Touch D-Pad + ABXY • 1–4 BT/USB Gamepads Ready"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // Left D-Pad + Right ABXY buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // D-Pad Cluster (each button 48dp for Material 3 accessibility)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                HoldableDpadButton(
                    icon = Icons.Rounded.KeyboardArrowUp,
                    label = if (isEs) "Arriba" else "Up",
                    isActive = controller.up,
                    testTag = "touch_dpad_up",
                    onPressedChange = { controller.setTouchInput("up", it) }
                )
                Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
                    HoldableDpadButton(
                        icon = Icons.Rounded.KeyboardArrowLeft,
                        label = if (isEs) "Izquierda" else "Left",
                        isActive = controller.left,
                        testTag = "touch_dpad_left",
                        onPressedChange = { controller.setTouchInput("left", it) }
                    )
                    HoldableDpadButton(
                        icon = Icons.Rounded.KeyboardArrowRight,
                        label = if (isEs) "Derecha" else "Right",
                        isActive = controller.right,
                        testTag = "touch_dpad_right",
                        onPressedChange = { controller.setTouchInput("right", it) }
                    )
                }
                HoldableDpadButton(
                    icon = Icons.Rounded.KeyboardArrowDown,
                    label = if (isEs) "Abajo" else "Down",
                    isActive = controller.down,
                    testTag = "touch_dpad_down",
                    onPressedChange = { controller.setTouchInput("down", it) }
                )
            }

            // ABXY Diamond Cluster
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                HoldableActionButton(
                    letter = yLabel,
                    color = Color(0xFFF59E0B),
                    isActive = controller.buttonY,
                    testTag = "touch_btn_y",
                    onPressedChange = { controller.setTouchInput("y", it) }
                )
                Row(horizontalArrangement = Arrangement.spacedBy(28.dp)) {
                    HoldableActionButton(
                        letter = xLabel,
                        color = Color(0xFF3B82F6),
                        isActive = controller.buttonX,
                        testTag = "touch_btn_x",
                        onPressedChange = { controller.setTouchInput("x", it) }
                    )
                    HoldableActionButton(
                        letter = bLabel,
                        color = Color(0xFFEF4444),
                        isActive = controller.buttonB,
                        testTag = "touch_btn_b",
                        onPressedChange = { controller.setTouchInput("b", it) }
                    )
                }
                HoldableActionButton(
                    letter = aLabel,
                    color = Color(0xFF10B981),
                    isActive = controller.buttonA,
                    testTag = "touch_btn_a",
                    onPressedChange = { controller.setTouchInput("a", it) }
                )
            }
        }
    }
}

@Composable
private fun HoldableDpadButton(
    icon: ImageVector,
    label: String,
    isActive: Boolean,
    testTag: String,
    onPressedChange: (Boolean) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (isActive) Color(0xFFFFD54F) else Color(0xCC1E293B),
        border = BorderStroke(1.5.dp, if (isActive) Color.White else Color(0x88FFFFFF)),
        modifier = Modifier
            .size(48.dp)
            .semantics { contentDescription = label }
            .testTag(testTag)
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    onPressedChange(true)
                    waitForUpOrCancellation()
                    onPressedChange(false)
                }
            }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (isActive) Color(0xFF1E293B) else Color.White,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun HoldableActionButton(
    letter: String,
    color: Color,
    isActive: Boolean,
    testTag: String,
    onPressedChange: (Boolean) -> Unit
) {
    Surface(
        shape = CircleShape,
        color = if (isActive) Color.White else color.copy(alpha = 0.88f),
        border = BorderStroke(2.dp, Color.White),
        modifier = Modifier
            .size(48.dp)
            .semantics { contentDescription = "Button $letter" }
            .testTag(testTag)
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    onPressedChange(true)
                    waitForUpOrCancellation()
                    onPressedChange(false)
                }
            }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = letter,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = if (isActive) color else Color.White
            )
        }
    }
}

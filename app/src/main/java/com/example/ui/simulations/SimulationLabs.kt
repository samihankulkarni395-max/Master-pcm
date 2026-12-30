package com.example.ui.simulations

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.SimulationType
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentCyan
import com.example.ui.theme.AccentRose
import com.example.ui.theme.ChemistryGlow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAnimationsEnabled
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.MathsGlow
import com.example.ui.theme.PhysicsGlow
import com.example.ui.theme.PhysicsPrimary
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

@Composable
fun InteractiveSimulationCard(
    simulation: SimulationType,
    modifier: Modifier = Modifier,
) {
    val isDark = LocalIsDarkTheme.current
    val accent = if (isDark) simulation.subject.accentDark else simulation.subject.accentLight

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = simulation.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = simulation.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))

            when (simulation) {
                SimulationType.PROJECTILE -> ProjectileSimulation(accent)
                SimulationType.INCLINED_PLANE -> InclinedPlaneSimulation(accent)
                SimulationType.CIRCULAR_MOTION -> CircularMotionSimulation(accent)
                SimulationType.BUOYANCY -> BuoyancySimulation(accent)
                SimulationType.THERMODYNAMICS_PV -> ThermoPvSimulation(accent)
                SimulationType.SHM_WAVE -> ShmWaveSimulation(accent)
                SimulationType.VECTOR_ADDITION -> VectorAdditionSimulation(accent)
                SimulationType.BOHR_ATOM -> BohrAtomSimulation(accent)
                SimulationType.EQUILIBRIUM -> EquilibriumSimulation(accent)
                SimulationType.UNIT_CIRCLE -> UnitCircleSimulation(accent)
                SimulationType.CONIC_SECTIONS -> ConicSectionsSimulation(accent)
                SimulationType.QUADRATIC_DERIVATIVE -> QuadraticDerivativeSimulation(accent)
            }
        }
    }
}

@Composable
internal fun SimControlRow(
    isPlaying: Boolean,
    speed: Float,
    onTogglePlay: () -> Unit,
    onReset: () -> Unit,
    onCycleSpeed: () -> Unit,
    accent: Color,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        IconButton(
            onClick = onTogglePlay,
            modifier = Modifier.testTag("sim_play_pause_button")
        ) {
            Icon(
                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                contentDescription = if (isPlaying) "Pause simulation" else "Play simulation",
                tint = accent
            )
        }
        IconButton(
            onClick = onReset,
            modifier = Modifier.testTag("sim_reset_button")
        ) {
            Icon(
                imageVector = Icons.Filled.Refresh,
                contentDescription = "Restart simulation",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        FilterChip(
            selected = speed != 1f,
            onClick = onCycleSpeed,
            label = {
                Text(
                    "${if (speed == 0.5f) "0.5×" else if (speed == 1f) "1.0×" else "2.0×"}",
                    style = MaterialTheme.typography.labelMedium
                )
            }
        )
    }
}

@Composable
internal fun SimSlider(
    label: String,
    valueText: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    accent: Color,
    onValueChange: (Float) -> Unit,
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                valueText,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = accent
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = range,
            colors = SliderDefaults.colors(
                thumbColor = accent,
                activeTrackColor = accent,
                inactiveTrackColor = accent.copy(alpha = 0.2f)
            )
        )
    }
}

@Composable
internal fun SimReadoutPill(label: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = color)
    }
}

@Composable
private fun ProjectileSimulation(accent: Color) {
    val animEnabled = LocalAnimationsEnabled.current
    var speed0 by remember { mutableFloatStateOf(22f) }
    var angleDeg by remember { mutableFloatStateOf(45f) }
    var gravity by remember { mutableFloatStateOf(9.8f) }
    var isPlaying by remember { mutableStateOf(animEnabled) }
    var simSpeed by remember { mutableFloatStateOf(1f) }
    var t by remember { mutableFloatStateOf(0f) }

    val rad = angleDeg * PI.toFloat() / 180f
    val vx = speed0 * cos(rad)
    val vy0 = speed0 * sin(rad)
    val tFlight = (2f * vy0 / gravity).coerceAtLeast(0.1f)
    val maxH = (vy0 * vy0) / (2f * gravity)
    val range = (speed0 * speed0 * sin(2f * rad)) / gravity

    LaunchedEffect(isPlaying, simSpeed, tFlight) {
        while (isPlaying) {
            delay(32L)
            t += 0.032f * simSpeed
            if (t > tFlight) t = 0f
        }
    }

    val canvasBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(canvasBg)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            val w = size.width
            val h = size.height
            val scaleX = w / (maxOf(range, 30f) * 1.1f)
            val scaleY = (h - 14f) / (maxOf(maxH, 12f) * 1.2f)
            val scale = minOf(scaleX, scaleY)

            // Ground axis
            drawLine(gridColor, Offset(0f, h), Offset(w, h), strokeWidth = 2f)
            for (i in 1..4) {
                val gy = h - (h / 5f) * i
                drawLine(gridColor.copy(alpha = 0.2f), Offset(0f, gy), Offset(w, gy), strokeWidth = 1f)
            }

            // Parabolic curve
            val path = Path()
            val steps = 48
            for (i in 0..steps) {
                val ti = (tFlight * i) / steps
                val px = vx * ti * scale
                val py = h - (vy0 * ti - 0.5f * gravity * ti * ti) * scale
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            drawPath(
                path = path,
                color = accent.copy(alpha = 0.45f),
                style = Stroke(width = 3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
            )

            // Active ball position
            val curT = t.coerceIn(0f, tFlight)
            val bx = vx * curT * scale
            val by = h - (vy0 * curT - 0.5f * gravity * curT * curT).coerceAtLeast(0f) * scale
            val vy = vy0 - gravity * curT

            // Velocity vectors
            drawLine(AccentCyan, Offset(bx, by), Offset(bx + vx * 1.6f, by), strokeWidth = 3f, cap = StrokeCap.Round)
            drawLine(AccentAmber, Offset(bx, by), Offset(bx, by - vy * 1.6f), strokeWidth = 3f, cap = StrokeCap.Round)
            drawCircle(accent, radius = 9f, center = Offset(bx, by))
            drawCircle(Color.White, radius = 3.5f, center = Offset(bx, by))
        }
    }
    Spacer(modifier = Modifier.height(10.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("Time T", "${"%.2f".format(tFlight)} s", accent, Modifier.weight(1f))
        SimReadoutPill("Height H", "${"%.1f".format(maxH)} m", AccentAmber, Modifier.weight(1f))
        SimReadoutPill("Range R", "${"%.1f".format(range)} m", AccentCyan, Modifier.weight(1f))
    }
    SimControlRow(
        isPlaying = isPlaying,
        speed = simSpeed,
        onTogglePlay = { isPlaying = !isPlaying },
        onReset = { t = 0f },
        onCycleSpeed = { simSpeed = if (simSpeed == 1f) 0.5f else if (simSpeed == 0.5f) 2f else 1f },
        accent = accent
    )
    SimSlider("Initial Speed (u)", "${speed0.toInt()} m/s", speed0, 10f..40f, accent) { speed0 = it; t = 0f }
    SimSlider("Launch Angle (θ)", "${angleDeg.toInt()}°", angleDeg, 10f..85f, AccentCyan) { angleDeg = it; t = 0f }
    SimSlider("Gravity (g)", "${"%.1f".format(gravity)} m/s²", gravity, 1.6f..20f, AccentAmber) { gravity = it; t = 0f }
}

@Composable
private fun InclinedPlaneSimulation(accent: Color) {
    var theta by remember { mutableFloatStateOf(30f) }
    var muS by remember { mutableFloatStateOf(0.45f) }
    var mass by remember { mutableFloatStateOf(5f) }
    val g = 9.8f
    val rad = theta * PI.toFloat() / 180f
    val mgSin = mass * g * sin(rad)
    val mgCos = mass * g * cos(rad)
    val fMax = muS * mgCos
    val isSlipping = mgSin > fMax
    val frictionActual = if (isSlipping) muS * 0.8f * mgCos else mgSin
    val accel = if (isSlipping) (mgSin - frictionActual) / mass else 0f

    val canvasBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(canvasBg)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            val w = size.width
            val h = size.height
            val baseLen = w * 0.78f
            val height = (baseLen * tan(rad)).coerceAtMost(h * 0.82f)
            val adjBase = height / tan(rad).coerceAtLeast(0.05f)
            val pA = Offset((w - adjBase) / 2f, h)
            val pB = Offset(pA.x + adjBase, h)
            val pC = Offset(pB.x, h - height)

            val ramp = Path().apply {
                moveTo(pA.x, pA.y); lineTo(pB.x, pB.y); lineTo(pC.x, pC.y); close()
            }
            drawPath(ramp, color = accent.copy(alpha = 0.16f))
            drawPath(ramp, color = accent, style = Stroke(width = 3f))

            // Block midpoint on hypotenuse
            val mid = Offset((pA.x + pC.x) / 2f, (pA.y + pC.y) / 2f)
            val ux = cos(rad)
            val uy = -sin(rad)
            val nx = -sin(rad)
            val ny = -cos(rad)
            val blockCenter = Offset(mid.x + nx * 18f, mid.y + ny * 18f)

            drawCircle(accent, radius = 16f, center = blockCenter)
            // Weight vector mg straight down
            drawLine(AccentRose, blockCenter, Offset(blockCenter.x, blockCenter.y + 52f), 4f, StrokeCap.Round)
            // Normal vector N perpendicular out
            drawLine(AccentCyan, blockCenter, Offset(blockCenter.x + nx * 44f, blockCenter.y + ny * 44f), 4f, StrokeCap.Round)
            // Friction vector up slope
            val fLen = (frictionActual / (mass * g) * 80f).coerceIn(10f, 55f)
            drawLine(
                if (isSlipping) AccentAmber else MathsGlow,
                blockCenter,
                Offset(blockCenter.x + ux * fLen, blockCenter.y + uy * fLen),
                4f,
                StrokeCap.Round
            )
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("State", if (isSlipping) "SLIPPING" else "STATIC", if (isSlipping) AccentRose else MathsGlow, Modifier.weight(1f))
        SimReadoutPill("Friction", "${"%.1f".format(frictionActual)} N", AccentAmber, Modifier.weight(1f))
        SimReadoutPill("Accel", "${"%.2f".format(accel)} m/s²", accent, Modifier.weight(1f))
    }
    Spacer(modifier = Modifier.height(6.dp))
    SimSlider("Incline Angle (θ)", "${theta.toInt()}° (repose=${"%.0f".format(atan2(muS, 1f) * 180 / PI)}°)", theta, 5f..60f, accent) { theta = it }
    SimSlider("Static Friction (μₛ)", "${"%.2f".format(muS)}", muS, 0.05f..1.0f, AccentAmber) { muS = it }
    SimSlider("Block Mass (m)", "${mass.toInt()} kg", mass, 1f..20f, AccentCyan) { mass = it }
}

@Composable
private fun CircularMotionSimulation(accent: Color) {
    var omega by remember { mutableFloatStateOf(2.0f) }
    var radius by remember { mutableFloatStateOf(1.5f) }
    var isPlaying by remember { mutableStateOf(true) }
    var simSpeed by remember { mutableFloatStateOf(1f) }
    var angle by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(isPlaying, omega, simSpeed) {
        while (isPlaying) {
            delay(32L)
            angle = (angle + omega * 0.032f * simSpeed) % (2f * PI.toFloat())
        }
    }

    val v = omega * radius
    val ac = omega * omega * radius

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        val outlineColor = MaterialTheme.colorScheme.outline
        Canvas(modifier = Modifier.fillMaxSize()) {
            val c = Offset(size.width / 2f, size.height / 2f)
            val drawR = (minOf(size.width, size.height) * 0.36f) * (0.65f + (radius / 3f) * 0.35f)
            drawCircle(accent.copy(alpha = 0.35f), drawR, c, style = Stroke(width = 3f))
            val px = c.x + drawR * cos(angle)
            val py = c.y + drawR * sin(angle)
            val p = Offset(px, py)
            drawLine(outlineColor, c, p, 2f)
            // Centripetal vector inward
            drawLine(AccentRose, p, Offset(p.x - cos(angle) * 38f, p.y - sin(angle) * 38f), 4f, StrokeCap.Round)
            // Tangential velocity vector
            drawLine(AccentCyan, p, Offset(p.x - sin(angle) * 44f, p.y + cos(angle) * 44f), 4f, StrokeCap.Round)
            drawCircle(accent, 10f, p)
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("Speed v", "${"%.2f".format(v)} m/s", AccentCyan, Modifier.weight(1f))
        SimReadoutPill("a_c = ω²r", "${"%.2f".format(ac)} m/s²", AccentRose, Modifier.weight(1f))
    }
    SimControlRow(isPlaying, simSpeed, { isPlaying = !isPlaying }, { angle = 0f }, { simSpeed = if (simSpeed == 1f) 0.5f else if (simSpeed == 0.5f) 2f else 1f }, accent)
    SimSlider("Angular Speed (ω)", "${"%.1f".format(omega)} rad/s", omega, 0.5f..5f, accent) { omega = it }
    SimSlider("Radius (r)", "${"%.1f".format(radius)} m", radius, 0.5f..3f, AccentCyan) { radius = it }
}

@Composable
private fun VectorAdditionSimulation(accent: Color) {
    var magA by remember { mutableFloatStateOf(6f) }
    var magB by remember { mutableFloatStateOf(5f) }
    var angleDeg by remember { mutableFloatStateOf(60f) }
    val rad = angleDeg * PI.toFloat() / 180f
    val rx = magA + magB * cos(rad)
    val ry = magB * sin(rad)
    val r = sqrt(rx * rx + ry * ry)
    val alphaDeg = atan2(ry, rx) * 180f / PI.toFloat()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(20.dp)) {
            val origin = Offset(size.width * 0.25f, size.height * 0.78f)
            val s = minOf(size.width, size.height) / 14f
            val pA = Offset(origin.x + magA * s, origin.y)
            val pB = Offset(origin.x + magB * cos(rad) * s, origin.y - magB * sin(rad) * s)
            val pR = Offset(origin.x + rx * s, origin.y - ry * s)

            val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
            drawLine(accent.copy(alpha = 0.45f), pA, pR, 2f, pathEffect = dash)
            drawLine(AccentCyan.copy(alpha = 0.45f), pB, pR, 2f, pathEffect = dash)
            drawLine(accent, origin, pA, 5f, StrokeCap.Round)
            drawLine(AccentCyan, origin, pB, 5f, StrokeCap.Round)
            drawLine(AccentAmber, origin, pR, 6f, StrokeCap.Round)
            drawCircle(AccentAmber, 6f, pR)
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("Resultant R", "${"%.2f".format(r)}", AccentAmber, Modifier.weight(1f))
        SimReadoutPill("Direction α", "${"%.1f".format(alphaDeg)}°", accent, Modifier.weight(1f))
    }
    SimSlider("Vector A", "${magA.toInt()}", magA, 1f..10f, accent) { magA = it }
    SimSlider("Vector B", "${magB.toInt()}", magB, 1f..10f, AccentCyan) { magB = it }
    SimSlider("Angle θ", "${angleDeg.toInt()}°", angleDeg, 0f..180f, AccentAmber) { angleDeg = it }
}

@Composable
private fun ShmWaveSimulation(accent: Color) {
    var amp by remember { mutableFloatStateOf(1.0f) }
    var omega by remember { mutableFloatStateOf(2.5f) }
    var isPlaying by remember { mutableStateOf(true) }
    var simSpeed by remember { mutableFloatStateOf(1f) }
    var t by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(isPlaying, omega, simSpeed) {
        while (isPlaying) {
            delay(32L)
            t += 0.032f * simSpeed
        }
    }

    val x = amp * sin(omega * t)
    val v = amp * omega * cos(omega * t)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        val outlineColor = MaterialTheme.colorScheme.outline
        Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            val midY = size.height / 2f
            val bobX = 40f
            val bobY = midY - x * (size.height * 0.34f)
            // Spring coil line
            drawLine(outlineColor, Offset(bobX, 0f), Offset(bobX, bobY), 3f)
            drawRoundRect(accent, Offset(bobX - 16f, bobY - 12f), Size(32f, 24f), CornerRadius(6f))

            // Horizontal equilibrium axis
            val graphStart = 90f
            drawLine(outlineColor.copy(alpha = 0.4f), Offset(graphStart, midY), Offset(size.width, midY), 1.5f)

            val pathX = Path()
            val pathV = Path()
            val gw = size.width - graphStart
            for (i in 0..80) {
                val frac = i / 80f
                val gx = graphStart + frac * gw
                val phase = omega * t - frac * 2.4f * PI.toFloat()
                val gy = midY - amp * sin(phase) * (size.height * 0.34f)
                val gv = midY - (amp * cos(phase)) * (size.height * 0.25f)
                if (i == 0) {
                    pathX.moveTo(gx, gy)
                    pathV.moveTo(gx, gv)
                } else {
                    pathX.lineTo(gx, gy)
                    pathV.lineTo(gx, gv)
                }
            }
            drawPath(pathX, accent, style = Stroke(3.5f))
            drawPath(pathV, AccentCyan.copy(alpha = 0.7f), style = Stroke(2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))))
            drawLine(accent.copy(alpha = 0.5f), Offset(bobX + 16f, bobY), Offset(graphStart, bobY), 2f)
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("x(t)", "${"%.2f".format(x)} m", accent, Modifier.weight(1f))
        SimReadoutPill("v(t)", "${"%.2f".format(v)} m/s", AccentCyan, Modifier.weight(1f))
        SimReadoutPill("Period T", "${"%.2f".format(2 * PI / omega)} s", AccentAmber, Modifier.weight(1f))
    }
    SimControlRow(isPlaying, simSpeed, { isPlaying = !isPlaying }, { t = 0f }, { simSpeed = if (simSpeed == 1f) 0.5f else if (simSpeed == 0.5f) 2f else 1f }, accent)
    SimSlider("Amplitude (A)", "${"%.2f".format(amp)} m", amp, 0.3f..1.2f, accent) { amp = it }
    SimSlider("Angular Freq (ω)", "${"%.1f".format(omega)} rad/s", omega, 1f..5f, AccentCyan) { omega = it }
}

@Composable
private fun BuoyancySimulation(accent: Color) {
    var objDensity by remember { mutableFloatStateOf(0.6f) }
    var fluidDensity by remember { mutableFloatStateOf(1.0f) }
    val fractionSubmerged = (objDensity / fluidDensity).coerceIn(0f, 1f)
    val sinks = objDensity > fluidDensity

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(20.dp)) {
            val waterTop = size.height * 0.34f
            drawRect(AccentCyan.copy(alpha = 0.25f), Offset(0f, waterTop), Size(size.width, size.height - waterTop))
            drawLine(AccentCyan, Offset(0f, waterTop), Offset(size.width, waterTop), 3f)

            val boxSize = 54f
            val bx = (size.width - boxSize) / 2f
            val by = if (sinks) size.height - boxSize - 6f else waterTop - boxSize * (1f - fractionSubmerged)
            drawRoundRect(accent, Offset(bx, by), Size(boxSize, boxSize), CornerRadius(8f))
            drawLine(AccentAmber, Offset(size.width / 2f, by + boxSize / 2f), Offset(size.width / 2f, by + boxSize / 2f - 40f * fractionSubmerged), 4f, StrokeCap.Round)
            drawLine(AccentRose, Offset(size.width / 2f + 10f, by + boxSize / 2f), Offset(size.width / 2f + 10f, by + boxSize / 2f + 40f * (objDensity / 2f).coerceIn(0.2f, 1f)), 4f, StrokeCap.Round)
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("Status", if (sinks) "SINKS" else "FLOATS", if (sinks) AccentRose else MathsGlow, Modifier.weight(1f))
        SimReadoutPill("Submerged", "${(fractionSubmerged * 100).toInt()}%", AccentCyan, Modifier.weight(1f))
    }
    SimSlider("Object Density (ρ_b)", "${"%.2f".format(objDensity)} g/cm³", objDensity, 0.2f..2.0f, accent) { objDensity = it }
    SimSlider("Fluid Density (ρ_f)", "${"%.2f".format(fluidDensity)} g/cm³", fluidDensity, 0.5f..2.0f, AccentCyan) { fluidDensity = it }
}

@Composable
private fun ThermoPvSimulation(accent: Color) {
    var gamma by remember { mutableFloatStateOf(1.4f) }
    var processIdx by remember { mutableIntStateOf(0) } // 0=Isothermal, 1=Adiabatic, 2=Isobaric

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        val outlineColor = MaterialTheme.colorScheme.outline
        Canvas(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            val w = size.width
            val h = size.height
            drawLine(outlineColor, Offset(12f, 0f), Offset(12f, h - 10f), 2f)
            drawLine(outlineColor, Offset(12f, h - 10f), Offset(w, h - 10f), 2f)

            val isoPath = Path()
            val adPath = Path()
            val barPath = Path()
            for (i in 0..40) {
                val vNorm = 0.25f + (i / 40f) * 0.72f
                val px = 12f + vNorm * (w - 20f)
                val pIso = (0.22f / vNorm).coerceIn(0f, 1f)
                val pAd = (0.22f * (0.25f.pow(gamma - 1f)) / vNorm.pow(gamma)).coerceIn(0f, 1f)
                val yIso = (h - 10f) - pIso * (h - 24f)
                val yAd = (h - 10f) - pAd * (h - 24f)
                val yBar = (h - 10f) - 0.55f * (h - 24f)
                if (i == 0) {
                    isoPath.moveTo(px, yIso); adPath.moveTo(px, yAd); barPath.moveTo(px, yBar)
                } else {
                    isoPath.lineTo(px, yIso); adPath.lineTo(px, yAd); barPath.lineTo(px, yBar)
                }
            }
            drawPath(isoPath, accent.copy(alpha = if (processIdx == 0) 1f else 0.35f), style = Stroke(if (processIdx == 0) 4.5f else 2f))
            drawPath(adPath, AccentRose.copy(alpha = if (processIdx == 1) 1f else 0.35f), style = Stroke(if (processIdx == 1) 4.5f else 2f))
            drawPath(barPath, AccentAmber.copy(alpha = if (processIdx == 2) 1f else 0.35f), style = Stroke(if (processIdx == 2) 4.5f else 2f))
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("Isothermal", "Adiabatic", "Isobaric").forEachIndexed { idx, label ->
            FilterChip(
                selected = processIdx == idx,
                onClick = { processIdx = idx },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) }
            )
        }
    }
    SimSlider("Adiabatic Index (γ)", "${"%.2f".format(gamma)}", gamma, 1.2f..1.67f, AccentRose) { gamma = it }
    Text(
        "Adiabatic curve is always steeper than Isothermal by factor γ = C_p / C_v.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
private fun BohrAtomSimulation(accent: Color) {
    var nTarget by remember { mutableIntStateOf(3) }
    val infinite = rememberInfiniteTransition(label = "bohr")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2600, easing = LinearEasing), RepeatMode.Restart),
        label = "bohrAngle"
    )
    val energyEv = -13.6f / (nTarget * nTarget)
    val radiusA = 0.529f * nTarget * nTarget

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        val outlineColor = MaterialTheme.colorScheme.outline
        Canvas(modifier = Modifier.fillMaxSize()) {
            val c = Offset(size.width / 2f, size.height / 2f)
            val maxR = minOf(size.width, size.height) * 0.42f
            drawCircle(AccentRose, 8f, c)
            for (n in 1..4) {
                val r = maxR * (n / 4f)
                drawCircle(
                    color = if (n == nTarget) accent else outlineColor.copy(alpha = 0.4f),
                    radius = r,
                    center = c,
                    style = Stroke(if (n == nTarget) 3.5f else 1.5f)
                )
            }
            val activeR = maxR * (nTarget / 4f)
            val ex = c.x + activeR * cos(phase / nTarget)
            val ey = c.y + activeR * sin(phase / nTarget)
            drawCircle(ChemistryGlow, 8f, Offset(ex, ey))
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("Shell n", "$nTarget", accent, Modifier.weight(1f))
        SimReadoutPill("Energy Eₙ", "${"%.2f".format(energyEv)} eV", ChemistryGlow, Modifier.weight(1f))
        SimReadoutPill("Radius rₙ", "${"%.2f".format(radiusA)} Å", AccentCyan, Modifier.weight(1f))
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
        (1..4).forEach { n ->
            FilterChip(
                selected = nTarget == n,
                onClick = { nTarget = n },
                label = { Text("n = $n") }
            )
        }
    }
}

@Composable
private fun EquilibriumSimulation(accent: Color) {
    var concStress by remember { mutableFloatStateOf(0f) } // -1 removes reactant, +1 adds reactant
    var tempStress by remember { mutableFloatStateOf(0f) } // exothermic: +T shifts left
    val netShift = (concStress * 0.6f - tempStress * 0.5f).coerceIn(-1f, 1f)
    val productFrac = (0.5f + netShift * 0.35f).coerceIn(0.15f, 0.85f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            val mid = size.width / 2f
            val hMax = size.height - 22f
            val rH = hMax * (1f - productFrac)
            val pH = hMax * productFrac
            drawRoundRect(AccentCyan, Offset(mid * 0.25f, size.height - rH), Size(mid * 0.5f, rH), CornerRadius(10f))
            drawRoundRect(accent, Offset(mid + mid * 0.25f, size.height - pH), Size(mid * 0.5f, pH), CornerRadius(10f))
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    val shiftLabel = when {
        netShift > 0.12f -> "FORWARD (→)"
        netShift < -0.12f -> "BACKWARD (←)"
        else -> "BALANCED (⇌)"
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("Shift", shiftLabel, accent, Modifier.weight(1f))
        SimReadoutPill("Products", "${(productFrac * 100).toInt()}%", ChemistryGlow, Modifier.weight(1f))
    }
    SimSlider("Reactant Concentration", "${if (concStress >= 0) "+" else ""}${(concStress * 100).toInt()}%", concStress, -1f..1f, AccentCyan) { concStress = it }
    SimSlider("Temperature (Exothermic)", "${if (tempStress >= 0) "+" else ""}${(tempStress * 100).toInt()}%", tempStress, -1f..1f, AccentRose) { tempStress = it }
}

@Composable
private fun UnitCircleSimulation(accent: Color) {
    var deg by remember { mutableFloatStateOf(45f) }
    var isPlaying by remember { mutableStateOf(false) }
    var simSpeed by remember { mutableFloatStateOf(1f) }
    LaunchedEffect(isPlaying, simSpeed) {
        while (isPlaying) {
            delay(32L)
            deg = (deg + 1.5f * simSpeed) % 360f
        }
    }
    val rad = deg * PI.toFloat() / 180f
    val s = sin(rad)
    val c = cos(rad)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        val outlineColor = MaterialTheme.colorScheme.outline
        Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            val circleR = size.height * 0.38f
            val center = Offset(circleR + 18f, size.height / 2f)
            drawCircle(outlineColor, circleR, center, style = Stroke(2f))
            val px = center.x + circleR * c
            val py = center.y - circleR * s
            drawLine(accent, center, Offset(px, py), 3f)
            drawLine(AccentCyan, Offset(center.x, center.y), Offset(px, center.y), 4f) // cos
            drawLine(AccentAmber, Offset(px, center.y), Offset(px, py), 4f) // sin
            drawCircle(accent, 7f, Offset(px, py))

            // Projected sine wave on right
            val gxStart = center.x + circleR + 24f
            val gw = (size.width - gxStart).coerceAtLeast(10f)
            drawLine(outlineColor.copy(alpha = 0.3f), Offset(gxStart, center.y), Offset(size.width, center.y), 1.5f)
            val path = Path()
            for (i in 0..60) {
                val frac = i / 60f
                val angle = frac * 2 * PI.toFloat()
                val wx = gxStart + frac * gw
                val wy = center.y - sin(angle) * circleR
                if (i == 0) path.moveTo(wx, wy) else path.lineTo(wx, wy)
            }
            drawPath(path, AccentAmber, style = Stroke(3f))
            val dotX = gxStart + (deg / 360f) * gw
            drawCircle(AccentAmber, 6f, Offset(dotX, py))
            drawLine(AccentAmber.copy(alpha = 0.4f), Offset(px, py), Offset(dotX, py), 1.5f)
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("sin θ", "${"%.2f".format(s)}", AccentAmber, Modifier.weight(1f))
        SimReadoutPill("cos θ", "${"%.2f".format(c)}", AccentCyan, Modifier.weight(1f))
        SimReadoutPill("tan θ", if (abs(c) < 0.05f) "∞" else "${"%.2f".format(s / c)}", accent, Modifier.weight(1f))
    }
    SimControlRow(isPlaying, simSpeed, { isPlaying = !isPlaying }, { deg = 0f }, { simSpeed = if (simSpeed == 1f) 0.5f else if (simSpeed == 0.5f) 2f else 1f }, accent)
    SimSlider("Angle (θ)", "${deg.toInt()}°", deg, 0f..360f, accent) { deg = it }
}

@Composable
private fun ConicSectionsSimulation(accent: Color) {
    var eccentricity by remember { mutableFloatStateOf(0.6f) }
    val conicName = when {
        eccentricity < 0.05f -> "Circle (e = 0)"
        eccentricity < 0.95f -> "Ellipse (0 < e < 1)"
        eccentricity <= 1.05f -> "Parabola (e = 1)"
        else -> "Hyperbola (e > 1)"
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        val outlineColor = MaterialTheme.colorScheme.outline
        Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            drawLine(outlineColor.copy(alpha = 0.35f), Offset(0f, cy), Offset(size.width, cy), 1.5f)
            drawLine(outlineColor.copy(alpha = 0.35f), Offset(cx, 0f), Offset(cx, size.height), 1.5f)

            val scale = minOf(size.width, size.height) * 0.32f
            when {
                eccentricity < 0.95f -> {
                    val a = scale
                    val b = scale * sqrt((1f - eccentricity * eccentricity).coerceAtLeast(0.08f))
                    val path = Path()
                    for (i in 0..72) {
                        val t = (i / 72f) * 2f * PI.toFloat()
                        val x = cx + a * cos(t)
                        val y = cy + b * sin(t)
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    drawPath(path, accent, style = Stroke(3.5f))
                    drawCircle(AccentAmber, 5f, Offset(cx + a * eccentricity, cy))
                    drawCircle(AccentAmber, 5f, Offset(cx - a * eccentricity, cy))
                }
                eccentricity <= 1.05f -> {
                    val path = Path()
                    val p = scale * 0.45f
                    for (i in -40..40) {
                        val y = (i / 40f) * size.height * 0.44f
                        val x = cx - scale * 0.5f + (y * y) / (4f * p)
                        if (i == -40) path.moveTo(x, cy + y) else path.lineTo(x, cy + y)
                    }
                    drawPath(path, accent, style = Stroke(3.5f))
                    drawCircle(AccentAmber, 5f, Offset(cx - scale * 0.5f + p, cy))
                }
                else -> {
                    val a = scale * 0.42f
                    val b = a * sqrt(eccentricity * eccentricity - 1f)
                    for (sign in listOf(-1f, 1f)) {
                        val path = Path()
                        for (i in -30..30) {
                            val u = (i / 30f) * 1.35f
                            val x = cx + sign * a * kotlin.math.cosh(u)
                            val y = cy + b * kotlin.math.sinh(u)
                            if (i == -30) path.moveTo(x, y) else path.lineTo(x, y)
                        }
                        drawPath(path, accent, style = Stroke(3.5f))
                    }
                    drawCircle(AccentAmber, 5f, Offset(cx + a * eccentricity, cy))
                    drawCircle(AccentAmber, 5f, Offset(cx - a * eccentricity, cy))
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    SimReadoutPill("Active Conic", conicName, accent, Modifier.fillMaxWidth())
    SimSlider("Eccentricity (e)", "${"%.2f".format(eccentricity)}", eccentricity, 0f..1.8f, accent) { eccentricity = it }
}

@Composable
private fun QuadraticDerivativeSimulation(accent: Color) {
    var a by remember { mutableFloatStateOf(0.5f) }
    var b by remember { mutableFloatStateOf(0f) }
    var x0 by remember { mutableFloatStateOf(1.2f) }
    val y0 = a * x0 * x0 + b * x0
    val slope = 2f * a * x0 + b

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        val outlineColor = MaterialTheme.colorScheme.outline
        Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            val cx = size.width / 2f
            val cy = size.height * 0.62f
            val sx = size.width / 8f
            val sy = size.height / 10f
            drawLine(outlineColor.copy(alpha = 0.35f), Offset(0f, cy), Offset(size.width, cy), 1.5f)
            drawLine(outlineColor.copy(alpha = 0.35f), Offset(cx, 0f), Offset(cx, size.height), 1.5f)

            val path = Path()
            for (i in 0..80) {
                val x = -4f + (i / 80f) * 8f
                val y = a * x * x + b * x
                val px = cx + x * sx
                val py = cy - y * sy
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            drawPath(path, accent, style = Stroke(3.5f))

            // Tangent line at x0
            val tx1 = x0 - 1.8f; val tx2 = x0 + 1.8f
            val ty1 = y0 + slope * (tx1 - x0); val ty2 = y0 + slope * (tx2 - x0)
            drawLine(AccentAmber, Offset(cx + tx1 * sx, cy - ty1 * sy), Offset(cx + tx2 * sx, cy - ty2 * sy), 3f, StrokeCap.Round)
            drawCircle(AccentAmber, 7f, Offset(cx + x0 * sx, cy - y0 * sy))
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        SimReadoutPill("f(x₀)", "${"%.2f".format(y0)}", accent, Modifier.weight(1f))
        SimReadoutPill("Slope f'(x₀)", "${"%.2f".format(slope)}", AccentAmber, Modifier.weight(1f))
    }
    SimSlider("Leading Coeff (a)", "${"%.2f".format(a)}", a, -1.0f..1.2f, accent) { a = it }
    SimSlider("Linear Coeff (b)", "${"%.1f".format(b)}", b, -3f..3f, AccentCyan) { b = it }
    SimSlider("Tangent Point (x₀)", "${"%.2f".format(x0)}", x0, -3f..3f, AccentAmber) { x0 = it }
}

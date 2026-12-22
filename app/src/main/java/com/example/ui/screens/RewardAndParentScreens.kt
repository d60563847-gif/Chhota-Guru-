package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AgeBand
import com.example.data.GuruCurriculum
import com.example.data.PlanType
import com.example.ui.components.BouncyRoundIconButton
import com.example.ui.components.Glossy3DButton
import com.example.ui.components.OutlinedPlayfulTitle
import com.example.ui.components.OwlMascotView
import com.example.ui.components.OwlPose
import com.example.ui.components.PastelSkyBackground
import com.example.ui.components.drawFivePointStar
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CoralOrangeDark
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMedium
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LeafGreenDark
import com.example.ui.theme.NunitoFontFamily
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SoftLavender
import com.example.ui.theme.SoftLavenderDark
import com.example.ui.theme.StarGold
import com.example.ui.theme.StarGoldDark
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.SunnyYellowSoft
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

private data class ConfettiPiece(
    val xFraction: Float,
    val speed: Float,
    val phase: Float,
    val color: Color,
    val widthDp: Float,
)

@Composable
fun RewardScreen(
    earnedStars: Int,
    onRetry: () -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val starScale1 = remember { Animatable(0f) }
    val starScale2 = remember { Animatable(0f) }
    val starScale3 = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        starScale1.animateTo(1f, spring(dampingRatio = Spring.DampingRatioLowBouncy))
        delay(120)
        starScale2.animateTo(1f, spring(dampingRatio = Spring.DampingRatioLowBouncy))
        delay(120)
        starScale3.animateTo(1f, spring(dampingRatio = Spring.DampingRatioLowBouncy))
    }

    val confetti = remember {
        val colors = listOf(SkyBlue, SunnyYellow, LeafGreen, CoralOrange, SoftLavender, Color(0xFFFF7AA2))
        List(42) {
            ConfettiPiece(
                xFraction = Random.nextFloat(),
                speed = 0.7f + Random.nextFloat() * 0.9f,
                phase = Random.nextFloat(),
                color = colors[it % colors.size],
                widthDp = 8f + Random.nextFloat() * 7f,
            )
        }
    }
    val confettiFall by rememberInfiniteTransition(label = "confetti").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "fall",
    )

    PastelSkyBackground(
        topColor = Color(0xFFFFF3C8),
        bottomColor = Color(0xFFEAF7FF),
    ) {
        // Confetti burst rain
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            confetti.forEach { piece ->
                val yNorm = (piece.phase + confettiFall * piece.speed) % 1f
                val sway = sin(yNorm * 12f + piece.phase * 10f) * 18.dp.toPx()
                val px = piece.xFraction * w + sway
                val py = yNorm * h
                drawRoundRect(
                    color = piece.color,
                    topLeft = Offset(px, py),
                    size = Size(piece.widthDp.dp.toPx(), (piece.widthDp * 0.55f).dp.toPx()),
                    cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Three big glowing golden stars popping in
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Bottom,
                ) {
                    GlowingRewardStar(
                        scale = starScale1.value,
                        filled = earnedStars >= 1,
                        sizeDp = 76f,
                        tilt = -12f,
                    )
                    GlowingRewardStar(
                        scale = starScale2.value,
                        filled = earnedStars >= 2,
                        sizeDp = 104f,
                        tilt = 0f,
                        modifier = Modifier.offset(y = (-16).dp),
                    )
                    GlowingRewardStar(
                        scale = starScale3.value,
                        filled = earnedStars >= 3,
                        sizeDp = 76f,
                        tilt = 12f,
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Dancing owl mascot
                OwlMascotView(
                    pose = OwlPose.CELEBRATE,
                    size = 216.dp,
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedPlayfulTitle(
                    text = stringResource(R.string.reward_title),
                    fontSize = 48.sp,
                    fillColor = SunnyYellow,
                    outlineColor = CardWhite,
                    shadowColor = CoralOrangeDark.copy(alpha = 0.42f),
                    strokeWidth = 18f,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .shadow(4.dp, CircleShape)
                        .clip(CircleShape)
                        .background(CardWhite)
                        .border(2.dp, StarGold, CircleShape)
                        .padding(horizontal = 18.dp, vertical = 8.dp),
                ) {
                    Text(
                        text = stringResource(R.string.reward_subtitle),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = NunitoFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            color = InkDark,
                        ),
                    )
                }
            }

            // Phir Se (Coral Orange) & Aage Badhein (Leaf Green)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 480.dp)
                    .padding(bottom = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Glossy3DButton(
                    onClick = onRetry,
                    color = CoralOrange,
                    lipColor = CoralOrangeDark,
                    height = 66.dp,
                    cornerRadius = 33.dp,
                    lipHeight = 8.dp,
                    testTag = "reward_retry_button",
                    modifier = Modifier.weight(1f),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = null,
                            tint = CardWhite,
                            modifier = Modifier.size(24.dp),
                        )
                        Text(
                            text = stringResource(R.string.btn_retry),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = CardWhite,
                                fontSize = 20.sp,
                            ),
                        )
                    }
                }
                Glossy3DButton(
                    onClick = onNext,
                    color = LeafGreen,
                    lipColor = LeafGreenDark,
                    height = 66.dp,
                    cornerRadius = 33.dp,
                    lipHeight = 8.dp,
                    testTag = "reward_next_button",
                    modifier = Modifier.weight(1.15f),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.btn_next),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = CardWhite,
                                fontSize = 19.sp,
                            ),
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = CardWhite,
                            modifier = Modifier.size(24.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GlowingRewardStar(
    scale: Float,
    filled: Boolean,
    sizeDp: Float,
    tilt: Float,
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier
            .size(sizeDp.dp)
            .scale(scale)
            .rotate(tilt),
    ) {
        val center = Offset(size.width / 2f, size.height / 2f)
        if (filled) {
            drawCircle(
                color = StarGold.copy(alpha = 0.28f),
                radius = size.minDimension * 0.50f,
                center = center,
            )
            drawFivePointStar(
                center = center,
                outerRadius = size.minDimension * 0.44f,
                color = StarGold,
                strokeColor = StarGoldDark,
            )
        } else {
            drawFivePointStar(
                center = center,
                outerRadius = size.minDimension * 0.44f,
                color = Color(0xFFD8E3EC),
                strokeColor = Color(0xFFB5C4D2),
            )
        }
    }
}

@Composable
fun ParentGateScreen(
    onUnlocked: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    var input by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    PastelSkyBackground(topColor = Color(0xFFEDE6FA), bottomColor = Color(0xFFFFF9EC)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BouncyRoundIconButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    color = CardWhite,
                    lipColor = Color(0xFFCCD9E6),
                    tint = InkDark,
                    onClick = onBack,
                    testTag = "gate_back_button",
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .size(72.dp)
                    .shadow(6.dp, CircleShape)
                    .clip(CircleShape)
                    .background(SoftLavender)
                    .border(3.dp, CardWhite, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Shield,
                    contentDescription = null,
                    tint = CardWhite,
                    modifier = Modifier.size(38.dp),
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.gate_title),
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontFamily = FredokaFontFamily,
                    color = InkDark,
                ),
            )
            Text(
                text = stringResource(R.string.gate_subtitle),
                style = MaterialTheme.typography.bodyLarge.copy(color = InkMedium),
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Math problem card ("12 + 5 = ?")
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 380.dp)
                    .shadow(8.dp, RoundedCornerShape(30.dp), spotColor = SoftLavenderDark.copy(alpha = 0.2f))
                    .clip(RoundedCornerShape(30.dp))
                    .background(CardWhite)
                    .border(3.dp, SoftLavender.copy(alpha = 0.45f), RoundedCornerShape(30.dp))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = stringResource(R.string.gate_question),
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontFamily = FredokaFontFamily,
                        color = SoftLavenderDark,
                    ),
                )
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (showError) Color(0xFFFFECEC) else Color(0xFFF3F6FA))
                        .border(2.5.dp, if (showError) CoralOrange else SoftLavender.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = input.ifEmpty { stringResource(R.string.gate_hint) },
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontFamily = FredokaFontFamily,
                            color = if (input.isEmpty()) InkMedium else InkDark,
                        ),
                    )
                }
                if (showError) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = stringResource(R.string.gate_error),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = CoralOrangeDark,
                            fontWeight = FontWeight.Bold,
                        ),
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Chunky kid-safe number pad
                val rows = listOf(listOf("1", "2", "3"), listOf("4", "5", "6"), listOf("7", "8", "9"), listOf("C", "0", "DEL"))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    rows.forEach { row ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            row.forEach { key ->
                                Glossy3DButton(
                                    onClick = {
                                        showError = false
                                        when (key) {
                                            "C" -> input = ""
                                            "DEL" -> input = input.dropLast(1)
                                            else -> if (input.length < 3) input += key
                                        }
                                    },
                                    color = if (key == "C" || key == "DEL") Color(0xFFE7EFF7) else CardWhite,
                                    lipColor = Color(0xFFCAD6E2),
                                    height = 52.dp,
                                    cornerRadius = 18.dp,
                                    lipHeight = 4.dp,
                                    testTag = "gate_key_$key",
                                    modifier = Modifier.weight(1f),
                                ) {
                                    if (key == "DEL") {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.Backspace,
                                            contentDescription = "Delete",
                                            tint = InkDark,
                                            modifier = Modifier.size(22.dp),
                                        )
                                    } else {
                                        Text(
                                            text = key,
                                            style = MaterialTheme.typography.titleLarge.copy(
                                                fontFamily = FredokaFontFamily,
                                                color = InkDark,
                                            ),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Glossy3DButton(
                    onClick = {
                        if (input == "17") {
                            onUnlocked()
                        } else {
                            showError = true
                            input = ""
                        }
                    },
                    color = LeafGreen,
                    lipColor = LeafGreenDark,
                    height = 58.dp,
                    cornerRadius = 29.dp,
                    lipHeight = 6.dp,
                    testTag = "gate_unlock_button",
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LockOpen,
                            contentDescription = null,
                            tint = CardWhite,
                            modifier = Modifier.size(22.dp),
                        )
                        Text(
                            text = stringResource(R.string.gate_unlock),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = CardWhite,
                            ),
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ParentDashboardScreen(
    totalStars: Int,
    selectedAgeBand: AgeBand,
    screenTimeEnabled: Boolean,
    screenTimeMinutes: Int,
    selectedPlan: PlanType,
    onSelectAgeBand: (AgeBand) -> Unit,
    onToggleScreenTime: (Boolean) -> Unit,
    onSelectScreenTimeMinutes: (Int) -> Unit,
    onSelectPlan: (PlanType) -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    PastelSkyBackground(topColor = Color(0xFFEDF4FC), bottomColor = Color(0xFFFFFAF0)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                BouncyRoundIconButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    color = CardWhite,
                    lipColor = Color(0xFFCCD9E6),
                    tint = InkDark,
                    onClick = onBack,
                    testTag = "parent_back_button",
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.parent_dashboard_title),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontFamily = FredokaFontFamily,
                            color = InkDark,
                        ),
                    )
                    Text(
                        text = "Ad-free controls & weekly summary",
                        style = MaterialTheme.typography.bodyMedium.copy(color = InkMedium),
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(SunnyYellowSoft)
                        .border(2.dp, StarGold, CircleShape)
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Rounded.Star, contentDescription = null, tint = StarGoldDark, modifier = Modifier.size(18.dp))
                        Text("$totalStars", fontFamily = FredokaFontFamily, fontWeight = FontWeight.Bold, color = InkDark)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Weekly Progress Bar Chart Card
                DashboardCard {
                    Text(
                        text = stringResource(R.string.parent_weekly_progress),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FredokaFontFamily,
                            color = InkDark,
                        ),
                    )
                    Text(
                        text = "157 min learning this week · 5 subjects played",
                        style = MaterialTheme.typography.bodyMedium.copy(color = InkMedium),
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    val days = GuruCurriculum.weeklyProgress
                    val maxMin = 32f
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(142.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Bottom,
                    ) {
                        days.forEach { day ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom,
                                modifier = Modifier.weight(1f),
                            ) {
                                Text(
                                    text = "${day.minutes}m",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontSize = 10.sp,
                                        color = InkMedium,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(
                                    modifier = Modifier
                                        .width(24.dp)
                                        .height((100f * (day.minutes / maxMin)).dp)
                                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomStart = 6.dp, bottomEnd = 6.dp))
                                        .background(day.color),
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = day.label,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = NunitoFontFamily,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = InkDark,
                                    ),
                                )
                            }
                        }
                    }
                }

                // Daily Screen-Time Limit Toggle
                DashboardCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(SkyBlue.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(Icons.Rounded.Timer, contentDescription = null, tint = SkyBlue, modifier = Modifier.size(24.dp))
                            }
                            Column {
                                Text(
                                    text = stringResource(R.string.parent_screen_time),
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FredokaFontFamily,
                                        color = InkDark,
                                    ),
                                )
                                Text(
                                    text = stringResource(R.string.parent_screen_time_sub, screenTimeMinutes),
                                    style = MaterialTheme.typography.bodyMedium.copy(color = InkMedium),
                                )
                            }
                        }
                        Switch(
                            checked = screenTimeEnabled,
                            onCheckedChange = onToggleScreenTime,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = CardWhite,
                                checkedTrackColor = LeafGreen,
                            ),
                            modifier = Modifier.testTag("screen_time_switch"),
                        )
                    }
                    if (screenTimeEnabled) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf(15, 30, 45).forEach { mins ->
                                val active = screenTimeMinutes == mins
                                Box(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .weight(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(if (active) SkyBlue else Color(0xFFF1F6FB))
                                        .clickable { onSelectScreenTimeMinutes(mins) }
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = "$mins min",
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontFamily = FredokaFontFamily,
                                            color = if (active) CardWhite else InkDark,
                                        ),
                                    )
                                }
                            }
                        }
                    }
                }

                // Age-Band Selector Card
                DashboardCard {
                    Text(
                        text = stringResource(R.string.parent_age_selector),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FredokaFontFamily,
                            color = InkDark,
                        ),
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        AgeBand.entries.forEach { band ->
                            val active = band == selectedAgeBand
                            Column(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .weight(1f)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(if (active) band.color else Color(0xFFF4F7FA))
                                    .border(
                                        2.dp,
                                        if (active) band.darkColor else Color(0xFFE0E8F0),
                                        RoundedCornerShape(20.dp),
                                    )
                                    .clickable { onSelectAgeBand(band) }
                                    .padding(vertical = 12.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    text = band.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FredokaFontFamily,
                                        fontSize = 15.sp,
                                        color = if (active) CardWhite else InkDark,
                                    ),
                                )
                                Text(
                                    text = band.subtitle.substringBefore(" /"),
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontSize = 10.sp,
                                        color = if (active) CardWhite.copy(alpha = 0.9f) else InkMedium,
                                    ),
                                )
                            }
                        }
                    }
                }

                // Ad-Free Plan Card (Monthly / Yearly / Lifetime)
                DashboardCard(borderColor = SoftLavender.copy(alpha = 0.6f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(Icons.Rounded.Verified, contentDescription = null, tint = SoftLavender, modifier = Modifier.size(26.dp))
                        Text(
                            text = stringResource(R.string.parent_ad_free_title),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = SoftLavenderDark,
                            ),
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.parent_ad_free_sub),
                        style = MaterialTheme.typography.bodyMedium.copy(color = InkMedium),
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PlanType.entries.forEach { plan ->
                            val active = plan == selectedPlan
                            Column(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .weight(1f)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(if (active) SoftLavender else Color(0xFFF6F2FC))
                                    .border(
                                        2.5.dp,
                                        if (active) SoftLavenderDark else Color(0xFFE3D8F4),
                                        RoundedCornerShape(20.dp),
                                    )
                                    .clickable { onSelectPlan(plan) }
                                    .padding(vertical = 12.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                if (active) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = SunnyYellow,
                                        modifier = Modifier.size(18.dp),
                                    )
                                } else {
                                    Spacer(modifier = Modifier.height(18.dp))
                                }
                                Text(
                                    text = plan.label,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontFamily = FredokaFontFamily,
                                        fontSize = 14.sp,
                                        color = if (active) CardWhite else InkDark,
                                    ),
                                )
                                Text(
                                    text = plan.price,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FredokaFontFamily,
                                        fontSize = 16.sp,
                                        color = if (active) SunnyYellow else SoftLavenderDark,
                                    ),
                                )
                                Text(
                                    text = plan.detail,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontSize = 9.sp,
                                        color = if (active) CardWhite.copy(alpha = 0.9f) else InkMedium,
                                    ),
                                    textAlign = TextAlign.Center,
                                    maxLines = 2,
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Glossy3DButton(
                        onClick = { /* Demo plan selection confirmed in state */ },
                        color = LeafGreen,
                        lipColor = LeafGreenDark,
                        height = 56.dp,
                        cornerRadius = 28.dp,
                        lipHeight = 6.dp,
                        testTag = "parent_plan_cta",
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = CardWhite, modifier = Modifier.size(20.dp))
                            Text(
                                text = "Selected: ${selectedPlan.label} (${selectedPlan.price})",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = FredokaFontFamily,
                                    fontSize = 18.sp,
                                    color = CardWhite,
                                ),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}

@Composable
private fun DashboardCard(
    borderColor: Color = Color(0xFFE0ECF6),
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(28.dp), spotColor = SkyBlueDark.copy(alpha = 0.12f))
            .clip(RoundedCornerShape(28.dp))
            .background(CardWhite)
            .border(2.5.dp, borderColor, RoundedCornerShape(28.dp))
            .padding(18.dp),
    ) {
        content()
    }
}

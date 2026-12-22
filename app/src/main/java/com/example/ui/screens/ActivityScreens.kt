package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.GuruCurriculum
import com.example.ui.components.ActivityTopBar
import com.example.ui.components.Glossy3DButton
import com.example.ui.components.OwlMascotView
import com.example.ui.components.OwlPose
import com.example.ui.components.PastelSkyBackground
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CoralOrangeDark
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMedium
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LeafGreenDark
import com.example.ui.theme.LeafGreenSoft
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SoftLavender
import com.example.ui.theme.StarEmpty
import com.example.ui.theme.StarGold
import com.example.ui.theme.SunnyYellow
import kotlinx.coroutines.delay

private data class TraceStroke(val points: List<Offset>, val color: Color)

@Composable
fun TracingGameScreen(
    level: Int,
    totalStars: Int,
    onSpeak: (String) -> Unit,
    onComplete: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val prompt = GuruCurriculum.tracingByLevel[level] ?: GuruCurriculum.tracingByLevel.getValue(1)
    var selectedColor by remember { mutableStateOf(SkyBlue) }
    val strokes = remember { mutableStateListOf<TraceStroke>() }
    var currentPoints by remember { mutableStateOf<List<Offset>>(emptyList()) }
    var totalDistance by remember { mutableStateOf(0f) }

    val progress = (totalDistance / 1100f).coerceIn(0f, 1f)
    val brushColors = listOf(SkyBlue, CoralOrange, LeafGreen, SoftLavender)

    LaunchedEffect(level) {
        strokes.clear()
        currentPoints = emptyList()
        totalDistance = 0f
    }

    PastelSkyBackground(
        topColor = Color(0xFFD9EEFF),
        bottomColor = Color(0xFFFFFAEE),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ActivityTopBar(
                title = "LIKHNA · Level $level",
                stars = totalStars,
                accentColor = SkyBlue,
                accentDark = SkyBlueDark,
                onBack = onBack,
                onSpeak = { onSpeak(prompt.speakText) },
            )

            // Star progress bar across top
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(18.dp)
                        .clip(CircleShape)
                        .background(CardWhite)
                        .border(2.dp, Color(0xFFDCE8F4), CircleShape),
                ) {
                    val fillFraction by animateFloatAsState(
                        targetValue = progress.coerceAtLeast(0.08f),
                        animationSpec = spring(stiffness = Spring.StiffnessLow),
                        label = "trace_progress",
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fillFraction)
                            .height(18.dp)
                            .clip(CircleShape)
                            .background(LeafGreen),
                    )
                }
                Icon(
                    imageVector = Icons.Rounded.Star,
                    contentDescription = null,
                    tint = if (progress >= 0.85f) StarGold else StarEmpty,
                    modifier = Modifier.size(28.dp),
                )
            }

            // Friendly mini word strip + guiding owl
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                OwlMascotView(
                    pose = OwlPose.GUIDING,
                    size = 72.dp,
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .shadow(4.dp, RoundedCornerShape(22.dp), spotColor = SkyBlue.copy(alpha = 0.16f))
                        .clip(RoundedCornerShape(22.dp))
                        .background(CardWhite)
                        .border(2.dp, SkyBlue.copy(alpha = 0.35f), RoundedCornerShape(22.dp))
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                ) {
                    Text(
                        text = "${prompt.hindiWord}  •  ${prompt.englishWord}",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = DevanagariFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            fontSize = 16.sp,
                        ),
                    )
                }
            }

            // Main distraction-free dotted tracing canvas
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .shadow(10.dp, RoundedCornerShape(32.dp), spotColor = SkyBlueDark.copy(alpha = 0.2f))
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color(0xFFFFFDF8))
                    .border(4.dp, SkyBlue.copy(alpha = 0.5f), RoundedCornerShape(32.dp))
                    .testTag("tracing_canvas"),
                contentAlignment = Alignment.Center,
            ) {
                // Notebook horizontal pastel guide lines
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val h = size.height
                    val lineEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                    drawLine(
                        color = Color(0xFFD5E6F7),
                        start = Offset(28.dp.toPx(), h * 0.25f),
                        end = Offset(size.width - 28.dp.toPx(), h * 0.25f),
                        strokeWidth = 2.dp.toPx(),
                    )
                    drawLine(
                        color = Color(0xFFF6D2C2),
                        start = Offset(28.dp.toPx(), h * 0.5f),
                        end = Offset(size.width - 28.dp.toPx(), h * 0.5f),
                        strokeWidth = 2.dp.toPx(),
                        pathEffect = lineEffect,
                    )
                    drawLine(
                        color = Color(0xFFD5E6F7),
                        start = Offset(28.dp.toPx(), h * 0.75f),
                        end = Offset(size.width - 28.dp.toPx(), h * 0.75f),
                        strokeWidth = 2.dp.toPx(),
                    )
                }

                // Dotted Hindi "अ" and English "A" guides side-by-side
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    DottedGuideGlyph(
                        glyph = prompt.hindiChar,
                        isHindi = true,
                        guideColor = SkyBlue.copy(alpha = 0.55f),
                    )
                    DottedGuideGlyph(
                        glyph = prompt.englishChar,
                        isHindi = false,
                        guideColor = CoralOrange.copy(alpha = 0.55f),
                    )
                }

                // Touch-responsive finger drawing overlay
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(selectedColor) {
                            detectDragGestures(
                                onDragStart = { start ->
                                    currentPoints = listOf(start)
                                },
                                onDrag = { change, dragAmount ->
                                    change.consume()
                                    val pos = change.position
                                    currentPoints = currentPoints + pos
                                    totalDistance += dragAmount.getDistance()
                                },
                                onDragEnd = {
                                    if (currentPoints.isNotEmpty()) {
                                        strokes.add(TraceStroke(currentPoints, selectedColor))
                                    }
                                    currentPoints = emptyList()
                                },
                                onDragCancel = {
                                    currentPoints = emptyList()
                                },
                            )
                        },
                ) {
                    val drawStroke: (List<Offset>, Color) -> Unit = { pts, col ->
                        if (pts.size == 1) {
                            drawCircle(color = col, radius = 14.dp.toPx(), center = pts.first())
                        } else if (pts.size > 1) {
                            val path = Path().apply {
                                moveTo(pts.first().x, pts.first().y)
                                for (i in 1 until pts.size) {
                                    lineTo(pts[i].x, pts[i].y)
                                }
                            }
                            drawPath(
                                path = path,
                                color = col,
                                style = Stroke(
                                    width = 24.dp.toPx(),
                                    cap = StrokeCap.Round,
                                    join = StrokeJoin.Round,
                                ),
                            )
                            // Glossy inner paint streak
                            drawPath(
                                path = path,
                                color = Color.White.copy(alpha = 0.35f),
                                style = Stroke(
                                    width = 7.dp.toPx(),
                                    cap = StrokeCap.Round,
                                    join = StrokeJoin.Round,
                                ),
                            )
                        }
                    }

                    strokes.forEach { drawStroke(it.points, it.color) }
                    if (currentPoints.isNotEmpty()) {
                        drawStroke(currentPoints, selectedColor)
                    }
                }
            }

            // Brush colors + Clear / Done buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Chunky brush color dots (48dp touch target)
                brushColors.forEach { col ->
                    val active = col == selectedColor
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(col)
                            .border(
                                width = if (active) 4.dp else 2.dp,
                                color = if (active) InkDark else CardWhite,
                                shape = CircleShape,
                            )
                            .clickable { selectedColor = col },
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Glossy3DButton(
                    onClick = {
                        strokes.clear()
                        currentPoints = emptyList()
                        totalDistance = 0f
                    },
                    color = CoralOrange,
                    lipColor = CoralOrangeDark,
                    height = 50.dp,
                    cornerRadius = 25.dp,
                    lipHeight = 5.dp,
                    testTag = "tracing_clear_button",
                    modifier = Modifier.width(64.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteSweep,
                        contentDescription = stringResource(R.string.tracing_clear),
                        tint = CardWhite,
                        modifier = Modifier.size(26.dp),
                    )
                }
                Glossy3DButton(
                    onClick = onComplete,
                    color = LeafGreen,
                    lipColor = LeafGreenDark,
                    height = 50.dp,
                    cornerRadius = 25.dp,
                    lipHeight = 5.dp,
                    testTag = "tracing_done_button",
                    modifier = Modifier.width(126.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = CardWhite,
                            modifier = Modifier.size(22.dp),
                        )
                        Text(
                            text = stringResource(R.string.tracing_done),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                fontSize = 17.sp,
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
private fun DottedGuideGlyph(
    glyph: String,
    isHindi: Boolean,
    guideColor: Color,
) {
    val dashEffect = remember {
        PathEffect.dashPathEffect(floatArrayOf(16f, 16f), 0f)
    }
    Box(contentAlignment = Alignment.Center) {
        // Ultra-soft solid tinted silhouette inside
        Text(
            text = glyph,
            style = LocalTextStyle.current.copy(
                fontFamily = if (isHindi) DevanagariFontFamily else FredokaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 136.sp,
                color = guideColor.copy(alpha = 0.16f),
            ),
        )
        // Dotted textbook tracing outline
        Text(
            text = glyph,
            style = LocalTextStyle.current.copy(
                fontFamily = if (isHindi) DevanagariFontFamily else FredokaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 136.sp,
                color = guideColor,
                drawStyle = Stroke(
                    width = 7f,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                    pathEffect = dashEffect,
                ),
            ),
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathsGameScreen(
    level: Int,
    totalStars: Int,
    onSpeak: (String) -> Unit,
    onComplete: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val rounds = GuruCurriculum.mathsRoundsByLevel[level] ?: GuruCurriculum.mathsRoundsByLevel.getValue(1)
    var roundIndex by remember { mutableIntStateOf(0) }
    var countedSet by remember { mutableStateOf(setOf<Int>()) }
    var feedbackState by remember { mutableStateOf<Boolean?>(null) } // true=correct, false=try again
    var wrongOption by remember { mutableStateOf<Int?>(null) }
    var triggerAdvance by remember { mutableStateOf(false) }

    val currentRound = rounds[roundIndex]

    LaunchedEffect(triggerAdvance) {
        if (triggerAdvance) {
            delay(950L)
            triggerAdvance = false
            feedbackState = null
            wrongOption = null
            countedSet = emptySet()
            if (roundIndex < rounds.lastIndex) {
                roundIndex++
            } else {
                onComplete()
            }
        }
    }

    PastelSkyBackground(
        topColor = LeafGreenSoft,
        bottomColor = Color(0xFFFFF9EC),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ActivityTopBar(
                title = stringResource(R.string.maths_prompt),
                stars = totalStars,
                accentColor = LeafGreen,
                accentDark = LeafGreenDark,
                onBack = onBack,
                onSpeak = {
                    onSpeak("Count the red apples and tap the right number!")
                },
            )

            // Top progress dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 8.dp),
            ) {
                rounds.forEachIndexed { idx, _ ->
                    val done = idx < roundIndex
                    val active = idx == roundIndex
                    Box(
                        modifier = Modifier
                            .size(if (active) 18.dp else 14.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    done -> StarGold
                                    active -> LeafGreen
                                    else -> Color(0xFFD1DEE9)
                                },
                            )
                            .border(2.dp, CardWhite, CircleShape),
                    )
                }
            }

            // Question bubble + owl mascot
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OwlMascotView(
                    pose = if (feedbackState == true) OwlPose.CELEBRATE else OwlPose.GUIDING,
                    size = 86.dp,
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .shadow(5.dp, RoundedCornerShape(24.dp), spotColor = LeafGreenDark.copy(alpha = 0.16f))
                        .clip(RoundedCornerShape(24.dp))
                        .background(CardWhite)
                        .border(2.5.dp, LeafGreen.copy(alpha = 0.45f), RoundedCornerShape(24.dp))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                ) {
                    Column {
                        Text(
                            text = when (feedbackState) {
                                true -> "Bahut Sahi! (${currentRound.appleCount})"
                                false -> "Phir se gino! Try again"
                                else -> stringResource(R.string.maths_question)
                            },
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = if (feedbackState == true) LeafGreenDark else InkDark,
                                fontSize = 20.sp,
                            ),
                        )
                        Text(
                            text = if (countedSet.isNotEmpty()) {
                                "Counted: ${countedSet.size}"
                            } else {
                                currentRound.hintText
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(color = InkMedium),
                        )
                    }
                }
            }

            // Big airy apple-counting card (tappable apples!)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .shadow(8.dp, RoundedCornerShape(32.dp), spotColor = LeafGreenDark.copy(alpha = 0.16f))
                    .clip(RoundedCornerShape(32.dp))
                    .background(CardWhite.copy(alpha = 0.96f))
                    .border(3.5.dp, LeafGreen.copy(alpha = 0.4f), RoundedCornerShape(32.dp))
                    .padding(18.dp),
                contentAlignment = Alignment.Center,
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterVertically),
                ) {
                    for (i in 1..currentRound.appleCount) {
                        val isCounted = i in countedSet
                        val appleScale by animateFloatAsState(
                            targetValue = if (isCounted) 1.12f else 1f,
                            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                            label = "apple_scale_$i",
                        )
                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .scale(appleScale)
                                .size(76.dp)
                                .clickable {
                                    countedSet = if (isCounted) countedSet - i else countedSet + i
                                    val newCount = countedSet.size
                                    if (newCount > 0) onSpeak(newCount.toString())
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            AppleVector(modifier = Modifier.size(72.dp))
                            androidx.compose.animation.AnimatedVisibility(
                                visible = isCounted,
                                enter = fadeIn() + scaleIn(
                                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                                ),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(SunnyYellow)
                                        .border(2.dp, CardWhite, CircleShape),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = "${countedSet.toList().indexOf(i) + 1}",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontFamily = FredokaFontFamily,
                                            color = InkDark,
                                            fontSize = 15.sp,
                                        ),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3 big glossy answer number buttons ("4", "5", "6")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                val buttonColors = listOf(
                    SkyBlue to SkyBlueDark,
                    LeafGreen to LeafGreenDark,
                    CoralOrange to CoralOrangeDark,
                )
                currentRound.options.forEachIndexed { idx, option ->
                    val isRightHighlight = feedbackState == true && option == currentRound.appleCount
                    val isWrongHighlight = wrongOption == option
                    val (col, lip) = when {
                        isRightHighlight -> LeafGreen to LeafGreenDark
                        isWrongHighlight -> Color(0xFFD77A7A) to Color(0xFFA94D4D)
                        else -> buttonColors[idx % buttonColors.size]
                    }
                    Glossy3DButton(
                        onClick = {
                            if (feedbackState == true) return@Glossy3DButton
                            if (option == currentRound.appleCount) {
                                feedbackState = true
                                wrongOption = null
                                onSpeak("Shabash! $option apples!")
                                triggerAdvance = true
                            } else {
                                feedbackState = false
                                wrongOption = option
                                onSpeak("Try counting again!")
                            }
                        },
                        color = col,
                        lipColor = lip,
                        height = 84.dp,
                        cornerRadius = 28.dp,
                        lipHeight = 9.dp,
                        testTag = "maths_option_$option",
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = "$option",
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontFamily = FredokaFontFamily,
                                fontSize = 38.sp,
                                color = CardWhite,
                            ),
                        )
                    }
                }
            }
        }
    }
}

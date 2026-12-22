package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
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
import com.example.ui.theme.NunitoFontFamily
import com.example.ui.theme.PeachTintBackground
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SoftLavender
import com.example.ui.theme.SoftLavenderDark
import com.example.ui.theme.SoftLavenderSoft
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.SunnyYellowDark
import com.example.ui.theme.SunnyYellowSoft
import kotlin.math.hypot

@Composable
fun PhonicsGameScreen(
    level: Int,
    totalStars: Int,
    onSpeak: (String) -> Unit,
    onComplete: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val card = GuruCurriculum.phonicsByLevel[level] ?: GuruCurriculum.phonicsByLevel.getValue(1)
    var wrongChoice by remember { mutableStateOf<String?>(null) }

    val pulse by rememberInfiniteTransition(label = "sound_pulse").animateFloat(
        initialValue = 0.9f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pulse",
    )

    PastelSkyBackground(topColor = SunnyYellowSoft, bottomColor = Color(0xFFFFFAEC)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ActivityTopBar(
                title = "PHONICS · Sounds",
                stars = totalStars,
                accentColor = SunnyYellow,
                accentDark = SunnyYellowDark,
                onBack = onBack,
                onSpeak = { onSpeak("${card.englishLetter} says ${card.soundCue}") },
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Big glossy sound hero card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .padding(horizontal = 20.dp)
                    .shadow(8.dp, RoundedCornerShape(32.dp), spotColor = SunnyYellowDark.copy(alpha = 0.25f))
                    .clip(RoundedCornerShape(32.dp))
                    .background(CardWhite)
                    .border(4.dp, SunnyYellow, RoundedCornerShape(32.dp))
                    .clickable { onSpeak("${card.englishLetter} for ${card.words.first().first}") }
                    .padding(vertical = 22.dp, horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(contentAlignment = Alignment.Center) {
                        Canvas(modifier = Modifier.size(132.dp)) {
                            drawCircle(
                                color = SunnyYellow.copy(alpha = 0.20f),
                                radius = size.minDimension * 0.48f * pulse,
                            )
                        }
                        Text(
                            text = "${card.englishLetter} / ${card.hindiLetter}",
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 54.sp,
                            color = InkDark,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SunnyYellow)
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            tint = InkDark,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = card.soundCue,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FredokaFontFamily,
                                color = InkDark,
                            ),
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                    ) {
                        card.words.forEach { (eng, hin) ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(SunnyYellowSoft)
                                    .clickable { onSpeak("$eng! $hin") }
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                            ) {
                                Text(
                                    text = eng,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FredokaFontFamily,
                                        color = InkDark,
                                        fontSize = 15.sp,
                                    ),
                                )
                                Text(
                                    text = hin,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontFamily = DevanagariFontFamily,
                                        color = InkMedium,
                                        fontSize = 13.sp,
                                    ),
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OwlMascotView(pose = OwlPose.GUIDING, size = 76.dp)
                Text(
                    text = if (wrongChoice != null) "Try again! Listen to the sound." else card.quizPrompt,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.ExtraBold,
                        color = InkDark,
                    ),
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                val cols = listOf(SkyBlue to SkyBlueDark, LeafGreen to LeafGreenDark, CoralOrange to CoralOrangeDark)
                card.options.forEachIndexed { i, opt ->
                    val (c, d) = if (wrongChoice == opt) Color(0xFFD77A7A) to Color(0xFFA94D4D) else cols[i % cols.size]
                    Glossy3DButton(
                        onClick = {
                            if (opt == card.correctOption) {
                                onSpeak("Shabash! $opt!")
                                onComplete()
                            } else {
                                wrongChoice = opt
                                onSpeak("Listen again!")
                            }
                        },
                        color = c,
                        lipColor = d,
                        height = 76.dp,
                        cornerRadius = 26.dp,
                        lipHeight = 8.dp,
                        testTag = "phonics_option_$opt",
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = opt,
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontFamily = FredokaFontFamily,
                                color = CardWhite,
                            ),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun StoryViewerScreen(
    level: Int,
    totalStars: Int,
    onSpeak: (String) -> Unit,
    onComplete: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val pages = GuruCurriculum.storyPages
    var pageIndex by remember { mutableIntStateOf(0) }
    val page = pages[pageIndex]

    PastelSkyBackground(topColor = PeachTintBackground, bottomColor = Color(0xFFFFFAEC)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ActivityTopBar(
                title = "KAHANI · Story $level",
                stars = totalStars,
                accentColor = CoralOrange,
                accentDark = CoralOrangeDark,
                onBack = onBack,
                onSpeak = { onSpeak("${page.pageTitle}. ${page.body}") },
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .shadow(10.dp, RoundedCornerShape(30.dp), spotColor = CoralOrangeDark.copy(alpha = 0.22f))
                    .clip(RoundedCornerShape(30.dp))
                    .background(CardWhite)
                    .border(4.dp, CoralOrange.copy(alpha = 0.5f), RoundedCornerShape(30.dp))
                    .padding(14.dp),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = R.drawable.img_story_lion),
                        contentDescription = stringResource(R.string.cd_story_lion),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                            .clip(RoundedCornerShape(22.dp)),
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = page.pageTitle,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontFamily = FredokaFontFamily,
                            color = CoralOrangeDark,
                        ),
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = page.body,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontFamily = NunitoFontFamily,
                            color = InkDark,
                            fontSize = 18.sp,
                            lineHeight = 26.sp,
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 8.dp),
                    )
                    if (page.moral != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .background(SunnyYellowSoft)
                                .border(2.dp, SunnyYellow, RoundedCornerShape(18.dp))
                                .padding(horizontal = 14.dp, vertical = 8.dp),
                        ) {
                            Text(
                                text = page.moral,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = InkDark,
                                ),
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        pages.forEachIndexed { idx, _ ->
                            Box(
                                modifier = Modifier
                                    .size(if (idx == pageIndex) 14.dp else 10.dp)
                                    .clip(CircleShape)
                                    .background(if (idx == pageIndex) CoralOrange else Color(0xFFE0D2C9)),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (pageIndex > 0) {
                    Glossy3DButton(
                        onClick = { pageIndex-- },
                        color = SkyBlue,
                        lipColor = SkyBlueDark,
                        height = 58.dp,
                        cornerRadius = 29.dp,
                        lipHeight = 6.dp,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = "Pichhe",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = CardWhite,
                            ),
                        )
                    }
                }
                Glossy3DButton(
                    onClick = {
                        if (pageIndex < pages.lastIndex) {
                            pageIndex++
                        } else {
                            onComplete()
                        }
                    },
                    color = LeafGreen,
                    lipColor = LeafGreenDark,
                    height = 58.dp,
                    cornerRadius = 29.dp,
                    lipHeight = 6.dp,
                    testTag = "story_next_button",
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = if (pageIndex < pages.lastIndex) "Aage" else "Khatam!",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FredokaFontFamily,
                            color = CardWhite,
                        ),
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun ColoringGameScreen(
    level: Int,
    totalStars: Int,
    onSpeak: (String) -> Unit,
    onComplete: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val palette = listOf(SkyBlue, SoftLavender, CoralOrange, SunnyYellow, LeafGreen, Color(0xFFF49AC1))
    var selectedColor by remember { mutableStateOf(SoftLavender) }
    val partColors = remember {
        mutableStateMapOf(
            "leftEar" to Color(0xFFF4EFFE),
            "rightEar" to Color(0xFFF4EFFE),
            "body" to Color(0xFFF9F7FD),
            "head" to Color(0xFFF9F7FD),
            "trunk" to Color(0xFFF4EFFE),
            "hat" to Color(0xFFFFF4D1),
        )
    }

    PastelSkyBackground(topColor = SoftLavenderSoft, bottomColor = Color(0xFFFFFAEC)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ActivityTopBar(
                title = "RANG BHARO · Hathi $level",
                stars = totalStars,
                accentColor = SoftLavender,
                accentDark = SoftLavenderDark,
                onBack = onBack,
                onSpeak = { onSpeak("Pick a color and tap the baby elephant to paint!") },
            )

            Text(
                text = "Tap any part of the cute elephant to paint!",
                style = MaterialTheme.typography.bodyLarge.copy(color = InkMedium),
                modifier = Modifier.padding(vertical = 4.dp),
            )

            // Interactive tap-to-color baby elephant Canvas
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .shadow(8.dp, RoundedCornerShape(32.dp), spotColor = SoftLavenderDark.copy(alpha = 0.2f))
                    .clip(RoundedCornerShape(32.dp))
                    .background(CardWhite)
                    .border(4.dp, SoftLavender.copy(alpha = 0.55f), RoundedCornerShape(32.dp))
                    .testTag("coloring_canvas"),
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(selectedColor) {
                            detectTapGestures { tap ->
                                val w = size.width.toFloat()
                                val h = size.height.toFloat()
                                val nx = tap.x / w
                                val ny = tap.y / h
                                when {
                                    hypot(nx - 0.50f, ny - 0.16f) < 0.12f -> partColors["hat"] = selectedColor
                                    hypot(nx - 0.24f, ny - 0.36f) < 0.16f -> partColors["leftEar"] = selectedColor
                                    hypot(nx - 0.76f, ny - 0.36f) < 0.16f -> partColors["rightEar"] = selectedColor
                                    hypot(nx - 0.50f, ny - 0.52f) < 0.10f -> partColors["trunk"] = selectedColor
                                    hypot(nx - 0.50f, ny - 0.38f) < 0.22f -> partColors["head"] = selectedColor
                                    else -> partColors["body"] = selectedColor
                                }
                            }
                        },
                ) {
                    val w = size.width
                    val h = size.height
                    val outline = InkDark

                    // Soft pastel grass mound
                    drawOval(
                        color = Color(0xFFE3F7E4),
                        topLeft = Offset(w * 0.08f, h * 0.78f),
                        size = Size(w * 0.84f, h * 0.18f),
                    )

                    // Ears
                    val earStroke = Stroke(width = 5.dp.toPx())
                    drawCircle(partColors["leftEar"] ?: CardWhite, radius = w * 0.16f, center = Offset(w * 0.24f, h * 0.36f))
                    drawCircle(outline, radius = w * 0.16f, center = Offset(w * 0.24f, h * 0.36f), style = earStroke)
                    drawCircle(partColors["rightEar"] ?: CardWhite, radius = w * 0.16f, center = Offset(w * 0.76f, h * 0.36f))
                    drawCircle(outline, radius = w * 0.16f, center = Offset(w * 0.76f, h * 0.36f), style = earStroke)

                    // Chubby body
                    val bodyRect = Offset(w * 0.26f, h * 0.50f)
                    val bodySize = Size(w * 0.48f, h * 0.32f)
                    drawRoundRect(
                        color = partColors["body"] ?: CardWhite,
                        topLeft = bodyRect,
                        size = bodySize,
                        cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
                    )
                    drawRoundRect(
                        color = outline,
                        topLeft = bodyRect,
                        size = bodySize,
                        cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
                        style = earStroke,
                    )

                    // Cute legs
                    drawRoundRect(partColors["body"] ?: CardWhite, Offset(w * 0.31f, h * 0.74f), Size(w * 0.14f, h * 0.13f), CornerRadius(24f, 24f))
                    drawRoundRect(outline, Offset(w * 0.31f, h * 0.74f), Size(w * 0.14f, h * 0.13f), CornerRadius(24f, 24f), style = earStroke)
                    drawRoundRect(partColors["body"] ?: CardWhite, Offset(w * 0.55f, h * 0.74f), Size(w * 0.14f, h * 0.13f), CornerRadius(24f, 24f))
                    drawRoundRect(outline, Offset(w * 0.55f, h * 0.74f), Size(w * 0.14f, h * 0.13f), CornerRadius(24f, 24f), style = earStroke)

                    // Round head
                    drawCircle(partColors["head"] ?: CardWhite, radius = w * 0.22f, center = Offset(w * 0.50f, h * 0.38f))
                    drawCircle(outline, radius = w * 0.22f, center = Offset(w * 0.50f, h * 0.38f), style = earStroke)

                    // Party hat
                    val hat = Path().apply {
                        moveTo(w * 0.50f, h * 0.08f)
                        lineTo(w * 0.39f, h * 0.21f)
                        lineTo(w * 0.61f, h * 0.21f)
                        close()
                    }
                    drawPath(hat, color = partColors["hat"] ?: SunnyYellow)
                    drawPath(hat, color = outline, style = earStroke)
                    drawCircle(CoralOrange, radius = 10.dp.toPx(), center = Offset(w * 0.50f, h * 0.08f))

                    // Eyes & rosy cheeks
                    drawCircle(outline, radius = w * 0.025f, center = Offset(w * 0.41f, h * 0.35f))
                    drawCircle(outline, radius = w * 0.025f, center = Offset(w * 0.59f, h * 0.35f))
                    drawCircle(Color.White, radius = w * 0.009f, center = Offset(w * 0.405f, h * 0.342f))
                    drawCircle(Color.White, radius = w * 0.009f, center = Offset(w * 0.585f, h * 0.342f))
                    drawCircle(Color(0xFFFFB2C1).copy(alpha = 0.7f), radius = w * 0.04f, center = Offset(w * 0.36f, h * 0.42f))
                    drawCircle(Color(0xFFFFB2C1).copy(alpha = 0.7f), radius = w * 0.04f, center = Offset(w * 0.64f, h * 0.42f))

                    // Curled trunk
                    val trunk = Path().apply {
                        moveTo(w * 0.50f, h * 0.40f)
                        quadraticTo(w * 0.48f, h * 0.62f, w * 0.60f, h * 0.60f)
                        quadraticTo(w * 0.65f, h * 0.59f, w * 0.62f, h * 0.52f)
                    }
                    drawPath(trunk, color = outline, style = Stroke(width = w * 0.115f, cap = StrokeCap.Round))
                    drawPath(trunk, color = partColors["trunk"] ?: CardWhite, style = Stroke(width = w * 0.085f, cap = StrokeCap.Round))
                }
            }

            // Palette row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                palette.forEach { col ->
                    val selected = col == selectedColor
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(if (selected) 50.dp else 42.dp)
                            .shadow(4.dp, CircleShape)
                            .clip(CircleShape)
                            .background(col)
                            .border(if (selected) 4.dp else 2.dp, if (selected) InkDark else CardWhite, CircleShape)
                            .clickable { selectedColor = col },
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Glossy3DButton(
                    onClick = {
                        partColors["leftEar"] = Color(0xFFF4EFFE)
                        partColors["rightEar"] = Color(0xFFF4EFFE)
                        partColors["body"] = Color(0xFFF9F7FD)
                        partColors["head"] = Color(0xFFF9F7FD)
                        partColors["trunk"] = Color(0xFFF4EFFE)
                        partColors["hat"] = Color(0xFFFFF4D1)
                    },
                    color = CoralOrange,
                    lipColor = CoralOrangeDark,
                    height = 54.dp,
                    cornerRadius = 27.dp,
                    lipHeight = 6.dp,
                    modifier = Modifier.width(72.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Reset colors",
                        tint = CardWhite,
                        modifier = Modifier.size(26.dp),
                    )
                }
                Glossy3DButton(
                    onClick = onComplete,
                    color = LeafGreen,
                    lipColor = LeafGreenDark,
                    height = 54.dp,
                    cornerRadius = 27.dp,
                    lipHeight = 6.dp,
                    testTag = "coloring_done_button",
                    modifier = Modifier.weight(1f),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = CardWhite,
                            modifier = Modifier.size(24.dp),
                        )
                        Text(
                            text = stringResource(R.string.tracing_done),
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

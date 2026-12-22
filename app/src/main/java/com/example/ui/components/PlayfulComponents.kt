package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CloudWhite
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMedium
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.NunitoFontFamily
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SkyTintBackground
import com.example.ui.theme.SoftLavender
import com.example.ui.theme.StarEmpty
import com.example.ui.theme.StarGold
import com.example.ui.theme.StarGoldDark
import com.example.ui.theme.SunnyYellow
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class OwlPose { WAVING, GUIDING, CELEBRATE }

@Composable
fun PastelSkyBackground(
    modifier: Modifier = Modifier,
    topColor: Color = SkyTintBackground,
    bottomColor: Color = CreamBackground,
    content: @Composable BoxScope.() -> Unit,
) {
    val infinite = rememberInfiniteTransition(label = "sky_drift")
    val drift by infinite.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "cloud_drift",
    )
    val twinkle by infinite.animateFloat(
        initialValue = 0.45f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "star_twinkle",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(topColor, CreamBackground, bottomColor),
                ),
            ),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Fluffy pastel clouds
            drawCloud(Offset(w * 0.14f + drift * 2f, h * 0.11f), w * 0.18f, CloudWhite)
            drawCloud(Offset(w * 0.86f - drift * 1.5f, h * 0.15f), w * 0.22f, CloudWhite)
            drawCloud(Offset(w * 0.12f - drift, h * 0.78f), w * 0.20f, CloudWhite.copy(alpha = 0.7f))
            drawCloud(Offset(w * 0.88f + drift, h * 0.86f), w * 0.24f, CloudWhite.copy(alpha = 0.75f))

            // Playful confetti specks
            val specks = listOf(
                Triple(0.08f, 0.28f, SunnyYellow),
                Triple(0.92f, 0.31f, CoralOrange),
                Triple(0.22f, 0.60f, LeafGreen),
                Triple(0.79f, 0.65f, SoftLavender),
                Triple(0.50f, 0.08f, SkyBlue.copy(alpha = 0.55f)),
                Triple(0.16f, 0.46f, CoralOrange.copy(alpha = 0.6f)),
                Triple(0.84f, 0.48f, SunnyYellow.copy(alpha = 0.75f)),
                Triple(0.35f, 0.91f, SkyBlue.copy(alpha = 0.5f)),
                Triple(0.68f, 0.93f, CoralOrange.copy(alpha = 0.55f)),
            )
            specks.forEachIndexed { idx, (fx, fy, color) ->
                val radius = if (idx % 2 == 0) 7.dp.toPx() else 5.dp.toPx()
                drawCircle(
                    color = color.copy(alpha = 0.55f),
                    radius = radius,
                    center = Offset(w * fx, h * fy),
                )
            }

            // Tiny twinkling 4-point stars
            val stars = listOf(
                Offset(w * 0.24f, h * 0.22f),
                Offset(w * 0.75f, h * 0.24f),
                Offset(w * 0.15f, h * 0.66f),
                Offset(w * 0.85f, h * 0.74f),
                Offset(w * 0.62f, h * 0.09f),
            )
            stars.forEachIndexed { i, center ->
                val factor = if (i % 2 == 0) twinkle else 1.45f - twinkle
                drawSparkleStar(center, 9.dp.toPx() * factor, StarGold.copy(alpha = 0.65f))
            }

            // Subtle rounded pastel ground hill at the very bottom
            val hillPath = Path().apply {
                moveTo(0f, h * 0.94f)
                quadraticTo(w * 0.25f, h * 0.90f, w * 0.5f, h * 0.93f)
                quadraticTo(w * 0.78f, h * 0.96f, w, h * 0.91f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(hillPath, color = SkyBlueSoft.copy(alpha = 0.45f))
        }
        content()
    }
}

private fun DrawScope.drawCloud(center: Offset, width: Float, color: Color) {
    val r = width * 0.28f
    drawCircle(color = color, radius = r, center = center.copy(x = center.x - r * 0.9f, y = center.y + r * 0.15f))
    drawCircle(color = color, radius = r * 1.25f, center = center.copy(y = center.y - r * 0.12f))
    drawCircle(color = color, radius = r * 0.95f, center = center.copy(x = center.x + r * 0.95f, y = center.y + r * 0.12f))
    drawRoundRect(
        color = color,
        topLeft = Offset(center.x - r * 1.7f, center.y),
        size = Size(r * 3.4f, r * 1.1f),
        cornerRadius = CornerRadius(r * 0.55f, r * 0.55f),
    )
}

fun DrawScope.drawSparkleStar(center: Offset, radius: Float, color: Color) {
    val inner = radius * 0.32f
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + inner, center.y - inner)
        lineTo(center.x + radius, center.y)
        lineTo(center.x + inner, center.y + inner)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - inner, center.y + inner)
        lineTo(center.x - radius, center.y)
        lineTo(center.x - inner, center.y - inner)
        close()
    }
    drawPath(path, color = color)
}

fun DrawScope.drawFivePointStar(center: Offset, outerRadius: Float, color: Color, strokeColor: Color? = null) {
    val innerRadius = outerRadius * 0.48f
    val path = Path().apply {
        for (i in 0 until 10) {
            val angle = (-90.0 + i * 36.0) * PI / 180.0
            val r = if (i % 2 == 0) outerRadius else innerRadius
            val x = center.x + (r * cos(angle)).toFloat()
            val y = center.y + (r * sin(angle)).toFloat()
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
    drawPath(path, color = color)
    if (strokeColor != null) {
        drawPath(path, color = strokeColor, style = Stroke(width = 3.dp.toPx(), join = StrokeJoin.Round))
    }
}

@Composable
fun Glossy3DButton(
    onClick: () -> Unit,
    color: Color,
    lipColor: Color,
    modifier: Modifier = Modifier,
    height: Dp = 64.dp,
    cornerRadius: Dp = 32.dp,
    lipHeight: Dp = 7.dp,
    enabled: Boolean = true,
    testTag: String? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (pressed && enabled) lipHeight - 2.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "btn_press",
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.97f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "btn_scale",
    )

    val shape = RoundedCornerShape(cornerRadius)
    val activeColor = if (enabled) color else StarEmpty
    val activeLip = if (enabled) lipColor else Color(0xFFB5C2CF)

    Box(
        modifier = modifier
            .scale(scale)
            .height(height + lipHeight)
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .shadow(
                elevation = if (pressed) 2.dp else 8.dp,
                shape = shape,
                ambientColor = activeLip.copy(alpha = 0.4f),
                spotColor = activeLip.copy(alpha = 0.45f),
            )
            .clip(shape)
            .background(activeLip)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .offset(y = pressOffset)
                .clip(shape)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            activeColor.copy(alpha = 0.92f).let { Color.lerpCompat(it, Color.White, 0.22f) },
                            activeColor,
                        ),
                    ),
                )
                .border(2.dp, Color.White.copy(alpha = 0.45f), shape)
                .drawBehind {
                    // Glossy curved specular highlight strip near top
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.30f),
                        topLeft = Offset(size.width * 0.08f, 4.dp.toPx()),
                        size = Size(size.width * 0.84f, size.height * 0.36f),
                        cornerRadius = CornerRadius(size.height * 0.35f, size.height * 0.35f),
                    )
                    // Bright small bubble sheen
                    drawOval(
                        color = Color.White.copy(alpha = 0.38f),
                        topLeft = Offset(size.width * 0.12f, 6.dp.toPx()),
                        size = Size(28.dp.toPx(), 8.dp.toPx()),
                    )
                },
            contentAlignment = Alignment.Center,
            content = content,
        )
    }
}

private fun Color.Companion.lerpCompat(start: Color, stop: Color, fraction: Float): Color {
    val t = fraction.coerceIn(0f, 1f)
    return Color(
        red = start.red + (stop.red - start.red) * t,
        green = start.green + (stop.green - start.green) * t,
        blue = start.blue + (stop.blue - start.blue) * t,
        alpha = start.alpha + (stop.alpha - start.alpha) * t,
    )
}

@Composable
fun Glossy3DCard(
    color: Color,
    lipColor: Color,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 28.dp,
    lipHeight: Dp = 7.dp,
    onClick: (() -> Unit)? = null,
    testTag: String? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (pressed && onClick != null) lipHeight - 2.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "card_press",
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed && onClick != null) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "card_scale",
    )
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .scale(scale)
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .shadow(
                elevation = if (pressed) 2.dp else 10.dp,
                shape = shape,
                ambientColor = lipColor.copy(alpha = 0.35f),
                spotColor = lipColor.copy(alpha = 0.42f),
            )
            .clip(shape)
            .background(lipColor)
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        role = Role.Button,
                        onClick = onClick,
                    )
                } else {
                    Modifier
                },
            )
            .padding(bottom = lipHeight),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = pressOffset)
                .clip(shape)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.lerpCompat(color, Color.White, 0.24f),
                            color,
                        ),
                    ),
                )
                .border(2.5.dp, Color.White.copy(alpha = 0.55f), shape)
                .drawBehind {
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.24f),
                        topLeft = Offset(size.width * 0.07f, 6.dp.toPx()),
                        size = Size(size.width * 0.86f, size.height * 0.26f),
                        cornerRadius = CornerRadius(cornerRadius.toPx(), cornerRadius.toPx()),
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = 0.28f),
                        radius = 12.dp.toPx(),
                        center = Offset(size.width * 0.14f, 16.dp.toPx()),
                    )
                },
            content = content,
        )
    }
}

@Composable
fun OutlinedPlayfulTitle(
    text: String,
    fontSize: TextUnit,
    fillColor: Color,
    outlineColor: Color = CardWhite,
    shadowColor: Color = SkyBlueDark.copy(alpha = 0.28f),
    strokeWidth: Float = 14f,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        // Soft drop depth
        Text(
            text = text,
            style = LocalTextStyle.current.copy(
                fontFamily = FredokaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = fontSize,
                lineHeight = fontSize * 1.1f,
                color = shadowColor,
                drawStyle = Stroke(width = strokeWidth + 2f, join = StrokeJoin.Round),
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.offset(y = 4.dp),
        )
        // Outer crisp outline
        Text(
            text = text,
            style = LocalTextStyle.current.copy(
                fontFamily = FredokaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = fontSize,
                lineHeight = fontSize * 1.1f,
                color = outlineColor,
                drawStyle = Stroke(width = strokeWidth, join = StrokeJoin.Round),
            ),
            textAlign = TextAlign.Center,
        )
        // Inner cheerful fill
        Text(
            text = text,
            style = LocalTextStyle.current.copy(
                fontFamily = FredokaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = fontSize,
                lineHeight = fontSize * 1.1f,
                color = fillColor,
            ),
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun StarBadge(
    stars: Int,
    modifier: Modifier = Modifier,
) {
    val starsCd = stringResource(R.string.cd_stars)
    Row(
        modifier = modifier
            .shadow(6.dp, CircleShape, spotColor = StarGoldDark.copy(alpha = 0.35f))
            .clip(CircleShape)
            .background(CardWhite)
            .border(2.5.dp, StarGold, CircleShape)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Brush.verticalGradient(listOf(SunnyYellow, StarGoldDark))),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = starsCd,
                tint = CardWhite,
                modifier = Modifier.size(18.dp),
            )
        }
        Text(
            text = stringResource(R.string.stars_label, stars),
            style = MaterialTheme.typography.titleLarge.copy(
                fontFamily = FredokaFontFamily,
                fontSize = 20.sp,
                color = InkDark,
            ),
        )
    }
}

@Composable
fun ParentCornerButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cd = stringResource(R.string.cd_parent_corner)
    Row(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag("parent_corner_button")
            .shadow(5.dp, CircleShape, spotColor = SkyBlueDark.copy(alpha = 0.25f))
            .clip(CircleShape)
            .background(CardWhite)
            .border(2.dp, SoftLavender.copy(alpha = 0.6f), CircleShape)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(contentAlignment = Alignment.BottomEnd) {
            Icon(
                imageVector = Icons.Rounded.Settings,
                contentDescription = cd,
                tint = SoftLavender,
                modifier = Modifier.size(20.dp),
            )
            Icon(
                imageVector = Icons.Rounded.Lock,
                contentDescription = null,
                tint = InkDark,
                modifier = Modifier
                    .size(11.dp)
                    .offset(x = 2.dp, y = 2.dp)
                    .clip(CircleShape)
                    .background(SunnyYellow),
            )
        }
        Text(
            text = stringResource(R.string.parent_corner),
            style = MaterialTheme.typography.labelLarge.copy(
                fontFamily = NunitoFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 13.sp,
                color = InkDark,
            ),
        )
    }
}

@Composable
fun BouncyRoundIconButton(
    icon: ImageVector,
    contentDescription: String,
    color: Color,
    lipColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 52.dp,
    tint: Color = CardWhite,
    testTag: String? = null,
) {
    Glossy3DButton(
        onClick = onClick,
        color = color,
        lipColor = lipColor,
        height = size - 5.dp,
        cornerRadius = size / 2,
        lipHeight = 5.dp,
        testTag = testTag,
        modifier = modifier.width(size),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(26.dp),
        )
    }
}

@Composable
fun ActivityTopBar(
    title: String,
    stars: Int,
    onBack: () -> Unit,
    onSpeak: (() -> Unit)? = null,
    accentColor: Color = SkyBlue,
    accentDark: Color = SkyBlueDark,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        BouncyRoundIconButton(
            icon = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.cd_back),
            color = CardWhite,
            lipColor = Color(0xFFCCD9E6),
            tint = InkDark,
            onClick = onBack,
            testTag = "back_button",
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FredokaFontFamily,
                    color = InkDark,
                ),
            )
        }
        if (onSpeak != null) {
            BouncyRoundIconButton(
                icon = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = stringResource(R.string.cd_speak),
                color = accentColor,
                lipColor = accentDark,
                onClick = onSpeak,
                testTag = "speaker_button",
            )
        }
        StarBadge(stars = stars)
    }
}

@Composable
fun ThreeStarSlots(
    earnedStars: Int,
    modifier: Modifier = Modifier,
    starSize: Dp = 24.dp,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.Bottom,
    ) {
        for (i in 1..3) {
            val filled = i <= earnedStars
            val isCenter = i == 2
            Box(
                modifier = Modifier
                    .offset(y = if (isCenter) (-4).dp else 0.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Star,
                    contentDescription = null,
                    tint = if (filled) StarGold else StarEmpty,
                    modifier = Modifier.size(if (isCenter) starSize + 4.dp else starSize),
                )
            }
        }
    }
}

@Composable
fun OwlMascotView(
    pose: OwlPose,
    modifier: Modifier = Modifier,
    size: Dp = 200.dp,
    bounce: Boolean = true,
) {
    val infinite = rememberInfiniteTransition(label = "owl_idle")
    val bob by infinite.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (pose == OwlPose.CELEBRATE) 520 else 1400,
                easing = FastOutSlowInEasing,
            ),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "owl_bob",
    )
    val tilt by infinite.animateFloat(
        initialValue = if (pose == OwlPose.CELEBRATE) -5f else -2f,
        targetValue = if (pose == OwlPose.CELEBRATE) 5f else 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (pose == OwlPose.CELEBRATE) 600 else 1800,
                easing = FastOutSlowInEasing,
            ),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "owl_tilt",
    )

    val drawableRes = when (pose) {
        OwlPose.WAVING -> R.drawable.img_owl_waving
        OwlPose.GUIDING -> R.drawable.img_owl_guiding
        OwlPose.CELEBRATE -> R.drawable.img_owl_celebrate
    }

    Image(
        painter = painterResource(id = drawableRes),
        contentDescription = stringResource(R.string.cd_owl_mascot),
        contentScale = ContentScale.Fit,
        modifier = modifier
            .size(size)
            .offset(y = if (bounce) bob.dp else 0.dp)
            .rotate(if (bounce) tilt else 0f),
    )
}

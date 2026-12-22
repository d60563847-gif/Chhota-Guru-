package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Create
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AgeBand
import com.example.data.Subject
import com.example.ui.components.Glossy3DCard
import com.example.ui.components.OwlMascotView
import com.example.ui.components.OwlPose
import com.example.ui.components.ParentCornerButton
import com.example.ui.components.PastelSkyBackground
import com.example.ui.components.StarBadge
import com.example.ui.theme.AppleLeaf
import com.example.ui.theme.AppleRed
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMedium
import com.example.ui.theme.NunitoFontFamily
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SoftLavender
import com.example.ui.theme.SunnyYellow

@Composable
fun HomeHubScreen(
    stars: Int,
    ageBand: AgeBand,
    onSubjectClick: (Subject) -> Unit,
    onParentCornerClick: () -> Unit,
    onAgeBandClick: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    PastelSkyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Top bar: Star counter badge + locked Parent Corner button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                StarBadge(stars = stars)
                ParentCornerButton(onClick = onParentCornerClick)
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Friendly welcome strip with mini owl and tappable age band pill
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .shadow(5.dp, RoundedCornerShape(26.dp), spotColor = SkyBlue.copy(alpha = 0.14f))
                    .clip(RoundedCornerShape(26.dp))
                    .background(CardWhite.copy(alpha = 0.94f))
                    .border(2.dp, Color(0xFFE3EEF8), RoundedCornerShape(26.dp))
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    OwlMascotView(
                        pose = OwlPose.WAVING,
                        size = 56.dp,
                    )
                    Column {
                        Text(
                            text = "Kya Seekhein Aaj?",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = InkDark,
                                fontSize = 20.sp,
                            ),
                        )
                        Text(
                            text = "Pick a fun subject below",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = InkMedium,
                                fontSize = 13.sp,
                            ),
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(CircleShape)
                        .background(ageBand.color.copy(alpha = 0.15f))
                        .border(1.5.dp, ageBand.color.copy(alpha = 0.5f), CircleShape)
                        .clickable(onClick = onAgeBandClick)
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = ageBand.title,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontFamily = FredokaFontFamily,
                            color = ageBand.darkColor,
                            fontSize = 12.sp,
                        ),
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Responsive 5-subject glossy grid
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp),
            ) {
                val isWide = maxWidth >= 600.dp
                if (isWide) {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            SubjectTile(
                                subject = Subject.LIKHNA,
                                onClick = { onSubjectClick(Subject.LIKHNA) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(190.dp),
                            )
                            SubjectTile(
                                subject = Subject.PHONICS,
                                onClick = { onSubjectClick(Subject.PHONICS) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(190.dp),
                            )
                            SubjectTile(
                                subject = Subject.GANIT,
                                onClick = { onSubjectClick(Subject.GANIT) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(190.dp),
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            SubjectTile(
                                subject = Subject.KAHANI,
                                onClick = { onSubjectClick(Subject.KAHANI) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(180.dp),
                            )
                            SubjectTile(
                                subject = Subject.RANG_BHARO,
                                onClick = { onSubjectClick(Subject.RANG_BHARO) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(180.dp),
                            )
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            SubjectTile(
                                subject = Subject.LIKHNA,
                                onClick = { onSubjectClick(Subject.LIKHNA) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(182.dp),
                            )
                            SubjectTile(
                                subject = Subject.PHONICS,
                                onClick = { onSubjectClick(Subject.PHONICS) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(182.dp),
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            SubjectTile(
                                subject = Subject.GANIT,
                                onClick = { onSubjectClick(Subject.GANIT) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(182.dp),
                            )
                            SubjectTile(
                                subject = Subject.KAHANI,
                                onClick = { onSubjectClick(Subject.KAHANI) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(182.dp),
                            )
                        }
                        // Wide bottom centerpiece tile for Rang Bharo (Coloring)
                        WideColoringTile(
                            onClick = { onSubjectClick(Subject.RANG_BHARO) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(132.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SubjectTile(
    subject: Subject,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Glossy3DCard(
        color = subject.color,
        lipColor = subject.darkColor,
        cornerRadius = 28.dp,
        lipHeight = 8.dp,
        onClick = onClick,
        testTag = "subject_${subject.id}",
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center,
            ) {
                when (subject) {
                    Subject.LIKHNA -> LikhnaBadgeArt()
                    Subject.PHONICS -> PhonicsBadgeArt()
                    Subject.GANIT -> GanitBadgeArt()
                    Subject.KAHANI -> KahaniBadgeArt()
                    Subject.RANG_BHARO -> ElephantMiniArt()
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = subject.title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FredokaFontFamily,
                        fontSize = 20.sp,
                        color = CardWhite,
                    ),
                    textAlign = TextAlign.Center,
                )
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(CardWhite.copy(alpha = 0.25f))
                        .padding(horizontal = 10.dp, vertical = 2.dp),
                ) {
                    Text(
                        text = subject.subtitle,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontFamily = NunitoFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            color = CardWhite,
                            fontSize = 11.sp,
                        ),
                    )
                }
            }
        }
    }
}

@Composable
private fun WideColoringTile(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val subject = Subject.RANG_BHARO
    Glossy3DCard(
        color = subject.color,
        lipColor = subject.darkColor,
        cornerRadius = 28.dp,
        lipHeight = 8.dp,
        onClick = onClick,
        testTag = "subject_${subject.id}",
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(CardWhite.copy(alpha = 0.26f)),
                    contentAlignment = Alignment.Center,
                ) {
                    ElephantMiniArt(modifier = Modifier.size(60.dp))
                }
                Column {
                    Text(
                        text = subject.title,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontFamily = FredokaFontFamily,
                            fontSize = 24.sp,
                            color = CardWhite,
                        ),
                    )
                    Text(
                        text = "Color a cute baby elephant!",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = CardWhite.copy(alpha = 0.92f),
                        ),
                    )
                }
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(CardWhite.copy(alpha = 0.28f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Palette,
                        contentDescription = null,
                        tint = CardWhite,
                        modifier = Modifier.size(26.dp),
                    )
                }
                Icon(
                    imageVector = Icons.Rounded.Brush,
                    contentDescription = null,
                    tint = SunnyYellow,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun LikhnaBadgeArt() {
    Box(contentAlignment = Alignment.Center) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(CardWhite.copy(alpha = 0.95f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "अ",
                    fontFamily = DevanagariFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.sp,
                    color = SkyBlue,
                )
            }
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(CardWhite.copy(alpha = 0.95f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "A",
                    fontFamily = FredokaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.sp,
                    color = CoralOrange,
                )
            }
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(top = 46.dp, start = 76.dp)
                .size(30.dp)
                .clip(CircleShape)
                .background(SunnyYellow)
                .border(2.dp, CardWhite, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.Create,
                contentDescription = null,
                tint = InkDark,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun PhonicsBadgeArt() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(CardWhite.copy(alpha = 0.92f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Mic,
                    contentDescription = null,
                    tint = CoralOrange,
                    modifier = Modifier.size(22.dp),
                )
            }
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(CardWhite.copy(alpha = 0.35f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = null,
                    tint = CardWhite,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
        Box(
            modifier = Modifier
                .height(64.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(CardWhite.copy(alpha = 0.95f))
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "B/ब",
                fontFamily = FredokaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = InkDark,
            )
        }
    }
}

@Composable
private fun GanitBadgeArt() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            AppleVector(modifier = Modifier.size(38.dp))
            Icon(
                imageVector = Icons.Rounded.AddCircle,
                contentDescription = null,
                tint = CardWhite,
                modifier = Modifier.size(24.dp),
            )
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardWhite.copy(alpha = 0.95f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "123",
                    fontFamily = FredokaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = InkDark,
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.size(14.dp).clip(CircleShape).background(SunnyYellow))
            Box(modifier = Modifier.size(14.dp).clip(RoundedCornerShape(4.dp)).background(CoralOrange))
            Box(modifier = Modifier.size(14.dp).clip(CircleShape).background(CardWhite))
        }
    }
}

@Composable
private fun KahaniBadgeArt() {
    Box(contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(id = R.drawable.img_story_lion),
            contentDescription = stringResource(R.string.cd_story_lion),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 112.dp, height = 78.dp)
                .clip(RoundedCornerShape(18.dp))
                .border(3.dp, CardWhite, RoundedCornerShape(18.dp)),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(top = 52.dp, start = 82.dp)
                .size(30.dp)
                .clip(CircleShape)
                .background(SunnyYellow)
                .border(2.dp, CardWhite, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.MenuBook,
                contentDescription = null,
                tint = InkDark,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
fun AppleVector(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        // Stem
        drawLine(
            color = Color(0xFF6D4C41),
            start = Offset(w * 0.5f, h * 0.28f),
            end = Offset(w * 0.56f, h * 0.08f),
            strokeWidth = w * 0.08f,
            cap = StrokeCap.Round,
        )
        // Leaf
        val leafPath = Path().apply {
            moveTo(w * 0.54f, h * 0.18f)
            quadraticTo(w * 0.78f, h * 0.04f, w * 0.80f, h * 0.26f)
            quadraticTo(w * 0.62f, h * 0.30f, w * 0.54f, h * 0.18f)
            close()
        }
        drawPath(leafPath, color = AppleLeaf)
        // Plump apple body (two overlapping circles)
        drawCircle(color = AppleRed, radius = w * 0.31f, center = Offset(w * 0.36f, h * 0.58f))
        drawCircle(color = AppleRed, radius = w * 0.31f, center = Offset(w * 0.64f, h * 0.58f))
        drawRoundRect(
            color = AppleRed,
            topLeft = Offset(w * 0.25f, h * 0.42f),
            size = Size(w * 0.50f, h * 0.46f),
            cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
        )
        // Glossy white highlight
        drawOval(
            color = Color.White.copy(alpha = 0.55f),
            topLeft = Offset(w * 0.20f, h * 0.38f),
            size = Size(w * 0.16f, h * 0.24f),
        )
    }
}

@Composable
private fun ElephantMiniArt(modifier: Modifier = Modifier.size(56.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val skin = Color(0xFFE9E2F8)
        val earInner = Color(0xFFF6C2D9)
        // Ears
        drawCircle(skin, radius = w * 0.26f, center = Offset(w * 0.24f, h * 0.46f))
        drawCircle(earInner, radius = w * 0.16f, center = Offset(w * 0.24f, h * 0.46f))
        drawCircle(skin, radius = w * 0.26f, center = Offset(w * 0.76f, h * 0.46f))
        drawCircle(earInner, radius = w * 0.16f, center = Offset(w * 0.76f, h * 0.46f))
        // Head
        drawCircle(skin, radius = w * 0.32f, center = Offset(w * 0.5f, h * 0.48f))
        // Eyes
        drawCircle(InkDark, radius = w * 0.05f, center = Offset(w * 0.38f, h * 0.42f))
        drawCircle(InkDark, radius = w * 0.05f, center = Offset(w * 0.62f, h * 0.42f))
        // Cute cheeks
        drawCircle(Color(0xFFFFA8B8).copy(alpha = 0.7f), radius = w * 0.07f, center = Offset(w * 0.30f, h * 0.56f))
        drawCircle(Color(0xFFFFA8B8).copy(alpha = 0.7f), radius = w * 0.07f, center = Offset(w * 0.70f, h * 0.56f))
        // Curled trunk
        val trunk = Path().apply {
            moveTo(w * 0.50f, h * 0.52f)
            quadraticTo(w * 0.48f, h * 0.80f, w * 0.62f, h * 0.80f)
            quadraticTo(w * 0.68f, h * 0.80f, w * 0.66f, h * 0.70f)
        }
        drawPath(trunk, color = SoftLavender, style = Stroke(width = w * 0.13f, cap = StrokeCap.Round))
    }
}

package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AgeBand
import com.example.ui.components.Glossy3DButton
import com.example.ui.components.Glossy3DCard
import com.example.ui.components.OutlinedPlayfulTitle
import com.example.ui.components.OwlMascotView
import com.example.ui.components.OwlPose
import com.example.ui.components.PastelSkyBackground
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMedium
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LeafGreenDark
import com.example.ui.theme.NunitoFontFamily
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SkyTintBackground
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.SunnyYellowDark

@Composable
fun SplashScreen(
    onStartClick: () -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    PastelSkyBackground(
        topColor = Color(0xFFD6EEFF),
        bottomColor = Color(0xFFFFF8E6),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Hero logo + waving owl centerpiece
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center,
            ) {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn() + scaleIn(
                        initialScale = 0.72f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    ),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        // Soft glowing halo circle behind mascot
                        Canvas(modifier = Modifier.size(256.dp)) {
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        CardWhite.copy(alpha = 0.92f),
                                        SunnyYellow.copy(alpha = 0.25f),
                                        Color.Transparent,
                                    ),
                                ),
                                radius = size.minDimension / 2f,
                                center = Offset(size.width / 2f, size.height / 2f),
                            )
                        }
                        OwlMascotView(
                            pose = OwlPose.WAVING,
                            size = 240.dp,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn() + scaleIn(
                        initialScale = 0.85f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    ),
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            OutlinedPlayfulTitle(
                                text = "Chhota",
                                fontSize = 50.sp,
                                fillColor = SkyBlue,
                                outlineColor = CardWhite,
                                shadowColor = SkyBlueDark.copy(alpha = 0.35f),
                                strokeWidth = 18f,
                            )
                            OutlinedPlayfulTitle(
                                text = "Guru",
                                fontSize = 50.sp,
                                fillColor = CoralOrange,
                                outlineColor = CardWhite,
                                shadowColor = SunnyYellowDark.copy(alpha = 0.35f),
                                strokeWidth = 18f,
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .shadow(4.dp, CircleShape, spotColor = SkyBlue.copy(alpha = 0.2f))
                                .clip(CircleShape)
                                .background(CardWhite.copy(alpha = 0.92f))
                                .border(2.dp, SunnyYellow.copy(alpha = 0.7f), CircleShape)
                                .padding(horizontal = 18.dp, vertical = 8.dp),
                        ) {
                            Text(
                                text = stringResource(R.string.app_tagline),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = NunitoFontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = InkDark,
                                ),
                            )
                        }
                    }
                }
            }

            // Big glossy Leaf Green CTA button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 360.dp)
                    .padding(bottom = 20.dp),
                contentAlignment = Alignment.Center,
            ) {
                Glossy3DButton(
                    onClick = onStartClick,
                    color = LeafGreen,
                    lipColor = LeafGreenDark,
                    height = 72.dp,
                    cornerRadius = 36.dp,
                    lipHeight = 9.dp,
                    testTag = "start_button",
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(CardWhite.copy(alpha = 0.28f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = CardWhite,
                                modifier = Modifier.size(30.dp),
                            )
                        }
                        Text(
                            text = stringResource(R.string.btn_start),
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontFamily = FredokaFontFamily,
                                fontSize = 26.sp,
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
fun AgeBandSelectionScreen(
    selectedAgeBand: AgeBand,
    onSelectAgeBand: (AgeBand) -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    PastelSkyBackground(
        topColor = SkyTintBackground,
        bottomColor = Color(0xFFFFF5E4),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedPlayfulTitle(
                text = stringResource(R.string.age_band_title),
                fontSize = 34.sp,
                fillColor = SkyBlue,
                outlineColor = CardWhite,
                strokeWidth = 14f,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.age_band_subtitle),
                style = MaterialTheme.typography.titleMedium.copy(
                    color = InkMedium,
                ),
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Side-by-side 3 large colorful rounded cards (responsive for compact phones & wide tablets)
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 780.dp),
            ) {
                val isVeryNarrow = maxWidth < 340.dp
                if (isVeryNarrow) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        AgeBand.entries.forEach { band ->
                            AgeBandCard(
                                ageBand = band,
                                isSelected = band == selectedAgeBand,
                                onClick = { onSelectAgeBand(band) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp),
                            )
                        }
                    }
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        AgeBand.entries.forEach { band ->
                            AgeBandCard(
                                ageBand = band,
                                isSelected = band == selectedAgeBand,
                                onClick = { onSelectAgeBand(band) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(248.dp),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Guiding owl encouraging speech bubble
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp)
                    .padding(horizontal = 8.dp),
            ) {
                OwlMascotView(
                    pose = OwlPose.GUIDING,
                    size = 116.dp,
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .shadow(6.dp, RoundedCornerShape(24.dp), spotColor = SkyBlue.copy(alpha = 0.18f))
                        .clip(RoundedCornerShape(24.dp))
                        .background(CardWhite)
                        .border(2.5.dp, SunnyYellow.copy(alpha = 0.75f), RoundedCornerShape(24.dp))
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                ) {
                    Column {
                        Text(
                            text = "Namaste Dost!",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FredokaFontFamily,
                                color = CoralOrange,
                                fontSize = 19.sp,
                            ),
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Tap your age card to start fun games made just for you!",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = InkMedium,
                            ),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}

@Composable
private fun AgeBandCard(
    ageBand: AgeBand,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val icon = when (ageBand) {
        AgeBand.AGE_2_4 -> Icons.Rounded.SmartToy
        AgeBand.AGE_4_6 -> Icons.Rounded.RocketLaunch
        AgeBand.AGE_6_8 -> Icons.Rounded.MenuBook
    }
    Glossy3DCard(
        color = ageBand.color,
        lipColor = ageBand.darkColor,
        cornerRadius = 26.dp,
        lipHeight = 8.dp,
        onClick = onClick,
        testTag = "age_band_${ageBand.id}",
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp, vertical = 14.dp),
        ) {
            if (isSelected) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = CardWhite,
                    modifier = Modifier
                        .size(22.dp)
                        .align(Alignment.TopEnd),
                )
            }
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly,
            ) {
                Box(
                    modifier = Modifier
                        .size(58.dp)
                        .clip(CircleShape)
                        .background(CardWhite.copy(alpha = 0.28f))
                        .border(2.dp, CardWhite.copy(alpha = 0.65f), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = CardWhite,
                        modifier = Modifier.size(32.dp),
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = ageBand.title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FredokaFontFamily,
                            fontSize = 20.sp,
                            color = CardWhite,
                        ),
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(CardWhite.copy(alpha = 0.26f))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                    ) {
                        Text(
                            text = ageBand.subtitle,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = NunitoFontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 11.sp,
                                color = CardWhite,
                            ),
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = SunnyYellow,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = ageBand.badge,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontSize = 10.sp,
                            color = CardWhite.copy(alpha = 0.95f),
                            fontWeight = FontWeight.Bold,
                        ),
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

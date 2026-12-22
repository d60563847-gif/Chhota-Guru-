package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.GuruCurriculum
import com.example.data.LevelNode
import com.example.data.Subject
import com.example.ui.components.ActivityTopBar
import com.example.ui.components.Glossy3DButton
import com.example.ui.components.OwlMascotView
import com.example.ui.components.OwlPose
import com.example.ui.components.PastelSkyBackground
import com.example.ui.components.ThreeStarSlots
import com.example.ui.theme.CardWhite
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMedium
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LeafGreenDark
import com.example.ui.theme.NunitoFontFamily
import com.example.ui.theme.StarGold
import com.example.ui.theme.SunnyYellow
import kotlinx.coroutines.launch

@Composable
fun ActivityPathScreen(
    subject: Subject,
    totalStars: Int,
    levelStars: Map<String, Int>,
    onLevelSelected: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit,
) {
    BackHandler(onBack = onBack)

    val levels = remember(subject, levelStars) {
        GuruCurriculum.buildLevelsFor(subject, levelStars)
    }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val lockedMessage = stringResource(R.string.level_locked_hint)

    PastelSkyBackground(
        topColor = subject.lightColor.copy(alpha = 0.25f),
        bottomColor = Color(0xFFFFF8EC),
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding(),
            ) {
                ActivityTopBar(
                    title = "${subject.title} · ${subject.subtitle}",
                    stars = totalStars,
                    accentColor = subject.color,
                    accentDark = subject.darkColor,
                    onBack = onBack,
                    onSpeak = {
                        onSpeak("Tap level 1, 2, or 3 to play ${subject.subtitle}!")
                    },
                )

                // Cheerful banner subtitle
                Box(
                    modifier = Modifier
                        .padding(horizontal = 20.dp, vertical = 6.dp)
                        .shadow(4.dp, CircleShape, spotColor = subject.darkColor.copy(alpha = 0.16f))
                        .clip(CircleShape)
                        .background(CardWhite)
                        .border(2.dp, subject.color.copy(alpha = 0.45f), CircleShape)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                ) {
                    Text(
                        text = stringResource(R.string.activity_path_subtitle),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = subject.darkColor,
                        ),
                    )
                }

                // Horizontal scrollable winding activity path
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center,
                ) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 28.dp, vertical = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        itemsIndexed(levels) { index, node ->
                            val yWave = when (index % 4) {
                                0 -> 26.dp
                                1 -> (-28).dp
                                2 -> 18.dp
                                else -> (-22).dp
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                PathNodeItem(
                                    node = node,
                                    subject = subject,
                                    onClick = {
                                        if (node.isUnlocked) {
                                            onLevelSelected(node.level)
                                        } else {
                                            scope.launch {
                                                snackbarHostState.showSnackbar(lockedMessage)
                                            }
                                        }
                                    },
                                    modifier = Modifier.offset(y = yWave),
                                )
                                if (index < levels.lastIndex) {
                                    // Dotted curving stepping road connector
                                    val nextYWave = when ((index + 1) % 4) {
                                        0 -> 26.dp
                                        1 -> (-28).dp
                                        2 -> 18.dp
                                        else -> (-22).dp
                                    }
                                    Canvas(
                                        modifier = Modifier
                                            .width(42.dp)
                                            .height(100.dp),
                                    ) {
                                        val startY = size.height / 2f + yWave.toPx() * 0.5f
                                        val endY = size.height / 2f + nextYWave.toPx() * 0.5f
                                        drawLine(
                                            color = if (node.isUnlocked) subject.color.copy(alpha = 0.65f) else Color(0xFFC5D0DB),
                                            start = Offset(0f, startY),
                                            end = Offset(size.width, endY),
                                            strokeWidth = 7.dp.toPx(),
                                            cap = StrokeCap.Round,
                                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 16f), 0f),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Guiding owl & quick play button for Level 1
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OwlMascotView(
                        pose = OwlPose.GUIDING,
                        size = 94.dp,
                    )
                    Glossy3DButton(
                        onClick = { onLevelSelected(1) },
                        color = LeafGreen,
                        lipColor = LeafGreenDark,
                        height = 60.dp,
                        cornerRadius = 30.dp,
                        lipHeight = 7.dp,
                        testTag = "quick_play_level_1",
                        modifier = Modifier.weight(1f),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = CardWhite,
                                modifier = Modifier.size(28.dp),
                            )
                            Text(
                                text = "Play Level 1",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = FredokaFontFamily,
                                    color = CardWhite,
                                ),
                            )
                        }
                    }
                }
            }

            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 110.dp),
            )
        }
    }
}

@Composable
private fun PathNodeItem(
    node: LevelNode,
    subject: Subject,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val nodeColor = if (node.isUnlocked) subject.color else Color(0xFFD1DBE5)
    val nodeLip = if (node.isUnlocked) subject.darkColor else Color(0xFFA8B5C4)

    Column(
        modifier = modifier.width(104.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (node.isUnlocked) {
            ThreeStarSlots(
                earnedStars = node.starsEarned,
                starSize = 22.dp,
            )
            Spacer(modifier = Modifier.height(6.dp))
        } else {
            Spacer(modifier = Modifier.height(30.dp))
        }

        Box(contentAlignment = Alignment.TopEnd) {
            Glossy3DButton(
                onClick = onClick,
                color = nodeColor,
                lipColor = nodeLip,
                height = 84.dp,
                cornerRadius = 42.dp,
                lipHeight = 8.dp,
                testTag = "level_node_${node.level}",
                modifier = Modifier.width(88.dp),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${node.level}",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontFamily = FredokaFontFamily,
                            fontSize = 32.sp,
                            color = if (node.isUnlocked) CardWhite else InkMedium,
                        ),
                    )
                }
            }
            if (!node.isUnlocked) {
                Box(
                    modifier = Modifier
                        .offset(x = 4.dp, y = (-4).dp)
                        .size(30.dp)
                        .shadow(4.dp, CircleShape)
                        .clip(CircleShape)
                        .background(SunnyYellow)
                        .border(2.dp, CardWhite, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "Locked",
                        tint = InkDark,
                        modifier = Modifier.size(16.dp),
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .offset(x = 4.dp, y = (-4).dp)
                        .clip(CircleShape)
                        .background(LeafGreen)
                        .border(2.dp, CardWhite, CircleShape)
                        .padding(horizontal = 7.dp, vertical = 2.dp),
                ) {
                    Text(
                        text = "FREE",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontSize = 9.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = CardWhite,
                        ),
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(CardWhite.copy(alpha = 0.92f))
                .border(1.5.dp, if (node.isUnlocked) StarGold.copy(alpha = 0.6f) else Color(0xFFE0E8F0), RoundedCornerShape(14.dp))
                .padding(horizontal = 10.dp, vertical = 4.dp),
        ) {
            Text(
                text = node.title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (node.isUnlocked) InkDark else InkMedium,
                    fontSize = 12.sp,
                ),
            )
        }
    }
}

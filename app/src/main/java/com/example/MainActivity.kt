package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.SpeechHelper
import com.example.data.AppScreen
import com.example.data.Subject
import com.example.ui.screens.ActivityPathScreen
import com.example.ui.screens.AgeBandSelectionScreen
import com.example.ui.screens.ColoringGameScreen
import com.example.ui.screens.HomeHubScreen
import com.example.ui.screens.MathsGameScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.ParentGateScreen
import com.example.ui.screens.PhonicsGameScreen
import com.example.ui.screens.RewardScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.StoryViewerScreen
import com.example.ui.screens.TracingGameScreen
import com.example.ui.theme.ChhotaGuruTheme
import com.example.viewmodel.ChhotaGuruViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ChhotaGuruViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val speechHelper = remember {
                SpeechHelper(this) { speaking ->
                    viewModel.setSpeaking(speaking)
                }
            }

            DisposableEffect(Unit) {
                onDispose { speechHelper.shutdown() }
            }

            ChhotaGuruTheme {
                AnimatedContent(
                    targetState = uiState.currentScreen,
                    transitionSpec = {
                        (fadeIn(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)) +
                            scaleIn(
                                initialScale = 0.94f,
                                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                            )) togetherWith fadeOut(animationSpec = spring(stiffness = Spring.StiffnessMedium))
                    },
                    label = "chhota_guru_screen",
                ) { screen ->
                    when (screen) {
                        AppScreen.Splash -> SplashScreen(
                            onStartClick = {
                                speechHelper.speak("Welcome to Chhota Guru!")
                                viewModel.navigateTo(AppScreen.AgeBandSelect)
                            },
                        )

                        AppScreen.AgeBandSelect -> AgeBandSelectionScreen(
                            selectedAgeBand = uiState.selectedAgeBand,
                            onSelectAgeBand = { band ->
                                viewModel.selectAgeBand(band, navigateToHome = true)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        AppScreen.Home -> HomeHubScreen(
                            stars = uiState.totalStars,
                            ageBand = uiState.selectedAgeBand,
                            onSubjectClick = { subject ->
                                viewModel.navigateTo(AppScreen.ActivityPath(subject))
                            },
                            onParentCornerClick = {
                                viewModel.navigateTo(AppScreen.ParentGate)
                            },
                            onAgeBandClick = {
                                viewModel.navigateTo(AppScreen.AgeBandSelect)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        is AppScreen.ActivityPath -> ActivityPathScreen(
                            subject = screen.subject,
                            totalStars = uiState.totalStars,
                            levelStars = uiState.levelStars,
                            onLevelSelected = { level ->
                                viewModel.startActivity(screen.subject, level)
                            },
                            onSpeak = speechHelper::speak,
                            onBack = { viewModel.goBack() },
                        )

                        is AppScreen.TracingGame -> TracingGameScreen(
                            level = screen.level,
                            totalStars = uiState.totalStars,
                            onSpeak = speechHelper::speak,
                            onComplete = {
                                speechHelper.speak("Shabash!")
                                viewModel.completeActivity(Subject.LIKHNA, screen.level, 3)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        is AppScreen.MathsGame -> MathsGameScreen(
                            level = screen.level,
                            totalStars = uiState.totalStars,
                            onSpeak = speechHelper::speak,
                            onComplete = {
                                viewModel.completeActivity(Subject.GANIT, screen.level, 3)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        is AppScreen.PhonicsGame -> PhonicsGameScreen(
                            level = screen.level,
                            totalStars = uiState.totalStars,
                            onSpeak = speechHelper::speak,
                            onComplete = {
                                viewModel.completeActivity(Subject.PHONICS, screen.level, 3)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        is AppScreen.StoryViewer -> StoryViewerScreen(
                            level = screen.level,
                            totalStars = uiState.totalStars,
                            onSpeak = speechHelper::speak,
                            onComplete = {
                                speechHelper.speak("Shabash!")
                                viewModel.completeActivity(Subject.KAHANI, screen.level, 3)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        is AppScreen.ColoringGame -> ColoringGameScreen(
                            level = screen.level,
                            totalStars = uiState.totalStars,
                            onSpeak = speechHelper::speak,
                            onComplete = {
                                speechHelper.speak("Shabash! Beautiful painting!")
                                viewModel.completeActivity(Subject.RANG_BHARO, screen.level, 3)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        is AppScreen.Reward -> RewardScreen(
                            earnedStars = screen.earnedStars,
                            onRetry = { viewModel.replayFromReward(screen.subject, screen.level) },
                            onNext = { viewModel.nextFromReward(screen.subject, screen.level) },
                            onBack = { viewModel.goBack() },
                        )

                        AppScreen.ParentGate -> ParentGateScreen(
                            onUnlocked = {
                                viewModel.navigateTo(AppScreen.ParentDashboard, replaceCurrent = true)
                            },
                            onBack = { viewModel.goBack() },
                        )

                        AppScreen.ParentDashboard -> ParentDashboardScreen(
                            totalStars = uiState.totalStars,
                            selectedAgeBand = uiState.selectedAgeBand,
                            screenTimeEnabled = uiState.screenTimeLimitEnabled,
                            screenTimeMinutes = uiState.screenTimeMinutes,
                            selectedPlan = uiState.selectedPlan,
                            onSelectAgeBand = { band -> viewModel.selectAgeBand(band, navigateToHome = false) },
                            onToggleScreenTime = viewModel::toggleScreenTimeLimit,
                            onSelectScreenTimeMinutes = viewModel::updateScreenTimeMinutes,
                            onSelectPlan = viewModel::selectPlan,
                            onBack = { viewModel.resetToHome() },
                        )
                    }
                }
            }
        }
    }
}

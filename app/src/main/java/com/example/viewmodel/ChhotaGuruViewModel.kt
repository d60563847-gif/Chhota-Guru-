package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AgeBand
import com.example.data.AppScreen
import com.example.data.ChhotaGuruUiState
import com.example.data.GuruPreferences
import com.example.data.PlanType
import com.example.data.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChhotaGuruViewModel(application: Application) : AndroidViewModel(application) {
    private val preferences = GuruPreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(ChhotaGuruUiState())
    val uiState: StateFlow<ChhotaGuruUiState> = _uiState.asStateFlow()

    private val backStack = mutableListOf<AppScreen>()

    init {
        viewModelScope.launch {
            preferences.data.collect { saved ->
                _uiState.update { state ->
                    state.copy(
                        totalStars = saved.totalStars,
                        selectedAgeBand = AgeBand.entries.find { it.id == saved.ageBandId } ?: AgeBand.AGE_4_6,
                        screenTimeLimitEnabled = saved.screenTimeEnabled,
                        screenTimeMinutes = saved.screenTimeMinutes,
                        selectedPlan = PlanType.entries.find { it.id == saved.planId } ?: PlanType.YEARLY,
                        levelStars = saved.levelStars,
                    )
                }
            }
        }
    }

    fun navigateTo(screen: AppScreen, replaceCurrent: Boolean = false) {
        val current = _uiState.value.currentScreen
        if (current == screen) return
        if (!replaceCurrent) {
            backStack.add(current)
        }
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun goBack(): Boolean {
        val previous = backStack.removeLastOrNull() ?: return false
        _uiState.update { it.copy(currentScreen = previous) }
        return true
    }

    fun resetToHome() {
        backStack.clear()
        backStack.add(AppScreen.AgeBandSelect)
        _uiState.update { it.copy(currentScreen = AppScreen.Home) }
    }

    fun selectAgeBand(ageBand: AgeBand, navigateToHome: Boolean = false) {
        _uiState.update { it.copy(selectedAgeBand = ageBand) }
        viewModelScope.launch { preferences.saveAgeBand(ageBand) }
        if (navigateToHome) {
            navigateTo(AppScreen.Home)
        }
    }

    fun startActivity(subject: Subject, level: Int) {
        val target = when (subject) {
            Subject.LIKHNA -> AppScreen.TracingGame(level)
            Subject.GANIT -> AppScreen.MathsGame(level)
            Subject.PHONICS -> AppScreen.PhonicsGame(level)
            Subject.KAHANI -> AppScreen.StoryViewer(level)
            Subject.RANG_BHARO -> AppScreen.ColoringGame(level)
        }
        navigateTo(target)
    }

    fun completeActivity(subject: Subject, level: Int, earnedStars: Int = 3) {
        val updatedTotal = _uiState.value.totalStars + earnedStars
        val levelKey = "${subject.id}_$level"
        _uiState.update { state ->
            val currentBest = state.levelStars[levelKey] ?: 0
            val newMap = state.levelStars.toMutableMap().apply {
                put(levelKey, maxOf(currentBest, earnedStars))
            }
            state.copy(totalStars = updatedTotal, levelStars = newMap)
        }
        viewModelScope.launch {
            preferences.saveStarsAndLevel(updatedTotal, subject.id, level, earnedStars)
        }
        navigateTo(AppScreen.Reward(subject, level, earnedStars), replaceCurrent = true)
    }

    fun replayFromReward(subject: Subject, level: Int) {
        val target = when (subject) {
            Subject.LIKHNA -> AppScreen.TracingGame(level)
            Subject.GANIT -> AppScreen.MathsGame(level)
            Subject.PHONICS -> AppScreen.PhonicsGame(level)
            Subject.KAHANI -> AppScreen.StoryViewer(level)
            Subject.RANG_BHARO -> AppScreen.ColoringGame(level)
        }
        navigateTo(target, replaceCurrent = true)
    }

    fun nextFromReward(subject: Subject, level: Int) {
        val nextLevel = if (level < 3) level + 1 else 1
        if (level < 3) {
            replayFromReward(subject, nextLevel)
        } else {
            goBack()
        }
    }

    fun toggleScreenTimeLimit(enabled: Boolean) {
        val minutes = _uiState.value.screenTimeMinutes
        _uiState.update { it.copy(screenTimeLimitEnabled = enabled) }
        viewModelScope.launch { preferences.saveScreenTime(enabled, minutes) }
    }

    fun updateScreenTimeMinutes(minutes: Int) {
        val enabled = _uiState.value.screenTimeLimitEnabled
        _uiState.update { it.copy(screenTimeMinutes = minutes) }
        viewModelScope.launch { preferences.saveScreenTime(enabled, minutes) }
    }

    fun selectPlan(plan: PlanType) {
        _uiState.update { it.copy(selectedPlan = plan) }
        viewModelScope.launch { preferences.savePlan(plan) }
    }

    fun setSpeaking(isSpeaking: Boolean) {
        _uiState.update { it.copy(isSpeaking = isSpeaking) }
    }
}

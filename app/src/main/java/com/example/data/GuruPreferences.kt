package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.guruDataStore: DataStore<Preferences> by preferencesDataStore(name = "chhota_guru_prefs")

data class PersistedGuruData(
    val totalStars: Int = 140,
    val ageBandId: String = AgeBand.AGE_4_6.id,
    val screenTimeEnabled: Boolean = true,
    val screenTimeMinutes: Int = 30,
    val planId: String = PlanType.YEARLY.id,
    val levelStars: Map<String, Int> = emptyMap(),
)

class GuruPreferences(private val context: Context) {
    private object Keys {
        val TOTAL_STARS = intPreferencesKey("total_stars")
        val AGE_BAND = stringPreferencesKey("age_band")
        val SCREEN_TIME_ENABLED = booleanPreferencesKey("screen_time_enabled")
        val SCREEN_TIME_MINUTES = intPreferencesKey("screen_time_minutes")
        val SELECTED_PLAN = stringPreferencesKey("selected_plan")
    }

    val data: Flow<PersistedGuruData> = context.guruDataStore.data.map { prefs ->
        val starsMap = mutableMapOf<String, Int>()
        prefs.asMap().forEach { (key, value) ->
            if (key.name.startsWith("lvl_") && value is Int) {
                starsMap[key.name.removePrefix("lvl_")] = value
            }
        }
        PersistedGuruData(
            totalStars = prefs[Keys.TOTAL_STARS] ?: 140,
            ageBandId = prefs[Keys.AGE_BAND] ?: AgeBand.AGE_4_6.id,
            screenTimeEnabled = prefs[Keys.SCREEN_TIME_ENABLED] ?: true,
            screenTimeMinutes = prefs[Keys.SCREEN_TIME_MINUTES] ?: 30,
            planId = prefs[Keys.SELECTED_PLAN] ?: PlanType.YEARLY.id,
            levelStars = starsMap,
        )
    }

    suspend fun saveStarsAndLevel(newTotal: Int, subjectId: String, level: Int, stars: Int) {
        val levelKey = intPreferencesKey("lvl_${subjectId}_$level")
        context.guruDataStore.edit { prefs ->
            prefs[Keys.TOTAL_STARS] = newTotal
            val prev = prefs[levelKey] ?: 0
            if (stars > prev) {
                prefs[levelKey] = stars
            }
        }
    }

    suspend fun saveAgeBand(ageBand: AgeBand) {
        context.guruDataStore.edit { prefs ->
            prefs[Keys.AGE_BAND] = ageBand.id
        }
    }

    suspend fun saveScreenTime(enabled: Boolean, minutes: Int) {
        context.guruDataStore.edit { prefs ->
            prefs[Keys.SCREEN_TIME_ENABLED] = enabled
            prefs[Keys.SCREEN_TIME_MINUTES] = minutes
        }
    }

    suspend fun savePlan(plan: PlanType) {
        context.guruDataStore.edit { prefs ->
            prefs[Keys.SELECTED_PLAN] = plan.id
        }
    }
}

package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CoralOrangeDark
import com.example.ui.theme.CoralOrangeLight
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LeafGreenDark
import com.example.ui.theme.LeafGreenLight
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SkyBlueLight
import com.example.ui.theme.SoftLavender
import com.example.ui.theme.SoftLavenderDark
import com.example.ui.theme.SoftLavenderLight
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.SunnyYellowDark
import com.example.ui.theme.SunnyYellowLight

enum class AgeBand(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String,
    val color: Color,
    val darkColor: Color,
    val lightColor: Color,
) {
    AGE_2_4(
        id = "2_4",
        title = "2–4 saal",
        subtitle = "Playgroup / Nursery",
        badge = "Little Sprouts",
        color = CoralOrange,
        darkColor = CoralOrangeDark,
        lightColor = CoralOrangeLight,
    ),
    AGE_4_6(
        id = "4_6",
        title = "4–6 saal",
        subtitle = "LKG / UKG",
        badge = "Curious Stars",
        color = SkyBlue,
        darkColor = SkyBlueDark,
        lightColor = SkyBlueLight,
    ),
    AGE_6_8(
        id = "6_8",
        title = "6–8 saal",
        subtitle = "Class 1–2",
        badge = "Junior Gurus",
        color = LeafGreen,
        darkColor = LeafGreenDark,
        lightColor = LeafGreenLight,
    ),
}

enum class Subject(
    val id: String,
    val title: String,
    val subtitle: String,
    val color: Color,
    val darkColor: Color,
    val lightColor: Color,
) {
    LIKHNA(
        id = "likhna",
        title = "LIKHNA",
        subtitle = "Tracing",
        color = SkyBlue,
        darkColor = SkyBlueDark,
        lightColor = SkyBlueLight,
    ),
    PHONICS(
        id = "phonics",
        title = "PHONICS",
        subtitle = "Sounds",
        color = SunnyYellow,
        darkColor = SunnyYellowDark,
        lightColor = SunnyYellowLight,
    ),
    GANIT(
        id = "ganit",
        title = "GANIT",
        subtitle = "Maths",
        color = LeafGreen,
        darkColor = LeafGreenDark,
        lightColor = LeafGreenLight,
    ),
    KAHANI(
        id = "kahani",
        title = "KAHANI",
        subtitle = "Stories",
        color = CoralOrange,
        darkColor = CoralOrangeDark,
        lightColor = CoralOrangeLight,
    ),
    RANG_BHARO(
        id = "rang_bharo",
        title = "RANG BHARO",
        subtitle = "Coloring",
        color = SoftLavender,
        darkColor = SoftLavenderDark,
        lightColor = SoftLavenderLight,
    ),
}

enum class PlanType(val id: String, val label: String, val price: String, val detail: String) {
    MONTHLY("monthly", "Monthly", "₹99/mo", "Cancel anytime"),
    YEARLY("yearly", "Yearly", "₹599/yr", "Best value · Save 50%"),
    LIFETIME("lifetime", "Lifetime", "₹1,499", "One-time unlock"),
}

sealed interface AppScreen {
    data object Splash : AppScreen
    data object AgeBandSelect : AppScreen
    data object Home : AppScreen
    data class ActivityPath(val subject: Subject) : AppScreen
    data class TracingGame(val level: Int) : AppScreen
    data class MathsGame(val level: Int) : AppScreen
    data class PhonicsGame(val level: Int) : AppScreen
    data class StoryViewer(val level: Int) : AppScreen
    data class ColoringGame(val level: Int) : AppScreen
    data class Reward(val subject: Subject, val level: Int, val earnedStars: Int = 3) : AppScreen
    data object ParentGate : AppScreen
    data object ParentDashboard : AppScreen
}

data class LevelNode(
    val level: Int,
    val title: String,
    val subtitle: String,
    val isUnlocked: Boolean,
    val starsEarned: Int,
)

data class TracingPrompt(
    val hindiChar: String,
    val englishChar: String,
    val hindiWord: String,
    val englishWord: String,
    val speakText: String,
)

data class MathsQuestion(
    val appleCount: Int,
    val options: List<Int>,
    val hintText: String,
)

data class PhonicsCard(
    val englishLetter: String,
    val hindiLetter: String,
    val soundCue: String,
    val words: List<Pair<String, String>>,
    val quizPrompt: String,
    val options: List<String>,
    val correctOption: String,
)

data class StoryPage(
    val pageTitle: String,
    val body: String,
    val moral: String? = null,
)

data class WeeklyProgressDay(
    val label: String,
    val minutes: Int,
    val color: Color,
)

object GuruCurriculum {
    val tracingByLevel = mapOf(
        1 to TracingPrompt("अ", "A", "अ से अनार", "A for Apple", "Trace the letter अ and A!"),
        2 to TracingPrompt("आ", "B", "आ से आम", "B for Ball", "Trace the letter आ and B!"),
        3 to TracingPrompt("इ", "C", "इ से इमली", "C for Cat", "Trace the letter इ and C!"),
    )

    val mathsRoundsByLevel = mapOf(
        1 to listOf(
            MathsQuestion(appleCount = 5, options = listOf(4, 5, 6), hintText = "Count the red apples!"),
            MathsQuestion(appleCount = 4, options = listOf(3, 4, 5), hintText = "Tap each apple to count!"),
            MathsQuestion(appleCount = 6, options = listOf(4, 5, 6), hintText = "Kitne seb hain?"),
        ),
        2 to listOf(
            MathsQuestion(appleCount = 3, options = listOf(2, 3, 4), hintText = "Count gently!"),
            MathsQuestion(appleCount = 7, options = listOf(6, 7, 8), hintText = "Kitne seb hain?"),
            MathsQuestion(appleCount = 5, options = listOf(4, 5, 6), hintText = "Almost there!"),
        ),
        3 to listOf(
            MathsQuestion(appleCount = 6, options = listOf(5, 6, 7), hintText = "Count carefully!"),
            MathsQuestion(appleCount = 8, options = listOf(7, 8, 9), hintText = "Count all apples!"),
            MathsQuestion(appleCount = 4, options = listOf(3, 4, 5), hintText = "One more round!"),
        ),
    )

    val phonicsByLevel = mapOf(
        1 to PhonicsCard(
            englishLetter = "B",
            hindiLetter = "ब",
            soundCue = "ब - Buh!",
            words = listOf("Ball" to "बॉल", "Bat" to "बल्ला", "Bus" to "बस"),
            quizPrompt = "Which letter sounds like 'ब' in Ball?",
            options = listOf("A", "B", "C"),
            correctOption = "B",
        ),
        2 to PhonicsCard(
            englishLetter = "M",
            hindiLetter = "म",
            soundCue = "म - Muh!",
            words = listOf("Mango" to "आम", "Moon" to "चाँद", "Mor" to "मोर"),
            quizPrompt = "Which letter starts 'Mango'?",
            options = listOf("K", "M", "S"),
            correctOption = "M",
        ),
        3 to PhonicsCard(
            englishLetter = "S",
            hindiLetter = "स",
            soundCue = "स - Suh!",
            words = listOf("Sun" to "सूरज", "Star" to "तारा", "Seb" to "सेब"),
            quizPrompt = "Which letter starts 'Sun'?",
            options = listOf("S", "T", "P"),
            correctOption = "S",
        ),
    )

    val storyPages = listOf(
        StoryPage(
            pageTitle = "Chintu Sher ka Bagicha",
            body = "Ek din pyara Chintu sher ek rang-birange bagiche mein baitha tha. Uske haath mein ek chhoti si kahani ki kitaab thi.",
        ),
        StoryPage(
            pageTitle = "Titli aur Phool",
            body = "Gende aur gulab ke phoolon ke paas neeli aur peeli titliyan ud rahi thi. Chintu ne unko muskurakar bulaya: 'Aao, milkar padhein!'",
        ),
        StoryPage(
            pageTitle = "Sabka Pyara Dost",
            body = "Sab dost saath baithe aur pyaari kahani suni. Chintu khush hua kyunki baat kar aur padh kar sab dost ban jaate hain!",
            moral = "Seekh: Sharing stories makes everyone smile!",
        ),
    )

    val weeklyProgress = listOf(
        WeeklyProgressDay("Mon", 18, SkyBlue),
        WeeklyProgressDay("Tue", 25, LeafGreen),
        WeeklyProgressDay("Wed", 14, SunnyYellow),
        WeeklyProgressDay("Thu", 28, CoralOrange),
        WeeklyProgressDay("Fri", 22, SoftLavender),
        WeeklyProgressDay("Sat", 30, LeafGreen),
        WeeklyProgressDay("Sun", 20, SkyBlue),
    )

    fun buildLevelsFor(subject: Subject, starsMap: Map<String, Int>): List<LevelNode> {
        val titles = when (subject) {
            Subject.LIKHNA -> listOf("अ / A", "आ / B", "इ / C", "ई / D", "उ / E", "ऊ / F", "ए / G")
            Subject.PHONICS -> listOf("B / ब", "M / म", "S / स", "K / क", "P / प", "T / त", "R / र")
            Subject.GANIT -> listOf("1–6", "3–7", "4–8", "Add +", "Shapes", "Big/Small", "Quiz")
            Subject.KAHANI -> listOf("Sher", "Hathi", "Mor", "Koyal", "Billi", "Tota", "Chanda")
            Subject.RANG_BHARO -> listOf("Hathi", "Titli", "Phool", "Aam", "Ghar", "Boat", "Rainbow")
        }
        return titles.mapIndexed { idx, label ->
            val level = idx + 1
            val key = "${subject.id}_$level"
            val defaultStars = if (level == 1) 2 else if (level == 2) 1 else 0
            LevelNode(
                level = level,
                title = label,
                subtitle = if (level <= 3) "Free" else "Guru Plan",
                isUnlocked = level <= 3,
                starsEarned = starsMap[key] ?: defaultStars,
            )
        }
    }
}

data class ChhotaGuruUiState(
    val currentScreen: AppScreen = AppScreen.Splash,
    val totalStars: Int = 140,
    val selectedAgeBand: AgeBand = AgeBand.AGE_4_6,
    val levelStars: Map<String, Int> = emptyMap(),
    val screenTimeLimitEnabled: Boolean = true,
    val screenTimeMinutes: Int = 30,
    val selectedPlan: PlanType = PlanType.YEARLY,
    val audioEnabled: Boolean = true,
    val isSpeaking: Boolean = false,
)

// Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01
package com.hai.flashsv

import com.hai.flashsv.model.AppTab
import com.hai.flashsv.model.Deck
import com.hai.flashsv.model.Flashcard
import com.hai.flashsv.model.PomodoroMode
import com.hai.flashsv.model.StudyMode
import com.hai.flashsv.model.StudyStats
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FlashSvLogicTest {

    @Test
    fun deckProgress_emptyDeck_returnsZero() {
        val deck = Deck(id = "empty", name = "Trống", description = "Không có thẻ")
        assertEquals(0, deck.totalCount)
        assertEquals(0, deck.masteredCount)
        assertEquals(0f, deck.progressFraction, 0.0001f)
        assertEquals(0, deck.progressPercent)
    }

    @Test
    fun deckProgress_partialMastered_calculatesCorrectly() {
        val cards = listOf(
            Flashcard("1", "Activity", "Màn hình UI", isMastered = true),
            Flashcard("2", "Compose", "Declarative UI", isMastered = true),
            Flashcard("3", "State", "Dữ liệu phản ứng", isMastered = false),
            Flashcard("4", "Intent", "Thông điệp điều hướng", isMastered = false),
            Flashcard("5", "Lifecycle", "Vòng đời", isMastered = false),
            Flashcard("6", "SharedPreferences", "Lưu key-value", isMastered = true)
        )
        val deck = Deck(id = "and", name = "Lập trình Android", description = "Cơ bản", cards = cards)
        assertEquals(6, deck.totalCount)
        assertEquals(3, deck.masteredCount)
        assertEquals(0.5f, deck.progressFraction, 0.0001f)
        assertEquals(50, deck.progressPercent)
    }

    @Test
    fun deckProgress_allMastered_returns100Percent() {
        val cards = listOf(
            Flashcard("1", "Stack", "LIFO", isMastered = true),
            Flashcard("2", "Queue", "FIFO", isMastered = true)
        )
        val deck = Deck(id = "dsa", name = "Cấu trúc dữ liệu", description = "Cốt lõi", cards = cards)
        assertEquals(2, deck.totalCount)
        assertEquals(2, deck.masteredCount)
        assertEquals(1f, deck.progressFraction, 0.0001f)
        assertEquals(100, deck.progressPercent)
    }

    @Test
    fun pomodoroModes_haveExpectedDurations() {
        assertEquals(25 * 60, PomodoroMode.FOCUS.durationSeconds)
        assertEquals(5 * 60, PomodoroMode.SHORT_BREAK.durationSeconds)
        assertEquals(15 * 60, PomodoroMode.LONG_BREAK.durationSeconds)
    }

    @Test
    fun studyStats_defaultsAndBestScoreUpdate() {
        val initial = StudyStats()
        assertEquals(0, initial.quizzesTaken)
        assertEquals(0, initial.bestScore)
        assertEquals(0, initial.completedPomodoros)

        val afterQuiz1 = initial.copy(
            quizzesTaken = initial.quizzesTaken + 1,
            bestScore = maxOf(initial.bestScore, 83)
        )
        val afterQuiz2 = afterQuiz1.copy(
            quizzesTaken = afterQuiz1.quizzesTaken + 1,
            bestScore = maxOf(afterQuiz1.bestScore, 67)
        )
        assertEquals(2, afterQuiz2.quizzesTaken)
        assertEquals(83, afterQuiz2.bestScore)
    }

    @Test
    fun appTabsAndStudyModes_matchExpectedCounts() {
        assertEquals(4, AppTab.entries.size)
        assertEquals(2, StudyMode.entries.size)
        assertTrue(AppTab.entries.map { it.label }.contains("Bộ thẻ"))
        assertTrue(AppTab.entries.map { it.label }.contains("Pomodoro"))
    }
}

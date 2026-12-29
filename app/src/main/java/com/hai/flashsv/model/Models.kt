// Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01
package com.hai.flashsv.model

data class Flashcard(
    val id: String,
    val question: String,
    val answer: String,
    val isMastered: Boolean = false
)

data class Deck(
    val id: String,
    val name: String,
    val description: String,
    val iconKey: String = "code",
    val colorIndex: Int = 0,
    val cards: List<Flashcard> = emptyList()
) {
    val totalCount: Int
        get() = cards.size

    val masteredCount: Int
        get() = cards.count { it.isMastered }

    val progressFraction: Float
        get() = if (cards.isEmpty()) 0f else masteredCount.toFloat() / cards.size.toFloat()

    val progressPercent: Int
        get() = (progressFraction * 100).toInt()
}

data class StudyStats(
    val quizzesTaken: Int = 0,
    val bestScore: Int = 0,
    val completedPomodoros: Int = 0
)

data class QuizQuestion(
    val cardId: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int
)

enum class AppTab(val label: String) {
    DECKS("Bộ thẻ"),
    STUDY("Học tập"),
    POMODORO("Pomodoro"),
    STATS("Tiến độ")
}

enum class StudyMode(val label: String) {
    FLASHCARD("Flashcard"),
    QUIZ("Trắc nghiệm")
}

enum class PomodoroMode(
    val label: String,
    val durationSeconds: Int,
    val subtitle: String
) {
    FOCUS("Tập trung", 25 * 60, "25 phút"),
    SHORT_BREAK("Nghỉ ngắn", 5 * 60, "5 phút"),
    LONG_BREAK("Nghỉ dài", 15 * 60, "15 phút")
}

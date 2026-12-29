// Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01
package com.hai.flashsv.data

import android.content.Context
import com.hai.flashsv.model.Deck
import com.hai.flashsv.model.Flashcard
import com.hai.flashsv.model.StudyStats
import org.json.JSONArray
import org.json.JSONObject

class FlashRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadDecks(): List<Deck> {
        val raw = prefs.getString(KEY_DECKS, null)
        if (raw.isNullOrBlank()) {
            val defaults = createSampleDecks()
            saveDecks(defaults)
            return defaults
        }
        return try {
            val array = JSONArray(raw)
            val result = mutableListOf<Deck>()
            for (i in 0 until array.length()) {
                val deckObj = array.getJSONObject(i)
                val cardsArr = deckObj.optJSONArray("cards") ?: JSONArray()
                val cards = mutableListOf<Flashcard>()
                for (j in 0 until cardsArr.length()) {
                    val cardObj = cardsArr.getJSONObject(j)
                    cards.add(
                        Flashcard(
                            id = cardObj.getString("id"),
                            question = cardObj.getString("question"),
                            answer = cardObj.getString("answer"),
                            isMastered = cardObj.optBoolean("isMastered", false)
                        )
                    )
                }
                result.add(
                    Deck(
                        id = deckObj.getString("id"),
                        name = deckObj.getString("name"),
                        description = deckObj.optString("description", ""),
                        iconKey = deckObj.optString("iconKey", "code"),
                        colorIndex = deckObj.optInt("colorIndex", i % 4),
                        cards = cards
                    )
                )
            }
            result
        } catch (_: Exception) {
            val defaults = createSampleDecks()
            saveDecks(defaults)
            defaults
        }
    }

    fun saveDecks(decks: List<Deck>) {
        val array = JSONArray()
        decks.forEach { deck ->
            val deckObj = JSONObject().apply {
                put("id", deck.id)
                put("name", deck.name)
                put("description", deck.description)
                put("iconKey", deck.iconKey)
                put("colorIndex", deck.colorIndex)
                val cardsArr = JSONArray()
                deck.cards.forEach { card ->
                    cardsArr.put(
                        JSONObject().apply {
                            put("id", card.id)
                            put("question", card.question)
                            put("answer", card.answer)
                            put("isMastered", card.isMastered)
                        }
                    )
                }
                put("cards", cardsArr)
            }
            array.put(deckObj)
        }
        prefs.edit().putString(KEY_DECKS, array.toString()).apply()
    }

    fun loadStats(): StudyStats {
        val raw = prefs.getString(KEY_STATS, null) ?: return StudyStats()
        return try {
            val obj = JSONObject(raw)
            StudyStats(
                quizzesTaken = obj.optInt("quizzesTaken", 0),
                bestScore = obj.optInt("bestScore", 0),
                completedPomodoros = obj.optInt("completedPomodoros", 0)
            )
        } catch (_: Exception) {
            StudyStats()
        }
    }

    fun saveStats(stats: StudyStats) {
        val obj = JSONObject().apply {
            put("quizzesTaken", stats.quizzesTaken)
            put("bestScore", stats.bestScore)
            put("completedPomodoros", stats.completedPomodoros)
        }
        prefs.edit().putString(KEY_STATS, obj.toString()).apply()
    }

    fun loadDarkMode(): Boolean {
        return prefs.getBoolean(KEY_DARK_MODE, false)
    }

    fun saveDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun restoreSampleDecks(): List<Deck> {
        val defaults = createSampleDecks()
        saveDecks(defaults)
        return defaults
    }

    fun resetProgress(currentDecks: List<Deck>): Pair<List<Deck>, StudyStats> {
        val clearedDecks = currentDecks.map { deck ->
            deck.copy(cards = deck.cards.map { it.copy(isMastered = false) })
        }
        val clearedStats = StudyStats()
        saveDecks(clearedDecks)
        saveStats(clearedStats)
        return clearedDecks to clearedStats
    }

    private fun createSampleDecks(): List<Deck> {
        return listOf(
            Deck(
                id = "deck_android",
                name = "Lập trình Android",
                description = "Kiến thức cốt lõi Android, Jetpack Compose & vòng đời",
                iconKey = "android",
                colorIndex = 0,
                cards = listOf(
                    Flashcard("and_1", "Activity", "Thành phần đại diện cho một màn hình có giao diện người dùng (UI) và tương tác trực tiếp trong ứng dụng Android."),
                    Flashcard("and_2", "Compose", "Jetpack Compose là bộ công cụ UI khai báo (Declarative UI) hiện đại giúp xây dựng giao diện Android bằng Kotlin."),
                    Flashcard("and_3", "State", "Dữ liệu có thể thay đổi theo thời gian; khi State thay đổi, Compose tự động Recompose để cập nhật giao diện."),
                    Flashcard("and_4", "Intent", "Đối tượng thông điệp dùng để yêu cầu thực hiện một hành động hoặc điều hướng giữa các Activity/Service."),
                    Flashcard("and_5", "SharedPreferences", "Cơ chế lưu trữ dữ liệu nhẹ dạng cặp Key-Value cục bộ trên thiết bị, tồn tại bền vững sau khi tắt app."),
                    Flashcard("and_6", "Lifecycle", "Chuỗi các trạng thái (onCreate, onStart, onResume, onPause, onStop, onDestroy) quản lý vòng đời thành phần Android.")
                )
            ),
            Deck(
                id = "deck_dsa",
                name = "Cấu trúc dữ liệu",
                description = "Cấu trúc dữ liệu và giải thuật trọng tâm khi phỏng vấn & thi",
                iconKey = "data",
                colorIndex = 1,
                cards = listOf(
                    Flashcard("dsa_1", "Stack", "Cấu trúc dữ liệu tuyến tính hoạt động theo nguyên tắc LIFO (Last In, First Out - Vào sau, Ra trước)."),
                    Flashcard("dsa_2", "Queue", "Cấu trúc dữ liệu tuyến tính hoạt động theo nguyên tắc FIFO (First In, First Out - Vào trước, Ra trước)."),
                    Flashcard("dsa_3", "HashMap", "Bảng băm lưu trữ cặp Key-Value sử dụng hàm băm (hash function) cho độ phức tạp tìm kiếm trung bình O(1)."),
                    Flashcard("dsa_4", "Binary Search", "Thuật toán tìm kiếm nhị phân chia đôi mảng đã sắp xếp ở mỗi bước, đạt độ phức tạp O(log n)."),
                    Flashcard("dsa_5", "Big-O", "Ký hiệu tiệm cận biểu diễn cận trên tốc độ tăng trưởng thời gian chạy hoặc bộ nhớ của thuật toán theo kích thước đầu vào n."),
                    Flashcard("dsa_6", "LinkedList", "Danh sách liên kết gồm các nút (Node) chứa dữ liệu và con trỏ tham chiếu tới nút kế tiếp, chèn/xóa nhanh ở đầu.")
                )
            ),
            Deck(
                id = "deck_english",
                name = "Tiếng Anh CNTT",
                description = "Thuật ngữ tiếng Anh chuyên ngành phần mềm thường gặp",
                iconKey = "english",
                colorIndex = 2,
                cards = listOf(
                    Flashcard("eng_1", "Repository", "Kho lưu trữ mã nguồn (như Git repo) hoặc lớp trung gian trừu tượng hóa việc truy cập và quản lý dữ liệu."),
                    Flashcard("eng_2", "Deployment", "Quá trình đóng gói, phát hành và đưa ứng dụng hoặc hệ thống phần mềm vào môi trường chạy thực tế."),
                    Flashcard("eng_3", "Refactoring", "Kỹ thuật tái cấu trúc lại mã nguồn nhằm cải thiện tính dễ đọc, dễ bảo trì mà không làm thay đổi hành vi bên ngoài."),
                    Flashcard("eng_4", "Debugging", "Quá trình tìm kiếm, phân tích nguyên nhân và sửa chữa các lỗi (bug) trong chương trình phần mềm."),
                    Flashcard("eng_5", "Latency", "Độ trễ — khoảng thời gian từ lúc gửi yêu cầu (request) đến khi nhận được phản hồi đầu tiên từ hệ thống."),
                    Flashcard("eng_6", "Scalability", "Khả năng mở rộng của hệ thống để đáp ứng tốt khi lượng người dùng hoặc dữ liệu tăng lên.")
                )
            ),
            Deck(
                id = "deck_db",
                name = "Cơ sở dữ liệu",
                description = "Thiết kế CSDL quan hệ, SQL và tối ưu truy vấn",
                iconKey = "database",
                colorIndex = 3,
                cards = listOf(
                    Flashcard("db_1", "Primary Key", "Khóa chính — cột hoặc tập cột xác định duy nhất mỗi bản ghi trong bảng, không được chứa giá trị NULL."),
                    Flashcard("db_2", "Foreign Key", "Khóa ngoại — cột tham chiếu tới khóa chính của bảng khác nhằm đảm bảo tính toàn vẹn tham chiếu dữ liệu."),
                    Flashcard("db_3", "Index", "Chỉ mục giúp tăng tốc độ truy vấn SELECT trên bảng lớn, đánh đổi thêm dung lượng lưu trữ và tốc độ ghi."),
                    Flashcard("db_4", "Transaction", "Giao dịch gồm một chuỗi thao tác CSDL thực thi theo nguyên tắc ACID (hoặc thành công toàn bộ, hoặc rollback)."),
                    Flashcard("db_5", "Normalization", "Chuẩn hóa CSDL (1NF, 2NF, 3NF...) nhằm giảm dư thừa dữ liệu và tránh các dị thường khi thêm, sửa, xóa."),
                    Flashcard("db_6", "JOIN", "Phép kết hợp dữ liệu từ hai hay nhiều bảng dựa trên cột có liên quan như INNER JOIN, LEFT JOIN, RIGHT JOIN.")
                )
            )
        )
    }

    companion object {
        private const val PREFS_NAME = "flashsv_offline_prefs"
        private const val KEY_DECKS = "decks_json"
        private const val KEY_STATS = "study_stats_json"
        private const val KEY_DARK_MODE = "dark_mode_enabled"
    }
}

# Raw Output from Google AI Studio (Gemini Hydrogen / Thinking High, 33,685 tokens, 2m 01s)

<!-- Author: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01 -->

## Part 1: Files #1–#12

### 1. `settings.gradle.kts`
```kotlin
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "FlashSV"
include(":app")
```

### 2. `build.gradle.kts`
```kotlin
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
```

### 3. `gradle/libs.versions.toml`
```toml
[versions]
agp = "8.7.3"
kotlin = "2.0.21"
coreKtx = "1.15.0"
lifecycleRuntimeKtx = "2.8.7"
activityCompose = "1.9.3"
composeBom = "2024.12.01"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
androidx-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
androidx-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
androidx-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
```

### 4. `gradle/wrapper/gradle-wrapper.properties`
```properties
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-8.10.2-bin.zip
networkTimeout=10000
validateDistributionUrl=true
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
```

### 5. `app/build.gradle.kts`
```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.hai.flashsv"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.hai.flashsv"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons.extended)

    debugImplementation(libs.androidx.ui.tooling)
}
```

### 6. `app/src/main/AndroidManifest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <application
        android:allowBackup="true"
        android:label="@string/app_name"
        android:supportsRtl="true"
        android:theme="@style/Theme.FlashSV">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:theme="@style/Theme.FlashSV">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

### 7. `app/src/main/res/values/strings.xml`
```xml
<resources>
    <string name="app_name">FlashSV</string>
</resources>
```

### 8. `app/src/main/res/values/themes.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="Theme.FlashSV" parent="android:Theme.Material.Light.NoActionBar" />
</resources>
```

### 9. `app/src/main/java/com/hai/flashsv/model/Models.kt`
```kotlin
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
```

### 10. `app/src/main/java/com/hai/flashsv/data/FlashRepository.kt`
```kotlin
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
```

### 11. `app/src/main/java/com/hai/flashsv/ui/theme/Color.kt`
```kotlin
package com.hai.flashsv.ui.theme

import androidx.compose.ui.graphics.Color

val IndigoPrimaryLight = Color(0xFF3949AB)
val IndigoOnPrimaryLight = Color(0xFFFFFFFF)
val IndigoContainerLight = Color(0xFFE0E7FF)
val IndigoOnContainerLight = Color(0xFF1E1B4B)

val IndigoPrimaryDark = Color(0xFFA5B4FC)
val IndigoOnPrimaryDark = Color(0xFF1E1B4B)
val IndigoContainerDark = Color(0xFF312E81)
val IndigoOnContainerDark = Color(0xFFE0E7FF)

val RoyalBlueSecondaryLight = Color(0xFF1E40AF)
val RoyalBlueOnSecondaryLight = Color(0xFFFFFFFF)
val RoyalBlueContainerLight = Color(0xFFDBEAFE)
val RoyalBlueOnContainerLight = Color(0xFF172554)

val RoyalBlueSecondaryDark = Color(0xFF93C5FD)
val RoyalBlueOnSecondaryDark = Color(0xFF172554)
val RoyalBlueContainerDark = Color(0xFF1E3A8A)
val RoyalBlueOnContainerDark = Color(0xFFDBEAFE)

val AmberTertiaryLight = Color(0xFFD97706)
val AmberOnTertiaryLight = Color(0xFFFFFFFF)
val AmberContainerLight = Color(0xFFFEF3C7)
val AmberOnContainerLight = Color(0xFF451A03)

val AmberTertiaryDark = Color(0xFFFBBF24)
val AmberOnTertiaryDark = Color(0xFF451A03)
val AmberContainerDark = Color(0xFF78350F)
val AmberOnContainerDark = Color(0xFFFEF3C7)

val BackgroundLight = Color(0xFFF6F8FC)
val SurfaceLight = Color(0xFFFFFFFF)
val SurfaceVariantLight = Color(0xFFEAEFF8)
val OnSurfaceLight = Color(0xFF111827)
val OnSurfaceVariantLight = Color(0xFF4B5563)
val OutlineLight = Color(0xFFD1D5DB)

val BackgroundDark = Color(0xFF0F131F)
val SurfaceDark = Color(0xFF181E2E)
val SurfaceVariantDark = Color(0xFF232B40)
val OnSurfaceDark = Color(0xFFF3F4F6)
val OnSurfaceVariantDark = Color(0xFF9CA3AF)
val OutlineDark = Color(0xFF374151)

val SuccessGreen = Color(0xFF16A34A)
val SuccessGreenContainerLight = Color(0xFFDCFCE7)
val SuccessGreenContainerDark = Color(0xFF14532D)
val ErrorRed = Color(0xFFDC2626)
val ErrorRedContainerLight = Color(0xFFFEE2E2)
val ErrorRedContainerDark = Color(0xFF7F1D1D)
```

### 12. `app/src/main/java/com/hai/flashsv/ui/theme/Theme.kt`
```kotlin
package com.hai.flashsv.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = IndigoPrimaryLight,
    onPrimary = IndigoOnPrimaryLight,
    primaryContainer = IndigoContainerLight,
    onPrimaryContainer = IndigoOnContainerLight,
    secondary = RoyalBlueSecondaryLight,
    onSecondary = RoyalBlueOnSecondaryLight,
    secondaryContainer = RoyalBlueContainerLight,
    onSecondaryContainer = RoyalBlueOnContainerLight,
    tertiary = AmberTertiaryLight,
    onTertiary = AmberOnTertiaryLight,
    tertiaryContainer = AmberContainerLight,
    onTertiaryContainer = AmberOnContainerLight,
    background = BackgroundLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    error = ErrorRed
)

private val DarkColors = darkColorScheme(
    primary = IndigoPrimaryDark,
    onPrimary = IndigoOnPrimaryDark,
    primaryContainer = IndigoContainerDark,
    onPrimaryContainer = IndigoOnContainerDark,
    secondary = RoyalBlueSecondaryDark,
    onSecondary = RoyalBlueOnSecondaryDark,
    secondaryContainer = RoyalBlueContainerDark,
    onSecondaryContainer = RoyalBlueOnContainerDark,
    tertiary = AmberTertiaryDark,
    onTertiary = AmberOnTertiaryDark,
    tertiaryContainer = AmberContainerDark,
    onTertiaryContainer = AmberOnContainerDark,
    background = BackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    error = ErrorRed
)

@Composable
fun FlashSVTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
```

## Part 2: Files #13–#14

### 13. `app/src/main/java/com/hai/flashsv/ui/components/CommonComponents.kt`
```kotlin
package com.hai.flashsv.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Schema
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hai.flashsv.model.Deck
import java.util.Locale

fun deckAccentColor(colorIndex: Int): Color {
    return when (colorIndex % 4) {
        0 -> Color(0xFF4F46E5)
        1 -> Color(0xFF2563EB)
        2 -> Color(0xFFD97706)
        else -> Color(0xFF0D9488)
    }
}

fun deckIcon(iconKey: String): ImageVector {
    return when (iconKey) {
        "android" -> Icons.Rounded.Android
        "data" -> Icons.Rounded.Schema
        "english" -> Icons.Rounded.Translate
        "database" -> Icons.Rounded.Storage
        "book" -> Icons.Rounded.MenuBook
        else -> Icons.Rounded.Code
    }
}

@Composable
fun PomodoroRingCanvas(
    progress: Float,
    timeFormatted: String,
    modeLabel: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 400),
        label = "pomodoroRing"
    )
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    Box(
        modifier = modifier.size(250.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(236.dp)) {
            val strokeWidth = 18.dp.toPx()
            val diameter = size.minDimension - strokeWidth
            val topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f)
            val arcSize = Size(diameter, diameter)

            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            drawArc(
                color = accentColor,
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = modeLabel.uppercase(Locale.getDefault()),
                style = MaterialTheme.typography.labelLarge,
                color = accentColor,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.2.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = timeFormatted,
                style = MaterialTheme.typography.displayLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 48.sp
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun DeckProgressBarChart(
    decks: List<Deck>,
    modifier: Modifier = Modifier
) {
    if (decks.isEmpty()) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(160.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Chưa có bộ thẻ nào để hiển thị biểu đồ",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val textMeasurer = rememberTextMeasurer()
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant
    val valueColor = MaterialTheme.colorScheme.onSurface
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
    val trackBarColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(210.dp)
            .padding(top = 8.dp)
    ) {
        val topPadding = 26.dp.toPx()
        val bottomPadding = 40.dp.toPx()
        val chartHeight = (size.height - topPadding - bottomPadding).coerceAtLeast(40f)
        val slotWidth = size.width / decks.size.toFloat()
        val barWidth = (slotWidth * 0.44f).coerceIn(18.dp.toPx(), 48.dp.toPx())

        listOf(0f, 0.5f, 1f).forEach { level ->
            val y = topPadding + chartHeight * (1f - level)
            drawLine(
                color = gridColor,
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1.dp.toPx()
            )
        }

        decks.forEachIndexed { index, deck ->
            val fraction = deck.progressFraction.coerceIn(0f, 1f)
            val centerX = slotWidth * index + slotWidth / 2f
            val barLeft = centerX - barWidth / 2f

            drawRoundRect(
                color = trackBarColor,
                topLeft = Offset(barLeft, topPadding),
                size = Size(barWidth, chartHeight),
                cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
            )

            val filledHeight = (chartHeight * fraction).coerceAtLeast(
                if (fraction > 0f) 6.dp.toPx() else 0f
            )
            if (filledHeight > 0f) {
                drawRoundRect(
                    color = deckAccentColor(deck.colorIndex),
                    topLeft = Offset(barLeft, topPadding + chartHeight - filledHeight),
                    size = Size(barWidth, filledHeight),
                    cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                )
            }

            val percentText = "${deck.progressPercent}%"
            val percentLayout = textMeasurer.measure(
                text = percentText,
                style = TextStyle(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = valueColor
                )
            )
            drawText(
                textLayoutResult = percentLayout,
                topLeft = Offset(
                    x = centerX - percentLayout.size.width / 2f,
                    y = (topPadding - percentLayout.size.height - 4.dp.toPx()).coerceAtLeast(0f)
                )
            )

            val shortName = deck.name
                .replace("Lập trình ", "")
                .replace("Cấu trúc ", "CT ")
                .replace("Cơ sở ", "CS ")
                .replace("Tiếng Anh ", "TA ")
            val nameLayout = textMeasurer.measure(
                text = shortName,
                style = TextStyle(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = labelColor
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                constraints = androidx.compose.ui.unit.Constraints(
                    maxWidth = (slotWidth - 8.dp.toPx()).toInt().coerceAtLeast(24)
                )
            )
            drawText(
                textLayoutResult = nameLayout,
                topLeft = Offset(
                    x = centerX - nameLayout.size.width / 2f,
                    y = topPadding + chartHeight + 10.dp.toPx()
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDeckOrCardBottomSheet(
    decks: List<Deck>,
    initialDeckId: String?,
    onDismiss: () -> Unit,
    onCreateDeck: (name: String, description: String, colorIndex: Int) -> Unit,
    onCreateCard: (deckId: String, question: String, answer: String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedTab by remember { mutableIntStateOf(if (decks.isEmpty()) 0 else 1) }

    var deckName by remember { mutableStateOf("") }
    var deckDescription by remember { mutableStateOf("") }
    var selectedColorIdx by remember { mutableIntStateOf(0) }

    var targetDeckId by remember(decks, initialDeckId) {
        mutableStateOf(initialDeckId ?: decks.firstOrNull()?.id.orEmpty())
    }
    var cardQuestion by remember { mutableStateOf("") }
    var cardAnswer by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
        ) {
            Text(
                text = "Thêm nội dung ôn tập",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Bộ thẻ mới") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Thẻ mới") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (selectedTab == 0) {
                OutlinedTextField(
                    value = deckName,
                    onValueChange = { deckName = it },
                    label = { Text("Tên bộ thẻ (VD: Mạng máy tính)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = deckDescription,
                    onValueChange = { deckDescription = it },
                    label = { Text("Mô tả ngắn") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Màu điểm nhấn",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    (0..3).forEach { idx ->
                        val color = deckAccentColor(idx)
                        val isSelected = selectedColorIdx == idx
                        Surface(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { selectedColorIdx = idx },
                            shape = RoundedCornerShape(12.dp),
                            color = color,
                            border = if (isSelected) {
                                androidx.compose.foundation.BorderStroke(
                                    3.dp,
                                    MaterialTheme.colorScheme.onSurface
                                )
                            } else null
                        ) {}
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = {
                        if (deckName.isNotBlank()) {
                            onCreateDeck(
                                deckName.trim(),
                                deckDescription.trim().ifBlank { "Bộ thẻ ôn tập cá nhân" },
                                selectedColorIdx
                            )
                            onDismiss()
                        }
                    },
                    enabled = deckName.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Tạo bộ thẻ", fontWeight = FontWeight.SemiBold)
                }
            } else {
                if (decks.isEmpty()) {
                    Text(
                        text = "Bạn chưa có bộ thẻ nào. Hãy chuyển sang tab \"Bộ thẻ mới\" để tạo trước.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Text(
                        text = "Chọn bộ thẻ",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(decks, key = { it.id }) { deck ->
                            FilterChip(
                                selected = deck.id == targetDeckId,
                                onClick = { targetDeckId = deck.id },
                                label = { Text(deck.name) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = cardQuestion,
                        onValueChange = { cardQuestion = it },
                        label = { Text("Câu hỏi / Thuật ngữ (mặt trước)") },
                        maxLines = 2,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = cardAnswer,
                        onValueChange = { cardAnswer = it },
                        label = { Text("Đáp án / Giải thích (mặt sau)") },
                        minLines = 2,
                        maxLines = 4,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = {
                            if (targetDeckId.isNotBlank() && cardQuestion.isNotBlank() && cardAnswer.isNotBlank()) {
                                onCreateCard(targetDeckId, cardQuestion.trim(), cardAnswer.trim())
                                onDismiss()
                            }
                        },
                        enabled = targetDeckId.isNotBlank() && cardQuestion.isNotBlank() && cardAnswer.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Thêm thẻ vào bộ", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
```

### 14. `app/src/main/java/com/hai/flashsv/ui/screens/DecksScreen.kt`
```kotlin
package com.hai.flashsv.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.hai.flashsv.model.Deck
import com.hai.flashsv.model.Flashcard
import com.hai.flashsv.ui.components.AddDeckOrCardBottomSheet
import com.hai.flashsv.ui.components.deckAccentColor
import com.hai.flashsv.ui.components.deckIcon
import com.hai.flashsv.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DecksScreen(
    decks: List<Deck>,
    selectedDeckId: String?,
    onSelectDeckForStudy: (String) -> Unit,
    onCreateDeck: (name: String, description: String, colorIndex: Int) -> Unit,
    onCreateCard: (deckId: String, question: String, answer: String) -> Unit,
    onDeleteDeck: (String) -> Unit,
    onDeleteCard: (deckId: String, cardId: String) -> Unit
) {
    var showAddSheet by remember { mutableStateOf(false) }
    var inspectDeckId by remember { mutableStateOf<String?>(null) }
    var deckToDelete by remember { mutableStateOf<Deck?>(null) }
    var cardToDelete by remember { mutableStateOf<Pair<Deck, Flashcard>?>(null) }

    val totalCards = decks.sumOf { it.totalCount }
    val masteredCards = decks.sumOf { it.masteredCount }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddSheet = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Thêm bộ thẻ hoặc thẻ mới")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 92.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Kho thẻ ôn thi CNTT",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${decks.size} bộ thẻ • $masteredCards / $totalCards thẻ đã thuộc",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            val overallPercent = if (totalCards == 0) 0 else (masteredCards * 100) / totalCards
                            Text(
                                text = "$overallPercent%",
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            }

            if (decks.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Chưa có bộ thẻ nào",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Nhấn nút + ở góc dưới bên phải để tạo bộ thẻ hoặc thêm thẻ ghi nhớ mới.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(decks, key = { it.id }) { deck ->
                    DeckItemCard(
                        deck = deck,
                        isSelected = deck.id == selectedDeckId,
                        onStudyClick = { onSelectDeckForStudy(deck.id) },
                        onInspectCards = { inspectDeckId = deck.id },
                        onDeleteDeck = { deckToDelete = deck }
                    )
                }
            }
        }
    }

    if (showAddSheet) {
        AddDeckOrCardBottomSheet(
            decks = decks,
            initialDeckId = selectedDeckId,
            onDismiss = { showAddSheet = false },
            onCreateDeck = onCreateDeck,
            onCreateCard = onCreateCard
        )
    }

    val inspectedDeck = decks.find { it.id == inspectDeckId }
    if (inspectedDeck != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { inspectDeckId = null },
            sheetState = sheetState,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = inspectedDeck.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${inspectedDeck.totalCount} thẻ • ${inspectedDeck.masteredCount} đã thuộc",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    TextButton(
                        onClick = {
                            inspectDeckId = null
                            onSelectDeckForStudy(inspectedDeck.id)
                        }
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Học ngay")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))

                if (inspectedDeck.cards.isEmpty()) {
                    Text(
                        text = "Bộ thẻ này chưa có thẻ nào. Hãy dùng nút + để thêm thẻ mới.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 20.dp)
                    )
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.height(340.dp)
                    ) {
                        items(inspectedDeck.cards, key = { it.id }) { card ->
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (card.isMastered) {
                                            Icons.Rounded.CheckCircle
                                        } else {
                                            Icons.Rounded.RadioButtonUnchecked
                                        },
                                        contentDescription = null,
                                        tint = if (card.isMastered) {
                                            SuccessGreen
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = card.question,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = card.answer,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    IconButton(
                                        onClick = { cardToDelete = inspectedDeck to card }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.DeleteOutline,
                                            contentDescription = "Xóa thẻ",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    deckToDelete?.let { deck ->
        AlertDialog(
            onDismissRequest = { deckToDelete = null },
            title = { Text("Xóa bộ thẻ?") },
            text = {
                Text("Bạn có chắc muốn xóa bộ thẻ \"${deck.name}\" cùng toàn bộ ${deck.totalCount} thẻ bên trong không?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteDeck(deck.id)
                        deckToDelete = null
                    }
                ) {
                    Text("Xóa", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { deckToDelete = null }) {
                    Text("Hủy")
                }
            }
        )
    }

    cardToDelete?.let { (deck, card) ->
        AlertDialog(
            onDismissRequest = { cardToDelete = null },
            title = { Text("Xóa thẻ ghi nhớ?") },
            text = {
                Text("Bạn có chắc muốn xóa thẻ \"${card.question}\" khỏi bộ \"${deck.name}\" không?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteCard(deck.id, card.id)
                        cardToDelete = null
                    }
                ) {
                    Text("Xóa", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { cardToDelete = null }) {
                    Text("Hủy")
                }
            }
        )
    }
}

@Composable
private fun DeckItemCard(
    deck: Deck,
    isSelected: Boolean,
    onStudyClick: () -> Unit,
    onInspectCards: () -> Unit,
    onDeleteDeck: () -> Unit
) {
    val accent = deckAccentColor(deck.colorIndex)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onStudyClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = deckIcon(deck.iconKey),
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = deck.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = deck.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(onClick = onInspectCards) {
                    Icon(
                        imageVector = Icons.Rounded.FormatListBulleted,
                        contentDescription = "Xem danh sách thẻ",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onDeleteDeck) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Xóa bộ thẻ",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.85f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${deck.masteredCount} / ${deck.totalCount} thẻ đã thuộc",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${deck.progressPercent}% đã thuộc",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { deck.progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = accent,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round
            )
        }
    }
}
```

## Part 3: File #15 (`StudyScreen.kt`)

### 15. `app/src/main/java/com/hai/flashsv/ui/screens/StudyScreen.kt`
```kotlin
package com.hai.flashsv.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hai.flashsv.model.Deck
import com.hai.flashsv.model.Flashcard
import com.hai.flashsv.model.QuizQuestion
import com.hai.flashsv.model.StudyMode
import com.hai.flashsv.ui.components.deckAccentColor
import com.hai.flashsv.ui.theme.ErrorRed
import com.hai.flashsv.ui.theme.ErrorRedContainerDark
import com.hai.flashsv.ui.theme.ErrorRedContainerLight
import com.hai.flashsv.ui.theme.SuccessGreen
import com.hai.flashsv.ui.theme.SuccessGreenContainerDark
import com.hai.flashsv.ui.theme.SuccessGreenContainerLight

@Composable
fun StudyScreen(
    decks: List<Deck>,
    selectedDeckId: String?,
    isDarkMode: Boolean,
    onSelectDeck: (String) -> Unit,
    onSetCardMastered: (deckId: String, cardId: String, mastered: Boolean) -> Unit,
    onQuizCompleted: (scorePercent: Int) -> Unit,
    onNavigateToDecks: () -> Unit
) {
    val activeDeck = decks.find { it.id == selectedDeckId } ?: decks.firstOrNull()
    var studyMode by remember { mutableStateOf(StudyMode.FLASHCARD) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 12.dp)
    ) {
        if (decks.isEmpty() || activeDeck == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Rounded.Style,
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Chưa có bộ thẻ để học",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Hãy tạo một bộ thẻ ở tab Bộ thẻ để bắt đầu ôn tập.",
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onNavigateToDecks) {
                        Text("Đi tới Bộ thẻ")
                    }
                }
            }
            return
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(decks, key = { it.id }) { deck ->
                FilterChip(
                    selected = deck.id == activeDeck.id,
                    onClick = { onSelectDeck(deck.id) },
                    label = {
                        Text("${deck.name} (${deck.masteredCount}/${deck.totalCount})")
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {
                StudyMode.entries.forEach { mode ->
                    val selected = studyMode == mode
                    val bgColor by animateColorAsState(
                        targetValue = if (selected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            Color.Transparent
                        },
                        label = "modeBg"
                    )
                    val textColor by animateColorAsState(
                        targetValue = if (selected) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        label = "modeText"
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { studyMode = mode }
                            .padding(vertical = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = bgColor
                        ) {
                            Text(
                                text = mode.label,
                                modifier = Modifier.padding(vertical = 10.dp),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = textColor
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (activeDeck.cards.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Bộ thẻ \"${activeDeck.name}\" chưa có thẻ nào",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Quay lại tab Bộ thẻ và nhấn nút + để thêm thẻ mới.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onNavigateToDecks) {
                        Text("Thêm thẻ ngay")
                    }
                }
            }
        } else {
            when (studyMode) {
                StudyMode.FLASHCARD -> {
                    FlashcardModeContent(
                        deck = activeDeck,
                        onSetMastered = { cardId, mastered ->
                            onSetCardMastered(activeDeck.id, cardId, mastered)
                        }
                    )
                }

                StudyMode.QUIZ -> {
                    QuizModeContent(
                        deck = activeDeck,
                        allDecks = decks,
                        isDarkMode = isDarkMode,
                        onQuizCompleted = onQuizCompleted,
                        onBackToFlashcard = { studyMode = StudyMode.FLASHCARD }
                    )
                }
            }
        }
    }
}

@Composable
private fun FlashcardModeContent(
    deck: Deck,
    onSetMastered: (cardId: String, mastered: Boolean) -> Unit
) {
    var currentIndex by remember(deck.id) { mutableIntStateOf(0) }
    var isFlipped by remember(deck.id) { mutableStateOf(false) }

    val safeIndex = currentIndex.coerceIn(0, (deck.cards.size - 1).coerceAtLeast(0))
    if (safeIndex != currentIndex) {
        currentIndex = safeIndex
    }
    val currentCard = deck.cards[safeIndex]
    val accent = deckAccentColor(deck.colorIndex)

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 450),
        label = "flashcardFlip"
    )
    val density = LocalDensity.current.density

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Thẻ ${safeIndex + 1} / ${deck.cards.size}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = if (currentCard.isMastered) {
                    SuccessGreen.copy(alpha = 0.15f)
                } else {
                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f)
                }
            ) {
                Text(
                    text = if (currentCard.isMastered) "Đã thuộc" else "Chưa thuộc",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (currentCard.isMastered) SuccessGreen else MaterialTheme.colorScheme.tertiary
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LinearProgressIndicator(
            progress = { deck.progressFraction },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(999.dp)),
            color = accent,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            strokeCap = StrokeCap.Round
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(310.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clip(RoundedCornerShape(24.dp))
                .clickable { isFlipped = !isFlipped },
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (rotation <= 90f) {
                    MaterialTheme.colorScheme.surface
                } else {
                    MaterialTheme.colorScheme.primaryContainer
                }
            ),
            border = BorderStroke(
                width = 1.5.dp,
                color = if (rotation <= 90f) {
                    accent.copy(alpha = 0.35f)
                } else {
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                }
            )
        ) {
            if (rotation <= 90f) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.align(Alignment.TopStart),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "CÂU HỎI / THUẬT NGỮ",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = accent
                        )
                    }

                    Text(
                        text = currentCard.question,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.align(Alignment.Center)
                    )

                    Row(
                        modifier = Modifier.align(Alignment.BottomCenter),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Flip,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Chạm vào thẻ để lật xem đáp án",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { rotationY = 180f }
                        .padding(24.dp)
                ) {
                    Text(
                        text = "ĐÁP ÁN / GIẢI THÍCH",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.align(Alignment.TopStart)
                    )

                    Text(
                        text = currentCard.answer,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.align(Alignment.Center)
                    )

                    Text(
                        text = "Chạm để lật lại câu hỏi",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f),
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    onSetMastered(currentCard.id, false)
                    if (safeIndex < deck.cards.lastIndex) {
                        currentIndex = safeIndex + 1
                        isFlipped = false
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.tertiary
                )
            ) {
                Icon(Icons.Rounded.Close, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Chưa thuộc", fontWeight = FontWeight.SemiBold)
            }

            Button(
                onClick = {
                    onSetMastered(currentCard.id, true)
                    if (safeIndex < deck.cards.lastIndex) {
                        currentIndex = safeIndex + 1
                        isFlipped = false
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SuccessGreen,
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Đã thuộc", fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FilledTonalButton(
                onClick = {
                    if (safeIndex > 0) {
                        currentIndex = safeIndex - 1
                        isFlipped = false
                    }
                },
                enabled = safeIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Trước")
            }

            FilledTonalButton(
                onClick = {
                    if (safeIndex < deck.cards.lastIndex) {
                        currentIndex = safeIndex + 1
                        isFlipped = false
                    }
                },
                enabled = safeIndex < deck.cards.lastIndex,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Sau")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun QuizModeContent(
    deck: Deck,
    allDecks: List<Deck>,
    isDarkMode: Boolean,
    onQuizCompleted: (scorePercent: Int) -> Unit,
    onBackToFlashcard: () -> Unit
) {
    var quizSeed by remember(deck.id) { mutableIntStateOf(0) }
    val questions = remember(deck.id, deck.cards, quizSeed) {
        buildQuizQuestions(deck, allDecks)
    }

    var questionIndex by remember(deck.id, quizSeed) { mutableIntStateOf(0) }
    var selectedOption by remember(deck.id, quizSeed) { mutableStateOf<Int?>(null) }
    var score by remember(deck.id, quizSeed) { mutableIntStateOf(0) }
    var streak by remember(deck.id, quizSeed) { mutableIntStateOf(0) }
    var maxStreak by remember(deck.id, quizSeed) { mutableIntStateOf(0) }
    var isFinished by remember(deck.id, quizSeed) { mutableStateOf(false) }
    var statsRecorded by remember(deck.id, quizSeed) { mutableStateOf(false) }

    LaunchedEffect(isFinished) {
        if (isFinished && !statsRecorded && questions.isNotEmpty()) {
            statsRecorded = true
            val percent = (score * 100) / questions.size
            onQuizCompleted(percent)
        }
    }

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Cần ít nhất 1 thẻ để tạo bài trắc nghiệm.")
        }
        return
    }

    if (isFinished) {
        val percent = (score * 100) / questions.size
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Hoàn thành trắc nghiệm!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Bộ thẻ: ${deck.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        QuizSummaryStat(title = "Điểm số", value = "$score/${questions.size}")
                        QuizSummaryStat(title = "Tỷ lệ", value = "$percent%")
                        QuizSummaryStat(title = "Streak max", value = "$maxStreak")
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { quizSeed++ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Làm lại", fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onBackToFlashcard,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Quay lại Flashcard", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
        return
    }

    val currentQuestion = questions[questionIndex]
    val labels = listOf("A", "B", "C", "D")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Câu ${questionIndex + 1} / ${questions.size}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "Điểm: $score",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Streak $streak",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LinearProgressIndicator(
            progress = { (questionIndex + 1).toFloat() / questions.size.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(999.dp)),
            strokeCap = StrokeCap.Round
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Định nghĩa hoặc mô tả nào đúng với thuật ngữ sau?",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = currentQuestion.prompt,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        currentQuestion.options.forEachIndexed { idx, optionText ->
            val answered = selectedOption != null
            val isChosen = selectedOption == idx
            val isCorrect = idx == currentQuestion.correctIndex

            val containerColor = when {
                !answered -> MaterialTheme.colorScheme.surface
                isCorrect -> if (isDarkMode) SuccessGreenContainerDark else SuccessGreenContainerLight
                isChosen && !isCorrect -> if (isDarkMode) ErrorRedContainerDark else ErrorRedContainerLight
                else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
            }

            val borderColor = when {
                !answered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                isCorrect -> SuccessGreen
                isChosen && !isCorrect -> ErrorRed
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(enabled = !answered) {
                        selectedOption = idx
                        if (idx == currentQuestion.correctIndex) {
                            score++
                            streak++
                            if (streak > maxStreak) maxStreak = streak
                        } else {
                            streak = 0
                        }
                    },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = containerColor),
                border = BorderStroke(1.5.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = when {
                            answered && isCorrect -> SuccessGreen
                            answered && isChosen && !isCorrect -> ErrorRed
                            else -> MaterialTheme.colorScheme.primaryContainer
                        }
                    ) {
                        Text(
                            text = labels.getOrElse(idx) { "${idx + 1}" },
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (answered && (isCorrect || isChosen)) {
                                Color.White
                            } else {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            }
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (selectedOption != null) {
            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = {
                    if (questionIndex < questions.lastIndex) {
                        questionIndex++
                        selectedOption = null
                    } else {
                        isFinished = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = if (questionIndex < questions.lastIndex) "Câu tiếp theo" else "Xem kết quả",
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun QuizSummaryStat(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun buildQuizQuestions(deck: Deck, allDecks: List<Deck>): List<QuizQuestion> {
    if (deck.cards.isEmpty()) return emptyList()

    val sameDeckPool = deck.cards
    val otherDecksPool: List<Flashcard> = allDecks
        .filter { it.id != deck.id }
        .flatMap { it.cards }

    return deck.cards.shuffled().map { targetCard ->
        val sameDistractors = sameDeckPool
            .filter { it.id != targetCard.id && it.answer != targetCard.answer }
            .map { it.answer }
            .distinct()
            .shuffled()

        val combinedDistractors = if (sameDistractors.size >= 3) {
            sameDistractors.take(3)
        } else {
            val needed = 3 - sameDistractors.size
            val extraDistractors = otherDecksPool
                .filter { it.answer != targetCard.answer && it.answer !in sameDistractors }
                .map { it.answer }
                .distinct()
                .shuffled()
                .take(needed)
            sameDistractors + extraDistractors
        }

        val options = (combinedDistractors + targetCard.answer).shuffled()
        val correctIdx = options.indexOf(targetCard.answer)

        QuizQuestion(
            cardId = targetCard.id,
            prompt = targetCard.question,
            options = options,
            correctIndex = correctIdx
        )
    }
}
```

## Part 4: Files #16–#18

### 16. `app/src/main/java/com/hai/flashsv/ui/screens/PomodoroScreen.kt`
```kotlin
package com.hai.flashsv.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddTask
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hai.flashsv.model.PomodoroMode
import com.hai.flashsv.ui.components.PomodoroRingCanvas
import java.util.Locale

@Composable
fun PomodoroScreen(
    mode: PomodoroMode,
    remainingSeconds: Int,
    isRunning: Boolean,
    completedPomodoros: Int,
    onSelectMode: (PomodoroMode) -> Unit,
    onToggleRun: () -> Unit,
    onReset: () -> Unit,
    onAddDemoSession: () -> Unit
) {
    val totalSeconds = mode.durationSeconds.coerceAtLeast(1)
    val progress = remainingSeconds.toFloat() / totalSeconds.toFloat()
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)

    val accentColor = when (mode) {
        PomodoroMode.FOCUS -> MaterialTheme.colorScheme.primary
        PomodoroMode.SHORT_BREAK -> MaterialTheme.colorScheme.secondary
        PomodoroMode.LONG_BREAK -> MaterialTheme.colorScheme.tertiary
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
        ) {
            PomodoroMode.entries.forEach { preset ->
                FilterChip(
                    selected = mode == preset,
                    onClick = { onSelectMode(preset) },
                    label = { Text("${preset.label} (${preset.subtitle.replace(" phút", "p")})") }
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 28.dp, horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PomodoroRingCanvas(
                    progress = progress,
                    timeFormatted = timeFormatted,
                    modeLabel = mode.label,
                    accentColor = accentColor
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onReset,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Đặt lại", fontWeight = FontWeight.SemiBold)
                    }

                    Button(
                        onClick = onToggleRun,
                        modifier = Modifier
                            .weight(1.4f)
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                    ) {
                        Icon(
                            imageVector = if (isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isRunning) "Tạm dừng" else "Bắt đầu",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Timer,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Phiên tập trung đã hoàn thành",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "$completedPomodoros phiên (được lưu offline)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                TextButton(onClick = onAddDemoSession) {
                    Icon(
                        imageVector = Icons.Rounded.AddTask,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("+1 phiên demo", fontWeight = FontWeight.SemiBold)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Mẹo ôn thi: Học tập trung 25 phút với Flashcard rồi nghỉ 5 phút giúp ghi nhớ lâu hơn.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}
```

### 17. `app/src/main/java/com/hai/flashsv/ui/screens/StatsSettingsScreen.kt`
```kotlin
package com.hai.flashsv.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hai.flashsv.model.Deck
import com.hai.flashsv.model.StudyStats
import com.hai.flashsv.ui.components.DeckProgressBarChart
import com.hai.flashsv.ui.theme.SuccessGreen

@Composable
fun StatsSettingsScreen(
    decks: List<Deck>,
    stats: StudyStats,
    isDarkMode: Boolean,
    onToggleDarkMode: (Boolean) -> Unit,
    onRestoreSampleData: () -> Unit,
    onResetProgress: () -> Unit
) {
    var showRestoreDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    val totalCards = decks.sumOf { it.totalCount }
    val masteredCards = decks.sumOf { it.masteredCount }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Thống kê học tập",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatGridCard(
                title = "Thẻ đã thuộc",
                value = "$masteredCards / $totalCards",
                icon = Icons.Rounded.CheckCircle,
                accent = SuccessGreen,
                modifier = Modifier.weight(1f)
            )
            StatGridCard(
                title = "Bài Quiz đã làm",
                value = "${stats.quizzesTaken}",
                icon = Icons.Rounded.Quiz,
                accent = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatGridCard(
                title = "Điểm Quiz cao nhất",
                value = "${stats.bestScore}%",
                icon = Icons.Rounded.EmojiEvents,
                accent = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.weight(1f)
            )
            StatGridCard(
                title = "Phiên Pomodoro",
                value = "${stats.completedPomodoros}",
                icon = Icons.Rounded.Timer,
                accent = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.weight(1f)
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Tỷ lệ thuộc thẻ theo từng bộ",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Biểu đồ phần trăm thẻ đã thuộc (0% - 100%)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                DeckProgressBarChart(decks = decks)
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Cài đặt ứng dụng",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.DarkMode,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Chế độ tối (Dark Mode)",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = if (isDarkMode) "Đang bật giao diện tối" else "Đang bật giao diện sáng",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = onToggleDarkMode
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = { showRestoreDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.Restore, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Khôi phục dữ liệu mẫu", fontWeight = FontWeight.SemiBold)
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = { showResetDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteSweep,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Xóa tiến độ học",
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Thông tin tác giả & Học phần",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                AuthorInfoRow(label = "Sinh viên thực hiện", value = "Trương Văn Hải")
                AuthorInfoRow(label = "MSSV", value = "K235480106021")
                AuthorInfoRow(label = "Lớp", value = "K59KTP.K01")
                AuthorInfoRow(
                    label = "Học phần",
                    value = "Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419"
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }

    if (showRestoreDialog) {
        AlertDialog(
            onDismissRequest = { showRestoreDialog = false },
            title = { Text("Khôi phục dữ liệu mẫu?") },
            text = {
                Text("Thao tác này sẽ nạp lại 4 bộ thẻ mặc định (24 thẻ CNTT). Các bộ thẻ tự tạo hiện tại sẽ bị thay thế.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onRestoreSampleData()
                        showRestoreDialog = false
                    }
                ) {
                    Text("Khôi phục")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRestoreDialog = false }) {
                    Text("Hủy")
                }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Xóa tiến độ học?") },
            text = {
                Text("Toàn bộ thẻ sẽ trở về trạng thái \"Chưa thuộc\", đồng thời số bài Quiz, điểm cao nhất và số phiên Pomodoro sẽ đặt lại về 0.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    }
                ) {
                    Text("Xóa tiến độ", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Hủy")
                }
            }
        )
    }
}

@Composable
private fun StatGridCard(
    title: String,
    value: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AuthorInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = Icons.Rounded.Badge,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
            modifier = Modifier
                .padding(top = 2.dp)
                .size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}
```

### 18. `app/src/main/java/com/hai/flashsv/MainActivity.kt`
```kotlin
package com.hai.flashsv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import com.hai.flashsv.data.FlashRepository
import com.hai.flashsv.model.AppTab
import com.hai.flashsv.model.Deck
import com.hai.flashsv.model.Flashcard
import com.hai.flashsv.model.PomodoroMode
import com.hai.flashsv.ui.screens.DecksScreen
import com.hai.flashsv.ui.screens.PomodoroScreen
import com.hai.flashsv.ui.screens.StatsSettingsScreen
import com.hai.flashsv.ui.screens.StudyScreen
import com.hai.flashsv.ui.theme.FlashSVTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlashSvApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashSvApp() {
    val context = LocalContext.current
    val repository = remember { FlashRepository(context.applicationContext) }

    var decks by remember { mutableStateOf(repository.loadDecks()) }
    var stats by remember { mutableStateOf(repository.loadStats()) }
    var isDarkMode by remember { mutableStateOf(repository.loadDarkMode()) }

    var currentTab by remember { mutableStateOf(AppTab.DECKS) }
    var selectedDeckId by remember { mutableStateOf(decks.firstOrNull()?.id) }

    var pomodoroMode by remember { mutableStateOf(PomodoroMode.FOCUS) }
    var remainingSeconds by remember { mutableIntStateOf(PomodoroMode.FOCUS.durationSeconds) }
    var isPomodoroRunning by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(isPomodoroRunning, pomodoroMode) {
        while (isPomodoroRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds--
            if (remainingSeconds == 0) {
                isPomodoroRunning = false
                if (pomodoroMode == PomodoroMode.FOCUS) {
                    val updated = stats.copy(completedPomodoros = stats.completedPomodoros + 1)
                    stats = updated
                    repository.saveStats(updated)
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("Hoàn thành 1 phiên tập trung Pomodoro!")
                    }
                } else {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("Đã hết giờ ${pomodoroMode.label.lowercase()}!")
                    }
                }
            }
        }
    }

    FlashSVTheme(darkTheme = isDarkMode) {
        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (currentTab) {
                                AppTab.DECKS -> "FlashSV • Bộ thẻ"
                                AppTab.STUDY -> "FlashSV • Học tập"
                                AppTab.POMODORO -> "FlashSV • Pomodoro"
                                AppTab.STATS -> "FlashSV • Tiến độ & Cài đặt"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface
                    )
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentTab == AppTab.DECKS,
                        onClick = { currentTab = AppTab.DECKS },
                        icon = { Icon(Icons.Rounded.LibraryBooks, contentDescription = null) },
                        label = { Text(AppTab.DECKS.label) }
                    )
                    NavigationBarItem(
                        selected = currentTab == AppTab.STUDY,
                        onClick = { currentTab = AppTab.STUDY },
                        icon = { Icon(Icons.Rounded.School, contentDescription = null) },
                        label = { Text(AppTab.STUDY.label) }
                    )
                    NavigationBarItem(
                        selected = currentTab == AppTab.POMODORO,
                        onClick = { currentTab = AppTab.POMODORO },
                        icon = { Icon(Icons.Rounded.Timer, contentDescription = null) },
                        label = { Text(AppTab.POMODORO.label) }
                    )
                    NavigationBarItem(
                        selected = currentTab == AppTab.STATS,
                        onClick = { currentTab = AppTab.STATS },
                        icon = { Icon(Icons.Rounded.BarChart, contentDescription = null) },
                        label = { Text(AppTab.STATS.label) }
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (currentTab) {
                    AppTab.DECKS -> {
                        DecksScreen(
                            decks = decks,
                            selectedDeckId = selectedDeckId,
                            onSelectDeckForStudy = { deckId ->
                                selectedDeckId = deckId
                                currentTab = AppTab.STUDY
                            },
                            onCreateDeck = { name, description, colorIndex ->
                                val newDeck = Deck(
                                    id = "deck_${System.currentTimeMillis()}",
                                    name = name,
                                    description = description,
                                    iconKey = "book",
                                    colorIndex = colorIndex,
                                    cards = emptyList()
                                )
                                val updated = decks + newDeck
                                decks = updated
                                selectedDeckId = newDeck.id
                                repository.saveDecks(updated)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Đã tạo bộ thẻ \"$name\"")
                                }
                            },
                            onCreateCard = { deckId, question, answer ->
                                val newCard = Flashcard(
                                    id = "card_${System.currentTimeMillis()}",
                                    question = question,
                                    answer = answer,
                                    isMastered = false
                                )
                                val updated = decks.map { deck ->
                                    if (deck.id == deckId) {
                                        deck.copy(cards = deck.cards + newCard)
                                    } else {
                                        deck
                                    }
                                }
                                decks = updated
                                repository.saveDecks(updated)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Đã thêm thẻ mới")
                                }
                            },
                            onDeleteDeck = { deckId ->
                                val updated = decks.filterNot { it.id == deckId }
                                decks = updated
                                if (selectedDeckId == deckId) {
                                    selectedDeckId = updated.firstOrNull()?.id
                                }
                                repository.saveDecks(updated)
                            },
                            onDeleteCard = { deckId, cardId ->
                                val updated = decks.map { deck ->
                                    if (deck.id == deckId) {
                                        deck.copy(cards = deck.cards.filterNot { it.id == cardId })
                                    } else {
                                        deck
                                    }
                                }
                                decks = updated
                                repository.saveDecks(updated)
                            }
                        )
                    }

                    AppTab.STUDY -> {
                        StudyScreen(
                            decks = decks,
                            selectedDeckId = selectedDeckId,
                            isDarkMode = isDarkMode,
                            onSelectDeck = { deckId -> selectedDeckId = deckId },
                            onSetCardMastered = { deckId, cardId, mastered ->
                                val updated = decks.map { deck ->
                                    if (deck.id == deckId) {
                                        deck.copy(
                                            cards = deck.cards.map { card ->
                                                if (card.id == cardId) {
                                                    card.copy(isMastered = mastered)
                                                } else {
                                                    card
                                                }
                                            }
                                        )
                                    } else {
                                        deck
                                    }
                                }
                                decks = updated
                                repository.saveDecks(updated)
                            },
                            onQuizCompleted = { scorePercent ->
                                val updatedStats = stats.copy(
                                    quizzesTaken = stats.quizzesTaken + 1,
                                    bestScore = maxOf(stats.bestScore, scorePercent)
                                )
                                stats = updatedStats
                                repository.saveStats(updatedStats)
                            },
                            onNavigateToDecks = { currentTab = AppTab.DECKS }
                        )
                    }

                    AppTab.POMODORO -> {
                        PomodoroScreen(
                            mode = pomodoroMode,
                            remainingSeconds = remainingSeconds,
                            isRunning = isPomodoroRunning,
                            completedPomodoros = stats.completedPomodoros,
                            onSelectMode = { newMode ->
                                pomodoroMode = newMode
                                isPomodoroRunning = false
                                remainingSeconds = newMode.durationSeconds
                            },
                            onToggleRun = {
                                if (remainingSeconds == 0) {
                                    remainingSeconds = pomodoroMode.durationSeconds
                                }
                                isPomodoroRunning = !isPomodoroRunning
                            },
                            onReset = {
                                isPomodoroRunning = false
                                remainingSeconds = pomodoroMode.durationSeconds
                            },
                            onAddDemoSession = {
                                val updatedStats = stats.copy(
                                    completedPomodoros = stats.completedPomodoros + 1
                                )
                                stats = updatedStats
                                repository.saveStats(updatedStats)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Đã cộng +1 phiên Pomodoro demo")
                                }
                            }
                        )
                    }

                    AppTab.STATS -> {
                        StatsSettingsScreen(
                            decks = decks,
                            stats = stats,
                            isDarkMode = isDarkMode,
                            onToggleDarkMode = { enabled ->
                                isDarkMode = enabled
                                repository.saveDarkMode(enabled)
                            },
                            onRestoreSampleData = {
                                val restored = repository.restoreSampleDecks()
                                decks = restored
                                selectedDeckId = restored.firstOrNull()?.id
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Đã khôi phục 4 bộ thẻ mẫu (24 thẻ)")
                                }
                            },
                            onResetProgress = {
                                val (clearedDecks, clearedStats) = repository.resetProgress(decks)
                                decks = clearedDecks
                                stats = clearedStats
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Đã đặt lại toàn bộ tiến độ học")
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
```

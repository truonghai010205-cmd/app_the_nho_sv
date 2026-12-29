// Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01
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
                                AppTab.DECKS -> "ThẻNhớSV • Bộ thẻ"
                                AppTab.STUDY -> "ThẻNhớSV • Học tập"
                                AppTab.POMODORO -> "ThẻNhớSV • Pomodoro"
                                AppTab.STATS -> "ThẻNhớSV • Tiến độ & Cài đặt"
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

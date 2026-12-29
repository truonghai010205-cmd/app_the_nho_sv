// Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01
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

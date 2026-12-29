// Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01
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

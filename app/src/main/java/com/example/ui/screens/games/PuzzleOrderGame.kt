package com.example.ui.screens.games

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.PuzzleMode
import com.example.model.SequenceOrBlankItem
import com.example.ui.theme.LoacThemeTokens

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PuzzleOrderGame(
    puzzles: List<SequenceOrBlankItem>,
    accent: Color,
    xpReward: Int,
    onComplete: (scorePercent: Int) -> Unit,
    onBackToLesson: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extended = LoacThemeTokens.colors
    var currentIndex by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    var reported by remember { mutableStateOf(false) }

    val selectedIndices = remember(currentIndex) { mutableStateListOf<Int>() }
    var checked by remember(currentIndex) { mutableStateOf(false) }
    var isCorrectAnswer by remember(currentIndex) { mutableStateOf(false) }

    val total = puzzles.size.coerceAtLeast(1)

    if (isFinished) {
        val percent = ((correctCount.toFloat() / total.toFloat()) * 100f).toInt()
        LaunchedEffect(Unit) {
            if (!reported) {
                reported = true
                onComplete(percent)
            }
        }
        GameResultCard(
            title = if (percent == 100) "عبقري الترتيب!" else "أحسنت المحاولة!",
            subtitle = "أتممت $correctCount من $total تحديات بنجاح ($percent%).",
            xpText = "+$xpReward XP",
            accent = accent,
            onReplay = {
                currentIndex = 0
                correctCount = 0
                isFinished = false
                reported = false
                checked = false
                selectedIndices.clear()
            },
            onDone = onBackToLesson,
            modifier = modifier
        )
        return
    }

    val puzzle = puzzles[currentIndex]

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = accent.copy(alpha = 0.14f)
            ) {
                Text(
                    text = if (puzzle.mode == PuzzleMode.FILL_BLANK) "املأ الفراغ" else "رتّب الخطوات",
                    style = MaterialTheme.typography.labelLarge,
                    color = accent,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
            Text(
                text = "تحدي ${currentIndex + 1} / $total",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Text(
                text = puzzle.prompt,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            )
        }

        if (puzzle.mode == PuzzleMode.FILL_BLANK) {
            Text(
                text = "اختر الكلمة الصحيحة لإتمام القاعدة:",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                puzzle.items.forEachIndexed { idx, word ->
                    val isSelected = selectedIndices.contains(idx)
                    val isRight = puzzle.correctIndices.contains(idx)
                    val bg = when {
                        checked && isRight -> extended.successContainer
                        checked && isSelected && !isRight -> extended.errorContainer
                        isSelected -> accent.copy(alpha = 0.18f)
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val border = when {
                        checked && isRight -> extended.success
                        checked && isSelected && !isRight -> extended.error
                        isSelected -> accent
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = bg,
                        border = BorderStroke(1.5.dp, border),
                        modifier = Modifier
                            .clickable(enabled = !checked) {
                                selectedIndices.clear()
                                selectedIndices.add(idx)
                            }
                            .testTag("puzzle_blank_opt_$idx")
                    ) {
                        Text(
                            text = word,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)
                        )
                    }
                }
            }
        } else {
            // ORDER_STEPS mode
            Text(
                text = "انقر على الخطوات بالترتيب الصحيح (${selectedIndices.size}/${puzzle.items.size}):",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Selected Ordered Chain
            if (selectedIndices.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = accent.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedIndices.forEachIndexed { pos, itemIdx ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = accent
                                    ) {
                                        Text(
                                            text = "${pos + 1}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    Text(
                                        text = puzzle.items[itemIdx],
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Remaining Pool
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                puzzle.items.forEachIndexed { idx, step ->
                    val alreadyPicked = selectedIndices.contains(idx)
                    if (!alreadyPicked) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !checked) { selectedIndices.add(idx) }
                                .testTag("puzzle_step_$idx")
                        ) {
                            Text(
                                text = step,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }
            }

            if (selectedIndices.isNotEmpty() && !checked) {
                OutlinedButton(
                    onClick = { selectedIndices.clear() },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.Rounded.Clear, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("إعادة الترتيب")
                }
            }
        }

        if (!checked) {
            val ready = if (puzzle.mode == PuzzleMode.FILL_BLANK) {
                selectedIndices.isNotEmpty()
            } else {
                selectedIndices.size == puzzle.items.size
            }
            Button(
                onClick = {
                    val right = selectedIndices.toList() == puzzle.correctIndices
                    isCorrectAnswer = right
                    if (right) correctCount += 1
                    checked = true
                },
                enabled = ready,
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("puzzle_check_button")
            ) {
                Text("تحقق من الإجابة", style = MaterialTheme.typography.labelLarge)
            }
        }

        AnimatedVisibility(visible = checked) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isCorrectAnswer) extended.successContainer else extended.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = if (isCorrectAnswer) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                            contentDescription = null,
                            tint = if (isCorrectAnswer) extended.success else extended.error
                        )
                        Column {
                            Text(
                                text = if (isCorrectAnswer) "ممتاز! إجابة صحيحة" else "ليست الإجابة الصحيحة",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = puzzle.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                Button(
                    onClick = {
                        if (currentIndex + 1 < puzzles.size) {
                            currentIndex += 1
                            checked = false
                            selectedIndices.clear()
                        } else {
                            isFinished = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("puzzle_next_button")
                ) {
                    Text(
                        text = if (currentIndex + 1 < puzzles.size) "التحدي التالي" else "عرض النتيجة",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

package com.example.ui.screens.games

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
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
import com.example.model.MatchPair
import com.example.ui.components.DirectionalText
import com.example.ui.theme.LoacThemeTokens
import kotlinx.coroutines.delay

@Composable
fun MatchingGame(
    pairs: List<MatchPair>,
    accent: Color,
    xpReward: Int,
    onComplete: (scorePercent: Int) -> Unit,
    onBackToLesson: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extended = LoacThemeTokens.colors
    var roundSeed by remember { mutableIntStateOf(0) }
    val leftItems = remember(pairs, roundSeed) { pairs.shuffled() }
    val rightItems = remember(pairs, roundSeed) { pairs.shuffled() }

    var selectedLeftId by remember(roundSeed) { mutableStateOf<String?>(null) }
    var selectedRightId by remember(roundSeed) { mutableStateOf<String?>(null) }
    val matchedIds = remember(roundSeed) { mutableStateListOf<String>() }
    var wrongFlash by remember(roundSeed) { mutableStateOf(false) }
    var mistakes by remember(roundSeed) { mutableIntStateOf(0) }
    var reported by remember(roundSeed) { mutableStateOf(false) }

    LaunchedEffect(selectedLeftId, selectedRightId) {
        val left = selectedLeftId
        val right = selectedRightId
        if (left != null && right != null) {
            if (left == right) {
                if (left !in matchedIds) matchedIds.add(left)
                selectedLeftId = null
                selectedRightId = null
            } else {
                wrongFlash = true
                mistakes += 1
                delay(450L)
                wrongFlash = false
                selectedLeftId = null
                selectedRightId = null
            }
        }
    }

    if (matchedIds.size == pairs.size && pairs.isNotEmpty()) {
        val scorePercent = (100 - (mistakes * 12)).coerceIn(40, 100)
        LaunchedEffect(roundSeed) {
            if (!reported) {
                reported = true
                onComplete(scorePercent)
            }
        }
        GameResultCard(
            title = "ربط مثالي!",
            subtitle = "أكملت ربط جميع المصطلحات (${pairs.size}/${pairs.size}) بـ $mistakes أخطاء فقط.",
            xpText = "+$xpReward XP",
            accent = accent,
            onReplay = { roundSeed += 1 },
            onDone = onBackToLesson,
            modifier = modifier
        )
        return
    }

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
            Text(
                text = "انقر على مفهوم ثم على تعريفه المطابق",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = accent.copy(alpha = 0.14f)
            ) {
                Text(
                    text = "${matchedIds.size} / ${pairs.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = accent,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Left column: Terms / Formulas
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "المفهوم",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                leftItems.forEach { item ->
                    val isMatched = item.id in matchedIds
                    val isSelected = selectedLeftId == item.id
                    val bgColor = when {
                        isMatched -> extended.successContainer
                        isSelected && wrongFlash -> extended.errorContainer
                        isSelected -> accent.copy(alpha = 0.16f)
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val borderColor = when {
                        isMatched -> extended.success
                        isSelected && wrongFlash -> extended.error
                        isSelected -> accent
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = bgColor,
                        border = BorderStroke(1.5.dp, borderColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 70.dp)
                            .clickable(enabled = !isMatched && !wrongFlash) {
                                selectedLeftId = if (isSelected) null else item.id
                            }
                            .testTag("match_left_${item.id}")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            DirectionalText(text = item.left, isLtr = item.isLeftLtr) { txt ->
                                Text(
                                    text = txt,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isMatched) extended.success else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            // Right column: Definitions
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "المقابل / التعريف",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                rightItems.forEach { item ->
                    val isMatched = item.id in matchedIds
                    val isSelected = selectedRightId == item.id
                    val bgColor = when {
                        isMatched -> extended.successContainer
                        isSelected && wrongFlash -> extended.errorContainer
                        isSelected -> accent.copy(alpha = 0.16f)
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val borderColor = when {
                        isMatched -> extended.success
                        isSelected && wrongFlash -> extended.error
                        isSelected -> accent
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = bgColor,
                        border = BorderStroke(1.5.dp, borderColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 70.dp)
                            .clickable(enabled = !isMatched && !wrongFlash) {
                                selectedRightId = if (isSelected) null else item.id
                            }
                            .testTag("match_right_${item.id}")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = item.right,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (isMatched) extended.success else MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))
    }
}

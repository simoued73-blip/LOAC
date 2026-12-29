package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.GameType
import com.example.ui.LoacMainUiState
import com.example.ui.components.AsyncDrawableBanner
import com.example.ui.components.GameIconBadge
import com.example.ui.theme.CoralTertiary
import com.example.ui.theme.DeepGamesBackdrop
import com.example.ui.theme.IvoryOnBanner
import com.example.ui.theme.SaffronBright
import com.example.ui.theme.SoftGoldOnBanner
import com.example.ui.theme.subjectAccentColor

@Composable
fun GamesHubScreen(
    state: LoacMainUiState,
    onLaunchGame: (lessonId: String, gameType: GameType) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedGameType by remember { mutableStateOf(GameType.QUIZ_SPEED) }
    var selectedSubjectId by remember { mutableStateOf<String?>(null) }

    val filteredLessons = remember(state.allLessons, selectedSubjectId) {
        if (selectedSubjectId == null) state.allLessons
        else state.allLessons.filter { it.subjectId == selectedSubjectId }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Games Banner
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(164.dp)
                    ) {
                        AsyncDrawableBanner(
                            drawableRes = R.drawable.img_games_banner_1798527273857,
                            contentDescription = stringResource(R.string.cd_games_banner),
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            DeepGamesBackdrop.copy(alpha = 0.2f),
                                            DeepGamesBackdrop.copy(alpha = 0.88f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.Bottom
                        ) {
                            Text(
                                text = "مركز ألعاب LOAC",
                                style = MaterialTheme.typography.headlineMedium,
                                color = IvoryOnBanner
                            )
                            Text(
                                text = "اختر نوع اللعبة والمادة لتراجع دروسك بمتعة!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftGoldOnBanner
                            )
                        }
                    }
                }
            }

            // Pick Game Mode (2x2 grid)
            item {
                Text(
                    text = "1. اختر نوع اللعبة",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            item {
                val pairs = GameType.entries.chunked(2)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    pairs.forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { gType ->
                                val isSelected = selectedGameType == gType
                                val chipColor = when (gType) {
                                    GameType.QUIZ_SPEED -> CoralTertiary
                                    GameType.MATCHING -> MaterialTheme.colorScheme.primary
                                    GameType.FLASHCARDS -> SaffronBright
                                    GameType.BLANK_ORDER -> subjectAccentColor("french")
                                }
                                Card(
                                    shape = RoundedCornerShape(18.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (isSelected) chipColor else MaterialTheme.colorScheme.surface
                                    ),
                                    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { selectedGameType = gType }
                                        .testTag("hub_game_mode_${gType.name.lowercase()}")
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        GameIconBadge(
                                            gameType = gType,
                                            accentColor = if (isSelected) Color.White else chipColor,
                                            size = 40.dp
                                        )
                                        Text(
                                            text = gType.titleAr,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "+${gType.xpReward} XP",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isSelected) Color.White.copy(alpha = 0.9f) else chipColor
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Filter by Subject
            item {
                Text(
                    text = "2. اختر درساً لبدء «${selectedGameType.titleAr}»",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedSubjectId == null,
                        onClick = { selectedSubjectId = null },
                        label = { Text("كل المواد") }
                    )
                    state.subjects.forEach { subj ->
                        val accent = subjectAccentColor(subj.id)
                        FilterChip(
                            selected = selectedSubjectId == subj.id,
                            onClick = { selectedSubjectId = subj.id },
                            label = { Text(subj.nameAr) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = accent.copy(alpha = 0.16f),
                                selectedLabelColor = accent
                            )
                        )
                    }
                }
            }

            items(filteredLessons, key = { it.id }) { lesson ->
                val subject = state.subjects.firstOrNull { it.id == lesson.subjectId }
                val accent = subjectAccentColor(lesson.subjectId)
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onLaunchGame(lesson.id, selectedGameType) }
                        .testTag("hub_lesson_play_${lesson.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        GameIconBadge(gameType = selectedGameType, accentColor = accent, size = 44.dp)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${subject?.nameAr ?: ""} • الدورة ${lesson.semester}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = accent
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = "العب الآن",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(2.dp))
                                Text(
                                    text = "العب",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

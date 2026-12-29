package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.GameType
import com.example.model.Lesson
import com.example.ui.screens.games.FlashcardsGame
import com.example.ui.screens.games.MatchingGame
import com.example.ui.screens.games.PuzzleOrderGame
import com.example.ui.screens.games.SpeedQuizGame
import com.example.ui.theme.subjectAccentColor

@Composable
fun GamePlayScreen(
    lesson: Lesson,
    gameType: GameType,
    onGameCompleted: (scorePercent: Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val accent = subjectAccentColor(lesson.subjectId)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("game_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = gameType.titleAr,
                            style = MaterialTheme.typography.titleMedium,
                            color = accent,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = lesson.title,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            when (gameType) {
                GameType.QUIZ_SPEED -> SpeedQuizGame(
                    questions = lesson.quizQuestions,
                    accent = accent,
                    xpReward = gameType.xpReward,
                    onComplete = onGameCompleted,
                    onBackToLesson = onBack
                )
                GameType.MATCHING -> MatchingGame(
                    pairs = lesson.matchPairs,
                    accent = accent,
                    xpReward = gameType.xpReward,
                    onComplete = onGameCompleted,
                    onBackToLesson = onBack
                )
                GameType.FLASHCARDS -> FlashcardsGame(
                    cards = lesson.flashcards,
                    accent = accent,
                    xpReward = gameType.xpReward,
                    onComplete = onGameCompleted,
                    onBackToLesson = onBack
                )
                GameType.BLANK_ORDER -> PuzzleOrderGame(
                    puzzles = lesson.puzzles,
                    accent = accent,
                    xpReward = gameType.xpReward,
                    onComplete = onGameCompleted,
                    onBackToLesson = onBack
                )
            }
        }
    }
}

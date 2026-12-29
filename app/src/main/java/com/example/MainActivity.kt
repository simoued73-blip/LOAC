package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.GameType
import com.example.ui.AppScreen
import com.example.ui.BottomDestination
import com.example.ui.LoacViewModel
import com.example.ui.screens.GamePlayScreen
import com.example.ui.screens.GamesHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.theme.LoacTheme

class MainActivity : ComponentActivity() {
    private val viewModel: LoacViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            LoacTheme(darkTheme = state.stats.isDarkMode) {
                LoacAppRoot(viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun LoacAppRoot(viewModel: LoacViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val backStack by viewModel.backStack.collectAsStateWithLifecycle()
    val tutorState by viewModel.tutorState.collectAsStateWithLifecycle()
    val feedbackBanner by viewModel.feedbackBanner.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(feedbackBanner) {
        val msg = feedbackBanner
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearFeedbackBanner()
        }
    }

    val currentScreen = backStack.lastOrNull() ?: AppScreen.MainTabs()
    val showMainNav = currentScreen is AppScreen.MainTabs

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp && showMainNav
        val currentTab = (currentScreen as? AppScreen.MainTabs)?.tab ?: BottomDestination.Home

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (showMainNav && !useRail) {
                    LoacBottomBar(
                        currentTab = currentTab,
                        onSelectTab = viewModel::selectBottomTab
                    )
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    LoacNavigationRail(
                        currentTab = currentTab,
                        onSelectTab = viewModel::selectBottomTab
                    )
                }

                when (currentScreen) {
                    is AppScreen.MainTabs -> when (currentScreen.tab) {
                        BottomDestination.Home -> {
                            val dailyLesson = viewModel.pickDailyChallengeLesson(state)
                            HomeScreen(
                                state = state,
                                dailyChallengeLesson = dailyLesson,
                                subjectProgress = { id -> viewModel.subjectProgressFraction(id, state) },
                                onToggleTheme = viewModel::toggleDarkMode,
                                onOpenSubject = viewModel::openSubject,
                                onOpenLesson = { id -> viewModel.openLesson(id) },
                                onStartDailyChallenge = { lesson ->
                                    viewModel.openGame(lesson.id, GameType.QUIZ_SPEED)
                                }
                            )
                        }
                        BottomDestination.Games -> GamesHubScreen(
                            state = state,
                            onLaunchGame = viewModel::openGame
                        )
                        BottomDestination.Progress -> ProgressScreen(
                            state = state,
                            subjectProgress = { id -> viewModel.subjectProgressFraction(id, state) },
                            onToggleTheme = viewModel::toggleDarkMode,
                            onResetProgress = viewModel::resetProgress
                        )
                    }

                    is AppScreen.SubjectDetail -> {
                        val subject = viewModel.repository.getSubjectById(currentScreen.subjectId)
                        if (subject != null) {
                            SubjectDetailScreen(
                                subject = subject,
                                lessons = viewModel.getFilteredLessons(subject.id, state),
                                progressMap = state.progressMap,
                                overallProgress = viewModel.subjectProgressFraction(subject.id, state),
                                selectedSemester = state.selectedSemester,
                                searchQuery = state.lessonSearchQuery,
                                selectedFilter = state.lessonFilter,
                                onSelectSemester = viewModel::setSemester,
                                onSearchChange = viewModel::setSearchQuery,
                                onSelectFilter = viewModel::setLessonFilter,
                                onOpenLesson = { id -> viewModel.openLesson(id) },
                                onBack = viewModel::navigateBack
                            )
                        }
                    }

                    is AppScreen.LessonDetail -> {
                        val lesson = viewModel.repository.getLessonById(currentScreen.lessonId)
                        if (lesson != null) {
                            val subject = viewModel.repository.getSubjectById(lesson.subjectId)
                            LessonDetailScreen(
                                lesson = lesson,
                                subject = subject,
                                initialTab = currentScreen.initialTab,
                                progress = state.progressMap[lesson.id],
                                tutorMessages = tutorState.messagesByLesson[lesson.id].orEmpty(),
                                isTutorLoading = tutorState.isLoading,
                                onMarkRead = { viewModel.markLessonRead(lesson) },
                                onExerciseSolved = { count -> viewModel.recordExerciseSolved(lesson, count) },
                                onLaunchGame = { gameType -> viewModel.openGame(lesson.id, gameType) },
                                onAskTutor = { q -> viewModel.askTutor(lesson, q) },
                                onBack = viewModel::navigateBack
                            )
                        }
                    }

                    is AppScreen.GamePlay -> {
                        val lesson = viewModel.repository.getLessonById(currentScreen.lessonId)
                        if (lesson != null) {
                            GamePlayScreen(
                                lesson = lesson,
                                gameType = currentScreen.gameType,
                                onGameCompleted = { scorePercent ->
                                    viewModel.recordGameCompleted(lesson, currentScreen.gameType, scorePercent)
                                },
                                onBack = viewModel::navigateBack
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LoacBottomBar(
    currentTab: BottomDestination,
    onSelectTab: (BottomDestination) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp
    ) {
        NavigationBarItem(
            selected = currentTab == BottomDestination.Home,
            onClick = { onSelectTab(BottomDestination.Home) },
            icon = {
                Icon(
                    imageVector = if (currentTab == BottomDestination.Home) Icons.Rounded.Home else Icons.Outlined.Home,
                    contentDescription = stringResource(R.string.nav_home)
                )
            },
            label = { Text(stringResource(R.string.nav_home)) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("nav_home_tab")
        )
        NavigationBarItem(
            selected = currentTab == BottomDestination.Games,
            onClick = { onSelectTab(BottomDestination.Games) },
            icon = {
                Icon(
                    imageVector = if (currentTab == BottomDestination.Games) Icons.Rounded.SportsEsports else Icons.Outlined.SportsEsports,
                    contentDescription = stringResource(R.string.nav_games)
                )
            },
            label = { Text(stringResource(R.string.nav_games)) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("nav_games_tab")
        )
        NavigationBarItem(
            selected = currentTab == BottomDestination.Progress,
            onClick = { onSelectTab(BottomDestination.Progress) },
            icon = {
                Icon(
                    imageVector = if (currentTab == BottomDestination.Progress) Icons.Rounded.EmojiEvents else Icons.Outlined.EmojiEvents,
                    contentDescription = stringResource(R.string.nav_progress)
                )
            },
            label = { Text(stringResource(R.string.nav_progress)) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("nav_progress_tab")
        )
    }
}

@Composable
private fun LoacNavigationRail(
    currentTab: BottomDestination,
    onSelectTab: (BottomDestination) -> Unit
) {
    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        NavigationRailItem(
            selected = currentTab == BottomDestination.Home,
            onClick = { onSelectTab(BottomDestination.Home) },
            icon = {
                Icon(
                    imageVector = if (currentTab == BottomDestination.Home) Icons.Rounded.Home else Icons.Outlined.Home,
                    contentDescription = stringResource(R.string.nav_home)
                )
            },
            label = { Text(stringResource(R.string.nav_home)) }
        )
        NavigationRailItem(
            selected = currentTab == BottomDestination.Games,
            onClick = { onSelectTab(BottomDestination.Games) },
            icon = {
                Icon(
                    imageVector = if (currentTab == BottomDestination.Games) Icons.Rounded.SportsEsports else Icons.Outlined.SportsEsports,
                    contentDescription = stringResource(R.string.nav_games)
                )
            },
            label = { Text(stringResource(R.string.nav_games)) }
        )
        NavigationRailItem(
            selected = currentTab == BottomDestination.Progress,
            onClick = { onSelectTab(BottomDestination.Progress) },
            icon = {
                Icon(
                    imageVector = if (currentTab == BottomDestination.Progress) Icons.Rounded.EmojiEvents else Icons.Outlined.EmojiEvents,
                    contentDescription = stringResource(R.string.nav_progress)
                )
            },
            label = { Text(stringResource(R.string.nav_progress)) }
        )
    }
}

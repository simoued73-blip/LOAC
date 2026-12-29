package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiTutorRepository
import com.example.data.CurriculumRepository
import com.example.data.SampleAiTutorRepository
import com.example.data.TutorChatMessage
import com.example.data.local.LessonProgressEntity
import com.example.data.local.LoacDatabase
import com.example.data.local.UserStatsEntity
import com.example.model.BadgeItem
import com.example.model.GameType
import com.example.model.Lesson
import com.example.model.LessonFilter
import com.example.model.LessonTab
import com.example.model.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface BottomDestination {
    data object Home : BottomDestination
    data object Games : BottomDestination
    data object Progress : BottomDestination
}

sealed interface AppScreen {
    data class MainTabs(val tab: BottomDestination = BottomDestination.Home) : AppScreen
    data class SubjectDetail(val subjectId: String, val initialSemester: Int = 1) : AppScreen
    data class LessonDetail(val lessonId: String, val initialTab: LessonTab = LessonTab.EXPLAIN) : AppScreen
    data class GamePlay(val lessonId: String, val gameType: GameType) : AppScreen
}

data class TutorUiState(
    val messagesByLesson: Map<String, List<TutorChatMessage>> = emptyMap(),
    val isLoading: Boolean = false
)

data class LoacMainUiState(
    val subjects: List<Subject> = emptyList(),
    val allLessons: List<Lesson> = emptyList(),
    val progressMap: Map<String, LessonProgressEntity> = emptyMap(),
    val stats: UserStatsEntity = UserStatsEntity(),
    val badges: List<BadgeItem> = emptyList(),
    val selectedSemester: Int = 1,
    val lessonSearchQuery: String = "",
    val lessonFilter: LessonFilter = LessonFilter.ALL
)

class LoacViewModel(application: Application) : AndroidViewModel(application) {
    private val db = LoacDatabase.getInstance(application)
    val repository = CurriculumRepository(db.lessonProgressDao(), db.userStatsDao())
    val tutorRepository: AiTutorRepository = SampleAiTutorRepository()

    private val _backStack = MutableStateFlow<List<AppScreen>>(listOf(AppScreen.MainTabs()))
    val backStack: StateFlow<List<AppScreen>> = _backStack.asStateFlow()

    private val _selectedSemester = MutableStateFlow(1)
    private val _lessonSearchQuery = MutableStateFlow("")
    private val _lessonFilter = MutableStateFlow(LessonFilter.ALL)
    private val _tutorState = MutableStateFlow(TutorUiState())
    val tutorState: StateFlow<TutorUiState> = _tutorState.asStateFlow()

    private val _feedbackBanner = MutableStateFlow<String?>(null)
    val feedbackBanner: StateFlow<String?> = _feedbackBanner.asStateFlow()

    val uiState: StateFlow<LoacMainUiState> = combine(
        repository.observeProgressMap(),
        repository.observeStats(),
        _selectedSemester,
        _lessonSearchQuery,
        _lessonFilter
    ) { progressMap, stats, semester, search, filter ->
        LoacMainUiState(
            subjects = repository.subjects,
            allLessons = repository.allLessons,
            progressMap = progressMap,
            stats = stats,
            badges = repository.computeBadges(stats, progressMap),
            selectedSemester = semester,
            lessonSearchQuery = search,
            lessonFilter = filter
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LoacMainUiState(
            subjects = repository.subjects,
            allLessons = repository.allLessons
        )
    )

    fun selectBottomTab(tab: BottomDestination) {
        _backStack.value = listOf(AppScreen.MainTabs(tab))
    }

    fun openSubject(subjectId: String) {
        _lessonSearchQuery.value = ""
        _lessonFilter.value = LessonFilter.ALL
        _backStack.update { it + AppScreen.SubjectDetail(subjectId, _selectedSemester.value) }
    }

    fun openLesson(lessonId: String, initialTab: LessonTab = LessonTab.EXPLAIN) {
        viewModelScope.launch { repository.markLessonOpened(lessonId) }
        _backStack.update { it + AppScreen.LessonDetail(lessonId, initialTab) }
    }

    fun openGame(lessonId: String, gameType: GameType) {
        viewModelScope.launch { repository.markLessonOpened(lessonId) }
        _backStack.update { it + AppScreen.GamePlay(lessonId, gameType) }
    }

    fun navigateBack() {
        _backStack.update { stack ->
            if (stack.size > 1) stack.dropLast(1) else stack
        }
    }

    fun setSemester(semester: Int) {
        _selectedSemester.value = semester
    }

    fun setSearchQuery(query: String) {
        _lessonSearchQuery.value = query
    }

    fun setLessonFilter(filter: LessonFilter) {
        _lessonFilter.value = filter
    }

    fun markLessonRead(lesson: Lesson) {
        viewModelScope.launch {
            repository.markLessonRead(lesson)
            _feedbackBanner.value = "ممتاز! أكملت قراءة الدرس وحصلت على نقاط خبرة."
        }
    }

    fun recordExerciseSolved(lesson: Lesson, solvedCount: Int) {
        viewModelScope.launch {
            repository.recordExerciseSolved(lesson, solvedCount)
        }
    }

    fun recordGameCompleted(lesson: Lesson, gameType: GameType, scorePercent: Int) {
        viewModelScope.launch {
            repository.recordGameCompleted(lesson, gameType, scorePercent)
            _feedbackBanner.value = "أحسنت! أنهيت لعبة ${gameType.titleAr} بنجاح."
        }
    }

    fun clearFeedbackBanner() {
        _feedbackBanner.value = null
    }

    fun toggleDarkMode() {
        viewModelScope.launch { repository.toggleDarkMode() }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            _feedbackBanner.value = "تم إعادة ضبط التقدم المحلي بنجاح."
        }
    }

    fun askTutor(lesson: Lesson, question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty() || _tutorState.value.isLoading) return

        val existing = _tutorState.value.messagesByLesson[lesson.id].orEmpty()
        val userMsg = TutorChatMessage(
            id = "u_${System.currentTimeMillis()}",
            isUser = true,
            text = trimmed
        )
        _tutorState.update { state ->
            state.copy(
                messagesByLesson = state.messagesByLesson + (lesson.id to (existing + userMsg)),
                isLoading = true
            )
        }

        viewModelScope.launch {
            val reply = tutorRepository.askTutor(lesson, trimmed, existing)
            val botMsg = TutorChatMessage(
                id = "a_${System.currentTimeMillis()}",
                isUser = false,
                text = reply,
                isSampleNotice = !tutorRepository.isLiveAiEnabled
            )
            _tutorState.update { state ->
                val latest = state.messagesByLesson[lesson.id].orEmpty()
                state.copy(
                    messagesByLesson = state.messagesByLesson + (lesson.id to (latest + botMsg)),
                    isLoading = false
                )
            }
        }
    }

    fun getFilteredLessons(subjectId: String, state: LoacMainUiState): List<Lesson> {
        val query = state.lessonSearchQuery.trim().lowercase()
        return repository.getLessonsForSubject(subjectId, state.selectedSemester).filter { lesson ->
            val matchesQuery = query.isEmpty() ||
                lesson.title.lowercase().contains(query) ||
                lesson.subtitle.lowercase().contains(query)
            val progress = state.progressMap[lesson.id]
            val matchesFilter = when (state.lessonFilter) {
                LessonFilter.ALL -> true
                LessonFilter.NEW -> progress == null || (progress.stars == 0 && !progress.isReadCompleted)
                LessonFilter.LEARNING -> progress != null && !progress.isMastered && (progress.isReadCompleted || progress.exercisesSolvedCount > 0 || progress.completedGamesCount > 0)
                LessonFilter.MASTERED -> progress?.isMastered == true
            }
            matchesQuery && matchesFilter
        }
    }

    fun subjectProgressFraction(subjectId: String, state: LoacMainUiState): Float {
        val lessons = repository.getLessonsForSubject(subjectId)
        if (lessons.isEmpty()) return 0f
        val maxStars = lessons.size * 3
        val earned = lessons.sumOf { state.progressMap[it.id]?.stars ?: 0 }
        return earned.toFloat() / maxStars.toFloat()
    }

    fun pickDailyChallengeLesson(state: LoacMainUiState): Lesson {
        val last = state.stats.lastLessonId?.let { repository.getLessonById(it) }
        if (last != null) return last
        return state.allLessons.first()
    }
}

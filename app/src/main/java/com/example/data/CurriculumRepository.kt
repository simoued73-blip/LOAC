package com.example.data

import com.example.data.curriculum.ArabicCurriculum
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.curriculum.IslamicCurriculum
import com.example.data.curriculum.MathCurriculum
import com.example.data.curriculum.PhysicsCurriculum
import com.example.data.curriculum.SocialCurriculum
import com.example.data.curriculum.SubjectsCatalog
import com.example.data.curriculum.SvtCurriculum
import com.example.data.local.LessonProgressDao
import com.example.data.local.LessonProgressEntity
import com.example.data.local.UserStatsDao
import com.example.data.local.UserStatsEntity
import com.example.model.BadgeItem
import com.example.model.GameType
import com.example.model.Lesson
import com.example.model.Subject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.concurrent.TimeUnit

class CurriculumRepository(
    private val progressDao: LessonProgressDao,
    private val statsDao: UserStatsDao
) {
    val subjects: List<Subject> = SubjectsCatalog.allSubjects

    val allLessons: List<Lesson> =
        MathCurriculum.lessons +
            PhysicsCurriculum.lessons +
            SvtCurriculum.lessons +
            ArabicCurriculum.lessons +
            FrenchCurriculum.lessons +
            SocialCurriculum.lessons +
            IslamicCurriculum.lessons

    fun getSubjectById(subjectId: String): Subject? =
        subjects.firstOrNull { it.id == subjectId }

    fun getLessonById(lessonId: String): Lesson? =
        allLessons.firstOrNull { it.id == lessonId }

    fun getLessonsForSubject(subjectId: String, semester: Int? = null): List<Lesson> =
        allLessons
            .filter { it.subjectId == subjectId && (semester == null || it.semester == semester) }
            .sortedWith(compareBy({ it.semester }, { it.orderIndex }))

    fun observeProgressMap(): Flow<Map<String, LessonProgressEntity>> =
        progressDao.observeAllProgress().map { list -> list.associateBy { it.lessonId } }

    fun observeStats(): Flow<UserStatsEntity> =
        statsDao.observeStats().map { it ?: UserStatsEntity() }

    private fun currentDayEpoch(): Long =
        TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())

    private fun computeStars(progress: LessonProgressEntity): Int {
        var score = 0
        if (progress.isReadCompleted) score += 1
        if (progress.exercisesSolvedCount >= 1) score += 1
        if (progress.completedGamesCount >= 2) score += 1
        return score.coerceIn(0, 3)
    }

    private suspend fun updateStatsOnAction(
        xpDelta: Int,
        lessonId: String? = null,
        incrementGames: Boolean = false,
        incrementExercises: Boolean = false
    ) {
        val current = statsDao.getStatsOnce() ?: UserStatsEntity()
        val today = currentDayEpoch()
        val newStreak = when {
            current.lastActiveDayEpoch == 0L -> 1
            current.lastActiveDayEpoch == today -> current.streakDays.coerceAtLeast(1)
            today - current.lastActiveDayEpoch == 1L -> current.streakDays + 1
            else -> 1
        }
        statsDao.upsertStats(
            current.copy(
                totalXp = (current.totalXp + xpDelta).coerceAtLeast(0),
                streakDays = newStreak,
                lastActiveDayEpoch = today,
                gamesPlayedCount = current.gamesPlayedCount + if (incrementGames) 1 else 0,
                exercisesSolvedTotal = current.exercisesSolvedTotal + if (incrementExercises) 1 else 0,
                lastLessonId = lessonId ?: current.lastLessonId
            )
        )
    }

    suspend fun markLessonOpened(lessonId: String) {
        val current = statsDao.getStatsOnce() ?: UserStatsEntity()
        statsDao.upsertStats(current.copy(lastLessonId = lessonId))
    }

    suspend fun markLessonRead(lesson: Lesson) {
        val existing = progressDao.getProgressById(lesson.id)
            ?: LessonProgressEntity(lessonId = lesson.id, subjectId = lesson.subjectId)
        val firstTime = !existing.isReadCompleted
        val updated = existing.copy(
            isReadCompleted = true,
            lastStudiedAt = System.currentTimeMillis()
        )
        progressDao.upsertProgress(updated.copy(stars = computeStars(updated)))
        updateStatsOnAction(xpDelta = if (firstTime) 20 else 5, lessonId = lesson.id)
    }

    suspend fun recordExerciseSolved(lesson: Lesson, solvedCount: Int) {
        val existing = progressDao.getProgressById(lesson.id)
            ?: LessonProgressEntity(lessonId = lesson.id, subjectId = lesson.subjectId)
        val increased = solvedCount > existing.exercisesSolvedCount
        val updated = existing.copy(
            exercisesSolvedCount = maxOf(existing.exercisesSolvedCount, solvedCount),
            lastStudiedAt = System.currentTimeMillis()
        )
        progressDao.upsertProgress(updated.copy(stars = computeStars(updated)))
        if (increased) {
            updateStatsOnAction(
                xpDelta = 15,
                lessonId = lesson.id,
                incrementExercises = true
            )
        }
    }

    suspend fun recordGameCompleted(lesson: Lesson, gameType: GameType, scorePercent: Int) {
        val existing = progressDao.getProgressById(lesson.id)
            ?: LessonProgressEntity(lessonId = lesson.id, subjectId = lesson.subjectId)
        val updatedBase = when (gameType) {
            GameType.QUIZ_SPEED -> existing.copy(
                quizCompleted = true,
                quizBestScore = maxOf(existing.quizBestScore, scorePercent)
            )
            GameType.MATCHING -> existing.copy(matchingCompleted = true)
            GameType.FLASHCARDS -> existing.copy(flashcardsCompleted = true)
            GameType.BLANK_ORDER -> existing.copy(puzzleCompleted = true)
        }.copy(lastStudiedAt = System.currentTimeMillis())

        val wasCompletedBefore = when (gameType) {
            GameType.QUIZ_SPEED -> existing.quizCompleted
            GameType.MATCHING -> existing.matchingCompleted
            GameType.FLASHCARDS -> existing.flashcardsCompleted
            GameType.BLANK_ORDER -> existing.puzzleCompleted
        }
        val xpBonus = if (!wasCompletedBefore) gameType.xpReward else (gameType.xpReward / 3)
        progressDao.upsertProgress(updatedBase.copy(stars = computeStars(updatedBase)))
        updateStatsOnAction(
            xpDelta = xpBonus,
            lessonId = lesson.id,
            incrementGames = true
        )
    }

    suspend fun toggleDarkMode() {
        val current = statsDao.getStatsOnce() ?: UserStatsEntity()
        statsDao.upsertStats(current.copy(isDarkMode = !current.isDarkMode))
    }

    suspend fun resetAllProgress() {
        val current = statsDao.getStatsOnce() ?: UserStatsEntity()
        progressDao.clearAllProgress()
        statsDao.upsertStats(UserStatsEntity(isDarkMode = current.isDarkMode))
    }

    fun computeBadges(
        stats: UserStatsEntity,
        progressMap: Map<String, LessonProgressEntity>
    ): List<BadgeItem> {
        val readCount = progressMap.values.count { it.isReadCompleted }
        val masteredCount = progressMap.values.count { it.isMastered }
        val allFourGamesOnAny = progressMap.values.any { it.completedGamesCount == 4 }
        return listOf(
            BadgeItem("first_lesson", "أول خطوة", "أكملت قراءة أول درس", readCount >= 1, "book"),
            BadgeItem("gamer_3", "بطل الألعاب", "لعبت 3 ألعاب تعليمية", stats.gamesPlayedCount >= 3, "game"),
            BadgeItem("all_4", "إتقان كامل", "أنهيت الألعاب الأربع لدرس واحد", allFourGamesOnAny, "star"),
            BadgeItem("streak_3", "المثابرة", "حافظت على سلسلة 3 أيام", stats.streakDays >= 3, "flame"),
            BadgeItem("xp_300", "جامع النقاط", "وصلت إلى 300 نقطة خبرة", stats.totalXp >= 300, "bolt"),
            BadgeItem("master_5", "نجم الثانية إعدادي", "أتقنت 5 دروس بـ 3 نجوم", masteredCount >= 5, "trophy")
        )
    }
}

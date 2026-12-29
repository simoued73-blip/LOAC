package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val subjectId: String,
    val isReadCompleted: Boolean = false,
    val exercisesSolvedCount: Int = 0,
    val quizBestScore: Int = 0,
    val quizCompleted: Boolean = false,
    val matchingCompleted: Boolean = false,
    val flashcardsCompleted: Boolean = false,
    val puzzleCompleted: Boolean = false,
    val stars: Int = 0,
    val lastStudiedAt: Long = System.currentTimeMillis()
) {
    val completedGamesCount: Int
        get() = listOf(quizCompleted, matchingCompleted, flashcardsCompleted, puzzleCompleted).count { it }

    val isMastered: Boolean
        get() = stars >= 3
}

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val streakDays: Int = 1,
    val lastActiveDayEpoch: Long = 0L,
    val gamesPlayedCount: Int = 0,
    val exercisesSolvedTotal: Int = 0,
    val isDarkMode: Boolean = false,
    val lastLessonId: String? = null
) {
    val level: Int
        get() = (totalXp / 200) + 1

    val xpInCurrentLevel: Int
        get() = totalXp % 200

    val xpForNextLevel: Int
        get() = 200
}

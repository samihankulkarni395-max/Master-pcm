package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "formula_progress")
data class FormulaProgressEntity(
    @PrimaryKey val formulaId: String,
    val chapterId: String,
    val status: String = "UNREVIEWED",
    val isBookmarked: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "chapter_bookmarks")
data class ChapterBookmarkEntity(
    @PrimaryKey val chapterId: String,
    val isBookmarked: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "question_attempts")
data class QuestionAttemptEntity(
    @PrimaryKey val questionId: String,
    val chapterId: String,
    val selectedAnswer: String,
    val isCorrect: Boolean,
    val isBookmarked: Boolean = false,
    val attemptsCount: Int = 1,
    val timestamp: Long = System.currentTimeMillis(),
)

@Entity(tableName = "recent_chapters")
data class RecentChapterEntity(
    @PrimaryKey val chapterId: String,
    val lastFormulaIndex: Int = 0,
    val lastOpenedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "ai_doubt_history")
data class AiDoubtHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val prompt: String,
    val response: String,
    val hasImage: Boolean = false,
    val timestamp: Long = System.currentTimeMillis(),
)

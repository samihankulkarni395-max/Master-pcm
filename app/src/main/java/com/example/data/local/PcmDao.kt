package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PcmDao {
    @Query("SELECT * FROM formula_progress")
    fun observeAllFormulaProgress(): Flow<List<FormulaProgressEntity>>

    @Query("SELECT * FROM formula_progress WHERE formulaId = :formulaId LIMIT 1")
    suspend fun getFormulaProgress(formulaId: String): FormulaProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFormulaProgress(entity: FormulaProgressEntity)

    @Query("UPDATE formula_progress SET isBookmarked = 0")
    suspend fun clearAllFormulaBookmarks()

    @Query("DELETE FROM formula_progress")
    suspend fun clearAllFormulaProgress()

    @Query("SELECT * FROM chapter_bookmarks")
    fun observeChapterBookmarks(): Flow<List<ChapterBookmarkEntity>>

    @Query("SELECT * FROM chapter_bookmarks WHERE chapterId = :chapterId LIMIT 1")
    suspend fun getChapterBookmark(chapterId: String): ChapterBookmarkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChapterBookmark(entity: ChapterBookmarkEntity)

    @Query("DELETE FROM chapter_bookmarks")
    suspend fun clearAllChapterBookmarks()

    @Query("SELECT * FROM question_attempts")
    fun observeAllQuestionAttempts(): Flow<List<QuestionAttemptEntity>>

    @Query("SELECT * FROM question_attempts WHERE questionId = :questionId LIMIT 1")
    suspend fun getQuestionAttempt(questionId: String): QuestionAttemptEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuestionAttempt(entity: QuestionAttemptEntity)

    @Query("UPDATE question_attempts SET isBookmarked = 0")
    suspend fun clearAllQuestionBookmarks()

    @Query("DELETE FROM question_attempts")
    suspend fun clearAllQuestionAttempts()

    @Query("SELECT * FROM recent_chapters ORDER BY lastOpenedAt DESC LIMIT 12")
    fun observeRecentChapters(): Flow<List<RecentChapterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRecentChapter(entity: RecentChapterEntity)

    @Query("DELETE FROM recent_chapters")
    suspend fun clearRecentChapters()

    @Query("SELECT * FROM ai_doubt_history ORDER BY timestamp DESC LIMIT 30")
    fun observeDoubtHistory(): Flow<List<AiDoubtHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDoubt(entity: AiDoubtHistoryEntity)

    @Query("DELETE FROM ai_doubt_history WHERE id = :id")
    suspend fun deleteDoubt(id: Long)
}

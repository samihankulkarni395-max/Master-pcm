package com.example.data.repository

import com.example.content.PcmCurriculum
import com.example.data.local.AiDoubtHistoryEntity
import com.example.data.local.ChapterBookmarkEntity
import com.example.data.local.FormulaProgressEntity
import com.example.data.local.PcmDao
import com.example.data.local.QuestionAttemptEntity
import com.example.data.local.RecentChapterEntity
import com.example.data.preferences.UserPreferences
import com.example.data.preferences.UserPreferencesRepository
import com.example.model.Chapter
import com.example.model.RevisionMode
import com.example.model.RevisionStatus
import com.example.model.SubjectId
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PcmRepository(
    private val dao: PcmDao,
    private val prefsRepo: UserPreferencesRepository,
) {
    val preferences: Flow<UserPreferences> = prefsRepo.preferences

    val formulaProgressMap: Flow<Map<String, FormulaProgressEntity>> =
        dao.observeAllFormulaProgress().map { list -> list.associateBy { it.formulaId } }

    val chapterBookmarks: Flow<Set<String>> =
        dao.observeChapterBookmarks().map { list -> list.filter { it.isBookmarked }.map { it.chapterId }.toSet() }

    val questionAttemptsMap: Flow<Map<String, QuestionAttemptEntity>> =
        dao.observeAllQuestionAttempts().map { list -> list.associateBy { it.questionId } }

    val recentChapters: Flow<List<RecentChapterEntity>> = dao.observeRecentChapters()

    val doubtHistory: Flow<List<AiDoubtHistoryEntity>> = dao.observeDoubtHistory()

    suspend fun toggleFormulaBookmark(formulaId: String, chapterId: String) {
        val current = dao.getFormulaProgress(formulaId)
        val next = FormulaProgressEntity(
            formulaId = formulaId,
            chapterId = chapterId,
            status = current?.status ?: RevisionStatus.UNREVIEWED.name,
            isBookmarked = !(current?.isBookmarked ?: false),
            updatedAt = System.currentTimeMillis()
        )
        dao.upsertFormulaProgress(next)
    }

    suspend fun setFormulaStatus(formulaId: String, chapterId: String, status: RevisionStatus) {
        val current = dao.getFormulaProgress(formulaId)
        val next = FormulaProgressEntity(
            formulaId = formulaId,
            chapterId = chapterId,
            status = status.name,
            isBookmarked = current?.isBookmarked ?: false,
            updatedAt = System.currentTimeMillis()
        )
        dao.upsertFormulaProgress(next)
    }

    suspend fun toggleChapterBookmark(chapterId: String) {
        val current = dao.getChapterBookmark(chapterId)
        dao.upsertChapterBookmark(
            ChapterBookmarkEntity(
                chapterId = chapterId,
                isBookmarked = !(current?.isBookmarked ?: false),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun recordQuestionAttempt(questionId: String, chapterId: String, selectedAnswer: String, isCorrect: Boolean) {
        val current = dao.getQuestionAttempt(questionId)
        dao.upsertQuestionAttempt(
            QuestionAttemptEntity(
                questionId = questionId,
                chapterId = chapterId,
                selectedAnswer = selectedAnswer,
                isCorrect = isCorrect,
                isBookmarked = current?.isBookmarked ?: false,
                attemptsCount = (current?.attemptsCount ?: 0) + 1,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleQuestionBookmark(questionId: String, chapterId: String) {
        val current = dao.getQuestionAttempt(questionId)
        dao.upsertQuestionAttempt(
            QuestionAttemptEntity(
                questionId = questionId,
                chapterId = chapterId,
                selectedAnswer = current?.selectedAnswer ?: "",
                isCorrect = current?.isCorrect ?: false,
                isBookmarked = !(current?.isBookmarked ?: false),
                attemptsCount = current?.attemptsCount ?: 0,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun markChapterOpened(chapter: Chapter, formulaIndex: Int = 0) {
        dao.upsertRecentChapter(
            RecentChapterEntity(
                chapterId = chapter.id,
                lastFormulaIndex = formulaIndex,
                lastOpenedAt = System.currentTimeMillis()
            )
        )
        prefsRepo.saveLastPosition(chapter.subjectId.name, chapter.id, formulaIndex)
    }

    suspend fun saveDoubt(prompt: String, response: String, hasImage: Boolean) {
        dao.insertDoubt(
            AiDoubtHistoryEntity(
                prompt = prompt,
                response = response,
                hasImage = hasImage,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun deleteDoubt(id: Long) = dao.deleteDoubt(id)

    suspend fun setThemeMode(mode: ThemeMode) = prefsRepo.setThemeMode(mode)
    suspend fun setFontScale(scale: Float) = prefsRepo.setFontScale(scale)
    suspend fun setAnimationsEnabled(enabled: Boolean) = prefsRepo.setAnimationsEnabled(enabled)
    suspend fun setSoundEnabled(enabled: Boolean) = prefsRepo.setSoundEnabled(enabled)
    suspend fun setSpeechSpeed(speed: Float) = prefsRepo.setSpeechSpeed(speed)
    suspend fun setDefaultRevisionMode(mode: RevisionMode) = prefsRepo.setDefaultRevisionMode(mode)

    suspend fun resetAllProgress() {
        dao.clearAllFormulaProgress()
        dao.clearAllQuestionAttempts()
        dao.clearRecentChapters()
        prefsRepo.clearLastPosition()
    }

    suspend fun clearAllBookmarks() {
        dao.clearAllFormulaBookmarks()
        dao.clearAllChapterBookmarks()
        dao.clearAllQuestionBookmarks()
    }

    fun getChapterCompletion(chapter: Chapter, progress: Map<String, FormulaProgressEntity>): Float {
        if (chapter.formulas.isEmpty()) return 0f
        val learned = chapter.formulas.count { progress[it.id]?.status == RevisionStatus.LEARNED.name }
        return learned.toFloat() / chapter.formulas.size.toFloat()
    }

    fun getSubjectCompletion(subjectId: SubjectId, progress: Map<String, FormulaProgressEntity>): Float {
        val chapters = PcmCurriculum.chaptersFor(subjectId)
        val total = chapters.sumOf { it.formulas.size }
        if (total == 0) return 0f
        val learned = chapters.sumOf { ch ->
            ch.formulas.count { progress[it.id]?.status == RevisionStatus.LEARNED.name }
        }
        return learned.toFloat() / total.toFloat()
    }
}

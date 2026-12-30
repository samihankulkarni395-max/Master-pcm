package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.content.PcmCurriculum
import com.example.data.local.AiDoubtHistoryEntity
import com.example.data.local.AppDatabase
import com.example.data.local.FormulaProgressEntity
import com.example.data.local.QuestionAttemptEntity
import com.example.data.local.RecentChapterEntity
import com.example.data.preferences.UserPreferences
import com.example.data.preferences.UserPreferencesRepository
import com.example.data.repository.PcmRepository
import com.example.model.Chapter
import com.example.model.RevisionMode
import com.example.model.RevisionStatus
import com.example.model.SubjectId
import com.example.ui.theme.ThemeMode
import com.example.voice.TtsManager
import com.example.voice.TtsPlaybackState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class BottomTab(val label: String) {
    HOME("Home"),
    SUBJECTS("Subjects"),
    REVISION("Revision"),
    PRACTICE("Practice"),
    PROGRESS("Progress"),
}

sealed interface AppRoute {
    data object MainTabs : AppRoute
    data class ChapterList(val subjectId: SubjectId) : AppRoute
    data class ChapterDetail(val chapterId: String, val initialSection: Int = 0) : AppRoute
    data class Flashcards(val chapterId: String, val startIndex: Int = 0, val customFormulaIds: List<String>? = null, val titleOverride: String? = null) : AppRoute
    data class PracticeSession(val chapterId: String? = null, val incorrectOnly: Boolean = false, val subjectId: SubjectId? = null) : AppRoute
    data object GlobalSearch : AppRoute
    data object Bookmarks : AppRoute
    data object AiDoubt : AppRoute
    data object Settings : AppRoute
    data class FormulaCompare(val groupId: String? = null) : AppRoute
    data class FormulaSheet(val chapterId: String) : AppRoute
}

data class MainUiState(
    val prefs: UserPreferences = UserPreferences(),
    val formulaProgress: Map<String, FormulaProgressEntity> = emptyMap(),
    val chapterBookmarks: Set<String> = emptySet(),
    val questionAttempts: Map<String, QuestionAttemptEntity> = emptyMap(),
    val recentChapters: List<RecentChapterEntity> = emptyList(),
    val doubtHistory: List<AiDoubtHistoryEntity> = emptyList(),
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val prefsRepo = UserPreferencesRepository(application)
    val repository = PcmRepository(db.pcmDao(), prefsRepo)
    val ttsManager = TtsManager(application)

    init {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.Default) {
            PcmCurriculum.allChapters
            PcmCurriculum.allFormulas
            PcmCurriculum.allQuestions
        }
    }

    private val _selectedTab = MutableStateFlow(BottomTab.HOME)
    val selectedTab: StateFlow<BottomTab> = _selectedTab.asStateFlow()

    private val _backStack = MutableStateFlow<List<AppRoute>>(listOf(AppRoute.MainTabs))
    val backStack: StateFlow<List<AppRoute>> = _backStack.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    val ttsState: StateFlow<TtsPlaybackState> = ttsManager.state
    val activeTtsTag: StateFlow<String> = ttsManager.activeUtteranceTag

    val uiState: StateFlow<MainUiState> = combine(
        repository.preferences,
        repository.formulaProgressMap,
        repository.chapterBookmarks,
        repository.questionAttemptsMap,
        repository.recentChapters,
    ) { prefs, fmProg, chBm, qAtt, recent ->
        MainUiState(prefs, fmProg, chBm, qAtt, recent)
    }.combine(repository.doubtHistory) { state, doubts ->
        state.copy(doubtHistory = doubts)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState()
    )

    fun selectTab(tab: BottomTab) {
        _selectedTab.value = tab
        _backStack.value = listOf(AppRoute.MainTabs)
    }

    fun navigate(route: AppRoute) {
        _backStack.value = _backStack.value + route
    }

    fun popBack(): Boolean {
        val current = _backStack.value
        return if (current.size > 1) {
            ttsManager.stop()
            _backStack.value = current.dropLast(1)
            true
        } else {
            false
        }
    }

    fun openChapter(chapterId: String, section: Int = 0) {
        val ch = PcmCurriculum.chapterById(chapterId) ?: return
        viewModelScope.launch { repository.markChapterOpened(ch, 0) }
        navigate(AppRoute.ChapterDetail(chapterId, section))
    }

    fun openFlashcards(chapterId: String, startIndex: Int = 0, customIds: List<String>? = null, title: String? = null) {
        val ch = PcmCurriculum.chapterById(chapterId)
        if (ch != null && customIds == null) {
            viewModelScope.launch { repository.markChapterOpened(ch, startIndex) }
        }
        navigate(AppRoute.Flashcards(chapterId, startIndex, customIds, title))
    }

    fun saveFlashcardPosition(chapterId: String, index: Int) {
        val ch = PcmCurriculum.chapterById(chapterId) ?: return
        viewModelScope.launch { repository.markChapterOpened(ch, index) }
    }

    fun toggleFormulaBookmark(formulaId: String, chapterId: String) {
        viewModelScope.launch { repository.toggleFormulaBookmark(formulaId, chapterId) }
    }

    fun setFormulaStatus(formulaId: String, chapterId: String, status: RevisionStatus) {
        viewModelScope.launch {
            repository.setFormulaStatus(formulaId, chapterId, status)
            _snackbarMessage.value = "Marked as ${status.label}"
        }
    }

    fun toggleChapterBookmark(chapterId: String) {
        viewModelScope.launch { repository.toggleChapterBookmark(chapterId) }
    }

    fun recordAttempt(questionId: String, chapterId: String, selected: String, isCorrect: Boolean) {
        viewModelScope.launch { repository.recordQuestionAttempt(questionId, chapterId, selected, isCorrect) }
    }

    fun toggleQuestionBookmark(questionId: String, chapterId: String) {
        viewModelScope.launch { repository.toggleQuestionBookmark(questionId, chapterId) }
    }

    fun saveDoubt(prompt: String, response: String, hasImage: Boolean) {
        viewModelScope.launch { repository.saveDoubt(prompt, response, hasImage) }
    }

    fun deleteDoubt(id: Long) {
        viewModelScope.launch { repository.deleteDoubt(id) }
    }

    fun setThemeMode(mode: ThemeMode) = viewModelScope.launch { repository.setThemeMode(mode) }
    fun setFontScale(scale: Float) = viewModelScope.launch { repository.setFontScale(scale) }
    fun setAnimationsEnabled(enabled: Boolean) = viewModelScope.launch { repository.setAnimationsEnabled(enabled) }
    fun setSoundEnabled(enabled: Boolean) = viewModelScope.launch { repository.setSoundEnabled(enabled) }
    fun setSpeechSpeed(speed: Float) = viewModelScope.launch {
        repository.setSpeechSpeed(speed)
        ttsManager.setSpeed(speed)
    }
    fun setDefaultRevisionMode(mode: RevisionMode) = viewModelScope.launch { repository.setDefaultRevisionMode(mode) }

    fun resetProgress() = viewModelScope.launch {
        repository.resetAllProgress()
        _snackbarMessage.value = "Revision progress cleared"
    }

    fun clearBookmarks() = viewModelScope.launch {
        repository.clearAllBookmarks()
        _snackbarMessage.value = "All bookmarks removed"
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun speak(text: String, tag: String) {
        if (!uiState.value.prefs.soundEnabled) {
            _snackbarMessage.value = "Audio narration is turned off in Settings"
            return
        }
        val currentState = ttsManager.state.value
        if (ttsManager.activeUtteranceTag.value == tag && currentState == TtsPlaybackState.SPEAKING) {
            ttsManager.pause()
        } else if (ttsManager.activeUtteranceTag.value == tag && currentState == TtsPlaybackState.PAUSED) {
            ttsManager.resume()
        } else {
            ttsManager.speak(text, tag, uiState.value.prefs.speechSpeed)
        }
    }

    fun stopSpeaking() = ttsManager.stop()

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
    }
}

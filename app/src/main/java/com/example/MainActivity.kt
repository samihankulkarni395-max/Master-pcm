package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ai.configureAppCheck
import com.example.content.PcmCurriculum
import com.example.model.SearchResultItem
import com.example.model.SubjectId
import com.example.ui.AppRoute
import com.example.ui.BottomTab
import com.example.ui.MainViewModel
import com.example.ui.screens.AiDoubtScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ChapterListScreen
import com.example.ui.screens.FormulaCompareScreen
import com.example.ui.screens.FormulaFlashcardsScreen
import com.example.ui.screens.FormulaSheetScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PracticeSessionScreen
import com.example.ui.screens.PracticeTabScreen
import com.example.ui.screens.ProgressTabScreen
import com.example.ui.screens.RevisionTabScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SubjectsTabScreen
import com.example.ui.theme.AccentCyan
import com.example.ui.theme.PcmMasterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            val vm: MainViewModel = viewModel()
            val uiState by vm.uiState.collectAsStateWithLifecycle()
            PcmMasterTheme(
                themeMode = uiState.prefs.themeMode,
                fontScaleMultiplier = uiState.prefs.fontScale,
                animationsEnabled = uiState.prefs.animationsEnabled,
            ) {
                PcmMasterApp(vm)
            }
        }
    }
}

private fun BottomTab.icon(selected: Boolean): ImageVector = when (this) {
    BottomTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
    BottomTab.SUBJECTS -> if (selected) Icons.Filled.MenuBook else Icons.Outlined.MenuBook
    BottomTab.REVISION -> if (selected) Icons.Filled.Refresh else Icons.Outlined.Refresh
    BottomTab.PRACTICE -> if (selected) Icons.Filled.Quiz else Icons.Outlined.Quiz
    BottomTab.PROGRESS -> if (selected) Icons.Filled.TrendingUp else Icons.Outlined.TrendingUp
}

@Composable
private fun PcmMasterApp(vm: MainViewModel) {
    val uiState by vm.uiState.collectAsStateWithLifecycle()
    val selectedTab by vm.selectedTab.collectAsStateWithLifecycle()
    val backStack by vm.backStack.collectAsStateWithLifecycle()
    val ttsState by vm.ttsState.collectAsStateWithLifecycle()
    val activeTtsTag by vm.activeTtsTag.collectAsStateWithLifecycle()
    val snackbarMessage by vm.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMessage) {
        val msg = snackbarMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        vm.consumeSnackbar()
    }

    val currentRoute = backStack.lastOrNull() ?: AppRoute.MainTabs
    val showChrome = currentRoute is AppRoute.MainTabs

    BackHandler(enabled = backStack.size > 1) {
        vm.popBack()
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 840.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            floatingActionButton = {
                if (showChrome) {
                    FloatingActionButton(
                        onClick = { vm.navigate(AppRoute.AiDoubt) },
                        containerColor = AccentCyan,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.testTag("fab_ai_doubt_solver")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = "Open Doubt Solver"
                        )
                    }
                }
            },
            bottomBar = {
                if (showChrome && !useNavRail) {
                    NavigationBar {
                        BottomTab.entries.forEach { tab ->
                            val isSelected = selectedTab == tab
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { vm.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tab.icon(isSelected),
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, maxLines = 1) },
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showChrome && useNavRail) {
                    NavigationRail {
                        BottomTab.entries.forEach { tab ->
                            val isSelected = selectedTab == tab
                            NavigationRailItem(
                                selected = isSelected,
                                onClick = { vm.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tab.icon(isSelected),
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, maxLines = 1) },
                                modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    val animDuration = if (uiState.prefs.animationsEnabled) 180 else 0
                    Crossfade(
                        targetState = currentRoute,
                        animationSpec = tween(durationMillis = animDuration),
                        label = "route_crossfade"
                    ) { route ->
                        when (route) {
                            AppRoute.MainTabs -> {
                                when (selectedTab) {
                                    BottomTab.HOME -> HomeScreen(
                                        uiState = uiState,
                                        onSubjectClick = { subj -> vm.navigate(AppRoute.ChapterList(subj)) },
                                        onContinueLearning = { chId, fmIdx -> vm.openFlashcards(chId, fmIdx) },
                                        onOpenChapter = { chId -> vm.openChapter(chId) },
                                        onOpenFlashcard = { chId, fmIdx -> vm.openFlashcards(chId, fmIdx) },
                                        onOpenSearch = { vm.navigate(AppRoute.GlobalSearch) },
                                        onOpenBookmarks = { vm.navigate(AppRoute.Bookmarks) },
                                        onOpenSettings = { vm.navigate(AppRoute.Settings) },
                                        onOpenAiDoubt = { vm.navigate(AppRoute.AiDoubt) },
                                        onQuickRevision = { vm.selectTab(BottomTab.REVISION) },
                                        onQuickPractice = { vm.selectTab(BottomTab.PRACTICE) },
                                        onOpenCompare = { vm.navigate(AppRoute.FormulaCompare(null)) },
                                    )
                                    BottomTab.SUBJECTS -> SubjectsTabScreen(
                                        uiState = uiState,
                                        onOpenChapter = { chId -> vm.openChapter(chId) },
                                        onToggleChapterBookmark = { chId -> vm.toggleChapterBookmark(chId) },
                                    )
                                    BottomTab.REVISION -> RevisionTabScreen(
                                        formulaProgress = uiState.formulaProgress,
                                        onStartDeck = { title, subj, ids ->
                                            val firstCh = ids.firstOrNull()?.let { PcmCurriculum.formulaById(it)?.first?.id } ?: "phy_1"
                                            vm.openFlashcards(firstCh, 0, ids, title)
                                        },
                                        onOpenBookmarks = { vm.navigate(AppRoute.Bookmarks) },
                                        onOpenCompare = { gid -> vm.navigate(AppRoute.FormulaCompare(gid)) },
                                        onOpenChapter = { chId -> vm.openChapter(chId) },
                                    )
                                    BottomTab.PRACTICE -> PracticeTabScreen(
                                        questionAttempts = uiState.questionAttempts,
                                        onStartMixed = { subj -> vm.navigate(AppRoute.PracticeSession(chapterId = null, incorrectOnly = false, subjectId = subj)) },
                                        onRetryIncorrect = { vm.navigate(AppRoute.PracticeSession(chapterId = null, incorrectOnly = true, subjectId = null)) },
                                        onStartChapterPractice = { chId -> vm.navigate(AppRoute.PracticeSession(chapterId = chId)) },
                                    )
                                    BottomTab.PROGRESS -> ProgressTabScreen(
                                        formulaProgress = uiState.formulaProgress,
                                        questionAttempts = uiState.questionAttempts,
                                        recentChapters = uiState.recentChapters,
                                        onOpenChapter = { chId -> vm.openChapter(chId) },
                                    )
                                }
                            }

                            is AppRoute.ChapterList -> ChapterListScreen(
                                subjectId = route.subjectId,
                                uiState = uiState,
                                onBack = { vm.popBack() },
                                onOpenChapter = { chId -> vm.openChapter(chId) },
                                onToggleBookmark = { chId -> vm.toggleChapterBookmark(chId) },
                            )

                            is AppRoute.ChapterDetail -> {
                                val chapter = PcmCurriculum.chapterById(route.chapterId)
                                if (chapter != null) {
                                    ChapterDetailScreen(
                                        chapter = chapter,
                                        initialSection = route.initialSection,
                                        formulaProgress = uiState.formulaProgress,
                                        questionAttempts = uiState.questionAttempts,
                                        isChapterBookmarked = chapter.id in uiState.chapterBookmarks,
                                        ttsState = ttsState,
                                        activeTtsTag = activeTtsTag,
                                        onBack = { vm.popBack() },
                                        onToggleChapterBookmark = { vm.toggleChapterBookmark(chapter.id) },
                                        onOpenFlashcards = { idx -> vm.openFlashcards(chapter.id, idx) },
                                        onOpenPractice = { vm.navigate(AppRoute.PracticeSession(chapterId = chapter.id)) },
                                        onOpenFormulaSheet = { vm.navigate(AppRoute.FormulaSheet(chapter.id)) },
                                        onOpenAiDoubt = { vm.navigate(AppRoute.AiDoubt) },
                                        onToggleFormulaBookmark = { fmId -> vm.toggleFormulaBookmark(fmId, chapter.id) },
                                        onSpeak = { text, tag -> vm.speak(text, tag) },
                                    )
                                }
                            }

                            is AppRoute.Flashcards -> {
                                val customIds = route.customFormulaIds
                                val chapter = PcmCurriculum.chapterById(route.chapterId)
                                val formulas = if (customIds != null) {
                                    customIds.mapNotNull { PcmCurriculum.formulaById(it)?.second }
                                } else {
                                    chapter?.formulas.orEmpty()
                                }
                                val title = route.titleOverride ?: chapter?.title ?: "Formula Flashcards"
                                val subj = chapter?.subjectId
                                    ?: formulas.firstOrNull()?.let { PcmCurriculum.chapterById(it.chapterId)?.subjectId }
                                    ?: SubjectId.PHYSICS

                                FormulaFlashcardsScreen(
                                    title = title,
                                    subjectId = subj,
                                    formulas = formulas,
                                    startIndex = route.startIndex,
                                    formulaProgress = uiState.formulaProgress,
                                    ttsState = ttsState,
                                    activeTtsTag = activeTtsTag,
                                    onBack = { vm.popBack() },
                                    onPageChanged = { fm, idx ->
                                        if (customIds == null) vm.saveFlashcardPosition(fm.chapterId, idx)
                                    },
                                    onToggleBookmark = { fmId, chId -> vm.toggleFormulaBookmark(fmId, chId) },
                                    onSetStatus = { fmId, chId, st -> vm.setFormulaStatus(fmId, chId, st) },
                                    onOpenCompare = { gid -> vm.navigate(AppRoute.FormulaCompare(gid)) },
                                    onJumpToFormula = { chId, fmId ->
                                        val targetCh = PcmCurriculum.chapterById(chId)
                                        val idx = targetCh?.formulas?.indexOfFirst { it.id == fmId }?.coerceAtLeast(0) ?: 0
                                        vm.openFlashcards(chId, idx)
                                    },
                                    onSpeak = { text, tag -> vm.speak(text, tag) },
                                )
                            }

                            is AppRoute.PracticeSession -> {
                                val questions = remember(route, uiState.questionAttempts) {
                                    when {
                                        route.incorrectOnly -> {
                                            val wrongIds = uiState.questionAttempts.values.filter { !it.isCorrect }.map { it.questionId }.toSet()
                                            PcmCurriculum.allQuestions.filter { it.id in wrongIds }
                                        }
                                        route.chapterId != null -> PcmCurriculum.chapterById(route.chapterId)?.questions.orEmpty()
                                        route.subjectId != null -> PcmCurriculum.chaptersFor(route.subjectId).flatMap { it.questions }.take(25)
                                        else -> PcmCurriculum.allQuestions.shuffled().take(25)
                                    }
                                }
                                val title = when {
                                    route.incorrectOnly -> "Retry Incorrect"
                                    route.chapterId != null -> PcmCurriculum.chapterById(route.chapterId)?.title ?: "Practice"
                                    route.subjectId != null -> "${route.subjectId.title} Drill"
                                    else -> "Mixed PCM Drill"
                                }
                                PracticeSessionScreen(
                                    title = title,
                                    questions = questions,
                                    questionAttempts = uiState.questionAttempts,
                                    onBack = { vm.popBack() },
                                    onRecordAttempt = { qId, chId, sel, ok -> vm.recordAttempt(qId, chId, sel, ok) },
                                    onToggleBookmark = { qId, chId -> vm.toggleQuestionBookmark(qId, chId) },
                                )
                            }

                            AppRoute.GlobalSearch -> GlobalSearchScreen(
                                onBack = { vm.popBack() },
                                onSelectResult = { hit ->
                                    when (hit) {
                                        is SearchResultItem.ChapterHit -> vm.openChapter(hit.chapterId)
                                        is SearchResultItem.FormulaHit -> {
                                            val ch = PcmCurriculum.chapterById(hit.chapterId)
                                            val idx = ch?.formulas?.indexOfFirst { it.id == hit.formula.id }?.coerceAtLeast(0) ?: 0
                                            vm.openFlashcards(hit.chapterId, idx)
                                        }
                                        is SearchResultItem.ConceptHit -> vm.openChapter(hit.chapterId, 1)
                                        is SearchResultItem.LawHit -> vm.openChapter(hit.chapterId, 2)
                                        is SearchResultItem.QuestionHit -> vm.navigate(AppRoute.PracticeSession(chapterId = hit.chapterId))
                                    }
                                }
                            )

                            AppRoute.Bookmarks -> BookmarksScreen(
                                formulaProgress = uiState.formulaProgress,
                                chapterBookmarks = uiState.chapterBookmarks,
                                questionAttempts = uiState.questionAttempts,
                                onBack = { vm.popBack() },
                                onOpenFormula = { chId, fmId ->
                                    val ch = PcmCurriculum.chapterById(chId)
                                    val idx = ch?.formulas?.indexOfFirst { it.id == fmId }?.coerceAtLeast(0) ?: 0
                                    vm.openFlashcards(chId, idx)
                                },
                                onOpenChapter = { chId -> vm.openChapter(chId) },
                                onOpenQuestionPractice = { chId -> vm.navigate(AppRoute.PracticeSession(chapterId = chId)) },
                            )

                            AppRoute.AiDoubt -> AiDoubtScreen(
                                doubtHistory = uiState.doubtHistory,
                                ttsState = ttsState,
                                activeTtsTag = activeTtsTag,
                                onBack = { vm.popBack() },
                                onSaveDoubt = { p, r, img -> vm.saveDoubt(p, r, img) },
                                onDeleteDoubt = { id -> vm.deleteDoubt(id) },
                                onSpeak = { text, tag -> vm.speak(text, tag) },
                            )

                            AppRoute.Settings -> SettingsScreen(
                                prefs = uiState.prefs,
                                onBack = { vm.popBack() },
                                onThemeMode = { vm.setThemeMode(it) },
                                onFontScale = { vm.setFontScale(it) },
                                onAnimations = { vm.setAnimationsEnabled(it) },
                                onSound = { vm.setSoundEnabled(it) },
                                onSpeechSpeed = { vm.setSpeechSpeed(it) },
                                onDefaultRevisionMode = { vm.setDefaultRevisionMode(it) },
                                onResetProgress = { vm.resetProgress() },
                                onClearBookmarks = { vm.clearBookmarks() },
                            )

                            is AppRoute.FormulaCompare -> FormulaCompareScreen(
                                focusGroupId = route.groupId,
                                onBack = { vm.popBack() },
                            )

                            is AppRoute.FormulaSheet -> {
                                val chapter = PcmCurriculum.chapterById(route.chapterId)
                                if (chapter != null) {
                                    FormulaSheetScreen(
                                        chapter = chapter,
                                        onBack = { vm.popBack() },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

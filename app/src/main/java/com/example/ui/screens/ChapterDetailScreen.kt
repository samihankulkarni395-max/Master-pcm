package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.FormulaProgressEntity
import com.example.data.local.QuestionAttemptEntity
import com.example.model.Chapter
import com.example.model.ConceptDefinition
import com.example.model.FormulaItem
import com.example.model.LawPrinciple
import com.example.model.RevisionStatus
import com.example.ui.components.BadgeChip
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.InfoPanel
import com.example.ui.components.ListenIconButton
import com.example.ui.components.PcmTopBar
import com.example.ui.components.SectionHeader
import com.example.ui.components.difficultyColor
import com.example.ui.components.statusColor
import com.example.ui.components.subjectAccent
import com.example.ui.simulations.InteractiveSimulationCard
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentCyan
import com.example.ui.theme.AccentRose
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MathsPrimary
import com.example.voice.TtsPlaybackState

private enum class ChapterSection(val label: String) {
    OVERVIEW("Overview"),
    CONCEPTS("Concepts"),
    LAWS("Laws"),
    FORMULAS("Formulas"),
    SIMULATION("Lab"),
    DERIVATIONS("Derivations"),
    SPECIAL_CASES("Cases"),
    EXAMPLES("Examples"),
    PRACTICE("Practice"),
    REVISION("Revision"),
}

@Composable
fun ChapterDetailScreen(
    chapter: Chapter,
    initialSection: Int,
    formulaProgress: Map<String, FormulaProgressEntity>,
    questionAttempts: Map<String, QuestionAttemptEntity>,
    isChapterBookmarked: Boolean,
    ttsState: TtsPlaybackState,
    activeTtsTag: String,
    onBack: () -> Unit,
    onToggleChapterBookmark: () -> Unit,
    onOpenFlashcards: (startIndex: Int) -> Unit,
    onOpenPractice: () -> Unit,
    onOpenFormulaSheet: () -> Unit,
    onOpenAiDoubt: () -> Unit,
    onToggleFormulaBookmark: (formulaId: String) -> Unit,
    onSpeak: (text: String, tag: String) -> Unit,
) {
    BackHandler { onBack() }

    val accent = subjectAccent(chapter.subjectId)
    val availableSections = remember(chapter.id) {
        buildList {
            add(ChapterSection.OVERVIEW)
            add(ChapterSection.CONCEPTS)
            add(ChapterSection.LAWS)
            add(ChapterSection.FORMULAS)
            if (chapter.simulation != null) add(ChapterSection.SIMULATION)
            add(ChapterSection.DERIVATIONS)
            add(ChapterSection.SPECIAL_CASES)
            add(ChapterSection.EXAMPLES)
            add(ChapterSection.PRACTICE)
            add(ChapterSection.REVISION)
        }
    }

    var selectedSection by remember(chapter.id) {
        mutableStateOf(availableSections.getOrElse(initialSection.coerceIn(0, availableSections.lastIndex)) { ChapterSection.OVERVIEW })
    }
    val listState = rememberLazyListState()

    LaunchedEffect(selectedSection) {
        listState.scrollToItem(0)
    }

    val learnedCount = chapter.formulas.count {
        formulaProgress[it.id]?.status == RevisionStatus.LEARNED.name
    }
    val solvedCorrect = chapter.questions.count {
        questionAttempts[it.id]?.isCorrect == true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        PcmTopBar(
            title = "Ch ${chapter.number}: ${chapter.title}",
            subtitle = "${chapter.subjectId.title} • ${chapter.formulas.size} formulas • ${chapter.questions.size} Qs",
            onBack = onBack,
            accent = accent,
            actions = {
                IconButton(
                    onClick = onOpenFormulaSheet,
                    modifier = Modifier.testTag("chapter_formula_sheet_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = "Open shareable formula sheet",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                BookmarkIconButton(
                    isBookmarked = isChapterBookmarked,
                    accent = accent,
                    onToggle = onToggleChapterBookmark,
                    testTag = "chapter_bookmark_button"
                )
            }
        )

        // Horizontal Learning Sequence Navigation Menu
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(availableSections) { sec ->
                val isSelected = selectedSection == sec
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedSection = sec },
                    label = {
                        Text(
                            text = sec.label,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = accent.copy(alpha = 0.18f),
                        selectedLabelColor = accent
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelected,
                        selectedBorderColor = accent.copy(alpha = 0.55f),
                        borderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier.testTag("section_chip_${sec.name.lowercase()}")
                )
            }
        }

        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (selectedSection) {
                    ChapterSection.OVERVIEW -> {
                        item {
                            ChapterHeroCard(
                                chapter = chapter,
                                accent = accent,
                                learnedCount = learnedCount,
                                solvedCorrect = solvedCorrect,
                                onOpenFlashcards = { onOpenFlashcards(0) },
                                onOpenPractice = onOpenPractice,
                                onOpenSheet = onOpenFormulaSheet,
                            )
                        }
                        item {
                            InfoPanel("What This Chapter Studies", chapter.intro.overview, accent)
                        }
                        item {
                            InfoPanel("Why It Matters for Exams", chapter.intro.whyImportant, AccentCyan)
                        }
                        item {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text("Subtopics Covered", style = MaterialTheme.typography.titleMedium)
                                    chapter.subtopics.forEachIndexed { idx, sub ->
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .size(24.dp)
                                                    .clip(CircleShape)
                                                    .background(accent.copy(alpha = 0.14f)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = "${idx + 1}",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = accent
                                                )
                                            }
                                            Spacer(Modifier.width(10.dp))
                                            Text(sub, style = MaterialTheme.typography.bodyMedium)
                                        }
                                    }
                                }
                            }
                        }
                        item {
                            BulletCard("Real-World Applications", chapter.intro.applications, MathsPrimary)
                        }
                        item {
                            BulletCard("Prerequisites & Links", chapter.intro.prerequisites + chapter.intro.connections, AccentAmber)
                        }
                        if (chapter.graphNote != null) {
                            item {
                                InfoPanel("Key Graph Insight", chapter.graphNote, accent)
                            }
                        }
                        item {
                            OutlinedButton(
                                onClick = onOpenAiDoubt,
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("chapter_ask_ai_button"),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, accent.copy(alpha = 0.5f))
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Ask Doubt Solver About This Chapter", color = accent)
                            }
                        }
                    }

                    ChapterSection.CONCEPTS -> {
                        item {
                            SectionHeader("Fundamental Concepts & Definitions (${chapter.concepts.size})")
                        }
                        items(chapter.concepts, key = { it.id }) { concept ->
                            val tag = "concept_${concept.id}"
                            val speaking = activeTtsTag == tag && ttsState == TtsPlaybackState.SPEAKING
                            ConceptCard(
                                concept = concept,
                                accent = accent,
                                isSpeaking = speaking,
                                onListen = {
                                    onSpeak("${concept.name}. ${concept.simpleDefinition}. ${concept.explanation}. Example: ${concept.example}", tag)
                                }
                            )
                        }
                    }

                    ChapterSection.LAWS -> {
                        item {
                            SectionHeader("Laws, Principles & Theorems (${chapter.laws.size})")
                        }
                        items(chapter.laws, key = { it.id }) { law ->
                            val tag = "law_${law.id}"
                            val speaking = activeTtsTag == tag && ttsState == TtsPlaybackState.SPEAKING
                            LawCard(
                                law = law,
                                accent = accent,
                                isSpeaking = speaking,
                                onListen = {
                                    onSpeak("${law.name} by ${law.scientist}. ${law.statement}. ${law.simpleExplanation}", tag)
                                }
                            )
                        }
                    }

                    ChapterSection.FORMULAS -> {
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = { onOpenFlashcards(0) },
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("launch_flashcards_button"),
                                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Filled.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Swipe Cards")
                                }
                                OutlinedButton(
                                    onClick = onOpenFormulaSheet,
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("open_sheet_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Filled.Description, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Formula Sheet")
                                }
                            }
                        }
                        itemsIndexed(chapter.formulas, key = { _, fm -> fm.id }) { idx, fm ->
                            val progress = formulaProgress[fm.id]
                            val status = runCatching {
                                RevisionStatus.valueOf(progress?.status ?: RevisionStatus.UNREVIEWED.name)
                            }.getOrDefault(RevisionStatus.UNREVIEWED)
                            val tag = "fm_${fm.id}"
                            val speaking = activeTtsTag == tag && ttsState == TtsPlaybackState.SPEAKING
                            FormulaSummaryCard(
                                index = idx + 1,
                                formula = fm,
                                accent = accent,
                                isBookmarked = progress?.isBookmarked == true,
                                status = status,
                                isSpeaking = speaking,
                                onClick = { onOpenFlashcards(idx) },
                                onToggleBookmark = { onToggleFormulaBookmark(fm.id) },
                                onListen = {
                                    onSpeak("${fm.name}. ${fm.spokenText}. Valid when: ${fm.conditions}. Exam tip: ${fm.examTip}", tag)
                                }
                            )
                        }
                    }

                    ChapterSection.SIMULATION -> {
                        val sim = chapter.simulation
                        if (sim != null) {
                            item {
                                InteractiveSimulationCard(simulation = sim)
                            }
                            if (chapter.graphNote != null) {
                                item {
                                    InfoPanel("What to Observe", chapter.graphNote, accent)
                                }
                            }
                        }
                    }

                    ChapterSection.DERIVATIONS -> {
                        item {
                            SectionHeader("Step-by-Step Derivations")
                        }
                        items(chapter.formulas, key = { "drv_${it.id}" }) { fm ->
                            DerivationCard(formula = fm, accent = accent)
                        }
                    }

                    ChapterSection.SPECIAL_CASES -> {
                        item {
                            SectionHeader("Special Cases & Limiting Conditions")
                        }
                        val allCases = chapter.formulas.flatMap { fm -> fm.specialCases.map { fm.name to it } }
                        if (allCases.isEmpty()) {
                            item {
                                InfoPanel("Key Conditions", "Review each formula's validity condition inside the Formulas tab.", accent)
                            }
                        } else {
                            items(allCases) { (formulaName, sc) ->
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(sc.name, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                            BadgeChip(formulaName.take(18), accent)
                                        }
                                        Text("When: ${sc.condition}", style = MaterialTheme.typography.bodySmall, color = AccentAmber)
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = MaterialTheme.colorScheme.surfaceVariant,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(10.dp)) {
                                                Text("General: ${sc.generalFormula}", style = MaterialTheme.typography.labelMedium, fontFamily = JetBrainsMonoFontFamily)
                                                Text("Simplified: ${sc.simplifiedFormula}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), fontFamily = JetBrainsMonoFontFamily, color = accent)
                                            }
                                        }
                                        Text(sc.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        if (sc.example.isNotBlank()) {
                                            Text("Example: ${sc.example}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    ChapterSection.EXAMPLES -> {
                        item {
                            SectionHeader("Solved Numerical Examples (${chapter.formulas.size})")
                        }
                        items(chapter.formulas, key = { "ex_${it.id}" }) { fm ->
                            SolvedExampleCard(formula = fm, accent = accent)
                        }
                    }

                    ChapterSection.PRACTICE -> {
                        item {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Filled.Quiz, contentDescription = null, tint = accent, modifier = Modifier.size(28.dp))
                                        Spacer(Modifier.width(12.dp))
                                        Column {
                                            Text("Chapter Practice Drill", style = MaterialTheme.typography.titleMedium)
                                            Text(
                                                "${chapter.questions.size} exam-grade questions • $solvedCorrect solved correctly",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Text(
                                        "Includes MHT-CET speed drills, JEE Main numericals, and JEE Advanced traps with hints, step-by-step solutions, and wrong-option analysis.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Button(
                                        onClick = onOpenPractice,
                                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("start_chapter_practice_button"),
                                        colors = ButtonDefaults.buttonColors(containerColor = accent),
                                        shape = RoundedCornerShape(14.dp)
                                    ) {
                                        Text("Start Practice Session", style = MaterialTheme.typography.labelLarge)
                                    }
                                }
                            }
                        }
                        itemsIndexed(chapter.questions, key = { _, q -> q.id }) { idx, q ->
                            val att = questionAttempts[q.id]
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth().clickable { onOpenPractice() }
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(
                                                when {
                                                    att?.isCorrect == true -> MathsPrimary.copy(alpha = 0.16f)
                                                    att != null -> AccentRose.copy(alpha = 0.16f)
                                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                                }
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "${idx + 1}",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = when {
                                                att?.isCorrect == true -> MathsPrimary
                                                att != null -> AccentRose
                                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                                            }
                                        )
                                    }
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            q.prompt,
                                            style = MaterialTheme.typography.bodyMedium,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            BadgeChip(q.difficulty.label, difficultyColor(q.difficulty))
                                            BadgeChip(q.format.label.take(14), accent)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    ChapterSection.REVISION -> {
                        item {
                            BulletCard("Shortcuts & Memory Hooks", chapter.keyShortcuts, accent)
                        }
                        item {
                            BulletCard("Common Mistakes to Avoid", chapter.commonMistakes, AccentRose)
                        }
                        item {
                            BulletCard("Frequently Tested Topics", chapter.frequentlyTested, AccentAmber)
                        }
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = { onOpenFlashcards(0) },
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("revision_flashcards_button"),
                                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text("Revise Cards")
                                }
                                OutlinedButton(
                                    onClick = onOpenFormulaSheet,
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("revision_share_sheet_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text("Share Sheet")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChapterHeroCard(
    chapter: Chapter,
    accent: Color,
    learnedCount: Int,
    solvedCorrect: Int,
    onOpenFlashcards: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenSheet: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        listOf(accent.copy(alpha = 0.16f), Color.Transparent)
                    )
                )
                .padding(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BadgeChip(chapter.subjectId.title, accent)
                    BadgeChip("Chapter ${chapter.number}", AccentCyan)
                    if (chapter.simulation != null) {
                        BadgeChip("Interactive Lab", MathsPrimary)
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatMini("Concepts", "${chapter.concepts.size}", accent)
                    StatMini("Formulas", "$learnedCount/${chapter.formulas.size}", MathsPrimary)
                    StatMini("Laws", "${chapter.laws.size}", AccentCyan)
                    StatMini("Practice", "$solvedCorrect/${chapter.questions.size}", AccentAmber)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onOpenFlashcards,
                        modifier = Modifier.weight(1f).height(48.dp).testTag("overview_flashcards_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = accent),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Style, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Flashcards")
                    }
                    OutlinedButton(
                        onClick = onOpenPractice,
                        modifier = Modifier.weight(1f).height(48.dp).testTag("overview_practice_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Practice")
                    }
                    IconButton(
                        onClick = onOpenSheet,
                        modifier = Modifier.testTag("overview_sheet_button")
                    ) {
                        Icon(Icons.Filled.Description, contentDescription = "Formula sheet", tint = accent)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMini(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun BulletCard(title: String, items: List<String>, accent: Color) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = accent)
            items.forEach { item ->
                Row(verticalAlignment = Alignment.Top) {
                    Text("•  ", color = accent, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                    Text(item, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}

@Composable
private fun ConceptCard(
    concept: ConceptDefinition,
    accent: Color,
    isSpeaking: Boolean,
    onListen: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.MenuBook, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(concept.name, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                ListenIconButton(isActive = isSpeaking, accent = accent, onClick = onListen)
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (expanded) "Collapse concept" else "Expand concept",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(concept.simpleDefinition, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            if (concept.siUnit != "—" || concept.dimension != "—") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BadgeChip("SI: ${concept.siUnit}", AccentCyan)
                    BadgeChip("Dim: ${concept.dimension}", accent)
                }
            }
            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.padding(top = 6.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Text("Formal Definition", style = MaterialTheme.typography.labelMedium, color = accent)
                    Text(concept.scientificDefinition, style = MaterialTheme.typography.bodySmall)
                    Text("Intuition & Explanation", style = MaterialTheme.typography.labelMedium, color = accent)
                    Text(concept.explanation, style = MaterialTheme.typography.bodySmall)
                    Text("Example: ${concept.example}", style = MaterialTheme.typography.bodySmall)
                    Text("Application: ${concept.application}", style = MaterialTheme.typography.bodySmall)
                    InfoPanel("Common Misconception", concept.misconception, AccentRose)
                }
            }
        }
    }
}

@Composable
private fun LawCard(
    law: LawPrinciple,
    accent: Color,
    isSpeaking: Boolean,
    onListen: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Science, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(law.name, style = MaterialTheme.typography.titleMedium)
                    Text(law.scientist, style = MaterialTheme.typography.labelSmall, color = accent)
                }
                ListenIconButton(isActive = isSpeaking, accent = accent, onClick = onListen)
            }
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    law.expression,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    fontFamily = JetBrainsMonoFontFamily,
                    color = accent,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Text(law.statement, style = MaterialTheme.typography.bodyMedium)
            Text(law.simpleExplanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (law.conditions.isNotEmpty()) {
                Text("Valid when: ${law.conditions.joinToString(" • ")}", style = MaterialTheme.typography.bodySmall, color = MathsPrimary)
            }
            if (law.limitations.isNotEmpty()) {
                Text("Limitations: ${law.limitations.joinToString(" • ")}", style = MaterialTheme.typography.bodySmall, color = AccentRose)
            }
            Text("Special case: ${law.specialCase}", style = MaterialTheme.typography.bodySmall, color = AccentAmber)
        }
    }
}

@Composable
private fun FormulaSummaryCard(
    index: Int,
    formula: FormulaItem,
    accent: Color,
    isBookmarked: Boolean,
    status: RevisionStatus,
    isSpeaking: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    onListen: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("formula_card_${formula.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "$index. ${formula.name}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    modifier = Modifier.weight(1f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                ListenIconButton(isActive = isSpeaking, accent = accent, onClick = onListen)
                BookmarkIconButton(isBookmarked = isBookmarked, accent = accent, onToggle = onToggleBookmark)
            }
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = formula.expression,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    fontFamily = JetBrainsMonoFontFamily,
                    color = accent,
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                BadgeChip(formula.difficulty.label, difficultyColor(formula.difficulty))
                if (status != RevisionStatus.UNREVIEWED) {
                    BadgeChip(status.label, statusColor(status))
                }
                if (formula.isRareOrShortcut) {
                    BadgeChip("Shortcut", AccentAmber)
                }
            }
            Text(
                "Tap to open full flashcard with derivation, units, special cases & solved example.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DerivationCard(formula: FormulaItem, accent: Color) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(formula.name, style = MaterialTheme.typography.titleMedium, color = accent)
            Text(formula.derivationTitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            formula.derivationSteps.forEachIndexed { idx, step ->
                Row(verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(accent.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("${idx + 1}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = accent)
                    }
                    Spacer(Modifier.width(10.dp))
                    Text(step, style = MaterialTheme.typography.bodyMedium, fontFamily = JetBrainsMonoFontFamily)
                }
            }
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = accent.copy(alpha = 0.12f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Result: ${formula.expression}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    fontFamily = JetBrainsMonoFontFamily,
                    color = accent,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

@Composable
private fun SolvedExampleCard(formula: FormulaItem, accent: Color) {
    var showSolution by remember { mutableStateOf(false) }
    val ex = formula.solvedExample
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = AccentAmber, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(formula.name, style = MaterialTheme.typography.labelLarge, color = accent)
            }
            Text(ex.question, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium))
            OutlinedButton(
                onClick = { showSolution = !showSolution },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (showSolution) "Hide Step-by-Step Solution" else "Reveal Solution")
            }
            AnimatedVisibility(visible = showSolution) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.padding(top = 4.dp)) {
                    Text("Given: ${ex.given}", style = MaterialTheme.typography.bodySmall)
                    Text("Required: ${ex.required}", style = MaterialTheme.typography.bodySmall)
                    Text("Formula: ${ex.formulaSelected} (${ex.reason})", style = MaterialTheme.typography.bodySmall, color = accent)
                    Text("Substitution: ${ex.substitution}", style = MaterialTheme.typography.bodySmall, fontFamily = JetBrainsMonoFontFamily)
                    ex.calculation.forEach { step ->
                        Text("→ $step", style = MaterialTheme.typography.bodySmall, fontFamily = JetBrainsMonoFontFamily)
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MathsPrimary.copy(alpha = 0.14f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MathsPrimary, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Answer: ${ex.finalAnswer} ${ex.unit}".trim(),
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = MathsPrimary
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(Icons.Filled.Warning, contentDescription = null, tint = AccentRose, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Watch out: ${ex.commonMistake}", style = MaterialTheme.typography.bodySmall, color = AccentRose)
                    }
                    if (!ex.alternativeMethod.isNullOrBlank()) {
                        InfoPanel("Alternative Method", ex.alternativeMethod, AccentCyan)
                    }
                }
            }
        }
    }
}

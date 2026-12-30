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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.NavigateBefore
import androidx.compose.material.icons.automirrored.filled.NavigateNext
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.content.PcmCurriculum
import com.example.data.local.FormulaProgressEntity
import com.example.model.FormulaItem
import com.example.model.RevisionStatus
import com.example.model.SubjectId
import com.example.ui.components.BadgeChip
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.InfoPanel
import com.example.ui.components.ListenIconButton
import com.example.ui.components.PcmTopBar
import com.example.ui.components.difficultyColor
import com.example.ui.components.statusColor
import com.example.ui.components.subjectAccent
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentCyan
import com.example.ui.theme.AccentRose
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MathsPrimary
import com.example.voice.TtsPlaybackState
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FormulaFlashcardsScreen(
    title: String,
    subjectId: SubjectId,
    formulas: List<FormulaItem>,
    startIndex: Int,
    formulaProgress: Map<String, FormulaProgressEntity>,
    ttsState: TtsPlaybackState,
    activeTtsTag: String,
    onBack: () -> Unit,
    onPageChanged: (FormulaItem, Int) -> Unit,
    onToggleBookmark: (formulaId: String, chapterId: String) -> Unit,
    onSetStatus: (formulaId: String, chapterId: String, status: RevisionStatus) -> Unit,
    onOpenCompare: (groupId: String?) -> Unit,
    onJumpToFormula: (chapterId: String, formulaId: String) -> Unit,
    onSpeak: (text: String, tag: String) -> Unit,
) {
    BackHandler { onBack() }

    if (formulas.isEmpty()) {
        Column(modifier = Modifier.fillMaxSize()) {
            PcmTopBar(title = title, onBack = onBack)
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No formulas available in this deck.", style = MaterialTheme.typography.bodyMedium)
            }
        }
        return
    }

    val safeStart = startIndex.coerceIn(0, formulas.lastIndex)
    val pagerState = rememberPagerState(initialPage = safeStart, pageCount = { formulas.size })
    val scope = rememberCoroutineScope()
    val accent = subjectAccent(subjectId)

    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }
            .distinctUntilChanged()
            .collect { page ->
                formulas.getOrNull(page)?.let { fm -> onPageChanged(fm, page) }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val currentFormula = formulas[pagerState.currentPage]
        val currentProgress = formulaProgress[currentFormula.id]
        val currentTag = "card_${currentFormula.id}"
        val isSpeaking = activeTtsTag == currentTag && ttsState == TtsPlaybackState.SPEAKING

        PcmTopBar(
            title = title,
            subtitle = "Formula ${pagerState.currentPage + 1} of ${formulas.size} • Swipe left/right",
            onBack = onBack,
            accent = accent,
            actions = {
                ListenIconButton(
                    isActive = isSpeaking,
                    accent = accent,
                    onClick = {
                        onSpeak(
                            "${currentFormula.name}. ${currentFormula.spokenText}. Valid when: ${currentFormula.conditions}. Exam tip: ${currentFormula.examTip}",
                            currentTag
                        )
                    },
                    testTag = "flashcard_tts_button"
                )
                BookmarkIconButton(
                    isBookmarked = currentProgress?.isBookmarked == true,
                    accent = accent,
                    onToggle = { onToggleBookmark(currentFormula.id, currentFormula.chapterId) },
                    testTag = "flashcard_bookmark_button"
                )
            }
        )

        LinearProgressIndicator(
            progress = { (pagerState.currentPage + 1).toFloat() / formulas.size.toFloat() },
            color = accent,
            trackColor = accent.copy(alpha = 0.16f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        )

        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            pageSpacing = 12.dp,
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) { page ->
            val fm = formulas[page]
            val prog = formulaProgress[fm.id]
            val fmChapter = PcmCurriculum.chapterById(fm.chapterId)
            val fmAccent = subjectAccent(fmChapter?.subjectId ?: subjectId)
            val status = runCatching {
                RevisionStatus.valueOf(prog?.status ?: RevisionStatus.UNREVIEWED.name)
            }.getOrDefault(RevisionStatus.UNREVIEWED)

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                FormulaDeckCard(
                    formula = fm,
                    accent = fmAccent,
                    status = status,
                    onSetStatus = { newStatus -> onSetStatus(fm.id, fm.chapterId, newStatus) },
                    onOpenCompare = { onOpenCompare(fm.comparisonGroup) },
                    onJumpToFormula = onJumpToFormula,
                    modifier = Modifier.widthIn(max = 700.dp)
                )
            }
        }

        // Bottom Prev / Counter / Next Navigation Controls
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = {
                        if (pagerState.currentPage > 0) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                        }
                    },
                    enabled = pagerState.currentPage > 0,
                    modifier = Modifier.weight(1f).height(48.dp).testTag("flashcard_prev_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.NavigateBefore, contentDescription = null)
                    Text("Previous")
                }

                Text(
                    text = "${pagerState.currentPage + 1}/${formulas.size}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = accent
                )

                Button(
                    onClick = {
                        if (pagerState.currentPage < formulas.lastIndex) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                        } else {
                            onBack()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    modifier = Modifier.weight(1f).height(48.dp).testTag("flashcard_next_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(if (pagerState.currentPage < formulas.lastIndex) "Next" else "Finish")
                    if (pagerState.currentPage < formulas.lastIndex) {
                        Icon(Icons.AutoMirrored.Filled.NavigateNext, contentDescription = null)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FormulaDeckCard(
    formula: FormulaItem,
    accent: Color,
    status: RevisionStatus,
    onSetStatus: (RevisionStatus) -> Unit,
    onOpenCompare: () -> Unit,
    onJumpToFormula: (chapterId: String, formulaId: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showDerivation by remember(formula.id) { mutableStateOf(false) }
    var showExample by remember(formula.id) { mutableStateOf(false) }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
        tonalElevation = 2.dp,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // A. Badges & Name
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                BadgeChip(formula.subtopic, accent)
                BadgeChip(formula.difficulty.label, difficultyColor(formula.difficulty))
                if (formula.isRareOrShortcut) BadgeChip("Shortcut / Rare", AccentAmber)
            }

            Text(formula.name, style = MaterialTheme.typography.headlineSmall)

            // B. Hero Equation Display
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = accent.copy(alpha = 0.11f),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = formula.expression,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    fontFamily = JetBrainsMonoFontFamily,
                    color = accent,
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 18.dp)
                )
            }

            // Revision Status Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    RevisionStatus.LEARNED to "Learned",
                    RevisionStatus.NEEDS_REVISION to "Revise",
                    RevisionStatus.DIFFICULT to "Hard"
                ).forEach { (st, lbl) ->
                    val selected = status == st
                    val col = statusColor(st)
                    FilterChip(
                        selected = selected,
                        onClick = { onSetStatus(st) },
                        label = { Text(lbl, style = MaterialTheme.typography.labelMedium, maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = col.copy(alpha = 0.2f),
                            selectedLabelColor = col
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            selectedBorderColor = col.copy(alpha = 0.6f),
                            borderColor = MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier.weight(1f).testTag("status_${st.name.lowercase()}")
                    )
                }
            }

            // C. Symbol Meanings
            if (formula.symbols.isNotEmpty()) {
                SectionCard(title = "Symbol Meanings", accent = accent) {
                    formula.symbols.forEach { (sym, meaning) ->
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                            Text(
                                text = "$sym  =",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                fontFamily = JetBrainsMonoFontFamily,
                                color = accent,
                                modifier = Modifier.width(68.dp)
                            )
                            Text(meaning, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            // D. SI Unit & Dimensions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("SI UNIT", style = MaterialTheme.typography.labelSmall, color = AccentCyan)
                        Text(formula.siUnit, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), fontFamily = JetBrainsMonoFontFamily)
                    }
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("DIMENSION", style = MaterialTheme.typography.labelSmall, color = accent)
                        Text(formula.dimension, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), fontFamily = JetBrainsMonoFontFamily)
                    }
                }
            }

            // E–G. Validity, Application & Recognition
            InfoPanel("Valid Conditions", formula.conditions, MathsPrimary)
            InfoPanel("Where It Is Applied", formula.application, AccentCyan)
            InfoPanel("How to Recognize in Exams", formula.howToRecognize, AccentAmber)

            // H. Expandable Derivation
            ExpandableSection(
                title = formula.derivationTitle,
                expanded = showDerivation,
                accent = accent,
                onToggle = { showDerivation = !showDerivation },
                testTag = "toggle_derivation"
            ) {
                formula.derivationSteps.forEachIndexed { idx, step ->
                    Text(
                        "${idx + 1}. $step",
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }

            // I. Special Cases
            if (formula.specialCases.isNotEmpty()) {
                SectionCard(title = "Special Cases", accent = AccentAmber) {
                    formula.specialCases.forEach { sc ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Text("${sc.name} (${sc.condition})", style = MaterialTheme.typography.labelLarge, color = AccentAmber)
                            Text(sc.simplifiedFormula, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), fontFamily = JetBrainsMonoFontFamily, color = accent)
                            Text(sc.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // J. Expandable Solved Example
            ExpandableSection(
                title = "Solved Example (Tap to Reveal Solution)",
                expanded = showExample,
                accent = MathsPrimary,
                onToggle = { showExample = !showExample },
                testTag = "toggle_example"
            ) {
                val ex = formula.solvedExample
                Text(ex.question, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium))
                Spacer(Modifier.height(4.dp))
                Text("Given: ${ex.given}", style = MaterialTheme.typography.bodySmall)
                Text("Formula: ${ex.formulaSelected}", style = MaterialTheme.typography.bodySmall, color = accent)
                Text("Substitution: ${ex.substitution}", style = MaterialTheme.typography.bodySmall, fontFamily = JetBrainsMonoFontFamily)
                ex.calculation.forEach { Text("→ $it", style = MaterialTheme.typography.bodySmall, fontFamily = JetBrainsMonoFontFamily) }
                Text("Answer: ${ex.finalAnswer} ${ex.unit}".trim(), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = MathsPrimary)
            }

            // K & L. Common Mistake & Exam Tip
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.Warning, contentDescription = null, tint = AccentRose, modifier = Modifier.size(18.dp).padding(top = 2.dp))
                Column {
                    Text("Common Mistake", style = MaterialTheme.typography.labelMedium, color = AccentRose)
                    Text(formula.commonMistake, style = MaterialTheme.typography.bodySmall)
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = AccentAmber, modifier = Modifier.size(18.dp).padding(top = 2.dp))
                Column {
                    Text("Exam Tip", style = MaterialTheme.typography.labelMedium, color = AccentAmber)
                    Text(formula.examTip, style = MaterialTheme.typography.bodySmall)
                }
            }

            // M. Compare Matrix Button
            if (formula.comparisonGroup != null) {
                OutlinedButton(
                    onClick = onOpenCompare,
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("compare_formula_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Filled.CompareArrows, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Compare Similar Formulas")
                }
            }

            // N. Related Formulas
            val related = remember(formula.relatedFormulaIds) {
                formula.relatedFormulaIds.mapNotNull { PcmCurriculum.formulaById(it) }
            }
            if (related.isNotEmpty()) {
                Text("Related Formulas", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    related.forEach { (ch, relFm) ->
                        Surface(
                            onClick = { onJumpToFormula(ch.id, relFm.id) },
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                relFm.name,
                                style = MaterialTheme.typography.labelMedium,
                                color = accent,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionCard(title: String, accent: Color, content: @Composable () -> Unit) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title.uppercase(), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = accent)
            content()
        }
    }
}

@Composable
private fun ExpandableSection(
    title: String,
    expanded: Boolean,
    accent: Color,
    onToggle: () -> Unit,
    testTag: String,
    content: @Composable () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth().clickable(onClick = onToggle).testTag(testTag)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = accent, modifier = Modifier.weight(1f))
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = accent
                )
            }
            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(Modifier.height(4.dp))
                    content()
                }
            }
        }
    }
}

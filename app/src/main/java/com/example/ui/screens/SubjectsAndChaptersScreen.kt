package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.content.PcmCurriculum
import com.example.model.Chapter
import com.example.model.RevisionStatus
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.components.BadgeChip
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.PcmTopBar
import com.example.ui.components.subjectAccent

private enum class ChapterFilter(val label: String) {
    ALL("All"),
    NOT_STARTED("Not Started"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed"),
    BOOKMARKED("Bookmarked"),
}

@Composable
fun SubjectsHubScreen(
    uiState: MainUiState,
    onOpenSubject: (SubjectId) -> Unit,
) {
    var activeSubject by remember { mutableStateOf(SubjectId.PHYSICS) }
    ChapterListContent(
        subjectId = activeSubject,
        uiState = uiState,
        onSelectSubjectTab = { activeSubject = it },
        onBack = null,
        onOpenChapter = { onOpenSubject(activeSubject) },
        onOpenSpecificChapter = null,
    )
}

@Composable
fun SubjectsTabScreen(
    uiState: MainUiState,
    onOpenChapter: (String) -> Unit,
    onToggleChapterBookmark: (String) -> Unit,
) {
    var activeSubject by remember { mutableStateOf(SubjectId.PHYSICS) }
    ChapterListScreen(
        subjectId = activeSubject,
        uiState = uiState,
        onBack = null,
        onOpenChapter = onOpenChapter,
        onToggleBookmark = onToggleChapterBookmark,
        onSwitchSubject = { activeSubject = it }
    )
}

@Composable
fun ChapterListScreen(
    subjectId: SubjectId,
    uiState: MainUiState,
    onBack: (() -> Unit)?,
    onOpenChapter: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSwitchSubject: ((SubjectId) -> Unit)? = null,
) {
    val accent = subjectAccent(subjectId)
    val allChapters = remember(subjectId) { PcmCurriculum.chaptersFor(subjectId) }
    var search by remember(subjectId) { mutableStateOf("") }
    var filter by remember(subjectId) { mutableStateOf(ChapterFilter.ALL) }

    val filtered = remember(allChapters, search, filter, uiState.formulaProgress, uiState.chapterBookmarks) {
        allChapters.filter { ch ->
            val matchText = search.isBlank() ||
                ch.title.contains(search, ignoreCase = true) ||
                ch.subtopics.any { it.contains(search, ignoreCase = true) }
            val totalFm = ch.formulas.size.coerceAtLeast(1)
            val learnedFm = ch.formulas.count { uiState.formulaProgress[it.id]?.status == RevisionStatus.LEARNED.name }
            val touchedFm = ch.formulas.count { uiState.formulaProgress[it.id]?.status != null && uiState.formulaProgress[it.id]?.status != RevisionStatus.UNREVIEWED.name }
            val isBm = ch.id in uiState.chapterBookmarks

            val matchFilter = when (filter) {
                ChapterFilter.ALL -> true
                ChapterFilter.NOT_STARTED -> touchedFm == 0
                ChapterFilter.IN_PROGRESS -> touchedFm in 1 until totalFm
                ChapterFilter.COMPLETED -> learnedFm >= totalFm
                ChapterFilter.BOOKMARKED -> isBm
            }
            matchText && matchFilter
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(modifier = Modifier.fillMaxSize().widthIn(max = 760.dp)) {
            PcmTopBar(
                title = "${subjectId.title} Chapters",
                subtitle = "${allChapters.size} complete Class 11 modules",
                onBack = onBack,
                accent = accent
            )

            if (onSwitchSubject != null) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SubjectId.entries) { subj ->
                        FilterChip(
                            selected = subj == subjectId,
                            onClick = { onSwitchSubject(subj) },
                            label = { Text("${subj.title} (${subj.chapterCount})") },
                            modifier = Modifier.testTag("subject_chip_${subj.name.lowercase()}")
                        )
                    }
                }
            }

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Search chapter or subtopic…") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .testTag("chapter_search_input")
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(ChapterFilter.entries) { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { filter = f },
                        label = { Text(f.label, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (filtered.isEmpty()) {
                    item {
                        EmptyStateCard(
                            icon = { Icon(Icons.Filled.Search, contentDescription = null, tint = accent) },
                            title = "No matching chapters",
                            message = "Try clearing your search text or selecting the All filter."
                        )
                    }
                } else {
                    items(filtered, key = { it.id }) { ch ->
                        ChapterCard(
                            chapter = ch,
                            uiState = uiState,
                            onClick = { onOpenChapter(ch.id) },
                            onToggleBookmark = { onToggleBookmark(ch.id) }
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun ChapterListContent(
    subjectId: SubjectId,
    uiState: MainUiState,
    onSelectSubjectTab: (SubjectId) -> Unit,
    onBack: (() -> Unit)?,
    onOpenChapter: () -> Unit,
    onOpenSpecificChapter: ((String) -> Unit)?,
) = Unit

@Composable
private fun ChapterCard(
    chapter: Chapter,
    uiState: MainUiState,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
) {
    val accent = subjectAccent(chapter.subjectId)
    val totalFm = chapter.formulas.size.coerceAtLeast(1)
    val learnedFm = chapter.formulas.count { uiState.formulaProgress[it.id]?.status == RevisionStatus.LEARNED.name }
    val progress = learnedFm.toFloat() / totalFm.toFloat()
    val isBookmarked = chapter.id in uiState.chapterBookmarks
    val icon = when (chapter.subjectId) {
        SubjectId.PHYSICS -> Icons.Filled.Speed
        SubjectId.CHEMISTRY -> Icons.Filled.Science
        SubjectId.MATHEMATICS -> Icons.Filled.Functions
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chapter_card_${chapter.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = chapter.number.toString().padStart(2, '0'),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = accent
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 12.dp)
                ) {
                    Text(
                        text = chapter.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            "${chapter.concepts.size} concepts • ${chapter.formulas.size} formulas • ${chapter.questions.size} Qs",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                BookmarkIconButton(
                    isBookmarked = isBookmarked,
                    accent = accent,
                    onToggle = onToggleBookmark,
                    testTag = "bookmark_chapter_${chapter.id}"
                )
            }
            if (chapter.simulation != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(14.dp))
                    BadgeChip("Interactive Simulation", accent)
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.weight(1f).height(5.dp).clip(RoundedCornerShape(4.dp)),
                    color = accent,
                    trackColor = accent.copy(alpha = 0.15f),
                    strokeCap = StrokeCap.Round
                )
                Text(
                    "${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = accent
                )
            }
        }
    }
}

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.content.PcmCurriculum
import com.example.data.local.FormulaProgressEntity
import com.example.data.local.QuestionAttemptEntity
import com.example.data.local.RecentChapterEntity
import com.example.model.RevisionStatus
import com.example.model.SubjectId
import com.example.ui.components.BadgeChip
import com.example.ui.components.SectionHeader
import com.example.ui.components.subjectAccent
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentCyan
import com.example.ui.theme.AccentRose
import com.example.ui.theme.MathsPrimary

@Composable
fun RevisionTabScreen(
    formulaProgress: Map<String, FormulaProgressEntity>,
    onStartDeck: (title: String, subject: SubjectId, formulaIds: List<String>) -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenCompare: (String?) -> Unit,
    onOpenChapter: (String) -> Unit,
) {
    val weakIds = formulaProgress.values
        .filter { it.status == RevisionStatus.NEEDS_REVISION.name || it.status == RevisionStatus.DIFFICULT.name }
        .map { it.formulaId }
    val bookmarkedIds = formulaProgress.values.filter { it.isBookmarked }.map { it.formulaId }
    val shortcutIds = PcmCurriculum.allFormulas.filter { it.isRareOrShortcut }.map { it.id }
    val sprintIds = PcmCurriculum.allFormulas.take(30).map { it.id }

    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Revision Hub", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Rapid recall decks, weak formulas, shortcuts & side-by-side comparison matrices",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                RevisionActionCard(
                    title = "Formula Sprint (30 Core Equations)",
                    subtitle = "Swipe rapidly through high-yield JEE & MHT-CET equations",
                    accent = AccentCyan,
                    icon = { Icon(Icons.Filled.Bolt, contentDescription = null, tint = AccentCyan) },
                    onClick = { onStartDeck("Formula Sprint", SubjectId.PHYSICS, sprintIds) },
                    testTag = "revision_sprint_card"
                )
            }

            item {
                RevisionActionCard(
                    title = "Weak & Difficult Formulas (${weakIds.size})",
                    subtitle = if (weakIds.isEmpty()) "Mark any formula as 'Revise' or 'Hard' to queue it here" else "Focused deck of formulas needing extra practice",
                    accent = AccentRose,
                    icon = { Icon(Icons.Filled.Warning, contentDescription = null, tint = AccentRose) },
                    onClick = {
                        if (weakIds.isNotEmpty()) {
                            onStartDeck("Weak Topics Deck", SubjectId.PHYSICS, weakIds)
                        } else {
                            onStartDeck("High-Yield Shortcuts", SubjectId.MATHEMATICS, shortcutIds.ifEmpty { sprintIds })
                        }
                    },
                    testTag = "revision_weak_card"
                )
            }

            item {
                RevisionActionCard(
                    title = "Bookmarked Formulas (${bookmarkedIds.size})",
                    subtitle = "Open your saved equations, chapters & questions",
                    accent = AccentAmber,
                    icon = { Icon(Icons.Filled.Bookmark, contentDescription = null, tint = AccentAmber) },
                    onClick = onOpenBookmarks,
                    testTag = "revision_bookmarks_card"
                )
            }

            item {
                RevisionActionCard(
                    title = "Shortcuts & Rare Formulas (${shortcutIds.size})",
                    subtitle = "Time-saving identities and tricky exam formulas",
                    accent = MathsPrimary,
                    icon = { Icon(Icons.Filled.Bolt, contentDescription = null, tint = MathsPrimary) },
                    onClick = { onStartDeck("Shortcuts & Rare Formulas", SubjectId.MATHEMATICS, shortcutIds.ifEmpty { sprintIds }) },
                    testTag = "revision_shortcuts_card"
                )
            }

            item {
                SectionHeader("Formula Comparison Matrices", "See All") { onOpenCompare(null) }
            }

            items(PcmCurriculum.comparisonGroups, key = { it.id }) { grp ->
                val accent = subjectAccent(grp.subjectId)
                Surface(
                    onClick = { onOpenCompare(grp.id) },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth().testTag("compare_group_${grp.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(CircleShape).background(accent.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.CompareArrows, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(grp.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                            Text("${grp.entries.size} compared • ${grp.subjectId.title}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        BadgeChip("Matrix", accent)
                    }
                }
            }
        }
    }
}

@Composable
private fun RevisionActionCard(
    title: String,
    subtitle: String,
    accent: Color,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    testTag: String,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.32f)),
        modifier = Modifier.fillMaxWidth().testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(46.dp).clip(CircleShape).background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                icon()
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ProgressTabScreen(
    formulaProgress: Map<String, FormulaProgressEntity>,
    questionAttempts: Map<String, QuestionAttemptEntity>,
    recentChapters: List<RecentChapterEntity>,
    onOpenChapter: (String) -> Unit,
) {
    val totalFormulas = PcmCurriculum.allFormulas.size.coerceAtLeast(1)
    val learnedFormulas = formulaProgress.values.count { it.status == RevisionStatus.LEARNED.name }
    val reviseCount = formulaProgress.values.count { it.status == RevisionStatus.NEEDS_REVISION.name }
    val difficultCount = formulaProgress.values.count { it.status == RevisionStatus.DIFFICULT.name }
    val overallPct = (learnedFormulas * 100f / totalFormulas).toInt()

    val attemptedQ = questionAttempts.size
    val correctQ = questionAttempts.values.count { it.isCorrect }
    val accuracy = if (attemptedQ > 0) (correctQ * 100f / attemptedQ).toInt() else 0

    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Progress Dashboard", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Stored locally on your device • Tracks mastery across all 61 chapters",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MathsPrimary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.TrendingUp, contentDescription = null, tint = MathsPrimary)
                            Spacer(Modifier.width(8.dp))
                            Text("Overall Mastery", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                            Text("$overallPct%", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = MathsPrimary)
                        }
                        LinearProgressIndicator(
                            progress = { (learnedFormulas.toFloat() / totalFormulas).coerceIn(0f, 1f) },
                            color = MathsPrimary,
                            trackColor = MathsPrimary.copy(alpha = 0.16f),
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            MiniMetric("Learned", "$learnedFormulas/$totalFormulas", MathsPrimary)
                            MiniMetric("Revise", "$reviseCount", AccentAmber)
                            MiniMetric("Hard", "$difficultCount", AccentRose)
                            MiniMetric("Accuracy", "$accuracy%", AccentCyan)
                        }
                    }
                }
            }

            item { SectionHeader("Subject Breakdown") }
            items(SubjectId.entries) { subj ->
                val accent = subjectAccent(subj)
                val chapters = PcmCurriculum.chaptersFor(subj)
                val fmTotal = chapters.sumOf { it.formulas.size }.coerceAtLeast(1)
                val fmDone = chapters.flatMap { it.formulas }.count { formulaProgress[it.id]?.status == RevisionStatus.LEARNED.name }
                val ratio = (fmDone.toFloat() / fmTotal).coerceIn(0f, 1f)
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${subj.title} (${chapters.size} ch)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                            Text("$fmDone / $fmTotal learned", style = MaterialTheme.typography.labelMedium, color = accent)
                        }
                        LinearProgressIndicator(
                            progress = { ratio },
                            color = accent,
                            trackColor = accent.copy(alpha = 0.16f),
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                        )
                    }
                }
            }

            if (recentChapters.isNotEmpty()) {
                item { SectionHeader("Recently Studied Chapters") }
                items(recentChapters.take(8), key = { "rec_${it.chapterId}" }) { rec ->
                    val ch = PcmCurriculum.chapterById(rec.chapterId) ?: return@items
                    val accent = subjectAccent(ch.subjectId)
                    val done = ch.formulas.count { formulaProgress[it.id]?.status == RevisionStatus.LEARNED.name }
                    Surface(
                        onClick = { onOpenChapter(ch.id) },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${ch.subjectId.shortTitle} Ch ${ch.number}: ${ch.title}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium))
                                Text("$done/${ch.formulas.size} formulas learned", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            BadgeChip("Resume", accent)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MiniMetric(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

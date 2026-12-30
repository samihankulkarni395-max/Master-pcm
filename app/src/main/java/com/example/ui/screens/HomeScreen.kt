package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.content.PcmCurriculum
import com.example.model.RevisionStatus
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.components.BadgeChip
import com.example.ui.components.SectionHeader
import com.example.ui.components.subjectAccent
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.ChemistryPrimary
import com.example.ui.theme.MathsPrimary
import com.example.ui.theme.PhysicsPrimary

@Composable
fun HomeScreen(
    uiState: MainUiState,
    onSubjectClick: (SubjectId) -> Unit,
    onContinueLearning: (String, Int) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenFlashcard: (String, Int) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAiDoubt: () -> Unit,
    onQuickRevision: () -> Unit,
    onQuickPractice: () -> Unit,
    onOpenCompare: () -> Unit,
) {
    val totalFormulas = PcmCurriculum.allFormulas.size.coerceAtLeast(1)
    val learnedCount = uiState.formulaProgress.values.count { it.status == RevisionStatus.LEARNED.name }
    val overallProgress = (learnedCount.toFloat() / totalFormulas.toFloat()).coerceIn(0f, 1f)
    val bookmarkedFormulas = uiState.formulaProgress.values
        .filter { it.isBookmarked }
        .mapNotNull { PcmCurriculum.formulaById(it.formulaId) }
        .take(6)

    val lastChapter = uiState.prefs.lastChapterId.takeIf { it.isNotBlank() }?.let { PcmCurriculum.chapterById(it) }
    val recentChapters = uiState.recentChapters.mapNotNull { PcmCurriculum.chapterById(it.chapterId) }.take(6)

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "PCM MASTER",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Class 11 • JEE Main, Advanced & MHT-CET",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onOpenSearch, modifier = Modifier.testTag("home_search_button")) {
                        Icon(Icons.Filled.Search, contentDescription = "Global search")
                    }
                    IconButton(onClick = onOpenBookmarks, modifier = Modifier.testTag("home_bookmarks_button")) {
                        Icon(Icons.Filled.Bookmark, contentDescription = "Bookmarks", tint = AccentAmber)
                    }
                    IconButton(onClick = onOpenSettings, modifier = Modifier.testTag("home_settings_button")) {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    }
                }
            }

            // Overall Progress + Search Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        onClick = onOpenSearch,
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.weight(1f).testTag("home_search_bar")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 13.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                            Text(
                                "Search 61 chapters, formulas, laws…",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    OverallRingCard(progress = overallProgress, learned = learnedCount, total = totalFormulas)
                }
            }

            // Continue Learning Card (if previously opened)
            if (lastChapter != null) {
                item {
                    val accent = subjectAccent(lastChapter.subjectId)
                    Surface(
                        onClick = { onContinueLearning(lastChapter.id, uiState.prefs.lastFormulaIndex) },
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth().testTag("continue_learning_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(accent.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = accent)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text("CONTINUE LEARNING", style = MaterialTheme.typography.labelSmall, color = accent)
                                Text(
                                    "${lastChapter.subjectId.title} • ${lastChapter.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    "Resume at Formula #${uiState.prefs.lastFormulaIndex + 1}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = accent)
                        }
                    }
                }
            }

            // Main 3 Subject Hero Cards
            item {
                SectionHeader(title = "Core Subjects • 61 Chapters")
            }

            items(SubjectId.entries, key = { it.name }) { subject ->
                val chapters = PcmCurriculum.chaptersFor(subject)
                val totalFm = chapters.sumOf { it.formulas.size }.coerceAtLeast(1)
                val learnedFm = chapters.sumOf { ch ->
                    ch.formulas.count { uiState.formulaProgress[it.id]?.status == RevisionStatus.LEARNED.name }
                }
                val pct = learnedFm.toFloat() / totalFm.toFloat()
                SubjectHeroCard(
                    subject = subject,
                    chapterCount = chapters.size,
                    formulaCount = totalFm,
                    progress = pct,
                    onClick = { onSubjectClick(subject) }
                )
            }

            // Quick Actions Grid
            item {
                SectionHeader(title = "Study Shortcuts")
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickActionTile("Quick Revision", Icons.Filled.Style, PhysicsPrimary, Modifier.weight(1f), "quick_revision_btn", onQuickRevision)
                    QuickActionTile("Practice", Icons.Filled.Quiz, MathsPrimary, Modifier.weight(1f), "quick_practice_btn", onQuickPractice)
                    QuickActionTile("Compare", Icons.Filled.CompareArrows, AccentAmber, Modifier.weight(1f), "quick_compare_btn", onOpenCompare)
                    QuickActionTile("AI Tutor", Icons.Filled.AutoAwesome, ChemistryPrimary, Modifier.weight(1f), "quick_ai_btn", onOpenAiDoubt)
                }
            }

            // Recently Studied Chapters
            if (recentChapters.isNotEmpty()) {
                item {
                    SectionHeader(title = "Recently Studied")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(recentChapters, key = { it.id }) { ch ->
                            val accent = subjectAccent(ch.subjectId)
                            Surface(
                                onClick = { onOpenChapter(ch.id) },
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.width(190.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    BadgeChip(ch.subjectId.shortTitle + " • Ch " + ch.number, accent)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        ch.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        "${ch.formulas.size} formulas • ${ch.laws.size} laws",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bookmarked Formulas
            if (bookmarkedFormulas.isNotEmpty()) {
                item {
                    SectionHeader("Bookmarked Formulas", "View All", onOpenBookmarks)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(bookmarkedFormulas, key = { it.second.id }) { (ch, fm) ->
                            val idx = ch.formulas.indexOfFirst { it.id == fm.id }.coerceAtLeast(0)
                            val accent = subjectAccent(ch.subjectId)
                            Surface(
                                onClick = { onOpenFlashcard(ch.id, idx) },
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                                modifier = Modifier.width(230.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(fm.name, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        fm.expression,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = accent,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(ch.title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun OverallRingCard(progress: Float, learned: Int, total: Int) {
    val animProgress by animateFloatAsState(progress, tween(600), label = "overallProg")
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                progress = { animProgress },
                modifier = Modifier.size(38.dp),
                strokeWidth = 4.dp,
                color = MathsPrimary,
                trackColor = MathsPrimary.copy(alpha = 0.16f),
                strokeCap = StrokeCap.Round
            )
            Text(
                text = "${(animProgress * 100).toInt()}%",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun SubjectHeroCard(
    subject: SubjectId,
    chapterCount: Int,
    formulaCount: Int,
    progress: Float,
    onClick: () -> Unit,
) {
    val animProgress by animateFloatAsState(progress, tween(650), label = "subjProg_${subject.name}")
    val accent = subject.accentDark
    val previewPainter = if (LocalInspectionMode.current) painterResource(subject.heroRes) else null

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
        shadowElevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(152.dp)
            .testTag("subject_card_${subject.name.lowercase()}")
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = subject.heroRes),
                contentDescription = subject.contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            0f to Color(0xEE090E1B),
                            0.55f to Color(0xB8090E1B),
                            1f to Color(0x28090E1B)
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = subject.title,
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Text(
                            text = subject.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFD5E1F5),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(accent.copy(alpha = 0.25f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "$chapterCount Ch",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = subject.glow
                        )
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(0.72f),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "$formulaCount core cards",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFCBD5E1)
                        )
                        Text(
                            "${(animProgress * 100).toInt()}% mastered",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = subject.glow
                        )
                    }
                    LinearProgressIndicator(
                        progress = { animProgress },
                        modifier = Modifier
                            .fillMaxWidth(0.72f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = accent,
                        trackColor = Color.White.copy(alpha = 0.18f),
                        strokeCap = StrokeCap.Round
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActionTile(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier,
    testTag: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.testTag(testTag)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
            }
            Text(
                label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

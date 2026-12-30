package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.content.PcmCurriculum
import com.example.data.local.QuestionAttemptEntity
import com.example.model.PracticeQuestion
import com.example.model.QuestionFormat
import com.example.model.SubjectId
import com.example.ui.components.BadgeChip
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.InfoPanel
import com.example.ui.components.PcmTopBar
import com.example.ui.components.SectionHeader
import com.example.ui.components.difficultyColor
import com.example.ui.components.subjectAccent
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentCyan
import com.example.ui.theme.AccentRose
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MathsPrimary
import kotlinx.coroutines.delay
import kotlin.math.abs

@Composable
fun PracticeTabScreen(
    questionAttempts: Map<String, QuestionAttemptEntity>,
    onStartMixed: (SubjectId?) -> Unit,
    onRetryIncorrect: () -> Unit,
    onStartChapterPractice: (String) -> Unit,
) {
    val totalAttempted = questionAttempts.size
    val totalCorrect = questionAttempts.values.count { it.isCorrect }
    val incorrectCount = questionAttempts.values.count { !it.isCorrect }
    val accuracy = if (totalAttempted > 0) (totalCorrect * 100f / totalAttempted).toInt() else 0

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
                Text("Practice Arena", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Exam-style MCQs, numericals & assertion-reason drills across 61 chapters",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        PracticeStat("Attempted", "$totalAttempted", AccentCyan)
                        PracticeStat("Correct", "$totalCorrect", MathsPrimary)
                        PracticeStat("Accuracy", "$accuracy%", AccentAmber)
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onStartMixed(null) },
                        modifier = Modifier.weight(1f).height(52.dp).testTag("practice_mixed_all_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Full PCM Mix")
                    }
                    OutlinedButton(
                        onClick = onRetryIncorrect,
                        enabled = incorrectCount > 0,
                        modifier = Modifier.weight(1f).height(52.dp).testTag("practice_retry_incorrect_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Filled.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Retry Wrong ($incorrectCount)")
                    }
                }
            }

            item { SectionHeader("Practice by Subject") }
            items(SubjectId.entries) { subj ->
                val accent = subjectAccent(subj)
                val qCount = PcmCurriculum.chaptersFor(subj).sumOf { it.questions.size }
                val solvedCount = PcmCurriculum.chaptersFor(subj).flatMap { it.questions }
                    .count { questionAttempts[it.id]?.isCorrect == true }
                Surface(
                    onClick = { onStartMixed(subj) },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth().testTag("practice_subject_${subj.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(44.dp).clip(CircleShape).background(accent.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Quiz, contentDescription = null, tint = accent)
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${subj.title} Drill", style = MaterialTheme.typography.titleMedium)
                            Text("$solvedCount / $qCount solved correctly", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        BadgeChip("Start", accent)
                    }
                }
            }

            item { SectionHeader("Chapter-Wise Quick Sets") }
            items(PcmCurriculum.allChapters.take(12), key = { "pq_ch_${it.id}" }) { ch ->
                val accent = subjectAccent(ch.subjectId)
                val solved = ch.questions.count { questionAttempts[it.id]?.isCorrect == true }
                Surface(
                    onClick = { onStartChapterPractice(ch.id) },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${ch.subjectId.shortTitle} Ch ${ch.number}: ${ch.title}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium))
                            Text("$solved/${ch.questions.size} correct", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        BadgeChip("${ch.questions.size} Qs", accent)
                    }
                }
            }
        }
    }
}

@Composable
private fun PracticeStat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun PracticeSessionScreen(
    title: String,
    questions: List<PracticeQuestion>,
    questionAttempts: Map<String, QuestionAttemptEntity>,
    onBack: () -> Unit,
    onRecordAttempt: (questionId: String, chapterId: String, selected: String, isCorrect: Boolean) -> Unit,
    onToggleBookmark: (questionId: String, chapterId: String) -> Unit,
) {
    BackHandler { onBack() }

    if (questions.isEmpty()) {
        Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
            PcmTopBar(title = title, onBack = onBack)
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                EmptyStateCard(
                    icon = { Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MathsPrimary, modifier = Modifier.size(32.dp)) },
                    title = "All Clear!",
                    message = "No questions match this filter right now. Great work!"
                )
            }
        }
        return
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember(currentIndex) { mutableStateOf<Int?>(null) }
    var numericalInput by remember(currentIndex) { mutableStateOf("") }
    var submitted by remember(currentIndex) { mutableStateOf(false) }
    var isAnswerCorrect by remember(currentIndex) { mutableStateOf(false) }
    var showHint by remember(currentIndex) { mutableStateOf(false) }
    var showSolution by remember(currentIndex) { mutableStateOf(false) }
    var timerRunning by remember { mutableStateOf(true) }
    var elapsedSec by remember { mutableIntStateOf(0) }
    var sessionFinished by remember { mutableStateOf(false) }
    var sessionCorrect by remember { mutableIntStateOf(0) }

    LaunchedEffect(timerRunning, sessionFinished) {
        while (timerRunning && !sessionFinished) {
            delay(1000L)
            elapsedSec++
        }
    }

    val mins = elapsedSec / 60
    val secs = elapsedSec % 60
    val timerText = "%02d:%02d".format(mins, secs)

    if (sessionFinished) {
        Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
            PcmTopBar(title = "Session Complete", onBack = onBack)
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MathsPrimary.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth().widthIn(max = 500.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MathsPrimary, modifier = Modifier.size(56.dp))
                        Text("Practice Finished!", style = MaterialTheme.typography.headlineSmall)
                        Text(
                            "$sessionCorrect of ${questions.size} correct in $timerText",
                            style = MaterialTheme.typography.titleMedium,
                            color = MathsPrimary
                        )
                        val pct = (sessionCorrect * 100f / questions.size).toInt()
                        Text("Accuracy: $pct%", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(6.dp))
                        Button(
                            onClick = {
                                currentIndex = 0
                                elapsedSec = 0
                                sessionCorrect = 0
                                sessionFinished = false
                            },
                            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("practice_restart_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Practice Again")
                        }
                        OutlinedButton(
                            onClick = onBack,
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Back")
                        }
                    }
                }
            }
        }
        return
    }

    val q = questions[currentIndex]
    val chapter = PcmCurriculum.chapterById(q.chapterId)
    val accent = subjectAccent(chapter?.subjectId ?: SubjectId.PHYSICS)
    val isBookmarked = questionAttempts[q.id]?.isBookmarked == true

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        PcmTopBar(
            title = title,
            subtitle = "Question ${currentIndex + 1} of ${questions.size}",
            onBack = onBack,
            accent = accent,
            actions = {
                Surface(
                    onClick = { timerRunning = !timerRunning },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.testTag("practice_timer_chip")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Timer, contentDescription = "Toggle timer", tint = accent, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(timerText, style = MaterialTheme.typography.labelMedium, fontFamily = JetBrainsMonoFontFamily)
                    }
                }
                BookmarkIconButton(
                    isBookmarked = isBookmarked,
                    accent = accent,
                    onToggle = { onToggleBookmark(q.id, q.chapterId) },
                    testTag = "practice_bookmark_button"
                )
            }
        )

        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
            color = accent,
            trackColor = accent.copy(alpha = 0.16f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        )

        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    BadgeChip(q.difficulty.label, difficultyColor(q.difficulty))
                    BadgeChip(q.format.label, accent)
                }

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(q.sourceLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(q.prompt, style = MaterialTheme.typography.titleMedium)
                    }
                }

                // Answer Input / Options
                if (q.format == QuestionFormat.NUMERICAL) {
                    OutlinedTextField(
                        value = numericalInput,
                        onValueChange = { if (!submitted) numericalInput = it },
                        label = { Text("Enter numerical value") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("practice_numerical_input")
                    )
                } else {
                    q.options.forEachIndexed { idx, opt ->
                        val isSelected = selectedOption == idx
                        val isCorrectOpt = q.correctOptionIndices.contains(idx)
                        val borderCol = when {
                            submitted && isCorrectOpt -> MathsPrimary
                            submitted && isSelected && !isCorrectOpt -> AccentRose
                            isSelected -> accent
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }
                        val bgCol = when {
                            submitted && isCorrectOpt -> MathsPrimary.copy(alpha = 0.14f)
                            submitted && isSelected && !isCorrectOpt -> AccentRose.copy(alpha = 0.14f)
                            isSelected -> accent.copy(alpha = 0.12f)
                            else -> MaterialTheme.colorScheme.surface
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = bgCol,
                            border = BorderStroke(if (isSelected || (submitted && isCorrectOpt)) 2.dp else 1.dp, borderCol),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !submitted) { selectedOption = idx }
                                .testTag("practice_option_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier.size(28.dp).clip(CircleShape).background(borderCol.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = ('A' + idx).toString(),
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = borderCol
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                                if (submitted && isCorrectOpt) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = "Correct option", tint = MathsPrimary)
                                } else if (submitted && isSelected && !isCorrectOpt) {
                                    Icon(Icons.Filled.Close, contentDescription = "Incorrect option", tint = AccentRose)
                                }
                            }
                        }
                    }
                }

                // Hint & Submit
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { showHint = !showHint },
                        modifier = Modifier.height(48.dp).testTag("practice_hint_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp), tint = AccentAmber)
                        Spacer(Modifier.width(6.dp))
                        Text("Hint")
                    }
                    if (!submitted) {
                        val canSubmit = if (q.format == QuestionFormat.NUMERICAL) numericalInput.isNotBlank() else selectedOption != null
                        Button(
                            onClick = {
                                val correct = if (q.format == QuestionFormat.NUMERICAL) {
                                    val userVal = numericalInput.trim().toDoubleOrNull()
                                    val target = q.numericalAnswer?.trim()?.toDoubleOrNull()
                                    userVal != null && target != null && abs(userVal - target) <= q.numericalTolerance
                                } else {
                                    selectedOption != null && q.correctOptionIndices.contains(selectedOption!!)
                                }
                                isAnswerCorrect = correct
                                submitted = true
                                showSolution = true
                                if (correct) sessionCorrect++
                                val ansStr = if (q.format == QuestionFormat.NUMERICAL) numericalInput.trim() else selectedOption.toString()
                                onRecordAttempt(q.id, q.chapterId, ansStr, correct)
                            },
                            enabled = canSubmit,
                            colors = ButtonDefaults.buttonColors(containerColor = accent),
                            modifier = Modifier.weight(1f).height(48.dp).testTag("practice_submit_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Submit Answer")
                        }
                    }
                }

                AnimatedVisibility(visible = showHint) {
                    InfoPanel("Hint", q.hint, AccentAmber)
                }

                AnimatedVisibility(visible = submitted) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isAnswerCorrect) MathsPrimary.copy(alpha = 0.14f) else AccentRose.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, if (isAnswerCorrect) MathsPrimary else AccentRose),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    if (isAnswerCorrect) "Correct Answer!" else "Not Quite — Review the Steps",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = if (isAnswerCorrect) MathsPrimary else AccentRose
                                )
                                if (q.format == QuestionFormat.NUMERICAL && q.numericalAnswer != null) {
                                    Text("Exact Value: ${q.numericalAnswer}", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }

                        if (showSolution) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("Step-by-Step Solution", style = MaterialTheme.typography.titleSmall, color = accent)
                                    Text("Formula: ${q.formulaUsed}", style = MaterialTheme.typography.labelMedium, fontFamily = JetBrainsMonoFontFamily, color = accent)
                                    q.solutionSteps.forEachIndexed { idx, s ->
                                        Text("${idx + 1}. $s", style = MaterialTheme.typography.bodySmall)
                                    }
                                    if (q.wrongOptionNotes.isNotBlank()) {
                                        InfoPanel("Why Wrong Options Fail", q.wrongOptionNotes, AccentRose)
                                    }
                                    if (!q.alternativeMethod.isNullOrBlank()) {
                                        InfoPanel("Alternative Shortcut", q.alternativeMethod, AccentCyan)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { if (currentIndex > 0) currentIndex-- },
                    enabled = currentIndex > 0,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Previous")
                }
                Button(
                    onClick = {
                        if (currentIndex < questions.lastIndex) {
                            currentIndex++
                        } else {
                            sessionFinished = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    modifier = Modifier.weight(1f).height(48.dp).testTag("practice_next_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(if (currentIndex < questions.lastIndex) "Next Question" else "Finish")
                }
            }
        }
    }
}

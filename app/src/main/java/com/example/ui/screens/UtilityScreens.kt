package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ai.AiDoubtUiState
import com.example.ai.AiDoubtViewModel
import com.example.content.PcmCurriculum
import com.example.data.local.AiDoubtHistoryEntity
import com.example.data.local.FormulaProgressEntity
import com.example.data.local.QuestionAttemptEntity
import com.example.data.preferences.UserPreferences
import com.example.model.Chapter
import com.example.model.RevisionMode
import com.example.model.SearchResultItem
import com.example.model.SubjectId
import com.example.ui.components.BadgeChip
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.ListenIconButton
import com.example.ui.components.PcmTopBar
import com.example.ui.components.subjectAccent
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentCyan
import com.example.ui.theme.AccentRose
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ThemeMode
import com.example.voice.TtsPlaybackState

@Composable
fun GlobalSearchScreen(
    onBack: () -> Unit,
    onSelectResult: (SearchResultItem) -> Unit,
) {
    BackHandler { onBack() }
    var query by remember { mutableStateOf("") }
    var subjectFilter by remember { mutableStateOf<SubjectId?>(null) }
    val results = remember(query, subjectFilter) {
        if (query.isBlank()) emptyList() else PcmCurriculum.search(query, subjectFilter)
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        PcmTopBar(title = "Smart Global Search", subtitle = "All 61 chapters, formulas, laws & symbols", onBack = onBack)
        Column(modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth().widthIn(max = 760.dp).align(Alignment.CenterHorizontally)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Try 'projectile', 'Bohr', 'sin 2A', 'Gauss'…") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Filled.Close, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("global_search_input")
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = subjectFilter == null,
                    onClick = { subjectFilter = null },
                    label = { Text("All") }
                )
                SubjectId.entries.forEach { subj ->
                    FilterChip(
                        selected = subjectFilter == subj,
                        onClick = { subjectFilter = if (subjectFilter == subj) null else subj },
                        label = { Text(subj.shortTitle) }
                    )
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth().widthIn(max = 760.dp).align(Alignment.CenterHorizontally),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (query.isBlank()) {
                item {
                    EmptyStateCard(
                        icon = { Icon(Icons.Filled.Search, contentDescription = null, tint = AccentCyan) },
                        title = "Search Anything in PCM",
                        message = "Find chapters, formulas, SI units, scientists, laws, symbols, or practice questions instantly offline."
                    )
                }
            } else if (results.isEmpty()) {
                item {
                    EmptyStateCard(
                        icon = { Icon(Icons.Filled.Search, contentDescription = null, tint = AccentAmber) },
                        title = "No Matches Found",
                        message = "Try a shorter keyword or clear the subject filter."
                    )
                }
            } else {
                items(results, key = { it.key }) { item ->
                    val accent = subjectAccent(item.subjectId)
                    val typeLabel = when (item) {
                        is SearchResultItem.ChapterHit -> "Chapter"
                        is SearchResultItem.FormulaHit -> "Formula"
                        is SearchResultItem.ConceptHit -> "Concept"
                        is SearchResultItem.LawHit -> "Law"
                        is SearchResultItem.QuestionHit -> "Question"
                    }
                    Surface(
                        onClick = { onSelectResult(item) },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                BadgeChip(item.subjectId.shortTitle, accent)
                                BadgeChip(typeLabel, AccentCyan)
                            }
                            Text(item.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                            Text(item.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BookmarksScreen(
    formulaProgress: Map<String, FormulaProgressEntity>,
    chapterBookmarks: Set<String>,
    questionAttempts: Map<String, QuestionAttemptEntity>,
    onBack: () -> Unit,
    onOpenFormula: (chapterId: String, formulaId: String) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenQuestionPractice: (String) -> Unit,
) {
    BackHandler { onBack() }
    var tabIdx by remember { mutableIntStateOf(0) }
    val savedFormulas = remember(formulaProgress) {
        formulaProgress.values.filter { it.isBookmarked }.mapNotNull { PcmCurriculum.formulaById(it.formulaId) }
    }
    val savedChapters = remember(chapterBookmarks) {
        chapterBookmarks.mapNotNull { PcmCurriculum.chapterById(it) }
    }
    val savedQuestions = remember(questionAttempts) {
        questionAttempts.values.filter { it.isBookmarked }.mapNotNull { att ->
            val ch = PcmCurriculum.chapterById(att.chapterId) ?: return@mapNotNull null
            val q = ch.questions.find { it.id == att.questionId } ?: return@mapNotNull null
            ch to q
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        PcmTopBar(title = "Saved Bookmarks", onBack = onBack)
        TabRow(selectedTabIndex = tabIdx) {
            Tab(selected = tabIdx == 0, onClick = { tabIdx = 0 }, text = { Text("Formulas (${savedFormulas.size})") })
            Tab(selected = tabIdx == 1, onClick = { tabIdx = 1 }, text = { Text("Chapters (${savedChapters.size})") })
            Tab(selected = tabIdx == 2, onClick = { tabIdx = 2 }, text = { Text("Questions (${savedQuestions.size})") })
        }
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth().widthIn(max = 760.dp).align(Alignment.CenterHorizontally),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when (tabIdx) {
                0 -> {
                    if (savedFormulas.isEmpty()) item {
                        EmptyStateCard(
                            icon = { Icon(Icons.Filled.Bookmark, contentDescription = null, tint = AccentAmber) },
                            title = "No Bookmarked Formulas",
                            message = "Tap the bookmark icon on any formula card to save it here."
                        )
                    } else items(savedFormulas, key = { it.second.id }) { (ch, fm) ->
                        val accent = subjectAccent(ch.subjectId)
                        Surface(
                            onClick = { onOpenFormula(ch.id, fm.id) },
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                BadgeChip("${ch.subjectId.shortTitle} • ${ch.title}", accent)
                                Text(fm.name, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                                Text(fm.expression, style = MaterialTheme.typography.bodyMedium, fontFamily = JetBrainsMonoFontFamily, color = accent)
                            }
                        }
                    }
                }
                1 -> {
                    if (savedChapters.isEmpty()) item {
                        EmptyStateCard(
                            icon = { Icon(Icons.Filled.Bookmark, contentDescription = null, tint = AccentAmber) },
                            title = "No Bookmarked Chapters",
                            message = "Save important chapters for quick access before exams."
                        )
                    } else items(savedChapters, key = { it.id }) { ch ->
                        val accent = subjectAccent(ch.subjectId)
                        Surface(
                            onClick = { onOpenChapter(ch.id) },
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${ch.number}. ${ch.title}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                                    Text("${ch.subjectId.title} • ${ch.formulas.size} formulas", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                BadgeChip("Open", accent)
                            }
                        }
                    }
                }
                2 -> {
                    if (savedQuestions.isEmpty()) item {
                        EmptyStateCard(
                            icon = { Icon(Icons.Filled.Bookmark, contentDescription = null, tint = AccentAmber) },
                            title = "No Bookmarked Questions",
                            message = "Bookmark tricky practice questions to revisit them later."
                        )
                    } else items(savedQuestions, key = { it.second.id }) { (ch, q) ->
                        val accent = subjectAccent(ch.subjectId)
                        Surface(
                            onClick = { onOpenQuestionPractice(ch.id) },
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                BadgeChip("${ch.subjectId.shortTitle} • ${q.difficulty.label}", accent)
                                Text(q.prompt, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    prefs: UserPreferences,
    onBack: () -> Unit,
    onThemeMode: (ThemeMode) -> Unit,
    onFontScale: (Float) -> Unit,
    onAnimations: (Boolean) -> Unit,
    onSound: (Boolean) -> Unit,
    onSpeechSpeed: (Float) -> Unit,
    onDefaultRevisionMode: (RevisionMode) -> Unit,
    onResetProgress: () -> Unit,
    onClearBookmarks: () -> Unit,
) {
    BackHandler { onBack() }
    var confirmReset by remember { mutableStateOf(false) }
    var confirmClearBm by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        PcmTopBar(title = "Settings", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 700.dp)
                .align(Alignment.CenterHorizontally)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            SettingsSection("Appearance") {
                Text("Theme Mode", style = MaterialTheme.typography.titleSmall)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThemeMode.entries.forEach { mode ->
                        FilterChip(
                            selected = prefs.themeMode == mode,
                            onClick = { onThemeMode(mode) },
                            label = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text("Text Size: ${(prefs.fontScale * 100).toInt()}%", style = MaterialTheme.typography.titleSmall)
                Slider(
                    value = prefs.fontScale,
                    onValueChange = onFontScale,
                    valueRange = 0.85f..1.3f,
                    modifier = Modifier.testTag("settings_font_scale_slider")
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Smooth Animations", style = MaterialTheme.typography.bodyMedium)
                    Switch(checked = prefs.animationsEnabled, onCheckedChange = onAnimations)
                }
            }

            SettingsSection("Voice Narration") {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Enable Voice Explanations", style = MaterialTheme.typography.bodyMedium)
                    Switch(checked = prefs.soundEnabled, onCheckedChange = onSound)
                }
                Spacer(Modifier.height(6.dp))
                Text("Speech Speed: ${"%.1f".format(prefs.speechSpeed)}×", style = MaterialTheme.typography.titleSmall)
                Slider(
                    value = prefs.speechSpeed,
                    onValueChange = onSpeechSpeed,
                    valueRange = 0.6f..1.8f,
                    modifier = Modifier.testTag("settings_speech_speed_slider")
                )
            }

            SettingsSection("Default Revision Mode") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RevisionMode.entries.forEach { mode ->
                        FilterChip(
                            selected = prefs.defaultRevisionMode == mode,
                            onClick = { onDefaultRevisionMode(mode) },
                            label = { Text(mode.label.split(" ").first()) }
                        )
                    }
                }
            }

            SettingsSection("Data & Storage") {
                Text(
                    "All chapter progress, bookmarks, and doubt history are saved locally on this device.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { confirmClearBm = true },
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("settings_clear_bookmarks_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Clear All Bookmarks")
                }
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = { confirmReset = true },
                    colors = ButtonDefaults.buttonColors(containerColor = AccentRose),
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("settings_reset_progress_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Reset Learning Progress")
                }
            }
        }
    }

    if (confirmReset) {
        AlertDialog(
            onDismissRequest = { confirmReset = false },
            title = { Text("Reset Learning Progress?") },
            text = { Text("This will clear your formula mastery statuses, question attempts, and recent chapters. This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = { confirmReset = false; onResetProgress() }) {
                    Text("Reset", color = AccentRose)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmReset = false }) { Text("Cancel") }
            }
        )
    }

    if (confirmClearBm) {
        AlertDialog(
            onDismissRequest = { confirmClearBm = false },
            title = { Text("Clear All Bookmarks?") },
            text = { Text("All saved formulas, chapters, and bookmarked questions will be removed.") },
            confirmButton = {
                TextButton(onClick = { confirmClearBm = false; onClearBookmarks() }) {
                    Text("Clear", color = AccentRose)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearBm = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun SettingsSection(title: String, content: @Composable () -> Unit) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiDoubtScreen(
    doubtHistory: List<AiDoubtHistoryEntity>,
    ttsState: TtsPlaybackState,
    activeTtsTag: String,
    onBack: () -> Unit,
    onSaveDoubt: (String, String, Boolean) -> Unit,
    onDeleteDoubt: (Long) -> Unit,
    onSpeak: (String, String) -> Unit,
    aiViewModel: AiDoubtViewModel = viewModel(),
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val aiState by aiViewModel.uiState.collectAsStateWithLifecycle()

    var promptText by remember { mutableStateOf("") }
    var selectedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var cameraPermissionMessage by remember { mutableStateOf<String?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            runCatching {
                val bmp = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    val src = ImageDecoder.createSource(context.contentResolver, uri)
                    ImageDecoder.decodeBitmap(src) { decoder, _, _ ->
                        decoder.isMutableRequired = true
                    }
                } else {
                    @Suppress("DEPRECATION")
                    MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
                }
                selectedBitmap = bmp
            }
        }
    }

    val cameraPreviewLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            selectedBitmap = bitmap
            cameraPermissionMessage = null
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            cameraPermissionMessage = null
            cameraPreviewLauncher.launch(null)
        } else {
            cameraPermissionMessage = "Camera permission denied. You can still attach a photo from your gallery."
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        PcmTopBar(
            title = "Doubt Solver",
            subtitle = "Snap a question photo or type any Class 11 PCM doubt",
            onBack = onBack,
            accent = AccentCyan
        )

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth().widthIn(max = 760.dp).align(Alignment.CenterHorizontally),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, AccentCyan.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = promptText,
                            onValueChange = { promptText = it },
                            placeholder = { Text("Ask a question, e.g. 'Derive time of flight for projectile motion'") },
                            minLines = 2,
                            maxLines = 5,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().testTag("ai_doubt_input")
                        )

                        if (selectedBitmap != null) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Image(
                                    bitmap = selectedBitmap!!.asImageBitmap(),
                                    contentDescription = "Attached question photo",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(160.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                                IconButton(
                                    onClick = { selectedBitmap = null },
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(4.dp)
                                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f), RoundedCornerShape(50))
                                ) {
                                    Icon(Icons.Filled.Close, contentDescription = "Remove attached photo")
                                }
                            }
                        }

                        if (!cameraPermissionMessage.isNullOrBlank()) {
                            Text(cameraPermissionMessage!!, style = MaterialTheme.typography.bodySmall, color = AccentAmber)
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            OutlinedButton(
                                onClick = {
                                    photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("ai_gallery_button"),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Gallery")
                            }
                            OutlinedButton(
                                onClick = {
                                    val hasCam = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                    if (hasCam) cameraPreviewLauncher.launch(null)
                                    else cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("ai_camera_button"),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Camera")
                            }
                        }

                        Button(
                            onClick = {
                                val bmp = selectedBitmap
                                val q = promptText
                                aiViewModel.askDoubt(q, bmp) { savedPrompt, savedAnswer, hadImg ->
                                    onSaveDoubt(savedPrompt, savedAnswer, hadImg)
                                }
                            },
                            enabled = aiState !is AiDoubtUiState.Loading && aiState !is AiDoubtUiState.Streaming && (promptText.isNotBlank() || selectedBitmap != null),
                            colors = ButtonDefaults.buttonColors(containerColor = AccentCyan),
                            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("ai_send_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Filled.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Solve Step-by-Step")
                        }
                    }
                }
            }

            // Live State Display
            when (val state = aiState) {
                AiDoubtUiState.Idle -> {}
                AiDoubtUiState.Loading -> item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.dp, color = AccentCyan)
                            Spacer(Modifier.width(12.dp))
                            Text("Working through the solution…", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
                is AiDoubtUiState.Streaming -> item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, AccentCyan.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = AccentCyan, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Generating solution…", style = MaterialTheme.typography.labelLarge, color = AccentCyan)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(state.text, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
                is AiDoubtUiState.Success -> item {
                    val tag = "ai_latest"
                    val speaking = activeTtsTag == tag && ttsState == TtsPlaybackState.SPEAKING
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, AccentCyan.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = AccentCyan, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Solution", style = MaterialTheme.typography.titleSmall, color = AccentCyan, modifier = Modifier.weight(1f))
                                ListenIconButton(
                                    isActive = speaking,
                                    accent = AccentCyan,
                                    onClick = { onSpeak(state.text, tag) },
                                    testTag = "ai_listen_button"
                                )
                            }
                            Text(state.text, style = MaterialTheme.typography.bodyMedium)
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            Text("Quick Follow-Ups", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(
                                    "Simpler explanation",
                                    "Show derivation",
                                    "Another example",
                                    "Alternative method"
                                ).forEach { chip ->
                                    FilterChip(
                                        selected = false,
                                        onClick = {
                                            aiViewModel.followUp(chip) { sp, sa, hi -> onSaveDoubt(sp, sa, hi) }
                                        },
                                        label = { Text(chip) }
                                    )
                                }
                            }
                        }
                    }
                }
                is AiDoubtUiState.Error -> item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = AccentRose.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, AccentRose),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(state.message, style = MaterialTheme.typography.bodyMedium, color = AccentRose, modifier = Modifier.padding(14.dp))
                    }
                }
            }

            if (doubtHistory.isNotEmpty()) {
                item {
                    Text("Saved History (${doubtHistory.size})", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 6.dp))
                }
                items(doubtHistory, key = { it.id }) { entry ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(entry.prompt, style = MaterialTheme.typography.titleSmall, maxLines = 2, modifier = Modifier.weight(1f))
                                IconButton(onClick = { onDeleteDoubt(entry.id) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Delete doubt", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Text(entry.response, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FormulaCompareScreen(
    focusGroupId: String?,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }
    val groups = remember(focusGroupId) {
        if (focusGroupId == null) PcmCurriculum.comparisonGroups
        else PcmCurriculum.comparisonGroups.filter { it.id == focusGroupId }.ifEmpty { PcmCurriculum.comparisonGroups }
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        PcmTopBar(title = "Formula Comparison", subtitle = "Spot subtle differences fast", onBack = onBack)
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth().widthIn(max = 760.dp).align(Alignment.CenterHorizontally),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(groups, key = { it.id }) { grp ->
                val accent = subjectAccent(grp.subjectId)
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        BadgeChip(grp.subjectId.title, accent)
                        Text(grp.title, style = MaterialTheme.typography.titleMedium)
                        Text(grp.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        grp.entries.forEach { entry ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(entry.name, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                                    Text(entry.expression, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), fontFamily = JetBrainsMonoFontFamily, color = accent)
                                    Text("Condition: ${entry.condition}", style = MaterialTheme.typography.bodySmall, color = AccentAmber)
                                    Text(entry.keyDifference, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
fun FormulaSheetScreen(
    chapter: Chapter,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val accent = subjectAccent(chapter.subjectId)
    val sheetText = remember(chapter.id) { PcmCurriculum.buildFormulaSheetText(chapter) }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        PcmTopBar(
            title = "Formula Sheet",
            subtitle = "Ch ${chapter.number}: ${chapter.title}",
            onBack = onBack,
            accent = accent,
            actions = {
                IconButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "PCM Master — ${chapter.title} Formula Sheet")
                            putExtra(Intent.EXTRA_TEXT, sheetText)
                        }
                        context.startActivity(Intent.createChooser(intent, "Share Formula Sheet"))
                    },
                    modifier = Modifier.testTag("formula_sheet_share_button")
                ) {
                    Icon(Icons.Filled.Share, contentDescription = "Share formula sheet", tint = accent)
                }
            }
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = sheetText,
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = JetBrainsMonoFontFamily,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "PCM Master — ${chapter.title} Formula Sheet")
                        putExtra(Intent.EXTRA_TEXT, sheetText)
                    }
                    context.startActivity(Intent.createChooser(intent, "Share Formula Sheet"))
                },
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Share or Save Sheet")
            }
        }
    }
}

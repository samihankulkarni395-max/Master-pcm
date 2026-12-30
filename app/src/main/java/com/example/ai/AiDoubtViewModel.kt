package com.example.ai

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "AiDoubtViewModel"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

private val SYSTEM_PROMPT = """
You are PCM Master Tutor, a concise, accurate, friendly Class 11 Physics, Chemistry, and Mathematics tutor preparing students for MHT-CET, JEE Main, and JEE Advanced.
Always structure your solutions cleanly using these numbered steps:
1. Subject & Chapter
2. Concept Used
3. Given Information
4. Formula Selected (and why it applies)
5. Step-by-Step Solution
6. Final Answer (with SI units if applicable)
7. Quick Verification & Common Mistake to Avoid

Use clean Unicode math symbols (², ³, √, θ, π, Δ, ω, ∫, →, ≈, ≤, ≥, ±) instead of raw LaTeX backslashes so it reads crisply on mobile.
If an uploaded image is blurry, cropped, or illegible, politely ask for a clearer photo instead of inventing or guessing the question.
Keep explanations direct, clear, and beginner-friendly.
""".trimIndent()

sealed interface AiDoubtUiState {
    data object Idle : AiDoubtUiState
    data object Loading : AiDoubtUiState
    data class Streaming(val text: String) : AiDoubtUiState
    data class Success(val text: String, val lastPrompt: String, val hadImage: Boolean) : AiDoubtUiState
    data class Error(val message: String) : AiDoubtUiState
}

class AiDoubtViewModel : ViewModel() {

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = content { text(SYSTEM_PROMPT) }
        )

    private val primaryModel by lazy {
        createModel("gemini-4-hydrogen", ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL)
    }

    private val _uiState = MutableStateFlow<AiDoubtUiState>(AiDoubtUiState.Idle)
    val uiState: StateFlow<AiDoubtUiState> = _uiState.asStateFlow()

    private var lastQuestionText: String = ""
    private var lastAnswerText: String = ""

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { it in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(block: suspend (GenerativeModel) -> T): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; failing over", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; failing over", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    fun askDoubt(
        question: String,
        imageBitmap: Bitmap? = null,
        onComplete: (String, String, Boolean) -> Unit = { _, _, _ -> },
    ) {
        val trimmed = question.trim()
        if (trimmed.isEmpty() && imageBitmap == null) {
            _uiState.value = AiDoubtUiState.Error("Please type a doubt or attach a question photo.")
            return
        }
        val promptLabel = if (trimmed.isNotEmpty()) trimmed else "Solve the question shown in this image."
        val hadImage = imageBitmap != null

        viewModelScope.launch {
            _uiState.value = AiDoubtUiState.Loading
            try {
                val inputContent: Content = content {
                    if (imageBitmap != null) {
                        image(imageBitmap)
                    }
                    text(promptLabel)
                }
                val fullText = runWithFallback { model ->
                    val buffer = StringBuilder()
                    model.generateContentStream(inputContent).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            _uiState.value = AiDoubtUiState.Streaming(buffer.toString())
                        }
                    }
                    buffer.toString()
                }
                if (fullText.isNotBlank()) {
                    lastQuestionText = promptLabel
                    lastAnswerText = fullText
                    _uiState.value = AiDoubtUiState.Success(fullText, promptLabel, hadImage)
                    onComplete(promptLabel, fullText, hadImage)
                } else {
                    _uiState.value = AiDoubtUiState.Error("The tutor returned an empty response. Please try again.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Doubt solver timed out", e)
                _uiState.value = AiDoubtUiState.Error("Request timed out. Check your internet connection and try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI doubt solver failed", e)
                _uiState.value = AiDoubtUiState.Error(
                    e.localizedMessage ?: "Unable to reach the AI tutor right now. Please check your connection."
                )
            }
        }
    }

    fun followUp(instruction: String, onComplete: (String, String, Boolean) -> Unit = { _, _, _ -> }) {
        if (lastAnswerText.isBlank()) {
            askDoubt(instruction, null, onComplete)
            return
        }
        val followPrompt = "Previous question: $lastQuestionText\nPrevious answer: $lastAnswerText\n\nFollow-up request: $instruction"
        askDoubt(followPrompt, null, onComplete)
    }

    fun reset() {
        _uiState.value = AiDoubtUiState.Idle
    }
}

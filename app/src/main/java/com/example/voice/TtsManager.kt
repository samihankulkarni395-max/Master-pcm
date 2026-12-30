package com.example.voice

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

enum class TtsPlaybackState { IDLE, SPEAKING, PAUSED }

private const val TAG = "TtsManager"

class TtsManager(context: Context) : TextToSpeech.OnInitListener {
    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null
    private var isInitializing = false
    private var isReady = false
    private var pendingSpeak: Triple<String, String, Float>? = null
    private var currentText: String = ""
    private var currentChunkIndex = 0
    private var chunks: List<String> = emptyList()
    private var currentSpeed: Float = 1.0f

    private val _state = MutableStateFlow(TtsPlaybackState.IDLE)
    val state: StateFlow<TtsPlaybackState> = _state.asStateFlow()

    private val _activeUtteranceTag = MutableStateFlow("")
    val activeUtteranceTag: StateFlow<String> = _activeUtteranceTag.asStateFlow()

    private fun ensureInitialized() {
        if (isReady || isInitializing || tts != null) return
        isInitializing = true
        try {
            tts = TextToSpeech(appContext, this)
        } catch (e: Exception) {
            isInitializing = false
            Log.w(TAG, "Unable to initialize TextToSpeech engine", e)
            pendingSpeak = null
            _state.value = TtsPlaybackState.IDLE
            _activeUtteranceTag.value = ""
        }
    }

    override fun onInit(status: Int) {
        isInitializing = false
        if (status == TextToSpeech.SUCCESS) {
            val langResult = tts?.setLanguage(Locale.UK)
            if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale.US)
            }
            isReady = true
            tts?.setSpeechRate(currentSpeed)
            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {}
                override fun onDone(utteranceId: String?) {
                    if (_state.value == TtsPlaybackState.SPEAKING) {
                        currentChunkIndex++
                        if (currentChunkIndex < chunks.size) {
                            speakCurrentChunk()
                        } else {
                            _state.value = TtsPlaybackState.IDLE
                            _activeUtteranceTag.value = ""
                        }
                    }
                }
                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _state.value = TtsPlaybackState.IDLE
                    _activeUtteranceTag.value = ""
                }
            })
            pendingSpeak?.let { (raw, tag, speed) ->
                pendingSpeak = null
                speak(raw, tag, speed)
            }
        } else {
            pendingSpeak = null
            _state.value = TtsPlaybackState.IDLE
            _activeUtteranceTag.value = ""
        }
    }

    fun setSpeed(speed: Float) {
        currentSpeed = speed.coerceIn(0.6f, 1.8f)
        tts?.setSpeechRate(currentSpeed)
    }

    fun speak(rawText: String, tag: String = "", speed: Float = currentSpeed) {
        if (rawText.isBlank()) return
        if (!isReady) {
            pendingSpeak = Triple(rawText, tag, speed)
            ensureInitialized()
            return
        }
        setSpeed(speed)
        currentText = mathToSpokenEnglish(rawText)
        chunks = splitIntoChunks(currentText)
        currentChunkIndex = 0
        _activeUtteranceTag.value = tag
        _state.value = TtsPlaybackState.SPEAKING
        tts?.stop()
        speakCurrentChunk()
    }

    fun pause() {
        if (_state.value == TtsPlaybackState.SPEAKING) {
            _state.value = TtsPlaybackState.PAUSED
            tts?.stop()
        }
    }

    fun resume() {
        if (_state.value == TtsPlaybackState.PAUSED && chunks.isNotEmpty()) {
            _state.value = TtsPlaybackState.SPEAKING
            speakCurrentChunk()
        }
    }

    fun stop() {
        pendingSpeak = null
        _state.value = TtsPlaybackState.IDLE
        _activeUtteranceTag.value = ""
        chunks = emptyList()
        currentChunkIndex = 0
        tts?.stop()
    }

    fun shutdown() {
        stop()
        tts?.shutdown()
        tts = null
        isReady = false
        isInitializing = false
    }

    private fun speakCurrentChunk() {
        val text = chunks.getOrNull(currentChunkIndex) ?: run {
            _state.value = TtsPlaybackState.IDLE
            _activeUtteranceTag.value = ""
            return
        }
        val uid = UUID.randomUUID().toString()
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, uid)
    }

    private fun splitIntoChunks(text: String): List<String> {
        val sentences = text.split(Regex("(?<=[.!?])\\s+")).filter { it.isNotBlank() }
        if (sentences.isEmpty()) return listOf(text)
        val result = mutableListOf<String>()
        val buffer = StringBuilder()
        for (s in sentences) {
            if (buffer.length + s.length > 260 && buffer.isNotEmpty()) {
                result.add(buffer.toString().trim())
                buffer.clear()
            }
            buffer.append(s).append(" ")
        }
        if (buffer.isNotBlank()) result.add(buffer.toString().trim())
        return result
    }

    companion object {
        fun mathToSpokenEnglish(input: String): String {
            return input
                .replace("²", " squared ")
                .replace("³", " cubed ")
                .replace("⁴", " to the fourth power ")
                .replace("⁻¹", " inverse ")
                .replace("√", " square root of ")
                .replace("Δ", " delta ")
                .replace("θ", " theta ")
                .replace("ω", " omega ")
                .replace("α", " alpha ")
                .replace("β", " beta ")
                .replace("γ", " gamma ")
                .replace("λ", " lambda ")
                .replace("μ", " mu ")
                .replace("π", " pi ")
                .replace("ρ", " rho ")
                .replace("σ", " sigma ")
                .replace("τ", " tau ")
                .replace("φ", " phi ")
                .replace("ε", " epsilon ")
                .replace("η", " eta ")
                .replace("ν", " nu ")
                .replace("∫", " integral of ")
                .replace("∑", " summation of ")
                .replace("∞", " infinity ")
                .replace("≈", " approximately equals ")
                .replace("≠", " is not equal to ")
                .replace("≤", " is less than or equal to ")
                .replace("≥", " is greater than or equal to ")
                .replace("∝", " is proportional to ")
                .replace("±", " plus or minus ")
                .replace("→", " goes to ")
                .replace("⇌", " is in equilibrium with ")
                .replace("°", " degrees ")
                .replace("×", " times ")
                .replace("÷", " divided by ")
                .replace("·", " dot ")
                .replace("₀", " zero")
                .replace("₁", " one")
                .replace("₂", " two")
                .replace("₃", " three")
                .replace("ₙ", " n")
                .replace("=", " equals ")
                .replace(Regex("\\s+"), " ")
                .trim()
        }
    }
}

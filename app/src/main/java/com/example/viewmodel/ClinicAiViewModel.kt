package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.DemoClinicRepository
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
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "ClinicAiViewModel"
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

enum class ChatRole { USER, ASSISTANT }

data class ChatMessage(
    val id: String,
    val role: ChatRole,
    val text: String,
    val isStreaming: Boolean = false,
)

sealed interface AiResponseState {
    data object Idle : AiResponseState
    data object Loading : AiResponseState
    data class Streaming(val text: String) : AiResponseState
    data class Error(val message: String) : AiResponseState
}

data class ClinicAiUiState(
    val messages: List<ChatMessage> = listOf(
        ChatMessage(
            id = "welcome",
            role = ChatRole.ASSISTANT,
            text = "Hello! I am the ${DemoClinicRepository.profile.clinicName} AI Assistant. Ask me about our doctors, their experience, consultation fees (₹500 / ₹700 / ₹800), clinic timings, services, or how to prepare for your visit.",
        ),
    ),
    val responseState: AiResponseState = AiResponseState.Idle,
    val lastFailedPrompt: String? = null,
)

class ClinicAiViewModel : ViewModel() {

    private val systemPrompt by lazy {
        content { text(DemoClinicRepository.buildAiSystemInstruction()) }
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = systemPrompt,
        )

    private val primaryModel by lazy {
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private val chatHistory = mutableListOf<Content>()
    private var messageCounter = 0

    private val _uiState = MutableStateFlow(ClinicAiUiState())
    val uiState: StateFlow<ClinicAiUiState> = _uiState.asStateFlow()

    private fun nextId(prefix: String): String = "${prefix}_${++messageCounter}"

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T,
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    fun sendMessage(rawText: String) {
        val prompt = rawText.trim()
        if (prompt.isEmpty()) return
        if (_uiState.value.responseState is AiResponseState.Loading ||
            _uiState.value.responseState is AiResponseState.Streaming
        ) {
            return
        }

        val userMsgId = nextId("user")
        val assistantMsgId = nextId("assistant")

        _uiState.update { state ->
            state.copy(
                messages = state.messages + ChatMessage(
                    id = userMsgId,
                    role = ChatRole.USER,
                    text = prompt,
                ),
                responseState = AiResponseState.Loading,
                lastFailedPrompt = null,
            )
        }

        viewModelScope.launch {
            try {
                val historySnapshot = chatHistory.toList()
                val replyText = runWithFallback { model ->
                    val chat = model.startChat(history = historySnapshot)
                    val buffer = StringBuilder()
                    var insertedAssistantBubble = false
                    chat.sendMessageStream(prompt).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            val partial = buffer.toString()
                            _uiState.update { state ->
                                val updatedMessages = if (!insertedAssistantBubble) {
                                    insertedAssistantBubble = true
                                    state.messages + ChatMessage(
                                        id = assistantMsgId,
                                        role = ChatRole.ASSISTANT,
                                        text = partial,
                                        isStreaming = true,
                                    )
                                } else {
                                    state.messages.map { msg ->
                                        if (msg.id == assistantMsgId) {
                                            msg.copy(text = partial, isStreaming = true)
                                        } else {
                                            msg
                                        }
                                    }
                                }
                                state.copy(
                                    messages = updatedMessages,
                                    responseState = AiResponseState.Streaming(partial),
                                )
                            }
                        }
                    }
                    buffer.toString()
                }

                if (replyText.isNotBlank()) {
                    chatHistory.add(content("user") { text(prompt) })
                    chatHistory.add(content("model") { text(replyText) })
                    _uiState.update { state ->
                        val finalized = state.messages.map { msg ->
                            if (msg.id == assistantMsgId) {
                                msg.copy(text = replyText, isStreaming = false)
                            } else {
                                msg
                            }
                        }
                        state.copy(
                            messages = finalized,
                            responseState = AiResponseState.Idle,
                        )
                    }
                } else {
                    _uiState.update { state ->
                        state.copy(
                            messages = state.messages.filterNot { it.id == assistantMsgId },
                            responseState = AiResponseState.Error("The AI assistant returned an empty reply. Please try again."),
                            lastFailedPrompt = prompt,
                        )
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI chat timed out after fallback attempt", e)
                _uiState.update { state ->
                    state.copy(
                        messages = state.messages.filterNot { it.id == assistantMsgId },
                        responseState = AiResponseState.Error("Request timed out. Please check your connection and retry."),
                        lastFailedPrompt = prompt,
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI chat failed", e)
                _uiState.update { state ->
                    state.copy(
                        messages = state.messages.filterNot { it.id == assistantMsgId },
                        responseState = AiResponseState.Error(
                            e.localizedMessage ?: "Unable to reach the AI assistant right now.",
                        ),
                        lastFailedPrompt = prompt,
                    )
                }
            }
        }
    }

    fun retryLast() {
        val prompt = _uiState.value.lastFailedPrompt ?: return
        sendMessage(prompt)
    }

    fun clearChat() {
        chatHistory.clear()
        _uiState.value = ClinicAiUiState()
    }
}

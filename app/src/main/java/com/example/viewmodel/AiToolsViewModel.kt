package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AiStudioRepository
import com.example.data.StudioContentCatalog
import com.example.model.AiResourceItem
import com.example.model.AiToolMode
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.DubbingUiState
import com.example.model.PromptStudioUiState
import com.example.model.TutorUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "AiToolsViewModel"

class AiToolsViewModel(
    private val aiRepository: AiStudioRepository = AiStudioRepository()
) : ViewModel() {

    private val _activeMode = MutableStateFlow(AiToolMode.PROMPT_STUDIO)
    val activeMode: StateFlow<AiToolMode> = _activeMode.asStateFlow()

    private val _promptInput = MutableStateFlow("")
    val promptInput: StateFlow<String> = _promptInput.asStateFlow()

    private val _promptState = MutableStateFlow<PromptStudioUiState>(PromptStudioUiState.Idle)
    val promptState: StateFlow<PromptStudioUiState> = _promptState.asStateFlow()

    private val _dubbingInput = MutableStateFlow("")
    val dubbingInput: StateFlow<String> = _dubbingInput.asStateFlow()

    private val _selectedToneIndex = MutableStateFlow(0)
    val selectedToneIndex: StateFlow<Int> = _selectedToneIndex.asStateFlow()

    private val _dubbingState = MutableStateFlow<DubbingUiState>(DubbingUiState.Idle)
    val dubbingState: StateFlow<DubbingUiState> = _dubbingState.asStateFlow()

    private val _tutorInput = MutableStateFlow("")
    val tutorInput: StateFlow<String> = _tutorInput.asStateFlow()

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _tutorState = MutableStateFlow<TutorUiState>(TutorUiState.Idle)
    val tutorState: StateFlow<TutorUiState> = _tutorState.asStateFlow()

    fun selectMode(mode: AiToolMode) {
        _activeMode.value = mode
    }

    fun updatePromptInput(text: String) {
        _promptInput.value = text
    }

    fun updateDubbingInput(text: String) {
        _dubbingInput.value = text
    }

    fun selectDubbingTone(index: Int) {
        _selectedToneIndex.value = index.coerceIn(0, StudioContentCatalog.dubbingTones.lastIndex)
    }

    fun updateTutorInput(text: String) {
        _tutorInput.value = text
    }

    fun loadTutorialIntoStudio(resource: AiResourceItem, language: AppLanguage) {
        val prompt = resource.starterPrompt.get(language)
        _activeMode.value = resource.targetToolMode
        when (resource.targetToolMode) {
            AiToolMode.PROMPT_STUDIO -> _promptInput.value = prompt
            AiToolMode.DUBBING_HELPER -> _dubbingInput.value = prompt
            AiToolMode.AI_TUTOR -> _tutorInput.value = prompt
        }
    }

    fun generatePromptPack(language: AppLanguage, customTopic: String? = null) {
        val topic = (customTopic ?: _promptInput.value).trim()
        if (topic.isBlank()) {
            _promptState.value = PromptStudioUiState.Error(
                if (language == AppLanguage.HI) "कृपया एक विषय या लक्ष्य लिखें।"
                else "Please enter a topic or goal first."
            )
            return
        }
        _promptInput.value = topic
        viewModelScope.launch {
            _promptState.value = PromptStudioUiState.Loading
            try {
                val result = aiRepository.generatePromptStudio(topic, language)
                _promptState.value = PromptStudioUiState.Success(result)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Prompt Studio timed out", e)
                _promptState.value = PromptStudioUiState.Error(
                    if (language == AppLanguage.HI) "अनुरोध का समय समाप्त हो गया। कृपया पुनः प्रयास करें।"
                    else "Generation timed out. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Prompt Studio failed", e)
                _promptState.value = PromptStudioUiState.Error(
                    e.localizedMessage ?: "Failed to generate prompt pack."
                )
            }
        }
    }

    fun generateDubbingScript(language: AppLanguage, customConcept: String? = null) {
        val concept = (customConcept ?: _dubbingInput.value).trim()
        if (concept.isBlank()) {
            _dubbingState.value = DubbingUiState.Error(
                if (language == AppLanguage.HI) "कृपया वीडियो आइडिया या अंग्रेजी स्क्रिप्ट लिखें।"
                else "Please enter a video concept or draft text."
            )
            return
        }
        _dubbingInput.value = concept
        val tone = StudioContentCatalog.dubbingTones[_selectedToneIndex.value].get(language)

        viewModelScope.launch {
            _dubbingState.value = DubbingUiState.Loading
            try {
                val result = aiRepository.generateDubbingScript(concept, tone, language)
                _dubbingState.value = DubbingUiState.Success(result)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Dubbing helper timed out", e)
                _dubbingState.value = DubbingUiState.Error(
                    if (language == AppLanguage.HI) "स्क्रिप्ट जनरेशन का समय समाप्त हो गया। कृपया पुनः प्रयास करें।"
                    else "Script generation timed out. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Dubbing helper failed", e)
                _dubbingState.value = DubbingUiState.Error(
                    e.localizedMessage ?: "Failed to generate dubbing script."
                )
            }
        }
    }

    fun sendTutorMessage(language: AppLanguage, customQuestion: String? = null) {
        val question = (customQuestion ?: _tutorInput.value).trim()
        if (question.isBlank()) return

        val historyBefore = _chatMessages.value
        val userMsg = ChatMessage(id = UUID.randomUUID().toString(), isUser = true, text = question)
        _chatMessages.value = historyBefore + userMsg
        _tutorInput.value = ""

        viewModelScope.launch {
            _tutorState.value = TutorUiState.Loading
            try {
                val fullReply = aiRepository.streamTutorReply(
                    history = historyBefore,
                    userMessage = question,
                    language = language,
                    onPartialText = { partial ->
                        _tutorState.value = TutorUiState.Streaming(partial)
                    }
                )
                if (fullReply.isNotBlank()) {
                    val replyMsg = ChatMessage(
                        id = UUID.randomUUID().toString(),
                        isUser = false,
                        text = fullReply.trim()
                    )
                    _chatMessages.update { it + replyMsg }
                    _tutorState.value = TutorUiState.Ready
                } else {
                    _tutorState.value = TutorUiState.Error("Model returned an empty response.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Tutor chat timed out", e)
                _tutorState.value = TutorUiState.Error(
                    if (language == AppLanguage.HI) "उत्तर आने में समय लग रहा है। कृपया पुनः प्रयास करें।"
                    else "Tutor response timed out. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Tutor chat failed", e)
                _tutorState.value = TutorUiState.Error(
                    e.localizedMessage ?: "Failed to get response from KEVIV AI Tutor."
                )
            }
        }
    }

    fun clearTutorChat() {
        _chatMessages.value = emptyList()
        _tutorState.value = TutorUiState.Idle
    }
}

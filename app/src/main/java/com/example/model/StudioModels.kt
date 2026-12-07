package com.example.model

import androidx.compose.runtime.Immutable

enum class AppLanguage(val code: String, val label: String) {
    EN("en", "EN"),
    HI("hi", "हिं")
}

@Immutable
data class BilingualText(
    val en: String,
    val hi: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.EN -> en
        AppLanguage.HI -> hi
    }
}

enum class ServiceAccent {
    CYAN,
    VIOLET,
    MINT
}

@Immutable
data class ServiceItem(
    val id: String,
    val title: BilingualText,
    val badge: BilingualText,
    val shortDescription: BilingualText,
    val fullDescription: BilingualText,
    val deliverablesEn: List<String>,
    val deliverablesHi: List<String>,
    val turnaround: BilingualText,
    val accent: ServiceAccent
)

enum class ResourceCategory(val label: BilingualText) {
    ALL(BilingualText("All", "सभी")),
    AI_TOOLS(BilingualText("AI Tools", "AI टूल्स")),
    TUTORIALS(BilingualText("Tutorials", "ट्यूटोरियल")),
    AUDIO_VIDEO(BilingualText("Audio & Video", "ऑडियो और वीडियो"))
}

@Immutable
data class AiResourceItem(
    val id: String,
    val title: BilingualText,
    val subtitle: BilingualText,
    val stepsOrHighlightsEn: List<String>,
    val stepsOrHighlightsHi: List<String>,
    val category: ResourceCategory,
    val durationOrTag: BilingualText,
    val starterPrompt: BilingualText,
    val targetToolMode: AiToolMode
)

enum class AiToolMode(val title: BilingualText, val subtitle: BilingualText) {
    PROMPT_STUDIO(
        title = BilingualText("Prompt & Idea Studio", "प्रॉम्प्ट और आइडिया स्टूडियो"),
        subtitle = BilingualText(
            "Structured prompts & content hooks",
            "स्ट्रक्चर्ड प्रॉम्प्ट और कंटेंट हुक्स"
        )
    ),
    DUBBING_HELPER(
        title = BilingualText("Dubbing Script Helper", "डबिंग स्क्रिप्ट हेल्पर"),
        subtitle = BilingualText(
            "Timed Hindi/Hinglish voiceover scenes",
            "टाइमकोड सहित हिंदी/हिंग्लिश वॉइसओवर स्क्रिप्ट"
        )
    ),
    AI_TUTOR(
        title = BilingualText("Ask KEVIV AI Tutor", "KEVIV AI ट्यूटर से पूछें"),
        subtitle = BilingualText(
            "Interactive bilingual tech & AI learning",
            "सरल हिंदी और अंग्रेजी में AI सीखें"
        )
    )
}

@Immutable
data class PromptStudioResult(
    val title: String,
    val promptTemplate: String,
    val variations: List<String>,
    val toolTips: List<String>,
    val recommendedTools: List<String>
)

@Immutable
data class DubbingScene(
    val sceneNumber: Int,
    val timecode: String,
    val speakerTone: String,
    val hindiScript: String,
    val englishReference: String,
    val deliveryNote: String
)

@Immutable
data class DubbingScriptResult(
    val projectTitle: String,
    val summary: String,
    val totalDurationEstimate: String,
    val scenes: List<DubbingScene>
)

@Immutable
data class ChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String
)

sealed interface PromptStudioUiState {
    data object Idle : PromptStudioUiState
    data object Loading : PromptStudioUiState
    data class Success(val result: PromptStudioResult) : PromptStudioUiState
    data class Error(val message: String) : PromptStudioUiState
}

sealed interface DubbingUiState {
    data object Idle : DubbingUiState
    data object Loading : DubbingUiState
    data class Success(val result: DubbingScriptResult) : DubbingUiState
    data class Error(val message: String) : DubbingUiState
}

sealed interface TutorUiState {
    data object Idle : TutorUiState
    data object Loading : TutorUiState
    data class Streaming(val partialText: String) : TutorUiState
    data object Ready : TutorUiState
    data class Error(val message: String) : TutorUiState
}

@Immutable
data class ContactFormState(
    val name: String = "",
    val contactInfo: String = "",
    val selectedServiceId: String = "ai_tools",
    val projectBrief: String = "",
    val nameError: String? = null,
    val contactError: String? = null,
    val briefError: String? = null
)

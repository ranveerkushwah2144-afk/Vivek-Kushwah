package com.example.ai

import android.util.Log
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.DubbingScene
import com.example.model.DubbingScriptResult
import com.example.model.PromptStudioResult
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "AiStudioRepository"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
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

class AiStudioRepository {

    private val promptStudioSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Short descriptive title for the generated prompt pack"),
            "promptTemplate" to Schema.string(description = "Ready-to-copy master prompt with clear placeholders"),
            "variations" to Schema.array(
                items = Schema.string(),
                description = "Three creative variations or hooks tailored to the topic"
            ),
            "toolTips" to Schema.array(
                items = Schema.string(),
                description = "Three concise tips for getting the best results"
            ),
            "recommendedTools" to Schema.array(
                items = Schema.string(),
                description = "Two to four relevant AI tools or workflows"
            )
        )
    )

    private val dubbingSceneSchema = Schema.obj(
        properties = mapOf(
            "sceneNumber" to Schema.integer(description = "1-based sequential scene number"),
            "timecode" to Schema.string(description = "Timestamp window such as 00:00 - 00:08"),
            "speakerTone" to Schema.string(description = "Vocal tone such as Warm & Energetic or Calm Explainer"),
            "hindiScript" to Schema.string(description = "Natural Hindi voiceover line in Devanagari script"),
            "englishReference" to Schema.string(description = "Concise English meaning or reference line"),
            "deliveryNote" to Schema.string(description = "Pacing, pause, or emphasis instruction for voice actor")
        )
    )

    private val dubbingScriptSchema = Schema.obj(
        properties = mapOf(
            "projectTitle" to Schema.string(description = "Catchy title for the dubbed audio/video piece"),
            "summary" to Schema.string(description = "One-sentence overview of the adaptation approach"),
            "totalDurationEstimate" to Schema.string(description = "Estimated total runtime such as 45 sec"),
            "scenes" to Schema.array(
                items = dubbingSceneSchema,
                description = "Ordered list of 3 to 5 voiceover scenes"
            )
        )
    )

    private val promptSystemInstruction = content {
        text(
            "You are KEVIV AI Studio's Prompt & Idea Architect founded by Vivek. " +
                "Help creators, students, and builders craft practical, high-impact AI prompts, video hooks, and learning plans. " +
                "Respond strictly according to the requested JSON schema."
        )
    }

    private val dubbingSystemInstruction = content {
        text(
            "You are KEVIV AI Studio's Audio Dubbing & Hindi Content Director founded by Vivek. " +
                "Adapt video concepts or English scripts into natural, conversational, studio-ready Hindi Devanagari voiceover scenes " +
                "with realistic timing cues and delivery directions. Respond strictly according to the requested JSON schema."
        )
    }

    private val tutorSystemInstruction = content {
        text(
            "You are KEVIV AI Tutor, the friendly educational assistant for Vivek's digital studio KEVIV AI. " +
                "Your mission mirrors Vivek's motto: 'मेरा उद्देश्य AI और टेक्नोलॉजी को सभी के लिए आसान बनाना है।' " +
                "Explain AI tools, video editing workflows, Hindi content creation, digital solutions, online learning, and audio dubbing " +
                "clearly with practical steps and zero jargon. Match the user's requested language (English or clear Hindi Devanagari)."
        )
    }

    private fun buildStructuredModel(
        modelName: String,
        level: ThinkingLevel,
        schema: Schema,
        systemInstruction: com.google.firebase.ai.type.Content
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = 4096
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        },
        systemInstruction = systemInstruction
    )

    private val primaryPromptModel by lazy {
        buildStructuredModel(PRIMARY_MODEL, ThinkingLevel.LOW, promptStudioSchema, promptSystemInstruction)
    }
    private val fallbackPromptModel by lazy {
        buildStructuredModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, promptStudioSchema, promptSystemInstruction)
    }

    private val primaryDubbingModel by lazy {
        buildStructuredModel(PRIMARY_MODEL, ThinkingLevel.LOW, dubbingScriptSchema, dubbingSystemInstruction)
    }
    private val fallbackDubbingModel by lazy {
        buildStructuredModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, dubbingScriptSchema, dubbingSystemInstruction)
    }

    private fun buildTutorModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = tutorSystemInstruction
        )

    private val primaryTutorModel by lazy {
        buildTutorModel(PRIMARY_MODEL, ThinkingLevel.LOW)
    }
    private val fallbackTutorModel by lazy {
        buildTutorModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL)
    }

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
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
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
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun generatePromptStudio(topic: String, language: AppLanguage): PromptStudioResult {
        val langDirective = if (language == AppLanguage.HI) {
            "Write all output fields in clear, natural Hindi (Devanagari script) with common tech terms kept approachable."
        } else {
            "Write all output fields in crisp, actionable English."
        }
        val prompt = """
            Topic or goal: $topic
            Language preference: $langDirective
            Create a structured, high-performing prompt pack including one master prompt template, 3 creative variations/hooks, 3 practical tips, and 2-4 recommended AI tools.
        """.trimIndent()

        val jsonString = runWithFallback(primaryPromptModel, fallbackPromptModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Model returned an empty response.")
        }

        val json = JSONObject(jsonString)
        val variationsArray = json.getJSONArray("variations")
        val tipsArray = json.getJSONArray("toolTips")
        val toolsArray = json.getJSONArray("recommendedTools")

        return PromptStudioResult(
            title = json.getString("title"),
            promptTemplate = json.getString("promptTemplate"),
            variations = (0 until variationsArray.length()).map { variationsArray.getString(it) },
            toolTips = (0 until tipsArray.length()).map { tipsArray.getString(it) },
            recommendedTools = (0 until toolsArray.length()).map { toolsArray.getString(it) }
        )
    }

    suspend fun generateDubbingScript(
        concept: String,
        targetTone: String,
        language: AppLanguage
    ): DubbingScriptResult {
        val notesLang = if (language == AppLanguage.HI) {
            "Write summary, speakerTone, and deliveryNote in clear Hindi (Devanagari), while always writing hindiScript in natural spoken Hindi (Devanagari) and englishReference in English."
        } else {
            "Write summary, speakerTone, and deliveryNote in clear English, while always writing hindiScript in natural spoken Hindi (Devanagari) and englishReference in English."
        }
        val prompt = """
            Source concept or English draft: $concept
            Desired vocal tone: $targetTone
            Language instructions: $notesLang
            Produce a 3 to 5 scene Hindi audio dubbing script ready for voiceover recording with realistic timecodes.
        """.trimIndent()

        val jsonString = runWithFallback(primaryDubbingModel, fallbackDubbingModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Model returned an empty response.")
        }

        val json = JSONObject(jsonString)
        val scenesArray = json.getJSONArray("scenes")
        val scenes = (0 until scenesArray.length()).map { idx ->
            val obj = scenesArray.getJSONObject(idx)
            DubbingScene(
                sceneNumber = obj.optInt("sceneNumber", idx + 1),
                timecode = obj.optString("timecode", "00:00 - 00:10"),
                speakerTone = obj.optString("speakerTone", targetTone),
                hindiScript = obj.getString("hindiScript"),
                englishReference = obj.optString("englishReference", ""),
                deliveryNote = obj.optString("deliveryNote", "")
            )
        }

        return DubbingScriptResult(
            projectTitle = json.getString("projectTitle"),
            summary = json.getString("summary"),
            totalDurationEstimate = json.optString("totalDurationEstimate", "30-45 sec"),
            scenes = scenes
        )
    }

    suspend fun streamTutorReply(
        history: List<ChatMessage>,
        userMessage: String,
        language: AppLanguage,
        onPartialText: (String) -> Unit
    ): String {
        val langHint = if (language == AppLanguage.HI) {
            "(Respond in friendly, easy-to-understand Hindi Devanagari with simple technical terms.) "
        } else {
            "(Respond in friendly, clear, concise English.) "
        }
        val sdkHistory = history.takeLast(10).map { msg ->
            content(role = if (msg.isUser) "user" else "model") {
                text(msg.text)
            }
        }

        return runWithFallback(primaryTutorModel, fallbackTutorModel) { model ->
            val chat = model.startChat(history = sdkHistory)
            val accumulated = StringBuilder()
            chat.sendMessageStream("$langHint$userMessage").collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onPartialText(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }
}

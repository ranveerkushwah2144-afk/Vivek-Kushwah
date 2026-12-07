package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.TipsAndUpdates
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.StudioContentCatalog
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.DubbingScriptResult
import com.example.model.DubbingUiState
import com.example.model.PromptStudioResult
import com.example.model.PromptStudioUiState
import com.example.model.TutorUiState
import com.example.ui.theme.CoralError
import com.example.ui.theme.DeepCyanContainer
import com.example.ui.theme.DeepErrorContainer
import com.example.ui.theme.DeepMintContainer
import com.example.ui.theme.DeepVioletContainer
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElevatedSlate
import com.example.ui.theme.EmeraldMint
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.IceWhite
import com.example.ui.theme.LuminousViolet
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.TonalGlass
import com.example.ui.theme.mixedScriptAnnotatedString

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PromptStudioPanel(
    language: AppLanguage,
    input: String,
    uiState: PromptStudioUiState,
    onInputChange: (String) -> Unit,
    onGenerate: () -> Unit,
    onSelectStarter: (String) -> Unit,
    onCopyText: (String) -> Unit,
    onShareText: (String) -> Unit
) {
    val isLoading = uiState is PromptStudioUiState.Loading

    StudioCard(accentColor = ElectricCyan.copy(alpha = 0.45f)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (language == AppLanguage.HI) "त्वरित उदाहरण चुनें:" else "Quick starter ideas:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                StudioContentCatalog.starterPromptsPromptStudio.forEach { starter ->
                    val label = starter.get(language)
                    AssistChip(
                        onClick = { onSelectStarter(label) },
                        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = TonalGlass,
                            labelColor = ElectricCyan
                        ),
                        border = BorderStroke(1.dp, HairlineBorder)
                    )
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = onInputChange,
                label = {
                    Text(
                        if (language == AppLanguage.HI) "अपना विषय या लक्ष्य लिखें"
                        else "Enter your topic, video idea, or goal"
                    )
                },
                placeholder = {
                    Text(
                        if (language == AppLanguage.HI) "उदा. छात्रों के लिए AI प्रोडक्टिविटी टिप्स..."
                        else "e.g., AI productivity tips for college students..."
                    )
                },
                minLines = 2,
                maxLines = 4,
                colors = studioTextFieldColors(),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("prompt_studio_input")
            )

            Button(
                onClick = onGenerate,
                enabled = !isLoading,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricCyan,
                    contentColor = ObsidianBg
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("generate_prompt_button")
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = ObsidianBg,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == AppLanguage.HI) "Gemini प्रॉम्प्ट बना रहा है..." else "Generating with Gemini...",
                        style = MaterialTheme.typography.labelLarge
                    )
                } else {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == AppLanguage.HI) "प्रॉम्प्ट पैक बनाएं" else "Generate Prompt Pack",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            when (uiState) {
                is PromptStudioUiState.Error -> {
                    AiErrorBox(
                        message = uiState.message,
                        language = language,
                        onRetry = onGenerate
                    )
                }
                is PromptStudioUiState.Success -> {
                    PromptResultView(
                        result = uiState.result,
                        language = language,
                        onCopyText = onCopyText,
                        onShareText = onShareText
                    )
                }
                else -> Unit
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PromptResultView(
    result: PromptStudioResult,
    language: AppLanguage,
    onCopyText: (String) -> Unit,
    onShareText: (String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = TonalGlass,
        border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("prompt_studio_result")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = mixedScriptAnnotatedString(result.title),
                    style = MaterialTheme.typography.titleMedium,
                    color = ElectricCyan,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { onCopyText(result.promptTemplate) }) {
                    Icon(
                        imageVector = Icons.Filled.ContentCopy,
                        contentDescription = if (language == AppLanguage.HI) "प्रॉम्प्ट कॉपी करें" else "Copy prompt",
                        tint = ElectricCyan
                    )
                }
                IconButton(onClick = {
                    val shareBody = "${result.title}\n\n${result.promptTemplate}\n\nVariations:\n" +
                        result.variations.joinToString("\n- ", prefix = "- ")
                    onShareText(shareBody)
                }) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = if (language == AppLanguage.HI) "शेयर करें" else "Share",
                        tint = IceWhite
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ObsidianBg,
                border = BorderStroke(1.dp, HairlineBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = mixedScriptAnnotatedString(result.promptTemplate),
                    style = MaterialTheme.typography.bodyMedium,
                    color = IceWhite,
                    modifier = Modifier.padding(12.dp)
                )
            }

            Text(
                text = if (language == AppLanguage.HI) "क्रिएटिव वेरिएशन:" else "Creative variations:",
                style = MaterialTheme.typography.labelLarge,
                color = IceWhite
            )
            result.variations.forEachIndexed { index, item ->
                Text(
                    text = mixedScriptAnnotatedString("${index + 1}. $item"),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = if (language == AppLanguage.HI) "सुझाए गए टिप्स:" else "Practical tips:",
                style = MaterialTheme.typography.labelLarge,
                color = EmeraldMint
            )
            result.toolTips.forEach { tip ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Outlined.TipsAndUpdates,
                        contentDescription = null,
                        tint = EmeraldMint,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(16.dp)
                    )
                    Text(
                        text = mixedScriptAnnotatedString(tip),
                        style = MaterialTheme.typography.bodyMedium,
                        color = IceWhite
                    )
                }
            }

            if (result.recommendedTools.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    result.recommendedTools.forEach { tool ->
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = DeepCyanContainer,
                            border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.4f))
                        ) {
                            Text(
                                text = mixedScriptAnnotatedString(tool),
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricCyan,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DubbingHelperPanel(
    language: AppLanguage,
    input: String,
    selectedToneIndex: Int,
    uiState: DubbingUiState,
    onInputChange: (String) -> Unit,
    onToneSelected: (Int) -> Unit,
    onGenerate: () -> Unit,
    onSelectStarter: (String) -> Unit,
    onCopyText: (String) -> Unit,
    onShareText: (String) -> Unit
) {
    val isLoading = uiState is DubbingUiState.Loading

    StudioCard(accentColor = LuminousViolet.copy(alpha = 0.5f)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (language == AppLanguage.HI) "वॉइस टोन चुनें:" else "Select voiceover tone:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                StudioContentCatalog.dubbingTones.forEachIndexed { idx, tone ->
                    FilterChip(
                        selected = idx == selectedToneIndex,
                        onClick = { onToneSelected(idx) },
                        label = { Text(tone.get(language), style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DeepVioletContainer,
                            selectedLabelColor = IceWhite,
                            containerColor = TonalGlass,
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                StudioContentCatalog.starterPromptsDubbing.forEach { starter ->
                    val label = starter.get(language)
                    AssistChip(
                        onClick = { onSelectStarter(label) },
                        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = TonalGlass,
                            labelColor = LuminousViolet
                        ),
                        border = BorderStroke(1.dp, HairlineBorder)
                    )
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = onInputChange,
                label = {
                    Text(
                        if (language == AppLanguage.HI) "वीडियो आइडिया या अंग्रेजी स्क्रिप्ट पेस्ट करें"
                        else "Paste English draft or video concept"
                    )
                },
                minLines = 3,
                maxLines = 5,
                colors = studioTextFieldColors(),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("dubbing_input")
            )

            Button(
                onClick = onGenerate,
                enabled = !isLoading,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LuminousViolet,
                    contentColor = IceWhite
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("generate_dubbing_button")
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = IceWhite,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == AppLanguage.HI) "डबिंग स्क्रिप्ट तैयार हो रही है..." else "Adapting Hindi dubbing script...",
                        style = MaterialTheme.typography.labelLarge
                    )
                } else {
                    Icon(Icons.Filled.GraphicEq, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == AppLanguage.HI) "हिंदी डबिंग स्क्रिप्ट बनाएं" else "Generate Hindi Dubbing Script",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            when (uiState) {
                is DubbingUiState.Error -> {
                    AiErrorBox(
                        message = uiState.message,
                        language = language,
                        onRetry = onGenerate
                    )
                }
                is DubbingUiState.Success -> {
                    DubbingResultView(
                        result = uiState.result,
                        language = language,
                        onCopyText = onCopyText,
                        onShareText = onShareText
                    )
                }
                else -> Unit
            }
        }
    }
}

@Composable
private fun DubbingResultView(
    result: DubbingScriptResult,
    language: AppLanguage,
    onCopyText: (String) -> Unit,
    onShareText: (String) -> Unit
) {
    val fullExportText = buildString {
        appendLine(result.projectTitle)
        appendLine("Duration: ${result.totalDurationEstimate}")
        appendLine(result.summary)
        appendLine()
        result.scenes.forEach { scene ->
            appendLine("Scene ${scene.sceneNumber} [${scene.timecode}] (${scene.speakerTone})")
            appendLine("HI: ${scene.hindiScript}")
            if (scene.englishReference.isNotBlank()) appendLine("EN: ${scene.englishReference}")
            if (scene.deliveryNote.isNotBlank()) appendLine("Note: ${scene.deliveryNote}")
            appendLine()
        }
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = TonalGlass,
        border = BorderStroke(1.dp, LuminousViolet.copy(alpha = 0.45f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("dubbing_script_result")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = mixedScriptAnnotatedString(result.projectTitle),
                        style = MaterialTheme.typography.titleMedium,
                        color = IceWhite
                    )
                    Text(
                        text = result.totalDurationEstimate,
                        style = MaterialTheme.typography.labelMedium,
                        color = LuminousViolet
                    )
                }
                IconButton(onClick = { onCopyText(fullExportText) }) {
                    Icon(
                        imageVector = Icons.Filled.ContentCopy,
                        contentDescription = if (language == AppLanguage.HI) "पूरी स्क्रिप्ट कॉपी करें" else "Copy full script",
                        tint = ElectricCyan
                    )
                }
                IconButton(onClick = { onShareText(fullExportText) }) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = if (language == AppLanguage.HI) "शेयर करें" else "Share script",
                        tint = IceWhite
                    )
                }
            }

            Text(
                text = mixedScriptAnnotatedString(result.summary),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            result.scenes.forEach { scene ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ObsidianBg,
                    border = BorderStroke(1.dp, HairlineBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${if (language == AppLanguage.HI) "सीन" else "Scene"} ${scene.sceneNumber} • ${scene.timecode}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricCyan
                            )
                            Text(
                                text = mixedScriptAnnotatedString(scene.speakerTone),
                                style = MaterialTheme.typography.labelMedium,
                                color = LuminousViolet
                            )
                        }
                        Text(
                            text = mixedScriptAnnotatedString(scene.hindiScript),
                            style = MaterialTheme.typography.bodyLarge,
                            color = IceWhite
                        )
                        if (scene.englishReference.isNotBlank()) {
                            Text(
                                text = "EN: ${scene.englishReference}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (scene.deliveryNote.isNotBlank()) {
                            Text(
                                text = mixedScriptAnnotatedString("🎙 ${scene.deliveryNote}"),
                                style = MaterialTheme.typography.labelMedium,
                                color = EmeraldMint
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiTutorPanel(
    language: AppLanguage,
    input: String,
    messages: List<ChatMessage>,
    tutorState: TutorUiState,
    onInputChange: (String) -> Unit,
    onSend: (String?) -> Unit,
    onClear: () -> Unit
) {
    val isBusy = tutorState is TutorUiState.Loading || tutorState is TutorUiState.Streaming

    StudioCard(accentColor = EmeraldMint.copy(alpha = 0.45f)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (language == AppLanguage.HI) "KEVIV AI ट्यूटर लाइव चैट" else "KEVIV AI Tutor Live Chat",
                    style = MaterialTheme.typography.titleMedium,
                    color = EmeraldMint
                )
                if (messages.isNotEmpty()) {
                    IconButton(onClick = onClear) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = if (language == AppLanguage.HI) "चैट साफ़ करें" else "Clear chat",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (messages.isEmpty() && tutorState is TutorUiState.Idle) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    StudioContentCatalog.starterPromptsTutor.forEach { starter ->
                        val q = starter.get(language)
                        AssistChip(
                            onClick = { onSend(q) },
                            label = { Text(q, style = MaterialTheme.typography.labelMedium) },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = TonalGlass,
                                labelColor = EmeraldMint
                            ),
                            border = BorderStroke(1.dp, HairlineBorder)
                        )
                    }
                }
            }

            messages.forEach { msg ->
                val bubbleColor = if (msg.isUser) DeepCyanContainer else ObsidianBg
                val align = if (msg.isUser) Alignment.End else Alignment.Start
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (msg.isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = bubbleColor,
                        border = BorderStroke(
                            1.dp,
                            if (msg.isUser) ElectricCyan.copy(alpha = 0.4f) else HairlineBorder
                        ),
                        modifier = Modifier.fillMaxWidth(0.92f)
                    ) {
                        Text(
                            text = mixedScriptAnnotatedString(msg.text),
                            style = MaterialTheme.typography.bodyMedium,
                            color = IceWhite,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            when (tutorState) {
                is TutorUiState.Loading -> {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CircularProgressIndicator(
                            color = EmeraldMint,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (language == AppLanguage.HI) "AI ट्यूटर सोच रहा है..." else "KEVIV AI Tutor is thinking...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = EmeraldMint
                        )
                    }
                }
                is TutorUiState.Streaming -> {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = ObsidianBg,
                        border = BorderStroke(1.dp, EmeraldMint.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth(0.92f)
                    ) {
                        Text(
                            text = mixedScriptAnnotatedString("${tutorState.partialText} ▌"),
                            style = MaterialTheme.typography.bodyMedium,
                            color = IceWhite,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
                is TutorUiState.Error -> {
                    AiErrorBox(
                        message = tutorState.message,
                        language = language,
                        onRetry = {
                            val lastUserMsg = messages.lastOrNull { it.isUser }?.text
                            if (!lastUserMsg.isNullOrBlank()) {
                                onSend(lastUserMsg)
                            }
                        }
                    )
                }
                else -> Unit
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = onInputChange,
                    placeholder = {
                        Text(
                            if (language == AppLanguage.HI) "AI, एडिटिंग या डबिंग के बारे में पूछें..."
                            else "Ask anything about AI, editing, or dubbing..."
                        )
                    },
                    maxLines = 3,
                    colors = studioTextFieldColors(),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("tutor_input")
                )
                Button(
                    onClick = { onSend(null) },
                    enabled = !isBusy && input.isNotBlank(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EmeraldMint,
                        contentColor = ObsidianBg
                    ),
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("tutor_send_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = if (language == AppLanguage.HI) "भेजें" else "Send"
                    )
                }
            }
        }
    }
}

@Composable
fun AiErrorBox(
    message: String,
    language: AppLanguage,
    onRetry: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = DeepErrorContainer,
        border = BorderStroke(1.dp, CoralError.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ai_error_box")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.ErrorOutline,
                    contentDescription = null,
                    tint = CoralError,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = IceWhite
                )
            }
            OutlinedButton(
                onClick = onRetry,
                border = BorderStroke(1.dp, CoralError.copy(alpha = 0.6f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = IceWhite)
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (language == AppLanguage.HI) "पुनः प्रयास करें" else "Retry")
            }
        }
    }
}

@Composable
fun studioTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = ElectricCyan,
    unfocusedBorderColor = HairlineBorder,
    focusedLabelColor = ElectricCyan,
    unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
    focusedTextColor = IceWhite,
    unfocusedTextColor = IceWhite,
    cursorColor = ElectricCyan,
    focusedContainerColor = ObsidianBg.copy(alpha = 0.7f),
    unfocusedContainerColor = ObsidianBg.copy(alpha = 0.5f)
)

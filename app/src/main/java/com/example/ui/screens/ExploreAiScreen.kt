package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.StudioContentCatalog
import com.example.model.AiResourceItem
import com.example.model.AiToolMode
import com.example.model.AppLanguage
import com.example.model.ResourceCategory
import com.example.ui.components.AiTutorPanel
import com.example.ui.components.CopyrightFooter
import com.example.ui.components.DubbingHelperPanel
import com.example.ui.components.OfflineBanner
import com.example.ui.components.PromptStudioPanel
import com.example.ui.components.StudioCard
import com.example.ui.theme.DeepCyanContainer
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldMint
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.IceWhite
import com.example.ui.theme.LuminousViolet
import com.example.ui.theme.TonalGlass
import com.example.ui.theme.mixedScriptAnnotatedString
import com.example.viewmodel.AiToolsViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExploreAiScreen(
    language: AppLanguage,
    isOnline: Boolean,
    bookmarkedIds: Set<String>,
    selectedCategory: ResourceCategory,
    onSelectCategory: (ResourceCategory) -> Unit,
    onToggleBookmark: (String) -> Unit,
    aiViewModel: AiToolsViewModel,
    onShowSnackbar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeMode by aiViewModel.activeMode.collectAsStateWithLifecycle()
    val promptInput by aiViewModel.promptInput.collectAsStateWithLifecycle()
    val promptState by aiViewModel.promptState.collectAsStateWithLifecycle()
    val dubbingInput by aiViewModel.dubbingInput.collectAsStateWithLifecycle()
    val selectedToneIndex by aiViewModel.selectedToneIndex.collectAsStateWithLifecycle()
    val dubbingState by aiViewModel.dubbingState.collectAsStateWithLifecycle()
    val tutorInput by aiViewModel.tutorInput.collectAsStateWithLifecycle()
    val chatMessages by aiViewModel.chatMessages.collectAsStateWithLifecycle()
    val tutorState by aiViewModel.tutorState.collectAsStateWithLifecycle()

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current

    val copyAction: (String) -> Unit = { text ->
        clipboard.setText(AnnotatedString(text))
        onShowSnackbar(
            if (language == AppLanguage.HI) "क्लिपबोर्ड पर कॉपी हो गया" else "Copied to clipboard"
        )
    }

    val shareAction: (String) -> Unit = { text ->
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Share via"))
    }

    val filteredResources = StudioContentCatalog.resources.filter {
        selectedCategory == ResourceCategory.ALL || it.category == selectedCategory
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.exploreHeading.get(language)),
                        style = MaterialTheme.typography.headlineMedium,
                        color = IceWhite
                    )
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.exploreSubtitle.get(language)),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (!isOnline) {
                item {
                    OfflineBanner(language = language)
                }
            }

            // Tool Mode Selector
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(AiToolMode.entries) { mode ->
                        val selected = mode == activeMode
                        FilterChip(
                            selected = selected,
                            onClick = { aiViewModel.selectMode(mode) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = mixedScriptAnnotatedString(mode.title.get(language)),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DeepCyanContainer,
                                selectedLabelColor = ElectricCyan,
                                selectedLeadingIconColor = ElectricCyan,
                                containerColor = TonalGlass,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("ai_mode_${mode.name.lowercase()}")
                        )
                    }
                }
            }

            // Active Gemini AI Studio Tool
            item {
                when (activeMode) {
                    AiToolMode.PROMPT_STUDIO -> {
                        PromptStudioPanel(
                            language = language,
                            input = promptInput,
                            uiState = promptState,
                            onInputChange = aiViewModel::updatePromptInput,
                            onGenerate = { aiViewModel.generatePromptPack(language) },
                            onSelectStarter = { starter ->
                                aiViewModel.generatePromptPack(language, starter)
                            },
                            onCopyText = copyAction,
                            onShareText = shareAction
                        )
                    }
                    AiToolMode.DUBBING_HELPER -> {
                        DubbingHelperPanel(
                            language = language,
                            input = dubbingInput,
                            selectedToneIndex = selectedToneIndex,
                            uiState = dubbingState,
                            onInputChange = aiViewModel::updateDubbingInput,
                            onToneSelected = aiViewModel::selectDubbingTone,
                            onGenerate = { aiViewModel.generateDubbingScript(language) },
                            onSelectStarter = { starter ->
                                aiViewModel.generateDubbingScript(language, starter)
                            },
                            onCopyText = copyAction,
                            onShareText = shareAction
                        )
                    }
                    AiToolMode.AI_TUTOR -> {
                        AiTutorPanel(
                            language = language,
                            input = tutorInput,
                            messages = chatMessages,
                            tutorState = tutorState,
                            onInputChange = aiViewModel::updateTutorInput,
                            onSend = { custom -> aiViewModel.sendTutorMessage(language, custom) },
                            onClear = aiViewModel::clearTutorChat
                        )
                    }
                }
            }

            // Tutorials & Digital Resources Library
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (language == AppLanguage.HI) {
                            "AI टूल्स, ट्यूटोरियल और संसाधन"
                        } else {
                            "AI Tools, Tutorials & Digital Resources"
                        },
                        style = MaterialTheme.typography.headlineSmall,
                        color = IceWhite
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ResourceCategory.entries.forEach { category ->
                            FilterChip(
                                selected = category == selectedCategory,
                                onClick = { onSelectCategory(category) },
                                label = {
                                    Text(
                                        text = mixedScriptAnnotatedString(category.label.get(language)),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = DeepCyanContainer,
                                    selectedLabelColor = ElectricCyan,
                                    containerColor = TonalGlass,
                                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("resource_filter_${category.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            items(filteredResources, key = { it.id }) { resource ->
                ResourceTutorialCard(
                    resource = resource,
                    language = language,
                    isBookmarked = resource.id in bookmarkedIds,
                    onToggleBookmark = { onToggleBookmark(resource.id) },
                    onTryWithAi = {
                        aiViewModel.loadTutorialIntoStudio(resource, language)
                        scope.launch {
                            listState.animateScrollToItem(1)
                        }
                    }
                )
            }

            item {
                CopyrightFooter(language = language)
            }
        }
    }
}

@Composable
private fun ResourceTutorialCard(
    resource: AiResourceItem,
    language: AppLanguage,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onTryWithAi: () -> Unit
) {
    val highlights = if (language == AppLanguage.HI) {
        resource.stepsOrHighlightsHi
    } else {
        resource.stepsOrHighlightsEn
    }

    StudioCard(accentColor = HairlineBorder) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = TonalGlass,
                    border = BorderStroke(1.dp, LuminousViolet.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = mixedScriptAnnotatedString(resource.durationOrTag.get(language)),
                        style = MaterialTheme.typography.labelMedium,
                        color = LuminousViolet,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("bookmark_${resource.id}")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked) {
                            if (language == AppLanguage.HI) "बुकमार्क हटाएं" else "Remove bookmark"
                        } else {
                            if (language == AppLanguage.HI) "सेव करें" else "Save tutorial"
                        },
                        tint = if (isBookmarked) ElectricCyan else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = mixedScriptAnnotatedString(resource.title.get(language)),
                style = MaterialTheme.typography.titleLarge,
                color = IceWhite
            )

            Text(
                text = mixedScriptAnnotatedString(resource.subtitle.get(language)),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                highlights.forEach { step ->
                    Text(
                        text = mixedScriptAnnotatedString("• $step"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = IceWhite.copy(alpha = 0.9f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            OutlinedButton(
                onClick = onTryWithAi,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, EmeraldMint.copy(alpha = 0.55f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = TonalGlass,
                    contentColor = EmeraldMint
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("try_with_ai_${resource.id}")
            ) {
                Icon(Icons.Outlined.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (language == AppLanguage.HI) "AI स्टूडियो में आज़माएँ" else "Try with Live AI",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

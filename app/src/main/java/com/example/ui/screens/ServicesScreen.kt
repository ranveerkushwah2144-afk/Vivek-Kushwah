package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.StudioContentCatalog
import com.example.model.AppLanguage
import com.example.model.ServiceItem
import com.example.ui.components.CopyrightFooter
import com.example.ui.components.StudioCard
import com.example.ui.components.serviceAccentColor
import com.example.ui.components.serviceIconForId
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElevatedSlate
import com.example.ui.theme.IceWhite
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.TonalGlass
import com.example.ui.theme.mixedScriptAnnotatedString

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServicesScreen(
    language: AppLanguage,
    initialSelectedService: ServiceItem? = null,
    onClearInitialService: () -> Unit = {},
    onRequestService: (ServiceItem) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeService by remember(initialSelectedService) {
        mutableStateOf(initialSelectedService)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.servicesHeading.get(language)),
                        style = MaterialTheme.typography.headlineMedium,
                        color = IceWhite
                    )
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.servicesSubtitle.get(language)),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            items(StudioContentCatalog.services, key = { it.id }) { service ->
                ServiceDetailCard(
                    service = service,
                    language = language,
                    onClick = { activeService = service }
                )
            }

            item {
                CopyrightFooter(language = language)
            }
        }
    }

    val sheetService = activeService
    if (sheetService != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val accentColor = serviceAccentColor(sheetService.accent)
        val deliverables = if (language == AppLanguage.HI) {
            sheetService.deliverablesHi
        } else {
            sheetService.deliverablesEn
        }

        ModalBottomSheet(
            onDismissRequest = {
                activeService = null
                onClearInitialService()
            },
            sheetState = sheetState,
            containerColor = ElevatedSlate,
            contentColor = IceWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(accentColor.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = serviceIconForId(sheetService.id),
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = mixedScriptAnnotatedString(sheetService.title.get(language)),
                            style = MaterialTheme.typography.headlineSmall,
                            color = IceWhite
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Schedule,
                                contentDescription = null,
                                tint = accentColor,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = (if (language == AppLanguage.HI) "अनुमानित समय: " else "Typical turnaround: ") +
                                    sheetService.turnaround.get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = accentColor
                            )
                        }
                    }
                }

                Text(
                    text = mixedScriptAnnotatedString(sheetService.fullDescription.get(language)),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = TonalGlass,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = if (language == AppLanguage.HI) "क्या शामिल है:" else "What's included:",
                            style = MaterialTheme.typography.titleMedium,
                            color = IceWhite
                        )
                        deliverables.forEach { item ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(18.dp)
                                )
                                Text(
                                    text = mixedScriptAnnotatedString(item),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = IceWhite
                                )
                            }
                        }
                    }
                }

                Button(
                    onClick = {
                        val target = sheetService
                        activeService = null
                        onClearInitialService()
                        onRequestService(target)
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricCyan,
                        contentColor = ObsidianBg
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("request_service_button")
                ) {
                    Text(
                        text = if (language == AppLanguage.HI) "यह सेवा बुक करें" else "Request This Service",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ServiceDetailCard(
    service: ServiceItem,
    language: AppLanguage,
    onClick: () -> Unit
) {
    val accentColor = serviceAccentColor(service.accent)

    StudioCard(
        accentColor = accentColor.copy(alpha = 0.4f),
        onClick = onClick,
        modifier = Modifier.testTag("service_card_${service.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accentColor.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = serviceIconForId(service.id),
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = mixedScriptAnnotatedString(service.title.get(language)),
                        style = MaterialTheme.typography.titleMedium,
                        color = IceWhite,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = accentColor.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.35f))
                    ) {
                        Text(
                            text = service.badge.get(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = accentColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
                Text(
                    text = mixedScriptAnnotatedString(service.shortDescription.get(language)),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = if (language == AppLanguage.HI) "विवरण देखें" else "View details",
                tint = accentColor,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

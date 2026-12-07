package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.StudioContentCatalog
import com.example.model.AppLanguage
import com.example.model.ServiceItem
import com.example.ui.components.CopyrightFooter
import com.example.ui.components.StudioCard
import com.example.ui.components.serviceAccentColor
import com.example.ui.components.serviceIconForId
import com.example.ui.theme.DeepCyanContainer
import com.example.ui.theme.DeepVioletContainer
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElevatedSlate
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.IceWhite
import com.example.ui.theme.LuminousViolet
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.TonalGlass
import com.example.ui.theme.mixedScriptAnnotatedString

@Composable
fun HomeScreen(
    language: AppLanguage,
    onNavigateExploreAi: () -> Unit,
    onNavigateServices: () -> Unit,
    onNavigateContact: () -> Unit,
    onSelectService: (ServiceItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // 1. Hero Card
            item {
                HeroBannerCard(
                    language = language,
                    onExploreAiClick = onNavigateExploreAi,
                    onContactClick = onNavigateContact
                )
            }

            // 2. About Me | मेरे बारे में
            item {
                AboutMeCard(language = language)
            }

            // 3. My Services | मेरी सेवाएँ Preview Strip
            item {
                ServicesPreviewSection(
                    language = language,
                    onSeeAllClick = onNavigateServices,
                    onServiceClick = onSelectService
                )
            }

            // 4. Explore AI | AI की दुनिया Spotlight
            item {
                ExploreAiSpotlightCard(
                    language = language,
                    onOpenExploreAi = onNavigateExploreAi
                )
            }

            // 5. Copyright Footer
            item {
                CopyrightFooter(language = language)
            }
        }
    }
}

@Composable
private fun HeroBannerCard(
    language: AppLanguage,
    onExploreAiClick: () -> Unit,
    onContactClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(ElevatedSlate)
            .border(1.dp, HairlineBorder, MaterialTheme.shapes.large)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_studio),
            contentDescription = "KEVIV AI digital studio artwork",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
                .clip(MaterialTheme.shapes.large)
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ObsidianBg.copy(alpha = 0.62f),
                            ObsidianBg.copy(alpha = 0.88f),
                            ObsidianBg.copy(alpha = 0.96f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = DeepCyanContainer.copy(alpha = 0.9f),
                border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.45f))
            ) {
                Text(
                    text = mixedScriptAnnotatedString(StudioContentCatalog.heroKicker.get(language)),
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricCyan,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Text(
                text = mixedScriptAnnotatedString(StudioContentCatalog.heroGreeting.get(language)),
                style = MaterialTheme.typography.displaySmall,
                color = IceWhite
            )

            Text(
                text = mixedScriptAnnotatedString(StudioContentCatalog.heroSubtitle.get(language)),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onExploreAiClick,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricCyan,
                        contentColor = ObsidianBg
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_explore_ai_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == AppLanguage.HI) "AI एक्सप्लोर करें" else "Explore AI",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = onContactClick,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, LuminousViolet.copy(alpha = 0.8f)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = TonalGlass.copy(alpha = 0.7f),
                        contentColor = IceWhite
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_contact_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.MailOutline,
                        contentDescription = null,
                        tint = LuminousViolet,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == AppLanguage.HI) "संपर्क करें" else "Contact Me",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun AboutMeCard(language: AppLanguage) {
    StudioCard(accentColor = HairlineBorder) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = mixedScriptAnnotatedString(StudioContentCatalog.aboutHeading.get(language)),
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(listOf(ElectricCyan, LuminousViolet))
                        )
                        .padding(2.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_vivek_avatar),
                        contentDescription = "Vivek creator portrait",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.aboutTitle.get(language)),
                        style = MaterialTheme.typography.headlineSmall,
                        color = IceWhite
                    )
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.aboutBio.get(language)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                color = TonalGlass,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, LuminousViolet.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.FormatQuote,
                        contentDescription = null,
                        tint = LuminousViolet,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.aboutMission.get(language)),
                        style = MaterialTheme.typography.titleMedium,
                        color = IceWhite
                    )
                }
            }
        }
    }
}

@Composable
private fun ServicesPreviewSection(
    language: AppLanguage,
    onSeeAllClick: () -> Unit,
    onServiceClick: (ServiceItem) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = mixedScriptAnnotatedString(StudioContentCatalog.servicesHeading.get(language)),
                    style = MaterialTheme.typography.headlineSmall,
                    color = IceWhite
                )
            }
            TextButton(
                onClick = onSeeAllClick,
                modifier = Modifier.testTag("home_see_all_services_button")
            ) {
                Text(
                    text = if (language == AppLanguage.HI) "सभी देखें" else "See all",
                    color = ElectricCyan
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = ElectricCyan,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(StudioContentCatalog.services, key = { it.id }) { service ->
                val accentColor = serviceAccentColor(service.accent)
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = ElevatedSlate,
                    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .width(210.dp)
                        .clip(MaterialTheme.shapes.medium)
                        .clickable { onServiceClick(service) }
                        .testTag("home_service_preview_${service.id}")
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(accentColor.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = serviceIconForId(service.id),
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = service.badge.get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = accentColor
                            )
                        }

                        Text(
                            text = mixedScriptAnnotatedString(service.title.get(language)),
                            style = MaterialTheme.typography.titleMedium,
                            color = IceWhite,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = mixedScriptAnnotatedString(service.shortDescription.get(language)),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExploreAiSpotlightCard(
    language: AppLanguage,
    onOpenExploreAi: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        DeepVioletContainer.copy(alpha = 0.85f),
                        DeepCyanContainer.copy(alpha = 0.75f)
                    )
                )
            )
            .border(1.dp, ElectricCyan.copy(alpha = 0.4f), MaterialTheme.shapes.large)
            .clickable(onClick = onOpenExploreAi)
            .testTag("home_explore_spotlight_card")
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = mixedScriptAnnotatedString(StudioContentCatalog.exploreHeading.get(language)),
                style = MaterialTheme.typography.headlineSmall,
                color = IceWhite
            )
            Text(
                text = mixedScriptAnnotatedString(StudioContentCatalog.exploreSubtitle.get(language)),
                style = MaterialTheme.typography.bodyMedium,
                color = IceWhite.copy(alpha = 0.85f)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = if (language == AppLanguage.HI) {
                        "लाइव Gemini AI टूल्स और ट्यूटोरियल खोलें"
                    } else {
                        "Launch live Gemini AI tools & tutorials"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = ElectricCyan
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = ElectricCyan,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

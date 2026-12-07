package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.StudioContentCatalog
import com.example.model.AppLanguage
import com.example.model.ServiceAccent
import com.example.ui.theme.CoralError
import com.example.ui.theme.DeepErrorContainer
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElevatedSlate
import com.example.ui.theme.EmeraldMint
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.LuminousViolet
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.TonalGlass

@Composable
fun KevivTopBar(
    language: AppLanguage,
    onToggleLanguage: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = ObsidianBg.copy(alpha = 0.94f),
        tonalElevation = 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(ElectricCyan, LuminousViolet)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "K",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = ObsidianBg
                        )
                    }
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = StudioContentCatalog.brandName,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldMint)
                            )
                        }
                        Text(
                            text = if (language == AppLanguage.HI) "विवेक का डिजिटल स्टूडियो" else "Vivek's Digital Studio",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                LanguageTogglePill(
                    language = language,
                    onToggle = onToggleLanguage
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(HairlineBorder)
            )
        }
    }
}

@Composable
fun LanguageTogglePill(
    language: AppLanguage,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val toggleDesc = if (language == AppLanguage.EN) {
        "Switch language to Hindi"
    } else {
        "भाषा को अंग्रेजी में बदलें"
    }

    Surface(
        shape = RoundedCornerShape(50),
        color = TonalGlass,
        border = BorderStroke(1.dp, HairlineBorder),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(50))
            .clickable(role = Role.Button, onClick = onToggle)
            .semantics { contentDescription = toggleDesc }
            .testTag("language_toggle_button")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Language,
                contentDescription = null,
                tint = ElectricCyan,
                modifier = Modifier
                    .padding(start = 4.dp)
                    .size(16.dp)
            )
            AppLanguage.entries.forEach { entry ->
                val selected = entry == language
                val bgColor by animateColorAsState(
                    targetValue = if (selected) ElectricCyan else Color.Transparent,
                    label = "lang_pill_bg"
                )
                val textColor by animateColorAsState(
                    targetValue = if (selected) ObsidianBg else MaterialTheme.colorScheme.onSurfaceVariant,
                    label = "lang_pill_text"
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(bgColor)
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = entry.label,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                }
            }
        }
    }
}

@Composable
fun OfflineBanner(
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Surface(
        color = DeepErrorContainer,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, CoralError.copy(alpha = 0.5f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.CloudOff,
                contentDescription = null,
                tint = CoralError,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = if (language == AppLanguage.HI) {
                    "इंटरनेट कनेक्शन उपलब्ध नहीं है। लाइव Gemini AI टूल्स के लिए नेटवर्क से जुड़ें।"
                } else {
                    "You appear to be offline. Connect to the internet to run live Gemini AI tools."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}

@Composable
fun CopyrightFooter(
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(HairlineBorder.copy(alpha = 0.7f))
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = StudioContentCatalog.copyrightFooter.get(language),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

fun serviceAccentColor(accent: ServiceAccent): Color = when (accent) {
    ServiceAccent.CYAN -> ElectricCyan
    ServiceAccent.VIOLET -> LuminousViolet
    ServiceAccent.MINT -> EmeraldMint
}

fun serviceIconForId(id: String): ImageVector = when (id) {
    "ai_tools" -> Icons.Filled.AutoAwesome
    "video_editing" -> Icons.Filled.Movie
    "hindi_content" -> Icons.Filled.Translate
    "digital_solutions" -> Icons.Filled.Devices
    "online_learning" -> Icons.Filled.School
    "audio_dubbing" -> Icons.Filled.GraphicEq
    else -> Icons.Filled.AutoAwesome
}

@Composable
fun StudioCard(
    modifier: Modifier = Modifier,
    accentColor: Color = HairlineBorder,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val baseModifier = modifier
        .fillMaxWidth()
        .clip(MaterialTheme.shapes.medium)
        .background(ElevatedSlate)
        .border(1.dp, accentColor, MaterialTheme.shapes.medium)

    val finalModifier = if (onClick != null) {
        baseModifier.clickable(onClick = onClick)
    } else {
        baseModifier
    }

    Box(modifier = finalModifier) {
        content()
    }
}

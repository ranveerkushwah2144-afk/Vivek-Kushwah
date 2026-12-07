package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage

private val KevivDarkColorScheme = darkColorScheme(
    primary = ElectricCyan,
    onPrimary = ObsidianBg,
    primaryContainer = DeepCyanContainer,
    onPrimaryContainer = IceWhite,
    secondary = LuminousViolet,
    onSecondary = IceWhite,
    secondaryContainer = DeepVioletContainer,
    onSecondaryContainer = IceWhite,
    tertiary = EmeraldMint,
    onTertiary = ObsidianBg,
    tertiaryContainer = DeepMintContainer,
    onTertiaryContainer = IceWhite,
    background = ObsidianBg,
    onBackground = IceWhite,
    surface = ElevatedSlate,
    onSurface = IceWhite,
    surfaceVariant = TonalGlass,
    onSurfaceVariant = CoolMist,
    outline = HairlineBorder,
    outlineVariant = MutedSlate,
    error = CoralError,
    onError = ObsidianBg,
    errorContainer = DeepErrorContainer,
    onErrorContainer = IceWhite
)

private val KevivShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KevivAiTheme(
    language: AppLanguage = AppLanguage.EN,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KevivDarkColorScheme,
        typography = kevivTypography(language),
        shapes = KevivShapes,
        content = content
    )
}

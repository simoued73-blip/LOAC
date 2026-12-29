package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val LoacLightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = EmeraldOnPrimary,
    primaryContainer = EmeraldPrimaryContainer,
    onPrimaryContainer = EmeraldOnPrimaryContainer,
    secondary = SaffronSecondary,
    onSecondary = SaffronOnSecondary,
    secondaryContainer = SaffronSecondaryContainer,
    onSecondaryContainer = SaffronOnSecondaryContainer,
    tertiary = CoralTertiary,
    onTertiary = CoralOnTertiary,
    tertiaryContainer = CoralTertiaryContainer,
    onTertiaryContainer = CoralOnTertiaryContainer,
    background = IvoryBackground,
    onBackground = IvoryOnBackground,
    surface = IvorySurface,
    onSurface = IvoryOnBackground,
    surfaceVariant = IvorySurfaceVariant,
    onSurfaceVariant = IvoryOnSurfaceVariant,
    outline = IvoryOutline,
    outlineVariant = IvoryOutlineVariant
)

private val LoacDarkColorScheme = darkColorScheme(
    primary = EmeraldDarkPrimary,
    onPrimary = EmeraldDarkOnPrimary,
    primaryContainer = EmeraldDarkPrimaryContainer,
    onPrimaryContainer = EmeraldDarkOnPrimaryContainer,
    secondary = SaffronDarkSecondary,
    onSecondary = SaffronDarkOnSecondary,
    secondaryContainer = SaffronDarkSecondaryContainer,
    onSecondaryContainer = SaffronDarkOnSecondaryContainer,
    tertiary = CoralDarkTertiary,
    onTertiary = CoralDarkOnTertiary,
    tertiaryContainer = CoralDarkTertiaryContainer,
    onTertiaryContainer = CoralDarkOnTertiaryContainer,
    background = ForestBackground,
    onBackground = ForestOnBackground,
    surface = ForestSurface,
    onSurface = ForestOnBackground,
    surfaceVariant = ForestSurfaceVariant,
    onSurfaceVariant = ForestOnSurfaceVariant,
    outline = ForestOutline,
    outlineVariant = ForestOutlineVariant
)

val LoacShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Immutable
data class LoacExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val error: Color,
    val errorContainer: Color,
    val warning: Color,
    val warningContainer: Color,
    val starGold: Color,
    val bannerOverlayStart: Color,
    val bannerOverlayEnd: Color,
    val onBanner: Color,
    val isDark: Boolean
)

val LocalLoacColors = staticCompositionLocalOf {
    LoacExtendedColors(
        success = SuccessGreen,
        onSuccess = Color.White,
        successContainer = SuccessGreenSoft,
        error = ErrorRed,
        errorContainer = ErrorRedSoft,
        warning = WarningAmber,
        warningContainer = WarningAmberSoft,
        starGold = SaffronBright,
        bannerOverlayStart = DeepEmeraldHero,
        bannerOverlayEnd = EmeraldPrimary,
        onBanner = IvoryOnBanner,
        isDark = false
    )
}

@Composable
fun LoacTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) LoacDarkColorScheme else LoacLightColorScheme
    val extendedColors = if (darkTheme) {
        LoacExtendedColors(
            success = Color(0xFF5AD4A7),
            onSuccess = Color(0xFF003825),
            successContainer = Color(0xFF103F2E),
            error = Color(0xFFFF8F8F),
            errorContainer = Color(0xFF4F1D1D),
            warning = Color(0xFFFFC15E),
            warningContainer = Color(0xFF4A3107),
            starGold = SaffronBright,
            bannerOverlayStart = Color(0xFF052E21),
            bannerOverlayEnd = Color(0xFF0A4D38),
            onBanner = IvoryOnBanner,
            isDark = true
        )
    } else {
        LoacExtendedColors(
            success = SuccessGreen,
            onSuccess = Color.White,
            successContainer = SuccessGreenSoft,
            error = ErrorRed,
            errorContainer = ErrorRedSoft,
            warning = WarningAmber,
            warningContainer = WarningAmberSoft,
            starGold = SaffronBright,
            bannerOverlayStart = DeepEmeraldHero,
            bannerOverlayEnd = EmeraldPrimary,
            onBanner = IvoryOnBanner,
            isDark = false
        )
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl,
        LocalLoacColors provides extendedColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = LoacTypography,
            shapes = LoacShapes,
            content = content
        )
    }
}

object LoacThemeTokens {
    val colors: LoacExtendedColors
        @Composable
        get() = LocalLoacColors.current
}

fun subjectAccentColor(subjectId: String): Color = when (subjectId) {
    "math" -> SubjectMath
    "physics" -> SubjectPhysics
    "svt" -> SubjectSvt
    "arabic" -> SubjectArabic
    "french" -> SubjectFrench
    "social" -> SubjectSocial
    "islamic" -> SubjectIslamic
    else -> EmeraldPrimary
}

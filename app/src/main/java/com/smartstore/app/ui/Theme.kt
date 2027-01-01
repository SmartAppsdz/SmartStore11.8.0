package com.smartstore.app.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartstore.app.R
import com.smartstore.app.data.ActivityRegistry

/* ─── Brand Core – SmartStore Executive (merged safely with existing tokens) ─── */
val DeepTeal        = Color(0xFF0F766E)
val BrightTeal      = Color(0xFF2DD4BF)
val ChampagneGold   = Color(0xFFC9A227)
val ObsidianBg      = Color(0xFF17130F)
val GraphiteSurface = Color(0xFF231F1B)
val WarmOffWhite    = Color(0xFFFFF8F5)
val NavyHeroStart   = Color(0xFF17130F)
val NavyHeroEnd     = Color(0xFF0F766E)
val NavyHeroMid     = Color(0xFF005C55)
val CyanAccent      = BrightTeal
val IndigoAccent    = Color(0xFF6366F1)
val BluePrimary     = Color(0xFF005C55)
val EmeraldProfit   = Color(0xFF006C49)
val AmberWarn       = Color(0xFF904D00)
val RoseAlert       = Color(0xFFBA1A1A)

/* ─── Semantic tokens (preserves all 15+ screen references + adds Executive tokens) ─ */
@Immutable
data class SmartStoreSemanticColors(
    val archiveBg: Color,
    val archiveIcon: Color,
    val archiveFg: Color,
    val successFg: Color,
    val successBg: Color,
    val warnFg: Color,
    val warnBg: Color,
    val dangerFg: Color,
    val dangerBg: Color,
    val cardBorder: Color,
    val cardBorderStrong: Color,
    val subtleSurface: Color,
    val elevatedSurface: Color,
    val heroOverlay: Color,
    val dividerSoft: Color,
    val glassBg: Color,
    val glassBorder: Color,
    val shimmerHint: Color,
    val champagneAccent: Color
)

private val LightSemanticColors = SmartStoreSemanticColors(
    archiveBg        = Color(0xFFFFDCC3),
    archiveIcon      = Color(0xFF904D00),
    archiveFg        = Color(0xFF2F1500),
    successFg        = Color(0xFF006C49),
    successBg        = Color(0xFF6FFBBE).copy(alpha = 0.28f),
    warnFg           = Color(0xFF904D00),
    warnBg           = Color(0xFFFFDCC3).copy(alpha = 0.55f),
    dangerFg         = Color(0xFFBA1A1A),
    dangerBg         = Color(0xFFFFDAD6).copy(alpha = 0.70f),
    cardBorder       = Color(0xFFBDC9C6),
    cardBorderStrong = Color(0xFF6E7977),
    subtleSurface    = Color(0xFFF6ECE6),
    elevatedSurface  = Color(0xFFFFFFFF),
    heroOverlay      = Color(0xFF17130F),
    dividerSoft      = Color(0xFFEAE1DA),
    glassBg          = Color.White.copy(alpha = 0.08f),
    glassBorder      = Color.White.copy(alpha = 0.14f),
    shimmerHint      = Color(0xFF6E7977).copy(alpha = 0.14f),
    champagneAccent  = ChampagneGold
)

private val DarkSemanticColors = SmartStoreSemanticColors(
    archiveBg        = Color(0xFF3E2600),
    archiveIcon      = Color(0xFFFFB77D),
    archiveFg        = Color(0xFFFFDCC3),
    successFg        = Color(0xFF4EDEA3),
    successBg        = Color(0xFF005236).copy(alpha = 0.55f),
    warnFg           = Color(0xFFFFB77D),
    warnBg           = Color(0xFF6E3900).copy(alpha = 0.55f),
    dangerFg         = Color(0xFFFFB4AB),
    dangerBg         = Color(0xFF93000A).copy(alpha = 0.45f),
    cardBorder       = Color(0xFF3E4947),
    cardBorderStrong = Color(0xFF889391),
    subtleSurface    = Color(0xFF1F1B17),
    elevatedSurface  = Color(0xFF231F1B),
    heroOverlay      = Color(0xFF110D0A),
    dividerSoft      = Color(0xFF2E2925),
    glassBg          = Color.White.copy(alpha = 0.07f),
    glassBorder      = Color.White.copy(alpha = 0.12f),
    shimmerHint      = Color.White.copy(alpha = 0.06f),
    champagneAccent  = ChampagneGold
)

val LocalSmartStoreColors = staticCompositionLocalOf { LightSemanticColors }

/* ─── Reusable Executive Brushes ─────────────────────────────────────────── */
val BrandHeroBrush: Brush
    get() = Brush.linearGradient(
        listOf(
            Color(0xFF0F766E),
            Color(0xFF005C55),
            Color(0xFF17130F)
        )
    )

val BrandButtonBrush: Brush
    get() = Brush.horizontalGradient(
        listOf(
            Color(0xFF005C55),
            Color(0xFF0F766E)
        )
    )

val BrandEmblemBrush: Brush
    get() = Brush.linearGradient(
        listOf(
            Color(0xFF17130F),
            Color(0xFF005C55),
            Color(0xFF0F766E)
        )
    )

/* ─── Light scheme (from smartstore_jetpack_compose_theme.kt.md) ─────────── */
private val LightColors = lightColorScheme(
    primary                 = Color(0xFF005C55),
    onPrimary               = Color(0xFFFFFFFF),
    primaryContainer        = Color(0xFF0F766E),
    onPrimaryContainer      = Color(0xFFA3FAEF),
    secondary               = Color(0xFF466460),
    onSecondary             = Color(0xFFFFFFFF),
    secondaryContainer      = Color(0xFFC5E6E1),
    onSecondaryContainer    = Color(0xFF4A6864),
    tertiary                = Color(0xFF755B00),
    onTertiary              = Color(0xFFFFFFFF),
    tertiaryContainer       = Color(0xFFCEA72C),
    onTertiaryContainer     = Color(0xFF503D00),
    error                   = Color(0xFFBA1A1A),
    onError                 = Color(0xFFFFFFFF),
    errorContainer          = Color(0xFFFFDAD6),
    onErrorContainer        = Color(0xFF93000A),
    background              = Color(0xFFFFF8F5),
    onBackground            = Color(0xFF1F1B17),
    surface                 = Color(0xFFFFF8F5),
    onSurface               = Color(0xFF1F1B17),
    surfaceVariant          = Color(0xFFD9E5E2),
    onSurfaceVariant        = Color(0xFF3E4947),
    surfaceContainerLowest  = Color(0xFFFFFFFF),
    surfaceContainerLow     = Color(0xFFFCF2EB),
    surfaceContainer        = Color(0xFFF6ECE6),
    surfaceContainerHigh    = Color(0xFFF0E6E0),
    surfaceContainerHighest = Color(0xFFEAE1DA),
    outline                 = Color(0xFF6E7977),
    outlineVariant          = Color(0xFFBDC9C6),
    inverseSurface          = Color(0xFF342F2B),
    inverseOnSurface        = Color(0xFFF9EFE8),
    inversePrimary          = Color(0xFF80D5CB),
    scrim                   = Color(0xFF110D0A)
)

/* ─── Dark scheme (from smartstore_jetpack_compose_theme.kt.md) ──────────── */
private val DarkColors = darkColorScheme(
    primary                 = Color(0xFF80D5CB),
    onPrimary               = Color(0xFF003733),
    primaryContainer        = Color(0xFF0F766E),
    onPrimaryContainer      = Color(0xFFA3FAEF),
    secondary               = Color(0xFFACCDC8),
    onSecondary             = Color(0xFF173532),
    secondaryContainer      = Color(0xFF304E4B),
    onSecondaryContainer    = Color(0xFF9EBFBA),
    tertiary                = Color(0xFFECC246),
    onTertiary              = Color(0xFF3D2E00),
    tertiaryContainer       = Color(0xFFCEA72C),
    onTertiaryContainer     = Color(0xFF503D00),
    error                   = Color(0xFFFFB4AB),
    onError                 = Color(0xFF690005),
    errorContainer          = Color(0xFF93000A),
    onErrorContainer        = Color(0xFFFFDAD6),
    background              = Color(0xFF17130F),
    onBackground            = Color(0xFFEAE1DA),
    surface                 = Color(0xFF17130F),
    onSurface               = Color(0xFFEAE1DA),
    surfaceVariant          = Color(0xFF3E4947),
    onSurfaceVariant        = Color(0xFFBDC9C6),
    surfaceContainerLowest  = Color(0xFF110D0A),
    surfaceContainerLow     = Color(0xFF1F1B17),
    surfaceContainer        = Color(0xFF231F1B),
    surfaceContainerHigh    = Color(0xFF2E2925),
    surfaceContainerHighest = Color(0xFF393430),
    outline                 = Color(0xFF889391),
    outlineVariant          = Color(0xFF3E4947),
    inverseSurface          = Color(0xFFEAE1DA),
    inverseOnSurface        = Color(0xFF342F2B),
    inversePrimary          = Color(0xFF006A63),
    scrim                   = Color(0xFF000000)
)

/* ─── Shapes ─────────────────────────────────────────────────────────────── */
private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small      = RoundedCornerShape(8.dp),
    medium     = RoundedCornerShape(16.dp),
    large      = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

/* ─── Typography – Noto Kufi Arabic + Tabular Numbers ────────────────────── */
val AppFontFamily = FontFamily(
    Font(R.font.noto_kufi_arabic_regular, FontWeight.Normal),
    Font(R.font.noto_kufi_arabic_regular, FontWeight.Medium),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.SemiBold),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.Bold),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.ExtraBold)
)

private val AppTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 28.sp,
        lineHeight = 38.sp,
        fontWeight = FontWeight.Bold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.4).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        fontWeight = FontWeight.Bold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.2).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 19.sp,
        lineHeight = 27.sp,
        fontWeight = FontWeight.Bold,
        fontFeatureSettings = "tnum"
    ),
    titleLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    titleMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    titleSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    bodyLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 14.5.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Normal,
        fontFeatureSettings = "tnum"
    ),
    bodyMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal,
        fontFeatureSettings = "tnum"
    ),
    bodySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 12.sp,
        lineHeight = 17.sp,
        fontWeight = FontWeight.Normal,
        fontFeatureSettings = "tnum"
    ),
    labelLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    labelMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium,
        fontFeatureSettings = "tnum"
    ),
    labelSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    )
)

private val LatinTypography = AppTypography.copy(
    displayLarge = AppTypography.displayLarge.copy(fontFamily = FontFamily.Default),
    displayMedium = AppTypography.displayMedium.copy(fontFamily = FontFamily.Default),
    displaySmall = AppTypography.displaySmall.copy(fontFamily = FontFamily.Default),
    headlineLarge = AppTypography.headlineLarge.copy(fontFamily = FontFamily.Default),
    headlineMedium = AppTypography.headlineMedium.copy(fontFamily = FontFamily.Default),
    headlineSmall = AppTypography.headlineSmall.copy(fontFamily = FontFamily.Default),
    titleLarge = AppTypography.titleLarge.copy(fontFamily = FontFamily.Default),
    titleMedium = AppTypography.titleMedium.copy(fontFamily = FontFamily.Default),
    titleSmall = AppTypography.titleSmall.copy(fontFamily = FontFamily.Default),
    bodyLarge = AppTypography.bodyLarge.copy(fontFamily = FontFamily.Default),
    bodyMedium = AppTypography.bodyMedium.copy(fontFamily = FontFamily.Default),
    bodySmall = AppTypography.bodySmall.copy(fontFamily = FontFamily.Default),
    labelLarge = AppTypography.labelLarge.copy(fontFamily = FontFamily.Default),
    labelMedium = AppTypography.labelMedium.copy(fontFamily = FontFamily.Default),
    labelSmall = AppTypography.labelSmall.copy(fontFamily = FontFamily.Default)
)

@Composable
fun SmartStoreTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val ctx = LocalContext.current
    val activityType = try { ActivityRegistry.activeType(ctx) } catch (_: Exception) { "general" }
    val identity = ActivityVisualCatalog.forType(activityType)
    val semantic = if (darkTheme) DarkSemanticColors else LightSemanticColors
    // Noto Kufi is optimized for Arabic; Latin languages use the platform's native sans family.
    val typography = if (Tr.lang == "ar") AppTypography else LatinTypography
    val scheme = if (darkTheme) {
        DarkColors.copy(
            primary = identity.primaryDark,
            secondary = identity.accent,
            primaryContainer = identity.accentSoftDark,
            onPrimaryContainer = identity.primaryDark
        )
    } else {
        LightColors.copy(
            primary = identity.primaryLight,
            secondary = identity.accent,
            primaryContainer = identity.accentSoftLight,
            onPrimaryContainer = identity.primaryLight
        )
    }
    CompositionLocalProvider(
        LocalSmartStoreColors provides semantic,
        LocalActivityIdentity provides identity
    ) {
        MaterialTheme(
            colorScheme = scheme,
            typography = typography,
            shapes = AppShapes,
            content = content
        )
    }
}

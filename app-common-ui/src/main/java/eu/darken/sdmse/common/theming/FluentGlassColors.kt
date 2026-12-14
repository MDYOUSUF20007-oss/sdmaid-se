package eu.darken.sdmse.common.theming

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Fluent Glass semantic & surface tokens for Zero Clean.
 *
 * Designed for layered frosted glass over a deep obsidian (#090B10) or soft alabaster (#F2F4F8)
 * ambient canvas, with OLED pure-black (#000000) support when AMOLED mode is active.
 */
@Immutable
data class FluentGlassPalette(
    val isDark: Boolean,
    val isOled: Boolean,
    val canvas: Color,
    val ambientGlowPrimary: Color,
    val ambientGlowSecondary: Color,
    val layer1Fill: Color,
    val layer1FillFallback: Color,
    val layer2Fill: Color,
    val layer2FillFallback: Color,
    val subtleFill: Color,
    val specularBorderTopLeft: Color,
    val specularBorderBottomRight: Color,
    val accentCobalt: Color,
    val accentIceBlue: Color,
    val accentEmerald: Color,
    val accentMint: Color,
    val accentAmber: Color,
    val accentCrimson: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val scrim: Color,
)

object FluentGlassTokens {
    // Canvas (Layer 0)
    val CanvasDark = Color(0xFF090B10)
    val CanvasOled = Color(0xFF000000)
    val CanvasLight = Color(0xFFF2F4F8)

    // Accents
    val Cobalt = Color(0xFF5C7CFA)
    val IceBlue = Color(0xFF748FFC)
    val Emerald = Color(0xFF20C997)
    val Mint = Color(0xFF63E6BE)
    val Amber = Color(0xFFFCC419)
    val Crimson = Color(0xFFFF6B6B)

    // Typography on Glass
    val TextPrimaryDark = Color(0xFFF8F9FA)
    val TextSecondaryDark = Color(0xFFADB5BD)
    val TextPrimaryLight = Color(0xFF121417)
    val TextSecondaryLight = Color(0xFF495057)

    fun dark(oled: Boolean = false): FluentGlassPalette = FluentGlassPalette(
        isDark = true,
        isOled = oled,
        canvas = if (oled) CanvasOled else CanvasDark,
        ambientGlowPrimary = Cobalt.copy(alpha = if (oled) 0.14f else 0.18f),
        ambientGlowSecondary = Emerald.copy(alpha = if (oled) 0.08f else 0.12f),
        layer1Fill = Color.White.copy(alpha = 0.06f),
        layer1FillFallback = if (oled) Color(0xFF0E1117) else Color(0xFF141822),
        layer2Fill = Color.White.copy(alpha = 0.11f),
        layer2FillFallback = if (oled) Color(0xFF151923) else Color(0xFF1C2230),
        subtleFill = Color.White.copy(alpha = 0.04f),
        specularBorderTopLeft = Color.White.copy(alpha = 0.14f),
        specularBorderBottomRight = Color.White.copy(alpha = 0.04f),
        accentCobalt = Cobalt,
        accentIceBlue = IceBlue,
        accentEmerald = Emerald,
        accentMint = Mint,
        accentAmber = Amber,
        accentCrimson = Crimson,
        primaryText = TextPrimaryDark,
        secondaryText = TextSecondaryDark,
        scrim = Color.Black.copy(alpha = 0.56f),
    )

    fun light(): FluentGlassPalette = FluentGlassPalette(
        isDark = false,
        isOled = false,
        canvas = CanvasLight,
        ambientGlowPrimary = Cobalt.copy(alpha = 0.14f),
        ambientGlowSecondary = Emerald.copy(alpha = 0.10f),
        layer1Fill = Color.White.copy(alpha = 0.65f),
        layer1FillFallback = Color(0xFFF8FAFD),
        layer2Fill = Color.White.copy(alpha = 0.82f),
        layer2FillFallback = Color(0xFFFFFFFF),
        subtleFill = Color.White.copy(alpha = 0.45f),
        specularBorderTopLeft = Color.White.copy(alpha = 0.85f),
        specularBorderBottomRight = TextPrimaryLight.copy(alpha = 0.08f),
        accentCobalt = Cobalt,
        accentIceBlue = IceBlue,
        accentEmerald = Emerald,
        accentMint = Mint,
        accentAmber = Color(0xFFE6A800),
        accentCrimson = Color(0xFFE03131),
        primaryText = TextPrimaryLight,
        secondaryText = TextSecondaryLight,
        scrim = Color(0xFF090B10).copy(alpha = 0.36f),
    )
}

val LocalFluentGlassPalette = staticCompositionLocalOf { FluentGlassTokens.dark() }

object FluentGlassTheme {
    val colors: FluentGlassPalette
        @Composable
        @ReadOnlyComposable
        get() = LocalFluentGlassPalette.current
}

object SdmSeColorsFluentGlass {

    val LightDefault = lightColorScheme(
        primary = FluentGlassTokens.Cobalt,
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE0E7FF),
        onPrimaryContainer = Color(0xFF142157),
        inversePrimary = FluentGlassTokens.IceBlue,
        secondary = Color(0xFF0CA678),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFD3F9D8),
        onSecondaryContainer = Color(0xFF063826),
        tertiary = Color(0xFFD99B00),
        onTertiary = Color(0xFF1A1200),
        tertiaryContainer = Color(0xFFFFF3BF),
        onTertiaryContainer = Color(0xFF3B2800),
        background = FluentGlassTokens.CanvasLight,
        onBackground = FluentGlassTokens.TextPrimaryLight,
        surface = FluentGlassTokens.CanvasLight,
        onSurface = FluentGlassTokens.TextPrimaryLight,
        surfaceVariant = Color(0xFFE3E7EE),
        onSurfaceVariant = FluentGlassTokens.TextSecondaryLight,
        surfaceTint = FluentGlassTokens.Cobalt,
        inverseSurface = Color(0xFF1A1E28),
        inverseOnSurface = Color(0xFFF8F9FA),
        error = Color(0xFFE03131),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFE3E3),
        onErrorContainer = Color(0xFF5C0B0B),
        outline = Color(0xFF868E96),
        outlineVariant = Color(0xFFCED4DA),
        scrim = Color(0xFF090B10),
        surfaceDim = Color(0xFFE5E8EF),
        surfaceBright = Color(0xFFFFFFFF),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF7F9FC),
        surfaceContainer = Color(0xFFEEF1F6),
        surfaceContainerHigh = Color(0xFFE6EAF2),
        surfaceContainerHighest = Color(0xFFDDE2EC),
    )

    val DarkDefault = darkColorScheme(
        primary = FluentGlassTokens.IceBlue,
        onPrimary = Color(0xFF0B153D),
        primaryContainer = Color(0xFF283A7A),
        onPrimaryContainer = Color(0xFFDBE4FF),
        inversePrimary = FluentGlassTokens.Cobalt,
        secondary = FluentGlassTokens.Mint,
        onSecondary = Color(0xFF042E22),
        secondaryContainer = Color(0xFF0E4D3B),
        onSecondaryContainer = Color(0xFFC3FAE8),
        tertiary = FluentGlassTokens.Amber,
        onTertiary = Color(0xFF2B1D00),
        tertiaryContainer = Color(0xFF523900),
        onTertiaryContainer = Color(0xFFFFF3BF),
        background = FluentGlassTokens.CanvasDark,
        onBackground = FluentGlassTokens.TextPrimaryDark,
        surface = FluentGlassTokens.CanvasDark,
        onSurface = FluentGlassTokens.TextPrimaryDark,
        surfaceVariant = Color(0xFF1A1F2B),
        onSurfaceVariant = FluentGlassTokens.TextSecondaryDark,
        surfaceTint = FluentGlassTokens.IceBlue,
        inverseSurface = Color(0xFFF2F4F8),
        inverseOnSurface = Color(0xFF121417),
        error = FluentGlassTokens.Crimson,
        onError = Color(0xFF450707),
        errorContainer = Color(0xFF6B1818),
        onErrorContainer = Color(0xFFFFD8D8),
        outline = Color(0xFF6C757D),
        outlineVariant = Color(0xFF2B3242),
        scrim = Color(0xFF000000),
        surfaceDim = Color(0xFF07090D),
        surfaceBright = Color(0xFF202634),
        surfaceContainerLowest = Color(0xFF06070B),
        surfaceContainerLow = Color(0xFF10131C),
        surfaceContainer = Color(0xFF151A25),
        surfaceContainerHigh = Color(0xFF1D2331),
        surfaceContainerHighest = Color(0xFF252C3D),
    )

    val LightMediumContrast = LightDefault.copy(
        primary = Color(0xFF3B5BDB),
        onSurfaceVariant = Color(0xFF343A40),
        outline = Color(0xFF5A626A),
    )

    val DarkMediumContrast = DarkDefault.copy(
        primary = Color(0xFF91A7FF),
        onSurface = Color(0xFFFFFFFF),
        onSurfaceVariant = Color(0xFFCED4DA),
        outline = Color(0xFF868E96),
    )

    val LightHighContrast = LightDefault.copy(
        primary = Color(0xFF2B4ACB),
        onBackground = Color(0xFF000000),
        onSurface = Color(0xFF000000),
        onSurfaceVariant = Color(0xFF212529),
        outline = Color(0xFF343A40),
    )

    val DarkHighContrast = DarkDefault.copy(
        primary = Color(0xFFBAC8FF),
        background = FluentGlassTokens.CanvasOled,
        surface = FluentGlassTokens.CanvasOled,
        onBackground = Color(0xFFFFFFFF),
        onSurface = Color(0xFFFFFFFF),
        onSurfaceVariant = Color(0xFFE9ECEF),
        outline = Color(0xFFADB5BD),
    )

    fun lightScheme(style: ThemeStyle): ColorScheme = when (style) {
        ThemeStyle.MEDIUM_CONTRAST -> LightMediumContrast
        ThemeStyle.HIGH_CONTRAST -> LightHighContrast
        else -> LightDefault
    }

    fun darkScheme(style: ThemeStyle): ColorScheme = when (style) {
        ThemeStyle.MEDIUM_CONTRAST -> DarkMediumContrast
        ThemeStyle.HIGH_CONTRAST -> DarkHighContrast
        else -> DarkDefault
    }
}

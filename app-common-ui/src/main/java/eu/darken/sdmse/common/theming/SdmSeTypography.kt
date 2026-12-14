package eu.darken.sdmse.common.theming

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private fun TextStyle.withTabularFigures(): TextStyle = copy(fontFeatureSettings = "tnum")

private val BaseTypography = Typography()

val SdmSeTypography = Typography(
    displayLarge = BaseTypography.displayLarge.withTabularFigures(),
    displayMedium = BaseTypography.displayMedium.withTabularFigures(),
    displaySmall = BaseTypography.displaySmall.withTabularFigures(),
    headlineLarge = BaseTypography.headlineLarge.withTabularFigures(),
    headlineMedium = BaseTypography.headlineMedium.withTabularFigures(),
    headlineSmall = BaseTypography.headlineSmall.withTabularFigures(),
    titleLarge = BaseTypography.titleLarge.withTabularFigures(),
    titleMedium = BaseTypography.titleMedium.withTabularFigures(),
    titleSmall = BaseTypography.titleSmall.withTabularFigures(),
    bodyLarge = BaseTypography.bodyLarge,
    bodyMedium = BaseTypography.bodyMedium,
    bodySmall = BaseTypography.bodySmall,
    labelLarge = BaseTypography.labelLarge.withTabularFigures(),
    labelMedium = BaseTypography.labelMedium.withTabularFigures(),
    labelSmall = BaseTypography.labelSmall.withTabularFigures(),
)

/**
 * Specialized Fluent Glass typographic roles for telemetry, byte sizes, package names, and paths.
 */
object FluentTypography {
    val numericHero: TextStyle = TextStyle(
        fontSize = 34.sp,
        lineHeight = 40.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.5).sp,
        fontFeatureSettings = "tnum",
    )

    val numericMetric: TextStyle = TextStyle(
        fontSize = 18.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum",
    )

    val numericLabel: TextStyle = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium,
        fontFeatureSettings = "tnum",
    )

    val monoPackage: TextStyle = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal,
    )

    val monoPath: TextStyle = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = 11.sp,
        lineHeight = 15.sp,
        fontWeight = FontWeight.Normal,
    )
}

package eu.darken.sdmse.common.theming

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Glassmorphism surface hierarchy levels for Zero Clean:
 * - [SUBTLE]: Lightweight translucent tint for dense scrolling list items (60/120fps safe).
 * - [LAYER_1_CARD]: Primary glass cards with 16-24dp blur token, translucent fill, and 1dp specular border.
 * - [LAYER_2_ELEVATED]: Floating nav bars, modals, bottom sheets, and FABs with 28-32dp blur token and ambient shadow.
 */
enum class GlassLayer {
    SUBTLE,
    LAYER_1_CARD,
    LAYER_2_ELEVATED,
}

/**
 * Applies Fluent Glass styling (translucent fill, directional 1dp specular gradient border,
 * and optional ambient elevation / pre-Android 12 solid-alpha fallback).
 *
 * Note: For scrolling `LazyColumn` / `LazyVerticalGrid` items, keep [useBlurFallback] = false
 * (lightweight translucent tint + specular border) so 60/120fps scrolling never drops frames.
 */
fun Modifier.fluentGlass(
    shape: Shape = RoundedCornerShape(20.dp),
    layer: GlassLayer = GlassLayer.LAYER_1_CARD,
    containerColor: Color? = null,
    borderWidth: Dp = 1.dp,
    useBlurFallback: Boolean = false,
): Modifier = composed {
    val palette = FluentGlassTheme.colors
    val supportsRenderEffect = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    val fillColor = containerColor ?: when (layer) {
        GlassLayer.SUBTLE -> palette.subtleFill
        GlassLayer.LAYER_1_CARD -> if (supportsRenderEffect || !useBlurFallback) {
            palette.layer1Fill
        } else {
            palette.layer1FillFallback
        }
        GlassLayer.LAYER_2_ELEVATED -> if (supportsRenderEffect || !useBlurFallback) {
            palette.layer2Fill
        } else {
            palette.layer2FillFallback
        }
    }

    val specularBrush = Brush.linearGradient(
        colors = listOf(
            palette.specularBorderTopLeft,
            palette.specularBorderBottomRight,
        ),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )

    val elevationModifier = if (layer == GlassLayer.LAYER_2_ELEVATED) {
        Modifier.shadow(
            elevation = if (palette.isDark) 16.dp else 12.dp,
            shape = shape,
            ambientColor = Color.Black.copy(alpha = if (palette.isDark) 0.55f else 0.16f),
            spotColor = palette.accentCobalt.copy(alpha = if (palette.isDark) 0.18f else 0.10f),
        )
    } else {
        Modifier
    }

    this
        .then(elevationModifier)
        .clip(shape)
        .background(color = fillColor, shape = shape)
        .border(width = borderWidth, brush = specularBrush, shape = shape)
}

/**
 * Applies hardware-accelerated RenderEffect blur on Android 12+ (API 31+) to backdrop/ambient
 * layers. Gracefully becomes a no-op on older Android versions.
 */
fun Modifier.fluentBlurBackdrop(
    blurRadius: Dp = 24.dp,
): Modifier = composed {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || blurRadius <= 0.dp) {
        return@composed this
    }
    val radiusPx = with(LocalDensity.current) { blurRadius.toPx() }
    this.graphicsLayer {
        renderEffect = RenderEffect.createBlurEffect(
            radiusPx,
            radiusPx,
            Shader.TileMode.CLAMP,
        ).asComposeRenderEffect()
    }
}

/**
 * Layer 0 ambient canvas: deep obsidian (#090B10), OLED (#000000), or soft alabaster (#F2F4F8)
 * with subtle radial cobalt & emerald ambient glow behind hero elements so frosted glass layers
 * have depth to refract.
 */
@Composable
fun FluentGlassCanvas(
    modifier: Modifier = Modifier,
    showAmbientGlow: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val palette = FluentGlassTheme.colors
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(palette.canvas),
    ) {
        if (showAmbientGlow) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .fluentBlurBackdrop(blurRadius = 32.dp),
            ) {
                val width = size.width
                val height = size.height
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(palette.ambientGlowPrimary, Color.Transparent),
                        center = Offset(width * 0.22f, height * 0.14f),
                        radius = width * 0.72f,
                    ),
                    radius = width * 0.72f,
                    center = Offset(width * 0.22f, height * 0.14f),
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(palette.ambientGlowSecondary, Color.Transparent),
                        center = Offset(width * 0.85f, height * 0.48f),
                        radius = width * 0.60f,
                    ),
                    radius = width * 0.60f,
                    center = Offset(width * 0.85f, height * 0.48f),
                )
            }
        }
        content()
    }
}

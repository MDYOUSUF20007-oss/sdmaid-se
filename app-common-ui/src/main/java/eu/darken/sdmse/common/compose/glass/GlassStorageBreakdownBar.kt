package eu.darken.sdmse.common.compose.glass

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import eu.darken.sdmse.common.compose.preview.Preview2
import eu.darken.sdmse.common.compose.preview.PreviewWrapper
import eu.darken.sdmse.common.theming.FluentGlassTheme
import eu.darken.sdmse.common.theming.FluentTypography
import eu.darken.sdmse.common.theming.GlassLayer
import eu.darken.sdmse.common.theming.fluentGlass

@Immutable
data class StorageBreakdownSegment(
    val label: String,
    val sizeText: String,
    val fraction: Float,
    val color: Color,
)

/**
 * Segmented, glowing horizontal storage bar (Apps, Media, Cache/Junk, System, Free)
 * with animated segment widths and tabular-numeral legend chips.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GlassStorageBreakdownBar(
    segments: List<StorageBreakdownSegment>,
    modifier: Modifier = Modifier,
    showLegend: Boolean = true,
) {
    val palette = FluentGlassTheme.colors
    val safeSegments = segments.filter { it.fraction > 0f }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .fluentGlass(
                    shape = RoundedCornerShape(999.dp),
                    layer = GlassLayer.SUBTLE,
                    borderWidth = 0.75.dp,
                )
                .padding(2.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            safeSegments.forEach { segment ->
                val animatedWeight by animateFloatAsState(
                    targetValue = segment.fraction.coerceIn(0.02f, 1f),
                    animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
                    label = "segmentWeight_${segment.label}",
                )
                Box(
                    modifier = Modifier
                        .weight(animatedWeight)
                        .fillMaxHeight()
                        .shadow(
                            elevation = 4.dp,
                            shape = RoundedCornerShape(999.dp),
                            ambientColor = segment.color.copy(alpha = 0.6f),
                            spotColor = segment.color.copy(alpha = 0.7f),
                        )
                        .clip(RoundedCornerShape(999.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    segment.color.copy(alpha = 0.95f),
                                    segment.color.copy(alpha = 0.72f),
                                ),
                            ),
                        ),
                )
            }
        }

        if (showLegend && safeSegments.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                safeSegments.forEach { segment ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(segment.color),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${segment.label} ",
                            style = FluentTypography.numericLabel,
                            color = palette.secondaryText,
                        )
                        Text(
                            text = segment.sizeText,
                            style = FluentTypography.numericLabel,
                            color = palette.primaryText,
                        )
                    }
                }
            }
        }
    }
}

@Preview2
@Composable
private fun GlassStorageBreakdownBarPreview() {
    PreviewWrapper {
        val palette = FluentGlassTheme.colors
        GlassStorageBreakdownBar(
            modifier = Modifier.padding(16.dp),
            segments = listOf(
                StorageBreakdownSegment("Apps", "42.1 GB", 0.36f, palette.accentCobalt),
                StorageBreakdownSegment("Media", "28.4 GB", 0.24f, palette.accentEmerald),
                StorageBreakdownSegment("Junk", "2.48 GB", 0.06f, palette.accentAmber),
                StorageBreakdownSegment("System", "18.0 GB", 0.16f, palette.secondaryText),
                StorageBreakdownSegment("Free", "37.0 GB", 0.18f, palette.subtleFill),
            ),
        )
    }
}

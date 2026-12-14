package eu.darken.sdmse.common.compose.glass

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.ContentCopy
import androidx.compose.material.icons.twotone.ExpandLess
import androidx.compose.material.icons.twotone.ExpandMore
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import eu.darken.sdmse.common.theming.FluentGlassTheme
import eu.darken.sdmse.common.theming.FluentTypography
import eu.darken.sdmse.common.theming.GlassLayer
import eu.darken.sdmse.common.theming.fluentGlass

enum class GlassClusterConfidence {
    SAFE_TO_REMOVE,
    REVIEW,
}

/**
 * Expandable Fluent Glass cluster item for tool result lists (CorpseFinder, SystemCleaner, Deduplicator).
 *
 * Uses lightweight translucent tint ([GlassLayer.SUBTLE] / [GlassLayer.LAYER_1_CARD] without
 * heavy per-item RenderEffect) so 60/120fps scrolling in LazyColumn never drops frames.
 */
@Composable
fun GlassFileClusterItem(
    title: String,
    sizeText: String,
    itemCountText: String,
    confidence: GlassClusterConfidence,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    packageName: String? = null,
    path: String? = null,
    lastModifiedText: String? = null,
    checked: Boolean? = null,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onCopyPath: ((String) -> Unit)? = null,
    safeLabel: String = "Safe to remove",
    reviewLabel: String = "Review",
    expandedContent: (@Composable () -> Unit)? = null,
) {
    val palette = FluentGlassTheme.colors
    val confidenceColor = when (confidence) {
        GlassClusterConfidence.SAFE_TO_REMOVE -> palette.accentEmerald
        GlassClusterConfidence.REVIEW -> palette.accentAmber
    }
    val confidenceText = when (confidence) {
        GlassClusterConfidence.SAFE_TO_REMOVE -> safeLabel
        GlassClusterConfidence.REVIEW -> reviewLabel
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .fluentGlass(
                shape = RoundedCornerShape(18.dp),
                layer = GlassLayer.LAYER_1_CARD,
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(minHeight = 56.dp)
                .clickable(role = Role.Button, onClick = onToggleExpand)
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (checked != null && onCheckedChange != null) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = onCheckedChange,
                    modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp),
                    colors = CheckboxDefaults.colors(
                        checkedColor = palette.accentCobalt,
                        uncheckedColor = palette.secondaryText,
                    ),
                )
            } else if (icon != null) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(palette.accentCobalt.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = palette.accentCobalt,
                        modifier = Modifier.size(20.dp),
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.primaryText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(confidenceColor.copy(alpha = 0.15f))
                            .padding(horizontal = 7.dp, vertical = 2.dp),
                    ) {
                        Text(
                            text = confidenceText,
                            style = FluentTypography.numericLabel,
                            color = confidenceColor,
                            maxLines = 1,
                        )
                    }
                }

                if (packageName != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = packageName,
                        style = FluentTypography.monoPackage,
                        color = palette.secondaryText,
                        maxLines = 1,
                        overflow = TextOverflow.MiddleEllipsis,
                    )
                }

                if (path != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = path,
                            style = FluentTypography.monoPath,
                            color = palette.secondaryText,
                            maxLines = 1,
                            overflow = TextOverflow.MiddleEllipsis,
                            modifier = Modifier.weight(1f),
                        )
                        if (onCopyPath != null) {
                            IconButton(
                                onClick = { onCopyPath(path) },
                                modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.TwoTone.ContentCopy,
                                    contentDescription = null,
                                    tint = palette.secondaryText,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = sizeText,
                    style = FluentTypography.numericMetric,
                    color = palette.primaryText,
                )
                Text(
                    text = lastModifiedText ?: itemCountText,
                    style = FluentTypography.numericLabel,
                    color = palette.secondaryText,
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Icon(
                imageVector = if (expanded) Icons.TwoTone.ExpandLess else Icons.TwoTone.ExpandMore,
                contentDescription = null,
                tint = palette.secondaryText,
                modifier = Modifier.size(20.dp),
            )
        }

        AnimatedVisibility(visible = expanded && expandedContent != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 14.dp, end = 14.dp, bottom = 12.dp),
            ) {
                expandedContent?.invoke()
            }
        }
    }
}

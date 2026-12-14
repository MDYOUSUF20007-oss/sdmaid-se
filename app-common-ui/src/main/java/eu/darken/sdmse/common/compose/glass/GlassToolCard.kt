package eu.darken.sdmse.common.compose.glass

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import eu.darken.sdmse.common.theming.FluentGlassTheme
import eu.darken.sdmse.common.theming.FluentTypography
import eu.darken.sdmse.common.theming.GlassLayer
import eu.darken.sdmse.common.theming.fluentGlass

/**
 * Compact 2-column Fluent Glass tool card for the Quick-Access Tool Grid and tool overviews.
 *
 * Features a vector icon inside a softly tinted glass squircle, tool title, last scan result
 * badge (`412 MB found` or `Clean`), and an optional Quick Scan inclusion toggle.
 */
@Composable
fun GlassToolCard(
    title: String,
    icon: ImageVector,
    statusBadge: String,
    modifier: Modifier = Modifier,
    accentColor: Color = FluentGlassTheme.colors.accentCobalt,
    isClean: Boolean = false,
    includeInQuickScan: Boolean? = null,
    onQuickScanToggle: ((Boolean) -> Unit)? = null,
    onClick: () -> Unit,
) {
    val palette = FluentGlassTheme.colors
    val badgeColor = if (isClean) palette.accentEmerald else accentColor

    Column(
        modifier = modifier
            .fillMaxWidth()
            .sizeIn(minHeight = 48.dp)
            .fluentGlass(
                shape = RoundedCornerShape(20.dp),
                layer = GlassLayer.LAYER_1_CARD,
            )
            .clickable(role = Role.Button, onClick = onClick)
            .padding(14.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accentColor.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp),
                )
            }

            if (includeInQuickScan != null && onQuickScanToggle != null) {
                Checkbox(
                    checked = includeInQuickScan,
                    onCheckedChange = onQuickScanToggle,
                    modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp),
                    colors = CheckboxDefaults.colors(
                        checkedColor = palette.accentCobalt,
                        uncheckedColor = palette.secondaryText,
                    ),
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = palette.primaryText,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(badgeColor.copy(alpha = 0.14f))
                .padding(horizontal = 8.dp, vertical = 3.dp),
        ) {
            Text(
                text = statusBadge,
                style = FluentTypography.numericLabel,
                color = badgeColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

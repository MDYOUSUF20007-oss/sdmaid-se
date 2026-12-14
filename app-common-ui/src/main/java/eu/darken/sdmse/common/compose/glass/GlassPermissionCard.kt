package eu.darken.sdmse.common.compose.glass

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.twotone.CheckCircle
import androidx.compose.material.icons.twotone.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import eu.darken.sdmse.common.theming.FluentGlassTheme
import eu.darken.sdmse.common.theming.FluentTypography
import eu.darken.sdmse.common.theming.GlassLayer
import eu.darken.sdmse.common.theming.fluentGlass

/**
 * Guided, visual Fluent Glass permission checklist card for Setup & Onboarding.
 * Displays a `Granted` (mint) or `Action Needed` (amber) glass pill, a concise one-sentence
 * explanation, and an optional action button with a minimum 48dp touch target.
 */
@Composable
fun GlassPermissionCard(
    title: String,
    description: String,
    icon: ImageVector,
    isGranted: Boolean,
    modifier: Modifier = Modifier,
    grantedLabel: String = "Granted",
    actionNeededLabel: String = "Action Needed",
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    val palette = FluentGlassTheme.colors
    val statusColor = if (isGranted) palette.accentEmerald else palette.accentAmber
    val statusLabel = if (isGranted) grantedLabel else actionNeededLabel

    Column(
        modifier = modifier
            .fillMaxWidth()
            .fluentGlass(
                shape = RoundedCornerShape(20.dp),
                layer = GlassLayer.LAYER_1_CARD,
            )
            .padding(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(statusColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = statusColor,
                    modifier = Modifier.size(22.dp),
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.primaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(statusColor.copy(alpha = 0.16f))
                    .padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(
                    imageVector = if (isGranted) Icons.TwoTone.CheckCircle else Icons.TwoTone.WarningAmber,
                    contentDescription = null,
                    tint = statusColor,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = statusLabel,
                    style = FluentTypography.numericLabel,
                    color = statusColor,
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = palette.secondaryText,
        )

        if (!isGranted && actionLabel != null && onAction != null) {
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                Button(
                    onClick = onAction,
                    modifier = Modifier.sizeIn(minHeight = 48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = palette.accentCobalt,
                        contentColor = palette.primaryText,
                    ),
                ) {
                    Text(text = actionLabel)
                }
            }
        }
    }
}

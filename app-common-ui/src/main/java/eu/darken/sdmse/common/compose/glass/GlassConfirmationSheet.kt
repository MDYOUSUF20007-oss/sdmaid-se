package eu.darken.sdmse.common.compose.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.DeleteForever
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import eu.darken.sdmse.common.theming.FluentGlassTheme
import eu.darken.sdmse.common.theming.FluentTypography
import eu.darken.sdmse.common.theming.GlassLayer
import eu.darken.sdmse.common.theming.fluentGlass

/**
 * Frosted confirmation bottom sheet for destructive actions.
 * Displays exact item count and total MB/GB in tabular numerals, with a soft crimson
 * destructive action and an optional secondary inspection action (e.g. "Show details").
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlassConfirmationSheet(
    title: String,
    message: String,
    confirmLabel: String,
    cancelLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    itemCountText: String? = null,
    totalSizeText: String? = null,
    neutralLabel: String? = null,
    onNeutral: (() -> Unit)? = null,
    icon: ImageVector = Icons.TwoTone.DeleteForever,
    isDestructive: Boolean = true,
) {
    val palette = FluentGlassTheme.colors
    val accent = if (isDestructive) palette.accentCrimson else palette.accentCobalt
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.Transparent,
        dragHandle = null,
        scrimColor = palette.scrim,
    ) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .navigationBarsPadding()
                .fluentGlass(
                    shape = RoundedCornerShape(28.dp),
                    layer = GlassLayer.LAYER_2_ELEVATED,
                )
                .padding(20.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(accent.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(24.dp),
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.primaryText,
                    )
                    if (itemCountText != null || totalSizeText != null) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (itemCountText != null) {
                                Text(
                                    text = itemCountText,
                                    style = FluentTypography.numericLabel,
                                    color = palette.secondaryText,
                                )
                            }
                            if (totalSizeText != null) {
                                Text(
                                    text = totalSizeText,
                                    style = FluentTypography.numericLabel,
                                    color = accent,
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.secondaryText,
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (neutralLabel != null && onNeutral != null) {
                    TextButton(
                        onClick = onNeutral,
                        modifier = Modifier.sizeIn(minHeight = 48.dp),
                    ) {
                        Text(text = neutralLabel, color = palette.accentIceBlue)
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.sizeIn(minHeight = 48.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text(text = cancelLabel, color = palette.primaryText)
                }
                Button(
                    onClick = onConfirm,
                    modifier = Modifier.sizeIn(minHeight = 48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accent,
                        contentColor = Color.White,
                    ),
                ) {
                    Text(text = confirmLabel)
                }
            }
        }
    }
}

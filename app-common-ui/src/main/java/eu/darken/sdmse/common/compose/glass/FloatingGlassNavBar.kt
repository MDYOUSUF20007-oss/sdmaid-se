package eu.darken.sdmse.common.compose.glass

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import eu.darken.sdmse.common.theming.FluentGlassTheme
import eu.darken.sdmse.common.theming.GlassLayer
import eu.darken.sdmse.common.theming.fluentGlass

@Immutable
data class GlassNavDestination<T>(
    val id: T,
    val label: String,
    val icon: ImageVector,
)

/**
 * Floating pill-shaped Glass Bottom Navigation Bar for compact (phone) layouts.
 * Hovers 16dp above the system navigation bar with Layer 2 elevated frosted glass.
 */
@Composable
fun <T> FloatingGlassNavBar(
    destinations: List<GlassNavDestination<T>>,
    selectedId: T,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = FluentGlassTheme.colors

    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fluentGlass(
                    shape = RoundedCornerShape(999.dp),
                    layer = GlassLayer.LAYER_2_ELEVATED,
                )
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            destinations.forEach { dest ->
                val isSelected = dest.id == selectedId
                val pillColor by animateColorAsState(
                    targetValue = if (isSelected) palette.accentCobalt.copy(alpha = 0.22f) else Color.Transparent,
                    label = "navPillColor",
                )
                val contentColor by animateColorAsState(
                    targetValue = if (isSelected) palette.accentIceBlue else palette.secondaryText,
                    label = "navContentColor",
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(pillColor)
                        .semantics { selected = isSelected }
                        .clickable(role = Role.Tab) { onSelect(dest.id) }
                        .padding(horizontal = 6.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = dest.icon,
                        contentDescription = dest.label,
                        tint = contentColor,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = dest.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = contentColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

/**
 * Translucent Glass Navigation Rail for Medium / Expanded (Tablets & Foldables) layouts.
 */
@Composable
fun <T> GlassNavigationRail(
    destinations: List<GlassNavDestination<T>>,
    selectedId: T,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = FluentGlassTheme.colors

    Column(
        modifier = modifier
            .fillMaxHeight()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(start = 12.dp, top = 12.dp, bottom = 12.dp)
            .width(84.dp)
            .fluentGlass(
                shape = RoundedCornerShape(24.dp),
                layer = GlassLayer.LAYER_2_ELEVATED,
            )
            .padding(vertical = 14.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        destinations.forEach { dest ->
            val isSelected = dest.id == selectedId
            val pillColor by animateColorAsState(
                targetValue = if (isSelected) palette.accentCobalt.copy(alpha = 0.22f) else Color.Transparent,
                label = "railPillColor",
            )
            val contentColor by animateColorAsState(
                targetValue = if (isSelected) palette.accentIceBlue else palette.secondaryText,
                label = "railContentColor",
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .sizeIn(minWidth = 48.dp, minHeight = 56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(pillColor)
                    .semantics { selected = isSelected }
                    .clickable(role = Role.Tab) { onSelect(dest.id) }
                    .padding(vertical = 8.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Icon(
                    imageVector = dest.icon,
                    contentDescription = dest.label,
                    tint = contentColor,
                    modifier = Modifier.size(22.dp),
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = dest.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = contentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

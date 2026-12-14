package eu.darken.sdmse.main.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Build
import androidx.compose.material.icons.twotone.Dashboard
import androidx.compose.material.icons.twotone.Schedule
import androidx.compose.material.icons.twotone.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import eu.darken.sdmse.common.compose.glass.FloatingGlassNavBar
import eu.darken.sdmse.common.compose.glass.GlassNavDestination
import eu.darken.sdmse.common.compose.glass.GlassNavigationRail
import eu.darken.sdmse.common.theming.FluentGlassCanvas

enum class ZeroCleanTab {
    DASHBOARD,
    TOOLS,
    SCHEDULER,
    SETTINGS,
}

/**
 * Adaptive Fluent Glass navigation shell:
 * - Compact (< 600dp): Floating pill-shaped [FloatingGlassNavBar] hovering 16dp above system nav bar.
 * - Medium / Expanded (>= 600dp): Translucent [GlassNavigationRail] for tablet & foldable two-pane layouts.
 */
@Composable
fun FluentNavigationShell(
    selectedTab: ZeroCleanTab,
    onSelectTab: (ZeroCleanTab) -> Unit,
    modifier: Modifier = Modifier,
    destinations: List<GlassNavDestination<ZeroCleanTab>> = listOf(
        GlassNavDestination(ZeroCleanTab.DASHBOARD, "Dashboard", Icons.TwoTone.Dashboard),
        GlassNavDestination(ZeroCleanTab.TOOLS, "Tools", Icons.TwoTone.Build),
        GlassNavDestination(ZeroCleanTab.SCHEDULER, "Scheduler", Icons.TwoTone.Schedule),
        GlassNavDestination(ZeroCleanTab.SETTINGS, "Settings", Icons.TwoTone.Settings),
    ),
    content: @Composable (isExpandedLayout: Boolean) -> Unit,
) {
    FluentGlassCanvas(modifier = modifier) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isExpanded = maxWidth >= 600.dp
            if (isExpanded) {
                Row(modifier = Modifier.fillMaxSize()) {
                    GlassNavigationRail(
                        destinations = destinations,
                        selectedId = selectedTab,
                        onSelect = onSelectTab,
                    )
                    Box(modifier = Modifier.weight(1f)) {
                        content(true)
                    }
                }
            } else {
                Box(modifier = Modifier.fillMaxSize()) {
                    content(false)
                    FloatingGlassNavBar(
                        destinations = destinations,
                        selectedId = selectedTab,
                        onSelect = onSelectTab,
                        modifier = Modifier.align(Alignment.BottomCenter),
                    )
                }
            }
        }
    }
}

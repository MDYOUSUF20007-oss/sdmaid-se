package eu.darken.sdmse.common.compose.layout

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.twotone.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import eu.darken.sdmse.common.R as CommonR
import eu.darken.sdmse.common.compose.preview.Preview2
import eu.darken.sdmse.common.compose.preview.PreviewWrapper
import eu.darken.sdmse.common.theming.FluentGlassTheme

@Composable
fun SdmTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    isScrolled: Boolean = false,
    onNavigateUp: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val palette = FluentGlassTheme.colors
    val backdropColor by animateColorAsState(
        targetValue = if (isScrolled) palette.layer2Fill else Color.Transparent,
        label = "topAppBarBackdrop",
    )

    TopAppBar(
        modifier = modifier.background(backdropColor),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent,
            titleContentColor = palette.primaryText,
            navigationIconContentColor = palette.primaryText,
            actionIconContentColor = palette.primaryText,
        ),
        title = {
            Column {
                Text(title)
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.secondaryText,
                    )
                }
            }
        },
        navigationIcon = {
            if (onNavigateUp != null) {
                SdmTooltipIconButton(
                    icon = Icons.AutoMirrored.TwoTone.ArrowBack,
                    label = stringResource(CommonR.string.general_navigate_up_action),
                    onClick = onNavigateUp,
                )
            }
        },
        actions = actions,
    )
}

@Preview2
@Composable
private fun SdmTopAppBarPreview() {
    PreviewWrapper {
        SdmTopAppBar(
            title = "AppCleaner",
            subtitle = "12 apps scanned",
            onNavigateUp = {},
        )
    }
}

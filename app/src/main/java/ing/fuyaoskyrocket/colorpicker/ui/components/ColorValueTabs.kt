package ing.fuyaoskyrocket.colorpicker.ui.components

import androidx.annotation.StringRes
import ing.fuyaoskyrocket.ui.FuyaoTabs
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Tab
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import ing.fuyaoskyrocket.colorpicker.R
import ing.fuyaoskyrocket.colorpicker.domain.model.SampledColor

internal enum class ColorValueTab(@StringRes val labelResource: Int) {
    SRGB(R.string.color_tab_srgb),
    DISPLAY_P3(R.string.color_tab_display_p3),
    BT2020(R.string.color_tab_bt2020),
    A98_RGB(R.string.color_tab_a98_rgb),
    CIE(R.string.color_tab_cie),
    OKLAB(R.string.color_tab_oklab),
    XYZ(R.string.color_tab_xyz),
    CSS(R.string.color_tab_css),
    RAL(R.string.color_tab_ral),
}

/** The labels and the horizontal pager share the same page index. */
@Composable
internal fun ColorValueTabRow(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    FuyaoTabs(ColorValueTab.entries.map { stringResource(it.labelResource) },
        selectedTabIndex, onTabSelected, modifier)
}

/** Fixed-height values for the selected color-space tab. */
@Composable
internal fun ColorValueContent(
    selectedTabIndex: Int,
    sampledColor: SampledColor?,
    modifier: Modifier = Modifier,
) {
    val selectedTab = ColorValueTab.entries.getOrElse(selectedTabIndex) {
        ColorValueTab.SRGB
    }
    Box(modifier.fillMaxWidth()) {
        when (selectedTab) {
            ColorValueTab.SRGB -> SrgbContent(sampledColor)
            ColorValueTab.DISPLAY_P3 -> DisplayP3Content(sampledColor)
            ColorValueTab.BT2020 -> Bt2020Content(sampledColor)
            ColorValueTab.A98_RGB -> A98RgbContent(sampledColor)
            ColorValueTab.CIE -> CieContent(sampledColor)
            ColorValueTab.OKLAB -> OkColorContent(sampledColor)
            ColorValueTab.XYZ -> XyzContent(sampledColor)
            ColorValueTab.CSS -> CssNamedColorContent(sampledColor)
            ColorValueTab.RAL -> RalValueContent(sampledColor)
        }
    }
}

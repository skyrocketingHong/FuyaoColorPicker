package ing.fuyaoskyrocket.colorpicker.ui.screen

import androidx.compose.material3.windowsizeclass.WindowHeightSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.unit.Dp
import androidx.window.layout.FoldingFeature
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoDimensions
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoSpacing

/** Canonical Material 3 layout used by the picker workspace. */
internal enum class PickerLayoutMode {
    SINGLE_PANE,
    SUPPORTING_PANE,
    VERTICAL_FOLD,
    HORIZONTAL_FOLD,
}

/** Window-derived dimensions consumed by the screen's layout components. */
internal data class PickerLayoutSpec(
    val mode: PickerLayoutMode,
    val screenMargin: Dp,
    val paneGap: Dp,
    val supportingPaneWidth: Dp,
)

internal fun calculatePickerLayoutSpec(
    widthSizeClass: WindowWidthSizeClass,
    heightSizeClass: WindowHeightSizeClass,
    isLandscape: Boolean,
    foldingFeature: FoldingFeature?,
): PickerLayoutSpec {
    val separatingFold = foldingFeature?.takeIf {
        it.isSeparating || it.state == FoldingFeature.State.HALF_OPENED
    }
    val mode = when {
        separatingFold?.orientation == FoldingFeature.Orientation.VERTICAL ->
            PickerLayoutMode.VERTICAL_FOLD
        separatingFold?.orientation == FoldingFeature.Orientation.HORIZONTAL ->
            PickerLayoutMode.HORIZONTAL_FOLD
        widthSizeClass == WindowWidthSizeClass.Expanded ->
            PickerLayoutMode.SUPPORTING_PANE
        heightSizeClass == WindowHeightSizeClass.Compact ->
            PickerLayoutMode.SUPPORTING_PANE
        widthSizeClass == WindowWidthSizeClass.Medium && isLandscape ->
            PickerLayoutMode.SUPPORTING_PANE
        else -> PickerLayoutMode.SINGLE_PANE
    }

    return when (widthSizeClass) {
        WindowWidthSizeClass.Compact -> PickerLayoutSpec(
            mode = mode,
            screenMargin = FuyaoDimensions.compactScreenMargin,
            paneGap = FuyaoSpacing.compact,
            supportingPaneWidth = FuyaoDimensions.compactSupportingPaneWidth,
        )
        WindowWidthSizeClass.Medium -> PickerLayoutSpec(
            mode = mode,
            screenMargin = FuyaoDimensions.wideScreenMargin,
            paneGap = FuyaoSpacing.medium,
            supportingPaneWidth = FuyaoDimensions.mediumSupportingPaneWidth,
        )
        else -> PickerLayoutSpec(
            mode = mode,
            screenMargin = FuyaoDimensions.wideScreenMargin,
            paneGap = FuyaoSpacing.large,
            supportingPaneWidth = FuyaoDimensions.expandedSupportingPaneWidth,
        )
    }
}

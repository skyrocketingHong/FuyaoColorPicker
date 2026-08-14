package ing.fuyaoskyrocket.colorpicker.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.window.layout.FoldingFeature
import ing.fuyaoskyrocket.colorpicker.presentation.ColorPickerViewModel
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoDimensions

/** Places image and controls on opposite sides of the physical vertical hinge. */
@Composable
internal fun VerticalFoldContent(
    vm: ColorPickerViewModel,
    layoutSpec: PickerLayoutSpec,
    foldingFeature: FoldingFeature,
    onShowPhotoInfo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    MeasuredWindowBox(modifier = modifier) { contentBounds ->
        val leftPaneWidthPx = contentBounds?.let {
            foldingFeature.bounds.left - it.left
        }
        val hingeWidthPx = foldingFeature.bounds.width().toFloat()
        val validFold = contentBounds != null && leftPaneWidthPx != null &&
            leftPaneWidthPx > 0f && foldingFeature.bounds.right < contentBounds.right

        if (!validFold) {
            SupportingPaneContent(
                vm = vm,
                layoutSpec = layoutSpec,
                onShowPhotoInfo = onShowPhotoInfo,
                modifier = Modifier.fillMaxSize(),
            )
            return@MeasuredWindowBox
        }

        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .width(with(density) { leftPaneWidthPx.toDp() })
                    .fillMaxHeight()
                    .padding(
                        start = layoutSpec.screenMargin,
                        end = layoutSpec.paneGap / 2,
                    ),
            ) {
                PhotoViewportArea(vm = vm, modifier = Modifier.fillMaxSize())
            }
            Spacer(modifier = Modifier.width(with(density) { hingeWidthPx.toDp() }))
            PickerResultPanel(
                vm = vm,
                onShowPhotoInfo = onShowPhotoInfo,
                expandColorValues = true,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(
                        start = layoutSpec.paneGap / 2,
                        end = layoutSpec.screenMargin,
                    ),
            )
        }
    }
}

/** Places the image above and controls below a physical tabletop hinge. */
@Composable
internal fun HorizontalFoldContent(
    vm: ColorPickerViewModel,
    layoutSpec: PickerLayoutSpec,
    foldingFeature: FoldingFeature,
    onShowPhotoInfo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    MeasuredWindowBox(modifier = modifier) { contentBounds ->
        val topPaneHeightPx = contentBounds?.let {
            foldingFeature.bounds.top - it.top
        }
        val hingeHeightPx = foldingFeature.bounds.height().toFloat()
        val validFold = contentBounds != null && topPaneHeightPx != null &&
            topPaneHeightPx > 0f && foldingFeature.bounds.bottom < contentBounds.bottom

        if (!validFold) {
            SinglePaneContent(
                vm = vm,
                layoutSpec = layoutSpec,
                onShowPhotoInfo = onShowPhotoInfo,
                modifier = Modifier.fillMaxSize(),
            )
            return@MeasuredWindowBox
        }

        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .height(with(density) { topPaneHeightPx.toDp() })
                    .fillMaxWidth()
                    .padding(
                        start = layoutSpec.screenMargin,
                        end = layoutSpec.screenMargin,
                        bottom = layoutSpec.paneGap / 2,
                    ),
            ) {
                PhotoViewportArea(vm = vm, modifier = Modifier.fillMaxSize())
            }
            Spacer(modifier = Modifier.height(with(density) { hingeHeightPx.toDp() }))
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(
                        start = layoutSpec.screenMargin,
                        end = layoutSpec.screenMargin,
                        top = layoutSpec.paneGap / 2,
                    ),
                contentAlignment = Alignment.TopCenter,
            ) {
                PickerResultPanel(
                    vm = vm,
                    onShowPhotoInfo = onShowPhotoInfo,
                    expandColorValues = true,
                    modifier = Modifier
                        .widthIn(max = FuyaoDimensions.maxSinglePaneWidth)
                        .fillMaxSize(),
                )
            }
        }
    }
}

/** Reports this layout's real window coordinates for hinge-safe pane placement. */
@Composable
private fun MeasuredWindowBox(
    modifier: Modifier,
    content: @Composable BoxScope.(Rect?) -> Unit,
) {
    var bounds by remember { mutableStateOf<Rect?>(null) }
    Box(
        modifier = modifier.onGloballyPositioned { coordinates ->
            val updatedBounds = coordinates.boundsInWindow()
            if (updatedBounds != bounds) bounds = updatedBounds
        },
        content = { content(bounds) },
    )
}

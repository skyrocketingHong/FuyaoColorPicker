package ing.fuyaoskyrocket.colorpicker.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.window.layout.FoldingFeature
import ing.fuyaoskyrocket.colorpicker.presentation.ColorPickerViewModel
import ing.fuyaoskyrocket.colorpicker.ui.components.ColorResultPanel
import ing.fuyaoskyrocket.colorpicker.ui.photo.EmptyImagePanel
import ing.fuyaoskyrocket.colorpicker.ui.photo.SampleImagePanel
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoDimensions

/** Primary image workspace shared by every adaptive layout. */
@Composable
internal fun PhotoViewportArea(
    vm: ColorPickerViewModel,
    modifier: Modifier = Modifier,
) {
    val bitmap = vm.bitmap
    if (bitmap == null) {
        EmptyImagePanel(modifier = modifier)
    } else {
        SampleImagePanel(
            bitmap = bitmap,
            sampledColor = vm.sampledColor,
            viewportTransform = vm.viewportTransform,
            onViewportTransformChange = vm::updateViewportTransform,
            onSampleAt = vm::sampleAt,
            modifier = modifier,
        )
    }
}

@Composable
internal fun AdaptivePickerContent(
    vm: ColorPickerViewModel,
    layoutSpec: PickerLayoutSpec,
    foldingFeature: FoldingFeature?,
    onShowPhotoInfo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (layoutSpec.mode) {
        PickerLayoutMode.SINGLE_PANE -> SinglePaneContent(
            vm = vm,
            layoutSpec = layoutSpec,
            onShowPhotoInfo = onShowPhotoInfo,
            modifier = modifier,
        )
        PickerLayoutMode.SUPPORTING_PANE -> SupportingPaneContent(
            vm = vm,
            layoutSpec = layoutSpec,
            onShowPhotoInfo = onShowPhotoInfo,
            modifier = modifier,
        )
        PickerLayoutMode.VERTICAL_FOLD -> VerticalFoldContent(
            vm = vm,
            layoutSpec = layoutSpec,
            foldingFeature = requireNotNull(foldingFeature),
            onShowPhotoInfo = onShowPhotoInfo,
            modifier = modifier,
        )
        PickerLayoutMode.HORIZONTAL_FOLD -> HorizontalFoldContent(
            vm = vm,
            layoutSpec = layoutSpec,
            foldingFeature = requireNotNull(foldingFeature),
            onShowPhotoInfo = onShowPhotoInfo,
            modifier = modifier,
        )
    }
}

/** Compact and tall-medium layout: image above a fixed result panel. */
@Composable
internal fun SinglePaneContent(
    vm: ColorPickerViewModel,
    layoutSpec: PickerLayoutSpec,
    onShowPhotoInfo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = FuyaoDimensions.maxSinglePaneWidth)
                .fillMaxSize()
                .padding(horizontal = layoutSpec.screenMargin),
        ) {
            PhotoViewportArea(
                vm = vm,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
            )
            Spacer(modifier = Modifier.height(layoutSpec.paneGap))
            PickerResultPanel(
                vm = vm,
                onShowPhotoInfo = onShowPhotoInfo,
                expandColorValues = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            )
        }
    }
}

/** Material 3 supporting-pane layout for landscape and expanded windows. */
@Composable
internal fun SupportingPaneContent(
    vm: ColorPickerViewModel,
    layoutSpec: PickerLayoutSpec,
    onShowPhotoInfo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.TopCenter) {
        Row(
            modifier = Modifier
                .widthIn(max = FuyaoDimensions.maxContentWidth)
                .fillMaxSize()
                .padding(horizontal = layoutSpec.screenMargin),
        ) {
            PhotoViewportArea(
                vm = vm,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
            Spacer(modifier = Modifier.width(layoutSpec.paneGap))
            PickerResultPanel(
                vm = vm,
                onShowPhotoInfo = onShowPhotoInfo,
                expandColorValues = true,
                modifier = Modifier
                    .width(layoutSpec.supportingPaneWidth)
                    .fillMaxHeight(),
            )
        }
    }
}

@Composable
internal fun PickerResultPanel(
    vm: ColorPickerViewModel,
    onShowPhotoInfo: () -> Unit,
    expandColorValues: Boolean = false,
    modifier: Modifier = Modifier,
) {
    ColorResultPanel(
        bitmap = vm.bitmap,
        sampledColor = vm.sampledColor,
        photoColorInfo = vm.photoColorInfo,
        hdrDisplayEnabled = vm.hdrDisplayEnabled,
        onShowPhotoInfo = onShowPhotoInfo,
        onHdrDisplayEnabledChange = vm::setHdrEnabled,
        expandColorValues = expandColorValues,
        modifier = modifier,
    )
}

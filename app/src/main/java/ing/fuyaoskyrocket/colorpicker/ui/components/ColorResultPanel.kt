package ing.fuyaoskyrocket.colorpicker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import ing.fuyaoskyrocket.ui.LocalAppMotionEnabled
import ing.fuyaoskyrocket.ui.app.LocalTabAnimation
import ing.fuyaoskyrocket.ui.component.*
import kotlinx.coroutines.launch
import ing.fuyaoskyrocket.ui.AppUiTheme
import android.graphics.Bitmap
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ing.fuyaoskyrocket.colorpicker.R
import ing.fuyaoskyrocket.colorpicker.domain.model.PhotoColorInfo
import ing.fuyaoskyrocket.colorpicker.domain.model.SampledColor
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoDimensions
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoSpacing

/** Theme-aware supporting panel for the magnifier, image controls, and color values. */
@Composable
internal fun ColorResultPanel(
    bitmap: Bitmap?,
    sampledColor: SampledColor?,
    photoColorInfo: PhotoColorInfo?,
    hdrDisplayEnabled: Boolean,
    onShowPhotoInfo: () -> Unit,
    onHdrDisplayEnabledChange: (Boolean) -> Unit,
    expandColorValues: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val pages = rememberPagerState { ColorValueTab.entries.size }
    val scope = rememberCoroutineScope()
    val motion = LocalAppMotionEnabled.current
    val animation = LocalTabAnimation.current
    val canToggleHdr = photoColorInfo?.hasGainmap == true
    val hdrStateDescription = when {
        !canToggleHdr -> stringResource(R.string.hdr_action_unavailable)
        hdrDisplayEnabled -> stringResource(R.string.hdr_action_on)
        else -> stringResource(R.string.hdr_action_off)
    }

    val radius = AppUiTheme.shapes.card.radius
    val bottom = if (expandColorValues) 0.dp else radius
    FuyaoSurface(
        modifier = modifier,
        shape = RoundedCornerShape(radius, radius, bottom, bottom),
        color = AppUiTheme.palette.surface,
    ) {
        Column(
            modifier = if (expandColorValues) {
                Modifier
                    .fillMaxSize()
                    .padding(
                        start = FuyaoSpacing.compact,
                        top = FuyaoSpacing.compact,
                        end = FuyaoSpacing.compact,
                    )
            } else {
                Modifier
                    .fillMaxWidth()
                    .padding(FuyaoSpacing.compact)
            },
        ) {
            ResultHeader(
                bitmap = bitmap,
                sampledColor = sampledColor,
                photoColorInfo = photoColorInfo,
                canToggleHdr = canToggleHdr,
                hdrDisplayEnabled = hdrDisplayEnabled,
                hdrStateDescription = hdrStateDescription,
                selectedTabIndex = pages.currentPage,
                onTabSelected = { target ->
                    scope.launch {
                        if (motion) pages.animateScrollToPage(target, animationSpec = animation.spec)
                        else pages.scrollToPage(target)
                    }
                },
                onShowPhotoInfo = onShowPhotoInfo,
                onHdrDisplayEnabledChange = onHdrDisplayEnabledChange,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(FuyaoSpacing.extraSmall))
            androidx.compose.foundation.layout.Box(Modifier.weight(1f).fillMaxWidth()) {
                FuyaoPager(pages, onSettled = {}) { index ->
                    // Keep the sampler and title fixed. Only the result viewport scrolls.
                    val clearance = WindowInsets.safeDrawing.asPaddingValues().calculateBottomPadding()
                    FuyaoPage(padding = PaddingValues(top = 8.dp, bottom = clearance + 12.dp)) {
                        ColorValueContent(index, sampledColor)
                    }
                }
            }
        }
    }
}

@Composable
private fun ResultHeader(
    bitmap: Bitmap?,
    sampledColor: SampledColor?,
    photoColorInfo: PhotoColorInfo?,
    canToggleHdr: Boolean,
    hdrDisplayEnabled: Boolean,
    hdrStateDescription: String,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    onShowPhotoInfo: () -> Unit,
    onHdrDisplayEnabledChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier) {
        val compact = maxWidth < 280.dp
        val magnifierSize = if (compact) {
            FuyaoDimensions.compactMagnifierSize
        } else {
            FuyaoDimensions.magnifierSize
        }
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(magnifierSize),
                horizontalArrangement = Arrangement.spacedBy(
                    if (compact) FuyaoSpacing.small else FuyaoSpacing.compact,
                ),
                verticalAlignment = Alignment.Top,
            ) {
                SamplingMagnifier(
                    bitmap = bitmap,
                    sampledColor = sampledColor,
                    contentDescription = stringResource(R.string.sampling_magnifier_description),
                    modifier = Modifier.size(magnifierSize),
                )
                SampleCoordinatesAndActions(
                    sampledColor = sampledColor,
                    photoColorInfo = photoColorInfo,
                    canToggleHdr = canToggleHdr,
                    hdrDisplayEnabled = hdrDisplayEnabled,
                    hdrStateDescription = hdrStateDescription,
                    onShowPhotoInfo = onShowPhotoInfo,
                    onHdrDisplayEnabledChange = onHdrDisplayEnabledChange,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
            }
            ColorValueTabRow(
                selectedTabIndex = selectedTabIndex,
                onTabSelected = onTabSelected,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun SampleCoordinatesAndActions(
    sampledColor: SampledColor?,
    photoColorInfo: PhotoColorInfo?,
    canToggleHdr: Boolean,
    hdrDisplayEnabled: Boolean,
    hdrStateDescription: String,
    onShowPhotoInfo: () -> Unit,
    onHdrDisplayEnabledChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxHeight(),
        verticalAlignment = Alignment.Top,
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            SampleInfoLine(
                label = stringResource(R.string.sample_coordinates_label),
                value = sampledColor?.let {
                    stringResource(R.string.sample_coordinates, it.sourceX, it.sourceY)
                } ?: stringResource(R.string.sample_coordinates_empty),
            )
            if (photoColorInfo != null) {
                val positionText = sampledColor?.let {
                    val xPercent = if (photoColorInfo.width > 1) {
                        it.sourceX * 100.0 / (photoColorInfo.width - 1)
                    } else {
                        0.0
                    }
                    val yPercent = if (photoColorInfo.height > 1) {
                        it.sourceY * 100.0 / (photoColorInfo.height - 1)
                    } else {
                        0.0
                    }
                    stringResource(R.string.sample_relative_position, xPercent, yPercent)
                } ?: stringResource(R.string.sample_relative_position_empty)
                SampleInfoLine(
                    label = stringResource(R.string.sample_relative_position_label),
                    value = positionText,
                )
                SampleInfoLine(
                    label = stringResource(R.string.sample_image_summary_label),
                    value = stringResource(
                        R.string.sample_image_summary,
                        photoColorInfo.width,
                        photoColorInfo.height,
                        sampledColor?.sourceColorSpaceName ?: photoColorInfo.colorSpaceName,
                    ),
                )
            }
        }
        Column(
            modifier = Modifier.fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            ResultIconAction(
                iconResource = R.drawable.ic_info_square,
                contentDescription = stringResource(R.string.photo_info_action),
                enabled = photoColorInfo != null,
                selected = false,
                onClick = onShowPhotoInfo,
            )
            ResultIconAction(
                iconResource = R.drawable.ic_hdr_viewfinder_rectangular,
                contentDescription = stringResource(R.string.photo_hdr),
                stateDescription = hdrStateDescription,
                enabled = canToggleHdr,
                selected = canToggleHdr && hdrDisplayEnabled,
                onClick = { onHdrDisplayEnabledChange(!hdrDisplayEnabled) },
            )
        }
    }
}

@Composable
private fun SampleInfoLine(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(FuyaoSpacing.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FuyaoText(
            text = label,
            color = AppUiTheme.palette.muted,
            style = AppUiTheme.textStyles.label,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
        )
        FuyaoText(
            text = value,
            modifier = Modifier.weight(1f),
            color = AppUiTheme.palette.foreground,
            style = AppUiTheme.textStyles.label.copy(fontFamily = FontFamily.Monospace),
            fontWeight = FontWeight.Medium,
        )
    }
}

@Composable
private fun ResultIconAction(
    @DrawableRes iconResource: Int,
    contentDescription: String,
    enabled: Boolean,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    stateDescription: String? = null,
) {
    val palette = AppUiTheme.palette
    val iconColor = when {
        !enabled -> palette.muted.copy(alpha = .38f)
        selected -> palette.onSelected
        else -> palette.surfaceContent
    }
    FuyaoIconButton(
        onClick, modifier.size(FuyaoDimensions.resultActionButtonSize)
            .then(if (selected) Modifier.background(palette.selected, CircleShape) else Modifier)
            .semantics { stateDescription?.let { this.stateDescription = it } },
        enabled = enabled,
    ) {
        FuyaoIcon(ImageVector.vectorResource(iconResource), contentDescription,
            Modifier.size(FuyaoDimensions.resultActionIconSize), iconColor)
    }
}

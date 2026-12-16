package ing.fuyaoskyrocket.colorpicker.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ing.fuyaoskyrocket.ui.component.FuyaoValueSheet
import ing.fuyaoskyrocket.ui.component.ValueItem
import ing.fuyaoskyrocket.colorpicker.R
import ing.fuyaoskyrocket.colorpicker.domain.model.PhotoColorInfo

@Composable
internal fun PhotoInfoSheet(
    visible: Boolean, info: PhotoColorInfo, hdrDisplayEnabled: Boolean, onDismiss: () -> Unit,
) {
    val gamut = stringResource(when {
        info.isWideGamut -> R.string.photo_gamut_wide
        info.isSrgb -> R.string.photo_gamut_srgb
        else -> R.string.photo_gamut_custom
    })
    val hdr = stringResource(if (info.hasGainmap) R.string.photo_hdr_ultra_hdr else R.string.photo_hdr_none)
    val display = stringResource(when {
        info.hasGainmap && hdrDisplayEnabled -> R.string.photo_display_hdr
        info.isWideGamut -> R.string.photo_display_wide_gamut
        else -> R.string.photo_display_sdr
    })
    FuyaoValueSheet(visible, onDismiss, stringResource(R.string.photo_info_sheet_title), buildList {
        add(ValueItem(stringResource(R.string.photo_resolution), "${info.width} × ${info.height}"))
        add(ValueItem(stringResource(R.string.photo_pixel_format), info.bitmapConfig))
        add(ValueItem(stringResource(R.string.photo_color_space), "${info.colorSpaceName} · ${info.colorModel}"))
        add(ValueItem(stringResource(R.string.photo_gamut), gamut))
        add(ValueItem(stringResource(R.string.photo_component_range), info.componentRange))
        add(ValueItem(stringResource(R.string.photo_hdr), hdr))
        add(ValueItem(stringResource(R.string.photo_white_point), info.whitePoint))
        add(ValueItem(stringResource(R.string.photo_display_mode), display))
        info.primaries?.let { add(ValueItem(stringResource(R.string.photo_primaries), it, fullWidth = true)) }
        info.gainmap?.let { gainmap ->
            add(ValueItem(stringResource(R.string.photo_gainmap), stringResource(R.string.photo_gainmap_value,
                gainmap.ratioMin, gainmap.ratioMax, gainmap.gamma, gainmap.hdrTransitionRatio, gainmap.fullHdrRatio),
                fullWidth = true))
        }
    })
}

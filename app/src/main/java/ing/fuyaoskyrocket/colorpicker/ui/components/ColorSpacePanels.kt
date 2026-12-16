package ing.fuyaoskyrocket.colorpicker.ui.components

import ing.fuyaoskyrocket.ui.component.FuyaoValueTable
import ing.fuyaoskyrocket.ui.component.ValueItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import ing.fuyaoskyrocket.colorpicker.R
import ing.fuyaoskyrocket.colorpicker.domain.model.SampledColor

@Composable
internal fun SrgbContent(sampledColor: SampledColor?, modifier: Modifier = Modifier) {
    val values = sampledColor?.representations
    FuyaoValueTable(
        items = listOf(
            ValueItem(stringResource(R.string.color_value_hex), sampledColor?.sRgb?.hex),
            ValueItem(stringResource(R.string.color_value_rgb), sampledColor?.sRgb?.rgbComponents),
            ValueItem(stringResource(R.string.color_value_hsl), values?.hsl?.componentsText, fullWidth = true),
            ValueItem(stringResource(R.string.color_value_cmyk), values?.cmyk?.componentsText, fullWidth = true),
            ValueItem(
                stringResource(R.string.css_rgb_function_label),
                sampledColor?.sRgb?.let { "rgb(${it.red} ${it.green} ${it.blue})" },
                fullWidth = true,
            ),
            ValueItem(
                stringResource(R.string.css_hsl_function_label),
                values?.hsl?.cssText,
                fullWidth = true,
            ),
            ValueItem(
                stringResource(R.string.css_color_function_label),
                sampledColor?.sRgb?.cssColorFunction("srgb"),
                fullWidth = true,
            ),
        ),
        modifier = modifier,
    )
}

@Composable
internal fun DisplayP3Content(sampledColor: SampledColor?, modifier: Modifier = Modifier) {
    FuyaoValueTable(
        items = listOf(
            ValueItem(stringResource(R.string.color_value_hex), sampledColor?.displayP3?.hex),
            ValueItem(stringResource(R.string.color_value_rgb), sampledColor?.displayP3?.rgbComponents),
            ValueItem(
                stringResource(R.string.css_color_function_label),
                sampledColor?.displayP3?.cssColorFunction("display-p3"),
                fullWidth = true,
            ),
        ),
        modifier = modifier,
    )
}

@Composable
internal fun Bt2020Content(sampledColor: SampledColor?, modifier: Modifier = Modifier) {
    FuyaoValueTable(
        items = listOf(
            ValueItem(stringResource(R.string.color_value_hex), sampledColor?.bt2020?.hex),
            ValueItem(stringResource(R.string.color_value_rgb), sampledColor?.bt2020?.rgbComponents),
            ValueItem(
                stringResource(R.string.css_color_function_label),
                sampledColor?.representations?.cssRec2020?.cssText("rec2020"),
                fullWidth = true,
            ),
        ),
        modifier = modifier,
    )
}

@Composable
internal fun A98RgbContent(sampledColor: SampledColor?, modifier: Modifier = Modifier) {
    FuyaoValueTable(
        items = listOf(
            ValueItem(stringResource(R.string.color_value_hex), sampledColor?.adobeRgb?.hex),
            ValueItem(stringResource(R.string.color_value_rgb), sampledColor?.adobeRgb?.rgbComponents),
            ValueItem(
                stringResource(R.string.css_color_function_label),
                sampledColor?.representations?.cssA98Rgb?.cssText("a98-rgb"),
                fullWidth = true,
            ),
        ),
        modifier = modifier,
    )
}

@Composable
internal fun CieContent(sampledColor: SampledColor?, modifier: Modifier = Modifier) {
    val values = sampledColor?.representations
    FuyaoValueTable(
        items = listOf(
            ValueItem(stringResource(R.string.cie_lab_value_label), values?.cieLab?.componentsText),
            ValueItem(stringResource(R.string.cie_lch_value_label), values?.cieLch?.componentsText),
            ValueItem(
                stringResource(R.string.css_lab_function_label),
                values?.cieLab?.cssText,
                fullWidth = true,
            ),
            ValueItem(
                stringResource(R.string.css_lch_function_label),
                values?.cieLch?.cssText,
                fullWidth = true,
            ),
        ),
        modifier = modifier,
    )
}

@Composable
internal fun OkColorContent(sampledColor: SampledColor?, modifier: Modifier = Modifier) {
    val values = sampledColor?.representations
    FuyaoValueTable(
        items = listOf(
            ValueItem(stringResource(R.string.oklab_value_label), values?.okLab?.componentsText),
            ValueItem(stringResource(R.string.oklch_value_label), values?.okLch?.componentsText),
            ValueItem(
                stringResource(R.string.css_oklab_function_label),
                values?.okLab?.cssText,
                fullWidth = true,
            ),
            ValueItem(
                stringResource(R.string.css_oklch_function_label),
                values?.okLch?.cssText,
                fullWidth = true,
            ),
        ),
        modifier = modifier,
    )
}

@Composable
internal fun XyzContent(sampledColor: SampledColor?, modifier: Modifier = Modifier) {
    val values = sampledColor?.representations
    FuyaoValueTable(
        items = listOf(
            ValueItem(stringResource(R.string.xyz_d50_label), values?.xyzD50?.componentsText, fullWidth = true),
            ValueItem(stringResource(R.string.xyz_d65_label), values?.xyzD65?.componentsText, fullWidth = true),
            ValueItem(
                stringResource(R.string.css_color_function_label),
                values?.xyzD50?.cssText("xyz-d50"),
                fullWidth = true,
            ),
            ValueItem(
                stringResource(R.string.css_color_function_label),
                values?.xyzD65?.cssText("xyz-d65"),
                fullWidth = true,
            ),
        ),
        modifier = modifier,
    )
}

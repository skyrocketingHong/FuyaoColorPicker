package ing.fuyaoskyrocket.colorpicker.domain.color

import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import android.graphics.ColorSpace
import android.os.Build
import androidx.core.graphics.get
import ing.fuyaoskyrocket.colorpicker.domain.model.ColorValue
import ing.fuyaoskyrocket.colorpicker.domain.model.SampledColor
import kotlin.math.roundToInt

/** Samples one source pixel and converts it independently into each displayed color space. */
internal fun samplePixel(bitmap: Bitmap, x: Int, y: Int): SampledColor {
    val sourceColor = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        bitmap.getColor(x, y)
    } else {
        AndroidColor.valueOf(bitmap[x, y])
    }
    val sRgbValue = sourceColor.toRgbValue(ColorSpace.Named.SRGB)
    val xyzD50Components = sourceColor
        .convert(ColorSpace.get(ColorSpace.Named.CIE_XYZ))
        .getComponents()
    return SampledColor(
        sourceColorSpaceName = bitmap.colorSpace?.name.orEmpty(),
        sRgb = sRgbValue,
        displayP3 = sourceColor.toRgbValue(ColorSpace.Named.DISPLAY_P3),
        bt2020 = sourceColor.toRgbValue(ColorSpace.Named.BT2020),
        adobeRgb = sourceColor.toRgbValue(ColorSpace.Named.ADOBE_RGB),
        representations = colorRepresentationsFrom(sRgbValue, xyzD50Components),
        sourceX = x,
        sourceY = y,
        match = RalCatalog.nearestTo(sRgbValue.argb),
    )
}

private fun AndroidColor.toRgbValue(destination: ColorSpace.Named): ColorValue {
    val converted = convert(ColorSpace.get(destination))
    return colorValueFromComponents(converted.red(), converted.green(), converted.blue())
}

/** Builds a [ColorValue] from float components, clamping to [0, 1] if needed. */
internal fun colorValueFromComponents(red: Float, green: Float, blue: Float): ColorValue {
    val clamped = red !in 0f..1f || green !in 0f..1f || blue !in 0f..1f
    return ColorValue(
        red = (red.coerceIn(0f, 1f) * 255f).roundToInt(),
        green = (green.coerceIn(0f, 1f) * 255f).roundToInt(),
        blue = (blue.coerceIn(0f, 1f) * 255f).roundToInt(),
        wasClamped = clamped,
        redComponent = red.toDouble(),
        greenComponent = green.toDouble(),
        blueComponent = blue.toDouble(),
    )
}

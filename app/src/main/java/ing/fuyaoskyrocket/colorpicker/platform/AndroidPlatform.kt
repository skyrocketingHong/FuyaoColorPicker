package ing.fuyaoskyrocket.colorpicker.platform

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.core.content.FileProvider
import ing.fuyaoskyrocket.colorpicker.domain.model.PhotoColorInfo
import java.io.File
import java.util.UUID

/** Walks up the context chain to find the hosting [ComponentActivity]. */
internal tailrec fun Context.findActivity(): ComponentActivity? {
    return when (this) {
        is ComponentActivity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }
}

/** Returns the application label resolved from the current build variant's manifest. */
internal fun Context.applicationLabel(): String =
    applicationInfo.loadLabel(packageManager).toString()

/** Creates a temporary file URI for camera capture. */
internal fun Context.createCameraUri(): Uri {
    val cameraDirectory = File(cacheDir, "camera").apply { mkdirs() }
    val destination = File(cameraDirectory, "FuyaoColor-" + UUID.randomUUID() + ".jpg")
    return FileProvider.getUriForFile(this, "$packageName.fileprovider", destination)
}

/**
 * Applies the dynamic HDR / wide-gamut window color mode based on photo info and user toggle.
 */
internal fun applyWindowColorMode(activity: Activity, info: PhotoColorInfo, hdrEnabled: Boolean) {
    activity.window.colorMode = when {
        info.hasGainmap && hdrEnabled -> ActivityInfo.COLOR_MODE_HDR
        info.isWideGamut -> ActivityInfo.COLOR_MODE_WIDE_COLOR_GAMUT
        else -> ActivityInfo.COLOR_MODE_DEFAULT
    }
}

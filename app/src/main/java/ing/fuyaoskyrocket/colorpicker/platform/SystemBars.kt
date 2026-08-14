package ing.fuyaoskyrocket.colorpicker.platform

import android.content.res.Configuration
import android.graphics.Color
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge

/**
 * Draws the app behind transparent system bars, including Xiaomi's gesture indicator area.
 *
 * A fixed light/dark style is intentional: unlike [SystemBarStyle.auto], it prevents Android 10+
 * from adding a navigation-bar contrast scrim while preserving a contrasting indicator color.
 */
internal fun ComponentActivity.enableGestureIndicatorEdgeToEdge() {
    val isDarkTheme = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK ==
        Configuration.UI_MODE_NIGHT_YES
    val transparentSystemBars = if (isDarkTheme) {
        SystemBarStyle.dark(Color.TRANSPARENT)
    } else {
        SystemBarStyle.light(
            scrim = Color.TRANSPARENT,
            darkScrim = Color.TRANSPARENT,
        )
    }

    enableEdgeToEdge(
        statusBarStyle = transparentSystemBars,
        navigationBarStyle = transparentSystemBars,
    )

    // Android 10+ may otherwise add its own navigation-bar contrast layer. Disable it so the
    // current Material surface remains visible through HyperOS' gesture-indicator window.
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        window.isNavigationBarContrastEnforced = false
    }
}

package ing.fuyaoskyrocket.colorpicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import ing.fuyaoskyrocket.colorpicker.platform.enableGestureIndicatorEdgeToEdge
import ing.fuyaoskyrocket.colorpicker.presentation.ColorPickerViewModel
import ing.fuyaoskyrocket.colorpicker.ui.screen.ColorPickerScreen

/**
 * Application entry point. Delegates all UI to [ColorPickerScreen] and state
 * management to [ColorPickerViewModel].
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableGestureIndicatorEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            FuyaoColorTheme(darkTheme = isSystemInDarkTheme()) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val vm: ColorPickerViewModel = viewModel()
                    LaunchedEffect(Unit) { vm.restoreIfNeeded() }
                    ColorPickerScreen(vm = vm)
                }
            }
        }
    }
}

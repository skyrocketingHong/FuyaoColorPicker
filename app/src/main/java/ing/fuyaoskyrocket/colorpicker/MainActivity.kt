package ing.fuyaoskyrocket.colorpicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import ing.fuyaoskyrocket.colorpicker.presentation.ColorPickerViewModel
import ing.fuyaoskyrocket.colorpicker.ui.screen.colorPickerApp
import ing.fuyaoskyrocket.ui.app.AppSpec
import ing.fuyaoskyrocket.ui.glass.FuyaoGlassActivity

class MainActivity : FuyaoGlassActivity() {

    @Composable
    override fun app(): AppSpec {
        val vm: ColorPickerViewModel = viewModel()
        LaunchedEffect(vm) { vm.restoreIfNeeded() }
        return colorPickerApp(vm)
    }
}

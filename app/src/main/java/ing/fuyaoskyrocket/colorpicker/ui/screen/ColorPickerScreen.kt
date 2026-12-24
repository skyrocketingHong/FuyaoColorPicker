package ing.fuyaoskyrocket.colorpicker.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import androidx.window.layout.WindowLayoutInfo
import ing.fuyaoskyrocket.colorpicker.R
import ing.fuyaoskyrocket.colorpicker.platform.applicationLabel
import ing.fuyaoskyrocket.colorpicker.platform.applyWindowColorMode
import ing.fuyaoskyrocket.colorpicker.platform.findActivity
import ing.fuyaoskyrocket.colorpicker.presentation.ColorPickerViewModel
import ing.fuyaoskyrocket.colorpicker.ui.components.PhotoInfoSheet
import ing.fuyaoskyrocket.colorpicker.ui.components.rememberImageInputActions
import ing.fuyaoskyrocket.ui.app.*
import kotlinx.coroutines.flow.collectLatest

@Composable
internal fun colorPickerApp(vm: ColorPickerViewModel): AppSpec {
    val input = rememberImageInputActions(vm::loadImage)
    val picker = AppPage(
        id = "picker",
        title = LocalContext.current.applicationLabel(),
        icon = ImageVector.vectorResource(R.drawable.ic_colorize),
        actions = listOf(
            AppAction(stringResource(R.string.gallery), image = ImageVector.vectorResource(R.drawable.ic_photo_library), run = input.openGallery),
            AppAction(stringResource(R.string.camera), image = ImageVector.vectorResource(R.drawable.ic_add_a_photo), run = input.openCamera),
        ),
        body = PageBody.Workspace(compactTitle = true) { padding ->
            PickerWorkspace(vm, padding)
        },
    )
    val project = "https://github.com/skyrocketingHong/FuyaoColorPicker"
    val license = stringResource(ing.fuyaoskyrocket.ui.R.string.fuyao_project_license)
    return AppSpec(pages = listOf(picker), about = About(
        description = stringResource(R.string.about_description),
        author = "扶摇skyrocketing",
        projectUrl = project,
        features = listOf(
            AppRow.Info("spaces", stringResource(R.string.photo_color_space),
                stringResource(R.string.about_color_representations)),
            AppRow.Info("hdr", stringResource(R.string.photo_display_hdr), stringResource(R.string.photo_hdr_ultra_hdr)),
        ),
        usage = listOf(
            AppRow.Info("sample", stringResource(R.string.gallery) + " / " + stringResource(R.string.camera),
                stringResource(R.string.result_empty_hint)),
        ),
        loadLibraries = { listOf(
            LibraryNotice("Fuyao Color", license, licenses = mapOf("AGPL-3.0-only" to "$project/blob/main/LICENSE")),
            LibraryNotice("Color Picker", license, licenses = mapOf("GPL-3.0-only" to "$project/blob/main/LICENSES/GPL-3.0.txt")),
        ) },
    ), appIcons = colorAppIcons())
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
private fun PickerWorkspace(vm: ColorPickerViewModel, padding: PaddingValues) {
    val context = LocalContext.current
    val windowContainerSize = LocalWindowInfo.current.containerSize
    val activity = remember(context) { requireNotNull(context.findActivity()) }
    var showPhotoInfo by rememberSaveable { mutableStateOf(false) }

    // Restore dynamic HDR / wide-gamut window color mode whenever relevant state changes.
    LaunchedEffect(vm.photoColorInfo, vm.hdrDisplayEnabled) {
        val info = vm.photoColorInfo ?: return@LaunchedEffect
        applyWindowColorMode(activity, info, vm.hdrDisplayEnabled)
    }

    var foldingFeature by remember { mutableStateOf<FoldingFeature?>(null) }
    LaunchedEffect(activity) {
        WindowInfoTracker.getOrCreate(context)
            .windowLayoutInfo(activity)
            .collectLatest { info: WindowLayoutInfo ->
                foldingFeature = info.displayFeatures
                    .filterIsInstance<FoldingFeature>()
                    .firstOrNull()
            }
    }

    val windowSizeClass = calculateWindowSizeClass(activity)
    val layoutSpec = calculatePickerLayoutSpec(
        widthSizeClass = windowSizeClass.widthSizeClass,
        heightSizeClass = windowSizeClass.heightSizeClass,
        isLandscape = windowContainerSize.width > windowContainerSize.height,
        foldingFeature = foldingFeature,
    )


    // The sampler must continue to reach the lower image edge behind the gesture indicator.
    val direction = LocalLayoutDirection.current
    AdaptivePickerContent(
        vm = vm,
        layoutSpec = layoutSpec,
        foldingFeature = foldingFeature,
        onShowPhotoInfo = { showPhotoInfo = true },
        modifier = Modifier.fillMaxSize().padding(
            start = padding.calculateStartPadding(direction),
            top = padding.calculateTopPadding(),
            end = padding.calculateEndPadding(direction),
        ),
    )
    val photoInfo = vm.photoColorInfo
    if (photoInfo != null) {
        PhotoInfoSheet(
            visible = showPhotoInfo,
            info = photoInfo,
            hdrDisplayEnabled = vm.hdrDisplayEnabled,
            onDismiss = { showPhotoInfo = false },
        )
    }
}

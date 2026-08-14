package ing.fuyaoskyrocket.colorpicker.ui.screen

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import androidx.window.layout.WindowLayoutInfo
import ing.fuyaoskyrocket.colorpicker.R
import ing.fuyaoskyrocket.colorpicker.platform.applicationLabel
import ing.fuyaoskyrocket.colorpicker.platform.applyWindowColorMode
import ing.fuyaoskyrocket.colorpicker.platform.findActivity
import ing.fuyaoskyrocket.colorpicker.presentation.ColorPickerViewModel
import ing.fuyaoskyrocket.colorpicker.ui.components.AboutDialog
import ing.fuyaoskyrocket.colorpicker.ui.components.PhotoInfoSheet
import ing.fuyaoskyrocket.colorpicker.ui.components.rememberImageInputActions
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoDimensions
import ing.fuyaoskyrocket.colorpicker.ui.theme.FuyaoSpacing
import kotlinx.coroutines.flow.collectLatest

/**
 * Root screen composable: compact top bar with gallery / camera / about icons,
 * responsive layout selection, photo-info sheet, and about dialog.
 */
@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalMaterial3WindowSizeClassApi::class,
)
@Composable
internal fun ColorPickerScreen(vm: ColorPickerViewModel) {
    val context = LocalContext.current
    val windowContainerSize = LocalWindowInfo.current.containerSize
    val activity = remember(context) { requireNotNull(context.findActivity()) }
    val appLabel = remember(context) { context.applicationLabel() }
    var showPhotoInfo by rememberSaveable { mutableStateOf(false) }
    var showAbout by rememberSaveable { mutableStateOf(false) }

    val imageActions = rememberImageInputActions(vm::loadImage)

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

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.surface,
        // Keep the navigation area uninset so app content continues behind the gesture indicator.
        contentWindowInsets = WindowInsets.safeDrawing.only(
            WindowInsetsSides.Horizontal,
        ),
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(R.drawable.ic_colorize),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(FuyaoDimensions.appBarIconSize),
                        )
                        Spacer(modifier = Modifier.width(FuyaoSpacing.small))
                        Text(
                            text = appLabel,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                },
                actions = {
                    PickerAppBarAction(
                        iconResource = R.drawable.ic_photo_library,
                        contentDescription = stringResource(R.string.gallery),
                        onClick = imageActions.openGallery,
                    )
                    PickerAppBarAction(
                        iconResource = R.drawable.ic_add_a_photo,
                        contentDescription = stringResource(R.string.camera),
                        onClick = imageActions.openCamera,
                    )
                    PickerAppBarAction(
                        iconResource = R.drawable.ic_info,
                        contentDescription = stringResource(R.string.about_action),
                        onClick = { showAbout = true },
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                expandedHeight = FuyaoDimensions.compactAppBarHeight,
                // Use the actual status-bar height at the top instead of safeDrawing's broader
                // top inset, while still protecting horizontal cutout areas.
                windowInsets = WindowInsets.statusBars
                    .only(WindowInsetsSides.Top)
                    .union(
                        WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal),
                    ),
            )
        },
    ) { innerPadding ->
        AdaptivePickerContent(
            vm = vm,
            layoutSpec = layoutSpec,
            foldingFeature = foldingFeature,
            onShowPhotoInfo = { showPhotoInfo = true },
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
        )
    }

    val photoInfo = vm.photoColorInfo
    if (showPhotoInfo && photoInfo != null) {
        PhotoInfoSheet(
            info = photoInfo,
            hdrDisplayEnabled = vm.hdrDisplayEnabled,
            onDismiss = { showPhotoInfo = false },
        )
    }

    if (showAbout) {
        AboutDialog(onDismiss = { showAbout = false })
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun PickerAppBarAction(
    iconResource: Int,
    contentDescription: String,
    onClick: () -> Unit,
) {
    TooltipBox(
        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
            positioning = TooltipAnchorPosition.Above,
        ),
        tooltip = { PlainTooltip { Text(contentDescription) } },
        state = rememberTooltipState(),
    ) {
        IconButton(onClick = onClick) {
            Icon(
                painter = painterResource(iconResource),
                contentDescription = contentDescription,
                modifier = Modifier.size(FuyaoDimensions.appBarIconSize),
            )
        }
    }
}

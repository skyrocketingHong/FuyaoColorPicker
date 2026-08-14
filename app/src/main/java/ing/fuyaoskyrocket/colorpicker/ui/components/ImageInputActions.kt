package ing.fuyaoskyrocket.colorpicker.ui.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import ing.fuyaoskyrocket.colorpicker.platform.createCameraUri

/**
 * Holds the two image-input actions that the top app bar triggers.
 */
internal class ImageInputActions(
    val openGallery: () -> Unit,
    val openCamera: () -> Unit,
)

/**
 * Creates [ImageInputActions] backed by Activity-result launchers.
 * Renders no UI — callers wire the callbacks to their own buttons.
 */
@Composable
internal fun rememberImageInputActions(onImageSelected: (Uri) -> Unit): ImageInputActions {
    val context = LocalContext.current
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri -> uri?.let(onImageSelected) }

    val camera = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
    ) { saved -> if (saved) pendingCameraUri?.let(onImageSelected) }

    return ImageInputActions(
        openGallery = {
            photoPicker.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
            )
        },
        openCamera = {
            context.createCameraUri().also { uri ->
                pendingCameraUri = uri
                camera.launch(uri)
            }
        },
    )
}

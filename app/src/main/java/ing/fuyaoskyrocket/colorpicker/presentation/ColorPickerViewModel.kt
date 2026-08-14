package ing.fuyaoskyrocket.colorpicker.presentation

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.core.net.toUri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import ing.fuyaoskyrocket.colorpicker.data.photo.decodeBitmap
import ing.fuyaoskyrocket.colorpicker.data.photo.describePhoto
import ing.fuyaoskyrocket.colorpicker.domain.color.samplePixel
import ing.fuyaoskyrocket.colorpicker.domain.model.PhotoColorInfo
import ing.fuyaoskyrocket.colorpicker.domain.model.SampledColor
import ing.fuyaoskyrocket.colorpicker.presentation.model.PhotoViewportTransform
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel that survives configuration changes and owns all image, sampling,
 * HDR, and viewport-transform state.
 *
 * Bitmap is kept in memory across rotations. On process death the saved URI is
 * re-decoded; saved sampling coordinates are re-applied after decode.
 */
internal class ColorPickerViewModel(
    application: Application,
    private val savedStateHandle: SavedStateHandle,
) : AndroidViewModel(application) {

    var bitmap by mutableStateOf<Bitmap?>(null)
        internal set
    var photoColorInfo by mutableStateOf<PhotoColorInfo?>(null)
        internal set
    var sampledColor by mutableStateOf<SampledColor?>(null)
        internal set
    var hdrDisplayEnabled by mutableStateOf(false)
        internal set
    var viewportTransform by mutableStateOf(PhotoViewportTransform())
        internal set

    private var hasRestored = false

    /**
     * Restores bitmap, transform, and sampling state from [SavedStateHandle] on
     * first composition after process death or first launch.
     */
    fun restoreIfNeeded() {
        if (hasRestored) return
        hasRestored = true
        val uriString = savedStateHandle.get<String>(KEY_URI) ?: return
        val uri = uriString.toUri()
        viewportTransform = PhotoViewportTransform(
            zoom = savedStateHandle.get<Float>(KEY_ZOOM) ?: 1f,
            pan = Offset(
                savedStateHandle.get<Float>(KEY_PAN_X) ?: 0f,
                savedStateHandle.get<Float>(KEY_PAN_Y) ?: 0f,
            ),
        )
        val sampleX = savedStateHandle.get<Int>(KEY_SAMPLE_X)
        val sampleY = savedStateHandle.get<Int>(KEY_SAMPLE_Y)
        viewModelScope.launch {
            val bmp = withContext(Dispatchers.IO) { decodeBitmap(getApplication(), uri) }
            applyBitmap(bmp)
            if (sampleX != null && sampleY != null) {
                sampledColor = samplePixel(bmp, sampleX, sampleY)
            }
        }
    }

    /** Loads a new image from [uri], resetting sampling and viewport. */
    fun loadImage(uri: Uri) {
        savedStateHandle[KEY_URI] = uri.toString()
        sampledColor = null
        savedStateHandle.remove<Int>(KEY_SAMPLE_X)
        savedStateHandle.remove<Int>(KEY_SAMPLE_Y)
        viewportTransform = PhotoViewportTransform()
        saveTransform(PhotoViewportTransform())
        viewModelScope.launch {
            val bmp = withContext(Dispatchers.IO) { decodeBitmap(getApplication(), uri) }
            applyBitmap(bmp)
        }
    }

    private fun applyBitmap(bmp: Bitmap) {
        val info = describePhoto(bmp)
        bitmap = bmp
        photoColorInfo = info
        hdrDisplayEnabled = info.hasGainmap
    }

    fun setSampledColor(color: SampledColor) {
        sampledColor = color
        savedStateHandle[KEY_SAMPLE_X] = color.sourceX
        savedStateHandle[KEY_SAMPLE_Y] = color.sourceY
    }

    fun setHdrEnabled(enabled: Boolean) {
        hdrDisplayEnabled = enabled
    }

    /** Samples a pixel at the given bitmap coordinates and stores the result. */
    fun sampleAt(x: Int, y: Int) {
        val bmp = bitmap ?: return
        setSampledColor(samplePixel(bmp, x, y))
    }

    /** Commits a new atomic viewport transform and persists it. */
    fun updateViewportTransform(value: PhotoViewportTransform) {
        viewportTransform = value
        saveTransform(value)
    }

    private fun saveTransform(value: PhotoViewportTransform) {
        savedStateHandle[KEY_ZOOM] = value.zoom
        savedStateHandle[KEY_PAN_X] = value.pan.x
        savedStateHandle[KEY_PAN_Y] = value.pan.y
    }

    companion object {
        private const val KEY_URI = "selected_image_uri"
        private const val KEY_SAMPLE_X = "sample_x"
        private const val KEY_SAMPLE_Y = "sample_y"
        private const val KEY_ZOOM = "viewport_zoom"
        private const val KEY_PAN_X = "viewport_pan_x"
        private const val KEY_PAN_Y = "viewport_pan_y"
    }
}

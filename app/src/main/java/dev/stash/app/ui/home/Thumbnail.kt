package dev.stash.app.ui.home

import android.util.LruCache
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import dev.stash.app.data.ImageStore
import dev.stash.app.util.decodeSampled
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private val cache = LruCache<String, ImageBitmap>(24)

/** Decodes a downsampled preview off the main thread; small LRU cache avoids re-decoding while scrolling. */
@Composable
fun Thumbnail(fileName: String, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current.applicationContext
    val bitmap = produceState<ImageBitmap?>(initialValue = cache.get(fileName), key1 = fileName) {
        if (value == null) {
            value = withContext(Dispatchers.IO) {
                decodeSampled(ImageStore.file(ctx, fileName), 640)?.asImageBitmap()?.also { cache.put(fileName, it) }
            }
        }
    }.value
    Box(modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFF0B0F0C))) {
        if (bitmap != null) {
            Image(bitmap, contentDescription = "Saved image preview", contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        }
    }
}

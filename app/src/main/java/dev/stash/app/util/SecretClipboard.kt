package dev.stash.app.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.PersistableBundle

/**
 * Copies [text] flagged as sensitive (hides the preview in Android 13+ clipboard UI) and clears it
 * again after [clearAfterMs] if our clip is still the current one.
 */
object SecretClipboard {
    private const val LABEL = "Stash secret"
    private const val EXTRA_IS_SENSITIVE = "android.content.extra.IS_SENSITIVE"
    const val CLEAR_AFTER_MS = 45_000L

    fun copy(context: Context, text: String, clearAfterMs: Long = CLEAR_AFTER_MS) {
        val cm = context.getSystemService(ClipboardManager::class.java) ?: return
        val clip = ClipData.newPlainText(LABEL, text)
        clip.description.extras = PersistableBundle().apply { putBoolean(EXTRA_IS_SENSITIVE, true) }
        cm.setPrimaryClip(clip)
        Handler(Looper.getMainLooper()).postDelayed({
            if (cm.primaryClipDescription?.label == LABEL) cm.clearPrimaryClip()
        }, clearAfterMs)
    }
}

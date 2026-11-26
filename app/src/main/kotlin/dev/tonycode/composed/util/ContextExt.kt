package dev.tonycode.composed.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.net.toUri

/**
 * Open the specified [url] in an external browser (usually the default browser on user device)
 *
 * @return true = browser with the target url was launched,
 *         false = failed to launch the browser (maybe there are no web-browsers on the user device)
 */
fun Context.openUrlInExternalApp(url: String): Boolean {
    var normalizedUrl = url
    if (!url.contains("://")) {
        normalizedUrl = "https://$url"
    }

    val intent = Intent(Intent.ACTION_VIEW, normalizedUrl.toUri())
    return this.safeLaunchIntent(intent)
}

/**
 * Safely launch the target [intent]
 *
 * Do not pre-check with `queryIntentActivities`: package visibility hides the browsers from the app.
 * [Approach](https://developer.android.com/training/package-visibility/use-cases#open-urls)
 *
 * @return true = success, false = failed to launch the [intent] (usually due to the absence of a target app)
 */
private fun Context.safeLaunchIntent(intent: Intent): Boolean =
    try {
        this.startActivity(intent)
        true
    } catch (_: ActivityNotFoundException) {
        false
    }

package com.feedsense.sdk

import android.app.Application
import android.content.Context
import com.feedsense.sdk.core.Config
import com.feedsense.sdk.detection.ShakeDetector
import com.feedsense.sdk.ui.FeedbackActivity

/**
 * Main entry point for the FeedSense Android SDK.
 *
 * Usage:
 * ```kotlin
 * FeedSense.init(this, apiKey = "fs_xxxx")
 * FeedSense.enableShakeGesture()
 * ```
 */
object FeedSense {
    private lateinit var config: Config
    private lateinit var appContext: Context
    private var shakeDetector: ShakeDetector? = null

    fun init(application: Application, apiKey: String, apiUrl: String = "https://api.feedsense.io") {
        appContext = application.applicationContext
        config = Config(apiKey = apiKey, apiUrl = apiUrl)
    }

    fun enableShakeGesture() {
        shakeDetector = ShakeDetector(appContext) {
            FeedbackActivity.launch(appContext, config)
        }
        shakeDetector?.start()
    }

    fun disableShakeGesture() {
        shakeDetector?.stop()
        shakeDetector = null
    }

    fun showFeedback() {
        FeedbackActivity.launch(appContext, config)
    }

    internal fun getConfig(): Config = config
}

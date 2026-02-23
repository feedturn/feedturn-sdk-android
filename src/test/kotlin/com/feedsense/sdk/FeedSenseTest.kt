package com.feedsense.sdk

import com.feedsense.sdk.core.Config
import org.junit.Test
import org.junit.Assert.*

class FeedSenseTest {
    @Test
    fun `Config has correct default values`() {
        val config = Config(apiKey = "fs_test_key")
        assertEquals("fs_test_key", config.apiKey)
        assertEquals("https://api.feedsense.io", config.apiUrl)
        assertEquals("#6366f1", config.primaryColor)
        assertEquals("en", config.locale)
    }

    @Test
    fun `Config accepts custom apiUrl`() {
        val config = Config(apiKey = "fs_key", apiUrl = "https://custom.api.com")
        assertEquals("https://custom.api.com", config.apiUrl)
    }
}

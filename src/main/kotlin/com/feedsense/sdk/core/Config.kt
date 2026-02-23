package com.feedsense.sdk.core

data class Config(
    val apiKey: String,
    val apiUrl: String = "https://api.feedsense.io",
    val primaryColor: String = "#6366f1",
    val locale: String = "en",
)

package com.feedsense.sdk.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class ApiClient(private val config: Config) {
    private val client = OkHttpClient.Builder().build()
    private val json = "application/json".toMediaType()

    suspend fun submitFeedback(payload: Map<String, Any?>): Result<JSONObject> =
        withContext(Dispatchers.IO) {
            runCatching {
                val body = JSONObject(payload).toString().toRequestBody(json)
                val request = Request.Builder()
                    .url("${config.apiUrl}/v1/feedbacks")
                    .post(body)
                    .addHeader("x-api-key", config.apiKey)
                    .addHeader("Content-Type", "application/json")
                    .build()

                val response = client.newCall(request).execute()
                val responseBody = response.body?.string() ?: "{}"
                JSONObject(responseBody)
            }
        }
}

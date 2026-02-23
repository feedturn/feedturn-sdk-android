package com.feedsense.sdk.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.feedsense.sdk.core.ApiClient
import com.feedsense.sdk.core.Config
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FeedbackActivity : AppCompatActivity() {
    private lateinit var config: Config

    companion object {
        private const val EXTRA_API_KEY = "api_key"
        private const val EXTRA_API_URL = "api_url"

        fun launch(context: Context, config: Config) {
            val intent = Intent(context, FeedbackActivity::class.java).apply {
                putExtra(EXTRA_API_KEY, config.apiKey)
                putExtra(EXTRA_API_URL, config.apiUrl)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val apiKey = intent.getStringExtra(EXTRA_API_KEY) ?: ""
        val apiUrl = intent.getStringExtra(EXTRA_API_URL) ?: "https://api.feedsense.io"
        config = Config(apiKey = apiKey, apiUrl = apiUrl)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }

        val titleInput = EditText(this).apply { hint = "Short title" }
        val descInput = EditText(this).apply {
            hint = "Describe the issue…"
            minLines = 4
        }
        val submitBtn = Button(this).apply {
            text = "Send Feedback"
            setOnClickListener {
                val title = titleInput.text.toString()
                val desc = descInput.text.toString()
                if (title.isNotBlank() && desc.isNotBlank()) {
                    submitFeedback(title, desc)
                }
            }
        }

        layout.addView(titleInput)
        layout.addView(descInput)
        layout.addView(submitBtn)
        setContentView(layout)
        title = "Feedback"
    }

    private fun submitFeedback(title: String, description: String) {
        val client = ApiClient(config)
        CoroutineScope(Dispatchers.Main).launch {
            client.submitFeedback(
                mapOf(
                    "title" to title,
                    "description" to description,
                    "type" to "bug",
                    "severity" to "medium",
                )
            )
            finish()
        }
    }
}

package com.amitjha.offlineairtv

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

class ChatActivity : Activity() {
    // Replace with your deployed HTTPS backend URL. Never put an API key in this app.
    private val chatEndpoint = "https://YOUR_BACKEND_DOMAIN/chat"
    private lateinit var transcript: TextView
    private lateinit var prompt: EditText
    private lateinit var sendButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 20)
            setBackgroundColor(0xFF0B132B.toInt())
        }
        fun label(value: String, size: Float = 16f) = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(0xFFF1F5F9.toInt())
            setPadding(0, 8, 0, 8)
        }
        root.addView(label("ChatGPT Assistant", 24f))
        root.addView(label("AI replies require an internet connection.", 14f))
        transcript = label("Assistant: Configure your HTTPS backend to begin.")
        root.addView(ScrollView(this).apply {
            addView(transcript)
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
            )
        })
        prompt = EditText(this).apply {
            hint = "Type your message"
            setTextColor(0xFFFFFFFF.toInt())
            setHintTextColor(0xFFCBD5E1.toInt())
            minLines = 2
        }
        root.addView(prompt)
        sendButton = Button(this).apply {
            text = "Send"
            setOnClickListener { sendMessage() }
        }
        root.addView(sendButton)
        root.addView(Button(this).apply {
            text = "Back to Offline AirTV"
            setOnClickListener { finish() }
        })
        setContentView(root)
    }

    private fun sendMessage() {
        val message = prompt.text.toString().trim()
        if (message.isEmpty()) return
        if (chatEndpoint.contains("YOUR_BACKEND_DOMAIN")) {
            append("System", "Set chatEndpoint to your deployed HTTPS backend URL first.")
            return
        }
        append("You", message)
        prompt.setText("")
        sendButton.isEnabled = false
        sendButton.text = "Sending..."
        thread {
            val answer = try {
                val connection = (URL(chatEndpoint).openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 15000
                    readTimeout = 60000
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                }
                val body = JSONObject().put("message", message).toString()
                connection.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
                val code = connection.responseCode
                val stream = if (code in 200..299) connection.inputStream else connection.errorStream
                val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
                connection.disconnect()
                val json = JSONObject(response)
                if (code in 200..299) json.optString("reply", "No reply returned.")
                else "Server error ($code): ${json.optString("error", response)}"
            } catch (e: Exception) {
                "Could not reach AI service: ${e.localizedMessage ?: "network error"}"
            }
            runOnUiThread {
                append("Assistant", answer)
                sendButton.isEnabled = true
                sendButton.text = "Send"
            }
        }
    }

    private fun append(who: String, message: String) {
        transcript.append("\n\n$who: $message")
    }
}

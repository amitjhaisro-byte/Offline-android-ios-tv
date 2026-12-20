package com.amitjha.offlineairtv

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val backend: ReceiverBackend = UnconfiguredReceiverBackend()
    private lateinit var status: TextView
    private lateinit var channels: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(0xFF0B132B.toInt())
        }
        fun label(value: String, size: Float = 16f) = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(0xFFF1F5F9.toInt())
            setPadding(0, 10, 0, 10)
        }

        root.addView(label("Offline AirTV", 26f))
        root.addView(Button(this).apply {
            text = "Open ChatGPT Assistant"
            setOnClickListener { startActivity(Intent(this@MainActivity, ChatActivity::class.java)) }
        })
        root.addView(label("Amit Jha | Prototype receiver interface", 14f))
        status = label(backend.hardwareStatus())
        root.addView(status)
        root.addView(label("Illustrative scan range: 470–700 MHz (not verified for Nepal)", 14f))
        root.addView(Button(this).apply {
            text = "Scan available frequencies"
            setOnClickListener { runScan() }
        })
        root.addView(label("Detected free-to-air services", 18f))
        channels = label("No scan performed.")
        root.addView(channels)
        root.addView(label(
            "This is a software scaffold, not a working TV receiver. Real reception requires a controllable RF tuner, compatible digital-TV demodulator, driver, and decoder API.",
            13f
        ))
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun runScan() {
        // Example range only. Configure from the selected receiver and local broadcast plan.
        val found = backend.scan(470_000, 700_000, 8_000)
        status.text = backend.hardwareStatus()
        channels.text = if (found.isEmpty()) {
            "No services detected. No receiver hardware driver is connected."
        } else found.joinToString("\n") {
            "${it.name} | ${it.frequencyKhz} kHz | ${it.standard} | Signal ${it.signalLevel}%"
        }
    }
}

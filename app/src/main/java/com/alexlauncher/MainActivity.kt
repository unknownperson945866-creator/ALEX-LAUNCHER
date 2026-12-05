package com.alexlauncher

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(0xFF101318.toInt())
        }

        val title = TextView(this).apply {
            text = "ALEX LAUNCHER"
            textSize = 28f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Minecraft Java Edition • Android"
            textSize = 14f
            setTextColor(0xFFB8C0CC.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }

        val performance = TextView(this).apply {
            text = "DEFAULT FPS TARGET\n60 FPS • All device profiles"
            textSize = 18f
            setTextColor(0xFF7FE0A0.toInt())
            gravity = Gravity.CENTER
            setPadding(20, 20, 20, 20)
            setBackgroundColor(0xFF202832.toInt())
        }

        val status = TextView(this).apply {
            text = "Milestone 0 • Launcher foundation\nMinecraft runtime integration: not yet connected"
            textSize = 13f
            setTextColor(0xFFB8C0CC.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(performance)
        root.addView(status)
        setContentView(root)
    }
}

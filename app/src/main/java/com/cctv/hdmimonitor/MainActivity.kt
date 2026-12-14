
package com.cctv.hdmimonitor

import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(android.graphics.Color.BLACK)

        statusText = TextView(this)
        statusText.text = "Mobile CCTV Monitor\n\nUSB capture card connect karein"
        statusText.textSize = 22f
        statusText.gravity = Gravity.CENTER
        statusText.setTextColor(android.graphics.Color.WHITE)

        layout.addView(statusText)
        setContentView(layout)
    }
}

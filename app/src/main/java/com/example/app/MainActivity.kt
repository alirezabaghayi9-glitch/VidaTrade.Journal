package com.example.app

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = TextView(this).apply {
            text = "VidaTrade Journal"
            textSize = 24f
            gravity = Gravity.CENTER
        }

        setContentView(title)
    }
}

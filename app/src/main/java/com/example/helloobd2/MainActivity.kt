package com.example.helloobd2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Hello OBD2 🚗"
            textSize = 24f
            setPadding(48, 48, 48, 48)
        }
        setContentView(tv)
    }
}
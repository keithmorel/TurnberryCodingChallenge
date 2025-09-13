package com.example.turnberrycodechallenge

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.graphics.toColorInt

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Declare all variables
        var count = 0
        val countText = findViewById<TextView>(R.id.countText)
        val myButton = findViewById<Button>(R.id.tapme)
        val resetButton = findViewById<Button>(R.id.resetButton)
        // Create function to run when button is clicked
        myButton.setOnClickListener {
            // Increment count
            count += 1
            if (count >= 10) {
                // Set color to red when count reaches 10
                countText.setTextColor("#FF0000".toColorInt())
            }
            // Update text with updated count variable
            countText.setText("Count: $count")
        }
        resetButton.setOnClickListener {
            // Reset count variable, reset the text, and reset the color back to black
            count = 0
            countText.setText("Count: $count")
            countText.setTextColor("#000000".toColorInt())
        }
    }
}
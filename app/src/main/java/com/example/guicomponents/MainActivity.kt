package com.example.guicomponents

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val text = findViewById<TextView>(R.id.myText)
        val button = findViewById<Button>(R.id.changeBtn)

        button.setOnClickListener {
            text.textSize = 28f
            text.setTextColor(Color.RED)
            text.setTypeface(null, Typeface.BOLD)

            Toast.makeText(this, "Style Changed!", Toast.LENGTH_SHORT).show()
        }
    }
}

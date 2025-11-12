package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameInput = findViewById<EditText>(R.id.nameInput)
        val buttonGreet = findViewById<Button>(R.id.buttonGreet)
        val greetingText = findViewById<TextView>(R.id.greetingText)

        buttonGreet.setOnClickListener {
            val name = nameInput.text.toString().trim()
            greetingText.text = "Привет, $name!"
        }
    }
}

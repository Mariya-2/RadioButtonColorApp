package com.example.radiobuttoncolorapp

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.RadioGroup
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val layout = findViewById<LinearLayout>(R.id.mainLayout)

        radioGroup.setOnCheckedChangeListener { group, checkedId ->

            when (checkedId) {

                R.id.rbRed -> {
                    layout.setBackgroundColor(Color.RED)
                }

                R.id.rbGreen -> {
                    layout.setBackgroundColor(Color.GREEN)
                }

                R.id.rbBlue -> {
                    layout.setBackgroundColor(Color.BLUE)
                }
            }
        }
    }
}
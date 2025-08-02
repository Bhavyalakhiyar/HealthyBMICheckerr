package com.example.healthbmichecker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var weightInput: EditText
    private lateinit var heightInput: EditText
    private lateinit var calculateBtn: Button
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        weightInput = findViewById(R.id.weightInput)
        heightInput = findViewById(R.id.heightInput)
        calculateBtn = findViewById(R.id.calculateBtn)
        resultText = findViewById(R.id.resultText)

        calculateBtn.setOnClickListener {
            calculateBMI()
        }
    }

    private fun calculateBMI() {
        val weightStr = weightInput.text.toString()
        val heightStr = heightInput.text.toString()

        if (weightStr.isNotEmpty() && heightStr.isNotEmpty()) {
            val weight = weightStr.toFloat()
            val heightCm = heightStr.toFloat()
            val heightM = heightCm / 100
            val bmi = weight / (heightM * heightM)
            val category = when {
                bmi < 18.5 -> "Underweight"
                bmi < 24.9 -> "Normal"
                bmi < 29.9 -> "Overweight"
                else -> "Obese"
            }
            val result = "BMI: %.1f\nCategory: %s".format(bmi, category)
            resultText.text = result
        } else {
            resultText.text = "Please enter weight and height."
        }
    }
}

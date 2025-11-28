package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)


        b.calcBtn.setOnClickListener {
            val w = b.weightInput.text.toString()
            val h = b.heightInput.text.toString()

            if (w.isEmpty() || h.isEmpty()) {
                Toast.makeText(this, "Lütfen Boy ve Kilonunuz Giriniz", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val weight = w.toFloat()
            val height = h.toFloat() / 100f
            val bmi = weight / (height * height)

            val category = when {
                bmi < 18.5 -> "Normal den Az"
                bmi < 24.9 -> "Normal"
                bmi < 29.9 -> "Normal den fazla"
                else -> "Çok Fazla"
            }

            b.resultText.text = "BMI: %.1f\nStatus: %s".format(bmi, category)
        }
    }
}
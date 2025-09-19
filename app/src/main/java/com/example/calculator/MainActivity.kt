package com.example.calculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText1 = findViewById<EditText>(R.id.editTextNumber1)
        val editText2 = findViewById<EditText>(R.id.editTextNumber2)
        val resultText = findViewById<TextView>(R.id.resultText)
        val addBtn = findViewById<Button>(R.id.addButton)
        val subBtn = findViewById<Button>(R.id.subButton)
        val mulBtn = findViewById<Button>(R.id.mulButton)
        val divBtn = findViewById<Button>(R.id.divButton)

        addBtn.setOnClickListener {
            val num1 = editText1.text.toString().toDoubleOrNull()
            val num2 = editText2.text.toString().toDoubleOrNull()
            if (num1 != null && num2 != null) {
                resultText.text = "Результат: \\$\{num1 + num2\}" 
            } else {
                resultText.text = "Введите числа!"
            }
        }

        subBtn.setOnClickListener {
            val num1 = editText1.text.toString().toDoubleOrNull()
            val num2 = editText2.text.toString().toDoubleOrNull()
            if (num1 != null && num2 != null) {
                resultText.text = "Результат: \\$\{num1 - num2\}" 
            } else {
                resultText.text = "Введите числа!"
            }
        }

        mulBtn.setOnClickListener {
            val num1 = editText1.text.toString().toDoubleOrNull()
            val num2 = editText2.text.toString().toDoubleOrNull()
            if (num1 != null && num2 != null) {
                resultText.text = "Результат: \\$\{num1 * num2\}" 
            } else {
                resultText.text = "Введите числа!"
            }
        }

        divBtn.setOnClickListener {
            val num1 = editText1.text.toString().toDoubleOrNull()
            val num2 = editText2.text.toString().toDoubleOrNull()
            if (num1 != null && num2 != null && num2 != 0.0) {
                resultText.text = "Результат: \\$\{num1 / num2\}" 
            } else {
                resultText.text = "Ошибка деления!"
            }
        }
    }
}
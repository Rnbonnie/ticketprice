package com.rnoobb.ticketprice

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editPrice = findViewById<EditText>(R.id.editPrice)
        val editCount = findViewById<EditText>(R.id.editCount)
        val buttonCalculate = findViewById<Button>(R.id.buttonCalculate)
        val textResult = findViewById<TextView>(R.id.textResult)

        buttonCalculate.setOnClickListener {
            val priceText = editPrice.text.toString().trim()
            val countText = editCount.text.toString().trim()

            if (priceText.isEmpty() || countText.isEmpty()) {
                textResult.text = "Заполните все поля"
                return@setOnClickListener
            }

            val price = priceText.toDoubleOrNull()
            val count = countText.toIntOrNull()

            if (price == null || count == null || price <= 0 || count <= 0) {
                textResult.text = "Введите корректные числовые значения"
                return@setOnClickListener
            }

            val total = price * count
            textResult.text = "Количество: $count\nИтого: %.2f руб.".format(total)
        }
    }
}
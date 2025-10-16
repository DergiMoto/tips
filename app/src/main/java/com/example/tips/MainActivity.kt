package com.example.tips

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var seekBar: SeekBar
    private lateinit var percentNum: EditText
    private lateinit var basePrice: EditText
    private lateinit var tipNum: TextView
    private lateinit var totalNum: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        seekBar = findViewById(R.id.bar)
        percentNum = findViewById(R.id.percentNum)
        basePrice = findViewById(R.id.basePrice)
        tipNum = findViewById(R.id.tipNum)
        totalNum = findViewById(R.id.totalNum)

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                percentNum.setText("$progress%")
                calculateTip()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        percentNum.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val text = s.toString()
                if (text.isNotEmpty()) {
                    val value = text.replace("%", "").toIntOrNull()
                    if (value != null && value in 0..100) {
                        seekBar.progress = value
                    }
                }
                calculateTip()
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        basePrice.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                calculateTip()
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun calculateTip() {
        val basePriceValue = basePrice.text.toString().toDoubleOrNull() ?: 0.0
        val tipPercentage = seekBar.progress

        val tipAmount = basePriceValue * tipPercentage / 100
        val totalAmount = basePriceValue + tipAmount

        tipNum.text = String.format("%.2f", tipAmount)
        totalNum.text = String.format("%.2f", totalAmount)
    }
}
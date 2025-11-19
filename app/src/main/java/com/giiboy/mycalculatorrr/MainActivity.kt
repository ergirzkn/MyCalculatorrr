package com.giiboy.mycalculatorrr

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var workingsTV: TextView
    private lateinit var resultsTV: TextView

    private var workings: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        workingsTV = findViewById(R.id.workingsTV)
        resultsTV = findViewById(R.id.ResultsTV)

        // Tombol angka dan titik
        val button0 = findViewById<Button>(R.id.button0)
        val button1 = findViewById<Button>(R.id.button1)
        val button2 = findViewById<Button>(R.id.button2)
        val button3 = findViewById<Button>(R.id.button3)
        val button4 = findViewById<Button>(R.id.button4)
        val button5 = findViewById<Button>(R.id.button5)
        val button6 = findViewById<Button>(R.id.button6)
        val button7 = findViewById<Button>(R.id.button7)
        val button8 = findViewById<Button>(R.id.button8)
        val button9 = findViewById<Button>(R.id.button9)
        val buttonDot = findViewById<Button>(R.id.buttonDot)

        // Tombol operator
        val buttonAdd = findViewById<Button>(R.id.buttonAdd)
        val buttonSubtract = findViewById<Button>(R.id.buttonSubtract)
        val buttonMultiply = findViewById<Button>(R.id.buttonMultiply)
        val buttonDivide = findViewById<Button>(R.id.buttonDivide)

        val buttonClear = findViewById<Button>(R.id.buttonClear)
        val buttonBackspace = findViewById<Button>(R.id.buttonBackspace)
        val buttonEquals = findViewById<Button>(R.id.buttonEquals)

        // Set klik listener untuk tombol angka dan titik
        val numberClickListener = View.OnClickListener {
            val button = it as Button
            appendOnExpression(button.text.toString(), canClear = true)
        }

        button0.setOnClickListener(numberClickListener)
        button1.setOnClickListener(numberClickListener)
        button2.setOnClickListener(numberClickListener)
        button3.setOnClickListener(numberClickListener)
        button4.setOnClickListener(numberClickListener)
        button5.setOnClickListener(numberClickListener)
        button6.setOnClickListener(numberClickListener)
        button7.setOnClickListener(numberClickListener)
        button8.setOnClickListener(numberClickListener)
        button9.setOnClickListener(numberClickListener)
        buttonDot.setOnClickListener(numberClickListener)

        // Set klik listener untuk tombol operator, dengan canClear = false agar hasil tidak hilang saat tekan operator
        val operatorClickListener = View.OnClickListener {
            val button = it as Button
            // ganti "x" jadi "*" untuk ekspresi matematika
            val operator = if(button.text.toString() == "x") "*" else button.text.toString()
            appendOnExpression(operator, canClear = false)
        }

        buttonAdd.setOnClickListener(operatorClickListener)
        buttonSubtract.setOnClickListener(operatorClickListener)
        buttonMultiply.setOnClickListener(operatorClickListener)
        buttonDivide.setOnClickListener(operatorClickListener)

        // Clear All
        buttonClear.setOnClickListener {
            workings = ""
            workingsTV.text = ""
            resultsTV.text = ""
        }

        // Backspace
        buttonBackspace.setOnClickListener {
            if (workings.isNotEmpty()) {
                workings = workings.dropLast(1)
                workingsTV.text = workings
            }
        }

        // Equals
        buttonEquals.setOnClickListener {
            calculateResult()
        }
    }

    private fun appendOnExpression(string: String, canClear: Boolean) {
        if (resultsTV.text.isNotEmpty()) {
            workings = ""
            resultsTV.text = ""
        }
        workings += string
        workingsTV.text = workings
    }

    private fun calculateResult() {
        try {
            val expression = ExpressionBuilder(workings).build()
            val result = expression.evaluate()
            val longResult = result.toLong()
            if (result == longResult.toDouble()) {
                resultsTV.text = longResult.toString()
            } else {
                resultsTV.text = result.toString()
            }
        } catch (ex: Exception) {
            resultsTV.text = "Error"
            ex.printStackTrace()
        }
    }
}

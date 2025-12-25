package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var currentInput = ""
    private var operator = ""
    private var firstOperand = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener { button ->
                onNumberClick((button as Button).text.toString())
            }
        }

        // Operator buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("*") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("/") }

        // Special buttons
        findViewById<Button>(R.id.btnEquals).setOnClickListener { onEqualsClick() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { onClearClick() }
        findViewById<Button>(R.id.btnDecimal).setOnClickListener { onDecimalClick() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            currentInput = number
            isNewOperation = false
        } else {
            currentInput += number
        }
        updateDisplay(currentInput)
    }

    private fun onOperatorClick(op: String) {
        if (currentInput.isNotEmpty()) {
            if (operator.isNotEmpty()) {
                // If there's already an operator, calculate the result first
                onEqualsClick()
            } else {
                firstOperand = currentInput.toDoubleOrNull() ?: 0.0
            }
            operator = op
            isNewOperation = true
        }
    }

    private fun onEqualsClick() {
        if (currentInput.isEmpty() || operator.isEmpty()) return

        val secondOperand = currentInput.toDoubleOrNull() ?: 0.0
        val result = when (operator) {
            "+" -> firstOperand + secondOperand
            "-" -> firstOperand - secondOperand
            "*" -> firstOperand * secondOperand
            "/" -> {
                if (secondOperand != 0.0) {
                    firstOperand / secondOperand
                } else {
                    updateDisplay("Error")
                    resetCalculator()
                    return
                }
            }
            else -> secondOperand
        }

        // Format result to remove unnecessary decimals
        val resultString = if (result % 1.0 == 0.0) {
            result.toInt().toString()
        } else {
            String.format("%.8f", result).trimEnd('0').trimEnd('.')
        }

        updateDisplay(resultString)
        currentInput = resultString
        operator = ""
        firstOperand = result
        isNewOperation = true
    }

    private fun onClearClick() {
        resetCalculator()
        updateDisplay("0")
    }

    private fun onDecimalClick() {
        if (isNewOperation) {
            currentInput = "0."
            isNewOperation = false
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
        updateDisplay(currentInput)
    }

    private fun resetCalculator() {
        currentInput = ""
        operator = ""
        firstOperand = 0.0
        isNewOperation = true
    }

    private fun updateDisplay(value: String) {
        tvDisplay.text = value
    }
}

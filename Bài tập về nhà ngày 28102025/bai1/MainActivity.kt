package com.example.myapplication   // <-- phải trùng với package trong AndroidManifest và thư mục

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var txtDisplay: TextView
    private var currentInput = ""
    private var operator = ""
    private var firstOperand: Int? = null
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator) // hoặc activity_main nếu bạn dùng file đó

        txtDisplay = findViewById(R.id.txtDisplay)

        val digitIds: List<Int> = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        // Gõ kiểu rõ ràng để tránh lỗi "Cannot infer type for this parameter"
        digitIds.forEach { id: Int ->
            val b: Button = findViewById(id)
            b.setOnClickListener { v ->
                if (isNewOperation) { txtDisplay.text = ""; isNewOperation = false }
                currentInput += (v as Button).text.toString()
                txtDisplay.text = currentInput
            }
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener { setOperator("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { setOperator("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { setOperator("x") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { setOperator("/") }
        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculate() }

        findViewById<Button>(R.id.btnCE).setOnClickListener { currentInput = ""; txtDisplay.text = "0" }
        findViewById<Button>(R.id.btnC).setOnClickListener {
            firstOperand = null; operator = ""; currentInput = ""; txtDisplay.text = "0"
        }
        findViewById<Button>(R.id.btnBS).setOnClickListener {
            if (currentInput.isNotEmpty()) {
                currentInput = currentInput.dropLast(1)
                txtDisplay.text = if (currentInput.isEmpty()) "0" else currentInput
            }
        }
    }

    private fun setOperator(op: String) {
        if (currentInput.isNotEmpty()) {
            firstOperand = currentInput.toInt()
            operator = op
            currentInput = ""
        }
    }

    private fun calculate() {
        if (firstOperand == null || operator.isEmpty() || currentInput.isEmpty()) return
        val b = currentInput.toInt()
        val a = firstOperand!!
        val result = when (operator) {
            "+" -> a + b
            "-" -> a - b
            "x" -> a * b
            "/" -> if (b != 0) a / b else 0
            else -> 0
        }
        txtDisplay.text = result.toString()
        currentInput = result.toString()
        operator = ""
        firstOperand = null
        isNewOperation = true
    }
}

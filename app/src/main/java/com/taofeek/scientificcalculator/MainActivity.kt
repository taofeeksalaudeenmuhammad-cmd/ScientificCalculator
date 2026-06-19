package com.taofeek.scientificcalculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    private lateinit var et1: EditText
    private lateinit var et2: EditText
    private lateinit var txtResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        et1 = findViewById(R.id.et1)
        et2 = findViewById(R.id.et2)
        txtResult = findViewById(R.id.txtResult)

        // BASIC OPS
        findViewById<Button>(R.id.btnAdd).setOnClickListener { op("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { op("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { op("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { op("/") }

        // TRIG
        findViewById<Button>(R.id.btnSin).setOnClickListener { single { sin(it) } }
        findViewById<Button>(R.id.btnCos).setOnClickListener { single { cos(it) } }
        findViewById<Button>(R.id.btnTan).setOnClickListener { single { tan(it) } }

        // HYPERBOLIC
        findViewById<Button>(R.id.btnSinh).setOnClickListener { single { sinh(it) } }
        findViewById<Button>(R.id.btnCosh).setOnClickListener { single { cosh(it) } }
        findViewById<Button>(R.id.btnTanh).setOnClickListener { single { tanh(it) } }

        // OTHER SCIENTIFIC
        findViewById<Button>(R.id.btnSqrt).setOnClickListener { single {
            if (it < 0) Double.NaN else sqrt(it)
        }}

        findViewById<Button>(R.id.btnLog).setOnClickListener { single {
            if (it <= 0) Double.NaN else log10(it)
        }}

        findViewById<Button>(R.id.btnPow).setOnClickListener {
            val a = et1.text.toString().toDoubleOrNull()
            val b = et2.text.toString().toDoubleOrNull()
            if (a != null && b != null)
                txtResult.text = "Result: ${a.pow(b)}"
        }

        // nPr / nCr
        findViewById<Button>(R.id.btnNpr).setOnClickListener { comb(false) }
        findViewById<Button>(R.id.btnNcr).setOnClickListener { comb(true) }

        // STATISTICS
        findViewById<Button>(R.id.btnMean).setOnClickListener { stats(true) }
        findViewById<Button>(R.id.btnMedian).setOnClickListener { stats(false) }

        // MATRIX 2x2 determinant
        findViewById<Button>(R.id.btnDet).setOnClickListener {
            val nums = et1.text.toString().split(",").mapNotNull { it.toDoubleOrNull() }
            if (nums.size == 4) {
                val det = nums[0]*nums[3] - nums[1]*nums[2]
                txtResult.text = "Determinant: $det"
            }
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            et1.text.clear()
            et2.text.clear()
            txtResult.text = "Result: 0"
        }
    }

    // BASIC OPS
    private fun op(symbol: String) {
        val a = et1.text.toString().toDoubleOrNull()
        val b = et2.text.toString().toDoubleOrNull()

        if (a == null || b == null) return

        val res = when(symbol){
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> if (b == 0.0) Double.NaN else a / b
            else -> 0.0
        }

        txtResult.text = "Result: $res"
    }

    // SINGLE INPUT FUNCTIONS
    private fun single(func: (Double) -> Double) {
        val x = et1.text.toString().toDoubleOrNull() ?: return
        txtResult.text = "Result: ${func(Math.toRadians(x))}"
    }

    // nCr / nPr
    private fun comb(isNcr: Boolean) {
        val n = et1.text.toString().toIntOrNull()
        val r = et2.text.toString().toIntOrNull()
        if (n == null || r == null) return

        val result = factorial(n) / if (isNcr)
            (factorial(r) * factorial(n - r))
        else
            factorial(n - r)

        txtResult.text = "Result: $result"
    }

    private fun factorial(n: Int): Long {
        return if (n <= 1) 1 else n * factorial(n - 1)
    }

    // STATISTICS
    private fun stats(mean: Boolean) {
        val list = et1.text.toString().split(",").mapNotNull { it.toDoubleOrNull() }
        if (list.isEmpty()) return

        val result = if (mean) list.average() else {
            val sorted = list.sorted()
            val mid = sorted.size / 2
            if (sorted.size % 2 == 0)
                (sorted[mid - 1] + sorted[mid]) / 2
            else
                sorted[mid]
        }

        txtResult.text = "Result: $result"
    }
}
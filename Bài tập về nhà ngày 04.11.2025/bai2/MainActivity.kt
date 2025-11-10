package com.example.myapplication

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var resultsList: ArrayList<Int>
    private lateinit var listAdapter: ArrayAdapter<Int>

    // Gom nhóm tất cả radio button để chỉ cho phép chọn 1
    private lateinit var allRadioButtons: List<RadioButton>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Danh sách RadioButton
        allRadioButtons = listOf(
            binding.rbOdd, binding.rbEven, binding.rbPrime,
            binding.rbPerfect, binding.rbSquare, binding.rbFibonacci
        )

        // Thiết lập ListView
        resultsList = ArrayList()
        listAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, resultsList)
        binding.listViewResults.adapter = listAdapter

        setupListeners()
        updateList()
    }

    private fun setupListeners() {
        // Khi người dùng nhập số
        binding.editTextNumber.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateList()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Khi chọn loại số
        allRadioButtons.forEach { radio ->
            radio.setOnClickListener { clicked ->
                // Hủy chọn tất cả
                allRadioButtons.forEach { it.isChecked = false }
                // Giữ lại nút được bấm
                (clicked as RadioButton).isChecked = true
                updateList()
            }
        }
    }

    private fun updateList() {
        resultsList.clear()

        val n = binding.editTextNumber.text.toString().toIntOrNull() ?: 0

        if (n <= 0) {
            showNoResults()
            return
        }

        // Tính toán danh sách kết quả
        if (binding.rbFibonacci.isChecked) {
            generateFibonacci(n)
        } else {
            for (i in 0 until n) {
                val match = when {
                    binding.rbOdd.isChecked -> i % 2 != 0
                    binding.rbEven.isChecked -> i % 2 == 0
                    binding.rbPrime.isChecked -> isPrime(i)
                    binding.rbPerfect.isChecked -> isPerfect(i)
                    binding.rbSquare.isChecked -> isSquare(i)
                    else -> false
                }
                if (match) resultsList.add(i)
            }
        }

        // Cập nhật hiển thị
        if (resultsList.isEmpty()) {
            showNoResults()
        } else {
            binding.tvNoResults.visibility = View.GONE
            binding.listViewResults.visibility = View.VISIBLE
            listAdapter.notifyDataSetChanged()
        }
    }

    private fun showNoResults() {
        binding.tvNoResults.visibility = View.VISIBLE
        binding.listViewResults.visibility = View.GONE
    }

    // ===== Các hàm kiểm tra =====
    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }

    private fun isPerfect(n: Int): Boolean {
        if (n <= 1) return false
        var sum = 1
        for (i in 2..sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) {
                sum += i
                if (i * i != n) sum += n / i
            }
        }
        return sum == n
    }

    private fun isSquare(n: Int): Boolean {
        val r = sqrt(n.toDouble()).toInt()
        return r * r == n
    }

    private fun generateFibonacci(max: Int) {
        var a = 0
        var b = 1
        while (a < max) {
            resultsList.add(a)
            val temp = a + b
            a = b
            b = temp
        }
    }
}

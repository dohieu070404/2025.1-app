package com.example.myapplication

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var isUpdating = false

    // Tỷ giá cố định
    private val exchangeRates = mapOf(
        "VND" to 25454.50,
        "USD" to 1.0,
        "EUR" to 0.92,
        "JPY" to 157.50,
        "GBP" to 0.79,
        "AUD" to 1.50,
        "CAD" to 1.37,
        "CHF" to 0.89,
        "CNY" to 7.25,
        "HKD" to 7.81,
        "KRW" to 1380.00
    )

    private val decimalFormat = DecimalFormat("#.##")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()
        setupListeners()

        // Giá trị mặc định
        val currencies = exchangeRates.keys.toList()
        binding.spinnerFrom.setSelection(currencies.indexOf("USD"))
        binding.spinnerTo.setSelection(currencies.indexOf("VND"))
        binding.editTextFrom.setText("1")
    }

    private fun setupSpinners() {
        val currencies = exchangeRates.keys.toList()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.spinnerFrom.adapter = adapter
        binding.spinnerTo.adapter = adapter
    }

    private fun setupListeners() {
        // Khi nhập ở ô "From"
        binding.editTextFrom.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (!isUpdating && binding.editTextFrom.isFocused) performConversion(true)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Khi nhập ở ô "To"
        binding.editTextTo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (!isUpdating && binding.editTextTo.isFocused) performConversion(false)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Khi thay đổi chọn Spinner
        val spinnerListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                performConversion(true)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.spinnerFrom.onItemSelectedListener = spinnerListener
        binding.spinnerTo.onItemSelectedListener = spinnerListener
    }

    private fun performConversion(fromIsSource: Boolean) {
        isUpdating = true

        try {
            val fromCurrency = binding.spinnerFrom.selectedItem.toString()
            val toCurrency = binding.spinnerTo.selectedItem.toString()
            val rateFrom = exchangeRates[fromCurrency]!!
            val rateTo = exchangeRates[toCurrency]!!

            val sourceEdit = if (fromIsSource) binding.editTextFrom else binding.editTextTo
            val targetEdit = if (fromIsSource) binding.editTextTo else binding.editTextFrom

            val amountStr = sourceEdit.text.toString()
            if (amountStr.isEmpty() || amountStr == ".") {
                targetEdit.text.clear()
                isUpdating = false
                return
            }

            val amount = amountStr.toDouble()
            val result = if (fromIsSource) (amount / rateFrom) * rateTo else (amount / rateTo) * rateFrom

            targetEdit.setText(decimalFormat.format(result))
        } catch (_: Exception) {
            val target = if (fromIsSource) binding.editTextTo else binding.editTextFrom
            target.text.clear()
        }

        isUpdating = false
    }
}

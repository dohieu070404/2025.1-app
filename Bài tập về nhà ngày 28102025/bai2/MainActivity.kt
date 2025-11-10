package com.example.myapplication

import android.graphics.Color
import android.graphics.drawable.Drawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet

class MainActivity : AppCompatActivity() {

    private lateinit var firstNameText: EditText
    private lateinit var lastNameText: EditText
    private lateinit var birthdayText: EditText
    private lateinit var addressText: EditText
    private lateinit var emailText: EditText

    private lateinit var genderGroup: RadioGroup
    private lateinit var genderLabel: TextView
    private lateinit var checkBox: CheckBox

    private lateinit var birthdaySelectButton: Button
    private lateinit var registerButton: Button

    private lateinit var rootLayout: ConstraintLayout
    private lateinit var calendarView: CalendarView

    private lateinit var normalBackground: Drawable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- Ánh xạ view ---
        rootLayout = findViewById(R.id.main)

        firstNameText = findViewById(R.id.firstNameText)
        lastNameText = findViewById(R.id.lastNameText)
        birthdayText = findViewById(R.id.birthdayText)
        addressText = findViewById(R.id.addressText)
        emailText = findViewById(R.id.emailText)

        genderGroup = findViewById(R.id.genderGroup)
        genderLabel = findViewById(R.id.genderLabel)
        checkBox = findViewById(R.id.checkBox)

        birthdaySelectButton = findViewById(R.id.birthdaySelectButton)
        registerButton = findViewById(R.id.registerButton)

        normalBackground = firstNameText.background

        // --- Thêm CalendarView bằng code ---
        calendarView = CalendarView(this).apply {
            id = View.generateViewId()
            visibility = View.GONE
        }
        rootLayout.addView(calendarView)

        // --- Ràng buộc CalendarView dưới ô Birthday ---
        val set = ConstraintSet()
        set.clone(rootLayout)
        set.connect(
            calendarView.id,
            ConstraintSet.TOP,
            R.id.birthdayText,
            ConstraintSet.BOTTOM,
            16
        )
        set.connect(
            calendarView.id,
            ConstraintSet.START,
            ConstraintSet.PARENT_ID,
            ConstraintSet.START,
            16
        )
        set.connect(
            calendarView.id,
            ConstraintSet.END,
            ConstraintSet.PARENT_ID,
            ConstraintSet.END,
            16
        )
        set.applyTo(rootLayout)

        // --- Khi nhấn nút Select ---
        birthdaySelectButton.setOnClickListener {
            calendarView.visibility =
                if (calendarView.visibility == View.GONE) View.VISIBLE else View.GONE
        }

        // --- Khi chọn ngày ---
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val date = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)
            birthdayText.setText(date)
            calendarView.visibility = View.GONE
        }

        // --- Nút Register ---
        registerButton.setOnClickListener {
            validateForm()
        }
    }

    private fun resetErrorStyles() {
        val editTexts = arrayOf(firstNameText, lastNameText, birthdayText, addressText, emailText)
        for (et in editTexts) et.background = normalBackground
        genderLabel.setTextColor(Color.BLACK)
        checkBox.setTextColor(Color.BLACK)
    }

    private fun validateForm() {
        resetErrorStyles()
        var isValid = true

        if (firstNameText.text.isNullOrBlank()) {
            firstNameText.setBackgroundColor(Color.RED)
            isValid = false
        }
        if (lastNameText.text.isNullOrBlank()) {
            lastNameText.setBackgroundColor(Color.RED)
            isValid = false
        }
        if (birthdayText.text.isNullOrBlank()) {
            birthdayText.setBackgroundColor(Color.RED)
            isValid = false
        }
        if (addressText.text.isNullOrBlank()) {
            addressText.setBackgroundColor(Color.RED)
            isValid = false
        }
        if (emailText.text.isNullOrBlank()) {
            emailText.setBackgroundColor(Color.RED)
            isValid = false
        }
        if (genderGroup.checkedRadioButtonId == -1) {
            genderLabel.setTextColor(Color.RED)
            isValid = false
        }
        if (!checkBox.isChecked) {
            checkBox.setTextColor(Color.RED)
            isValid = false
        }

        Toast.makeText(
            this,
            if (isValid) "Register success!" else "Please fill all required fields.",
            Toast.LENGTH_SHORT
        ).show()
    }
}

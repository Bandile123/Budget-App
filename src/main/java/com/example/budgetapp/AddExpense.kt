package com.example.budgetapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddExpenseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        val amount = findViewById<EditText>(R.id.amount)
        val category = findViewById<EditText>(R.id.category)
        val saveBtn = findViewById<Button>(R.id.saveBtn)

        saveBtn.setOnClickListener {
            val expense = Expense(
                amount = amount.text.toString().toDouble(),
                date = Date(),
                startTime = startTime.text.toString(),
                endTime = endTime.text.toString(),
                description = description.text.toString(),
                categoryId = selectedCategoryId,
                photoUri = photoPath
            )
            db.expenseDao().insert(expense)
            Toast.makeText(this, "Expense Saved!", Toast.LENGTH_SHORT).show()
        }

    }
}
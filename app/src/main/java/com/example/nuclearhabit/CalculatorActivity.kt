package com.example.nuclearhabit
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {

    private fun addResult(text: String) {

        val resultContainer =
            findViewById<LinearLayout>(R.id.resultContainer)

        val resultText = TextView(this)

        resultText.text = text
        resultText.textSize = 17f

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.setMargins(0, 8, 0, 8)

        resultText.layoutParams = params

        resultContainer.addView(resultText)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_calculator)

        val personContainer =
            findViewById<LinearLayout>(R.id.personContainer)

        val addPersonButton =
            findViewById<Button>(R.id.addPersonButton)

        val calculateButton =
            findViewById<Button>(R.id.calculateButton)

        val resultContainer =
            findViewById<LinearLayout>(R.id.resultContainer)


        // ADD PERSON

        addPersonButton.setOnClickListener {

            val row = LinearLayout(this)

            row.orientation = LinearLayout.HORIZONTAL

            val nameInput = EditText(this)

            nameInput.hint = "Name"

            nameInput.layoutParams =
                LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )


            val expenseInput = EditText(this)
            val resultContainer =
                findViewById<LinearLayout>(R.id.resultContainer)

            expenseInput.hint = "Expense"

            expenseInput.inputType =
                android.text.InputType.TYPE_CLASS_NUMBER or
                        android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL

            expenseInput.layoutParams =
                LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )


            row.addView(nameInput)

            row.addView(expenseInput)

            personContainer.addView(row)
        }


        // CALCULATE

        calculateButton.setOnClickListener {

            resultContainer.removeAllViews()

            var totalPersonExpense = 0.0
            var personCount = 0

            // Read every person
            for (i in 0 until personContainer.childCount) {

                val row = personContainer.getChildAt(i) as LinearLayout

                val nameInput = row.getChildAt(0) as EditText
                val expenseInput = row.getChildAt(1) as EditText

                val name = nameInput.text.toString()
                val expense = expenseInput.text.toString().toDoubleOrNull() ?: 0.0

                if (name.isNotBlank()) {

                    totalPersonExpense += expense
                    personCount++

                    val personText = TextView(this)

                    personText.text = "$name : ₹$expense"
                    personText.textSize = 18f

                    resultContainer.addView(personText)
                }
            }

            // Main expense
            val mainExpense =
                findViewById<EditText>(R.id.mainExpenseInput)

            val mainExpenseValue =
                mainExpense.text.toString().toDoubleOrNull() ?: 0.0


            // Other expense
            val otherExpense =
                findViewById<EditText>(R.id.otherExpenseInput)

            val otherExpenseValue =
                otherExpense.text.toString().toDoubleOrNull() ?: 0.0


            // Total
            val totalExpense =
                totalPersonExpense + mainExpenseValue + otherExpenseValue


            // Show expenses
            addResult("Main expense : ₹$mainExpenseValue")
            addResult("Other expense : ₹$otherExpenseValue")
            addResult("")
            addResult("Total expense : ₹$totalExpense")


            // Calculate each person's share
            if (personCount > 0) {

                val eachPerson =
                    totalExpense / personCount

                addResult("Each person : ₹$eachPerson")
                addResult("")


                // Calculate who owes / receives
                for (i in 0 until personContainer.childCount) {

                    val row =
                        personContainer.getChildAt(i) as LinearLayout

                    val nameInput =
                        row.getChildAt(0) as EditText

                    val expenseInput =
                        row.getChildAt(1) as EditText

                    val name =
                        nameInput.text.toString()

                    val expense =
                        expenseInput.text.toString()
                            .toDoubleOrNull() ?: 0.0

                    if (name.isNotBlank()) {

                        val difference =
                            eachPerson - expense

                        addResult(
                            "$name : ₹$difference"
                        )
                    }
                }
            }
        }
    }
}
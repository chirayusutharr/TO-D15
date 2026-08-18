package com.example.nuclearhabit
import android.widget.Button
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import java.io.File
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.appcompat.app.AppCompatActivity
import android.app.AlertDialog
import java.sql.Date
import android.widget.ImageButton
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var taskContainer: LinearLayout

    fun addTaskToScreen(task: String, date: String) {

        val taskRow = LinearLayout(this)
        taskRow.orientation = LinearLayout.HORIZONTAL

        val taskText = TextView(this)
        taskText.text = task
        taskText.textSize = 20f
        val textParams = LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            1f
        )

        taskText.layoutParams = textParams

        val deleteButton = Button(this)
        deleteButton.text = "Delete"

        taskRow.addView(taskText)
        taskRow.addView(deleteButton)

        taskContainer.addView(taskRow)

        deleteButton.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Delete Task")
                .setMessage("Are you sure you want to delete this task?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete") { _, _ ->

                    taskContainer.removeView(taskRow)
                    deleteTask(task)

                }
                .show()
        }
    }

    fun deleteTask(task: String) {

        val file = File(filesDir, "tasks.txt")

        if (!file.exists()) {
            return
        }

        val tasks = file
            .readLines()
            .toMutableList()

        tasks.remove(task)

        file.writeText(
            if (tasks.isEmpty()) "" else tasks.joinToString("\n") + "\n"
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val button = findViewById<Button>(R.id.addButton)
        val calculatorButton =
            findViewById<ImageButton>(R.id.calculatorButton)

        val input = findViewById<EditText>(R.id.taskInput)
        taskContainer = findViewById(R.id.taskLayout)

//        Read file
        if (File(filesDir, "tasks.txt").exists()) {

            val tasks = openFileInput("tasks.txt")
                .bufferedReader()
                .readLines()

            println("SAVED TASKS = $tasks")


            for (task in tasks) {
                val date = LocalDate.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                addTaskToScreen(task, date)
            }
        }

//        ADD NEW TASK


        button.setOnClickListener {
            if (input.text.isNotBlank()) {
                val task = input.text.toString()

                val date = LocalDate.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))

                addTaskToScreen(task, date)

                 // SAVE TASK
                openFileOutput("tasks.txt", MODE_APPEND).use { output ->
                    output.write("$task\n".toByteArray())
                }
                input.text.clear()
            }

        }
        calculatorButton.setOnClickListener {

            val intent = Intent(this, CalculatorActivity::class.java)

            startActivity(intent)
        }

    }
}
package com.example.thirteenthappassignment

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.thirteenthappassignment.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.question1.setOnClickListener {
            val answers = arrayOf("Hydrogen", "Water", "None of these")
            var selectedAnswer = -1 // No selection by default

            val builder = AlertDialog.Builder(this)
            builder.setTitle("Answer")
            builder.setIcon(R.drawable.ic_baseline_question_answer_24)

            builder.setSingleChoiceItems(answers, selectedAnswer) { _, which ->
                selectedAnswer = which
            }

            builder.setPositiveButton("Submit") { _, _ ->
                if (selectedAnswer != -1) {
                    Toast.makeText(
                        this,
                        "Your answer is: ${answers[selectedAnswer]}",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(this, "No answer selected", Toast.LENGTH_SHORT).show()
                }
            }

            builder.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }

            builder.show()
        }
    }
}

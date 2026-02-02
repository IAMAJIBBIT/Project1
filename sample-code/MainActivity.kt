package com.example.wordle

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var wordToGuess: String
    private var guessCount = 0
    private val maxGuesses = 3

    private lateinit var guessInput: EditText
    private lateinit var submitButton: Button
    private lateinit var answerText: TextView
    private lateinit var guessTextViews: List<TextView>
    private lateinit var resultTextViews: List<TextView>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        guessInput = findViewById(R.id.guessInput)
        submitButton = findViewById(R.id.submitButton)
        answerText = findViewById(R.id.answerText)

        guessTextViews = listOf(
            findViewById(R.id.guess1Text),
            findViewById(R.id.guess2Text),
            findViewById(R.id.guess3Text)
        )
        resultTextViews = listOf(
            findViewById(R.id.result1Text),
            findViewById(R.id.result2Text),
            findViewById(R.id.result3Text)
        )

        wordToGuess = FourLetterWordList.getRandomFourLetterWord()
        answerText.text = "Answer: $wordToGuess"
        answerText.visibility = View.GONE

        submitButton.setOnClickListener {
            handleSubmit()
        }
    }

    private fun handleSubmit() {
        if (guessCount >= maxGuesses) {
            Toast.makeText(this, "No more guesses left.", Toast.LENGTH_SHORT).show()
            return
        }

        val guess = guessInput.text.toString().trim().uppercase()
        if (guess.length != 4) {
            Toast.makeText(this, "Enter exactly 4 letters.", Toast.LENGTH_SHORT).show()
            return
        }

        guessTextViews[guessCount].text = "Guess ${guessCount + 1}: $guess"
        resultTextViews[guessCount].text = "Result: ${checkGuess(guess)}"
        guessCount += 1

        guessInput.text.clear()
        guessInput.clearFocus()
        hideKeyboard()

        if (guessCount >= maxGuesses) {
            submitButton.isEnabled = false
            answerText.visibility = View.VISIBLE
        }
    }

    private fun hideKeyboard() {
        val view = currentFocus ?: return
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }

    /**
     * Returns a String of 'O', '+', and 'X', where:
     *   'O' represents the right letter in the right place
     *   '+' represents the right letter in the wrong place
     *   'X' represents a letter not in the target word
     */
    private fun checkGuess(guess: String): String {
        var result = ""
        for (i in 0..3) {
            result += when {
                guess[i] == wordToGuess[i] -> "O"
                guess[i] in wordToGuess -> "+"
                else -> "X"
            }
        }
        return result
    }
}

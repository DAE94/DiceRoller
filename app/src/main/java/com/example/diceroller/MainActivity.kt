package com.example.diceroller

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * This activity allows the user to roll a dice and view the result
 * on the screen.
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        val rollButton: Button = findViewById(R.id.button)
        rollButton.setOnClickListener {
            val toast = Toast.makeText(this, "Dice Rolled!", Toast.LENGTH_SHORT)
            toast.show()
            rollDice()
        }
        // Do a dice roll when the app starts
        rollDice()

    }

    /**
     * Roll the dice and update the screen with the result.
     */
    private fun rollDice() {
        // Create new Dice object with 6 sides and roll it
        val dice = Dice(6)
        val diceRoll = dice.roll()
        val diceRoll2 = dice.roll()

        // Update the screen with the dice roll
//        val resultTextView: TextView = findViewById(R.id.textView)
//        resultTextView.text = diceRoll.toString()

        // Find the ImageView in the layout
        val diceImage: ImageView = findViewById(R.id.imageView)
        val smallDiceImage : ImageView = findViewById(R.id.imageView2)

        // Determine which drawable resource ID to use based on the dice roll
        val drawableResource = when (diceRoll) {
            1 -> R.drawable.__dice_1
            2 -> R.drawable.__dice_2
            3 -> R.drawable.__dice_3
            4 -> R.drawable.__dice_4
            5 -> R.drawable.__dice_5
            else -> R.drawable.__dice_6
        }
        val smallDrawableResource = when (diceRoll2) {
            1 -> R.drawable.__dice_1
            2 -> R.drawable.__dice_2
            3 -> R.drawable.__dice_3
            4 -> R.drawable.__dice_4
            5 -> R.drawable.__dice_5
            else -> R.drawable.__dice_6
        }


        // Update the ImageView with the correct drawable resource ID
        diceImage.setImageResource(drawableResource)
        smallDiceImage.setImageResource(smallDrawableResource)



        // Update the content description
        diceImage.contentDescription = diceRoll.toString()
        smallDiceImage.contentDescription = diceRoll2.toString()
    }
}

class Dice(val numSides: Int) {

    fun roll(): Int {
        return (1..numSides).random()
    }
}
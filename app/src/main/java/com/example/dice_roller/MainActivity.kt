package com.example.dice_roller

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val rollButton: Button = findViewById(R.id.button)
        val diceImage: ImageView = findViewById(R.id.diceImage)

        rollButton.setOnClickListener {
            val randomNumber = Random.nextInt(1, 7)

            val imageResource = when (randomNumber) {
                1 -> R.drawable.dice_1
                2 -> R.drawable.dice_2
                3 -> R.drawable.dice_3
                4 -> R.drawable.dice_4
                5 -> R.drawable.dice_5
                else -> R.drawable.dice_6
            }


            diceImage.setImageResource(imageResource)


        }
    }
}
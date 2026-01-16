package com.example.iamrich2

import android.os.Bundle
import android.util.Log
import android.view.View

import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var titleText: TextView
    private lateinit var myDiamondImage: ImageView
    private lateinit var myButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        titleText = findViewById(R.id.titleTextView)
        myDiamondImage = findViewById(R.id.diamondView)
        myButton = findViewById(R.id.richButton)

        myButton.setOnClickListener {
            Toast.makeText(this, "Clicked the button", Toast.LENGTH_LONG)
                .show()
            Log.d("button", "button clicked")
            myDiamondImage.visibility = View.VISIBLE
            val richString = "I am Rich!"
            //titleText.text=richString.toString()
            titleText.text = richString
            //test
        }


        }


    }

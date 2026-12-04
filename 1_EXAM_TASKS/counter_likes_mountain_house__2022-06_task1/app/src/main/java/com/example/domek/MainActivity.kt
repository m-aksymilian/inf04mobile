package com.example.domek

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var liczbaPolubien = 0
    lateinit var napisPolubienia: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        napisPolubienia = findViewById(R.id.napisPolubienia)

        val przyciskPolub = findViewById<Button>(R.id.przyciskPolub)
        val przyciskUsun = findViewById<Button>(R.id.przyciskUsun)

        przyciskPolub.setOnClickListener {
            polub()
        }
        przyciskUsun.setOnClickListener {
            usunPolubienie()
        }
    }

    fun polub() {
        liczbaPolubien++
        pokazPolubienia()
    }

    // licznik nie może zejść poniżej 0
    fun usunPolubienie() {
        if (liczbaPolubien > 0) {
            liczbaPolubien--
        }
        pokazPolubienia()
    }

    fun pokazPolubienia() {
        napisPolubienia.text = "$liczbaPolubien polubień"
    }
}

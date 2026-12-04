package com.example.urzadzenia

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var odkurzaczWlaczony = false

    lateinit var poleNumerPrania: EditText
    lateinit var napisNumerPrania: TextView
    lateinit var przyciskOdkurzacz: Button
    lateinit var napisOdkurzacz: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        poleNumerPrania = findViewById(R.id.poleNumerPrania)
        napisNumerPrania = findViewById(R.id.napisNumerPrania)
        przyciskOdkurzacz = findViewById(R.id.przyciskOdkurzacz)
        napisOdkurzacz = findViewById(R.id.napisOdkurzacz)

        val przyciskZatwierdz = findViewById<Button>(R.id.przyciskZatwierdz)
        przyciskZatwierdz.setOnClickListener {
            zatwierdzNumerPrania()
        }
        przyciskOdkurzacz.setOnClickListener {
            przelaczOdkurzacz()
        }
    }

    // numer z przedziału 1..12 zmienia napis, inny (albo pusty) nic nie zmienia
    fun zatwierdzNumerPrania() {
        val numer = poleNumerPrania.text.toString().toIntOrNull()
        if (numer != null && numer >= 1 && numer <= 12) {
            napisNumerPrania.text = "Numer prania: $numer"
        }
    }

    // każde kliknięcie zmienia stan na przeciwny
    fun przelaczOdkurzacz() {
        odkurzaczWlaczony = !odkurzaczWlaczony
        if (odkurzaczWlaczony) {
            przyciskOdkurzacz.text = "Wyłącz"
            napisOdkurzacz.text = "Odkurzacz włączony"
        } else {
            przyciskOdkurzacz.text = "Włącz"
            napisOdkurzacz.text = "Odkurzacz wyłączony"
        }
    }
}

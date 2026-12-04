package com.example.mojaaplikacja   // <- KEEP YOUR OWN package line from Android Studio, paste the rest below it

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // ===== POLA: dane aplikacji + kontrolki używane w kilku funkcjach =====
    lateinit var poleTekst: EditText
    lateinit var napisWynik: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ===== W onCreate: findViewById + podpięcie przycisków =====
        poleTekst = findViewById(R.id.poleTekst)
        napisWynik = findViewById(R.id.napisWynik)

        val przyciskOk = findViewById<Button>(R.id.przyciskOk)
        przyciskOk.setOnClickListener {
            zatwierdz()
        }
    }

    // ===== FUNKCJE: co robią przyciski =====
    fun zatwierdz() {
        val tekst = poleTekst.text.toString()
        napisWynik.text = "Wpisano: $tekst"
    }
}

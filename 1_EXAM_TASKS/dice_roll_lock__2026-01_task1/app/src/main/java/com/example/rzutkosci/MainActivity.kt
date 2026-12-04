package com.example.rzutkosci

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // indeks w tablicy = liczba oczek (kosc0 = pusta ściana)
    val plikiKosci = arrayOf(
        R.drawable.kosc0,
        R.drawable.kosc1,
        R.drawable.kosc2,
        R.drawable.kosc3,
        R.drawable.kosc4,
        R.drawable.kosc5,
        R.drawable.kosc6
    )
    val kosci = arrayOf(Kosc(), Kosc(), Kosc(), Kosc(), Kosc())

    lateinit var obrazyKosci: Array<ImageView>
    lateinit var napisSuma: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        obrazyKosci = arrayOf(
            findViewById(R.id.obrazKosc1),
            findViewById(R.id.obrazKosc2),
            findViewById(R.id.obrazKosc3),
            findViewById(R.id.obrazKosc4),
            findViewById(R.id.obrazKosc5)
        )
        napisSuma = findViewById(R.id.napisSuma)

        // każdy obraz dostaje swoją obsługę kliknięcia (numer = indeks kości)
        for (i in 0 until obrazyKosci.size) {
            obrazyKosci[i].setOnClickListener {
                zmienDostepnosc(i)
            }
        }

        val przyciskRzut = findViewById<Button>(R.id.przyciskRzut)
        przyciskRzut.setOnClickListener {
            rzut()
        }
    }

    // rzucają tylko dostępne kości, suma liczona ze wszystkich
    fun rzut() {
        var suma = 0
        for (i in 0 until kosci.size) {
            kosci[i].rzuc()
            obrazyKosci[i].setImageResource(plikiKosci[kosci[i].liczbaOczek])
            suma += kosci[i].liczbaOczek
        }
        napisSuma.text = suma.toString()
    }

    // dostępna -> niedostępna (50% przezroczystości) i z powrotem
    fun zmienDostepnosc(numer: Int) {
        if (kosci[numer].dostepna) {
            kosci[numer].dostepna = false
            obrazyKosci[numer].alpha = 0.5f
        } else {
            kosci[numer].dostepna = true
            obrazyKosci[numer].alpha = 1.0f
        }
    }
}

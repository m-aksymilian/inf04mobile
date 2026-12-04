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
    val grafikiKosci = arrayOf(
        R.drawable.kosc0,
        R.drawable.kosc1,
        R.drawable.kosc2,
        R.drawable.kosc3,
        R.drawable.kosc4,
        R.drawable.kosc5,
        R.drawable.kosc6
    )
    val kosci = arrayOf(Kosc(), Kosc(), Kosc(), Kosc(), Kosc())

    val obrazy = ArrayList<ImageView>()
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

        obrazy.add(findViewById(R.id.obrazKosc1))
        obrazy.add(findViewById(R.id.obrazKosc2))
        obrazy.add(findViewById(R.id.obrazKosc3))
        obrazy.add(findViewById(R.id.obrazKosc4))
        obrazy.add(findViewById(R.id.obrazKosc5))
        napisSuma = findViewById(R.id.napisSuma)

        // każdy obraz dostaje swoją obsługę kliknięcia (numer = indeks kości)
        for (i in 0 until obrazy.size) {
            obrazy[i].setOnClickListener {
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
            obrazy[i].setImageResource(grafikiKosci[kosci[i].liczbaOczek])
            suma += kosci[i].liczbaOczek
        }
        napisSuma.text = "$suma"
    }

    // dostępna -> niedostępna (50% przezroczystości) i z powrotem
    fun zmienDostepnosc(numer: Int) {
        kosci[numer].dostepna = !kosci[numer].dostepna
        if (kosci[numer].dostepna) {
            obrazy[numer].alpha = 1.0f
        } else {
            obrazy[numer].alpha = 0.5f
        }
    }
}

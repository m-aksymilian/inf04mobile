package com.example.obrazylicznik

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 22.06: licznik polubień
    var liczbaPolubien = 0

    // 24.06 / 26.01: kości (indeks w tablicy = liczba oczek, kosc0 = pusta ściana)
    val grafikiKosci = arrayOf(
        R.drawable.kosc0,
        R.drawable.kosc1,
        R.drawable.kosc2,
        R.drawable.kosc3,
        R.drawable.kosc4,
        R.drawable.kosc5,
        R.drawable.kosc6
    )
    val wylosowane = IntArray(5)
    val dostepne = arrayOf(true, true, true, true, true)
    var wynikGry = 0

    lateinit var napisPolubienia: TextView
    val obrazy = ArrayList<ImageView>()
    lateinit var napisWynikRzutu: TextView
    lateinit var napisWynikGry: TextView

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
        obrazy.add(findViewById(R.id.obrazKosc1))
        obrazy.add(findViewById(R.id.obrazKosc2))
        obrazy.add(findViewById(R.id.obrazKosc3))
        obrazy.add(findViewById(R.id.obrazKosc4))
        obrazy.add(findViewById(R.id.obrazKosc5))
        napisWynikRzutu = findViewById(R.id.napisWynikRzutu)
        napisWynikGry = findViewById(R.id.napisWynikGry)

        val przyciskPolub = findViewById<Button>(R.id.przyciskPolub)
        val przyciskUsun = findViewById<Button>(R.id.przyciskUsun)
        val przyciskRzut = findViewById<Button>(R.id.przyciskRzut)
        val przyciskReset = findViewById<Button>(R.id.przyciskReset)
        przyciskPolub.setOnClickListener {
            polub()
        }
        przyciskUsun.setOnClickListener {
            usunPolubienie()
        }
        przyciskRzut.setOnClickListener {
            rzucKoscmi()
        }
        przyciskReset.setOnClickListener {
            resetujWynik()
        }

        // 26.01: kliknięcie kości blokuje ją (50% przezroczystości) i odblokowuje
        for (i in 0 until obrazy.size) {
            obrazy[i].setOnClickListener {
                zmienDostepnosc(i)
            }
        }
    }

    fun polub() {
        liczbaPolubien++
        pokazPolubienia()
    }

    fun usunPolubienie() {
        if (liczbaPolubien > 0) {
            liczbaPolubien--
        }
        pokazPolubienia()
    }

    fun pokazPolubienia() {
        napisPolubienia.text = "$liczbaPolubien polubień"
    }

    // rzucają tylko dostępne kości
    fun rzucKoscmi() {
        for (i in 0 until obrazy.size) {
            if (dostepne[i]) {
                wylosowane[i] = (1..6).random()
            }
            obrazy[i].setImageResource(grafikiKosci[wylosowane[i]])
        }
        val punkty = policzPunkty(wylosowane)
        wynikGry += punkty
        napisWynikRzutu.text = "Wynik tego losowania: $punkty"
        napisWynikGry.text = "Wynik gry: $wynikGry"
    }

    // 24.06: suma oczek tych wartości, które wypadły co najmniej 2 razy
    fun policzPunkty(liczby: IntArray): Int {
        var suma = 0
        for (wartosc in 1..6) {
            var ileRazy = 0
            for (liczba in liczby) {
                if (liczba == wartosc) {
                    ileRazy++
                }
            }
            if (ileRazy >= 2) {
                suma += wartosc * ileRazy
            }
        }
        return suma
    }

    fun zmienDostepnosc(numer: Int) {
        dostepne[numer] = !dostepne[numer]
        if (dostepne[numer]) {
            obrazy[numer].alpha = 1.0f
        } else {
            obrazy[numer].alpha = 0.5f
        }
    }

    fun resetujWynik() {
        for (i in 0 until obrazy.size) {
            wylosowane[i] = 0
            dostepne[i] = true
            obrazy[i].alpha = 1.0f
            obrazy[i].setImageResource(grafikiKosci[0])
        }
        wynikGry = 0
        napisWynikRzutu.text = "Wynik tego losowania: 0"
        napisWynikGry.text = "Wynik gry: 0"
    }
}

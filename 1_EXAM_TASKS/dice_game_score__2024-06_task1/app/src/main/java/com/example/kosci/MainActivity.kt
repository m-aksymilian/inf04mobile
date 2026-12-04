package com.example.kosci

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // indeks w tablicy = liczba oczek (0 = znak zapytania)
    val obrazyKosci = arrayOf(
        R.drawable.question,
        R.drawable.k1,
        R.drawable.k2,
        R.drawable.k3,
        R.drawable.k4,
        R.drawable.k5,
        R.drawable.k6
    )
    val wylosowaneLiczby = IntArray(5)
    var wynikGry = 0

    lateinit var obrazy: Array<ImageView>
    lateinit var napisWynikLosowania: TextView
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

        obrazy = arrayOf(
            findViewById(R.id.obrazKosc1),
            findViewById(R.id.obrazKosc2),
            findViewById(R.id.obrazKosc3),
            findViewById(R.id.obrazKosc4),
            findViewById(R.id.obrazKosc5)
        )
        napisWynikLosowania = findViewById(R.id.napisWynikLosowania)
        napisWynikGry = findViewById(R.id.napisWynikGry)

        val przyciskRzuc = findViewById<Button>(R.id.przyciskRzuc)
        val przyciskResetuj = findViewById<Button>(R.id.przyciskResetuj)
        przyciskRzuc.setOnClickListener {
            rzucKoscmi()
        }
        przyciskResetuj.setOnClickListener {
            resetujWynik()
        }
    }

    // losuje 5 liczb 1..6, pokazuje obrazy, liczy punkty rzutu i wynik gry
    fun rzucKoscmi() {
        for (i in 0 until wylosowaneLiczby.size) {
            wylosowaneLiczby[i] = Random.nextInt(1, 7)
            obrazy[i].setImageResource(obrazyKosci[wylosowaneLiczby[i]])
        }
        val punkty = policzPunkty(wylosowaneLiczby)
        wynikGry += punkty
        napisWynikLosowania.text = "Wynik tego losowania: $punkty"
        napisWynikGry.text = "Wynik gry: $wynikGry"
    }

    // suma oczek tych wartości, które wypadły co najmniej 2 razy (algorytm z części konsolowej)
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

    fun resetujWynik() {
        for (obraz in obrazy) {
            obraz.setImageResource(R.drawable.question)
        }
        wynikGry = 0
        napisWynikLosowania.text = "Wynik tego losowania: 0"
        napisWynikGry.text = "Wynik gry: 0"
    }
}

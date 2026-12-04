package com.example.obrazylicznik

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

    // 22.06: licznik polubień
    private var liczbaPolubien = 0

    // 24.06 / 26.01: kości
    // indeks w tablicy = liczba oczek (kosc0 = pusta / znak zapytania)
    private val obrazyKosci = intArrayOf(
        R.drawable.kosc0, R.drawable.kosc1, R.drawable.kosc2, R.drawable.kosc3,
        R.drawable.kosc4, R.drawable.kosc5, R.drawable.kosc6
    )
    private val wartosciKosci = IntArray(5)                  // wyrzucone oczka
    private val kostkaDostepna = BooleanArray(5) { true }   // 26.01: kliknięta kość = zablokowana
    private var wynikGry = 0

    private lateinit var kosci: Array<ImageView>
    private lateinit var napisWynikRzutu: TextView
    private lateinit var napisWynikGry: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ===== 22.06: POLUB +1, USUŃ -1 (nie mniej niż 0) =====
        val napisPolubienia = findViewById<TextView>(R.id.napisPolubienia)

        findViewById<Button>(R.id.przyciskPolub).setOnClickListener {
            liczbaPolubien++
            napisPolubienia.text = "$liczbaPolubien polubień"
        }

        findViewById<Button>(R.id.przyciskUsun).setOnClickListener {
            if (liczbaPolubien > 0) {
                liczbaPolubien--
            }
            napisPolubienia.text = "$liczbaPolubien polubień"
        }

        // ===== 24.06 / 26.01: kości =====
        kosci = arrayOf(
            findViewById(R.id.kosc1), findViewById(R.id.kosc2), findViewById(R.id.kosc3),
            findViewById(R.id.kosc4), findViewById(R.id.kosc5)
        )
        napisWynikRzutu = findViewById(R.id.napisWynikRzutu)
        napisWynikGry = findViewById(R.id.napisWynikGry)

        findViewById<Button>(R.id.przyciskRzut).setOnClickListener {
            rzucKoscmi()
        }

        findViewById<Button>(R.id.przyciskReset).setOnClickListener {
            resetujWynik()
        }

        // 26.01: kliknięcie obrazu kości przełącza dostępność + przezroczystość 50%
        for (i in kosci.indices) {
            kosci[i].setOnClickListener {
                kostkaDostepna[i] = !kostkaDostepna[i]
                if (kostkaDostepna[i]) {
                    kosci[i].alpha = 1.0f
                } else {
                    kosci[i].alpha = 0.5f
                }
            }
        }
    }

    private fun rzucKoscmi() {
        for (i in kosci.indices) {
            if (kostkaDostepna[i]) {
                wartosciKosci[i] = Random.nextInt(1, 7)   // 1..6 (górna granica wyłączna)
            }
            kosci[i].setImageResource(obrazyKosci[wartosciKosci[i]])
        }

        val punkty = policzPunkty(wartosciKosci)
        napisWynikRzutu.text = "Wynik tego losowania: $punkty"
        wynikGry += punkty
        napisWynikGry.text = "Wynik gry: $wynikGry"
    }

    // 24.06: suma oczek tych wartości, które wypadły co najmniej 2 razy
    // (26.01 chce zwykłą sumę -> zamień ciało na: return kostki.sum())
    private fun policzPunkty(kostki: IntArray): Int {
        var punkty = 0
        for (oczka in 1..6) {
            val ile = kostki.count { it == oczka }
            if (ile >= 2) {
                punkty += ile * oczka
            }
        }
        return punkty
    }

    private fun resetujWynik() {
        for (i in kosci.indices) {
            wartosciKosci[i] = 0
            kostkaDostepna[i] = true
            kosci[i].alpha = 1.0f
            kosci[i].setImageResource(obrazyKosci[0])
        }
        wynikGry = 0
        napisWynikRzutu.text = "Wynik tego losowania: 0"
        napisWynikGry.text = "Wynik gry: 0"
    }
}

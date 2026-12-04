package com.example.quizradio

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// jedno pytanie: treść, 3 odpowiedzi, poprawna ('A', 'B' albo 'C'), obraz z res/drawable
class Pytanie(
    val tresc: String,
    val odpowiedzA: String,
    val odpowiedzB: String,
    val odpowiedzC: String,
    val poprawna: Char,
    val obraz: Int
)

class MainActivity : AppCompatActivity() {

    // wszystkie pytania w kolekcji (treść skopiowana z pytania.txt)
    val pytania = arrayOf(
        Pytanie("Które to schronisko?", "Na Rysiance.", "Na Wielkiej Raczy.", "Na Wielkiej Rycerzowej.", 'B', R.drawable.zad1),
        Pytanie("Zwierzę na zdjęciu to", "owczarek.", "wilk.", "kozica.", 'A', R.drawable.zad2),
        Pytanie("W oddali są widoczne", "Himalaje.", "Alpy.", "Tatry.", 'C', R.drawable.zad3)
    )
    var numerPytania = 0
    var punkty = 0

    lateinit var obrazPytania: ImageView
    lateinit var napisPytanie: TextView
    lateinit var grupaOdpowiedzi: RadioGroup
    lateinit var odpowiedzA: RadioButton
    lateinit var odpowiedzB: RadioButton
    lateinit var odpowiedzC: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        obrazPytania = findViewById(R.id.obrazPytania)
        napisPytanie = findViewById(R.id.napisPytanie)
        grupaOdpowiedzi = findViewById(R.id.grupaOdpowiedzi)
        odpowiedzA = findViewById(R.id.odpowiedzA)
        odpowiedzB = findViewById(R.id.odpowiedzB)
        odpowiedzC = findViewById(R.id.odpowiedzC)

        val przyciskDalej = findViewById<Button>(R.id.przyciskDalej)
        przyciskDalej.setOnClickListener {
            dalej()
        }

        pokazPytanie()
    }

    // punkt za dobrą odpowiedź, potem następne pytanie albo znowu pierwsze
    fun dalej() {
        var odpowiedz = ' '
        if (odpowiedzA.isChecked) {
            odpowiedz = 'A'
        } else if (odpowiedzB.isChecked) {
            odpowiedz = 'B'
        } else if (odpowiedzC.isChecked) {
            odpowiedz = 'C'
        }
        if (odpowiedz == pytania[numerPytania].poprawna) {
            punkty++
        }

        numerPytania++
        if (numerPytania == pytania.size) {
            numerPytania = 0
            // dodatkowo (nie wymagane): wynik po ostatnim pytaniu
            Toast.makeText(this, "Punkty: $punkty", Toast.LENGTH_SHORT).show()
        }
        pokazPytanie()
    }

    fun pokazPytanie() {
        val pytanie = pytania[numerPytania]
        obrazPytania.setImageResource(pytanie.obraz)
        napisPytanie.text = pytanie.tresc
        odpowiedzA.text = pytanie.odpowiedzA
        odpowiedzB.text = pytanie.odpowiedzB
        odpowiedzC.text = pytanie.odpowiedzC
        grupaOdpowiedzi.clearCheck()
    }
}

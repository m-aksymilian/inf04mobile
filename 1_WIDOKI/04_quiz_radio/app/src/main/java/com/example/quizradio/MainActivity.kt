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

// jedno pytanie: treść, 3 odpowiedzi, indeks poprawnej (0..2), obraz z res/drawable
class Pytanie(
    val tresc: String,
    val odpowiedzi: Array<String>,
    val poprawna: Int,
    val obraz: Int
)

class MainActivity : AppCompatActivity() {

    // wszystkie pytania w kolekcji (treść skopiowana z pytania.txt)
    private val pytania = listOf(
        Pytanie(
            "Które to schronisko?",
            arrayOf("Na Rysiance.", "Na Wielkiej Raczy.", "Na Wielkiej Rycerzowej."),
            1,
            R.drawable.zad1
        ),
        Pytanie(
            "Zwierzę na zdjęciu to",
            arrayOf("owczarek.", "wilk.", "kozica."),
            0,
            R.drawable.zad2
        ),
        Pytanie(
            "W oddali są widoczne",
            arrayOf("Himalaje.", "Alpy.", "Tatry."),
            2,
            R.drawable.zad3
        )
    )
    private var numerPytania = 0
    var punkty = 0
        private set

    private lateinit var obrazPytania: ImageView
    private lateinit var trescPytania: TextView
    private lateinit var grupaOdpowiedzi: RadioGroup
    private lateinit var przyciskiOdpowiedzi: Array<RadioButton>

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
        trescPytania = findViewById(R.id.trescPytania)
        grupaOdpowiedzi = findViewById(R.id.grupaOdpowiedzi)
        przyciskiOdpowiedzi = arrayOf(
            findViewById(R.id.odpowiedz1),
            findViewById(R.id.odpowiedz2),
            findViewById(R.id.odpowiedz3)
        )

        findViewById<Button>(R.id.przyciskDalej).setOnClickListener {
            dalej()
        }

        pokazPytanie()
    }

    private fun dalej() {
        // który RadioButton jest zaznaczony? (-1 = żaden)
        val zaznaczony = przyciskiOdpowiedzi.indexOfFirst { it.isChecked }
        if (zaznaczony == pytania[numerPytania].poprawna) {
            punkty++
        }

        // następne pytanie albo powrót do pierwszego
        if (numerPytania < pytania.size - 1) {
            numerPytania++
        } else {
            numerPytania = 0
            // dodatkowo (nie wymagane): pokaż wynik po ostatnim pytaniu
            Toast.makeText(this, "Punkty: $punkty", Toast.LENGTH_SHORT).show()
        }

        pokazPytanie()
        grupaOdpowiedzi.clearCheck()   // wszystkie pola radio odznaczone
    }

    private fun pokazPytanie() {
        val pytanie = pytania[numerPytania]
        obrazPytania.setImageResource(pytanie.obraz)
        trescPytania.text = pytanie.tresc
        for (i in przyciskiOdpowiedzi.indices) {
            przyciskiOdpowiedzi[i].text = pytanie.odpowiedzi[i]
        }
    }
}

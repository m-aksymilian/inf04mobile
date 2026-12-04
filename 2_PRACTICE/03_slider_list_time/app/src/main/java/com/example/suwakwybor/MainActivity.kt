package com.example.suwakwybor

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 24.01: gatunki dla listy + maksymalny wiek dla każdego gatunku (ten sam indeks)
    val gatunki = arrayOf("Pies", "Kot", "Świnka morska")
    val maksymalnyWiek = arrayOf(18, 20, 9)
    var wybranyGatunek = ""

    // 23.06: tablica 3-elementowa, przycisk przechodzi po kolei i wraca na początek
    val napisy = arrayOf("Dzień dobry", "Good morning", "Buenos dias")
    var numerNapisu = 0

    lateinit var poleWlasciciel: EditText
    lateinit var napisWiek: TextView
    lateinit var suwakWiek: SeekBar
    lateinit var poleCel: EditText
    lateinit var poleCzas: EditText
    lateinit var napisPodsumowanie: TextView
    lateinit var napisRozmiar: TextView
    lateinit var napisCytat: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        poleWlasciciel = findViewById(R.id.poleWlasciciel)
        napisWiek = findViewById(R.id.napisWiek)
        suwakWiek = findViewById(R.id.suwakWiek)
        poleCel = findViewById(R.id.poleCel)
        poleCzas = findViewById(R.id.poleCzas)
        napisPodsumowanie = findViewById(R.id.napisPodsumowanie)
        napisRozmiar = findViewById(R.id.napisRozmiar)
        napisCytat = findViewById(R.id.napisCytat)

        val listaGatunkow = findViewById<ListView>(R.id.listaGatunkow)
        listaGatunkow.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, gatunki)
        listaGatunkow.setOnItemClickListener { parent, view, position, id ->
            wybierzGatunek(position)
        }

        suwakWiek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                pokazWiek(progress)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        })

        val suwakRozmiar = findViewById<SeekBar>(R.id.suwakRozmiar)
        suwakRozmiar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                zmienRozmiar(progress)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        })

        val przyciskOk = findViewById<Button>(R.id.przyciskOk)
        val przyciskNastepny = findViewById<Button>(R.id.przyciskNastepny)
        przyciskOk.setOnClickListener {
            pokazPodsumowanie()
        }
        przyciskNastepny.setOnClickListener {
            nastepnyNapis()
        }
    }

    // 24.01: kliknięty gatunek zmienia maksimum suwaka
    fun wybierzGatunek(numer: Int) {
        wybranyGatunek = gatunki[numer]
        suwakWiek.max = maksymalnyWiek[numer]
    }

    fun pokazWiek(wiek: Int) {
        napisWiek.text = "$wiek"
    }

    // 24.01: wszystkie wartości oddzielone przecinkiem
    fun pokazPodsumowanie() {
        val wlasciciel = poleWlasciciel.text.toString()
        val wiek = suwakWiek.progress
        val cel = poleCel.text.toString()
        val czas = poleCzas.text.toString()
        napisPodsumowanie.text = "$wlasciciel, $wybranyGatunek, $wiek, $cel, $czas"
    }

    // 23.06: rozmiar czcionki = wartość suwaka
    fun zmienRozmiar(rozmiar: Int) {
        napisRozmiar.text = "Rozmiar: $rozmiar"
        napisCytat.textSize = rozmiar.toFloat()
    }

    // 23.06: 1 -> 2 -> 3 -> 1 ...
    fun nastepnyNapis() {
        numerNapisu++
        if (numerNapisu == napisy.size) {
            numerNapisu = 0
        }
        napisCytat.text = napisy[numerNapisu]
    }
}

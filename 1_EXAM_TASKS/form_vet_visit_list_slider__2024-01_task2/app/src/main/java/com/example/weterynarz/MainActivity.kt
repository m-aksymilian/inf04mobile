package com.example.weterynarz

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

    // kolekcja napisów dla listy + maksymalny wiek dla każdego gatunku (ten sam indeks)
    val gatunki = arrayOf("Pies", "Kot", "Świnka morska")
    val maksymalnyWiek = arrayOf(18, 20, 9)
    var wybranyGatunek = ""

    lateinit var poleWlasciciel: EditText
    lateinit var poleCel: EditText
    lateinit var poleCzas: EditText
    lateinit var suwakWiek: SeekBar
    lateinit var napisWiek: TextView
    lateinit var napisPodsumowanie: TextView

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
        poleCel = findViewById(R.id.poleCel)
        poleCzas = findViewById(R.id.poleCzas)
        suwakWiek = findViewById(R.id.suwakWiek)
        napisWiek = findViewById(R.id.napisWiek)
        napisPodsumowanie = findViewById(R.id.napisPodsumowanie)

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

        val przyciskOk = findViewById<Button>(R.id.przyciskOk)
        przyciskOk.setOnClickListener {
            pokazPodsumowanie()
        }
    }

    // kliknięty gatunek zmienia maksymalną wartość suwaka
    fun wybierzGatunek(numer: Int) {
        wybranyGatunek = gatunki[numer]
        suwakWiek.max = maksymalnyWiek[numer]
    }

    fun pokazWiek(wiek: Int) {
        napisWiek.text = "$wiek"
    }

    // wszystkie dane z formularza oddzielone przecinkami
    fun pokazPodsumowanie() {
        val wlasciciel = poleWlasciciel.text.toString()
        val wiek = suwakWiek.progress
        val cel = poleCel.text.toString()
        val czas = poleCzas.text.toString()
        napisPodsumowanie.text = "$wlasciciel, $wybranyGatunek, $wiek, $cel, $czas"
    }
}

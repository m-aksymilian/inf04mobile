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

    // 24.01: kolekcja powiązana z listą + maksymalny wiek dla każdego gatunku (ten sam indeks)
    private val gatunki = arrayOf("Pies", "Kot", "Świnka morska")
    private val maksymalnyWiek = intArrayOf(18, 20, 9)

    // 23.06: tablica 3-elementowa, przycisk przechodzi po kolei i wraca na początek
    private val napisy = arrayOf("Dzień dobry", "Good morning", "Buenos dias")
    private var indeksNapisu = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val poleWlasciciel = findViewById<EditText>(R.id.poleWlasciciel)
        val listaGatunkow = findViewById<ListView>(R.id.listaGatunkow)
        val napisWiek = findViewById<TextView>(R.id.napisWiek)
        val suwakWiek = findViewById<SeekBar>(R.id.suwakWiek)
        val poleCel = findViewById<EditText>(R.id.poleCel)
        val poleCzas = findViewById<EditText>(R.id.poleCzas)
        val przyciskOk = findViewById<Button>(R.id.przyciskOk)
        val napisPodsumowanie = findViewById<TextView>(R.id.napisPodsumowanie)

        // lista: adapter łączy tablicę z ListView (simple_list_item_single_choice = kółko wyboru)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_single_choice, gatunki)
        listaGatunkow.adapter = adapter

        // kliknięcie elementu listy -> zmiana maksimum suwaka
        listaGatunkow.setOnItemClickListener { _, _, pozycja, _ ->
            suwakWiek.max = maksymalnyWiek[pozycja]
        }

        // przesuwanie suwaka -> wartość (zawsze Int) w napisie obok
        suwakWiek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                napisWiek.text = progress.toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // OK -> wszystkie wartości oddzielone przecinkiem
        przyciskOk.setOnClickListener {
            val pozycja = listaGatunkow.checkedItemPosition   // -1, gdy nic nie wybrano
            var gatunek = ""
            if (pozycja >= 0) {
                gatunek = gatunki[pozycja]
            }
            val dane = listOf(
                poleWlasciciel.text.toString(),
                gatunek,
                suwakWiek.progress.toString(),
                poleCel.text.toString(),
                poleCzas.text.toString()
            )
            napisPodsumowanie.text = dane.joinToString(", ")
        }

        // ===== 23.06 =====
        val napisRozmiar = findViewById<TextView>(R.id.napisRozmiar)
        val suwakRozmiar = findViewById<SeekBar>(R.id.suwakRozmiar)
        val napisCytat = findViewById<TextView>(R.id.napisCytat)
        val przyciskNastepny = findViewById<Button>(R.id.przyciskNastepny)

        suwakRozmiar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                napisRozmiar.text = "Rozmiar: $progress"
                napisCytat.textSize = progress.toFloat()   // textSize w kodzie = jednostki sp
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        przyciskNastepny.setOnClickListener {
            indeksNapisu = (indeksNapisu + 1) % napisy.size   // 0, 1, 2, 0, 1...
            napisCytat.text = napisy[indeksNapisu]
        }
    }
}

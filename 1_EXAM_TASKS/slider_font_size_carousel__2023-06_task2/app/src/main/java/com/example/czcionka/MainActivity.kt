package com.example.czcionka

import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // teksty cytatu - tablica 3-elementowa
    val cytaty = arrayOf("Dzień dobry", "Good morning", "Buenos dias")
    var numerCytatu = 0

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

        napisRozmiar = findViewById(R.id.napisRozmiar)
        napisCytat = findViewById(R.id.napisCytat)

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

        val przyciskDalej = findViewById<Button>(R.id.przyciskDalej)
        przyciskDalej.setOnClickListener {
            nastepnyCytat()
        }
    }

    // wartość suwaka (liczba całkowita) = rozmiar czcionki cytatu
    fun zmienRozmiar(rozmiar: Int) {
        napisRozmiar.text = "Rozmiar: $rozmiar"
        napisCytat.textSize = rozmiar.toFloat()
    }

    // 1 -> 2 -> 3 -> 1 ...
    fun nastepnyCytat() {
        numerCytatu++
        if (numerCytatu == cytaty.size) {
            numerCytatu = 0
        }
        napisCytat.text = cytaty[numerCytatu]
    }
}

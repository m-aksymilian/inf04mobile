package com.example.notatki

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // kolekcja napisów - źródło danych listy (treść z pliku dane.txt)
    val notatki = arrayListOf(
        "Zakupy: chleb, masło, ser",
        "Do zrobienia: obiad, umyć podłogi",
        "weekend: kino, spacer z psem"
    )
    lateinit var adapter: ArrayAdapter<String>
    lateinit var poleNotatka: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        poleNotatka = findViewById(R.id.poleNotatka)

        // lista połączona z kolekcją przez adapter
        val listaNotatek = findViewById<ListView>(R.id.listaNotatek)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notatki)
        listaNotatek.adapter = adapter

        val przyciskDodaj = findViewById<Button>(R.id.przyciskDodaj)
        przyciskDodaj.setOnClickListener {
            dodajNotatke()
        }
    }

    // dopisuje treść pola na koniec kolekcji i odświeża listę
    fun dodajNotatke() {
        val tresc = poleNotatka.text.toString()
        notatki.add(tresc)
        adapter.notifyDataSetChanged()
        poleNotatka.setText("")
    }
}

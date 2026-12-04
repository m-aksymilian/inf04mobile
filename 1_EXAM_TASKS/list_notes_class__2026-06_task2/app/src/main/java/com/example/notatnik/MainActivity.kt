package com.example.notatnik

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

    // kolekcja obiektów Notatka - źródło danych listy
    val notatki = ArrayList<Notatka>()
    lateinit var adapter: ArrayAdapter<Notatka>

    lateinit var poleTytul: EditText
    lateinit var poleTresc: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        poleTytul = findViewById(R.id.poleTytul)
        poleTresc = findViewById(R.id.poleTresc)

        // stan początkowy: jedna notatka
        notatki.add(Notatka("tenis", "Gra z Ewą w poniedziałek", false))

        val listaNotatek = findViewById<ListView>(R.id.listaNotatek)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notatki)
        listaNotatek.adapter = adapter

        val przyciskDodaj = findViewById<Button>(R.id.przyciskDodaj)
        przyciskDodaj.setOnClickListener {
            dodajNotatke()
        }
    }

    // nowa notatka (nie jest ważna) z pól edycyjnych trafia do kolekcji i na listę
    fun dodajNotatke() {
        val tytul = poleTytul.text.toString()
        val tresc = poleTresc.text.toString()
        notatki.add(Notatka(tytul, tresc, false))
        adapter.notifyDataSetChanged()
        poleTytul.setText("")
        poleTresc.setText("")
    }
}

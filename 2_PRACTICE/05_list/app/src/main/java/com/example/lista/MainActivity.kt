package com.example.lista

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// 26.06: klasa z aplikacji konsolowej; toString() decyduje, co pokazuje wiersz listy
class Notatka(var tytul: String, var tresc: String, var wazna: Boolean) {
    override fun toString(): String {
        return "$tytul\n$tresc"
    }
}

class MainActivity : AppCompatActivity() {

    // kolekcja = źródło danych listy (23.01: zwykłe napisy -> ArrayList<String>)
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

        // stan początkowy (23.01: 3 napisy z dane.txt, 26.06: jedna dowolna notatka)
        notatki.add(Notatka("Zakupy", "chleb, masło, ser", false))

        // adapter łączy kolekcję z ListView
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notatki)
        val listaNotatek = findViewById<ListView>(R.id.listaNotatek)
        listaNotatek.adapter = adapter

        val przyciskDodaj = findViewById<Button>(R.id.przyciskDodaj)
        przyciskDodaj.setOnClickListener {
            dodajNotatke()
        }
    }

    // nowa notatka (nie jest ważna) na koniec kolekcji + odświeżenie listy
    fun dodajNotatke() {
        val tytul = poleTytul.text.toString()
        val tresc = poleTresc.text.toString()
        notatki.add(Notatka(tytul, tresc, false))
        adapter.notifyDataSetChanged()
        poleTytul.setText("")
        poleTresc.setText("")
    }
}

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
class Notatka(val tytul: String, val tresc: String, val wazna: Boolean = false) {
    override fun toString(): String {
        return "$tytul\n$tresc"
    }
}

class MainActivity : AppCompatActivity() {

    // kolekcja = źródło danych listy (23.01: zwykłe napisy -> ArrayList<String>)
    val notatki = ArrayList<Notatka>()
    private lateinit var adapter: ArrayAdapter<Notatka>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val listaNotatek = findViewById<ListView>(R.id.listaNotatek)
        val poleTytul = findViewById<EditText>(R.id.poleTytul)
        val poleTresc = findViewById<EditText>(R.id.poleTresc)
        val przyciskDodaj = findViewById<Button>(R.id.przyciskDodaj)

        // stan początkowy (23.01: 3 napisy z dane.txt, 26.06: jedna dowolna notatka)
        notatki.add(Notatka("Zakupy", "chleb, masło, ser"))

        // adapter łączy kolekcję z ListView
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notatki)
        listaNotatek.adapter = adapter

        przyciskDodaj.setOnClickListener {
            val nowa = Notatka(poleTytul.text.toString(), poleTresc.text.toString())   // nie jest ważna
            notatki.add(nowa)                // dodanie na koniec kolekcji
            adapter.notifyDataSetChanged()   // odświeżenie widoku listy
            poleTytul.text.clear()
            poleTresc.text.clear()
        }
    }
}

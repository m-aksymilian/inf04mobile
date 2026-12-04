package com.example.listazadan

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Zadanie(val nazwa: String, val opis: String, val kategoria: String, var wykonane: Boolean = false) {
    override fun toString(): String {
        return "$nazwa [$kategoria]" + if (wykonane) " ✔" else ""
    }
}
class MainActivity : AppCompatActivity() {

    val wszystkie = ArrayList<Zadanie>()   // wszystkie zadania
    val widoczne = ArrayList<Zadanie>()    // zadania po filtrowaniu (pokazywane na liście)
    var wybrane: Zadanie? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val poleNazwa = findViewById<EditText>(R.id.poleNazwa)
        val poleOpis = findViewById<EditText>(R.id.poleOpis)
        val spinnerKategoria = findViewById<Spinner>(R.id.spinnerKategoria)
        val spinnerFiltr = findViewById<Spinner>(R.id.spinnerFiltr)
        val przelacznik = findViewById<Switch>(R.id.przelacznik)
        val listaZadan = findViewById<ListView>(R.id.listaZadan)
        val tekstSzczegoly = findViewById<TextView>(R.id.tekstSzczegoly)

        spinnerKategoria.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item,
            arrayOf("Dom", "Praca", "Nauka", "Inne"))
        spinnerFiltr.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item,
            arrayOf("Wszystkie", "Dom", "Praca", "Nauka", "Inne"))

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, widoczne)
        listaZadan.adapter = adapter

        // przepisuje do "widoczne" zadania pasujące do filtra i przełącznika
        fun odswiez() {
            val filtr = spinnerFiltr.selectedItem.toString()
            widoczne.clear()
            for (z in wszystkie) {
                if ((filtr == "Wszystkie" || z.kategoria == filtr) && !(przelacznik.isChecked && z.wykonane)) {
                    widoczne.add(z)
                }
            }
            adapter.notifyDataSetChanged()
        }

        findViewById<Button>(R.id.przyciskDodaj).setOnClickListener {
            wszystkie.add(Zadanie(poleNazwa.text.toString(), poleOpis.text.toString(),
                spinnerKategoria.selectedItem.toString()))
            poleNazwa.text.clear()
            poleOpis.text.clear()
            odswiez()
        }

        listaZadan.setOnItemClickListener { _, _, position, _ ->
            val z = widoczne[position]
            wybrane = z
            tekstSzczegoly.text = "${z.nazwa}\n${z.opis}\nKategoria: ${z.kategoria}\nWykonane: ${if (z.wykonane) "tak" else "nie"}"
        }

        findViewById<Button>(R.id.przyciskWykonane).setOnClickListener {
            wybrane?.wykonane = true
            tekstSzczegoly.text = "Wybierz zadanie"
            odswiez()
        }

        findViewById<Button>(R.id.przyciskUsun).setOnClickListener {
            wszystkie.remove(wybrane)
            wybrane = null
            tekstSzczegoly.text = "Wybierz zadanie"
            odswiez()
        }

        spinnerFiltr.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) = odswiez()
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }

        przelacznik.setOnCheckedChangeListener { _, _ -> odswiez() }
    }
}

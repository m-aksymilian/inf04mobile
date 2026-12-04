package com.example.formularz

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var odkurzaczWlaczony = false

    lateinit var poleEmail: EditText
    lateinit var poleHaslo: EditText
    lateinit var polePowtorzHaslo: EditText
    lateinit var napisKomunikat: TextView
    lateinit var poleNumer: EditText
    lateinit var napisNumer: TextView
    lateinit var przyciskWlacz: Button
    lateinit var napisStan: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        poleEmail = findViewById(R.id.poleEmail)
        poleHaslo = findViewById(R.id.poleHaslo)
        polePowtorzHaslo = findViewById(R.id.polePowtorzHaslo)
        napisKomunikat = findViewById(R.id.napisKomunikat)
        poleNumer = findViewById(R.id.poleNumer)
        napisNumer = findViewById(R.id.napisNumer)
        przyciskWlacz = findViewById(R.id.przyciskWlacz)
        napisStan = findViewById(R.id.napisStan)

        val przyciskZatwierdz = findViewById<Button>(R.id.przyciskZatwierdz)
        val przyciskNumer = findViewById<Button>(R.id.przyciskNumer)
        przyciskZatwierdz.setOnClickListener {
            zatwierdz()
        }
        przyciskNumer.setOnClickListener {
            zatwierdzNumer()
        }
        przyciskWlacz.setOnClickListener {
            przelaczOdkurzacz()
        }
    }

    // 21.06: e-mail musi mieć @, hasła muszą być takie same
    fun zatwierdz() {
        val email = poleEmail.text.toString()
        val haslo = poleHaslo.text.toString()
        val powtorzoneHaslo = polePowtorzHaslo.text.toString()

        if (!email.contains("@")) {
            napisKomunikat.text = "Nieprawidłowy adres e-mail"
        } else if (haslo != powtorzoneHaslo) {
            napisKomunikat.text = "Hasła się różnią"
        } else {
            napisKomunikat.text = "Witaj $email"
            Toast.makeText(this, "Witaj $email", Toast.LENGTH_SHORT).show()
        }
    }

    // 25.01: zmiana napisu tylko dla liczby 1..12
    fun zatwierdzNumer() {
        val numer = poleNumer.text.toString().toIntOrNull()
        if (numer != null && numer >= 1 && numer <= 12) {
            napisNumer.text = "Numer prania: $numer"
        }
    }

    // 25.01: każde kliknięcie odwraca stan
    fun przelaczOdkurzacz() {
        odkurzaczWlaczony = !odkurzaczWlaczony
        if (odkurzaczWlaczony) {
            przyciskWlacz.text = "Wyłącz"
            napisStan.text = "Odkurzacz włączony"
        } else {
            przyciskWlacz.text = "Włącz"
            napisStan.text = "Odkurzacz wyłączony"
        }
    }
}

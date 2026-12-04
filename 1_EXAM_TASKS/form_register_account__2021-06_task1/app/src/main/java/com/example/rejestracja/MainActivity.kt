package com.example.rejestracja

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var poleEmail: EditText
    lateinit var poleHaslo: EditText
    lateinit var polePowtorzHaslo: EditText
    lateinit var napisKomunikat: TextView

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

        val przyciskZatwierdz = findViewById<Button>(R.id.przyciskZatwierdz)
        przyciskZatwierdz.setOnClickListener {
            zatwierdz()
        }
    }

    // sprawdza e-mail i hasła, wynik pokazuje pod przyciskiem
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
        }
    }
}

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

    private var odkurzaczWlaczony = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // odwołanie do kontrolek z XML (findViewById + id z activity_main.xml)
        val poleEmail = findViewById<EditText>(R.id.poleEmail)
        val poleHaslo = findViewById<EditText>(R.id.poleHaslo)
        val polePowtorzHaslo = findViewById<EditText>(R.id.polePowtorzHaslo)
        val przyciskZatwierdz = findViewById<Button>(R.id.przyciskZatwierdz)
        val komunikat = findViewById<TextView>(R.id.komunikat)

        val poleNumer = findViewById<EditText>(R.id.poleNumer)
        val przyciskNumer = findViewById<Button>(R.id.przyciskNumer)
        val napisNumer = findViewById<TextView>(R.id.napisNumer)

        val przyciskWlacz = findViewById<Button>(R.id.przyciskWlacz)
        val napisStan = findViewById<TextView>(R.id.napisStan)

        // 21.06: walidacja e-mail (zawiera @) i porównanie haseł
        przyciskZatwierdz.setOnClickListener {
            val email = poleEmail.text.toString()
            val haslo = poleHaslo.text.toString()
            val powtorzoneHaslo = polePowtorzHaslo.text.toString()

            if (!email.contains("@")) {
                komunikat.text = "Nieprawidłowy adres e-mail"
            } else if (haslo != powtorzoneHaslo) {
                komunikat.text = "Hasła się różnią"
            } else {
                komunikat.text = "Witaj $email"
                // okno z komunikatem (gdy arkusz pozwala "napis albo okno")
                Toast.makeText(this, "Witaj $email", Toast.LENGTH_SHORT).show()
            }
        }

        // 25.01: liczba z pola, zmiana napisu tylko dla zakresu 1..12
        przyciskNumer.setOnClickListener {
            val numer = poleNumer.text.toString().toIntOrNull()   // null, gdy pole puste
            if (numer != null && numer >= 1 && numer <= 12) {
                napisNumer.text = "Numer prania: $numer"
            }
        }

        // 25.01: przełącznik - każde kliknięcie odwraca stan
        przyciskWlacz.setOnClickListener {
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
}

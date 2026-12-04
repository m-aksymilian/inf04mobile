package com.example.mojaaplikacja   // <- ZOSTAW SWOJĄ linię package z Android Studio, wklej resztę pod nią

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
// tu wklej bloki "// IMPORTY"

class MainActivity : AppCompatActivity() {

    // tu wklej bloki "// POLA (nad onCreate)"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // tu wklej bloki "// W onCreate (pod blokiem insets)"
    }

    // tu wklej bloki "// FUNKCJE (pod onCreate)"
}

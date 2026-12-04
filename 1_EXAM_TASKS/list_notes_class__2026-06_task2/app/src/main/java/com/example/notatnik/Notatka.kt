package com.example.notatnik

// klasa Notatka z aplikacji konsolowej (Kotlin)
class Notatka(var tytul: String, var tresc: String, var wazna: Boolean) {

    // ten tekst pokazuje widok listy (ArrayAdapter wywołuje toString)
    override fun toString(): String {
        return "$tytul\n$tresc"
    }
}

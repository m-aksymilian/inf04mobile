package com.example.quiz

// klasy Pytanie i PytanieZamkniete z aplikacji konsolowej (Kotlin)
abstract class Pytanie(val tresc: String, val obraz: Int) {
    var odpowiedzPoprawna = false

    abstract fun sprawdzOdpowiedz(odpowiedz: Char): Boolean
}

class PytanieZamkniete(
    tresc: String,
    obraz: Int,
    val odpowiedzA: String,
    val odpowiedzB: String,
    val odpowiedzC: String,
    val poprawna: Char
) : Pytanie(tresc, obraz) {

    override fun sprawdzOdpowiedz(odpowiedz: Char): Boolean {
        if (odpowiedz == poprawna) {
            odpowiedzPoprawna = true
        } else {
            odpowiedzPoprawna = false
        }
        return odpowiedzPoprawna
    }
}

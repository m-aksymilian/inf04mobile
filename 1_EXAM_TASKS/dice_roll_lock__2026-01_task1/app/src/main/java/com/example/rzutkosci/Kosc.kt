package com.example.rzutkosci

// klasa Kosc z aplikacji konsolowej (uproszczona: tylko to, czego używa widok)
class Kosc {
    var liczbaOczek = 0
    var dostepna = true

    // rzut tylko wtedy, gdy kość jest dostępna
    fun rzuc() {
        if (dostepna) {
            liczbaOczek = (1..6).random()
        }
    }
}

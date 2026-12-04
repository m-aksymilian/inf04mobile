package com.example.rzutkosci

import kotlin.random.Random

// klasa Kosc z aplikacji konsolowej (uproszczona: tylko to, czego używa widok)
class Kosc {
    var liczbaOczek = 0
    var dostepna = true

    // rzut tylko wtedy, gdy kość jest dostępna
    fun rzuc() {
        if (dostepna) {
            liczbaOczek = Random.nextInt(1, 7)
        }
    }
}

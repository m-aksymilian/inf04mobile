# 10 · Classes and collections of objects (CLS)

[⬅ component index](README.md)

Sheets often say "można wykorzystać klasę … z aplikacji konsolowej". Rewrite it in Kotlin: a class goes into a **new file** (right-click the package → New → Kotlin Class/File) or at the bottom of `MainActivity.kt`, outside `class MainActivity`.

### CLS-01 · Simple class with fields + `toString`

Use for: Notatka, Zadanie, Film… The constructor fields are written straight in `( )`. `toString()` = what a list shows.

```kotlin
// KLASA (nowy plik albo na dole MainActivity.kt)
class Film(var tytul: String, var rok: Int) {
    var liczbaWypozyczen = 0

    fun wypozycz() {
        liczbaWypozyczen++
    }

    override fun toString(): String {
        return "$tytul ($rok) - wypożyczono $liczbaWypozyczen razy"
    }
}
```

```xml
<Button
    android:id="@+id/przyciskWypozycz"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="WYPOŻYCZ" />

<TextView
    android:id="@+id/napisFilm"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
val film = Film("Rejs", 1970)
lateinit var napisFilm: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisFilm = findViewById(R.id.napisFilm)
napisFilm.text = film.toString()
val przyciskWypozycz = findViewById<Button>(R.id.przyciskWypozycz)
przyciskWypozycz.setOnClickListener {
    wypozyczFilm()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun wypozyczFilm() {
    film.wypozycz()
    napisFilm.text = film.toString()
}
```

### CLS-02 · Class with state: a die that rolls only when available

Use for: 26.01 class Kosc (rzut tylko dla dostępnej kości, blokowanie).

```kotlin
// KLASA (nowy plik albo na dole MainActivity.kt)
class Kosc {
    var liczbaOczek = 0
    var dostepna = true

    fun rzuc() {
        if (dostepna) {
            liczbaOczek = kotlin.random.Random.nextInt(1, 7)
        }
    }

    fun zablokuj() {
        dostepna = false
    }
}
```

```xml
<Button
    android:id="@+id/przyciskRzutKosc"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="RZUT" />

<Button
    android:id="@+id/przyciskBlokuj"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="ZABLOKUJ" />

<TextView
    android:id="@+id/napisKosc"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="0" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
val kosc = Kosc()
lateinit var napisKosc: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisKosc = findViewById(R.id.napisKosc)
findViewById<Button>(R.id.przyciskRzutKosc).setOnClickListener {
    kosc.rzuc()
    napisKosc.text = kosc.liczbaOczek.toString()
}
findViewById<Button>(R.id.przyciskBlokuj).setOnClickListener {
    kosc.zablokuj()
}
```

### CLS-03 · Abstract class + inheritance

Use for: 26.01 Pytanie / PytanieZamkniete (and any "klasa bazowa + pochodna"). `abstract` = you can't create it directly. `open`/`abstract` members are overridden with `override`.

```kotlin
// KLASA (nowy plik albo na dole MainActivity.kt)
abstract class Pytanie(val tresc: String) {
    var odpowiedzPoprawna = false

    abstract fun sprawdzOdpowiedz(odpowiedz: Char): Boolean
}

class PytanieZamkniete(
    tresc: String,
    val odpowiedzA: String,
    val odpowiedzB: String,
    val odpowiedzC: String,
    val poprawna: Char
) : Pytanie(tresc) {

    override fun sprawdzOdpowiedz(odpowiedz: Char): Boolean {
        odpowiedzPoprawna = odpowiedz == poprawna
        return odpowiedzPoprawna
    }
}
```

```xml
<TextView
    android:id="@+id/napisSprawdzenie"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.TextView
```

```kotlin
// W onCreate (pod blokiem insets)
val pytanie = PytanieZamkniete("Stolica Polski?", "Kraków", "Warszawa", "Gdańsk", 'B')
val wynik = pytanie.sprawdzOdpowiedz('B')
findViewById<TextView>(R.id.napisSprawdzenie).text = "${pytanie.tresc} -> poprawna: $wynik"
```

### CLS-04 · Collection of objects: next one, after the last back to the first

Use for: quiz ("jeżeli istnieją następne pytania… w przeciwnym wypadku pierwsze"). "Aplikacja działa na wszystkich elementach kolekcji" = use `.size`, never a fixed 3.

```xml
<TextView
    android:id="@+id/napisElement"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:textSize="24sp" />

<Button
    android:id="@+id/przyciskKolejny"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="DALEJ" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
val pytaniaQuizu = arrayOf("Pytanie 1", "Pytanie 2", "Pytanie 3", "Pytanie 4")
var numerElementu = 0
var punktyQuizu = 0
lateinit var napisElement: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisElement = findViewById(R.id.napisElement)
napisElement.text = pytaniaQuizu[numerElementu]
val przyciskKolejny = findViewById<Button>(R.id.przyciskKolejny)
przyciskKolejny.setOnClickListener {
    kolejnyElement()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun kolejnyElement() {
    if (numerElementu < pytaniaQuizu.size - 1) {
        numerElementu++
    } else {
        numerElementu = 0
    }
    napisElement.text = pytaniaQuizu[numerElementu]
}
```

### CLS-05 · Static field: counter of created objects

Use for: "pole statyczne zliczające instancje klasy". Kotlin has no `static`, so it goes in a `companion object`.

```kotlin
// KLASA (nowy plik albo na dole MainActivity.kt)
class Osoba(val imie: String) {
    companion object {
        var liczbaOsob = 0
    }

    init {
        liczbaOsob++
    }
}
```

```xml
<TextView
    android:id="@+id/napisLiczbaOsob"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.TextView
```

```kotlin
// W onCreate (pod blokiem insets)
val pierwsza = Osoba("Anna")
val druga = Osoba("Jan")
findViewById<TextView>(R.id.napisLiczbaOsob).text = "Utworzono osób: ${Osoba.liczbaOsob}"
```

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
val przyciskWypozycz = findViewById<Button>(R.id.przyciskWypozycz)
przyciskWypozycz.setOnClickListener {
    wypozyczFilm()
}
pokazFilm()
```

```kotlin
// FUNKCJE (pod onCreate)
fun wypozyczFilm() {
    film.wypozycz()
    pokazFilm()
}

fun pokazFilm() {
    napisFilm.text = film.toString()
}
```

### CLS-02 · Class with state: a die that rolls only when available

Use for: 26.01 class Kosc (rzut tylko dla dostępnej kości, blokowanie). The same class as in the 26.01 exam solution.

```kotlin
// KLASA (nowy plik albo na dole MainActivity.kt)
class Kosc {
    var liczbaOczek = 0
    var dostepna = true

    fun rzuc() {
        if (dostepna) {
            liczbaOczek = (1..6).random()
        }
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
    android:text="ZABLOKUJ / ODBLOKUJ" />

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
val przyciskRzutKosc = findViewById<Button>(R.id.przyciskRzutKosc)
val przyciskBlokuj = findViewById<Button>(R.id.przyciskBlokuj)
przyciskRzutKosc.setOnClickListener {
    rzucKoscia()
}
przyciskBlokuj.setOnClickListener {
    zmienDostepnosc()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun rzucKoscia() {
    kosc.rzuc()
    napisKosc.text = "${kosc.liczbaOczek}"
}

fun zmienDostepnosc() {
    kosc.dostepna = !kosc.dostepna
}
```

### CLS-03 · Abstract class + inheritance

Use for: 26.01 Pytanie / PytanieZamkniete (and any "klasa bazowa + pochodna"). The same classes as in the 26.01 exam solution. `abstract` = you can't create it directly. The derived class writes `override` in front of the method it fills in.

```kotlin
// KLASA (nowy plik albo na dole MainActivity.kt)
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
```

```xml
<Button
    android:id="@+id/przyciskOdpowiedzB"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="ODPOWIEDZ B" />

<TextView
    android:id="@+id/napisSprawdzenie"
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
val pytanie = PytanieZamkniete("Stolica Polski?", R.drawable.obraz, "Kraków", "Warszawa", "Gdańsk", 'B')
lateinit var napisSprawdzenie: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisSprawdzenie = findViewById(R.id.napisSprawdzenie)
val przyciskOdpowiedzB = findViewById<Button>(R.id.przyciskOdpowiedzB)
przyciskOdpowiedzB.setOnClickListener {
    sprawdz('B')
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun sprawdz(odpowiedz: Char) {
    if (pytanie.sprawdzOdpowiedz(odpowiedz)) {
        napisSprawdzenie.text = "Dobrze!"
    } else {
        napisSprawdzenie.text = "Źle"
    }
}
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
var numerPytania = 0
lateinit var napisElement: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisElement = findViewById(R.id.napisElement)
val przyciskKolejny = findViewById<Button>(R.id.przyciskKolejny)
przyciskKolejny.setOnClickListener {
    nastepnePytanie()
}
pokazPytanie()
```

```kotlin
// FUNKCJE (pod onCreate)
fun nastepnePytanie() {
    numerPytania++
    if (numerPytania == pytaniaQuizu.size) {
        numerPytania = 0
    }
    pokazPytanie()
}

fun pokazPytanie() {
    napisElement.text = pytaniaQuizu[numerPytania]
}
```

### CLS-05 · Static field: counter of created objects

Use for: "pole statyczne zliczające instancje klasy". Kotlin has no `static`, so it goes in a `companion object`. `init` runs every time an object is created.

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
val anna = Osoba("Anna")
val jan = Osoba("Jan")
val napisLiczbaOsob = findViewById<TextView>(R.id.napisLiczbaOsob)
napisLiczbaOsob.text = "Utworzono osób: ${Osoba.liczbaOsob}"
```

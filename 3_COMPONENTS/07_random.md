# 07 · Random numbers (RND)

[⬅ component index](README.md)

`(1..6).random()` gives a random whole number **from 1 to 6, both included**, exactly like the sheet says "od 1 do 6". No import is needed.

### RND-01 · Random number from a range

Use for: "losowana jest liczba z zakresu".

```xml
<Button
    android:id="@+id/przyciskLosuj"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="LOSUJ" />

<TextView
    android:id="@+id/napisLosowa"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Wylosowano: " />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisLosowa: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisLosowa = findViewById(R.id.napisLosowa)
val przyciskLosuj = findViewById<Button>(R.id.przyciskLosuj)
przyciskLosuj.setOnClickListener {
    losuj()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun losuj() {
    val liczba = (1..6).random()
    napisLosowa.text = "Wylosowano: $liczba"
}
```

### RND-02 · Roll 5 dice into an array + sum of pips

Use for: "losowanych jest 5 liczb od 1 do 6", "suma oczek". `IntArray(5)` = an array of 5 zeros to fill. Need the dice images too? Use IMG-06.

```xml
<Button
    android:id="@+id/przyciskRzut"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="RZUT" />

<TextView
    android:id="@+id/napisRzut"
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
val kostki = IntArray(5)
lateinit var napisRzut: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisRzut = findViewById(R.id.napisRzut)
val przyciskRzut = findViewById<Button>(R.id.przyciskRzut)
przyciskRzut.setOnClickListener {
    rzucKostkami()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun rzucKostkami() {
    var suma = 0
    var tekst = ""
    for (i in 0 until kostki.size) {
        kostki[i] = (1..6).random()
        suma += kostki[i]
        tekst += "${kostki[i]} "
    }
    napisRzut.text = "$tekst= $suma"
}
```

### RND-03 · Points: sum of the values that came up at least twice

Use for: 24.06 / 25.01-SD dice game ("suma oczek dla wartości wylosowanych przynajmniej dwa razy"). Paste next to RND-02 or IMG-06 and call `policzPunkty(kostki)`. The array must be an `IntArray` (as in RND-02).

```kotlin
// FUNKCJE (pod onCreate)
fun policzPunkty(liczby: IntArray): Int {
    var suma = 0
    for (wartosc in 1..6) {
        var ileRazy = 0
        for (liczba in liczby) {
            if (liczba == wartosc) {
                ileRazy++
            }
        }
        if (ileRazy >= 2) {
            suma += wartosc * ileRazy
        }
    }
    return suma
}
```

### RND-04 · Random element of an array

Use for: random question, random tip, random color. `tablica.random()` picks one element.

```xml
<Button
    android:id="@+id/przyciskWylosujTekst"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="LOSUJ TEKST" />

<TextView
    android:id="@+id/napisWylosowanyTekst"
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
val porady = arrayOf("Pij wodę", "Idź na spacer", "Wyśpij się")
lateinit var napisWylosowanyTekst: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisWylosowanyTekst = findViewById(R.id.napisWylosowanyTekst)
val przyciskWylosujTekst = findViewById<Button>(R.id.przyciskWylosujTekst)
przyciskWylosujTekst.setOnClickListener {
    losujTekst()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun losujTekst() {
    napisWylosowanyTekst.text = porady.random()
}
```

### RND-05 · Random numbers without repeats (e.g. 6 out of 49)

Use for: lottery-style tasks. Draw again while the number is already in the list.

```xml
<Button
    android:id="@+id/przyciskLotto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="LOSUJ 6 Z 49" />

<TextView
    android:id="@+id/napisLotto"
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
lateinit var napisLotto: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisLotto = findViewById(R.id.napisLotto)
val przyciskLotto = findViewById<Button>(R.id.przyciskLotto)
przyciskLotto.setOnClickListener {
    losujBezPowtorzen()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun losujBezPowtorzen() {
    val wylosowane = ArrayList<Int>()
    while (wylosowane.size < 6) {
        val liczba = (1..49).random()
        if (!wylosowane.contains(liczba)) {
            wylosowane.add(liczba)
        }
    }
    napisLotto.text = "$wylosowane"
}
```

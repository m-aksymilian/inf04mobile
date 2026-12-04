# 04 · Buttons (BTN)

[⬅ component index](README.md)

### BTN-01 · Colored, centered, bold button

Use for: "kolor tła przycisku", "przycisk wyśrodkowany", "tekst pogrubiony". **On a Button use `backgroundTint`**, because `background` does nothing in the Material3 theme.

```xml
<Button
    android:id="@+id/przyciskKolorowy"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:layout_margin="10dp"
    android:backgroundTint="#D2691E"
    android:text="RZUĆ KOŚĆMI"
    android:textColor="#FFFFFF"
    android:textStyle="bold" />
```

### BTN-02 · Click → function (the standard pattern)

Use for: every button. The key wants "funkcja obsługująca zdarzenie kliknięcia", so the listener calls a function with a meaningful name.

```xml
<Button
    android:id="@+id/przyciskOk"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="OK" />

<TextView
    android:id="@+id/napisStatus"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Nie kliknięto" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisStatus: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisStatus = findViewById(R.id.napisStatus)
val przyciskOk = findViewById<Button>(R.id.przyciskOk)
przyciskOk.setOnClickListener {
    kliknietoOk()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun kliknietoOk() {
    napisStatus.text = "Kliknięto OK"
}
```

### BTN-03 · Reset button: everything back to the start state

Use for: "RESETUJ WYNIK", "wyczyść", "napisy wracają do stanu początkowego" (24.06). The reset function writes the same values the XML starts with.

```xml
<TextView
    android:id="@+id/napisPunkty"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Wynik gry: 0" />

<Button
    android:id="@+id/przyciskDodajPunkt"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="+1" />

<Button
    android:id="@+id/przyciskResetuj"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="RESETUJ WYNIK" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
var punkty = 0
lateinit var napisPunkty: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisPunkty = findViewById(R.id.napisPunkty)
val przyciskDodajPunkt = findViewById<Button>(R.id.przyciskDodajPunkt)
val przyciskResetuj = findViewById<Button>(R.id.przyciskResetuj)
przyciskDodajPunkt.setOnClickListener {
    dodajPunkt()
}
przyciskResetuj.setOnClickListener {
    resetuj()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun dodajPunkt() {
    punkty++
    napisPunkty.text = "Wynik gry: $punkty"
}

fun resetuj() {
    punkty = 0
    napisPunkty.text = "Wynik gry: 0"
}
```

### BTN-04 · On / off: button text changes on every click

Use for: "Włącz / Wyłącz", "Odkurzacz włączony / wyłączony" (25.01). A `Boolean` remembers the state, and `!` flips it.

```xml
<Button
    android:id="@+id/przyciskWlacz"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Włącz" />

<TextView
    android:id="@+id/napisStan"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Odkurzacz wyłączony" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
var wlaczony = false
lateinit var przyciskWlacz: Button
lateinit var napisStan: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
przyciskWlacz = findViewById(R.id.przyciskWlacz)
napisStan = findViewById(R.id.napisStan)
przyciskWlacz.setOnClickListener {
    przelacz()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun przelacz() {
    wlaczony = !wlaczony
    if (wlaczony) {
        przyciskWlacz.text = "Wyłącz"
        napisStan.text = "Odkurzacz włączony"
    } else {
        przyciskWlacz.text = "Włącz"
        napisStan.text = "Odkurzacz wyłączony"
    }
}
```

### BTN-05 · Counter +1 / −1, never below 0

Use for: "licznik polubień", "POLUB / USUŃ" (22.06).

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">

    <Button
        android:id="@+id/przyciskPlus"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="POLUB" />

    <Button
        android:id="@+id/przyciskMinus"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="USUŃ" />
</LinearLayout>

<TextView
    android:id="@+id/napisLicznik"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="end"
    android:text="0 polubień" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
var licznik = 0
lateinit var napisLicznik: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisLicznik = findViewById(R.id.napisLicznik)
val przyciskPlus = findViewById<Button>(R.id.przyciskPlus)
val przyciskMinus = findViewById<Button>(R.id.przyciskMinus)
przyciskPlus.setOnClickListener {
    zwieksz()
}
przyciskMinus.setOnClickListener {
    zmniejsz()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zwieksz() {
    licznik++
    pokazLicznik()
}

fun zmniejsz() {
    if (licznik > 0) {
        licznik--
    }
    pokazLicznik()
}

fun pokazLicznik() {
    napisLicznik.text = "$licznik polubień"
}
```

### BTN-06 · Carousel: next text from an array, after the last back to the first

Use for: "kolejne napisy… jeżeli wyświetlony jest ostatni, wyświetla pierwszy" (23.06 `>>`). In XML, `>>` must be written as `&gt;&gt;`.

```xml
<TextView
    android:id="@+id/napisKaruzela"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Dzień dobry" />

<Button
    android:id="@+id/przyciskNastepny"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:text="&gt;&gt;" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
val napisy = arrayOf("Dzień dobry", "Good morning", "Buenos dias")
var numerNapisu = 0
lateinit var napisKaruzela: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisKaruzela = findViewById(R.id.napisKaruzela)
val przyciskNastepny = findViewById<Button>(R.id.przyciskNastepny)
przyciskNastepny.setOnClickListener {
    nastepnyNapis()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun nastepnyNapis() {
    numerNapisu++
    if (numerNapisu == napisy.size) {
        numerNapisu = 0
    }
    napisKaruzela.text = napisy[numerNapisu]
}
```

### BTN-07 · One function for several buttons

Use for: many buttons that do almost the same thing (colors, answers, digits). Each button calls the same function and passes **its own value**.

```xml
<Button
    android:id="@+id/przyciskCzerwony"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="CZERWONY" />

<Button
    android:id="@+id/przyciskZielony"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="ZIELONY" />

<TextView
    android:id="@+id/napisWybrany"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="10dp"
    android:text="Wybierz kolor" />
```

```kotlin
// IMPORTY
import android.graphics.Color
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisWybrany: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisWybrany = findViewById(R.id.napisWybrany)
val przyciskCzerwony = findViewById<Button>(R.id.przyciskCzerwony)
val przyciskZielony = findViewById<Button>(R.id.przyciskZielony)
przyciskCzerwony.setOnClickListener {
    wybierzKolor("#DC143C")
}
przyciskZielony.setOnClickListener {
    wybierzKolor("#2E8B57")
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun wybierzKolor(kolor: String) {
    napisWybrany.setBackgroundColor(Color.parseColor(kolor))
}
```

### BTN-08 · Disable a button

Use for: "po 3 próbach przycisk nieaktywny", "koniec gry". `isEnabled = false` greys the button out and blocks clicks.

```xml
<Button
    android:id="@+id/przyciskProba"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="PRÓBA (3)" />
```

```kotlin
// IMPORTY
import android.widget.Button
```

```kotlin
// POLA (nad onCreate)
var pozostaleProby = 3
lateinit var przyciskProba: Button
```

```kotlin
// W onCreate (pod blokiem insets)
przyciskProba = findViewById(R.id.przyciskProba)
przyciskProba.setOnClickListener {
    proba()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun proba() {
    pozostaleProby--
    przyciskProba.text = "PRÓBA ($pozostaleProby)"
    if (pozostaleProby == 0) {
        przyciskProba.isEnabled = false
    }
}
```

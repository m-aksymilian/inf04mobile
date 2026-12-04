# 02 · Text (TXT)

[⬅ component index](README.md)

### TXT-01 · Title bar: big font, colored background, white text

Use for: every task's title ("czcionka większa od pozostałych", "kolor tła napisu"). Remove `textStyle` if bold isn't asked for.

```xml
<TextView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="#008080"
    android:padding="10dp"
    android:text="Tytuł aplikacji"
    android:textColor="#FFFFFF"
    android:textSize="28sp"
    android:textStyle="bold" />
```

### TXT-02 · Alignment: left / center / right

Use for: "napis wyrównany do prawej", "wyśrodkowany". `gravity` aligns the **text inside** a wide element. `layout_gravity` centers a **narrow element** (`wrap_content`) in its parent.

```xml
<TextView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="end"
    android:text="Do prawej (gravity end)" />

<TextView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center"
    android:text="Na środku (gravity center)" />

<TextView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:text="Wąski element na środku (layout_gravity)" />
```

### TXT-03 · Change a text from code

Use for: "napis zmienia się na…", "<x> polubień", "Autor: <numer>". `"$zmienna"` puts a value inside a text, and `"${obiekt.pole}"` does the same for a field.

```xml
<TextView
    android:id="@+id/napisWynik"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Autor: 00000000000" />

<Button
    android:id="@+id/przyciskZmien"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="ZMIEŃ" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisWynik: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisWynik = findViewById(R.id.napisWynik)
val przyciskZmien = findViewById<Button>(R.id.przyciskZmien)
przyciskZmien.setOnClickListener {
    zmienNapis()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zmienNapis() {
    val imie = "Ewa"
    napisWynik.text = "Witaj $imie"
}
```

### TXT-04 · Font size from code

Use for: "rozmiar czcionki zmienia się na wartość suwaka". `textSize` in code is already in sp, and it needs a `Float`.

```xml
<TextView
    android:id="@+id/napisTekst"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Dzień dobry" />

<Button
    android:id="@+id/przyciskWieksza"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="WIĘKSZA" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisTekst: TextView
var rozmiar = 14
```

```kotlin
// W onCreate (pod blokiem insets)
napisTekst = findViewById(R.id.napisTekst)
val przyciskWieksza = findViewById<Button>(R.id.przyciskWieksza)
przyciskWieksza.setOnClickListener {
    powiekszCzcionke()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun powiekszCzcionke() {
    rozmiar += 2
    napisTekst.textSize = rozmiar.toFloat()
}
```

### TXT-05 · Text color / background color from code

Use for: "zmień kolor", highlighting. `Color.parseColor("#RRGGBB")` takes the same hex as the XML.

```xml
<TextView
    android:id="@+id/napisKolor"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="10dp"
    android:text="Kolorowy napis" />

<Button
    android:id="@+id/przyciskKolor"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="KOLOR" />
```

```kotlin
// IMPORTY
import android.graphics.Color
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisKolor: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisKolor = findViewById(R.id.napisKolor)
val przyciskKolor = findViewById<Button>(R.id.przyciskKolor)
przyciskKolor.setOnClickListener {
    zmienKolor()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zmienKolor() {
    napisKolor.setTextColor(Color.parseColor("#FFFFFF"))
    napisKolor.setBackgroundColor(Color.parseColor("#DC143C"))
}
```

### TXT-06 · Show / hide an element

Use for: "po kliknięciu pojawia się…". `View.GONE` = hidden and takes no space, `View.VISIBLE` = shown.

```xml
<Button
    android:id="@+id/przyciskPokaz"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="POKAŻ / UKRYJ" />

<TextView
    android:id="@+id/napisUkryty"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Ukryta treść"
    android:visibility="gone" />
```

```kotlin
// IMPORTY
import android.view.View
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
var pokazany = false
lateinit var napisUkryty: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisUkryty = findViewById(R.id.napisUkryty)
val przyciskPokaz = findViewById<Button>(R.id.przyciskPokaz)
przyciskPokaz.setOnClickListener {
    pokazUkryj()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun pokazUkryj() {
    pokazany = !pokazany
    if (pokazany) {
        napisUkryty.visibility = View.VISIBLE
    } else {
        napisUkryty.visibility = View.GONE
    }
}
```

# 03 · Edit fields (INP)

[⬅ component index](README.md)

Reading a field: `pole.text.toString()`. Writing to it: `pole.setText("...")`, not `pole.text = ...`.

### INP-01 · Edit field with hint and colors

Use for: "pole edycyjne z podpowiedzią", "kolor tła pola", "kolor czcionki i podpowiedzi". A colored `background` removes the underline, which is fine.

```xml
<EditText
    android:id="@+id/poleTekst"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="#87CEEB"
    android:hint="Podpowiedź"
    android:inputType="text"
    android:padding="10dp"
    android:textColor="#000080"
    android:textColorHint="#000080" />
```

### INP-02 · E-mail + password ×2: check `@` and equal passwords

Use for: 21.06 / 22.01 "Rejestruj konto". `textPassword` hides the characters. The `if / else if` order = which message wins.

```xml
<EditText
    android:id="@+id/poleEmail"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="email"
    android:inputType="textEmailAddress" />

<EditText
    android:id="@+id/poleHaslo"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="hasło"
    android:inputType="textPassword" />

<EditText
    android:id="@+id/polePowtorzHaslo"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="powtórz hasło"
    android:inputType="textPassword" />

<Button
    android:id="@+id/przyciskZatwierdz"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:text="ZATWIERDŹ" />

<TextView
    android:id="@+id/napisKomunikat"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center"
    android:text="Autor: 00000000000" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var poleEmail: EditText
lateinit var poleHaslo: EditText
lateinit var polePowtorzHaslo: EditText
lateinit var napisKomunikat: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
poleEmail = findViewById(R.id.poleEmail)
poleHaslo = findViewById(R.id.poleHaslo)
polePowtorzHaslo = findViewById(R.id.polePowtorzHaslo)
napisKomunikat = findViewById(R.id.napisKomunikat)
val przyciskZatwierdz = findViewById<Button>(R.id.przyciskZatwierdz)
przyciskZatwierdz.setOnClickListener {
    zatwierdz()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zatwierdz() {
    val email = poleEmail.text.toString()
    val haslo = poleHaslo.text.toString()
    val powtorzoneHaslo = polePowtorzHaslo.text.toString()
    if (!email.contains("@")) {
        napisKomunikat.text = "Nieprawidłowy adres e-mail"
    } else if (haslo != powtorzoneHaslo) {
        napisKomunikat.text = "Hasła się różnią"
    } else {
        napisKomunikat.text = "Witaj $email"
    }
}
```

### INP-03 · Numbers only + range check (1..12)

Use for: "pole umożliwiające wpisywanie jedynie liczb", "jeśli jest z przedziału". `toIntOrNull()` gives `null` for an empty or wrong value instead of crashing (`toInt()` crashes).

```xml
<EditText
    android:id="@+id/poleLiczba"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Podaj nr prania 1..12"
    android:inputType="number" />

<Button
    android:id="@+id/przyciskZatwierdz"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Zatwierdź" />

<TextView
    android:id="@+id/napisLiczba"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Numer prania: nie podano" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var poleLiczba: EditText
lateinit var napisLiczba: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
poleLiczba = findViewById(R.id.poleLiczba)
napisLiczba = findViewById(R.id.napisLiczba)
val przyciskZatwierdz = findViewById<Button>(R.id.przyciskZatwierdz)
przyciskZatwierdz.setOnClickListener {
    zatwierdzLiczbe()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zatwierdzLiczbe() {
    val liczba = poleLiczba.text.toString().toIntOrNull()
    if (liczba != null && liczba >= 1 && liczba <= 12) {
        napisLiczba.text = "Numer prania: $liczba"
    }
}
```

### INP-04 · Decimal number + calculation

Use for: "oblicz", prices, BMI, averages. `numberDecimal` allows a dot. `toDoubleOrNull()` is safe like `toIntOrNull()`.

```xml
<EditText
    android:id="@+id/polePierwsza"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Pierwsza liczba"
    android:inputType="numberDecimal" />

<EditText
    android:id="@+id/poleDruga"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Druga liczba"
    android:inputType="numberDecimal" />

<Button
    android:id="@+id/przyciskOblicz"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="OBLICZ" />

<TextView
    android:id="@+id/napisSuma"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Suma: " />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var polePierwsza: EditText
lateinit var poleDruga: EditText
lateinit var napisSuma: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
polePierwsza = findViewById(R.id.polePierwsza)
poleDruga = findViewById(R.id.poleDruga)
napisSuma = findViewById(R.id.napisSuma)
val przyciskOblicz = findViewById<Button>(R.id.przyciskOblicz)
przyciskOblicz.setOnClickListener {
    oblicz()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun oblicz() {
    val pierwsza = polePierwsza.text.toString().toDoubleOrNull()
    val druga = poleDruga.text.toString().toDoubleOrNull()
    if (pierwsza == null || druga == null) {
        napisSuma.text = "Podaj obie liczby"
    } else {
        napisSuma.text = "Suma: ${pierwsza + druga}"
    }
}
```

### INP-05 · Time field with a start value 16:00

Use for: "pole dedykowane do zapisu czasu z wartością początkową 16:00" (24.01). Read it like any edit field: `val czas = poleCzas.text.toString()` (field + `findViewById` as in INP-03).

```xml
<EditText
    android:id="@+id/poleCzas"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:inputType="time"
    android:text="16:00" />
```

### INP-06 · Empty-field check + clearing the field

Use for: "nie dodawaj pustych", "po dodaniu pole jest czyszczone". `trim()` removes spaces, so "   " counts as empty.

```xml
<EditText
    android:id="@+id/poleWpis"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Wpisz tekst"
    android:inputType="text" />

<Button
    android:id="@+id/przyciskWyslij"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="WYŚLIJ" />

<TextView
    android:id="@+id/napisOstatni"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var poleWpis: EditText
lateinit var napisOstatni: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
poleWpis = findViewById(R.id.poleWpis)
napisOstatni = findViewById(R.id.napisOstatni)
val przyciskWyslij = findViewById<Button>(R.id.przyciskWyslij)
przyciskWyslij.setOnClickListener {
    wyslij()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun wyslij() {
    val tekst = poleWpis.text.toString().trim()
    if (tekst.isEmpty()) {
        napisOstatni.text = "Pole jest puste"
    } else {
        napisOstatni.text = tekst
        poleWpis.setText("")
    }
}
```

### INP-07 · Multi-line field

Use for: note content, descriptions.

```xml
<EditText
    android:id="@+id/poleOpis"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="top"
    android:hint="Treść notatki"
    android:inputType="textMultiLine"
    android:minLines="3" />
```

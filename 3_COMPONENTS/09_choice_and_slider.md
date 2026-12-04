# 09 · Radio, checkbox, switch, slider (CHO)

[⬅ component index](README.md)

### CHO-01 · Radio buttons: only one can be checked + reading the choice

Use for: quiz answers (26.01), "jednocześnie można wybrać tylko jedno pole radio". The `RadioGroup` makes them exclusive.

```xml
<RadioGroup
    android:id="@+id/grupaOdpowiedzi"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">

    <RadioButton
        android:id="@+id/odpowiedzA"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Na Rysiance." />

    <RadioButton
        android:id="@+id/odpowiedzB"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Na Wielkiej Raczy." />

    <RadioButton
        android:id="@+id/odpowiedzC"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Na Wielkiej Rycerzowej." />
</RadioGroup>

<Button
    android:id="@+id/przyciskSprawdz"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:text="DALEJ" />

<TextView
    android:id="@+id/napisOdpowiedz"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var grupaOdpowiedzi: RadioGroup
lateinit var odpowiedzA: RadioButton
lateinit var odpowiedzB: RadioButton
lateinit var odpowiedzC: RadioButton
lateinit var napisOdpowiedz: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
grupaOdpowiedzi = findViewById(R.id.grupaOdpowiedzi)
odpowiedzA = findViewById(R.id.odpowiedzA)
odpowiedzB = findViewById(R.id.odpowiedzB)
odpowiedzC = findViewById(R.id.odpowiedzC)
napisOdpowiedz = findViewById(R.id.napisOdpowiedz)
val przyciskSprawdz = findViewById<Button>(R.id.przyciskSprawdz)
przyciskSprawdz.setOnClickListener {
    sprawdzOdpowiedz()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun sprawdzOdpowiedz() {
    var odpowiedz = ' '
    if (odpowiedzA.isChecked) {
        odpowiedz = 'A'
    } else if (odpowiedzB.isChecked) {
        odpowiedz = 'B'
    } else if (odpowiedzC.isChecked) {
        odpowiedz = 'C'
    }
    if (odpowiedz == 'B') {
        napisOdpowiedz.text = "Dobrze!"
    } else {
        napisOdpowiedz.text = "Źle, wybrano: $odpowiedz"
    }
    grupaOdpowiedzi.clearCheck()
}
```

### CHO-02 · White radio buttons on a dark background

Use for: "biały kolor czcionki dla elementów" (26.01 quiz). `buttonTint` colors the circle.

```xml
<RadioButton
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:buttonTint="#FFFFFF"
    android:text="Odpowiedź"
    android:textColor="#FFFFFF" />
```

### CHO-03 · CheckBox

Use for: "zgoda", "ważna", "wykonane". Read it with `isChecked`, and set it with `isChecked = true`.

```xml
<CheckBox
    android:id="@+id/poleWazna"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Ważna" />

<Button
    android:id="@+id/przyciskZapiszWazna"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="ZAPISZ" />

<TextView
    android:id="@+id/napisWazna"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var poleWazna: CheckBox
lateinit var napisWazna: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
poleWazna = findViewById(R.id.poleWazna)
napisWazna = findViewById(R.id.napisWazna)
val przyciskZapiszWazna = findViewById<Button>(R.id.przyciskZapiszWazna)
przyciskZapiszWazna.setOnClickListener {
    zapiszWazna()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zapiszWazna() {
    if (poleWazna.isChecked) {
        napisWazna.text = "Notatka ważna"
    } else {
        napisWazna.text = "Notatka zwykła"
    }
}
```

### CHO-04 · Switch reacting immediately

Use for: "przełącznik", "pokaż tylko wykonane". The listener runs on every change, so no button is needed.

```xml
<Switch
    android:id="@+id/przelacznik"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Tryb nocny" />

<TextView
    android:id="@+id/napisPrzelacznik"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Wyłączony" />
```

```kotlin
// IMPORTY
import android.widget.Switch
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisPrzelacznik: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisPrzelacznik = findViewById(R.id.napisPrzelacznik)
val przelacznik = findViewById<Switch>(R.id.przelacznik)
przelacznik.setOnCheckedChangeListener { przycisk, zaznaczony ->
    zmienTryb(zaznaczony)
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zmienTryb(wlaczony: Boolean) {
    if (wlaczony) {
        napisPrzelacznik.text = "Włączony"
    } else {
        napisPrzelacznik.text = "Wyłączony"
    }
}
```

### CHO-05 · Slider (SeekBar) with its value shown next to it

Use for: "suwak… wartość wyświetla się w polu tekstowym obok suwaka" (24.01), "Rozmiar: <wartość>" (23.06). `progress` is always a whole number. The two empty functions **must** stay.

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center_vertical"
    android:orientation="horizontal">

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Ile ma lat?" />

    <TextView
        android:id="@+id/napisWartosc"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginStart="10dp"
        android:text="0" />

    <SeekBar
        android:id="@+id/suwak"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:max="20" />
</LinearLayout>
```

```kotlin
// IMPORTY
import android.widget.SeekBar
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisWartosc: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisWartosc = findViewById(R.id.napisWartosc)
val suwak = findViewById<SeekBar>(R.id.suwak)
suwak.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
    override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
        pokazWartosc(progress)
    }

    override fun onStartTrackingTouch(seekBar: SeekBar?) {
    }

    override fun onStopTrackingTouch(seekBar: SeekBar?) {
    }
})
```

```kotlin
// FUNKCJE (pod onCreate)
fun pokazWartosc(wartosc: Int) {
    napisWartosc.text = "$wartosc"
}
```

### CHO-06 · Slider changes the font size

Use for: 23.06 "rozmiar czcionki cytatu jest zmieniany na aktualną wartość suwaka".

```xml
<TextView
    android:id="@+id/napisRozmiar"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Rozmiar: "
    android:textSize="22sp" />

<SeekBar
    android:id="@+id/suwakRozmiar"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:max="40" />

<TextView
    android:id="@+id/napisCytat"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Dzień dobry" />
```

```kotlin
// IMPORTY
import android.widget.SeekBar
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisRozmiar: TextView
lateinit var napisCytat: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisRozmiar = findViewById(R.id.napisRozmiar)
napisCytat = findViewById(R.id.napisCytat)
val suwakRozmiar = findViewById<SeekBar>(R.id.suwakRozmiar)
suwakRozmiar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
    override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
        zmienRozmiar(progress)
    }

    override fun onStartTrackingTouch(seekBar: SeekBar?) {
    }

    override fun onStopTrackingTouch(seekBar: SeekBar?) {
    }
})
```

```kotlin
// FUNKCJE (pod onCreate)
fun zmienRozmiar(rozmiar: Int) {
    napisRozmiar.text = "Rozmiar: $rozmiar"
    napisCytat.textSize = rozmiar.toFloat()
}
```

### CHO-07 · Change the slider's maximum from code

Use for: "wartość maksymalna suwaka zmienia się na 18 dla psa…" (24.01). If the current value is bigger, the slider moves down by itself.

```xml
<SeekBar
    android:id="@+id/suwakMax"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:max="20" />

<Button
    android:id="@+id/przyciskMax9"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="MAX 9" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.SeekBar
```

```kotlin
// POLA (nad onCreate)
lateinit var suwakMax: SeekBar
```

```kotlin
// W onCreate (pod blokiem insets)
suwakMax = findViewById(R.id.suwakMax)
val przyciskMax9 = findViewById<Button>(R.id.przyciskMax9)
przyciskMax9.setOnClickListener {
    ustawMaksimum(9)
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun ustawMaksimum(maksimum: Int) {
    suwakMax.max = maksimum
}
```

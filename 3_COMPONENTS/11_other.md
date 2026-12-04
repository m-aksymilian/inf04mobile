# 11 · Other useful bits (OTH)

[⬅ component index](README.md)

### OTH-01 · Current date and time as text

Use for: "data dodania notatki", "aktualna data".

```xml
<TextView
    android:id="@+id/napisData"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
```

```kotlin
// W onCreate (pod blokiem insets)
val format = SimpleDateFormat("dd.MM.yyyy HH:mm")
val teraz = format.format(Date())
val napisData = findViewById<TextView>(R.id.napisData)
napisData.text = "Dodano: $teraz"
```

### OTH-02 · Change the page background from code

Use for: "po kliknięciu zmienia się kolor tła". `R.id.main` is the root of every layout.

```xml
<Button
    android:id="@+id/przyciskTlo"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="ZMIEŃ TŁO" />
```

```kotlin
// IMPORTY
import android.graphics.Color
import android.view.View
import android.widget.Button
```

```kotlin
// POLA (nad onCreate)
lateinit var strona: View
```

```kotlin
// W onCreate (pod blokiem insets)
strona = findViewById(R.id.main)
val przyciskTlo = findViewById<Button>(R.id.przyciskTlo)
przyciskTlo.setOnClickListener {
    zmienTlo()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zmienTlo() {
    strona.setBackgroundColor(Color.parseColor("#90EE90"))
}
```

### OTH-03 · Countdown timer

Use for: games with a time limit. `onTick` runs every second, `onFinish` at the end. The button is off while the timer runs, so it can't be started twice.

```xml
<Button
    android:id="@+id/przyciskStart"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="START" />

<TextView
    android:id="@+id/napisCzas"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="10"
    android:textSize="40sp" />
```

```kotlin
// IMPORTY
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
lateinit var napisCzas: TextView
lateinit var przyciskStart: Button
```

```kotlin
// W onCreate (pod blokiem insets)
napisCzas = findViewById(R.id.napisCzas)
przyciskStart = findViewById(R.id.przyciskStart)
przyciskStart.setOnClickListener {
    odliczaj()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun odliczaj() {
    przyciskStart.isEnabled = false
    object : CountDownTimer(10000, 1000) {
        override fun onTick(pozostalo: Long) {
            val sekundy = pozostalo / 1000
            napisCzas.text = "$sekundy"
        }

        override fun onFinish() {
            napisCzas.text = "Koniec!"
            przyciskStart.isEnabled = true
        }
    }.start()
}
```

# 05 · Messages (MSG)

[⬅ component index](README.md)

"Okno z komunikatem" = Toast or AlertDialog. "Napis pod przyciskiem" = a TextView (TXT-03).

### MSG-01 · Toast (short message at the bottom)

Use for: "wyświetl komunikat", quick feedback. `this` = the activity.

```xml
<Button
    android:id="@+id/przyciskToast"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="POKAŻ KOMUNIKAT" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.Toast
```

```kotlin
// W onCreate (pod blokiem insets)
val przyciskToast = findViewById<Button>(R.id.przyciskToast)
przyciskToast.setOnClickListener {
    pokazKomunikat()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun pokazKomunikat() {
    Toast.makeText(this, "Dane zapisane", Toast.LENGTH_SHORT).show()
}
```

### MSG-02 · Dialog window with OK

Use for: "okno z komunikatem" (24.01 lets you choose a window or a text under the button).

```xml
<Button
    android:id="@+id/przyciskOkno"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="OKNO" />
```

```kotlin
// IMPORTY
import android.widget.Button
import androidx.appcompat.app.AlertDialog
```

```kotlin
// W onCreate (pod blokiem insets)
val przyciskOkno = findViewById<Button>(R.id.przyciskOkno)
przyciskOkno.setOnClickListener {
    pokazOkno("Wizyta zapisana")
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun pokazOkno(tresc: String) {
    AlertDialog.Builder(this)
        .setTitle("Komunikat")
        .setMessage(tresc)
        .setPositiveButton("OK", null)
        .show()
}
```

### MSG-03 · Yes / No dialog (confirm)

Use for: "czy na pewno usunąć?". The code in `{ dialog, which -> ... }` runs only after TAK.

```xml
<Button
    android:id="@+id/przyciskUsun"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="USUŃ" />

<TextView
    android:id="@+id/napisDecyzja"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
```

```kotlin
// POLA (nad onCreate)
lateinit var napisDecyzja: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisDecyzja = findViewById(R.id.napisDecyzja)
val przyciskUsun = findViewById<Button>(R.id.przyciskUsun)
przyciskUsun.setOnClickListener {
    zapytajOUsuniecie()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zapytajOUsuniecie() {
    AlertDialog.Builder(this)
        .setMessage("Czy na pewno usunąć?")
        .setPositiveButton("TAK") { dialog, which ->
            napisDecyzja.text = "Usunięto"
        }
        .setNegativeButton("NIE", null)
        .show()
}
```

### MSG-04 · Form summary: values separated by commas

Use for: "wartości z formularza … rozdzielone przecinkiem" (24.01 vet). Put the values in one text with `", "` between them.

```xml
<EditText
    android:id="@+id/poleImie"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Imię i nazwisko"
    android:inputType="textPersonName" />

<EditText
    android:id="@+id/poleCel"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Cel wizyty"
    android:inputType="text" />

<Button
    android:id="@+id/przyciskPodsumuj"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="OK" />

<TextView
    android:id="@+id/napisPodsumowanie"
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
lateinit var poleImie: EditText
lateinit var poleCel: EditText
lateinit var napisPodsumowanie: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
poleImie = findViewById(R.id.poleImie)
poleCel = findViewById(R.id.poleCel)
napisPodsumowanie = findViewById(R.id.napisPodsumowanie)
val przyciskPodsumuj = findViewById<Button>(R.id.przyciskPodsumuj)
przyciskPodsumuj.setOnClickListener {
    podsumuj()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun podsumuj() {
    val imie = poleImie.text.toString()
    val cel = poleCel.text.toString()
    napisPodsumowanie.text = "$imie, $cel, 16:00"
}
```

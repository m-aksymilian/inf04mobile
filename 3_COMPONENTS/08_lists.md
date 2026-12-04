# 08 · Lists (LST)

[⬅ component index](README.md)

A list always has 3 parts: a **collection** (`ArrayList`) → an **adapter** (`ArrayAdapter`) → the **ListView**. Change the collection, then call `adapter.notifyDataSetChanged()`. **Never put a ListView inside a ScrollView**, because it then shows only one row.

### LST-01 · Fixed list from an array

Use for: "lista z elementami: Pies, Kot, Świnka morska". `wrap_content` height = the list is as tall as its items (when it's not in a ScrollView).

```xml
<ListView
    android:id="@+id/listaStala"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.ArrayAdapter
import android.widget.ListView
```

```kotlin
// POLA (nad onCreate)
val gatunki = arrayOf("Pies", "Kot", "Świnka morska")
```

```kotlin
// W onCreate (pod blokiem insets)
val listaStala = findViewById<ListView>(R.id.listaStala)
listaStala.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, gatunki)
```

### LST-02 · List + adding items from a field

Use for: "dopisanie do kolekcji treści z pola edycyjnego, widok listy jest automatycznie odświeżany" (23.01). The XML is LAY-04 + a ListView.

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">

    <EditText
        android:id="@+id/poleNowaNotatka"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:hint="Nowy element"
        android:inputType="text" />

    <Button
        android:id="@+id/przyciskDodajNotatke"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="DODAJ" />
</LinearLayout>

<ListView
    android:id="@+id/listaNotatek"
    android:layout_width="match_parent"
    android:layout_height="match_parent" />
```

```kotlin
// IMPORTY
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
```

```kotlin
// POLA (nad onCreate)
val notatki = arrayListOf("Zakupy: chleb, masło, ser", "Do zrobienia: obiad, umyć podłogi")
lateinit var adapterNotatek: ArrayAdapter<String>
lateinit var poleNowaNotatka: EditText
```

```kotlin
// W onCreate (pod blokiem insets)
poleNowaNotatka = findViewById(R.id.poleNowaNotatka)
val listaNotatek = findViewById<ListView>(R.id.listaNotatek)
adapterNotatek = ArrayAdapter(this, android.R.layout.simple_list_item_1, notatki)
listaNotatek.adapter = adapterNotatek
val przyciskDodajNotatke = findViewById<Button>(R.id.przyciskDodajNotatke)
przyciskDodajNotatke.setOnClickListener {
    dodajNotatke()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun dodajNotatke() {
    notatki.add(poleNowaNotatka.text.toString())
    adapterNotatek.notifyDataSetChanged()
    poleNowaNotatka.setText("")
}
```

### LST-03 · Divider: color and height

Use for: "kolor separatora Crimson, separator jest widoczny". Without `dividerHeight` the color may not show.

```xml
<ListView
    android:id="@+id/listaZSeparatorem"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:divider="#DC143C"
    android:dividerHeight="2dp" />
```

### LST-04 · Click on a list item → which one?

Use for: "po kliknięciu gatunku z listy…" (24.01: changes the slider max). `position` = index in the collection.

```xml
<ListView
    android:id="@+id/listaWybor"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />

<TextView
    android:id="@+id/napisWybrano"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Nic nie wybrano" />
```

```kotlin
// IMPORTY
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
val zwierzeta = arrayOf("Pies", "Kot", "Świnka morska")
lateinit var napisWybrano: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
napisWybrano = findViewById(R.id.napisWybrano)
val listaWybor = findViewById<ListView>(R.id.listaWybor)
listaWybor.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, zwierzeta)
listaWybor.setOnItemClickListener { parent, view, position, id ->
    wybierz(position)
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun wybierz(numer: Int) {
    napisWybrano.text = "Wybrano: ${zwierzeta[numer]}"
}
```

### LST-05 · List of objects (class + `toString`)

Use for: "lista przechowuje elementy notatki", "kolekcja obiektów klasy Notatka" (26.06). The list shows what `toString()` returns, and `\n` makes a second line.

```xml
<ListView
    android:id="@+id/listaObiektow"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />

<Button
    android:id="@+id/przyciskDodajObiekt"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="DODAJ" />
```

```kotlin
// KLASA (nowy plik Notatka.kt obok MainActivity.kt albo na samym dole MainActivity.kt)
class Notatka(var tytul: String, var tresc: String, var wazna: Boolean) {
    override fun toString(): String {
        return "$tytul\n$tresc"
    }
}
```

```kotlin
// IMPORTY
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
```

```kotlin
// POLA (nad onCreate)
val notatkiObiekty = ArrayList<Notatka>()
lateinit var adapterObiektow: ArrayAdapter<Notatka>
```

```kotlin
// W onCreate (pod blokiem insets)
notatkiObiekty.add(Notatka("tenis", "Gra z Ewą w poniedziałek", false))
val listaObiektow = findViewById<ListView>(R.id.listaObiektow)
adapterObiektow = ArrayAdapter(this, android.R.layout.simple_list_item_1, notatkiObiekty)
listaObiektow.adapter = adapterObiektow
val przyciskDodajObiekt = findViewById<Button>(R.id.przyciskDodajObiekt)
przyciskDodajObiekt.setOnClickListener {
    dodajObiekt()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun dodajObiekt() {
    notatkiObiekty.add(Notatka("Nowa", "Treść notatki", false))
    adapterObiektow.notifyDataSetChanged()
}
```

### LST-06 · Delete an item with a long click

Use for: "usuwanie elementu z listy". Return `true` = the click was handled.

```xml
<ListView
    android:id="@+id/listaDoUsuwania"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.ArrayAdapter
import android.widget.ListView
```

```kotlin
// POLA (nad onCreate)
val elementy = arrayListOf("Pierwszy", "Drugi", "Trzeci")
lateinit var adapterElementow: ArrayAdapter<String>
```

```kotlin
// W onCreate (pod blokiem insets)
val listaDoUsuwania = findViewById<ListView>(R.id.listaDoUsuwania)
adapterElementow = ArrayAdapter(this, android.R.layout.simple_list_item_1, elementy)
listaDoUsuwania.adapter = adapterElementow
listaDoUsuwania.setOnItemLongClickListener { parent, view, position, id ->
    usunElement(position)
    true
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun usunElement(numer: Int) {
    elementy.removeAt(numer)
    adapterElementow.notifyDataSetChanged()
}
```

### LST-07 · Spinner (dropdown list) + the selected item

Use for: "lista rozwijana", choosing a category. Read the choice with `spinner.selectedItem.toString()` or `selectedItemPosition`.

```xml
<Spinner
    android:id="@+id/listaRozwijana"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />

<Button
    android:id="@+id/przyciskPokazWybor"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="POKAŻ" />

<TextView
    android:id="@+id/napisWyborSpinner"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
```

```kotlin
// POLA (nad onCreate)
val kategorie = arrayOf("Dom", "Praca", "Szkoła")
lateinit var listaRozwijana: Spinner
lateinit var napisWyborSpinner: TextView
```

```kotlin
// W onCreate (pod blokiem insets)
listaRozwijana = findViewById(R.id.listaRozwijana)
napisWyborSpinner = findViewById(R.id.napisWyborSpinner)
listaRozwijana.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, kategorie)
val przyciskPokazWybor = findViewById<Button>(R.id.przyciskPokazWybor)
przyciskPokazWybor.setOnClickListener {
    pokazWybor()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun pokazWybor() {
    napisWyborSpinner.text = "Kategoria: ${listaRozwijana.selectedItem}"
}
```

### LST-08 · Filtering: show only the matching items

Use for: "wyszukaj", "pokaż tylko…". Keep **two** collections: all items, plus the visible ones that the adapter shows.

```xml
<EditText
    android:id="@+id/poleFiltr"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Szukaj"
    android:inputType="text" />

<Button
    android:id="@+id/przyciskFiltruj"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="FILTRUJ" />

<ListView
    android:id="@+id/listaFiltrowana"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

```kotlin
// IMPORTY
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
```

```kotlin
// POLA (nad onCreate)
val wszystkie = arrayListOf("Kupić chleb", "Umyć auto", "Kupić mleko")
val widoczne = ArrayList<String>()
lateinit var adapterWidocznych: ArrayAdapter<String>
lateinit var poleFiltr: EditText
```

```kotlin
// W onCreate (pod blokiem insets)
poleFiltr = findViewById(R.id.poleFiltr)
widoczne.addAll(wszystkie)
val listaFiltrowana = findViewById<ListView>(R.id.listaFiltrowana)
adapterWidocznych = ArrayAdapter(this, android.R.layout.simple_list_item_1, widoczne)
listaFiltrowana.adapter = adapterWidocznych
val przyciskFiltruj = findViewById<Button>(R.id.przyciskFiltruj)
przyciskFiltruj.setOnClickListener {
    filtruj()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun filtruj() {
    val szukany = poleFiltr.text.toString()
    widoczne.clear()
    for (element in wszystkie) {
        if (element.contains(szukany, true)) {
            widoczne.add(element)
        }
    }
    adapterWidocznych.notifyDataSetChanged()
}
```

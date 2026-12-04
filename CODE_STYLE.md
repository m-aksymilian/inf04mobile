# How the code in this toolbox is written

[⬅ main playbook](README.md)

Every exam solution, practice app and component uses the same **plain exam style**: only what the INF.04 keys check and what you can retype from memory. If something here looks unfamiliar, it shouldn't be in the toolbox.

## 1. The project

- Android Studio → **Empty Views Activity**, language **Kotlin**: the layout is XML (`activity_main.xml`), the code is `MainActivity.kt`. Never "Empty Activity" (that is Jetpack Compose).
- The root of the layout is a vertical `LinearLayout` with `android:id="@+id/main"` (the base code looks it up). Rows inside are nested horizontal `LinearLayout`s.
- Texts, colours (`#RRGGBB`) and sizes (`dp` for distances, `sp` for fonts) are typed straight into the XML.

## 2. The shape of MainActivity.kt

```kotlin
class MainActivity : AppCompatActivity() {
    lateinit var napisLicznik: TextView          // 1. fields: the views your functions use
    var licznik = 0                              //    and the app's data

    override fun onCreate(savedInstanceState: Bundle?) {
        // ... the base code Android Studio wrote (keep it) ...
        napisLicznik = findViewById(R.id.napisLicznik)          // 2. find the views
        val przyciskDodaj = findViewById<Button>(R.id.przyciskDodaj)
        przyciskDodaj.setOnClickListener {                       // 3. a click calls a named function
            dodaj()
        }
    }

    fun dodaj() {                                // 4. functions below onCreate
        licznik++
        napisLicznik.text = "$licznik polubień"
    }
}
```

The components are cut into exactly these places: `// IMPORTY`, `// POLA (nad onCreate)`, `// W onCreate (pod blokiem insets)`, `// FUNKCJE (pod onCreate)`, `// KLASA` (a new file, or the bottom of `MainActivity.kt`).

## 3. Names

| View | id / variable | Example |
|---|---|---|
| TextView | `napis…` | `napisWynik` |
| EditText | `pole…` | `poleEmail` |
| Button | `przycisk…` | `przyciskZatwierdz` |
| ImageView | `obraz…` | `obrazKosc` |
| ListView / Spinner | `lista…` | `listaNotatek` |
| SeekBar | `suwak…` | `suwakRozmiar` |
| RadioGroup / RadioButton | `grupa…` / `odpowiedz…` | `grupaOdpowiedzi`, `odpowiedzA` |
| Switch | `przelacznik…` | `przelacznikWlacz` |

The variable has the same name as the id. Polish words written in full, functions named after what they do (`zatwierdz`, `rzucKoscmi`, `pokazPytanie`).

## 4. Reading and writing

```kotlin
val email = poleEmail.text.toString()                 // read an EditText
val liczba = poleLiczba.text.toString().toIntOrNull() // a number: null when empty or wrong (toInt() crashes)
poleWpis.setText("")                                  // write an EditText: setText, not text =
napisWynik.text = "Witaj $email"                      // a TextView: text =, the value inside with $
napisFilm.text = "Rok: ${film.rok}"                   // a field of an object: ${ }
```

## 5. Conditions and loops

```kotlin
if (!email.contains("@")) {
    napisKomunikat.text = "Nieprawidłowy adres e-mail"
} else if (haslo != powtorzoneHaslo) {
    napisKomunikat.text = "Hasła się różnią"
} else {
    napisKomunikat.text = "Witaj $email"
}
```

- `if / else if / else` as statements. No `when`, no `if` used as a value.
- `for (i in 0 until obrazy.size)` when the index is needed, `for (notatka in notatki)` when only the elements are, `for (wartosc in 1..6)` for a range.

## 6. Data

| You need… | Write |
|---|---|
| a fixed number of values (5 dice) | `val kostki = IntArray(5)` |
| a fixed list of images / texts | `val grafikiKosci = arrayOf(R.drawable.kosc0, R.drawable.kosc1, …)` |
| a list that grows (notes in a ListView) | `val notatki = ArrayList<String>()` + `ArrayAdapter`, then `adapter.notifyDataSetChanged()` |
| one record (note, die, question) | `class Notatka(var tytul: String, var tresc: String)` + `override fun toString()` for the ListView |
| a random number | `(1..6).random()` |

## 7. Not used at all

`?:`, `?.`, `!!`, `let` / `apply` / `also` / `run`, `when`, `map` / `filter` / `forEach`, `data class`, ViewBinding, Jetpack Compose, coroutines. The only lambdas are the listeners Android needs (`setOnClickListener { … }`, `setOnItemClickListener { parent, view, position, id -> … }`), and they only call a named function.

## 8. Formatting

- 4 spaces, the opening brace on the same line (Kotlin style), one statement per line.
- Keep the `package` line and the base code (`enableEdgeToEdge`, the insets block) exactly as Android Studio wrote them.

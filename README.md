# INF.04 mobile playbook (Android Studio, Kotlin + XML)

The mobile part of my INF.04 toolbox (siblings: `C--` console, `inf04-react` web, `inf04-desktop` WinForms).

There are **5 simple views** here. Each one is the **base program** (Android Studio → New Project → *Empty Views Activity*) with only `activity_main.xml` + `MainActivity.kt` changed. Between them they cover the 10 distinct mobile tasks from 2021–2026.

## What do you need? → go here

| Sheet says… | View | Look at |
|---|---|---|
| "pole edycyjne z podpowiedzią", hasło ukryte, e-mail z `@`, hasła się różnią, "Autor + numer" | [01_formularz](1_WIDOKI/01_formularz/README.md) | `hint`, `inputType`, `if / else if` |
| "pole umożliwiające wpisywanie jedynie liczb", liczba z przedziału 1..12 | 01_formularz | `inputType="number"`, `toIntOrNull()` |
| przycisk Włącz/Wyłącz, napis zmienia się przy każdym kliknięciu | 01_formularz | `Boolean` + `!` |
| okno z komunikatem | 01_formularz | `Toast` |
| obraz z archiwum, obraz na całą szerokość | [02_obrazy_licznik](1_WIDOKI/02_obrazy_licznik/README.md) | `res/drawable`, `adjustViewBounds` |
| przyciski obok siebie (rozkład poziomy zagnieżdżony) | 02_obrazy_licznik | inner `LinearLayout orientation="horizontal"`, `layout_weight` |
| licznik +1 / −1, nie mniej niż 0, "<x> polubień" | 02_obrazy_licznik | `if (licznik > 0)` |
| linia horyzontalna | 02_obrazy_licznik | `<View height="1dp" background=…>` |
| pięć kości, losowanie 1..6, suma, wynik gry, reset | 02_obrazy_licznik | `Random.nextInt(1, 7)`, `IntArray`, `setImageResource` |
| kliknięcie obrazu → przezroczystość 50% / bez | 02_obrazy_licznik | `alpha = 0.5f` |
| suwak (SeekBar), wartość obok, rozmiar czcionki z suwaka | [03_suwak_wybor](1_WIDOKI/03_suwak_wybor/README.md) | `OnSeekBarChangeListener`, `textSize` |
| lista z elementami, wybór zmienia max suwaka | 03_suwak_wybor | `ListView` + `ArrayAdapter`, `setOnItemClickListener` |
| pole czasu 16:00, dane oddzielone przecinkiem | 03_suwak_wybor | `inputType="time"`, `joinToString(", ")` |
| przycisk ">>" zmienia napis po kolei z tablicy 3-elementowej | 03_suwak_wybor | `(i + 1) % napisy.size` |
| quiz: obraz, pytanie, 3 pola radio, DALEJ, punkty, powrót do 1. pytania | [04_quiz_radio](1_WIDOKI/04_quiz_radio/README.md) | `RadioGroup`, `clearCheck()`, class `Pytanie` |
| widok listy, dodanie elementu na koniec, kolor separatora | [05_lista](1_WIDOKI/05_lista/README.md) | `ArrayList`, `notifyDataSetChanged()`, `divider` |
| kolekcja obiektów (Notatka) jako źródło listy | 05_lista | class `Notatka` + `toString()` |

**Folders**
- `0_BAZA`: the untouched base program, so you can see what Android Studio gives you.
- `1_WIDOKI`: the 5 views. Each folder is a complete project: open it in Android Studio and press Run. `podglad.png` is a screenshot from the emulator.

## Past mobile tasks → view
| Sheet | Task | View |
|---|---|---|
| 21.06-01, 22.01-01 | Rejestruj konto (e-mail, 2× hasło, komunikaty) | 01 |
| 22.06-01 | Domek w górach (obraz, POLUB/USUŃ/ZAPISZ, licznik, linia) | 02 |
| 23.01-02 (+SD, AG) | Notatki: ListView + DODAJ, separator Crimson | 05 |
| 23.06-02 | Właściwości czcionki: suwak 0..40 → rozmiar, ">>" | 03 |
| 24.01-02 (+SD, AG, 24.06-SD) | Wizyta u weterynarza: lista → max suwaka, czas, podsumowanie | 03 |
| 24.06-01 (+25.01-SD) | Gra w kości: 5 obrazów, punkty (oczka ≥2 razy), wynik gry, reset | 02 |
| 25.01-02 (+25.06-SD) | Urządzenia domowe: nr prania 1..12, Włącz/Wyłącz | 01 (+ images like 02) |
| 26.01-01 | Gra w kości: RZUT, suma, klik → przezroczystość 50% | 02 |
| 26.01-02 | Quiz o górach: radio, DALEJ, punkty + **git** | 04 |
| 26.06-02 | Notatki z klasą Notatka (tytuł, treść) | 05 |

---

## Exam day – steps
1. **Read the sheet.** Write down the folder names (`mobilna`, `dokumentacja`…), the exact texts, the colors, and the archive password.
2. **New project:** Android Studio → New Project → **Empty Views Activity** (NOT "Empty Activity", which is Jetpack Compose. The 26.06 key says: *Compose → criteria 3.1–3.4 not met*). Language **Kotlin**. Save it **inside the `mobilna` folder**.
3. **Images:** unpack the archive, then copy the files into `app/src/main/res/drawable` (in Explorer, or paste on the `drawable` folder in the Project view). Names must be **lowercase letters, digits, `_`** (`kosc1.png` ok, `Kosc-1.png` breaks the build). In code use `R.drawable.kosc1`, in XML use `@drawable/kosc1` (no extension).
4. **Layout:** open `res/layout/activity_main.xml` → **Code** view (top right) → replace it with the closest view's XML, then change texts and colors. **Keep `android:id="@+id/main"` on the root.**
5. **Code:** in `MainActivity.kt` **keep your own `package com.example.xxx` line** and paste everything below it.
6. **Run** on the emulator (green ▶). Click through every interaction from the sheet.
7. **Screenshots:** the whole screen with the taskbar and Android Studio visible next to the emulator. One screenshot per state (`mobilna1.png`, `mobilna2.png`… or what the sheet says). `Win + Shift + S`, or `PrtSc` → Paint → save.
8. **Pack:** File → **Export → Export to Zip File…** → `mobilna.zip` in the `mobilna` folder (or zip the project folder in Explorer). Then **copy `activity_main.xml` and `MainActivity.kt`** (and any other edited `.kt` files) next to the zip.
9. **egzamin** (text file): OS (Windows 11), IDEs (Android Studio + whatever you used for the console part), emulator (e.g. *Pixel 9a API 36*: check Device Manager), languages (Kotlin, XML, C++…).

## Grader checklist (from every key)
- [ ] UI written in **XML** (not Compose), with at least the required controls
- [ ] **LinearLayout** vertical; a **nested horizontal** one where the sheet says "zagłębiony rozkład horyzontalny"
- [ ] Exact texts, hints, colors (`#RRGGBB` from the sheet), bigger font where asked, bold, centered
- [ ] Button handled with `setOnClickListener` (or `android:onClick`); controls accessed via `findViewById` (at least one)
- [ ] Data in a **collection** (array/list) when the sheet says so; the app works on **all** its elements (loop / `.size`)
- [ ] Initial state exactly like the illustration (e.g. "0 polubień", "Wynik gry: 0", `kosc0`, "Numer prania: nie podano")
- [ ] Runs in the emulator, **with a screenshot** of it. If it doesn't build: screenshot of the error list + IDE
- [ ] Readable code: one statement per line, indentation, spaces around operators, meaningful names (not `x`, `tab`, `button2`)

## Pitfalls
- **"Empty Activity" = Compose → points lost.** Always use **Empty Views Activity**.
- **`android:background` on a `Button` does nothing** (Material3 theme). Use `android:backgroundTint="#D2691E"`. For TextView/LinearLayout, `background` works.
- **Padding on the root layout disappears.** The base program's code (`ViewCompat.setOnApplyWindowInsetsListener … v.setPadding(...)`) overwrites it. Put "margines strony 20" on an **inner** LinearLayout (see 04/05), or use `layout_margin` on the elements.
- **Don't delete `android:id="@+id/main"`** from the root. The base code looks it up, and the app crashes at startup ("App keeps stopping").
- **Dark mode emulator** → white text on your light backgrounds. Set `textColor` explicitly, or in `res/values/themes.xml` change `Theme.Material3.DayNight.NoActionBar` → `Theme.Material3.Light.NoActionBar` (done in all 5 views).
- **`ListView` inside `ScrollView` shows only one row.** Don't nest them.
- **Numbers from EditText:** `pole.text.toString().toIntOrNull()` (null when empty or invalid, no crash). `toInt()` crashes on "".
- **Random 1..6:** `Random.nextInt(1, 7)`, because the upper bound is exclusive.
- **List not refreshing** after `lista.add(x)`: call `adapter.notifyDataSetChanged()`.
- **Polish letters** in XML texts are fine (`"Włącz"`). Android Studio warns "hardcoded string", which you can ignore. `strings.xml` is optional.
- **`>>` in XML** must be written `&gt;&gt;` (`<` → `&lt;`).
- **textSize** in XML needs `sp` (`android:textSize="40sp"`). In code, `textSize = 30f` is already sp.
- **Hex colors with 8 digits** (26.01: `#ED27C121`) = `#AARRGGBB` in Android. Write them exactly as given.
- Gradle sync takes 1–3 min on the first open. Wait for it before panicking about red code.

## Git (26.01-02 – only if the sheet asks)
In Android Studio: **Terminal** (bottom bar), in the project folder:
```
git init
git config user.name "<numer zdającego>"
git config user.email "egzamin@poczta.pl"
git add .
git commit -m "Widok aplikacji quizu"
... program the logic ...
git add .
git commit -m "Obsługa przycisku DALEJ i punktacja"
git log
git config user.name
git config user.email
```
Screenshot `git log` + the config lines as `git1.png`, `git2.png`. The template's `.gitignore` already skips `build/` and `.gradle/`.

## XML cheat sheet
```xml
android:layout_width="match_parent"      <!-- cała szerokość ("rozciągnięte") -->
android:layout_width="wrap_content"      <!-- tyle, ile treść -->
android:layout_width="0dp" android:layout_weight="1"   <!-- równe części w rozkładzie poziomym -->
android:orientation="vertical | horizontal"
android:layout_gravity="center_horizontal"  <!-- wyśrodkuj ELEMENT w rodzicu -->
android:gravity="center | end"              <!-- wyrównaj TREŚĆ w elemencie (end = do prawej) -->
android:layout_margin="10dp"  android:layout_marginTop="20dp"   <!-- margines zewnętrzny -->
android:padding="10dp"        android:paddingTop="20dp"         <!-- margines wewnętrzny -->
android:background="#008080"  android:backgroundTint="#008080"  <!-- tło / tło przycisku -->
android:textColor="#FFFFFF"   android:textSize="24sp"   android:textStyle="bold"
android:hint="email"          android:textColorHint="#000080"
android:inputType="text | textPassword | textEmailAddress | number | time"
android:src="@drawable/obraz" android:adjustViewBounds="true"   android:alpha="0.5"
android:max="40" android:progress="0"                           <!-- SeekBar -->
android:divider="#DC143C" android:dividerHeight="2dp"           <!-- ListView -->
```

## Self-tests (not needed at the exam)
Each view has an Espresso test in `app/src/androidTest/.../WidokTest.kt`. With an emulator running: `gradlew connectedDebugAndroidTest` in a view folder. All 8 tests pass (2026-11-26, Pixel 9a API 36).

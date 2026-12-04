# INF.04 mobile toolbox + playbook (Android Studio, Kotlin + XML)

The mobile part of my INF.04 toolbox (siblings: `C--` console, `inf04-react` web, `inf04-desktop` WinForms).
**Every official INF.04 mobile task 2021–2026 is solved** (10 tasks), and there are **69 paste-ready components**. Everything compiles and is tested on the emulator by `9_SELF_TESTS`.

## What do you need? → go here

| I need… | Open |
|---|---|
| **the steps for exam day** | [Exam day – the playbook](#exam-day--the-playbook) below |
| **the exact task from a past exam** | [1_EXAM_TASKS](1_EXAM_TASKS/README.md): one full project per task + sheet + grading key + README |
| **code for one thing** (list, slider, radio, dice, toggle…) | [3_COMPONENTS](3_COMPONENTS/README.md), or the [sheet phrase → component](#sheet-phrase--component) table below |
| **an empty project to start from** | [3_COMPONENTS/00_start_template](3_COMPONENTS/00_start_template): `activity_main.xml` + `MainActivity.kt` |
| a **bigger app mixing topics** | [2_PRACTICE](2_PRACTICE/README.md): 6 apps |
| what **the grader checks** | [Grader checklist](#grader-checklist-from-every-key) |
| why it **crashes / looks wrong** | [Pitfalls](#pitfalls) |
| **how the code is written** (ids, a named function per click, if/else, no `?:` / `when`) | [CODE_STYLE.md](CODE_STYLE.md) |

| Folder | What's inside |
|---|---|
| [0_EXAM_TEMPLATE](0_EXAM_TEMPLATE/README.md) | untouched *Empty Views Activity* project = what Android Studio gives you |
| [1_EXAM_TASKS](1_EXAM_TASKS/README.md) | 10 official tasks: full project + sheet(s) + key(s) + README + self-test |
| [2_PRACTICE](2_PRACTICE/README.md) | 6 practice apps (form, images/counter/dice, slider + list, quiz, notes list, task list with filters) |
| [3_COMPONENTS](3_COMPONENTS/README.md) | **the component library**: 69 pieces, each split into XML / imports / fields / onCreate / functions blocks |
| [9_SELF_TESTS](9_SELF_TESTS/README.md) | one script that builds everything and runs it on the emulator (not needed at the exam) |

## How names work

Every name says **what** is inside first, so a folder listing reads like a table of contents. The same patterns are used in `C--`, `inf04-desktop` and `inf04-react`.

| Where | Pattern | Example | Read it as |
|---|---|---|---|
| exam task folder | `<category>_<topic>__<YYYY-MM>_task<N>` | `dice_game_score__2024-06_task1` | a dice task, exam session June 2024, task 1 (= INF.04-**01**-**24.06**-SG) |
| sheet / key in a task folder | `exam_sheet_<YYYY-MM>_task<N>_<SG/SD/AG>.pdf`, `grading_key_….pdf/.xlsx` | `exam_sheet_2025-01_task1_SD.pdf` | sheet INF.04-01-25.01-SD (SG = main session, SD = extra date, AG = adapted version) |
| practice app | `<NN>_<topic>` | `04_quiz_radio` | 4th practice app |
| component file | `<NN>_<topic>.md`, the components inside have IDs | `06_images.md` → `IMG-06` | images, component 6 |
| ids in the layout | the view type in Polish + what it is | `przyciskZatwierdz`, `napisWynik`, `poleEmail` | see [CODE_STYLE.md](CODE_STYLE.md#3-names) |

Exam task categories: `form_`, `list_`, `dice_`, `counter_`, `slider_`, `quiz_`.
Names stay as they are where the exam or Android Studio decides them: `activity_main.xml`, `MainActivity.kt`, `app/`, the images given with the sheet (`kosc1.png`, `obraz.jpg`), the folders the sheet names (`mobilna`, `dokumentacja`).

---

## Exam day – the playbook
Write the code the way [CODE_STYLE.md](CODE_STYLE.md) shows: ids named after the view, a named function for every click, `if / else`.


1. **Read the mobile part of the sheet.** Write down: the folder names (`mobilna`, `dokumentacja`…), the exact texts, colors (`#RRGGBB`), sizes, the archive password, and the screenshot names.
2. **New project:** Android Studio → New Project → **Empty Views Activity** (*not* "Empty Activity", which is Jetpack Compose and gets **0 points for the layout criteria**). Language **Kotlin**, Minimum SDK as offered. Save it **inside the `mobilna` folder**.
3. **Images:** unpack the archive (password from the sheet) and copy the files into `app/src/main/res/drawable`. Names may use only **lowercase letters, digits and `_`**.
4. **Layout:** open `res/layout/activity_main.xml` → **Code** tab (top right). Replace everything with [00_start_template/activity_main.xml](3_COMPONENTS/00_start_template/activity_main.xml) (or LAY-01), then paste the XML blocks of the components you need **inside** the root `LinearLayout`.
5. **Code:** open `MainActivity.kt`. **Keep your `package` line.** Paste the component blocks where they say: imports at the top, `// POLA` above `onCreate`, `// W onCreate` under the insets block, `// FUNKCJE` under `onCreate`, `// KLASA` into a new file.
6. **Fit it to the sheet:** texts, colors, sizes, ids, start values ("0 polubień", "Numer prania: nie podano", `kosc0`). Compare with the illustration.
7. **Run** (green ▶ on the emulator). Click through **every** interaction from the "Działanie aplikacji" list.
8. **Screenshots:** the **whole screen**, with the taskbar, Android Studio and the emulator visible. One per state (initial + after each action). `Win + Shift + S` → full screen, or `PrtSc` → Paint → save as the sheet's name (`mobilna1.png`…).
9. **Hand in:** File → **Export → Export to Zip File…** → `mobilna.zip` into `mobilna`. Next to it **copy the files you edited**: `activity_main.xml`, `MainActivity.kt` (+ e.g. `Notatka.kt`).
10. **egzamin** (text file / document): OS (Windows 11), IDEs (Android Studio + the console IDE), the **emulator** name (Device Manager, e.g. *Pixel 9a API 36*), languages (Kotlin, XML, C++…).

**Git** (26.01-02 asked for it): see [Git](#git-only-when-the-sheet-asks).

## Sheet phrase → component

| The sheet says… | Paste | Seen in |
|---|---|---|
| "rozkład liniowy (Linear / Stack)" | [LAY-01](3_COMPONENTS/01_layouts.md#lay-01--page-vertical-linearlayout-replaces-the-constraintlayout) | every task |
| "zagłębiony / zagnieżdżony rozkład horyzontalny", "przyciski obok siebie" | [LAY-03](3_COMPONENTS/01_layouts.md#lay-03--nested-horizontal-layout-buttons-side-by-side) | 22.06, 23.01, 24.01, 24.06 |
| "pole edycyjne i przycisk" in one row | [LAY-04](3_COMPONENTS/01_layouts.md#lay-04--edit-field--button-in-one-row) | 23.01 |
| "margines (wewnętrzny) dla całej strony 20" | [LAY-02](3_COMPONENTS/01_layouts.md#lay-02--page-margin--padding-20-inner-layout) | 22.06, 23.06 |
| obraz po lewej, opis i przyciski po prawej | [LAY-05](3_COMPONENTS/01_layouts.md#lay-05--image-on-the-left-column-of-controls-on-the-right) | 25.01 |
| lista u góry, formularz u dołu | [LAY-06](3_COMPONENTS/01_layouts.md#lay-06--list-fills-the-middle-form-stays-at-the-bottom) | 26.06 |
| "wszystkie elementy widoku są wyśrodkowane" | [LAY-07](3_COMPONENTS/01_layouts.md#lay-07--everything-centered-on-the-screen) | 26.01 |
| "linia horyzontalna" | [LAY-09](3_COMPONENTS/01_layouts.md#lay-09--horizontal-line) | 22.06 |
| tytuł "czcionką większą", "kolor tła napisu", "pogrubiona" | [TXT-01](3_COMPONENTS/02_text.md#txt-01--title-bar-big-font-colored-background-white-text) | every task |
| "wyrównany do prawej", "wyśrodkowany" | [TXT-02](3_COMPONENTS/02_text.md#txt-02--alignment-left--center--right) | 21.06, 22.06 |
| "napis zmienia się na…", "<x> polubień", "Autor: numer" | [TXT-03](3_COMPONENTS/02_text.md#txt-03--change-a-text-from-code) | every task |
| "pole edycyjne z podpowiedzią", "kolor tła / podpowiedzi pola" | [INP-01](3_COMPONENTS/03_inputs.md#inp-01--edit-field-with-hint-and-colors) | 21.06, 23.01, 24.01, 25.01 |
| "ukrywanie hasła", "e-mail zawiera @", "hasła się różnią" | [INP-02](3_COMPONENTS/03_inputs.md#inp-02--e-mail--password-2-check--and-equal-passwords) | 21.06 / 22.01 |
| "wpisywanie jedynie liczb", "jeśli z przedziału 1..12" | [INP-03](3_COMPONENTS/03_inputs.md#inp-03--numbers-only--range-check-112) | 25.01 |
| "pole do zapisu czasu, wartość 16:00" | [INP-05](3_COMPONENTS/03_inputs.md#inp-05--time-field-with-a-start-value-1600) | 24.01 |
| "kolor tła przycisku", "przycisk wyśrodkowany" | [BTN-01](3_COMPONENTS/04_buttons.md#btn-01--colored-centered-bold-button) | every task |
| "po wciśnięciu przycisku…" (any button) | [BTN-02](3_COMPONENTS/04_buttons.md#btn-02--click--function-the-standard-pattern) | every task |
| "Włącz → Wyłącz", "napisy wracają do stanu początkowego" | [BTN-04](3_COMPONENTS/04_buttons.md#btn-04--on--off-button-text-changes-on-every-click) | 25.01 |
| "licznik… inkrementowany / dekrementowany, nie niższy niż 0" | [BTN-05](3_COMPONENTS/04_buttons.md#btn-05--counter-1--1-never-below-0) | 22.06 |
| "kolejne napisy z tablicy… po ostatnim pierwszy" | [BTN-06](3_COMPONENTS/04_buttons.md#btn-06--carousel-next-text-from-an-array-after-the-last-back-to-the-first) | 23.06 |
| "okno z komunikatem" | [MSG-01](3_COMPONENTS/05_messages.md#msg-01--toast-short-message-at-the-bottom) / [MSG-02](3_COMPONENTS/05_messages.md#msg-02--dialog-window-with-ok) | 24.01 |
| "wartości… rozdzielone przecinkiem" | [MSG-04](3_COMPONENTS/05_messages.md#msg-04--form-summary-values-separated-by-commas) | 24.01 |
| "obraz wypełnia całą szerokość" | [IMG-01](3_COMPONENTS/06_images.md#img-01--image-across-the-full-width) | 22.06 |
| "obrazy mają wysokość 150", marginesy obrazów | [IMG-02](3_COMPONENTS/06_images.md#img-02--image-with-a-fixed-height-and-margins) | 25.01 |
| "grafika odpowiadająca liczbie oczek" | [IMG-03](3_COMPONENTS/06_images.md#img-03--change-the-image-from-code-index--number-of-pips) | 24.06, 26.01 |
| "kliknięcie obrazu → przezroczystość 50%" | [IMG-04](3_COMPONENTS/06_images.md#img-04--click-on-an-image--50-transparency--back-to-100) | 26.01 |
| "pięć obrazów wypełniających szerokość", klik na każdy obraz | [IMG-05](3_COMPONENTS/06_images.md#img-05--row-of-5-images-in-a-list--a-click-handler-for-each) | 24.06, 26.01 |
| gra w kości: 5 obrazów + rzut + suma (całość) | [IMG-06](3_COMPONENTS/06_images.md#img-06--roll-5-dice-and-show-their-images-complete) | 24.06, 26.01 |
| obrazy w dwóch rzędach 2 + 3 | [IMG-07](3_COMPONENTS/06_images.md#img-07--images-in-two-centered-rows-2--3) | 26.01 |
| "losowanych jest 5 liczb 1..6", "suma oczek" | [RND-02](3_COMPONENTS/07_random.md#rnd-02--roll-5-dice-into-an-array--sum-of-pips) | 24.06, 26.01 |
| "suma oczek wartości wylosowanych ≥ 2 razy" | [RND-03](3_COMPONENTS/07_random.md#rnd-03--points-sum-of-the-values-that-came-up-at-least-twice) | 24.06 |
| "lista z elementami…" | [LST-01](3_COMPONENTS/08_lists.md#lst-01--fixed-list-from-an-array) | 24.01 |
| "dopisanie do kolekcji… widok listy odświeżany" | [LST-02](3_COMPONENTS/08_lists.md#lst-02--list--adding-items-from-a-field) | 23.01, 26.06 |
| "kolor separatora" | [LST-03](3_COMPONENTS/08_lists.md#lst-03--divider-color-and-height) | 23.01 |
| "po kliknięciu elementu listy…" | [LST-04](3_COMPONENTS/08_lists.md#lst-04--click-on-a-list-item--which-one) | 24.01 |
| "kolekcja obiektów Notatka jako źródło listy" | [LST-05](3_COMPONENTS/08_lists.md#lst-05--list-of-objects-class--tostring) | 26.06 |
| "pola radio, tylko jedno zaznaczone", "nie są zaznaczone" | [CHO-01](3_COMPONENTS/09_choice_and_slider.md#cho-01--radio-buttons-only-one-can-be-checked--reading-the-choice) | 26.01 |
| "suwak… wartość obok" | [CHO-05](3_COMPONENTS/09_choice_and_slider.md#cho-05--slider-seekbar-with-its-value-shown-next-to-it) | 23.06, 24.01 |
| "rozmiar czcionki = wartość suwaka" | [CHO-06](3_COMPONENTS/09_choice_and_slider.md#cho-06--slider-changes-the-font-size) | 23.06 |
| "wartość maksymalna suwaka zmienia się na…" | [CHO-07](3_COMPONENTS/09_choice_and_slider.md#cho-07--change-the-sliders-maximum-from-code) | 24.01 |
| "można wykorzystać klasę … z aplikacji konsolowej" | [CLS-01](3_COMPONENTS/10_classes.md#cls-01--simple-class-with-fields--tostring) … [CLS-03](3_COMPONENTS/10_classes.md#cls-03--abstract-class--inheritance) | 26.01, 26.06 |
| "jeżeli są następne pytania… inaczej pierwsze" | [CLS-04](3_COMPONENTS/10_classes.md#cls-04--collection-of-objects-next-one-after-the-last-back-to-the-first) | 26.01 |

## Past mobile tasks

| Sheet | Task | Folder |
|---|---|---|
| 01-21.06-SG (= 01-22.01-SG) | Rejestruj konto: e-mail, 2× hasło, komunikaty | [form_register_account__2021-06_task1](1_EXAM_TASKS/form_register_account__2021-06_task1/README.md) |
| 01-22.06-SG | Domek w górach: obraz, POLUB / USUŃ, licznik, linia | [counter_likes_mountain_house__2022-06_task1](1_EXAM_TASKS/counter_likes_mountain_house__2022-06_task1/README.md) |
| 02-23.01-SG (+ 01-23.01-SD, 02-23.01-AG) | Notatki: ListView + DODAJ, separator Crimson | [list_notes_strings__2023-01_task2](1_EXAM_TASKS/list_notes_strings__2023-01_task2/README.md) |
| 02-23.06-SG | Właściwości czcionki: suwak → rozmiar, `>>` | [slider_font_size_carousel__2023-06_task2](1_EXAM_TASKS/slider_font_size_carousel__2023-06_task2/README.md) |
| 02-24.01-SG (+ AG, 01-24.01-SD, 01-24.06-SD) | Wizyta u weterynarza: lista → max suwaka, czas, podsumowanie | [form_vet_visit_list_slider__2024-01_task2](1_EXAM_TASKS/form_vet_visit_list_slider__2024-01_task2/README.md) |
| 01-24.06-SG (= 01-25.01-SD) | Gra w kości: 5 obrazów, punkty za powtórzenia, wynik gry, reset | [dice_game_score__2024-06_task1](1_EXAM_TASKS/dice_game_score__2024-06_task1/README.md) |
| 02-25.01-SG (= 01-25.06-SD) | Urządzenia domowe: nr prania 1..12, Włącz / Wyłącz | [form_home_devices__2025-01_task2](1_EXAM_TASKS/form_home_devices__2025-01_task2/README.md) |
| 01-26.01-SG | Gra w kości: RZUT, suma, klik → 50% przezroczystości | [dice_roll_lock__2026-01_task1](1_EXAM_TASKS/dice_roll_lock__2026-01_task1/README.md) |
| 02-26.01-SG | Quiz o górach: radio, DALEJ, punkty + **git** | [quiz_mountains_git__2026-01_task2](1_EXAM_TASKS/quiz_mountains_git__2026-01_task2/README.md) |
| 02-26.06-SG | Notatki z klasą Notatka (tytuł, treść) | [list_notes_class__2026-06_task2](1_EXAM_TASKS/list_notes_class__2026-06_task2/README.md) |

## Grader checklist (from every key)

- [ ] UI written in **XML** (not Compose) and contains the required controls
- [ ] **LinearLayout** vertical, with a **nested horizontal** one where the sheet says "zagłębiony / zagnieżdżony rozkład horyzontalny"
- [ ] Exact texts, hints, colors (`#RRGGBB` from the sheet), "większa czcionka", bold, centered, margins
- [ ] Button handled by `setOnClickListener` **calling a function**; at least one control read through `findViewById`
- [ ] Data in a **collection** (array / `ArrayList`) when the sheet says so; the code works on **all** elements (loop / `.size`, never a hard-coded 3)
- [ ] **Initial state** exactly like the illustration ("0 polubień", "Wynik gry: 0", `kosc0`, "Numer prania: nie podano", 3 notes from `dane.txt`)
- [ ] Runs in the emulator **with a screenshot**. Doesn't build? Then a screenshot of the error list + the IDE still earns the "attempt" points
- [ ] Readable code: one statement per line, indentation, spaces around operators, meaningful names (not `x`, `tab`, `button2`)
- [ ] `mobilna.zip` + the edited source files **outside** the zip

## Pitfalls

- **"Empty Activity" = Compose = layout points lost.** Always pick **Empty Views Activity**.
- **`android:background` on a Button does nothing** (Material3). Use `android:backgroundTint="#D2691E"`. On TextView / LinearLayout / EditText, `background` works.
- **Padding on the root disappears.** The base code (`v.setPadding(...)` in the insets block) overwrites it. Put the padding on an **inner** LinearLayout (LAY-02), or use `layout_margin` on the elements.
- **Don't delete `android:id="@+id/main"`** from the root, or the app crashes at start ("App keeps stopping").
- **Dark-mode emulator → white text on your light background.** Set `textColor` explicitly, or change `Theme.Material3.DayNight.NoActionBar` → `Theme.Material3.Light.NoActionBar` in **both** `res/values/themes.xml` **and** `res/values-night/themes.xml` (the night file wins on a dark emulator; done in every project here).
- **`ListView` inside `ScrollView` shows one row.** Don't nest them.
- **Numbers from a field:** `pole.text.toString().toIntOrNull()` gives `null` for an empty value, while `toInt()` **crashes** on "".
- **Writing to a field:** `pole.setText("...")`, not `pole.text = "..."`.
- **Random 1..6** = `(1..6).random()`: both ends included, no import. (The older `Random.nextInt(1, 7)` excludes the upper bound, which is easy to get wrong.)
- **List doesn't refresh** after `lista.add(x)`: call `adapter.notifyDataSetChanged()`.
- **`>>` in XML** must be `&gt;&gt;` (`<` → `&lt;`, `&` → `&amp;`).
- **`textSize`**: in XML write `40sp`. In code, `textSize = 40f` (a Float, already sp).
- **8-digit colors** (`#ED27C121`, 26.01) are `#AARRGGBB` in Android. Copy them exactly.
- **Image names**: `Kosc-1.png`, `1.png` or `kość.png` → build error. Rename to `kosc1.png`.
- **Red code after pasting** = missing import → click the red word → **Alt+Enter** → Import.
- **"Unresolved reference R.id.xxx"** = the id in the XML is different (or the XML has an error). Check the spelling.
- **"Hardcoded string" warnings** can be ignored, since `strings.xml` is optional. Polish letters in XML are fine.
- **First Gradle sync** takes 1–3 minutes. Wait for it before panicking about red code.

## Git (only when the sheet asks)

Android Studio → **Terminal** (bottom bar), in the project folder:

```
git init
git config user.name "00000000000"
git config user.email "egzamin@poczta.pl"
git add .
git commit -m "Widok aplikacji quizu"
```
… program the logic …
```
git add .
git commit -m "Obsługa przycisku DALEJ i liczenie punktów"
git log
git config user.name
git config user.email
```
Screenshot `git log` and the two `config` lines (whole screen). The template's `.gitignore` already skips `build/` and `.gradle/`.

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
android:inputType="text | textPassword | textEmailAddress | number | numberDecimal | time | textMultiLine"
android:src="@drawable/obraz" android:adjustViewBounds="true"   android:alpha="0.5"
android:max="40" android:progress="0"                           <!-- SeekBar -->
android:divider="#DC143C" android:dividerHeight="2dp"           <!-- ListView -->
android:visibility="gone"                                       <!-- ukryty -->
```

## Kotlin cheat sheet

```kotlin
lateinit var napis: TextView                   // pole klasy, przypisane w onCreate
napis = findViewById(R.id.napis)               // znajdź kontrolkę
przycisk.setOnClickListener { funkcja() }      // kliknięcie → funkcja
val tekst = pole.text.toString()               // odczyt pola
val liczba = pole.text.toString().toIntOrNull()   // liczba albo null
napis.text = "Wynik: $liczba"                  // zmiana napisu (szablon $)
pole.setText("")                               // wyczyść pole
obraz.setImageResource(R.drawable.kosc3)       // zmiana obrazu
obraz.alpha = 0.5f                             // przezroczystość
val liczby = IntArray(5)                       // tablica 5 liczb (zera)
val napisy = arrayOf("a", "b", "c")            // tablica napisów
val lista = ArrayList<String>()                // kolekcja, do której można dodawać
for (i in 0 until napisy.size) { }             // pętla po indeksach
for (napis in napisy) { }                      // pętla po elementach
if (a > 0 && b > 0) { } else if (a == 0) { } else { }
(1..6).random()                                // losowa liczba 1..6 (bez importu)
```

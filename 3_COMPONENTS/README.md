# 3_COMPONENTS – paste-ready component library

[⬅ main playbook](../README.md)

Small pieces you paste into a fresh **Empty Views Activity** project. Every component has the same shape, with one code block per paste spot:

| Block starts with | Paste it… |
|---|---|
| ` ```xml ` | into `res/layout/activity_main.xml`, **inside** the root `LinearLayout` (or replace the whole file when it starts with `<?xml`) |
| `// IMPORTY` | under the `import` lines at the top of `MainActivity.kt` (Android Studio also offers them: **Alt+Enter** on a red name) |
| `// POLA (nad onCreate)` | inside `class MainActivity`, **above** `override fun onCreate` |
| `// W onCreate (pod blokiem insets)` | inside `onCreate`, **below** the `ViewCompat.setOnApplyWindowInsetsListener { … }` block |
| `// FUNKCJE (pod onCreate)` | inside `class MainActivity`, **below** the closing `}` of `onCreate` |
| `// KLASA` | a new Kotlin file next to `MainActivity.kt` (right-click the package → New → Kotlin Class/File), or at the very bottom of `MainActivity.kt` |

Then change the texts, colors and ids to the ones on your sheet. **If you rename an id, rename it everywhere**: in the XML (`@+id/…`), in `R.id.…`, and in the variable.

**Start from** [00_start_template](00_start_template): the `activity_main.xml` + `MainActivity.kt` pair with the layout skeleton and the three places (fields / onCreate / functions) marked.

All components compile and open without crashing: `9_SELF_TESTS` builds each one as its own screen and clicks every button.

## Topics

| File | IDs | What's inside |
|---|---|---|
| [01_layouts.md](01_layouts.md) | LAY | page root, page margin, nested horizontal rows, image + column, list + form, centering, scrolling, line |
| [02_text.md](02_text.md) | TXT | title bar, alignment, text / size / color from code, show / hide |
| [03_inputs.md](03_inputs.md) | INP | hint + colors, e-mail + passwords, numbers + range, decimals, time, empty check, multi-line |
| [04_buttons.md](04_buttons.md) | BTN | colored button, click → function, reset, on/off, counter, carousel, shared handler, disable |
| [05_messages.md](05_messages.md) | MSG | Toast, dialog, yes/no dialog, comma-separated summary |
| [06_images.md](06_images.md) | IMG | full width, fixed height, change by index, transparency, row of 5 + loop, complete 5-dice roll, 2 + 3 rows |
| [07_random.md](07_random.md) | RND | range, 5 dice + sum, points for repeats, random element, no repeats |
| [08_lists.md](08_lists.md) | LST | fixed list, adding, divider, item click, list of objects, delete, Spinner, filtering |
| [09_choice_and_slider.md](09_choice_and_slider.md) | CHO | RadioGroup, white radios, CheckBox, Switch, SeekBar + value, SeekBar → font size, change max |
| [10_classes.md](10_classes.md) | CLS | class + `toString`, Kosc, abstract + inheritance, next/first in a collection, static counter |
| [11_other.md](11_other.md) | OTH | date and time, page background, countdown |

## Full catalog

<!-- CATALOG START -->
| ID | Component | Use for |
|---|---|---|
| [LAY-01](01_layouts.md#lay-01--page-vertical-linearlayout-replaces-the-constraintlayout) | Page: vertical LinearLayout (replaces the ConstraintLayout) | start of every task. Replace the **whole** `activity_main.xml` with this, then put your controls inside. |
| [LAY-02](01_layouts.md#lay-02--page-margin--padding-20-inner-layout) | Page margin / padding 20 (inner layout) | "margines dla całej strony 20", "margines wewnętrzny górny 20". The base code **overwrites the padding of `main`**, so the padding goes on an inner layout. Replace the whole file. |
| [LAY-03](01_layouts.md#lay-03--nested-horizontal-layout-buttons-side-by-side) | Nested horizontal layout: buttons side by side | "przyciski umiejscowione obok siebie", "zagłębiony rozkład liniowy horyzontalny". `width 0dp + weight 1` = equal parts. Want natural widths instead? Use `wrap_content` and remove `layout_weight`. |
| [LAY-04](01_layouts.md#lay-04--edit-field--button-in-one-row) | Edit field + button in one row | "pole edycyjne i przycisk w rozkładzie horyzontalnym" (23.01 notes). The field takes all the space the button leaves. |
| [LAY-05](01_layouts.md#lay-05--image-on-the-left-column-of-controls-on-the-right) | Image on the left, column of controls on the right | 25.01 home devices (image + name + field + button + status). Copy the whole block once per device and **give the copy new ids** (e.g. `przyciskPralka` / `przyciskOdkurzacz`): with two identical ids the second button never reacts. |
| [LAY-06](01_layouts.md#lay-06--list-fills-the-middle-form-stays-at-the-bottom) | List fills the middle, form stays at the bottom | 26.06 notes (title on top, list, form under it). `height 0dp + weight 1` on the list = it takes all free space. |
| [LAY-07](01_layouts.md#lay-07--everything-centered-on-the-screen) | Everything centered on the screen | "wszystkie elementy widoku są wyśrodkowane" (26.01 dice). `gravity="center"` on the root centers its children horizontally **and** vertically. Replace the whole file. |
| [LAY-08](01_layouts.md#lay-08--scrollable-page-content-longer-than-the-screen) | Scrollable page (content longer than the screen) | many controls that don't fit. The `ScrollView` is the root (with `id main`) and has **exactly one** child. Never put a `ListView` inside it. Replace the whole file. |
| [LAY-09](01_layouts.md#lay-09--horizontal-line) | Horizontal line | "linia horyzontalna", "prostokąt o wysokości 1". |
| [TXT-01](02_text.md#txt-01--title-bar-big-font-colored-background-white-text) | Title bar: big font, colored background, white text | every task's title ("czcionka większa od pozostałych", "kolor tła napisu"). Remove `textStyle` if bold isn't asked for. |
| [TXT-02](02_text.md#txt-02--alignment-left--center--right) | Alignment: left / center / right | "napis wyrównany do prawej", "wyśrodkowany". `gravity` aligns the **text inside** a wide element. `layout_gravity` centers a **narrow element** (`wrap_content`) in its parent. |
| [TXT-03](02_text.md#txt-03--change-a-text-from-code) | Change a text from code | "napis zmienia się na…", "<x> polubień", "Autor: <numer>". `"$zmienna"` puts a value inside a text, and `"${obiekt.pole}"` does the same for a field. |
| [TXT-04](02_text.md#txt-04--font-size-from-code) | Font size from code | "rozmiar czcionki zmienia się na wartość suwaka". `textSize` in code is already in sp, and it needs a `Float`. |
| [TXT-05](02_text.md#txt-05--text-color--background-color-from-code) | Text color / background color from code | "zmień kolor", highlighting. `Color.parseColor("#RRGGBB")` takes the same hex as the XML. |
| [TXT-06](02_text.md#txt-06--show--hide-an-element) | Show / hide an element | "po kliknięciu pojawia się…". `View.GONE` = hidden and takes no space, `View.VISIBLE` = shown. |
| [INP-01](03_inputs.md#inp-01--edit-field-with-hint-and-colors) | Edit field with hint and colors | "pole edycyjne z podpowiedzią", "kolor tła pola", "kolor czcionki i podpowiedzi". A colored `background` removes the underline, which is fine. |
| [INP-02](03_inputs.md#inp-02--e-mail--password-2-check--and-equal-passwords) | E-mail + password ×2: check `@` and equal passwords | 21.06 / 22.01 "Rejestruj konto". `textPassword` hides the characters. The `if / else if` order = which message wins. |
| [INP-03](03_inputs.md#inp-03--numbers-only--range-check-112) | Numbers only + range check (1..12) | "pole umożliwiające wpisywanie jedynie liczb", "jeśli jest z przedziału". `toIntOrNull()` gives `null` for an empty or wrong value instead of crashing (`toInt()` crashes). |
| [INP-04](03_inputs.md#inp-04--decimal-number--calculation) | Decimal number + calculation | "oblicz", prices, BMI, averages. `numberDecimal` allows a dot. `toDoubleOrNull()` is safe like `toIntOrNull()`. |
| [INP-05](03_inputs.md#inp-05--time-field-with-a-start-value-1600) | Time field with a start value 16:00 | "pole dedykowane do zapisu czasu z wartością początkową 16:00" (24.01). Read it like any edit field: `val czas = poleCzas.text.toString()` (field + `findViewById` as in INP-03). |
| [INP-06](03_inputs.md#inp-06--empty-field-check--clearing-the-field) | Empty-field check + clearing the field | "nie dodawaj pustych", "po dodaniu pole jest czyszczone". `trim()` removes spaces, so "   " counts as empty. |
| [INP-07](03_inputs.md#inp-07--multi-line-field) | Multi-line field | note content, descriptions. |
| [BTN-01](04_buttons.md#btn-01--colored-centered-bold-button) | Colored, centered, bold button | "kolor tła przycisku", "przycisk wyśrodkowany", "tekst pogrubiony". **On a Button use `backgroundTint`**, because `background` does nothing in the Material3 theme. |
| [BTN-02](04_buttons.md#btn-02--click--function-the-standard-pattern) | Click → function (the standard pattern) | every button. The key wants "funkcja obsługująca zdarzenie kliknięcia", so the listener calls a function with a meaningful name. |
| [BTN-03](04_buttons.md#btn-03--reset-button-everything-back-to-the-start-state) | Reset button: everything back to the start state | "RESETUJ WYNIK", "wyczyść", "napisy wracają do stanu początkowego" (24.06). The reset function writes the same values the XML starts with. |
| [BTN-04](04_buttons.md#btn-04--on--off-button-text-changes-on-every-click) | On / off: button text changes on every click | "Włącz / Wyłącz", "Odkurzacz włączony / wyłączony" (25.01). A `Boolean` remembers the state, and `!` flips it. |
| [BTN-05](04_buttons.md#btn-05--counter-1--1-never-below-0) | Counter +1 / −1, never below 0 | "licznik polubień", "POLUB / USUŃ" (22.06). |
| [BTN-06](04_buttons.md#btn-06--carousel-next-text-from-an-array-after-the-last-back-to-the-first) | Carousel: next text from an array, after the last back to the first | "kolejne napisy… jeżeli wyświetlony jest ostatni, wyświetla pierwszy" (23.06 `>>`). In XML, `>>` must be written as `&gt;&gt;`. |
| [BTN-07](04_buttons.md#btn-07--one-function-for-several-buttons) | One function for several buttons | many buttons that do almost the same thing (colors, answers, digits). Each button calls the same function and passes **its own value**. |
| [BTN-08](04_buttons.md#btn-08--disable-a-button) | Disable a button | "po 3 próbach przycisk nieaktywny", "koniec gry". `isEnabled = false` greys the button out and blocks clicks. |
| [MSG-01](05_messages.md#msg-01--toast-short-message-at-the-bottom) | Toast (short message at the bottom) | "wyświetl komunikat", quick feedback. `this` = the activity. |
| [MSG-02](05_messages.md#msg-02--dialog-window-with-ok) | Dialog window with OK | "okno z komunikatem" (24.01 lets you choose a window or a text under the button). |
| [MSG-03](05_messages.md#msg-03--yes--no-dialog-confirm) | Yes / No dialog (confirm) | "czy na pewno usunąć?". The code in `{ dialog, which -> ... }` runs only after TAK. |
| [MSG-04](05_messages.md#msg-04--form-summary-values-separated-by-commas) | Form summary: values separated by commas | "wartości z formularza … rozdzielone przecinkiem" (24.01 vet). Put the values in one text with `", "` between them. |
| [IMG-01](06_images.md#img-01--image-across-the-full-width) | Image across the full width | "obraz wypełnia całą szerokość strony" (22.06). `adjustViewBounds` keeps the proportions. |
| [IMG-02](06_images.md#img-02--image-with-a-fixed-height-and-margins) | Image with a fixed height and margins | "obrazy mają wysokość 150", "marginesy lewy, prawy i dolny 20, górny 0" (25.01). |
| [IMG-03](06_images.md#img-03--change-the-image-from-code-index--number-of-pips) | Change the image from code (index = number of pips) | "w kontrolce obrazu wyświetlana jest grafika odpowiadająca liczbie oczek". The trick: an array of `R.drawable.*` where **index 0 = start image, 1..6 = pips**, so `grafikiKosci[3]` is the picture with 3 pips. |
| [IMG-04](06_images.md#img-04--click-on-an-image--50-transparency--back-to-100) | Click on an image → 50% transparency / back to 100% | "kliknięcie na obraz… przezroczystość 50%" (26.01). `alpha` goes from 0.0f (invisible) to 1.0f (normal). |
| [IMG-05](06_images.md#img-05--row-of-5-images-in-a-list--a-click-handler-for-each) | Row of 5 images in a list + a click handler for each | "pięć obrazów … wypełniały całą szerokość rozkładu, nie stykały się" (24.06: height 60, margin 9), and "kliknięcie na dowolny obraz" (26.01). The ImageViews go into a list once, and after that a loop does the same thing for every image. Inside the `for`, every image remembers its own `i`. |
| [IMG-06](06_images.md#img-06--roll-5-dice-and-show-their-images-complete) | Roll 5 dice and show their images (complete) | 24.06 and 26.01 dice games, in one piece: 5 images + button + sum. For the 24.06 points rule add RND-03, and for "click → 50%" add IMG-04's idea inside the loop of IMG-05. |
| [IMG-07](06_images.md#img-07--images-in-two-centered-rows-2--3) | Images in two centered rows (2 + 3) | 26.01 dice layout. Rows are `wrap_content`, so the root's `gravity="center"` (LAY-07) or `layout_gravity` centers them. |
| [RND-01](07_random.md#rnd-01--random-number-from-a-range) | Random number from a range | "losowana jest liczba z zakresu". |
| [RND-02](07_random.md#rnd-02--roll-5-dice-into-an-array--sum-of-pips) | Roll 5 dice into an array + sum of pips | "losowanych jest 5 liczb od 1 do 6", "suma oczek". `IntArray(5)` = an array of 5 zeros to fill. Need the dice images too? Use IMG-06. |
| [RND-03](07_random.md#rnd-03--points-sum-of-the-values-that-came-up-at-least-twice) | Points: sum of the values that came up at least twice | 24.06 / 25.01-SD dice game ("suma oczek dla wartości wylosowanych przynajmniej dwa razy"). Paste next to RND-02 or IMG-06 and call `policzPunkty(kostki)`. The array must be an `IntArray` (as in RND-02). |
| [RND-04](07_random.md#rnd-04--random-element-of-an-array) | Random element of an array | random question, random tip, random color. `tablica.random()` picks one element. |
| [RND-05](07_random.md#rnd-05--random-numbers-without-repeats-eg-6-out-of-49) | Random numbers without repeats (e.g. 6 out of 49) | lottery-style tasks. Draw again while the number is already in the list. |
| [LST-01](08_lists.md#lst-01--fixed-list-from-an-array) | Fixed list from an array | "lista z elementami: Pies, Kot, Świnka morska". `wrap_content` height = the list is as tall as its items (when it's not in a ScrollView). |
| [LST-02](08_lists.md#lst-02--list--adding-items-from-a-field) | List + adding items from a field | "dopisanie do kolekcji treści z pola edycyjnego, widok listy jest automatycznie odświeżany" (23.01). The XML is LAY-04 + a ListView. |
| [LST-03](08_lists.md#lst-03--divider-color-and-height) | Divider: color and height | "kolor separatora Crimson, separator jest widoczny". Without `dividerHeight` the color may not show. |
| [LST-04](08_lists.md#lst-04--click-on-a-list-item--which-one) | Click on a list item → which one? | "po kliknięciu gatunku z listy…" (24.01: changes the slider max). `position` = index in the collection. |
| [LST-05](08_lists.md#lst-05--list-of-objects-class--tostring) | List of objects (class + `toString`) | "lista przechowuje elementy notatki", "kolekcja obiektów klasy Notatka" (26.06). The list shows what `toString()` returns, and `\n` makes a second line. |
| [LST-06](08_lists.md#lst-06--delete-an-item-with-a-long-click) | Delete an item with a long click | "usuwanie elementu z listy". Return `true` = the click was handled. |
| [LST-07](08_lists.md#lst-07--spinner-dropdown-list--the-selected-item) | Spinner (dropdown list) + the selected item | "lista rozwijana", choosing a category. Read the choice with `spinner.selectedItem.toString()` or `selectedItemPosition`. |
| [LST-08](08_lists.md#lst-08--filtering-show-only-the-matching-items) | Filtering: show only the matching items | "wyszukaj", "pokaż tylko…". Upper and lower case letters count as different (`Kupić` ≠ `kupić`). Keep **two** collections: all items, plus the visible ones that the adapter shows. |
| [CHO-01](09_choice_and_slider.md#cho-01--radio-buttons-only-one-can-be-checked--reading-the-choice) | Radio buttons: only one can be checked + reading the choice | quiz answers (26.01), "jednocześnie można wybrać tylko jedno pole radio". The `RadioGroup` makes them exclusive. |
| [CHO-02](09_choice_and_slider.md#cho-02--white-radio-buttons-on-a-dark-background) | White radio buttons on a dark background | "biały kolor czcionki dla elementów" (26.01 quiz). `buttonTint` colors the circle. |
| [CHO-03](09_choice_and_slider.md#cho-03--checkbox) | CheckBox | "zgoda", "ważna", "wykonane". Read it with `isChecked`, and set it with `isChecked = true`. |
| [CHO-04](09_choice_and_slider.md#cho-04--switch-reacting-immediately) | Switch reacting immediately | "przełącznik", "pokaż tylko wykonane". The listener runs on every change, so no button is needed. |
| [CHO-05](09_choice_and_slider.md#cho-05--slider-seekbar-with-its-value-shown-next-to-it) | Slider (SeekBar) with its value shown next to it | "suwak… wartość wyświetla się w polu tekstowym obok suwaka" (24.01), "Rozmiar: <wartość>" (23.06). `progress` is always a whole number. The two empty functions **must** stay. |
| [CHO-06](09_choice_and_slider.md#cho-06--slider-changes-the-font-size) | Slider changes the font size | 23.06 "rozmiar czcionki cytatu jest zmieniany na aktualną wartość suwaka". |
| [CHO-07](09_choice_and_slider.md#cho-07--change-the-sliders-maximum-from-code) | Change the slider's maximum from code | "wartość maksymalna suwaka zmienia się na 18 dla psa…" (24.01). If the current value is bigger, the slider moves down by itself. |
| [CLS-01](10_classes.md#cls-01--simple-class-with-fields--tostring) | Simple class with fields + `toString` | Notatka, Zadanie, Film… The constructor fields are written straight in `( )`. `toString()` = what a list shows. |
| [CLS-02](10_classes.md#cls-02--class-with-state-a-die-that-rolls-only-when-available) | Class with state: a die that rolls only when available | 26.01 class Kosc (rzut tylko dla dostępnej kości, blokowanie). The same class as in the 26.01 exam solution. |
| [CLS-03](10_classes.md#cls-03--abstract-class--inheritance) | Abstract class + inheritance | 26.01 Pytanie / PytanieZamkniete (and any "klasa bazowa + pochodna"). The same classes as in the 26.01 exam solution. `abstract` = you can't create it directly. The derived class writes `override` in front of the method it fills in. |
| [CLS-04](10_classes.md#cls-04--collection-of-objects-next-one-after-the-last-back-to-the-first) | Collection of objects: next one, after the last back to the first | quiz ("jeżeli istnieją następne pytania… w przeciwnym wypadku pierwsze"). "Aplikacja działa na wszystkich elementach kolekcji" = use `.size`, never a fixed 3. |
| [CLS-05](10_classes.md#cls-05--static-field-counter-of-created-objects) | Static field: counter of created objects | "pole statyczne zliczające instancje klasy". Kotlin has no `static`, so it goes in a `companion object`. `init` runs every time an object is created. |
| [OTH-01](11_other.md#oth-01--current-date-and-time-as-text) | Current date and time as text | "data dodania notatki", "aktualna data". |
| [OTH-02](11_other.md#oth-02--change-the-page-background-from-code) | Change the page background from code | "po kliknięciu zmienia się kolor tła". `R.id.main` is the root of every layout. |
| [OTH-03](11_other.md#oth-03--countdown-timer) | Countdown timer | games with a time limit. `onTick` runs every second, `onFinish` at the end. The button is off while the timer runs, so it can't be started twice. |
<!-- CATALOG END -->

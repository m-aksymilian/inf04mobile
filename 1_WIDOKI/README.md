# 1_WIDOKI – 5 views

Each folder is a full Android Studio project (base program + changes). Open the folder in Android Studio and press Run. `podglad.png` = how it looks on the emulator.

| View | What's in it | Past tasks |
|---|---|---|
| [01_formularz](01_formularz/README.md) | labels + EditTexts (hint, email, password, number), validation messages, Toast, Włącz/Wyłącz toggle | 21.06, 22.01, 25.01, 25.06-SD |
| [02_obrazy_licznik](02_obrazy_licznik/README.md) | image full width, 3 buttons in a row, like counter ≥ 0, line, 5 dice (random, points, game score, reset, click → 50% alpha) | 22.06, 24.06, 25.01-SD, 26.01-01 |
| [03_suwak_wybor](03_suwak_wybor/README.md) | ListView choice → SeekBar max, age next to slider, time field, summary "a, b, c"; font-size slider + ">>" text carousel | 23.06, 24.01, 24.06-SD |
| [04_quiz_radio](04_quiz_radio/README.md) | image + question + RadioGroup, DALEJ, points, wrap to first question | 26.01-02 |
| [05_lista](05_lista/README.md) | ListView from `ArrayList<Notatka>`, add with DODAJ, red divider | 23.01, 26.06-02 |

**Files to copy from a view:** `app/src/main/res/layout/activity_main.xml` and `app/src/main/java/com/example/<view>/MainActivity.kt` (without its `package` line), plus the images from `res/drawable`.

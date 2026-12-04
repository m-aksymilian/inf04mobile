# 1_EXAM_TASKS – all official INF.04 mobile tasks 2021–2026

[⬅ main playbook](../README.md)

Each folder is a **complete Android Studio project**: open the folder in Android Studio → Run. It also holds the official sheet(s), grading key(s), a README (task, key checklist, components used) and `preview.jpg` from the emulator.
At the exam you only need the two (or three) files listed under **Copy** in each README: `activity_main.xml`, `MainActivity.kt` (+ a class file).

Folder names: `<category>_<topic>__<YYYY-MM>_task<N>`, where the date and task number are the sheet's (`2024-06_task1` = INF.04-**01**-**24.06**-SG). Categories: `form_` (forms), `list_` (ListView), `dice_` (dice games), `counter_`, `slider_`, `quiz_`.

| Folder | Sheet | Task | Main pieces |
|---|---|---|---|
| [form_register_account__2021-06_task1](form_register_account__2021-06_task1/README.md) | 01-21.06-SG = 01-22.01-SG | Rejestruj konto | hint, `textPassword`, `if / else if` messages |
| [counter_likes_mountain_house__2022-06_task1](counter_likes_mountain_house__2022-06_task1/README.md) | 01-22.06-SG | Domek w górach | full-width image, button row, counter ≥ 0, line |
| [list_notes_strings__2023-01_task2](list_notes_strings__2023-01_task2/README.md) | 02-23.01-SG (+SD, AG) | Notatki | `ArrayList<String>` + ListView + DODAJ, divider |
| [slider_font_size_carousel__2023-06_task2](slider_font_size_carousel__2023-06_task2/README.md) | 02-23.06-SG | Właściwości czcionki | SeekBar → text size, `>>` carousel |
| [form_vet_visit_list_slider__2024-01_task2](form_vet_visit_list_slider__2024-01_task2/README.md) | 02-24.01-SG (+AG, 2× SD) | Wizyta u weterynarza | list click → slider max, time field, comma summary |
| [dice_game_score__2024-06_task1](dice_game_score__2024-06_task1/README.md) | 01-24.06-SG = 01-25.01-SD | Gra w kości | 5 images, random, points for repeats, reset |
| [form_home_devices__2025-01_task2](form_home_devices__2025-01_task2/README.md) | 02-25.01-SG = 01-25.06-SD | Urządzenia domowe | image + column rows, 1..12 check, on/off |
| [dice_roll_lock__2026-01_task1](dice_roll_lock__2026-01_task1/README.md) | 01-26.01-SG | Gra w kości (RZUT) | class Kosc, click → 50% alpha, sum |
| [quiz_mountains_git__2026-01_task2](quiz_mountains_git__2026-01_task2/README.md) | 02-26.01-SG | Quiz o górach + git | RadioGroup, question classes, next / first, git |
| [list_notes_class__2026-06_task2](list_notes_class__2026-06_task2/README.md) | 02-26.06-SG | Notatki z klasą | `ArrayList<Notatka>` + ListView, form at the bottom |

The sheets are whole INF.04 sheets (console part + mobile part). The mobile part is "Część II". The console solutions are in the `C--` repo.
Exam images (`obraz.jpg`, dice, `pralka.jpg`…) are already in each project's `res/drawable`, taken from the official archives (TEB Wrocław solutions repo, `_arkusze/`).

## All sheets and grading keys

Sorted by exam session. SG = main session, SD = extra date, AG = adapted version. An SD/AG sheet that repeats a task sits in that task's folder; the archive password is on the row of the main (SG) sheet.

| Exam | Task folder | Sheet | Grading key | Materials + archive password |
|---|---|---|---|---|
| INF.04-01-21.06-SG | [form_register_account__2021-06_task1](form_register_account__2021-06_task1/README.md) | [exam_sheet_2021-06_task1_SG.pdf](form_register_account__2021-06_task1/exam_sheet_2021-06_task1_SG.pdf) | [grading_key_2021-06_task1_SG.pdf](form_register_account__2021-06_task1/grading_key_2021-06_task1_SG.pdf) | none |
| INF.04-01-22.01-SG | [form_register_account__2021-06_task1](form_register_account__2021-06_task1/README.md) | [exam_sheet_2022-01_task1_SG.pdf](form_register_account__2021-06_task1/exam_sheet_2022-01_task1_SG.pdf) | [grading_key_2022-01_task1_SG.pdf](form_register_account__2021-06_task1/grading_key_2022-01_task1_SG.pdf) |  |
| INF.04-01-22.06-SG | [counter_likes_mountain_house__2022-06_task1](counter_likes_mountain_house__2022-06_task1/README.md) | [exam_sheet_2022-06_task1_SG.pdf](counter_likes_mountain_house__2022-06_task1/exam_sheet_2022-06_task1_SG.pdf) | [grading_key_2022-06_task1_SG.xlsx](counter_likes_mountain_house__2022-06_task1/grading_key_2022-06_task1_SG.xlsx) | `zad1.zip` · `!Turystyk@` |
| INF.04-01-23.01-SD | [list_notes_strings__2023-01_task2](list_notes_strings__2023-01_task2/README.md) | [exam_sheet_2023-01_task1_SD.pdf](list_notes_strings__2023-01_task2/exam_sheet_2023-01_task1_SD.pdf) | [grading_key_2023-01_task1_SD.xlsx](list_notes_strings__2023-01_task2/grading_key_2023-01_task1_SD.xlsx) |  |
| INF.04-02-23.01-AG | [list_notes_strings__2023-01_task2](list_notes_strings__2023-01_task2/README.md) | [exam_sheet_2023-01_task2_AG.pdf](list_notes_strings__2023-01_task2/exam_sheet_2023-01_task2_AG.pdf) | — |  |
| INF.04-02-23.01-SG | [list_notes_strings__2023-01_task2](list_notes_strings__2023-01_task2/README.md) | [exam_sheet_2023-01_task2_SG.pdf](list_notes_strings__2023-01_task2/exam_sheet_2023-01_task2_SG.pdf) | [grading_key_2023-01_task2_SG.xlsx](list_notes_strings__2023-01_task2/grading_key_2023-01_task2_SG.xlsx) | `zad2.zip` (dane.txt) · `!D@Ne$` |
| INF.04-02-23.06-SG | [slider_font_size_carousel__2023-06_task2](slider_font_size_carousel__2023-06_task2/README.md) | [exam_sheet_2023-06_task2_SG.pdf](slider_font_size_carousel__2023-06_task2/exam_sheet_2023-06_task2_SG.pdf) | [grading_key_2023-06_task2_SG.xlsx](slider_font_size_carousel__2023-06_task2/grading_key_2023-06_task2_SG.xlsx) | none |
| INF.04-01-24.01-SD | [form_vet_visit_list_slider__2024-01_task2](form_vet_visit_list_slider__2024-01_task2/README.md) | [exam_sheet_2024-01_task1_SD.pdf](form_vet_visit_list_slider__2024-01_task2/exam_sheet_2024-01_task1_SD.pdf) | [grading_key_2024-01_task1_SD.pdf](form_vet_visit_list_slider__2024-01_task2/grading_key_2024-01_task1_SD.pdf) |  |
| INF.04-02-24.01-AG | [form_vet_visit_list_slider__2024-01_task2](form_vet_visit_list_slider__2024-01_task2/README.md) | [exam_sheet_2024-01_task2_AG.pdf](form_vet_visit_list_slider__2024-01_task2/exam_sheet_2024-01_task2_AG.pdf) | [grading_key_2024-01_task2_AG.pdf](form_vet_visit_list_slider__2024-01_task2/grading_key_2024-01_task2_AG.pdf) |  |
| INF.04-02-24.01-SG | [form_vet_visit_list_slider__2024-01_task2](form_vet_visit_list_slider__2024-01_task2/README.md) | [exam_sheet_2024-01_task2_SG.pdf](form_vet_visit_list_slider__2024-01_task2/exam_sheet_2024-01_task2_SG.pdf) | [grading_key_2024-01_task2_SG.pdf](form_vet_visit_list_slider__2024-01_task2/grading_key_2024-01_task2_SG.pdf) | none |
| INF.04-01-24.06-SD | [form_vet_visit_list_slider__2024-01_task2](form_vet_visit_list_slider__2024-01_task2/README.md) | [exam_sheet_2024-06_task1_SD.pdf](form_vet_visit_list_slider__2024-01_task2/exam_sheet_2024-06_task1_SD.pdf) | [grading_key_2024-06_task1_SD.pdf](form_vet_visit_list_slider__2024-01_task2/grading_key_2024-06_task1_SD.pdf) |  |
| INF.04-01-24.06-SG | [dice_game_score__2024-06_task1](dice_game_score__2024-06_task1/README.md) | [exam_sheet_2024-06_task1_SG.pdf](dice_game_score__2024-06_task1/exam_sheet_2024-06_task1_SG.pdf) | [grading_key_2024-06_task1_SG.pdf](dice_game_score__2024-06_task1/grading_key_2024-06_task1_SG.pdf) | `pliki1.zip` · `Gra^Kosci5` |
| INF.04-01-25.01-SD | [dice_game_score__2024-06_task1](dice_game_score__2024-06_task1/README.md) | [exam_sheet_2025-01_task1_SD.pdf](dice_game_score__2024-06_task1/exam_sheet_2025-01_task1_SD.pdf) | [grading_key_2025-01_task1_SD.pdf](dice_game_score__2024-06_task1/grading_key_2025-01_task1_SD.pdf) |  |
| INF.04-02-25.01-SG | [form_home_devices__2025-01_task2](form_home_devices__2025-01_task2/README.md) | [exam_sheet_2025-01_task2_SG.pdf](form_home_devices__2025-01_task2/exam_sheet_2025-01_task2_SG.pdf) | [grading_key_2025-01_task2_SG.pdf](form_home_devices__2025-01_task2/grading_key_2025-01_task2_SG.pdf) | `pliki4.zip` · `Int3rn3tOfThingS` |
| INF.04-01-25.06-SD | [form_home_devices__2025-01_task2](form_home_devices__2025-01_task2/README.md) | [exam_sheet_2025-06_task1_SD.pdf](form_home_devices__2025-01_task2/exam_sheet_2025-06_task1_SD.pdf) | [grading_key_2025-06_task1_SD.pdf](form_home_devices__2025-01_task2/grading_key_2025-06_task1_SD.pdf) |  |
| INF.04-01-26.01-SG | [dice_roll_lock__2026-01_task1](dice_roll_lock__2026-01_task1/README.md) | [exam_sheet_2026-01_task1_SG.pdf](dice_roll_lock__2026-01_task1/exam_sheet_2026-01_task1_SG.pdf) | [grading_key_2026-01_task1_SG.pdf](dice_roll_lock__2026-01_task1/grading_key_2026-01_task1_SG.pdf) | `zad1.7z` · `@Kosc6` |
| INF.04-02-26.01-SG | [quiz_mountains_git__2026-01_task2](quiz_mountains_git__2026-01_task2/README.md) | [exam_sheet_2026-01_task2_SG.pdf](quiz_mountains_git__2026-01_task2/exam_sheet_2026-01_task2_SG.pdf) | [grading_key_2026-01_task2_SG.pdf](quiz_mountains_git__2026-01_task2/grading_key_2026-01_task2_SG.pdf) | `zad2.7z` · `?Quiz5` |
| INF.04-02-26.06-SG | [list_notes_class__2026-06_task2](list_notes_class__2026-06_task2/README.md) | [exam_sheet_2026-06_task2_SG.pdf](list_notes_class__2026-06_task2/exam_sheet_2026-06_task2_SG.pdf) | [grading_key_2026-06_task2_SG.pdf](list_notes_class__2026-06_task2/grading_key_2026-06_task2_SG.pdf) | none |

**Self-test:** each project has `app/src/androidTest/.../ZadanieTest.kt`, which checks what the grading key checks. Run them all with [9_SELF_TESTS](../9_SELF_TESTS/README.md).

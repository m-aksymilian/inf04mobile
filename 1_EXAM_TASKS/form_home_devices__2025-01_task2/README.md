# INF.04-02-25.01-SG (= 01-25.06-SD) – Urządzenia domowe

[⬅ all tasks](../README.md) · Sheets: [25.01 SG](exam_sheet_2025-01_task2_SG.pdf), [25.06 SD](exam_sheet_2025-06_task1_SD.pdf) · Keys: [25.01 SG](grading_key_2025-01_task2_SG.pdf), [25.06 SD](grading_key_2025-06_task1_SD.pdf)

![preview](preview.jpg)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/urzadzenia/MainActivity.kt) · images `pralka.jpg`, `odkurzacz.jpg` from `pliki4.zip` (password `Int3rn3tOfThingS`) → `res/drawable`

## Task (from the sheet)
- Page LightBlue `#ADD8E6`. "Urządzenia Domowe" (bigger, centered, margin 5) · "Autor: " + number (centered, margin 5)
- Washer row: image `pralka.jpg` | "Pralka" (bigger) · numbers-only field, hint "Podaj nr prania 1..12" (SkyBlue `#87CEEB`, text + hint Navy `#000080`) · "Zatwierdź" · "Numer prania: nie podano"
- Vacuum row: image `odkurzacz.jpg` | "Odkurzacz" (bigger) · "Włącz" · "Odkurzacz wyłączony" · "Status: naładowany"
- Buttons RoyalBlue `#4169E1`, margin 10. Images 150 high, margins left/right/bottom 20, top 0
- Zatwierdź: a number 1..12 → "Numer prania: <n>" (anything else changes nothing)
- Włącz ↔ Wyłącz + "Odkurzacz włączony" ↔ "Odkurzacz wyłączony"

## Key checks
- [ ] vertical + horizontal layouts like illustration 3
- [ ] 2 labels with number, both images, "Pralka"/"Odkurzacz", field with hint + numbers only, 2 buttons, 3 status texts
- [ ] colors: page, field, buttons, Navy text + hint
- [ ] bigger fonts, first 2 centered, image height 150
- [ ] margins 5 / 10 / 20-20-20-0
- [ ] click handled; value read from a control
- [ ] range check 1..12; on/off toggle back to the initial texts; runs

**Replace `00000000000` with your exam number.**
Components: [LAY-05](../../3_COMPONENTS/01_layouts.md#lay-05--image-on-the-left-column-of-controls-on-the-right), [INP-01](../../3_COMPONENTS/03_inputs.md#inp-01--edit-field-with-hint-and-colors), [INP-03](../../3_COMPONENTS/03_inputs.md#inp-03--numbers-only--range-check-112), [BTN-04](../../3_COMPONENTS/04_buttons.md#btn-04--on--off-button-text-changes-on-every-click), [IMG-02](../../3_COMPONENTS/06_images.md#img-02--image-with-a-fixed-height-and-margins)

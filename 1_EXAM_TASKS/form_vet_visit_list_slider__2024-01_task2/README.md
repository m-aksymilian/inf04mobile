# INF.04-02-24.01-SG (+ AG, 01-24.01-SD, 01-24.06-SD) – Wizyta u weterynarza

[⬅ all tasks](../README.md) · Sheets: [SG](exam_sheet_2024-01_task2_SG.pdf), [AG](exam_sheet_2024-01_task2_AG.pdf), [24.01 SD](exam_sheet_2024-01_task1_SD.pdf), [24.06 SD](exam_sheet_2024-06_task1_SD.pdf) · Keys: [SG](grading_key_2024-01_task2_SG.pdf), [AG](grading_key_2024-01_task2_AG.pdf), [24.01 SD](grading_key_2024-01_task1_SD.pdf), [24.06 SD](grading_key_2024-06_task1_SD.pdf)

![preview](preview.png)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/weterynarz/MainActivity.kt) · no images

## Task (from the sheet)
- Main layout LightGreen `#90EE90`. Title "Wizyta u weterynarza": bigger font, SeaGreen `#2E8B57`, padding 10
- Field with hint "Imię i nazwisko właściciela..." · "Gatunek" · list "Pies", "Kot", "Świnka morska" (height = its items)
- Nested horizontal row: "Ile ma lat?" + "0" + SeekBar (start 0, max 20)
- Field with hint "Cel wizyty" · time field with "16:00" · button "OK"
- Click on a species → slider max: dog 18, cat 20, guinea pig 9 · slider moves → age text = value (whole number)
- OK → owner, species, age, purpose, time **separated by commas**, under the button (or in a dialog window)

## Key checks
- [ ] vertical + nested horizontal (age row), main background `#90EE90`
- [ ] title bigger + `#2E8B57` + padding 10; two edit fields, at least one hint
- [ ] SeekBar 0..20 + time field (`inputType="time"`) with 16:00
- [ ] a string collection with the 3 species bound to the list
- [ ] OK function shows the 5 values with commas
- [ ] species click changes the slider max to 18 / 20 / 9; slider shows the age as an Int
- [ ] runs, layout as illustration 1a/1b

Components: [LST-01](../../3_COMPONENTS/08_lists.md#lst-01--fixed-list-from-an-array), [LST-04](../../3_COMPONENTS/08_lists.md#lst-04--click-on-a-list-item--which-one), [CHO-05](../../3_COMPONENTS/09_choice_and_slider.md#cho-05--slider-seekbar-with-its-value-shown-next-to-it), [CHO-07](../../3_COMPONENTS/09_choice_and_slider.md#cho-07--change-the-sliders-maximum-from-code), [INP-05](../../3_COMPONENTS/03_inputs.md#inp-05--time-field-with-a-start-value-1600), [MSG-04](../../3_COMPONENTS/05_messages.md#msg-04--form-summary-values-separated-by-commas)

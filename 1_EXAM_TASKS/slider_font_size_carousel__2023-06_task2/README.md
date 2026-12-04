# INF.04-02-23.06-SG – Właściwości czcionki (suwak + karuzela napisów)

[⬅ all tasks](../README.md) · Sheet: [23.06 SG](exam_sheet_2023-06_task2_SG.pdf) · Key: [23.06 SG](grading_key_2023-06_task2_SG.xlsx)

![preview](preview.jpg)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/czcionka/MainActivity.kt) · no images

## Task (from the sheet)
- "Właściwości czcionki" (biggest + bold) · "Rozmiar: " (medium) · SeekBar (max 40, min 0) · quote text · button `>>` (centered, text centered and bold)
- Background `#558B2F` for the elements (title + button), black and white fonts, page margins 20, everything full width
- Slider moves → "Rozmiar: <value>" + the quote's font size = value (a whole number)
- `>>` → "Dzień dobry" → "Good morning" → "Buenos dias" → "Dzień dobry"… (texts in a **3-element array**)
- Hand-in that year: `mobilna.jpg`, `mobilna1..n`, and `srodowisko.txt` (IDE + emulator) in the `mobilna` folder

## Key checks
- [ ] slider value shown after "Rozmiar: "
- [ ] array of 3 strings; button cycles 1-2-3-1…
- [ ] slider max 40
- [ ] linear layout, `match_parent`, margins 20 for the page
- [ ] title + button: white, `#558B2F`, bold; title biggest, "Rozmiar" medium
- [ ] font size from the slider (Int → `toFloat()`)
- [ ] click / seek handled by a function; runs; button centered; quote starts as "Dzień dobry"

Components: [LAY-02](../../3_COMPONENTS/01_layouts.md#lay-02--page-margin--padding-20-inner-layout), [CHO-06](../../3_COMPONENTS/09_choice_and_slider.md#cho-06--slider-changes-the-font-size), [BTN-06](../../3_COMPONENTS/04_buttons.md#btn-06--carousel-next-text-from-an-array-after-the-last-back-to-the-first)

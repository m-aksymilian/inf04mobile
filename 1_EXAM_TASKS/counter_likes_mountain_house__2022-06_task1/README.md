# INF.04-01-22.06-SG – Domek w górach (licznik polubień)

[⬅ all tasks](../README.md) · Sheet: [22.06 SG](exam_sheet_2022-06_task1_SG.pdf) · Key: [22.06 SG](grading_key_2022-06_task1_SG.xlsx)

![preview](preview.jpg)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/domek/MainActivity.kt) · image `obraz.jpg` from `zad1.zip` (password `!Turystyk@`) → `res/drawable`

## Task (from the sheet)
- Title "Domek w górach" (the biggest font) → `obraz.jpg` across the full width
- Buttons "POLUB", "USUŃ", "ZAPISZ" side by side, in a nested horizontal layout. Buttons and their layout use Teal `#008080`, button text white
- "0 polubień" aligned right → gray horizontal line → "Opis" in bold → "Odwiedź komfortowy domek w Sudetach, blisko do szlaków turystycznych" in Gray `#808080`
- Top padding 20 for the page/layout
- POLUB +1, USUŃ −1 but never below 0, shown as "<x> polubień"

## Key checks
- [ ] vertical + nested horizontal layout, top padding 20 (on the inner layout: the base code eats the root's padding)
- [ ] biggest title, bold "Opis", likes aligned right
- [ ] Teal buttons + row, white text, gray description
- [ ] image full width (`adjustViewBounds`), gray line 1dp
- [ ] `Int` counter starting at 0, ++ / -- in click functions, never below 0
- [ ] runs, at least 7 elements, "0 polubień" at start

Components: [LAY-02](../../3_COMPONENTS/01_layouts.md#lay-02--page-margin--padding-20-inner-layout), [LAY-03](../../3_COMPONENTS/01_layouts.md#lay-03--nested-horizontal-layout-buttons-side-by-side), [IMG-01](../../3_COMPONENTS/06_images.md#img-01--image-across-the-full-width), [BTN-05](../../3_COMPONENTS/04_buttons.md#btn-05--counter-1--1-never-below-0), [LAY-09](../../3_COMPONENTS/01_layouts.md#lay-09--horizontal-line)

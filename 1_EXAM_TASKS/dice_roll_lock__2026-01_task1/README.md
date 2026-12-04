# INF.04-01-26.01-SG – Gra w kości (RZUT + blokowanie kości)

[⬅ all tasks](../README.md) · Sheet: [26.01 SG](exam_sheet_2026-01_task1_SG.pdf) · Key: [26.01 SG](grading_key_2026-01_task1_SG.pdf)

![preview](preview.jpg)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/rzutkosci/MainActivity.kt) · [Kosc.kt](app/src/main/java/com/example/rzutkosci/Kosc.kt) · images `kosc0.png`…`kosc6.png` from `zad1.7z` (password `@Kosc6`) → `res/drawable`

## Task (from the sheet)
- 5 images `kosc0.png` (2 in the top row, 3 below), button "RZUT", text "0" (font 40) = sum of the pips
- Background `#ED27C121`, button `#ED275021`, margins 10 for the images + button, **everything centered**
- RZUT: only the **available** dice roll 1..6 → images `koscN.png` → sum of all dice in the text
- Click on a die: available → unavailable + 50% transparency; unavailable → available + no transparency
- The `Kosc` class from the console part may be used (here: `liczbaOczek`, `dostepna`, `rzuc()`)
- Screenshots of **all states**: `mobilna1.png`, `mobilna2.png`…

## Key checks
- [ ] XML + at least one control; colors + font 40
- [ ] margins 10 for images and button, everything centered
- [ ] click methods for the button **and** at least one image
- [ ] a control accessed by `findViewById`; runs, layout as illustration 2/3
- [ ] start: 5× `kosc0`, no transparency, "RZUT", "0"
- [ ] RZUT rolls only available dice + shows their images; the sum is shown
- [ ] click toggles transparency for every die

Components: [LAY-07](../../3_COMPONENTS/01_layouts.md#lay-07--everything-centered-on-the-screen), [IMG-07](../../3_COMPONENTS/06_images.md#img-07--images-in-two-centered-rows-2--3), [IMG-06](../../3_COMPONENTS/06_images.md#img-06--roll-5-dice-and-show-their-images-complete), [IMG-05](../../3_COMPONENTS/06_images.md#img-05--row-of-5-images-in-a-list--a-click-handler-for-each), [IMG-04](../../3_COMPONENTS/06_images.md#img-04--click-on-an-image--50-transparency--back-to-100), [CLS-02](../../3_COMPONENTS/10_classes.md#cls-02--class-with-state-a-die-that-rolls-only-when-available)

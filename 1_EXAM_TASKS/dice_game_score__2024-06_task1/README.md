# INF.04-01-24.06-SG (= 01-25.01-SD) – Gra w kości (punkty za powtórzenia)

[⬅ all tasks](../README.md) · Sheets: [24.06 SG](exam_sheet_2024-06_task1_SG.pdf), [25.01 SD](exam_sheet_2025-01_task1_SD.pdf) · Keys: [24.06 SG](grading_key_2024-06_task1_SG.pdf), [25.01 SD](grading_key_2025-01_task1_SD.pdf)

![preview](preview.jpg)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/kosci/MainActivity.kt) · images `question.jpg`, `k1.jpg`…`k6.jpg` from `pliki1.zip` (password `Gra^Kosci5`) → `res/drawable`

## Task (from the sheet)
- Page Beige `#F5F5DC`. Title "Gra w kości. Autor " + number: Brown `#A52A2A`, white, biggest, full width
- "RZUĆ KOŚĆMI" · 5 images (`question.jpg`) in a **white nested horizontal** row filling the width (height 60, margins 9) · "Wynik tego losowania: " · "Wynik gry: " · "RESETUJ WYNIK"
- Both buttons Chocolate `#D2691E`. Results and buttons centered, margins top/bottom 10
- RZUĆ: 5 random 1..6 → dice images · points = **sum of the values that came up at least twice** (console algorithm) · game score += points
- RESETUJ: images back to `question.jpg`, game score 0, both texts show 0

## Key checks
- [ ] XML, vertical + nested horizontal for the images
- [ ] title with number, 2 buttons, 5 question images, 2 texts
- [ ] colors: Beige page, Brown title, Chocolate buttons, white row, white title text
- [ ] images all visible, not touching; title/buttons centered; the rest full width
- [ ] button click handled; `findViewById` used
- [ ] RZUĆ shows 5 matching dice images; points + game score updated
- [ ] RESETUJ zeroes both; runs, layout as illustration 3

**Replace `00000000000` with your exam number.**
Components: [IMG-06](../../3_COMPONENTS/06_images.md#img-06--roll-5-dice-and-show-their-images-complete), [IMG-05](../../3_COMPONENTS/06_images.md#img-05--row-of-5-images-in-a-list--a-click-handler-for-each), [IMG-03](../../3_COMPONENTS/06_images.md#img-03--change-the-image-from-code-index--number-of-pips), [RND-02](../../3_COMPONENTS/07_random.md#rnd-02--roll-5-dice-into-an-array--sum-of-pips), [RND-03](../../3_COMPONENTS/07_random.md#rnd-03--points-sum-of-the-values-that-came-up-at-least-twice), [BTN-01](../../3_COMPONENTS/04_buttons.md#btn-01--colored-centered-bold-button)

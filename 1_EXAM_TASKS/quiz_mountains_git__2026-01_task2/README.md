# INF.04-02-26.01-SG – Quiz o górach (+ git)

[⬅ all tasks](../README.md) · Sheet: [26.01 SG](exam_sheet_2026-01_task2_SG.pdf) · Key: [26.01 SG](grading_key_2026-01_task2_SG.pdf)

![preview](preview.png)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/quiz/MainActivity.kt) · [Pytanie.kt](app/src/main/java/com/example/quiz/Pytanie.kt) · images `zad1.jpg`, `zad2.jpg`, `zad3.jpg` from `zad2.7z` (password `?Quiz5`) → `res/drawable`

## Task (from the sheet)
- Image `zad1.jpg` · question "Które to schronisko?" (bigger font) · 3 radio buttons "Na Rysiance.", "Na Wielkiej Raczy.", "Na Wielkiej Rycerzowej." (only one can be checked, aligned left) · button DALEJ
- Background `#2E7CB8`, white text; image, question and button centered
- All questions in a collection (from `pytania.txt`), and the app works on **all** of them
- DALEJ: +1 point if the answer is correct → next question, after the last back to the first → all radios unchecked
- Questions (from the sheet's screenshots): "Które to schronisko?" (**B**), "Zwierzę na zdjęciu to" owczarek./wilk./kozica. (**A**), "W oddali są widoczne" Himalaje./Alpy./Tatry. (**C**). Check them against `pytania.txt` at the exam
- **Git**: `git init` after creating the project, ≥ 2 commits ("view created", "logic done"), `user.name` = your number, `user.email` = `egzamin@poczta.pl`. Steps: [main README → Git](../../README.md#git-only-when-the-sheet-asks)

## Key checks
- [ ] XML; image `zad1`, question, 3 radios, DALEJ
- [ ] background `#2E7CB8`, bigger question font, one radio at a time (`RadioGroup`)
- [ ] questions in an array/list, all of them used (`.size`)
- [ ] button click handled; `findViewById` used; runs
- [ ] DALEJ → next question + radios unchecked (`clearCheck()`); after the last → the first
- [ ] correct answer → points +1
- [ ] git configured + ≥ 2 commits, with screenshots

Components: [CHO-01](../../3_COMPONENTS/09_choice_and_slider.md#cho-01--radio-buttons-only-one-can-be-checked--reading-the-choice), [CHO-02](../../3_COMPONENTS/09_choice_and_slider.md#cho-02--white-radio-buttons-on-a-dark-background), [CLS-03](../../3_COMPONENTS/10_classes.md#cls-03--abstract-class--inheritance), [CLS-04](../../3_COMPONENTS/10_classes.md#cls-04--collection-of-objects-next-one-after-the-last-back-to-the-first), [IMG-03](../../3_COMPONENTS/06_images.md#img-03--change-the-image-from-code-index--number-of-pips)

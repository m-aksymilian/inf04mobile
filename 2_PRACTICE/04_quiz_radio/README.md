# 04_quiz_radio – quiz with radio buttons

[⬅ all practice apps](../README.md)

![podgląd](podglad.jpg)

**Files:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/quizradio/MainActivity.kt) · images `zad1..3.jpg` in `res/drawable`

**Covers 26.01-02** *Quiz o górach*: page background `#2E7CB8`, white text · centered image + bigger question text + centered DALEJ · 3 `RadioButton`s inside a `RadioGroup` (only one can be checked), left-aligned · questions in an `arrayOf(Pytanie(...))` collection (texts from `pytania.txt`) · DALEJ: +1 point if the correct one is checked → next question, or back to the first after the last → `clearCheck()` unchecks all.

**Points** are kept in `punkty` (the sheet doesn't say to display them). A Toast shows them after the last question, which is optional.
**Git** is required in this task: see the [main README](../../README.md#git-only-when-the-sheet-asks) and the exam version in [1_EXAM_TASKS](../../1_EXAM_TASKS/quiz_mountains_git__2026-01_task2/README.md).

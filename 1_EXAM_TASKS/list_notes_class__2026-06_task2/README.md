# INF.04-02-26.06-SG – Notatki z klasą Notatka

[⬅ all tasks](../README.md) · Sheet: [26.06 SG](exam_sheet_2026-06_task2_SG.pdf) · Key: [26.06 SG](grading_key_2026-06_task2_SG.pdf)

![preview](preview.jpg)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/notatnik/MainActivity.kt) · [Notatka.kt](app/src/main/java/com/example/notatnik/Notatka.kt) · no images

## Task (from the sheet)
- Linear layout, AliceBlue `#F0F8FF`:
  "Notatki" (biggest, MediumBlue `#0000CD`) · list view · "Dodanie notatki" (bigger than default, `#0000CD`) · "Tytuł notatki: " + field · "Treść notatki: " + field · button "DODAJ" (text `#0000CD`)
- The list's source = a collection of **Notatka objects** (`ArrayList<Notatka>` + `ArrayAdapter` + `notifyDataSetChanged()`)
- At start: one note with any title and content
- DODAJ: new `Notatka(title, content, not important)` from the fields → added to the collection → visible in the list
- The key: **Jetpack Compose = criteria 3.1–3.4 not met**

## Key checks
- [ ] UI in XML, linear layout
- [ ] ListView
- [ ] 4 texts, 2 edit fields, button DODAJ
- [ ] colors: AliceBlue page, MediumBlue texts + button text; bigger "Notatki" / "Dodanie notatki"
- [ ] collection of Notatka objects bound to the list, changes visible
- [ ] click function adds a note from both fields
- [ ] runs; 1 note at start; a new note appears after DODAJ

Components: [LAY-06](../../3_COMPONENTS/01_layouts.md#lay-06--list-fills-the-middle-form-stays-at-the-bottom), [LST-05](../../3_COMPONENTS/08_lists.md#lst-05--list-of-objects-class--tostring), [CLS-01](../../3_COMPONENTS/10_classes.md#cls-01--simple-class-with-fields--tostring)

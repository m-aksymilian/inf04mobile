# INF.04-02-23.01-SG (+ 01-23.01-SD, 02-23.01-AG) – Notatki (ListView + DODAJ)

[⬅ all tasks](../README.md) · Sheets: [SG](exam_sheet_2023-01_task2_SG.pdf), [SD](exam_sheet_2023-01_task1_SD.pdf), [AG](exam_sheet_2023-01_task2_AG.pdf) · Keys: [SG](grading_key_2023-01_task2_SG.xlsx), [SD](grading_key_2023-01_task1_SD.xlsx)

![preview](preview.png)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/notatki/MainActivity.kt) · no images

## Task (from the sheet)
- Nested horizontal layout: edit field with hint "Nowy element" + button "DODAJ" (Crimson `#DC143C`, white text)
- List view under them; Crimson divider, and it must be **visible** (set `dividerHeight`)
- At start, 3 notes from `dane.txt` (`zad2.zip`, password `!D@Ne$`):
  "Zakupy: chleb, masło, ser", "Do zrobienia: obiad, umyć podłogi", "weekend: kino, spacer z psem"
- DODAJ adds the field's text **at the end** of the collection, and the list refreshes

## Key checks
- [ ] vertical + nested horizontal (field + button)
- [ ] edit field, button DODAJ, ListView; button Crimson + white
- [ ] divider Crimson (+ `dividerHeight`)
- [ ] a collection of strings (`ArrayList<String>`) as the list's source
- [ ] click function adds to the collection (+ `notifyDataSetChanged()`)
- [ ] runs with 3 notes at start; hint "Nowy element"; a new note shows as the last item

Components: [LAY-04](../../3_COMPONENTS/01_layouts.md#lay-04--edit-field--button-in-one-row), [LST-02](../../3_COMPONENTS/08_lists.md#lst-02--list--adding-items-from-a-field), [LST-03](../../3_COMPONENTS/08_lists.md#lst-03--divider-color-and-height)

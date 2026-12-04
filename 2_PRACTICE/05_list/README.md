# 05_list – ListView with add

[⬅ all practice apps](../README.md)

![podgląd](podglad.png)

**Files:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/lista/MainActivity.kt)

**Covers**
- 26.06-02 *Notatki*: AliceBlue page · "Notatki" and "Dodanie notatki" in MediumBlue, bigger · `ListView` whose source is `ArrayList<Notatka>` (title, content, `wazna = false`) shown through `ArrayAdapter` + `toString()` · DODAJ → new note from both fields → `add` + `notifyDataSetChanged()`. Initial state: one note.
- 23.01 *Notatki tekstowe*: nested horizontal row EditText `hint="Nowy element"` + Crimson DODAJ · list divider Crimson (`divider` + `dividerHeight`). For 23.01 use plain strings:
  ```kotlin
  val notatki = arrayListOf("Zakupy: chleb, masło, ser", "Do zrobienia: obiad, umyć podłogi", "weekend: kino, spacer z psem")
  val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notatki)
  // DODAJ: notatki.add(poleTresc.text.toString()); adapter.notifyDataSetChanged()
  ```
  (the texts are from `dane.txt`; on the exam, copy them from the file).

# 06_task_list_filter – task planner (your Nov 30 practice exam)

[⬅ all practice apps](../README.md)

**Files:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/listazadan/MainActivity.kt)

The "Planner zadań" practice exam you wrote on 2026-11-30 (the copy you handed in is in `Desktop/numer zdajacego`). It was committed into `05_lista` and now lives here, and `05_list` is the original view again.

**What it does:** add a task (name, description, category from a `Spinner`) → list of `Zadanie` objects (`toString` shows "nazwa [kategoria] ✔") → click a task for details → "Oznacz jako wykonane" / "Usuń" → filter by category (second `Spinner`) and "Pokaż tylko niewykonane" (`Switch`). It uses two collections (`wszystkie` + `widoczne`) and refreshes the visible one.

**Covers:** LST-05 (list of objects), LST-07 (Spinner), LST-08 (filtering), CHO-04 (Switch), LST-04 (item click).
**Style note:** it uses a local `fun odswiez()` inside `onCreate` and `_` lambda parameters. That works, but the toolbox style (fields + functions below `onCreate`, see [3_COMPONENTS](../../3_COMPONENTS/README.md)) is easier to grade and to fix.

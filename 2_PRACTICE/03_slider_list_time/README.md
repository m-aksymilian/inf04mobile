# 03_slider_list_time – slider, list choice, time, summary, carousel

[⬅ all practice apps](../README.md)

![podgląd](podglad.png)

**Files:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/suwakwybor/MainActivity.kt)

**Covers**
- 24.01 *Wizyta u weterynarza*: LightGreen page, SeaGreen title with padding 10 · EditText hints · ListView "Pies / Kot / Świnka morska" from an array via `ArrayAdapter` (single choice) · nested horizontal row "Ile ma lat?" + value + SeekBar (max 20) · clicking a species sets `suwak.max` = 18 / 20 / 9 · moving the slider updates the age (Int) · time field `inputType="time"` = 16:00 · OK → "owner, species, age, purpose, time" via `joinToString(", ")`.
- 23.06 *Właściwości czcionki*: "Rozmiar: x" updated while sliding (max 40) · quote `textSize` = slider value · ">>" (`&gt;&gt;` in XML), bold + centered → next text from a 3-element array, wraps to the first.

**Note:** no ScrollView here, because a ListView inside a ScrollView shows only one row. If the sheet wants a message window instead of a label, use `Toast` (see view 01).
